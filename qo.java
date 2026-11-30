final class qo implements q4 {
   private final long X;
   private static final String[] a;

   qo(s6 var1, long var2) {
      this.X = var2;
   }

   public final void T(String var1) {
      try {
         String[] var2 = a;
         t6 var4;
         (var4 = vu.d(var2[2], var1)).toString();
         if (!vu.b(var4, this.X)) {
            vo.I(var2[0]);
         } else {
            vo.I(var4.Q(a[1]));
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public final void J() {
      vo.I(a[3]);
   }

   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "TÄ\u000f6Ả\u0004aoẔVz\u0007\f`\u0007zR\\)\u0014\n$";
      int var4 = "TÄ\u000f6Ả\u0004aoẔVz\u0007\f`\u0007zR\\)\u0014\n$".length();
      char var1 = 14;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 28;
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
                        var45 = 11;
                        break;
                     case 1:
                        var45 = 43;
                        break;
                     case 2:
                        var45 = 51;
                        break;
                     case 3:
                        var45 = 70;
                        break;
                     case 4:
                        var45 = 105;
                        break;
                     case 5:
                        var45 = 113;
                        break;
                     default:
                        var45 = 93;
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

                  var2 = "6.4P[vM\u0000&5gjcK\n!0*\"Ỷ%\u0004eỂVI=9ẁ\u007f3]Ỉ qLèj\u001f\u0002 ẒI+gM\bi=ẅb3V\u0007=4VevK";
                  var4 = "6.4P[vM\u0000&5gjcK\n!0*\"Ỷ%\u0004eỂVI=9ẁ\u007f3]Ỉ qLèj\u001f\u0002 ẒI+gM\bi=ẅb3V\u0007=4VevK".length();
                  var1 = 17;
                  var8 = -1;
            }

            var10000 = 98;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
