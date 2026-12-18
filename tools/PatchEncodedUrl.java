import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;

/**
 * Patch the encrypted URL literal inside class <clinit> string constants.
 *
 * The string arrays in <clinit> are decoded at runtime from one long literal:
 *   [chunk0][len1][chunk1][len2][chunk2]...
 * where each chunk is XOR-decoded char-by-char with a repeating 7-key pattern
 * (key index = offset within chunk % 7), and lenK = raw char = length of chunk K.
 *
 * We locate the encoded URL by finding an offset p where the derived key
 * lit[p+t]^url[t] is consistent with period 7, then re-encode newUrl at p and
 * update the length char at p-1.
 *
 * Usage: PatchEncodedUrl <in.jar> <out.jar> <oldUrl> <newUrl> <class1,class2,...>
 */
public class PatchEncodedUrl {
    public static void main(String[] args) throws Exception {
        Path in = Paths.get(args[0]), out = Paths.get(args[1]);
        String oldUrl = args[2], newUrl = args[3];
        Set<String> targets = new HashSet<>(Arrays.asList(args[4].split(",")));
        int totalPatched = 0;
        try (JarInputStream jis = new JarInputStream(Files.newInputStream(in));
             JarOutputStream jos = new JarOutputStream(Files.newOutputStream(out))) {
            JarEntry e;
            byte[] buf = new byte[65536];
            while ((e = jis.getNextJarEntry()) != null) {
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                int n; while ((n = jis.read(buf)) > 0) bos.write(buf, 0, n);
                byte[] data = bos.toByteArray();
                String name = e.getName();
                if (name.endsWith(".class")) {
                    String cls = name.substring(0, name.length() - 6);
                    if (targets.contains(cls)) {
                        Object[] res = patch(data, oldUrl, newUrl, cls);
                        data = (byte[]) res[0];
                        int patched = (Integer) res[1];
                        totalPatched += patched;
                        System.out.println(cls + ": patched " + patched);
                    }
                }
                jos.putNextEntry(new JarEntry(name));
                jos.write(data);
                jos.closeEntry();
            }
        }
        System.out.println("total " + totalPatched);
    }

    static Object[] patch(byte[] bytes, String oldUrl, String newUrl, String cls) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        int patched = 0;
        for (MethodNode mn : node.methods) {
            if (!mn.name.equals("<clinit>")) continue;
            for (AbstractInsnNode ins : mn.instructions.toArray()) {
                if (!(ins instanceof LdcInsnNode)) continue;
                LdcInsnNode ldc = (LdcInsnNode) ins;
                if (!(ldc.cst instanceof String)) continue;
                String lit = (String) ldc.cst;
                if (lit.length() < oldUrl.length() + 8) continue;
                for (int p = 0; p + oldUrl.length() <= lit.length(); p++) {
                    if (p > 0) {
                        char lenChar = lit.charAt(p - 1);
                        if (lenChar != oldUrl.length()) continue;
                    }
                    int[] key = new int[7];
                    boolean ok = true;
                    for (int t = 0; t < oldUrl.length(); t++) {
                        int k = lit.charAt(p + t) ^ oldUrl.charAt(t);
                        if (t < 7) key[t] = k;
                        else if (k != key[t % 7]) { ok = false; break; }
                    }
                    if (!ok) continue;
                    // sanity: key should look like ASCII-ish XOR keys
                    StringBuilder enc = new StringBuilder();
                    for (int t = 0; t < newUrl.length(); t++) {
                        enc.append((char) (newUrl.charAt(t) ^ key[t % 7]));
                    }
                    String prefix = p > 0 ? lit.substring(0, p - 1) + (char) newUrl.length() : "";
                    if (p == 0) {
                        // first chunk length is a bytecode constant: patch bipush/sipush oldLen -> newLen
                        for (AbstractInsnNode i2 : mn.instructions.toArray()) {
                            if (i2 instanceof IntInsnNode) {
                                IntInsnNode ii = (IntInsnNode) i2;
                                if (ii.operand == oldUrl.length()) {
                                    ii.operand = newUrl.length();
                                    System.out.println("  patched first-chunk length constant " + oldUrl.length() + " -> " + newUrl.length());
                                    break;
                                }
                            }
                        }
                    }
                    String newLit = prefix + enc + lit.substring(p + oldUrl.length());
                    ldc.cst = newLit;
                    lit = newLit;
                    patched++;
                    System.out.println("  found at p=" + p + " key=" + Arrays.toString(key) + (p == 0 ? " (first chunk)" : ""));
                    p += newUrl.length() - 1;
                }
            }
        }
        if (patched > 0) {
            ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            node.accept(cw);
            return new Object[]{cw.toByteArray(), patched};
        }
        return new Object[]{bytes, 0};
    }
}
