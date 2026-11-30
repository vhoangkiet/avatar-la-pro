public class tc implements hm {
   private final _b v;
   private static final String[] a;

   tc(kn var1, _b var2) {
      this.v = var2;
   }

   public final void l() {
      String[] var2 = a;
      int var1;
      if ((var1 = this.v.p(var2[1], 5)) <= 0) {
         var1 = 1;
      }

      kn.v = var1;
      var2 = a;
      String var3;
      if ((var3 = qu.Z(this.v.p(var2[0]), "\n", var2[2])).length() > 0) {
         kn.D = var3;
      }

      tn.b(a[3], kn.D);
      d9.P().y(mp.Z[6]);
   }

   public tc() {
   }

   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "G\u0002\u0014s\u0005W\u0002\u0000f\u007f";
      int var4 = "G\u0002\u0014s\u0005W\u0002\u0000f\u007f".length();
      char var1 = 4;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 49;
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
                        var45 = 2;
                        break;
                     case 1:
                        var45 = 86;
                        break;
                     case 2:
                        var45 = 93;
                        break;
                     case 3:
                        var45 = 54;
                        break;
                     case 4:
                        var45 = 55;
                        break;
                     case 5:
                        var45 = 105;
                        break;
                     default:
                        var45 = 47;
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

                  var2 = "yl\b7w}\r\u0000U\u001a\"";
                  var4 = "yl\b7w}\r\u0000U\u001a\"".length();
                  var1 = 2;
                  var8 = -1;
            }

            var10000 = 84;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
