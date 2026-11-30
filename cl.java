final class cl implements hm {
   private static final String[] a;

   public final void l() {
      q5[] var2 = new q5[4];
      boolean var10000 = _j.R();
      int var3 = 0;
      boolean var1 = var10000;

      while(true) {
         if (var3 < 4) {
            var2[var3] = new q5();
            if (var1) {
               break;
            }

            ++var3;
            if (!var1) {
               continue;
            }
         }

         var2[0].c(0);
         var2[1].c(2);
         var2[2].c(2);
         var2[3].c(0);
         break;
      }

      String[][] var6 = new String[4][];
      String[] var10003 = new String[2];
      String[] var4 = a;
      var10003[0] = var4[4];
      var10003[1] = "";
      var6[0] = var10003;
      var6[1] = new String[]{var4[0], ""};
      var6[2] = new String[]{var4[2], var4[1]};
      var6[3] = new String[]{var4[3], var4[6]};
      String[][] var5 = var6;
      _a.S().t(var2, var4[5], var5, new li(cx.J8, new p(var2)));
      vo.E = _a.S();
   }

   static {
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = ",Ở6\u0002S\u0001ẕ\u0014I\t\fỞ6\u0002S\u0001ẕ\u0014I\b/\u001bữR\u0018\u0005ẝ\b\n2ẢbFQIĭẸ\u001d%\u00045\u0099,\u0018";
      int var4 = ",Ở6\u0002S\u0001ẕ\u0014I\t\fỞ6\u0002S\u0001ẕ\u0014I\b/\u001bữR\u0018\u0005ẝ\b\n2ẢbFQIĭẸ\u001d%\u00045\u0099,\u0018".length();
      char var1 = '\t';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 38;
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
                        var45 = 71;
                        break;
                     case 1:
                        var45 = 85;
                        break;
                     case 2:
                        var45 = 100;
                        break;
                     case 3:
                        var45 = 4;
                        break;
                     case 4:
                        var45 = 30;
                        break;
                     case 5:
                        var45 = 79;
                        break;
                     default:
                        var45 = 26;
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

                  var2 = "ċĊV?bX»\u000bsfẏ;bv+z`Tb";
                  var4 = "ċĊV?bX»\u000bsfẏ;bv+z`Tb".length();
                  var1 = 7;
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
