final class qg implements hm {
   private static final String[] a;

   qg(e8 var1) {
   }

   public final void l() {
      ss.W = !ss.W;
      StringBuffer var10000 = new StringBuffer();
      String[] var1 = a;
      var10000 = var10000.append(var1[0]);
      String var10001;
      if (ss.W) {
         var10001 = var1[2];
      } else {
         var1 = a;
         var10001 = var1[3];
      }

      vo.I(var10000.append(var10001).append(a[1]).toString());
   }

   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "œ«\u0007!c Ç.|,ŗẚ&@``~',hĶẕ},0ẘ!\u00073ễ,*ǳẫI':";
      int var4 = "œ«\u0007!c Ç.|,ŗẚ&@``~',hĶẕ},0ẘ!\u00073ễ,*ǳẫI':".length();
      char var1 = 3;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 100;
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
                        var45 = 39;
                        break;
                     case 1:
                        var45 = 44;
                        break;
                     case 2:
                        var45 = 67;
                        break;
                     case 3:
                        var45 = 36;
                        break;
                     case 4:
                        var45 = 112;
                        break;
                     case 5:
                        var45 = 104;
                        break;
                     default:
                        var45 = 34;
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

                  var2 = "Gả\u0015\u0003Qạ\u0015";
                  var4 = "Gả\u0015\u0003Qạ\u0015".length();
                  var1 = 3;
                  var8 = -1;
            }

            var10000 = 34;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
