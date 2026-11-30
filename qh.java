import java.util.Vector;

public final class qh implements hm {
   private static final String[] a;

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      String[] var2 = a;
      var10000.addElement(new li(var2[2], new w7()));
      var1.addElement(new li(var2[3], new db()));
      var1.addElement(new li(var2[0], new tz(this)));
      var1.addElement(new li(var2[1], new l_()));
      __.G().b(var1, 0);
   }

   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "@j1\u0015\u00182Ca|\u0011Vw±\u0006Sằcy?*ǆǒ|j1Ďẋ";
      int var4 = "@j1\u0015\u00182Ca|\u0011Vw±\u0006Sằcy?*ǆǒ|j1Ďẋ".length();
      char var1 = '\t';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 60;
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
                        var45 = 45;
                        break;
                     case 1:
                        var45 = 35;
                        break;
                     case 2:
                        var45 = 100;
                        break;
                     case 3:
                        var45 = 74;
                        break;
                     case 4:
                        var45 = 79;
                        break;
                     case 5:
                        var45 = 46;
                        break;
                     default:
                        var45 = 49;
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

                  var2 = "Ğig\u000b\u008dc2ğá\fĞig\n\u0004Ď\u007f.f&\u001b\u0001";
                  var4 = "Ğig\u000b\u008dc2ğá\fĞig\n\u0004Ď\u007f.f&\u001b\u0001".length();
                  var1 = '\t';
                  var8 = -1;
            }

            var10000 = 35;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
