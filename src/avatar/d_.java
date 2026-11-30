package avatar;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class d_ extends d1 {
   private String[] t;
   public q5 v = new q5();
   private hm L;
   private Image I;
   private int x;
   private int y;

   public d_() {
      this.v.E = false;
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 120:
            vo.Gs = null;
            return;
         default:
            vo.GB.K(var1, var2);
      }
   }

   public final void U(Image var1) {
      this.I = var1;
      this.y += var1.getHeight();
      this.N();
   }

   public final void N() {
      this.v.R = vo.f - this.v.D / 2;
      this.v.t = vo.m - (vo.m - vo.l[0].X + 5) - this.v.A - 8;
   }

   public final void x(String var1, int var2, int var3) {
      this.g(var1, var3);
      super.g = new li(cx.Jr, var2);
      vo.Gs = this;
      this.v.F(true);
   }

   private void g(String var1, int var2) {
      this.I = null;
      this.x = vo.N - 40;
      this.y = 70 * _9.j;
      if (vo.S.Q(var1) + 20 < this.x) {
         this.x = vo.S.Q(var1) + 20;
      }

      if (this.x < vo.N / 2) {
         this.x = vo.N / 2;
      }

      this.t = vo.S.K(var1, this.x - 20);
      this.v = new q5();
      this.v.E = false;
      this.v.D = this.x - 10;
      this.N();
      this.v.M("");
      this.v.c(var2);
      super.X = new li(cx.dp, 120);
      vo.Gs = this;
   }

   public final void c(String var1, hm var2, int var3) {
      this.g(var1, var3);
      this.L = var2;
      super.g = new li(cx.Jr, this.L);
      vo.Gs = this;
   }

   public final void y(Graphics var1) {
      vo.U(var1);
      vo.GU.b(var1, vo.f - this.x / 2, vo.m - this.y - (vo.m - vo.l[0].X + 5), this.x, this.y, 0);
      boolean var10000 = _j.c();
      int var3 = vo.m - this.y - (vo.m - vo.l[0].X + 5) + (this.y - this.v.A - 8) / 2 - (this.t.length >> 1) * _9.U - _9.U / 2;
      boolean var2 = var10000;
      if (this.I != null) {
         var1.drawImage(this.I, vo.f, this.v.t - this.I.getHeight() / 2 - 5 * _9.j, 3);
         var3 -= this.I.getHeight() / 2;
      }

      int var4 = 0;
      var3 = var3;

      while(true) {
         if (var4 < this.t.length) {
            vo.S.R(var1, this.t[var4], vo.f, var3, 2);
            if (!var2) {
               break;
            }

            ++var4;
            var3 += _9.U;
            if (var2) {
               continue;
            }
         }

         this.v.f(var1);
         break;
      }

      if (_l.l) {
         vo.U(var1);
         vo.GU.F(var1);
         vo.GU.L(var1, super.X, super.g, super.J);
      } else {
         super.y(var1);
      }
   }

   public final void A(int var1) {
      this.v.f(var1);
   }

   public final void l() {
      this.v.j();
      if (this.v.m()) {
         super.J = this.v.c();
      }

      if (_l.l && vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }
   }
}
