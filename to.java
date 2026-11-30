import java.util.Vector;
import vn.lapro.GameMidlet;

public final class to {
   public static t6 i;
   public static qk e;
   private static final String[] a;

   private to() {
   }

   public static void m() {
      String[] var1 = a;
      dh var0 = new dh(var1[20]);

      try {
         (new Thread(new ka(var1[0], var1[17], var1[9], new sy(var0)))).start();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   static void X(t6 var0) {
      boolean var1;
      label66: {
         i = var0;
         boolean var10000 = _j.R();
         String[] var4 = a;
         vo.B(var0.Q(var4[2]));
         var1 = var10000;
         if (var0.Q(var4[26]).equals(GameMidlet.a.getAppProperty(var4[6]))) {
            vo.s(var0.Q(var4[10]), new tv(var0));
            if (!var1) {
               break label66;
            }
         }

         var4 = a;
         vo.I(var0.Q(var4[4]));
      }

      String[] var8 = a;
      if (var0.G(var8[12])) {
         wx.i = true;
         String[] var2 = qu.E(wx.Z = var0.Q(var8[15]).toLowerCase(), ";");
         int var3 = 0;

         label58: {
            label57: {
               Vector var12;
               while(true) {
                  if (var3 < var2.length) {
                     var12 = wx.h;
                     if (var1) {
                        break;
                     }

                     var12.addElement(var2[var3]);
                     ++var3;
                     if (!var1) {
                        continue;
                     }
                  }

                  var8 = a;
                  var0.Q(var8[5]);
                  var0.Q(var8[18]);
                  wx.L = qu.E(var0.Q(var8[24]), "|");
                  wx.K = var0.O(var8[14]);
                  wx.T = var0.Q(var8[19]);
                  wx.I = var0.G(var8[13]);
                  String[] var6;
                  hx.d = new int[(var6 = qu.E(var0.Q(var8[16]), ",")).length];
                  int var5 = 0;

                  while(var5 < var6.length) {
                     hx.d[var5] = Integer.parseInt(var6[var5]);
                     if (var1) {
                        return;
                     }

                     ++var5;
                     if (var1) {
                        break;
                     }
                  }

                  var8 = a;
                  var2 = qu.E(var0.Q(var8[25]), ",");
                  var3 = 0;
                  if (var3 >= var2.length) {
                     break label57;
                  }

                  var12 = s9.I;
                  break;
               }

               while(true) {
                  var12.addElement(var2[var3]);
                  if (var1) {
                     break label58;
                  }

                  ++var3;
                  if (var1 || var3 >= var2.length) {
                     break;
                  }

                  var12 = s9.I;
               }
            }

            var8 = a;
            wx.x = var0.Q(var8[7]);
            wx.d = var0.O(var8[3]);
            hx.I = var0.O(var8[23]);
            r.I = var0.D(var8[21]);
            _h.Q = var0.O(var8[11]);
         }

         e = var0.V(a[1]);
      }

   }

   static void h() {
      String[] var0 = a;
      vo.I(var0[22]);
      GameMidlet.a(var0[8]);
   }

   static {
      String[] var5 = new String[27];
      int var3 = 0;
      String var2 = "Qsp\u0011S`a\u0018j/\u001bBul\u001fp\u00054Ybm\b^se\u0012P\r\u000e_\nDyp\u0017j\u00079Yra\nCf`\u0017j\u00074Ybm\u0006_e@\u0004\u007f\u0015\u000b{y`[H\u0007\bE\u007fk\u0018\nDyp\u0017j\u00074W{a0}~ð\u0018yB\u000e^ổ$\u001aẻ\u001bZRỹ$\u001awấ\u000f\u001a6e\u0003j\rZ]~ð\u0018yB\u000e^ổ$\u0012ç\f\u001d\u0016ćƴẕ}C\u000eQsp2{\u0004\u001bCzp2\u007f\u0016\u001b\b[wm\u0018P\r\u000e_\nRsh\u0017g5\u0012Ssh\u000e_eA\u0000{\f\u000eect\u0006q\u0010\u000e\u000b_eE\u0003j\r6Yqm\u0018\u000bDye\u001bw\f\u001db\u007fi\u0013\u0007Z\u007fw\u0002P29\u0007Z\u007fw\u0002S\u0003\n\u000f^bp\u0006$MUCf|\u00030\f\u001fB\u0010P\u007fw\u001eS\u0003\u000eU~m\u0018y,\u0015B\u007f\tS`a\u0018j!\u0012Wb ]#J,|\u0005#{'B5G(\u001cplF\u0007u5\u0013CDM\u0006U3HDAc\u0014\fPwv\u001b]\r\u001eSRe\u0002\u007f\u0016}~ð\u0018yB\u000e^ổ$\u001aẻ\u001bZRỹ$\u001awấ\u000f\u0017\u0007[w|7l\u0007\u001b\bZ\u007fw\u0002S\u0007\u0014C";
      int var4 = "Qsp\u0011S`a\u0018j/\u001bBul\u001fp\u00054Ybm\b^se\u0012P\r\u000e_\nDyp\u0017j\u00079Yra\nCf`\u0017j\u00074Ybm\u0006_e@\u0004\u007f\u0015\u000b{y`[H\u0007\bE\u007fk\u0018\nDyp\u0017j\u00074W{a0}~ð\u0018yB\u000e^ổ$\u001aẻ\u001bZRỹ$\u001awấ\u000f\u001a6e\u0003j\rZ]~ð\u0018yB\u000e^ổ$\u0012ç\f\u001d\u0016ćƴẕ}C\u000eQsp2{\u0004\u001bCzp2\u007f\u0016\u001b\b[wm\u0018P\r\u000e_\nRsh\u0017g5\u0012Ssh\u000e_eA\u0000{\f\u000eect\u0006q\u0010\u000e\u000b_eE\u0003j\r6Yqm\u0018\u000bDye\u001bw\f\u001db\u007fi\u0013\u0007Z\u007fw\u0002P29\u0007Z\u007fw\u0002S\u0003\n\u000f^bp\u0006$MUCf|\u00030\f\u001fB\u0010P\u007fw\u001eS\u0003\u000eU~m\u0018y,\u0015B\u007f\tS`a\u0018j!\u0012Wb ]#J,|\u0005#{'B5G(\u001cplF\u0007u5\u0013CDM\u0006U3HDAc\u0014\fPwv\u001b]\r\u001eSRe\u0002\u007f\u0016}~ð\u0018yB\u000e^ổ$\u001aẻ\u001bZRỹ$\u001awấ\u000f\u0017\u0007[w|7l\u0007\u001b\bZ\u007fw\u0002S\u0007\u0014C".length();
      char var1 = 3;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 48;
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
                        var45 = 38;
                        break;
                     case 2:
                        var45 = 52;
                        break;
                     case 3:
                        var45 = 70;
                        break;
                     case 4:
                        var45 = 46;
                        break;
                     case 5:
                        var45 = 82;
                        break;
                     default:
                        var45 = 74;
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
                     e = new qk();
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

                  var2 = "\u001508M\u0013AZ\u001a2\u001eJ4_F\u0007\u000f<9J8B[";
                  var4 = "\u001508M\u0013AZ\u001a2\u001eJ4_F\u0007\u000f<9J8B[".length();
                  var1 = 14;
                  var8 = -1;
            }

            var10000 = 127;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
