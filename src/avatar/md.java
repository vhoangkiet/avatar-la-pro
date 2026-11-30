package avatar;

import javax.microedition.lcdui.Graphics;

public final class md extends mf {
   public short X;
   public short h;
   public short s;
   public short o;
   public int x;
   private int Q = 0;
   private int a = 0;
   public long C;
   public byte[] q;
   public byte[] J;
   private static final String c;
   private static final long d;

   public final void S() {
      boolean var1 = _j.c();
      if (System.currentTimeMillis() - this.C >= d) {
         if (this.x > 0) {
            --this.x;
            if (this.x == 0) {
               ep.u().W((byte)83);
               ep.u().U();
            }
         }

         this.C = System.currentTimeMillis();
         qs var2;
         if ((var2 = t1.m(this.h)).p > 0 && this.Q == 0) {
            this.Q = var2.p / 3 << 1;
            this.a = var2.s / 2;
            if (this.o > 0) {
               int var4 = tn.W(3) + 3;
               this.q = new byte[var4];
               this.J = new byte[var4];
               int var3 = 0;

               while(var3 < var4) {
                  this.q[var3] = (byte)(tn.W(this.Q - 10) - (this.Q - 10) / 2);
                  this.J[var3] = (byte)(tn.W(this.a - 10) - (this.a - 10) / 2);
                  ++var3;
                  if (!var1) {
                     break;
                  }
               }
            }
         }
      }

   }

   public final void V(Graphics var1) {
      boolean var2 = _j.c();
      if (super.u >= 0 || super.H * mb.P + this.Q / 2 >= qq.W().u && super.H * mb.P - this.Q / 2 <= qq.W().u + vo.N) {
         int var3;
         Graphics var10000;
         short var10001;
         int var10002;
         label43: {
            t1.o(var1, this.h, super.H * mb.P, super.G * mb.P, 33);
            if (this.o > 0 && this.q != null) {
               var3 = 0;

               while(var3 < this.q.length) {
                  var10000 = var1;
                  var10001 = this.s;
                  var10002 = super.H * mb.P + this.q[var3];
                  if (!var2) {
                     break label43;
                  }

                  t1.o(var1, var10001, var10002, super.G * mb.P - (t1.m(this.h).s / 2 + 5) + this.J[var3], 3);
                  ++var3;
                  if (!var2) {
                     break;
                  }
               }
            }

            var3 = t1.m(this.h).s + _9.C;
            if (this.x > 0) {
               var3 += _9.N;
            }

            var10000 = var1;
            var10001 = this.s;
            var10002 = (super.H - 8) * mb.P;
         }

         t1.o(var10000, var10001, var10002, super.G * mb.P - var3, 3);
         vo.GA.R(var1, c + this.X, super.H * mb.P, super.G * mb.P - var3 - _9.C / 2, 0);
         if (this.x > 0) {
            int var4 = this.x / 3600;
            int var5 = (this.x - var4 * 3600) / 60;
            int var6 = this.x - var4 * 3600 - var5 * 60;
            vo.p.R(var1, var4 + ":" + var5 + ":" + var6, (super.H + 3) * mb.P, super.G * mb.P - var3 + vo.GA.n() / 2 + 2 * mb.P, 2);
         }
      }

   }

   static {
      int var4 = 0;

      c = "Lv";
                     long var0 = 4958994370237764012L;
                     long var11 = 4958994370237764164L ^ var0;
                     var4 = -1;
                     d = var11;
   }
}
