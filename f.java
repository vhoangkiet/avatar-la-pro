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
      String[] var5 = new String[]{
         "Witch answer: ", // [0]
         "Witch question: ", // [1]
         "UTF-8" // [2]
      };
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
}
