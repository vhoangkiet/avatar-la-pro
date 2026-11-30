import java.util.Vector;

public final class kn implements hm {
   public static boolean P;
   public static String D;
   public static long k;
   public static int t;
   public static int v;
   private final int z;
   private static final String[] a;
   private static final long b;

   public kn(int var1) {
      this.z = var1;
   }

   public final void l() {
      switch (this.z) {
         case 1:
            _b var2;
            _b var7 = var2 = _b.v(mp.Z[0]);
            String var8 = mp.Z[2];
            String[] var6 = a;
            var7.y(var8, var6[6], 5, 60, 2, v, mp.Z[3], (hm)null);
            var2.e(mp.Z[1], var6[7], qu.Z(D, var6[5], "\n"), false, (hm)null);
            var2.i(mp.Z[4], new v_(this));
            tc var3 = new tc(this, var2);
            var2.l = var3;
            var2.y();
         case 3:
         default:
            return;
         case 2:
            Vector var1;
            (var1 = new Vector()).addElement(new li(qu.v(!P), new kn(4)));
            String[] var5 = a;
            var1.addElement(new li(var5[2], new kn(1)));
            __.G().b(var1, 2);
            return;
         case 4:
            if (P = !P) {
               k = System.currentTimeMillis() - (long)(v * 1000) + b;
               t = 0;
            }

            d9 var10000 = d9.P();
            StringBuffer var10001 = new StringBuffer();
            String[] var4 = a;
            var10000.y(var10001.append(var4[4]).append(qu.v(P)).append(var4[3]).toString());
      }
   }

   static {
      String[] var11 = new String[8];
      int var9 = 0;
      String var8 = "=46\\[\u0005-\u0012\u00162IW\u0018`\u0015\b\u001d7#GY\u001fc\b\u0007?¢>\bīỀv\u000b\\#\"\\UWa\u0014##\t\u0003Ŭ¡w\u0002S,";
      int var10 = "=46\\[\u0005-\u0012\u00162IW\u0018`\u0015\b\u001d7#GY\u001fc\b\u0007?¢>\bīỀv\u000b\\#\"\\UWa\u0014##\t\u0003Ŭ¡w\u0002S,".length();
      char var7 = 15;
      int var15 = -1;

      label66:
      while(true) {
         byte var10000 = 7;
         ++var15;
         String var10001 = var8.substring(var15, var15 + var7);
         byte var10002 = -1;

         while(true) {
            label61: {
               char[] var36 = var10001.toCharArray();
               int var10004 = var36.length;
               int var12 = 0;
               byte var39 = var10000;
               var30 = var36;
               int var22 = var10004;
               char[] var48;
               int var10006;
               if (var10004 <= 1) {
                  var48 = var36;
                  var10004 = var10000;
                  var10006 = var12;
               } else {
                  var39 = var10000;
                  var22 = var10004;
                  if (var10004 <= var12) {
                     break label61;
                  }

                  var48 = var36;
                  var10004 = var10000;
                  var10006 = var12;
               }

               while(true) {
                  int var57 = var48[var10006];
                  switch (var12 % 7) {
                     case 0:
                        var57 = 123;
                        break;
                     case 1:
                        var57 = 69;
                        break;
                     case 2:
                        var57 = 80;
                        break;
                     case 3:
                        var57 = 47;
                        break;
                     case 4:
                        var57 = 61;
                        break;
                     case 5:
                        var57 = 112;
                        break;
                     default:
                        var57 = 5;
                  }

                  var48[var10006] = (char)(var57 ^ var10004 ^ var57);
                  ++var12;
                  if (var39 == 0) {
                     var10006 = var39;
                     var48 = var30;
                     var10004 = var39;
                  } else {
                     if (var22 <= var12) {
                        break;
                     }

                     var48 = var30;
                     var10004 = var39;
                     var10006 = var12;
                  }
               }
            }

            String var47 = new String(var30);
            switch (var10002) {
               case 0:
                  var11[var9++] = var47;
                  if ((var15 += var7) >= var10) {
                     a = var11;
                     long var4 = 3128227876426117899L;
                     long var33 = -689069825680837874L ^ var4;
                     boolean var24 = true;
                     long var2 = var33;
                     long var0 = 8606099290457328304L;
                     var33 = 8606099290457327960L ^ var0;
                     var24 = true;
                     b = var33;
                     String[] var16 = a;
                     D = var16[0];
                     v = (int)var2;
                     String var13;
                     if ((var13 = tn.R(var16[1])) != null) {
                        D = var13;
                     }

                     return;
                  }

                  var7 = var8.charAt(var15);
                  break;
               default:
                  var11[var9++] = var47;
                  if ((var15 += var7) < var10) {
                     var7 = var8.charAt(var15);
                     continue label66;
                  }

                  var8 = "eZF4>\u0004uZR!";
                  var10 = "eZF4>\u0004uZR!".length();
                  var7 = 5;
                  var15 = -1;
            }

            var10000 = 122;
            ++var15;
            var10001 = var8.substring(var15, var15 + var7);
            var10002 = 0;
         }
      }
   }
}
