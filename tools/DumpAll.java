import org.objectweb.asm.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class DumpAll {
    public static void main(String[] args) throws Exception {
        // args[0]=dir, output lines: internalName \t F \t name \t desc  / M ...
        Path dir = Paths.get(args[0]);
        try (var stream = Files.walk(dir)) {
            stream.filter(p -> p.toString().endsWith(".class")).sorted().forEach(p -> {
                try {
                    byte[] b = Files.readAllBytes(p);
                    ClassReader cr = new ClassReader(b);
                    final String[] cn = new String[1];
                    cr.accept(new ClassVisitor(Opcodes.ASM9) {
                        public void visit(int v,int a,String n,String s,String sup,String[] it){ cn[0]=n; }
                        public FieldVisitor visitField(int a,String n,String d,String s,Object val){
                            System.out.println(cn[0]+"\tF\t"+n+"\t"+d);
                            return null;
                        }
                        public MethodVisitor visitMethod(int a,String n,String d,String s,String[] e){
                            if(!n.equals("<clinit>"))
                                System.out.println(cn[0]+"\tM\t"+n+"\t"+d);
                            return null;
                        }
                    }, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                } catch(Exception e){ System.err.println("ERR "+p+" "+e); }
            });
        }
    }
}
