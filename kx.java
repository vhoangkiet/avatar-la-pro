public final class kx implements hm {
   private final _b X;
   private static final String[] a;

   public kx(_b var1) {
      this.X = var1;
   }

   public final void l() {
      boolean var1 = _j.R();
      String[] var5 = a;
      if (this.X.c(var5[4], false)) {
         String[] var10000 = new String[4];
         var5 = a;
         var10000[0] = var5[2];
         var10000[1] = var5[1];
         var10000[2] = var5[0];
         var10000[3] = var5[3];
         String[] var2 = var10000;
         int var3 = 0;

         while(var3 < var2.length) {
            wg var4;
            if ((var4 = this.X.C(var2[var3])) instanceof wk) {
               ((wk)var4).M(false);
            }

            ++var3;
            if (var1) {
               break;
            }
         }

      }
   }

   static {
      String[] var5 = new String[5];
      int var3 = 0;
      String var2 = "\u001d1e\u000fNFQ\n\u001d1e\bI\\T\u001e(o\u0005\u000f(}'S";
      int var4 = "\u001d1e\u000fNFQ\n\u001d1e\bI\\T\u001e(o\u0005\u000f(}'S".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 9;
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
                        var45 = 118;
                        break;
                     case 1:
                        var45 = 77;
                        break;
                     case 2:
                        var45 = 21;
                        break;
                     case 3:
                        var45 = 64;
                        break;
                     case 4:
                        var45 = 46;
                        break;
                     case 5:
                        var45 = 60;
                        break;
                     default:
                        var45 = 48;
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

                  var2 = "Qf>o\tA}>g\u0001\b\u001d^l";
                  var4 = "Qf>o\tA}>g\u0001\b\u001d^l".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 68;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
