final class cc implements hm {
   private final cn P;
   private final _b n;
   private static final String[] a;

   cc(cn var1, _b var2) {
      this.P = var1;
      this.n = var2;
   }

   public final void l() {
      String[] var1 = a;
      this.P.Z(this.n.p(var1[4], 0));
      this.P.U(this.n.p(var1[2], 0));
      this.P.i(this.n.p(var1[1], 0));
      this.P.A = this.n.p(var1[0], 0) == 1;
      var1 = a;
      this.P.S = this.n.c(var1[5], true);
      this.P.H = this.n.c(var1[3], false);
      this.P.r();
   }

   static {
      String[] var5 = new String[6];
      int var3 = 0;
      String var2 = "8CR\u001c*k\u0004\u0004>KZ\u0005\u0003.EW\n7OV\u0001\u001c`\f0ED";
      int var4 = "8CR\u001c*k\u0004\u0004>KZ\u0005\u0003.EW\n7OV\u0001\u001c`\f0ED".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 102;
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
                        var45 = 58;
                        break;
                     case 1:
                        var45 = 76;
                        break;
                     case 2:
                        var45 = 85;
                        break;
                     case 3:
                        var45 = 23;
                        break;
                     case 4:
                        var45 = 35;
                        break;
                     case 5:
                        var45 = 99;
                        break;
                     default:
                        var45 = 6;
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

                  var2 = "z\u0019\u0001H\u0006t\u001f\fF|-";
                  var4 = "z\u0019\u0001H\u0006t\u001f\fF|-".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 58;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
