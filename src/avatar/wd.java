package avatar;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Vector;

public final class wd {
   static String[] J;
   private static boolean t;
   private static final String[] b;

   private wd() {
   }

   static synchronized void z() {
      boolean var0 = _j.c();

      try {
         if (t) {
            return;
         }
      } catch (Exception var8) {
         throw a(var8);
      }

      t = true;

      try {
         String[] var5 = b;
         InputStream var1;
         if ((var1 = tn.J(var5[0])) != null) {
            var1 = var1;
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            byte[] var3 = new byte[1024];

            label33: {
               int var4;
               while((var4 = var1.read(var3)) >= 0) {
                  try {
                     var2.write(var3, 0, var4);
                     if (!var0) {
                        break label33;
                     }

                     if (!var0) {
                        break;
                     }
                  } catch (Exception var6) {
                     throw a(var6);
                  }
               }

               var1.close();
               J = A(new String(var2.toByteArray(), b[1]));
            }

            t = true;
         }

      } catch (Exception var7) {
      }
   }

   private static String[] A(String var0) {
      Vector var2 = new Vector();
      int var10000;
      int var3 = 0;
      boolean var1 = _j.c();
      int var4 = 0;

      while(true) {
         if (var4 < var0.length()) {
            var10000 = var0.charAt(var4);
            if (!var1) {
               break;
            }

            if (var10000 == 10) {
               O(var2, var0.substring(var3, var4));
               var3 = var4 + 1;
            }

            ++var4;
            if (var1) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      if (var10000 < var0.length()) {
         O(var2, var0.substring(var3));
      }

      String[] var5 = new String[var2.size()];
      var2.copyInto(var5);
      return var5;
   }

   private static void O(Vector var0, String var1) {
      if (var1.length() > 0 && var1.charAt(var1.length() - 1) == '\r') {
         var1 = var1.substring(0, var1.length() - 1);
      }

      if (var1.length() > 0) {
         var0.addElement(var1);
      }

   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "/vietnamese.cm.dict", // [0]
         "UTF-8" // [1]
      };
      b = var5;
   }
}
