package avatar;

import javax.microedition.lcdui.Graphics;

final class lu extends li {
   private final y e;
   private final int g;

   lu(String var1, int var2, y var3, int var4) {
      super(var1, 12, var2);
      this.e = var3;
      this.g = var4;
   }

   public final void O(Graphics var1, int var2, int var3) {
      t1.q(this.e.B).r(var1, 7, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }

   public final void Z() {
      if (this.g == _z.x) {
         _z.f();
         _z.k(this.e.C);
         _z.k(cx.J + this.e.c);
      }

   }
}
