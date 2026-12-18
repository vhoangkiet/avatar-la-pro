package avatar;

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
         if (var0.Q(var4[26]).equals(GameMidlet.a_midlet.getAppProperty(var4[6]))) {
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
      String[] var5 = new String[]{
         "get", // [0]
         "eventMatchingNoti", // [1]
         "headNoti", // [2]
         "rotateCode", // [3]
         "updateNoti", // [4]
         "isDraw", // [5]
         "Mod-Version", // [6]
         "rotateName", // [7]
         "Không thể lấy dữ liệu, auto không thể dùng được!", // [8]
         "getDefaultData", // [9]
         "mainNoti", // [10]
         "delayWheel", // [11]
         "isEventSupport", // [12]
         "isAutoLogin", // [13]
         "roamingTime", // [14]
         "listNPC", // [15]
         "listMap", // [16]
         "http://captcha.kietvh.io.vn", // [17]
         "fishMatchingNoti", // [18]
         "eventChat", // [19]
         "k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb", // [20]
         "farmCodeData", // [21]
         "Không thể lấy dữ liệu!", // [22]
         "maxArea", // [23]
         "listMenu", // [24]
         "listBlockUsers", // [25]
         "version" // [26]
      };
      a = var5;
      e = new qk();
   }
}
