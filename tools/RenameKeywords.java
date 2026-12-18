import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;

/**
 * Rename classes/fields/methods whose names are Java keywords (do, if, new, ...)
 * by appending '_'. Such names are legal in bytecode (ProGuard short-name
 * generation hits them) but illegal in Java source, so decompiled sources
 * fail to compile. Deterministic name+'_' rule preserves overrides.
 *
 * Usage: RenameKeywords <in.jar> <out.jar>
 */
public class RenameKeywords {
    static final Set<String> KW = new HashSet<>(Arrays.asList(
        "abstract","assert","boolean","break","byte","case","catch","char","class","const",
        "continue","default","do","double","else","enum","extends","final","finally","float",
        "for","goto","if","implements","import","instanceof","int","interface","long","native",
        "new","package","private","protected","public","return","short","static","strictfp",
        "super","switch","synchronized","this","throw","throws","transient","try","void",
        "volatile","while","true","false","null"));

    static final String TARGET_PKG = "lapro";
    static final Map<String,String> CLASS_MAP = new HashMap<>();

    static String mapMember(String name) {
        return KW.contains(name) ? name + "_" : name;
    }

    /** Build full old->new class map so every class lands in TARGET_PKG without collisions. */
    static void buildClassMap(Set<String> internals) {
        Set<String> used = new HashSet<>();
        List<String> sorted = new ArrayList<>(internals);
        // outer classes first (fewer '$'), then inner
        sorted.sort(Comparator.comparingInt((String s) -> s.length() - s.replace("$", "").length()).thenComparing(s -> s));
        // reserve names of classes already in target package
        for (String t : sorted) {
            if (t.startsWith(TARGET_PKG + "/")) used.add(t);
        }
        for (String t : sorted) {
            if (t.startsWith(TARGET_PKG + "/")) { CLASS_MAP.put(t, t); continue; }
            int slash = t.lastIndexOf('/');
            String simple = slash >= 0 ? t.substring(slash + 1) : t;
            int dollar = simple.lastIndexOf('$');
            if (dollar >= 0) {
                String parentOld = t.substring(0, t.lastIndexOf('$'));
                String inner = simple.substring(dollar + 1);
                String parentNew = CLASS_MAP.get(parentOld);
                if (parentNew == null) parentNew = mapInternal(parentOld);
                CLASS_MAP.put(t, parentNew + "$" + mapMember(inner));
                continue;
            }
            String candidate = mapMember(simple);
            String full = TARGET_PKG + "/" + candidate;
            String base = full;
            int k = 2;
            while (used.contains(full)) {
                full = base + "_" + k++;
            }
            used.add(full);
            CLASS_MAP.put(t, full);
        }
    }

    static String mapInternal(String t) {
        if (t == null) return null;
        String mapped = CLASS_MAP.get(t);
        if (mapped != null) return mapped;
        // array element or not-yet-known class
        int slash = t.lastIndexOf('/');
        String pkg = slash >= 0 ? t.substring(0, slash + 1) : "";
        String simple = slash >= 0 ? t.substring(slash + 1) : t;
        int dollar = simple.lastIndexOf('$');
        if (dollar >= 0) {
            String outer = simple.substring(0, dollar + 1);
            String inner = simple.substring(dollar + 1);
            return pkg + outer + mapMember(inner);
        }
        return pkg + mapMember(simple);
    }

    static String mapDesc(String d) {
        if (d == null) return null;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < d.length(); ) {
            char c = d.charAt(i);
            if (c == 'L') {
                int semi = d.indexOf(';', i);
                sb.append('L').append(mapInternal(d.substring(i + 1, semi))).append(';');
                i = semi + 1;
            } else { sb.append(c); i++; }
        }
        return sb.toString();
    }

    static List<Object> mapFrame(List<Object> in) {
        if (in == null) return null;
        List<Object> out = new ArrayList<>(in.size());
        for (Object o : in) {
            if (o instanceof String) {
                String s = (String) o;
                out.add(s.startsWith("[") ? mapDesc(s) : mapInternal(s));
            } else out.add(o);
        }
        return out;
    }

    static byte[] transform(byte[] bytes) {
        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        node.name = mapInternal(node.name);
        node.superName = mapInternal(node.superName);
        if (node.interfaces != null)
            for (int i = 0; i < node.interfaces.size(); i++) node.interfaces.set(i, mapInternal(node.interfaces.get(i)));
        node.signature = null;
        node.visibleAnnotations = null; node.invisibleAnnotations = null;
        node.visibleTypeAnnotations = null; node.invisibleTypeAnnotations = null;
        if (node.innerClasses != null)
            for (InnerClassNode ic : node.innerClasses) {
                ic.name = mapInternal(ic.name);
                ic.outerName = mapInternal(ic.outerName);
                if (ic.innerName != null) ic.innerName = mapMember(ic.innerName);
            }
        for (FieldNode fn : node.fields) {
            fn.name = mapMember(fn.name);
            fn.desc = mapDesc(fn.desc);
            fn.signature = null;
            fn.visibleAnnotations = null; fn.invisibleAnnotations = null;
            fn.visibleTypeAnnotations = null; fn.invisibleTypeAnnotations = null;
        }
        for (MethodNode mn : node.methods) {
            mn.name = mapMember(mn.name);
            mn.desc = mapDesc(mn.desc);
            mn.signature = null;
            mn.visibleAnnotations = null; mn.invisibleAnnotations = null;
            mn.visibleTypeAnnotations = null; mn.invisibleTypeAnnotations = null;
            if (mn.localVariables != null)
                for (LocalVariableNode lv : mn.localVariables) { lv.desc = mapDesc(lv.desc); lv.signature = null; }
            if (mn.exceptions != null)
                for (int i = 0; i < mn.exceptions.size(); i++) mn.exceptions.set(i, mapInternal(mn.exceptions.get(i)));
            if (mn.tryCatchBlocks != null)
                for (TryCatchBlockNode tc : mn.tryCatchBlocks) tc.type = mapInternal(tc.type);
            for (AbstractInsnNode ins : mn.instructions.toArray()) {
                if (ins instanceof TypeInsnNode) {
                    TypeInsnNode t = (TypeInsnNode) ins; t.desc = mapInternal(t.desc);
                } else if (ins instanceof FieldInsnNode) {
                    FieldInsnNode f = (FieldInsnNode) ins;
                    f.owner = mapInternal(f.owner); f.name = mapMember(f.name); f.desc = mapDesc(f.desc);
                } else if (ins instanceof MethodInsnNode) {
                    MethodInsnNode mi = (MethodInsnNode) ins;
                    mi.owner = mapInternal(mi.owner); mi.name = mapMember(mi.name); mi.desc = mapDesc(mi.desc);
                } else if (ins instanceof MultiANewArrayInsnNode) {
                    ((MultiANewArrayInsnNode) ins).desc = mapDesc(((MultiANewArrayInsnNode) ins).desc);
                } else if (ins instanceof InvokeDynamicInsnNode) {
                    InvokeDynamicInsnNode id = (InvokeDynamicInsnNode) ins;
                    id.name = mapMember(id.name); id.desc = mapDesc(id.desc);
                    for (int i = 0; i < id.bsmArgs.length; i++) id.bsmArgs[i] = mapArg(id.bsmArgs[i]);
                } else if (ins instanceof LdcInsnNode) {
                    ((LdcInsnNode) ins).cst = mapArg(((LdcInsnNode) ins).cst);
                } else if (ins instanceof FrameNode) {
                    FrameNode fr = (FrameNode) ins;
                    fr.local = mapFrame(fr.local); fr.stack = mapFrame(fr.stack);
                }
            }
        }
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        node.accept(cw);
        return cw.toByteArray();
    }

    static Object mapArg(Object a) {
        if (a instanceof Type) {
            Type t = (Type) a;
            return t.getSort() == Type.OBJECT ? Type.getObjectType(mapInternal(t.getInternalName()))
                                              : Type.getType(mapDesc(t.getDescriptor()));
        }
        if (a instanceof Handle) {
            Handle h = (Handle) a;
            return new Handle(h.getTag(), mapInternal(h.getOwner()), mapMember(h.getName()), mapDesc(h.getDesc()), h.isInterface());
        }
        return a;
    }

    public static void main(String[] args) throws Exception {
        Path in = Paths.get(args[0]), out = Paths.get(args[1]);
        // pass 1: collect class names
        Set<String> internals = new TreeSet<>();
        try (JarInputStream jis = new JarInputStream(Files.newInputStream(in))) {
            JarEntry e;
            byte[] buf = new byte[65536];
            while ((e = jis.getNextJarEntry()) != null) {
                if (!e.getName().endsWith(".class")) continue;
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                int n; while ((n = jis.read(buf)) > 0) bos.write(buf, 0, n);
                ClassNode probe = new ClassNode();
                new ClassReader(bos.toByteArray()).accept(probe, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                internals.add(probe.name);
            }
        }
        buildClassMap(internals);
        // pass 2: transform and write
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
                    ClassNode probe = new ClassNode();
                    new ClassReader(data).accept(probe, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                    String newEntry = mapInternal(probe.name) + ".class";
                    jos.putNextEntry(new JarEntry(newEntry));
                    jos.write(transform(data));
                } else {
                    jos.putNextEntry(new JarEntry(name));
                    jos.write(data);
                }
                jos.closeEntry();
            }
        }
        System.out.println("done " + out);
    }
}
