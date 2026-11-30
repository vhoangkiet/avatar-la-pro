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
      if (GameMidlet.a != 8 && System.currentTimeMillis() - ud.U > kb) {
         sa var10000 = sa.r();
         String[] var4 = ab;
         var10000.o(GameMidlet.a.Y, var4[1]);
         ud.U = System.currentTimeMillis();
      }

      if ((d9.T9 || _o.K() && (_o.s || _o.W)) && System.currentTimeMillis() - d9.TC > (long)(_o.K() ? 500 : 3500) && d9.TM != null) {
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

         if (vo.Z()) {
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

            if (GameMidlet.a == 9 && vo.S(50, 0, 50 * j, 50 * j)) {
               label109: {
                  if (!_v.P) {
                     _v.P = true;
                     _v.i().O[4] = 1;
                     vo.n.f();
                     vo.g.o = true;
                     if (vo.GB != d9.P()) {
                        break label109;
                     }

                     dj.n().r = d9.P();
                     dj.k = true;
                     if (!var1) {
                        break label109;
                     }
                  }

                  _v.P = false;
                  _v.i().O[4] = 0;
                  vo.n.f();
                  if (vo.GB == d9.P()) {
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
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "_2\u000f;9\u000e\u0015ub&\u001e2\u000e\u0006!h&\u001e";
      int var6 = "_2\u000f;9\u000e\u0015ub&\u001e2\u000e\u0006!h&\u001e".length();
      S((_9[])null);
      char var3 = 2;
      int var2 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var2;
            char[] var10003 = var4.substring(var2, var2 + var3).toCharArray();
            int var10004 = var10003.length;
            int var8 = 0;
            byte var17 = 7;
            var10002 = var10003;
            int var10 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 7;
               var10006 = var8;
            } else {
               var17 = 7;
               var10 = var10004;
               if (var10004 <= var8) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 7;
               var10006 = var8;
            }

            while(true) {
               int var32 = var10005[var10006];
               switch (var8 % 7) {
                  case 0:
                     var32 = 119;
                     break;
                  case 1:
                     var32 = 91;
                     break;
                  case 2:
                     var32 = 108;
                     break;
                  case 3:
                     var32 = 98;
                     break;
                  case 4:
                     var32 = 82;
                     break;
                  case 5:
                     var32 = 6;
                     break;
                  default:
                     var32 = 78;
               }

               var10005[var10006] = (char)(var32 ^ var10004 ^ var32);
               ++var8;
               if (var17 == 0) {
                  var10006 = var17;
                  var10005 = var10002;
                  var10004 = var17;
               } else {
                  if (var10 <= var8) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var17;
                  var10006 = var8;
               }
            }
         }

         String var23 = new String(var10002);
         boolean var12 = true;
         var7[var5++] = var23;
         if ((var2 += var3) >= var6) {
            ab = var7;
            long var0 = 811618938199222599L;
            long var16 = 811618938199307991L ^ var0;
            var12 = true;
            kb = var16;
            j = 1;
            F = false;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   public static void S(_9[] var0) {
      V = var0;
   }

   public static _9[] J() {
      return V;
   }
}
