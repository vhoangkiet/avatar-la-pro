import javax.microedition.lcdui.Graphics;

final class un extends li {
   private final e6 k;
   private final int X;
   private final y S;
   private static final String a;

   un(String var1, int var2, e6 var3, int var4, y var5) {
      super(var1, 11, var2);
      this.k = var3;
      this.X = var4;
      this.S = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      this.k.Q(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2);
      vo.p.R(var1, String.valueOf(this.S.c), var2 + _z.aJ / 2, var3 + _z.aJ / 2 + 6, 2);
   }

   public final void Z() {
      boolean var1 = _j.R();
      if (_z.aI && this.X == _z.x - _6._z.size()) {
         label16: {
            _z.f();
            _z.k(a + this.k.J);
            _z.k(this.k.w);
            _z.k(cx.J + this.S.c);
            if (this.k.o > 0) {
               _z.k(cx.q + vo.b(this.S.c * this.k.o) + cx.Jd);
               if (!var1) {
                  break label16;
               }
            }

            if (this.k.j > 0) {
               _z.k(cx.q + vo.b(this.S.c * this.k.j) + cx.Jd);
            }
         }

         _z.k(d9.J());
      }

   }

   static {
      a = "ID: ";
                     return;
   }
}
