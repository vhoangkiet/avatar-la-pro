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
      int var10000 = _j.c();
      int var3 = 0;
      boolean var1 = (boolean)var10000;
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

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "*\u0016\u001a\r\u0007H,h\u0005\u0000\r]E +\u0004\u001a\u000b\u0007\u0005P45EK";
      int var4 = "*\u0016\u001a\r\u0007H,h\u0005\u0000\r]E +\u0004\u001a\u000b\u0007\u0005P45EK".length();
      char var1 = 19;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 10;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 10;
               var10006 = var6;
            } else {
               var13 = 10;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 10;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 15;
                     break;
                  case 1:
                     var28 = 106;
                     break;
                  case 2:
                     var28 = 121;
                     break;
                  case 3:
                     var28 = 98;
                     break;
                  case 4:
                     var28 = 121;
                     break;
                  case 5:
                     var28 = 44;
                     break;
                  default:
                     var28 = 71;
               }

               var10005[var10006] = (char)(var28 ^ var10004 ^ var28);
               ++var6;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var10004 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var13;
                  var10006 = var6;
               }
            }
         }

         String var19 = new String(var10002);
         boolean var10 = true;
         var5[var3++] = var19;
         if ((var0 += var1) >= var4) {
            b = var5;
            return;
         }

         var1 = var2.charAt(var0);
      }
   }
}
