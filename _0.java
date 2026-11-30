import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _0 extends _j {
   public static _0 x;
   private static int W;
   private static Image d;
   private static final String[] a;

   public static _0 c() {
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

                  d9.P().P();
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
                     _v.i().e();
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
            d9.P().P();
            d = null;
            _l.Z = 0;
            vo.GU.w();
         }
      }

      ++W;
   }

   private static void I(int var0) {
      vo.e();
      _v.i().O[4] = var0;
      _v.i().E(0);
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
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "L.2}{\"\u0003\u001dų#;4+/\fẾb9Ỷrl\u0000Ẍb9:Ọ9D\u000bẅu'cẝ\n\u0004\b\u000244'j>75";
      int var8 = "L.2}{\"\u0003\u001dų#;4+/\fẾb9Ỷrl\u0000Ẍb9:Ọ9D\u000bẅu'cẝ\n\u0004\b\u000244'j>75".length();
      char var5 = 7;
      int var4 = -1;

      while(true) {
         char[] var10002;
         label52: {
            ++var4;
            char[] var10003 = var6.substring(var4, var4 + var5).toCharArray();
            int var10004 = var10003.length;
            int var10 = 0;
            byte var21 = 1;
            var10002 = var10003;
            int var14 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 1;
               var10006 = var10;
            } else {
               var21 = 1;
               var14 = var10004;
               if (var10004 <= var10) {
                  break label52;
               }

               var10005 = var10003;
               var10004 = 1;
               var10006 = var10;
            }

            while(true) {
               int var36 = var10005[var10006];
               switch (var10 % 7) {
                  case 0:
                     var36 = 98;
                     break;
                  case 1:
                     var36 = 67;
                     break;
                  case 2:
                     var36 = 84;
                     break;
                  case 3:
                     var36 = 82;
                     break;
                  case 4:
                     var36 = 10;
                     break;
                  case 5:
                     var36 = 77;
                     break;
                  default:
                     var36 = 101;
               }

               var10005[var10006] = (char)(var36 ^ var10004 ^ var36);
               ++var10;
               if (var21 == 0) {
                  var10006 = var21;
                  var10005 = var10002;
                  var10004 = var21;
               } else {
                  if (var14 <= var10) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var21;
                  var10006 = var10;
               }
            }
         }

         String var27 = new String(var10002);
         boolean var16 = true;
         var9[var7++] = var27;
         if ((var4 += var5) >= var8) {
            a = var9;
            long var2 = 4968714058404782120L;
            long var20 = 5759842150950166588L ^ var2;
            var16 = true;
            long var0 = var20;
            W = (int)var0;

            try {
               d = Image.createImage(cx.s() + a[0]);
               return;
            } catch (IOException var12) {
               var12.printStackTrace();
               return;
            }
         }

         var5 = var6.charAt(var4);
      }
   }
}
