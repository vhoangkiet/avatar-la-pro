import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class RemapSmart {
    static Map<String,String[]> fieldMap = new HashMap<>(); // key owner|name|descNorm -> [newName,newDesc]
    static Map<String,String[]> methodMap = new HashMap<>();

    static String mapInternal(String t){
        if(t==null) return null;
        if(t.startsWith("java/")||t.startsWith("javax/")||t.startsWith("vn/lapro/")||t.startsWith("avatar/")||t.startsWith("sun/")||t.startsWith("com/sun/")||t.startsWith("org/objectweb/")) return t;
        if(!t.contains("/")) return "avatar/"+t;
        return t;
    }
    static String mapDesc(String d){
        if(d==null) return null;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<d.length();){
            char c=d.charAt(i);
            if(c=='L'){
                int semi=d.indexOf(';',i);
                String internal=d.substring(i+1,semi);
                sb.append('L').append(mapInternal(internal)).append(';');
                i=semi+1;
            } else { sb.append(c); i++; }
        }
        return sb.toString();
    }
    static String key(String ownerNew,String name,String descNorm){
        return ownerNew+"|"+name+"|"+descNorm;
    }

    public static void main(String[] args) throws Exception {
        // args: mapTsv inClass outClass
        for(String line: Files.readAllLines(Paths.get(args[0]))){
            String[] p=line.split("\t",-1);
            if(p.length!=6) continue;
            String owner=p[0], kind=p[1], on=p[2], od=p[3], nn=p[4], nd=p[5];
            // od, nd are already normalized (avatar/...)
            if(kind.equals("F")) fieldMap.put(key(owner,on,od), new String[]{nn,nd});
            else methodMap.put(key(owner,on,od), new String[]{nn,nd});
        }
        byte[] bytes=Files.readAllBytes(Paths.get(args[1]));
        ClassReader cr=new ClassReader(bytes);
        ClassNode node=new ClassNode();
        cr.accept(node,0);
        String origOwner=node.name; // e.g. vo or vn/lapro/GameMidlet
        String newOwner=mapInternal(origOwner);
        node.name=newOwner;
        node.superName=mapInternal(node.superName);
        if(node.interfaces!=null){
            for(int i=0;i<node.interfaces.size();i++) node.interfaces.set(i,mapInternal(node.interfaces.get(i)));
        }
        node.signature=null;
        // inner classes
        if(node.innerClasses!=null){
            for(InnerClassNode ic: node.innerClasses){
                ic.name=mapInternal(ic.name);
                ic.outerName=mapInternal(ic.outerName);
            }
        }
        node.outerClass=null; node.outerMethod=null; node.outerMethodDesc=null;
        // fields definitions
        for(FieldNode fn: node.fields){
            String odNorm=mapDesc(fn.desc);
            String[] m=fieldMap.get(key(newOwner,fn.name,odNorm));
            if(m!=null){ fn.name=m[0]; /* desc stays odNorm (mapped types) */ fn.desc=m[1]; }
            else fn.desc=odNorm;
            fn.signature=null;
        }
        for(MethodNode mn: node.methods){
            String origName=mn.name; String origDesc=mn.desc;
            String odNorm=mapDesc(mn.desc);
            String[] m=methodMap.get(key(newOwner,mn.name,odNorm));
            boolean isExcHelper = origName.equals("a") && origDesc.matches("^\\(Ljava/lang/(Exception|IOException|InterruptedException);\\)Ljava/lang/(Exception|IOException|InterruptedException);$");
            if(m!=null){ mn.name=m[0]; mn.desc=m[1]; }
            else mn.desc=odNorm;
            mn.signature=null;
            if(isExcHelper && m!=null && !m[1].equals(odNorm)){
                // Replace body with: return param==null?null:new RuntimeException(param);
                InsnList ins=new InsnList();
                LabelNode l1=new LabelNode();
                ins.add(new VarInsnNode(Opcodes.ALOAD,0));
                ins.add(new JumpInsnNode(Opcodes.IFNONNULL,l1));
                ins.add(new InsnNode(Opcodes.ACONST_NULL));
                ins.add(new InsnNode(Opcodes.ARETURN));
                ins.add(l1);
                ins.add(new TypeInsnNode(Opcodes.NEW,"java/lang/RuntimeException"));
                ins.add(new InsnNode(Opcodes.DUP));
                ins.add(new VarInsnNode(Opcodes.ALOAD,0));
                ins.add(new MethodInsnNode(Opcodes.INVOKESPECIAL,"java/lang/RuntimeException","<init>","(Ljava/lang/Throwable;)V",false));
                ins.add(new InsnNode(Opcodes.ARETURN));
                mn.instructions=ins;
                mn.tryCatchBlocks.clear();
                mn.localVariables=null;
                continue;
            }
            if(mn.localVariables!=null){
                for(LocalVariableNode lv: mn.localVariables){ lv.desc=mapDesc(lv.desc); lv.signature=null; }
            }
            if(mn.exceptions!=null){
                for(int i=0;i<mn.exceptions.size();i++) mn.exceptions.set(i,mapInternal(mn.exceptions.get(i)));
            }
            // instructions
            for(AbstractInsnNode ins: mn.instructions.toArray()){
                if(ins instanceof TypeInsnNode){
                    TypeInsnNode t=(TypeInsnNode)ins; t.desc=mapInternal(t.desc);
                } else if(ins instanceof FieldInsnNode){
                    FieldInsnNode f=(FieldInsnNode)ins;
                    String oNorm=mapInternal(f.owner);
                    String odN=mapDesc(f.desc);
                    String[] mm=fieldMap.get(key(oNorm,f.name,odN));
                    f.owner=oNorm;
                    if(mm!=null){ f.name=mm[0]; f.desc=mm[1]; } else { f.desc=odN; }
                } else if(ins instanceof MethodInsnNode){
                    MethodInsnNode mi=(MethodInsnNode)ins;
                    String oNorm=mapInternal(mi.owner);
                    String odN=mapDesc(mi.desc);
                    String[] mm=methodMap.get(key(oNorm,mi.name,odN));
                    mi.owner=oNorm;
                    if(mm!=null){ mi.name=mm[0]; mi.desc=mm[1]; } else { mi.desc=odN; }
                } else if(ins instanceof MultiANewArrayInsnNode){
                    MultiANewArrayInsnNode ma=(MultiANewArrayInsnNode)ins; ma.desc=mapDesc(ma.desc);
                } else if(ins instanceof InvokeDynamicInsnNode){
                    InvokeDynamicInsnNode id=(InvokeDynamicInsnNode)ins;
                    String odN=mapDesc(id.desc);
                    String[] mm=methodMap.get(key(newOwner,id.name,odN));
                    if(mm!=null){ id.name=mm[0]; id.desc=mm[1]; } else id.desc=odN;
                    // bsm args handles/types
                    for(int i=0;i<id.bsmArgs.length;i++){
                        Object a=id.bsmArgs[i];
                        if(a instanceof Type){ Type t=(Type)a; id.bsmArgs[i]= t.getSort()==Type.OBJECT? Type.getObjectType(mapInternal(t.getInternalName())) : Type.getType(mapDesc(t.getDescriptor())); }
                        else if(a instanceof Handle){ Handle h=(Handle)a; String oo=mapInternal(h.getOwner()); String od2=mapDesc(h.getDesc()); String[] mm2=null;
                            if(h.getTag()<=4) mm2=methodMap.get(key(oo,h.getName(),od2)); else mm2=fieldMap.get(key(oo,h.getName(),od2));
                            String nn2=mm2!=null?mm2[0]:h.getName(); String nd2=mm2!=null?mm2[1]:od2;
                            id.bsmArgs[i]=new Handle(h.getTag(),oo,nn2,nd2,h.isInterface());
                        }
                    }
                } else if(ins instanceof LdcInsnNode){
                    LdcInsnNode ld=(LdcInsnNode)ins;
                    if(ld.cst instanceof Type){ Type t=(Type)ld.cst; ld.cst= t.getSort()==Type.OBJECT? Type.getObjectType(mapInternal(t.getInternalName())) : Type.getType(mapDesc(t.getDescriptor())); }
                    else if(ld.cst instanceof Handle){ Handle h=(Handle)ld.cst; String oo=mapInternal(h.getOwner()); String od2=mapDesc(h.getDesc()); String[] mm2=null;
                        if(h.getTag()<=4) mm2=methodMap.get(key(oo,h.getName(),od2)); else mm2=fieldMap.get(key(oo,h.getName(),od2));
                        String nn2=mm2!=null?mm2[0]:h.getName(); String nd2=mm2!=null?mm2[1]:od2;
                        ld.cst=new Handle(h.getTag(),oo,nn2,nd2,h.isInterface());
                    }
                } else if(ins instanceof FrameNode){
                    FrameNode fr=(FrameNode)ins;
                    fr.local=mapFrameList(fr.local);
                    fr.stack=mapFrameList(fr.stack);
                }
            }
            // try catch
            if(mn.tryCatchBlocks!=null){
                for(TryCatchBlockNode tc: mn.tryCatchBlocks){ tc.type=mapInternal(tc.type); }
            }
        }
        ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        node.accept(cw);
        Files.write(Paths.get(args[2]), cw.toByteArray());
        System.out.println("done "+args[2]);
    }
    static List<Object> mapFrameList(List<Object> in){
        if(in==null) return null;
        List<Object> out=new ArrayList<>(in.size());
        for(Object o: in){
            if(o instanceof String){
                String s=(String)o;
                if(s.startsWith("[")) out.add(mapDesc(s));
                else out.add(mapInternal(s));
            }
            else out.add(o);
        }
        return out;
    }
}
