package avatar;

import javax.microedition.lcdui.Graphics;

final class lt extends li {
   private final wn k;
   private final byte i;

   lt(d9 var1, String var2, hm var3, wn var4, byte var5) {
      super(var2, var3);
      this.k = var4;
      this.i = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      this.k.A(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }

   public final void Z() {
      if (this.i == _z.x) {
         d9.G(this.k);
         _z.f();
         String var1 = "";
         _z.k(var1 + this.k.S);
         _z.k(var1 + k9.W(this.k));
         _z.k(cx.d + vo.x(this.k.P[0], this.k.P[1], false));
         _z.k(cx.I + k9.h(this.k));
         _z.k(cx.Jf[0] + d9.e.kW);
      }

   }
}
