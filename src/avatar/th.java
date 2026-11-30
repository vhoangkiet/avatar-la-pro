package avatar;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class th {
   private int o;
   private int D;
   private int K;
   private int T;
   private int B;
   private static byte k;
   private static byte x;
   public static ta t;
   public static boolean i;
   private static boolean Q;
   private Image R;
   private static final String[] a;
   private static final long b;

   public final void b(byte var1) {
      if (!i && GameMidlet.a_m6.w != -1) {
         String[] var2 = a;
         cs.F(var2[0]);
         this.R = cs.r(var2[1]);
         cs.V();
         x = var1;
         if (var1 == 1) {
            qq.W().u = qq.W().j = t.e * _9.j - vo.f - 300;
         }

         this.D = m9.Q * m9.z + (vo.O != 0 ? vo.y : 0) / _9.j + 20 * _9.j;
         this.o = t.e + 300;
         this.K = this.T = 15;
         this.B = 0;
         k = 1;
         i = true;
         GameMidlet.a_m6.B((byte)-1);
         qq.n = true;
         Q = false;
         if (x == 1) {
            GameMidlet.a_m6.Z = true;
         }
      }

   }

   public final void d() {
      boolean var1 = _j.c();
      if ((k == 1 && x == 1 || k == -1 && x == -1) && x == -1 && !Q) {
         sa.r().D(8);
         GameMidlet.a_m6.Z = true;
         Q = true;
      }

      this.o -= this.K;
      this.B += tn.h(this.T - this.K / 2);
      if (this.B >= 20) {
         this.B = 0;
         this.K -= k;
         if (this.K == 0) {
            k = -1;
            this.T = (int)b;
            GameMidlet.a_m6.f(this.o, t.X);
            GameMidlet.a_m6.B((byte)0);
            qq.n = false;
            GameMidlet.a_m6.Z = false;
            if (vo.Gh && w9.g().O()) {
               label68: {
                  if (m9.r == 9) {
                     (vo.Gx = new d4()).C();
                     if (var1) {
                        break label68;
                     }
                  }

                  if (x == 1 && m9.r == 25) {
                     (vo.Gx = new d4()).U(d9.q);
                     if (var1) {
                        break label68;
                     }
                  }

                  if (m9.r == 13 && d4.T < 8) {
                     (vo.Gx = new d4()).H();
                     if (var1) {
                        break label68;
                     }
                  }

                  if (x == 1 && m9.r == 23) {
                     (vo.Gx = new d4()).S();
                  }
               }
            }
         }
      }

      if ((this.o + 58) * _9.j < qq.W().u) {
         i = false;
         if (x == -1) {
            vo.e();
         }
      }

   }

   public final void G(Graphics var1) {
      int var2 = 0;
      if (this.K > 1) {
         var2 = vo.v % 6 < 3 ? 1 : 0;
      }

      var1.drawImage(this.R, this.o * _9.j, (this.D + var2) * _9.j - this.R.getHeight(), 17);
   }

   static {
      int var12 = 0;

      String[] var7 = new String[]{
         "/home.av", // [0]
         "839" // [1]
      };
      a = var7;
      long var0 = 6762255019372893500L;
      long var16 = 842728842015724852L ^ var0;
      var12 = true;
      b = var16;
      i = false;
      Q = false;
   }
}
