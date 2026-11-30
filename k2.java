import java.util.Hashtable;

final class k2 implements hm {
   private static final String[] a;

   k2(l_ var1) {
   }

   public final void l() {
      StringBuffer var1;
      StringBuffer var10000 = var1 = new StringBuffer();
      String[] var3 = a;
      var10000.append(var3[2]);
      var1.append(var3[1]);
      var1.append(var3[4]);
      var1.append(var3[0]);
      var1.append(var3[3]);
      String var5 = var3[5];
      String var2 = var1.toString();
      String var4 = var5;
      _1.G = null;
      _1.Z().G(new Hashtable(), var4, var2, (byte)-1);
      vo.E = _1.Z();
   }

   static {
      String[] var5 = new String[6];
      int var3 = 0;
      String var2 = "D.-&0Q!WlẬ\u001eeġº\u000e {\u0097eRỽ\u001a c\u008d1\u0010,Ỗo-Ổ+XR|F.-:ẚ\u0010*Ǉơc\u0010e^?Ǉờd[eBǨǖnjWŔợtWrƽǖ+Wx\u0019hí[eBǨǖnjW.X7W(cỈ0\u0010;\u0084)#W\u0011Xứ\u0019g-\u0019¥_x\u001chù\u0019\"\u00105Ẩ \u007fǇǤ^?Wte\u009beD0\u001eếxW,D=\u001as-\u0005¤^?WceẼ0\u001cxŦừc\u0010eS«Wkç\u0002O\u0019;à`W)ẗ6WlƽẔ1\u0010;\u0096c-\u0015ǵừ;Wsl\u0002YC.-$$Ex\u001chdW1ẑ7Wảc\u001feD0\u0097neW&Ä6\u0010 y\u001f©\u0010+Ị n\u0084e\\1\u0019k-Ổ+XtWcì\u0014eF¸\u0018 a\u001e+[x\u0005ồdW1ẓ1Wảc\u001feFẙWlíWŔƀẻ\u0014 S)O";
      int var4 = "D.-&0Q!WlẬ\u001eeġº\u000e {\u0097eRỽ\u001a c\u008d1\u0010,Ỗo-Ổ+XR|F.-:ẚ\u0010*Ǉơc\u0010e^?Ǉờd[eBǨǖnjWŔợtWrƽǖ+Wx\u0019hí[eBǨǖnjW.X7W(cỈ0\u0010;\u0084)#W\u0011Xứ\u0019g-\u0019¥_x\u001chù\u0019\"\u00105Ẩ \u007fǇǤ^?Wte\u009beD0\u001eếxW,D=\u001as-\u0005¤^?WceẼ0\u001cxŦừc\u0010eS«Wkç\u0002O\u0019;à`W)ẗ6WlƽẔ1\u0010;\u0096c-\u0015ǵừ;Wsl\u0002YC.-$$Ex\u001chdW1ẑ7Wảc\u001feD0\u0097neW&Ä6\u0010 y\u001f©\u0010+Ị n\u0084e\\1\u0019k-Ổ+XtWcì\u0014eF¸\u0018 a\u001e+[x\u0005ồdW1ẓ1Wảc\u001feFẙWlíWŔƀẻ\u0014 S)O".length();
      char var1 = '#';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 113;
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
                        var45 = 6;
                        break;
                     case 1:
                        var45 = 113;
                        break;
                     case 2:
                        var45 = 124;
                        break;
                     case 3:
                        var45 = 6;
                        break;
                     case 4:
                        var45 = 52;
                        break;
                     case 5:
                        var45 = 65;
                        break;
                     default:
                        var45 = 41;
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

                  var2 = " KHDÀ:\u001d|\u0091\u0006u\u0000!Oẳ\fb\tZǕẳ|GuYẹ\u000b";
                  var4 = " KHDÀ:\u001d|\u0091\u0006u\u0000!Oẳ\fb\tZǕẳ|GuYẹ\u000b".length();
                  var1 = 17;
                  var8 = -1;
            }

            var10000 = 20;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
