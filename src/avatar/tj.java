package avatar;

import javax.microedition.lcdui.Graphics;

final class tj extends t_ {
   private final mg p;
   private static final long a;

   tj(mg var1) {
      this.p = var1;
   }

   public final void u(Graphics var1) {
      w1.f(this.p.H * _9.j, this.p.G * _9.j, this.p.n, this.p.v, (int)a, var1);
   }

   public final void Q() {
      if (this.p.G < this.p.J) {
         this.p.H += this.p.I;
         this.p.G += this.p.Y;
         ++this.p.Y;
      } else {
         this.p.I = 0;
         this.p.Y = 0;
      }
   }

   static {
      long var0 = 2278294832587788709L;
      long var10002 = -3229164743501903197L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
