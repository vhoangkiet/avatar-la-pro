import java.util.Vector;

public final class uu {
   private static final Vector Q;
   private static final String[] a;

   private uu() {
   }

   public static int J() {
      return Q.size();
   }

   public static ki m(int var0) {
      return (ki)Q.elementAt(var0);
   }

   public static ki D(String var0) {
      if (var0 == null) {
         return null;
      } else {
         for(int var1 = 0; var1 < Q.size(); ++var1) {
            ki var2;
            if ((var2 = (ki)Q.elementAt(var1)).C(var0)) {
               return var2;
            }
         }

         return null;
      }
   }

   public static void q(ki var0) {
      Q.addElement(var0);
      t();
   }

   public static void s(ki var0) {
      Q.removeElement(var0);
      t();
   }

   public static void D() {
      b();
   }

   public static void t() {
      qk var0 = new qk();

      try {
         for(int var1 = 0; var1 < Q.size(); ++var1) {
            ki var2 = (ki)Q.elementAt(var1);
            t6 var3;
            t6 var10001 = var3 = new t6();
            String[] var4 = a;
            var10001.g(var4[2], var2.b);
            var3.g(var4[4], var2.j);
            var3.t(var4[5], var2.r);
            var0.c(var3);
         }
      } catch (kd var5) {
         var5.printStackTrace();
         return;
      }

      tn.b(a[3], var0.toString());
   }

   private static void b() {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var5 = new String[]{
         "listacc", // [0]
         "lastUsed", // [1]
         "user", // [2]
         "listacc", // [3]
         "pass", // [4]
         "lastUsed", // [5]
         "user", // [6]
         "pass" // [7]
      };
      a = var5;
      Q = new Vector();
      b();
      return;
   }

   private static kd a(kd var0) {
      return var0;
   }
}
