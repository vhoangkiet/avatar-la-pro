import javax.microedition.lcdui.Graphics;

final class uy extends li {
   private int O = 0;
   private final y g;
   private static final String a;

   public uy(String var1, hm var2, int var3, y var4) {
      super(var1, var2);
      this.O = var3;
      this.g = var4;
   }

   public final void O(Graphics var1, int var2, int var3) {
      if (this.g.B < 50) {
         t1.q(this.g.B).r(var1, 7, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
         vo.p.R(var1, String.valueOf(this.g.c), var2 + _z.aJ / 2, var3 + _z.aJ / 2 + 6, 2);
      } else {
         var2 += _z.aJ / 2;
         var3 += _z.aJ / 2;
         k9.J(var1, t1.L(this.g.B).O, var2, var3, 3);
         vo.p.R(var1, String.valueOf(this.g.c), var2, var3 + 6, 2);
      }
   }

   public final void Z() {
      if (this.O == _z.x) {
         _z.f();
         _z.k(a + this.g.B);
         _z.k(this.g.C);
         _z.k(cx.J + this.g.c);
         _z.k(cx.q + vo.b(this.g.f[0] * this.g.c) + cx.Jd);
         _z.k(d9.J());
      }

   }

   static {
      a = "ID: ";
                     return;
   }
}
