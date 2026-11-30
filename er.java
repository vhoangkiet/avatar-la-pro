final class er implements hm {
   private final _b J;
   private static final String[] a;

   er(v var1, _b var2) {
      this.J = var2;
   }

   public final void l() {
      String[] var2 = a;
      _h.Q = this.J.p(var2[0], 400);
      _h.mt = this.J.p(var2[2], 1);
      int var1;
      if ((var1 = this.J.p(var2[3], 0)) < 0) {
         var1 = 0;
      }

      if (var1 > 179) {
         var1 = 179;
      }

      _h.d = var1;
      _h.m = (var1 = this.J.p(a[1], 0)) < 0 ? 0 : var1;
   }

   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "\u001019-Q\u007f\u001b\u001119\b\u00195-\u001fXA\u001d\u0007";
      int var4 = "\u001019-Q\u007f\u001b\u001119\b\u00195-\u001fXA\u001d\u0007".length();
      char var1 = '\n';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 101;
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
                        var45 = 17;
                        break;
                     case 1:
                        var45 = 49;
                        break;
                     case 2:
                        var45 = 48;
                        break;
                     case 3:
                        var45 = 41;
                        break;
                     case 4:
                        var45 = 77;
                        break;
                     case 5:
                        var45 = 77;
                        break;
                     default:
                        var45 = 22;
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

                  var2 = "mNVH\u000f-}{\tmNVH\u0003,~r[";
                  var4 = "mNVH\u000f-}{\tmNVH\u0003,~r[".length();
                  var1 = '\b';
                  var8 = -1;
            }

            var10000 = 15;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
