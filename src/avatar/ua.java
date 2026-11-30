package avatar;

import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

final class ua extends li {
   private final wn i;
   private final short Y;
   private final int k;
   private final int w;

   public ua(d9 var1, String var2, n var3, wn var4, short var5, int var6, int var7) {
      super(var2, var3);
      this.i = var4;
      this.Y = var5;
      this.k = var6;
      this.w = var7;
   }

   public final void Z() {
      if (_z.aI && this.k == _z.x) {
         wn var1 = this.i;
         if (this.i.n == -1) {
            var1 = k9.J(this.Y);
         }

         if (var1.n != -1) {
            d9.G(var1);
            _z.f();
            _z.k(var1.m);
            if (this.w == -1) {
               _z.k(vo.x(var1.P[0], var1.P[1], false));
            }

            if (var1.Y == -1) {
               _z.k(cx.Jf[0] + ((wy)var1).l);
            }

            _z.k(cx.JK + GameMidlet.a_m6.F);
            if (d9.x) {
               _z.k(cx.J2 + GameMidlet.a_m6.kQ[3] + " " + cx.C());
            }
         }
      }

   }

   public final void O(Graphics var1, int var2, int var3) {
      wn var4 = this.i;
      if (this.i.n == -1) {
         var4 = k9.J(this.Y);
      }

      if (var4.n != -1) {
         var4.K(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
      }

   }
}
