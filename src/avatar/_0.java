package avatar;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _0 extends _j {
   public static _0 x;
   private static int W;
   private static Image d;
   private static final String[] a;

   public static _0 _0_c() {
      return x == null ? (x = new _0()) : x;
   }

   public final void P() {
      _l.l = false;
      W = 0;
      if (_l.Z != 0) {
         d = _j.p;
      }

      super.P();
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 50:
            I(0);
            return;
         case 51:
            I(1);
         default:
      }
   }

   public final void i() {
      label38: {
         boolean var1 = _j.R();
         if (W > 51) {
            label40: {
               if (_l.Z != 0) {
                  if (_l.Z != 2) {
                     break label40;
                  }

                  d9.d9_P().P();
                  d = null;
                  _l.Z = 0;
                  vo.GU.w();
                  if (!var1) {
                     break label40;
                  }
               }

               if (W == 52) {
                  label41: {
                     _t.o().H();
                     _v.i_v().e();
                     if (!_t.HI) {
                        _t.HI = true;
                        String[] var2 = a;
                        k9.t(var2[2]);
                        k9.J();
                        I(0);
                        if (!var1) {
                           break label41;
                        }
                     }

                     k9.J();
                     _t.o().L();
                     if (_r.E() != vo.GB) {
                        _t.o().P();
                     }

                     d = null;
                  }
               }
            }

            vo.a(a[1]);
            to.m();
            if (!var1) {
               break label38;
            }
         }

         if (_l.Z != 0 && W == 0) {
            d9.d9_P().P();
            d = null;
            _l.Z = 0;
            vo.GU.w();
         }
      }

      ++W;
   }

   private static void I(int var0) {
      vo.e();
      _v.i_v().O[4] = var0;
      _v.i_v().E(0);
      _t.o().L();
      _t.o().P();
      d = null;
   }

   public final void y(Graphics var1) {
      w1.f(0, 0, vo.N, vo.n.getHeight(), 0, var1);
      if (W > 1 && d != null) {
         var1.drawImage(d, vo.N >> 1, vo.m >> 1, 3);
      }

      vo.M(var1);
   }

   static {
      boolean var16 = false;

      String[] var9 = new String[]{
         "/lg.png", // [0]
         "Đang chờ lấy dữ liệu hệ thống", // [1]
         "avatarSV" // [2]
      };
      a = var9;
      long var2 = 4968714058404782120L;
      long var20 = 5759842150950166588L ^ var2;
      var16 = true;
      long var0 = var20;
      W = (int)var0;

      try {
         d = Image.createImage(cx.s() + a[0]);
      } catch (IOException var12) {
         var12.printStackTrace();
      }
   }
}
