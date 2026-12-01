package avatar;

import java.util.Hashtable;

public class tv implements hm {
   private t6 K;
   private static final String[] a;

   tv(t6 var1) {
      this.K = var1;
   }

   public final void l() {
      try {
         _1.G = null;
         _1 var10000 = _1.Z();
         Hashtable var10001 = new Hashtable();
         String[] var2 = a;
         var10000.G(var10001, var2[0], this.K.Q(var2[2]), (byte)-1);
         vo.E = _1.Z();
      } catch (kd var3) {
         var3.printStackTrace();
      }
   }

   public tv() {
      this.K = null;
   }

   public static String j(String var0) {
      boolean var1 = _j.R();

      try {
         byte[] var7 = var0.getBytes(a[1]);
         sp var2;
         (var2 = new sp()).f(var7, 0, var7.length);
         var7 = new byte[((sz)var2).e()];
         ((sz)var2).r(var7, 0);
         var7 = var7;
         StringBuffer var10 = new StringBuffer();
         int var3 = 0;

         String var10000;
         while(true) {
            if (var3 < var7.length) {
               var10000 = Integer.toHexString(var7[var3] & 255);
               if (var1) {
                  break;
               }

               String var4 = var10000;

               try {
                  if (var10000.length() == 1) {
                     var10.append("0");
                  }
               } catch (Exception var5) {
                  throw a(var5);
               }

               var10.append(var4);
               ++var3;
               if (!var1) {
                  continue;
               }
            }

            var10000 = var10.toString();
            break;
         }

         return var10000;
      } catch (Exception var6) {
         var6.printStackTrace();
         return null;
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "LAPRO COMMUNITY", // [0]
         "UTF-8", // [1]
         "about" // [2]
      };
      a = var5;
   }
}
