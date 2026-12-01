package avatar;

import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public class _9 {
   public static int j;
   public static int M;
   public static int Y;
   public li X;
   public li g;
   public li J;
   public static byte z;
   public static byte C;
   public static byte U;
   public static byte N;
   public boolean B;
   public static boolean F;
   private static _9[] V;
   private static final String[] ab;
   private static final long kb;

   public void F() {
   }

   public void A(int var1) {
   }

   public void y(Graphics var1) {
      vo.U(var1);
      vo.GU.g(var1, this.X, this.g, this.J);
   }

   public void j(int var1, int var2) {
   }

   public void d(int var1) {
   }

   public void K(int var1, int var2) {
   }

   private void N(li var1) {
      if (var1 != null) {
         vo.r = false;
         vo.G8 = false;
         vo.p();
         this.A(var1);
      }

   }

   public void i() {
   }

   public void l() {
      boolean var1 = _j.R();
      if (GameMidlet.a_int != 8 && System.currentTimeMillis() - ud.U > kb) {
         sa var10000 = sa.r();
         String[] var4 = ab;
         var10000.o(GameMidlet.a_m6.Y, var4[1]);
         ud.U = System.currentTimeMillis();
      }

      if ((d9.T9 || _o.K_bool() && (_o.s || _o.W)) && System.currentTimeMillis() - d9.TC > (long)(_o.K_bool() ? 500 : 3500) && d9.TM != null) {
         d9.c(_o.s ? 100 : 101);
         d9.TC = System.currentTimeMillis();
      }

      if (kn.P && System.currentTimeMillis() - kn.k > (long)(kn.v * 1000)) {
         String[] var2;
         label143: {
            var2 = qu.E(wx.A ? wx.T : kn.D, ab[0]);
            if (vo.GB == _u.G) {
               _u.G.T(var2[kn.t]);
               if (!var1) {
                  break label143;
               }
            }

            sr.S().d(var2[kn.t]);
         }

         if (wx.A) {
            wx.A = false;
            kn.P = false;
         }

         kn.k = System.currentTimeMillis();
         kn.t = ++kn.t % var2.length;
      }

      if (vo.G8) {
         if (vo.g(0, vo.l[0].X, vo.N - 1, vo.y)) {
            switch (vo.GU.E()) {
               case 0:
                  if (vo.O != 0) {
                     break;
                  }

                  this.N(this.X);
                  if (!var1) {
                     break;
                  }
               case 1:
                  if (vo.O != 0) {
                     break;
                  }

                  this.N(this.g);
                  if (!var1) {
                     break;
                  }
               case 2:
                  if (vo.O == 0) {
                     this.N(this.J);
                  }
            }
         }

         if (vo.Z_bool()) {
            if (vo.S(0, 0, 50 * j, 50 * j)) {
               label120: {
                  if (!_v.P) {
                     if (!q5.W) {
                        break label120;
                     }

                     F = true;
                     q5.W = false;
                     if (!var1) {
                        break label120;
                     }
                  }

                  if (F) {
                     q5.W = true;
                  }
               }

               _v.P = !_v.P;
               vo.n.sizeChanged(0, 0);
               vo.G8 = false;
            }

            if (GameMidlet.a_int == 9 && vo.S(50, 0, 50 * j, 50 * j)) {
               label109: {
                  if (!_v.P) {
                     _v.P = true;
                     _v.i_v().O[4] = 1;
                     vo.n.f();
                     vo.g.o = true;
                     if (vo.GB != d9.d9_P()) {
                        break label109;
                     }

                     dj.n().r = d9.d9_P();
                     dj.k = true;
                     if (!var1) {
                        break label109;
                     }
                  }

                  _v.P = false;
                  _v.i_v().O[4] = 0;
                  vo.n.f();
                  if (vo.GB == d9.d9_P()) {
                     dj.k = false;
                  }
               }

               vo.G8 = false;
            }
         }
      }

      if (vo.g(5)) {
         if (this.g != null) {
            vo.p();
            this.A(this.g);
            return;
         }

         if (vo.j == this) {
            this.A(this.X);
            return;
         }
      } else {
         if (vo.g(12)) {
            this.A(this.X);
            return;
         }

         if (vo.F) {
            if (vo.g(13) || vo.P[13]) {
               vo.P[13] = false;
               this.A(this.J);
               return;
            }
         } else if (vo.g(13)) {
            this.A(this.J);
         }
      }

   }

   public final void A(li var1) {
      if (var1 != null) {
         if (var1.s != null) {
            var1.s.l();
            return;
         }

         if (var1.j != null) {
            var1.j.d(var1.I);
            return;
         }

         if (dj.k) {
            dj.n().K(var1.I, var1.v);
            return;
         }

         this.K(var1.I, var1.v);
      }

   }

   static {
      int var12 = 0;

      String[] var7 = new String[]{
         "/n", // [0]
         "Keep connection" // [1]
      };
      ab = var7;
      long var0 = 811618938199222599L;
      long var16 = 811618938199307991L ^ var0;
      var12 = 1;
      kb = var16;
      j = 1;
      F = false;
   }

   public static void S(_9[] var0) {
      V = var0;
   }

   public static _9[] J() {
      return V;
   }
}
