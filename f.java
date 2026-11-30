import java.io.InputStream;

public final class f {
   private static String[] c;
   private static String[] V;
   public static boolean b;
   public static int O;
   private static final String[] d;

   public static void E(String var0) {
      boolean var1 = _j.c();
      if (var0.indexOf(mp.N[1]) != -1 && b) {
         short var2 = 4;

         while(var2 < 10) {
            sa.r().G(var2);
            ++var2;
            if (!var1) {
               break;
            }
         }
      }

   }

   public static boolean r(String var0) {
      boolean var1 = _j.c();
      if (m9.r == 58 && b) {
         int var2 = 0;

         int var10000;
         while(true) {
            if (var2 < V.length) {
               var10000 = var0.indexOf(V[var2]);
               if (!var1) {
                  break;
               }

               if (var10000 != -1) {
                  StringBuffer var4 = new StringBuffer();
                  String[] var3 = d;
                  var4.append(var3[1]).append(var0).toString();
                  (new StringBuffer()).append(var3[0]).append(c[var2]).toString();
                  sa.r().U(6, (byte)0, c[var2]);
                  return true;
               }

               ++var2;
               if (var1) {
                  continue;
               }
            }

            var10000 = 1;
            break;
         }

         return (boolean)var10000;
      } else {
         return false;
      }
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = ">\u0002kqB\u0006*\u0007\u0018hwX\u001ck\u0010>\u0002kqB\u0006:\u001c\u000elfCI%SK\u0005<?Y?\u0012";
      int var4 = ">\u0002kqB\u0006*\u0007\u0018hwX\u001ck\u0010>\u0002kqB\u0006:\u001c\u000elfCI%SK\u0005<?Y?\u0012".length();
      char var1 = 14;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label57: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var19 = 73;
            var10002 = var10003;
            int var14 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 73;
               var10006 = var6;
            } else {
               var19 = 73;
               var14 = var10004;
               if (var10004 <= var6) {
                  break label57;
               }

               var10005 = var10003;
               var10004 = 73;
               var10006 = var6;
            }

            while(true) {
               int var34 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var34 = 32;
                     break;
                  case 1:
                     var34 = 34;
                     break;
                  case 2:
                     var34 = 86;
                     break;
                  case 3:
                     var34 = 91;
                     break;
                  case 4:
                     var34 = 99;
                     break;
                  case 5:
                     var34 = 111;
                     break;
                  default:
                     var34 = 2;
               }

               var10005[var10006] = (char)(var34 ^ var10004 ^ var34);
               ++var6;
               if (var19 == 0) {
                  var10006 = var19;
                  var10005 = var10002;
                  var10004 = var19;
               } else {
                  if (var14 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var19;
                  var10006 = var6;
               }
            }
         }

         String var25 = new String(var10002);
         boolean var16 = true;
         var5[var3++] = var25;
         if ((var0 += var1) >= var4) {
            d = var5;
            b = true;

            try {
               InputStream var7;
               byte[] var8 = new byte[(var7 = "".getClass().getResourceAsStream(mp.N[2])).available()];
               var7.read(var8);
               var7.close();
               String[] var12;
               c = new String[(var12 = qu.E(new String(var8, d[2]), mp.t[0])).length];
               V = new String[var12.length];

               for(int var13 = 0; var13 < var12.length; ++var13) {
                  String[] var9 = qu.E(var12[var13], mp.t[1]);
                  V[var13] = var9[0];
                  c[var13] = var9[1];
               }

               return;
            } catch (Exception var10) {
               var10.printStackTrace();
               return;
            }
         }

         var1 = var2.charAt(var0);
      }
   }
}
