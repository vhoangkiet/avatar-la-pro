package avatar;

import javax.microedition.lcdui.Graphics;

final class ux extends li {
   private final e6 e;
   private final int E;

   ux(String var1, int var2, e6 var3, int var4) {
      super(var1, 9, var2);
      this.e = var3;
      this.E = var4;
   }

   public final void O(Graphics var1, int var2, int var3) {
      this.e.Q(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2);
   }

   public final void Z() {
      if (this.E == _z.x) {
         _z.f();
         _z.k(this.e.w);
         _z.k(cx.d + vo.x(this.e.j, this.e.o, false));
      }

   }
}
