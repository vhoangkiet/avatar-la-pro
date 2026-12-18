# ProGuard rule cho Avatar LAPRO (J2ME/MIDP-2.0)
# Muc dich: ma hoa lai jar goc de decompile lai duoc source COMPILABLE:
#  - moi field trong class nhan ten duy nhat (khong trung ten khac type)
#  - method chi trung ten khi khac tham so (hop le trong Java source)
#  - mapping.txt doi chieu ten cu <-> ten moi khi can
#
# Cach chay (tu thu muc goc project, duong dan tuong doi tinh theo thu muc nay):
#   java -jar <proguard.jar> @tools/proguard.pro
#   - injars  : ../Avatar_LAPRO.jar (file goc, khong ghi de)
#   - outjars : ../build/obf/Avatar_LAPRO-obf.jar
#   - mapping : ../build/obf/mapping.txt
#
# Luu y quan trong:
#  - ProGuard chi doi ten/thu gon, KHONG ma hoa chuoi ZKM nhu ban goc.
#    Chuoi van duoc giai ma luc runtime trong <clinit> nhu cu.
#  - KHONG dung -overloadaggressively: co nay chu dich cho phep trung ten
#    khac type/return (hop le bytecode, vo source Java) - day chinh la loi
#    khien source decompile khong compile duoc.
#  - Khong shrink/optimize de khong doi cau truc bytecode.

-injars       ../Avatar_LAPRO.jar
-outjars     ../build/obf/Avatar_LAPRO-obf.jar
-libraryjars  /home/hoangkiet/Downloads/DragonBoy250.jar_Decompiler.com/j2me/tools/midpapi20.jar
-libraryjars  /home/hoangkiet/Downloads/DragonBoy250.jar_Decompiler.com/j2me/tools/cldcapi11.jar

-printmapping ../build/obf/mapping.txt

-dontshrink
-dontoptimize
-target 1.8
-keepattributes Signature,InnerClasses,EnclosingMethod,SourceFile,LineNumberTable
-ignorewarnings
-dontnote
-verbose

# Gom class vao package 'a' (tru MIDlet duoc giu ben duoi)
-repackageclasses 'lapro'
-allowaccessmodification
-useuniqueclassmembernames

# ===== ENTRY =====
# KHONG -keep class GameMidlet: no phai duoc repackage cung cac class khac.
# Java cam class trong package co ten tham chieu class o default package;
# neu GameMidlet o lai vn.lapro con cac class khac o root -> 1874 loi
# "cannot find symbol". Sau khi obfuscate, sua MANIFEST MIDlet-1 theo
# mapping.txt (class GameMidlet -> ten moi trong package 'a').
# Chi giu TEN cac method lifecycle de emulator/AMS goi dung.
-keepclassmembers class * extends javax.microedition.midlet.MIDlet {
    public <init>();
    void startApp();
    void pauseApp();
    void destroyApp(boolean);
}

# Giu native (neu co)
-keepclasseswithmembernames,includedescriptorclasses class * {
    native <methods>;
}
