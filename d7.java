import javax.microedition.lcdui.Graphics;

public final class d7 extends d1 {
   private final short[] c;
   private final String[] r;
   private int S;
   private final int t;
   private final int n;
   private int a;
   private int v;
   private int W;
   private int e;
   private int i;
   private int h = 0;
   private boolean G = false;
   private int y;
   private int P;
   private int K;
   private int b;
   private static final String d;

   public d7(short[] var1, String[] var2) {
      this.c = var1;
      this.r = var2;
      super.g = new li(cx.Jr, (hm)null);
      this.t = 150 * _9.j;
      this.S = 200 * _9.j;
      this.S = 0;

      for(int var3 = 0; var3 < var2.length; ++var3) {
         int var4;
         if ((var4 = vo.S.Q(var2[var3]) + 40 * _9.j) > this.S) {
            this.S = var4;
         }
      }

      this.n = _9.C + 5 * _9.j;
      this.i = var1.length * this.n - (this.t - 10 * _9.j);
      if (this.i < 0) {
         this.i = 0;
      }

   }

   public final void l() {
      ++this.P;
      boolean var10000 = _j.c();
      boolean var2 = false;
      boolean var1 = var10000;
      if (vo.r && vo.S((vo.N - this.S) / 2, (vo.m - this.t) / 2, this.S, this.t) && !this.G) {
         this.h = this.v;
         this.G = true;
         this.y = 0;
      }

      if (this.G) {
         int var3 = vo.Z();
         if (vo.W) {
            if (vo.v % 3 == 0) {
               this.b = vo.D;
               this.K = this.P;
            }

            this.a = this.h + var3;
            this.y = 0;
            if (this.a < 0 || this.a > this.i) {
               this.a = this.h + var3 / 2;
            }

            this.v = this.a;
         }

         if (vo.G8) {
            this.G = false;
            int var4 = this.P - this.K;
            int var5;
            if (tn.h(var5 = this.b - vo.D) > 40 && var4 < 10 && this.a > 0 && this.a < this.i) {
               this.y = var5 / var4 * 10;
            }

            this.K = -1;
            if (Math.abs(var3) < 10) {
               this.a = this.h + var3;
            }
         }
      }

      label106: {
         if (vo.GS[2]) {
            this.a -= _9.C;
            var2 = true;
            if (var1) {
               break label106;
            }
         }

         if (vo.GS[8]) {
            var2 = true;
            this.a += _9.C;
         }
      }

      if (var2) {
         if (this.a < 0) {
            this.a = 0;
         }

         if (this.a > this.i) {
            this.a = this.i;
         }
      }

      label123: {
         if (this.y != 0) {
            if (this.v < 0 || this.v > this.i) {
               this.y -= this.y / 4;
               this.v += this.y / 20;
               if (this.y / 10 <= 1) {
                  this.y = 0;
               }
            }

            label125: {
               if (this.v < 0) {
                  if (this.v >= -this.t / 2) {
                     break label125;
                  }

                  this.v = -this.t / 2;
                  this.a = 0;
                  this.y = 0;
                  if (var1) {
                     break label125;
                  }
               }

               if (this.v > this.i) {
                  if (this.v >= this.i + this.t / 2) {
                     break label125;
                  }

                  this.v = this.i + this.t / 2;
                  this.a = this.i;
                  this.y = 0;
                  if (var1) {
                     break label125;
                  }
               }

               this.v += this.y / 10;
            }

            this.a = this.v;
            this.y -= this.y / 10;
            if (this.y / 10 != 0) {
               break label123;
            }

            this.y = 0;
            if (var1) {
               break label123;
            }
         }

         if (this.v < 0) {
            this.a = 0;
            if (var1) {
               break label123;
            }
         }

         if (this.v > this.i) {
            this.a = this.i;
         }
      }

      if (this.v != this.a) {
         this.e = this.a - this.v << 2;
         this.W += this.e;
         this.v += this.W >> 4;
         this.W &= 15;
      }

      super.l();
   }

   public final void y(Graphics var1) {
      vo.GU.q(var1, (vo.N - this.S) / 2, (vo.T - this.t) / 2 - (w1.o + 3 * _9.j), this.t + w1.o + 3 * _9.j, this.S, 0, 0, w1.W().G, w1.W().t, w1.o, 1, 1, w1.W().A, w1.W().z, d);
      vo.U(var1);
      var1.translate((vo.N - this.S) / 2, (vo.T - this.t) / 2);
      var1.setClip(0, 5 * _9.j, this.S, this.t - 10 * _9.j);
      var1.translate(0, -this.v);

      for(int var2 = 0; var2 < this.c.length; ++var2) {
         k9.J(var1, this.c[var2], 15 * _9.j, 15 * _9.j + var2 * this.n, 3);
         vo.S.R(var1, this.r[var2], 35 * _9.j, 15 * _9.j + var2 * this.n - _9.C / 2, 0);
      }

      super.y(var1);
   }

   static {
      d = "Lịch sử";
                     return;
   }
}
