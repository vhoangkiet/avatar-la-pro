package avatar;

import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

final class u_ extends li {
   private final y i;
   private final int Z;

   u_(String var1, hm var2, y var3, int var4) {
      super(var1, var2);
      this.i = var3;
      this.Z = var4;
   }

   public final void O(Graphics var1, int var2, int var3) {
      k9.E[this.i.w].M(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }

   public final void Z() {
      if (this.Z == _z.x || _z.A) {
         _z.f();
         _z.k(this.i.C);
         _z.k(cx.d + this.i.f[0] + cx.Jd);
         _z.k(cx.JZ + vo.b(GameMidlet.a_m6.kQ[0]) + cx.Jd);
      }

   }
}
