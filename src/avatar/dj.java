package avatar;

import javax.microedition.lcdui.Graphics;

public final class dj extends _9 {
   public static dj Q;
   public final q5 y;
   public static boolean k;
   public wz r;
   private long L;
   public static int W;

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            this.y.M("");
            k = false;
            this.y.F(true);
            return;
         case 1:
            long var3;
            if ((var3 = System.currentTimeMillis()) - this.L < (long)W) {
               return;
            } else if (this.r != null) {
               this.r.T(this.y.L());
               this.y.M("");
               k = false;
               this.y.F(true);
               this.L = var3;
            }
         default:
      }
   }

   public final void V() {
      this.y.M("");
      k = false;
      this.y.F(true);
      if (_l.l && _v.P) {
         _v.P = false;
         _v.i_v().O[4] = 0;
         vo.n.f();
      }

   }

   protected dj() {
      super.X = new li(cx.dp, 0);
      super.g = new li(cx.J_, 1);
      this.y = new q5();
      this.y.E = false;
      this.y.F(true);
      this.Z();
      this.y.R = (vo.N - this.y.D) / 2;
      this.y.z();
      super.J = this.y.c();
   }

   public final void Z() {
      this.y.t = vo.T - vo.y - this.y.A - 5;
      if (_l.l) {
         this.y.t -= 2 * _9.j;
      }

      this.y.D = vo.N - 10;
   }

   public final void G(int var1) {
      if (k) {
         if (e1.X == 1 && var1 == 432) {
            var1 = 119;
         }

         this.y.f(var1);
         if (e1.X > 0) {
            this.y.M(e1.i(this.y.L()));
         }
      }

   }

   public static dj n() {
      return Q == null ? (Q = new dj()) : Q;
   }

   public final void p(int var1, wz var2) {
      if (vo.E == null) {
         if (e1.X == 1 && var1 == 432) {
            var1 = 119;
         }

         this.y.f(var1);
         if (!this.y.L().equals("")) {
            this.r = var2;
            k = true;
         }

         this.Z();
      }

   }

   public final void l() {
      this.y.j();
      if (_l.l && vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }
   }

   public final void y(Graphics var1) {
      label11: {
         boolean var2 = _j.R();
         if (_l.l) {
            _l.R(var1, super.X, super.g, super.J);
            if (!var2) {
               break label11;
            }
         }

         super.y(var1);
      }

      this.y.f(var1);
   }

   static {
      long var2 = 5895117877562914652L;
      long var10002 = 4581715353732722828L ^ var2;
      boolean var10001 = true;
      long var0 = var10002;
      k = false;
      W = (int)var0;
   }
}
