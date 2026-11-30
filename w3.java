final class w3 implements hm {
   private final _b K;
   private static final String[] a;

   w3(me var1, _b var2) {
      this.K = var2;
   }

   public final void l() {
      String[] var2 = a;
      int var1;
      d5.K = (var1 = this.K.p(var2[8], 0)) < 0 ? 0 : (var1 >= d5.W.length ? 0 : var1);
      var2 = a;
      d5.p = (var1 = this.K.p(var2[7], 1)) < 0 ? 0 : (var1 >= d5.z.length ? 0 : var1);
      var2 = a;
      d5.E = (var1 = this.K.p(var2[3], 10000)) < 0 ? 0 : var1;
      var2 = a;
      d5.G = (var1 = this.K.p(var2[0], 3)) < 2 ? 2 : var1;
      var2 = a;
      d5.Q = (var1 = this.K.p(var2[6], 0)) < 0 ? 0 : var1;
      var2 = a;
      d5.w = (var1 = this.K.p(var2[2], 0)) < 0 ? 0 : var1;
      var2 = a;
      d5.o = (var1 = this.K.p(var2[1], 0)) < 0 ? 0 : var1;
      var2 = a;
      d5.M = (var1 = this.K.p(var2[4], 200)) < 100 ? 100 : (var1 > 1000 ? 1000 : var1);
      var1 = d5.t;
      if ((d5.t = this.K.p(a[5], var1 ? 1 : 0) != 0) && !var1) {
         ks.F();
      }

      d5.w();
   }

   static {
      String[] var5 = new String[9];
      int var3 = 0;
      String var2 = "g\u0002Y`Zos}\u0018\ty\u0017SWTqPp\u0005\n`\u0017@`kvQr\u001f_\tv\u0013_DVkKz\u0002\u000by\u0017YqvqR`&Hq\u0007q\u0018JgWaZ\bg\u0002DuwkMg";
      int var4 = "g\u0002Y`Zos}\u0018\ty\u0017SWTqPp\u0005\n`\u0017@`kvQr\u001f_\tv\u0013_DVkKz\u0002\u000by\u0017YqvqR`&Hq\u0007q\u0018JgWaZ\bg\u0002DuwkMg".length();
      char var1 = '\t';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 35;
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
                        var45 = 55;
                        break;
                     case 1:
                        var45 = 85;
                        break;
                     case 2:
                        var45 = 8;
                        break;
                     case 3:
                        var45 = 38;
                        break;
                     case 4:
                        var45 = 24;
                        break;
                     case 5:
                        var45 = 39;
                        break;
                     default:
                        var45 = 29;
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

                  var2 = "r\u0012NkIBZ{\u0018\bl\u0014Dk}`Qz";
                  var4 = "r\u0012NkIBZ{\u0018\bl\u0014Dk}`Qz".length();
                  var1 = '\t';
                  var8 = -1;
            }

            var10000 = 40;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
