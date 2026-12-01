package avatar;

import javax.microedition.lcdui.Graphics;

public final class _a extends _4 {
   public static _a S;
   private q5[] f;
   private String u;
   private final int m;
   private int Z;
   private final int e;
   private int n;
   private int I;
   private int W;
   private String[][] k;

   public static _a S() {
      return S == null ? (S = new _a()) : S;
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            vo.E = null;
            return;
         default:
            vo.GB.K(var1, var2);
      }
   }

   public _a() {
      this.e = 200 + vo.O * 88;
      this.m = (vo.N - this.e) / 2;
   }

   public final void t(q5[] var1, String var2, String[][] var3, li var4) {
      super.X = new li(cx.dp, 0);
      super.g = var4;
      this.u = var2;
      this.f = var1;
      this.k = var3;
      this.n = _j.v + _9.M + _9.U + (var1[0].A << 1) * var1.length + vo.O * 12;
      this.Z = (vo.m - vo.y - this.n) / 2;

      for(int var5 = 0; var5 < var1.length; ++var5) {
         var1[var5].D = this.e - 50 * (vo.O + 1) - vo.S.Q(var3[0][0]);
         var1[var5].R = this.m + this.e - var1[var5].D - 10 * (vo.O + 1);
         var1[var5].t = this.Z + w1.o + _9.M + _9.U + (var1[0].A * var5 << 1);
      }

      this.W = vo.S.Q(var2) + 20 * _9.j;
      if (this.W < 50 + 20 * _9.j) {
         this.W = 50 + 20 * _9.j;
      }

      this.S();
   }

   public final void l() {
      for(int var1 = 0; var1 < this.f.length; ++var1) {
         this.f[var1].j();
      }

      boolean var2 = false;
      if (vo.g(2)) {
         --this.I;
         if (this.I < 0) {
            this.I = this.f.length - 1;
         }

         var2 = true;
      } else if (vo.g(8)) {
         ++this.I;
         if (this.I > this.f.length - 1) {
            this.I = 0;
         }

         var2 = true;
      }

      if (var2) {
         this.S();
      }

      super.l();
   }

   private void S_void() {
      for(int var1 = 0; var1 < this.f.length; ++var1) {
         this.f[var1].F(false);
      }

      this.f[this.I].F(true);
      super.J = this.f[this.I].c();
   }

   public final void A(int var1) {
      for(int var2 = 0; var2 < this.f.length; ++var2) {
         if (this.f[var2].m()) {
            this.f[var2].f(var1);
         }
      }

      super.A(var1);
   }

   public final void y(Graphics var1) {
      vo.U(var1);
      boolean var10000 = _j.R();
      vo.GU.q(var1, this.m, this.Z, this.n, this.e, 0, 0, w1.W().G, this.W, w1.o, 1, 1, w1.W().A, w1.W().z, this.u);
      boolean var2 = var10000;
      int var3 = 0;

      while(true) {
         if (var3 < this.f.length) {
            var1.setClip(this.m + 4 * _9.j, this.Z, this.e - 8 * _9.j, this.n);
            if (var2) {
               break;
            }

            int var4;
            if ((var4 = this.f[var3].R - vo.S.Q(this.k[var3][0]) - 5) > this.m + 4 * _9.j + 5) {
               var4 = this.m + 4 * _9.j + 5;
            }

            byte var5 = 2;
            if (this.k[var3][1].equals("")) {
               var5 = 1;
            }

            int var6 = 0;

            label35: {
               while(var6 < var5) {
                  vo.S.R(var1, this.k[var3][var6], var4, this.f[var3].t + this.f[var3].A / 2 - _9.U * var5 / 2 + _9.U * var6, 0);
                  if (var2) {
                     break label35;
                  }

                  ++var6;
                  if (var2) {
                     break;
                  }
               }

               this.f[var3].f(var1);
               ++var3;
            }

            if (!var2) {
               continue;
            }
         }

         super.y(var1);
         break;
      }

   }
}
