public class q7 implements hm {
   private final _b M;
   private static final String[] a;

   q7(_b var1) {
      this.M = var1;
   }

   public final void l() {
      String[] var1 = a;
      e7.w = this.M.c(var1[4], true);
      _d.s8 = this.M.c(var1[3], false);
      _d.sn = this.M.c(var1[0], false);
      e7.W = this.M.c(var1[6], true);
      e7.a = this.M.c(var1[5], true);
      e7.G = this.M.c(var1[1], false);
      e7.e = this.M.p(var1[2], 5);
      e7.W();
   }

   public q7() {
   }

   static {
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = "_\bS2c\u0010K\u0006_\u001fP\fE\u001a\bR\u0014H'_\u000eHW\u0007_\bS2f\u001bQ\bZ\u000fH-^\u001dEW";
      int var4 = "_\bS2c\u0010K\u0006_\u001fP\fE\u001a\bR\u0014H'_\u000eHW\u0007_\bS2f\u001bQ\bZ\u000fH-^\u001dEW".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 69;
         ++var8;
         String var10001 = var2.substring(var8, var8 + var1);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label50;
                  }

                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               }

               while(true) {
                  int var45 = var36[var10006];
                  switch (var6 % 7) {
                     case 0:
                        var45 = 126;
                        break;
                     case 1:
                        var45 = 63;
                        break;
                     case 2:
                        var45 = 121;
                        break;
                     case 3:
                        var45 = 7;
                        break;
                     case 4:
                        var45 = 104;
                        break;
                     case 5:
                        var45 = 61;
                        break;
                     default:
                        var45 = 108;
                  }

                  var36[var10006] = (char)(var45 ^ var10004 ^ var45);
                  ++var6;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var10004 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var10004 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var35 = new String(var20);
            switch (var10002) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label55;
                  }

                  var2 = "F\u0006I\u0010W\u0019\nP\u0006V>@5YO\u0006W";
                  var4 = "F\u0006I\u0010W\u0019\nP\u0006V>@5YO\u0006W".length();
                  var1 = 6;
                  var8 = -1;
            }

            var10000 = 92;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
