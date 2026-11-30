package avatar;

import javax.microedition.lcdui.Graphics;

final class l2 extends li {
   private final int H;
   private final int L;
   private final uh Y;

   public l2(String var1, ds var2, int var3, uh var4, int var5) {
      super(var1, var2);
      this.H = var3;
      this.Y = var4;
      this.L = var5;
   }

   public final void Z() {
      if (_z.aI && _z.x - this.L == this.H) {
         _z.f();
         _z.k(cx.BU + this.Y.L);
         _z.k(cx.d + this.Y.D + (this.Y.f == 0 ? cx.Gu : cx.Ji));
      }

   }

   public final void O(Graphics var1, int var2, int var3) {
      k9.J(var1, this.Y.F, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }
}
