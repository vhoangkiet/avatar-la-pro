public final class t3 implements hm {
   private static final String[] a;

   public final void l() {
      String[] var4 = a;
      _b var1;
      (var1 = _b.v(var4[0])).f(var4[3], var4[2], 200, 2000, 100, we.d(), var4[6]);
      var1.v(var4[4], var4[5], we.H());
      var1.i(var4[7], new sb());
      String var3 = var4[1];
      var1.c = var3;
      sw var5 = new sw(var1);
      var1.l = var5;
      var1.y();
   }

   static {
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "vÆ\u0016\u0007Ğềy\u0015g\nS`VC×H\u0018\u0007Lồ}\u000eĥÅ_Kƿ\u0003-VÆ\u0016\u0007Ğềy\u0005QC\u0013Fv\tqC\u0013FvVe\\R\u0006ĥỳ\u0016\u0007WC\bVN\u001eIh\u0013U\u0000";
      int var4 = "vÆ\u0016\u0007Ğềy\u0015g\nS`VC×H\u0018\u0007Lồ}\u000eĥÅ_Kƿ\u0003-VÆ\u0016\u0007Ğềy\u0005QC\u0013Fv\tqC\u0013FvVe\\R\u0006ĥỳ\u0016\u0007WC\bVN\u001eIh\u0013U\u0000".length();
      char var1 = 21;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 106;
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
                        var45 = 95;
                        break;
                     case 1:
                        var45 = 76;
                        break;
                     case 2:
                        var45 = 21;
                        break;
                     case 3:
                        var45 = 77;
                        break;
                     case 4:
                        var45 = 101;
                        break;
                     case 5:
                        var45 = 28;
                        break;
                     default:
                        var45 = 103;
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

                  var2 = "#.\u0005\u0002ǭq|\u0089";
                  var4 = "#.\u0005\u0002ǭq|\u0089".length();
                  var1 = 2;
                  var8 = -1;
            }

            var10000 = 17;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
