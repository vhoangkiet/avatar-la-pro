package avatar;

public final class d4 extends _9 {
   private final int p;
   private int D;
   private int S;
   private String[][] t;
   public byte A = 0;
   private static _j Q;
   public static int T;
   private String[][] k;
   private static int y;
   private String[][] o;
   public static boolean u;
   private static int b;
   private String[][] E;
   public static int i;
   private static short[] n;
   private static short[] w;
   private String[][] d;
   private String[][] L;
   private static int f;
   public static int P;
   private static int c;
   private String[][] I;
   private String[][] H;
   private static byte[] e;
   private static int W;
   private String[][] l;
   public static boolean x;
   private static final byte[] r;
   private static final long a;

   public d4() {
      x = false;
      u = true;
      this.p = (int)a;
      this.S = 0;
      super.g = new li("", new w_(this));
      super.X = new li(cx.W, new tp());
   }

   public final void i() {
   }

   public final void l() {
      if (u) {
         super.l();
      }

      if (u && Q == vo.GB && vo.j == null && vo.Gs == null) {
         if (this.t != null) {
            vo.GS[2] = vo.GS[4] = vo.GS[6] = vo.GS[8] = false;
         }

         if (this.t != null && this.S < this.t.length - 1 && vo.GB != _z.C()) {
            vo.G8 = false;
            vo.W = false;
            vo.r = false;
         }
      }

   }

   private void K() {
      this.D = this.t[this.S].length * _9.z + (_9.M << 1);
      if (this.D < (_9.z << 1) + (_9.M << 1)) {
         this.D = (_9.z << 1) + (_9.M << 1);
      }

   }

   public final void m() {
      if (b == r.length + 1) {
         vo.Gx = null;
         vo.Gh = false;
      } else {
         if (this.E == null) {
            this.E = cx.r();
         }

         Q = _w.wc;
         u = true;
         if (b < r.length) {
            _w.S().o = r[b];
         }

         vo.Gx.r(this.E[b]);
         ++b;
      }
   }

   private void r(String[] var1) {
      this.t = new String[var1.length][];

      for(int var2 = 0; var2 < this.t.length; ++var2) {
         this.t[var2] = vo.GO.K(var1[var2], vo.N - (this.p << 1) - 35 * _9.j);
      }

      this.K();
      u = true;
   }

   public final void C() {
      if (this.d == null) {
         this.d = cx.z();
      }

      Q = d9.q;
      (n = new short[3])[0] = 180;
      n[1] = 312;
      n[2] = 720;
      e = new byte[]{108, 100, 107};
      if (i != 0) {
         if (i == n.length) {
            this.M(288, 150);
            return;
         }

         qq.W().X(n[i] * _9.j, 20 * _9.j);
         qq.T = true;
      }

      if (i != 0) {
         mf var1 = new mf(-9, n[i], 50, 20);
         m9.i.addElement(var1);
         m9.c(m9.i);
      }

      vo.Gx.r(this.d[i]);
      ++i;
   }

   public final void S() {
      if (this.L == null) {
         this.L = cx.G();
      }

      Q = d9.q;
      (n = new short[3])[0] = 865;
      n[1] = 445;
      n[2] = 95;
      e = new byte[]{57, 104, 58, 100, 107};
      if (f != 0) {
         if (f == n.length) {
            this.M(640, 150);
            return;
         }

         qq.W().X(n[f] * _9.j, 20 * _9.j);
         qq.T = true;
         mf var1 = new mf(-9, n[f], 50, 20);
         m9.i.addElement(var1);
         m9.c(m9.i);
      }

      vo.Gx.r(this.L[f]);
      ++f;
   }

   public static boolean t(int var0) {
      if (x) {
         return true;
      } else {
         switch (m9.r) {
            case 9:
               if (i - 1 < e.length && var0 == e[i - 1]) {
                  return true;
               }
               break;
            case 23:
               if (f - 1 < e.length && var0 == e[f - 1]) {
                  return true;
               }
               break;
            case 25:
               if (P <= e.length && var0 == e[P - 1]) {
                  return true;
               }
               break;
            case 57:
               if (y <= e.length && var0 == e[y - 1]) {
                  return true;
               }
         }

         return false;
      }
   }

   public final void U(_j var1) {
      if (this.I == null) {
         this.I = cx.Y();
      }

      Q = var1;
      if (P == 0) {
         n = new short[]{372, -1, -1, 220};
         w = new short[]{25, -1, -1, 25};
         e = new byte[]{52, -1, -1, 24};
      } else if (P == this.I.length) {
         this.M(170, 150);
         return;
      }

      if (P == 1) {
         o();
      }

      mf var2 = new mf(-9, n[P], w[P], 20);
      m9.i.addElement(var2);
      m9.c(m9.i);
      qq.W().X(n[P] * _9.j, 20 * _9.j);
      qq.T = true;
      vo.Gx.r(this.I[P]);
      ++P;
   }

   public final void w() {
      if (this.H == null) {
         this.H = cx.K();
      }

      vo.Gx.r(this.H[c]);
      ++c;
   }

   private void D() {
      boolean var1 = _j.c();
      if (this.l == null) {
         this.l = cx.q();
      }

      Q = _6._s;
      if (W == 0) {
         n = new short[]{(short)(_6.w()._C[0].e * m9.z + 12), (short)(_6._J.e + 12), (short)_6._I, (short)_6.m.H, (short)(_6._A.e + 12)};
         w = new short[]{36, 36, (short)(_6._5 + 15), 36, 36};
      }

      int var2;
      label52: {
         var2 = W;
         if (W < 3) {
            var2 = 0;
            if (var1) {
               break label52;
            }
         }

         if (var2 == 3) {
            var2 = 1;
            if (var1) {
               break label52;
            }
         }

         if (var2 == 4) {
            var2 = 2;
            if (var1) {
               break label52;
            }
         }

         if (var2 == 5) {
            var2 = 3;
            if (var1) {
               break label52;
            }
         }

         if (var2 == 6) {
            var2 = 4;
         }
      }

      if (W < 3 || W == 4 || W == 5) {
         mf var3 = new mf(-9, n[var2], w[var2], 20);
         m9.i.addElement(var3);
         m9.c(m9.i);
      }

      qq.W().X(n[var2] * _9.j, 36 * _9.j);
      qq.T = true;
      vo.Gx.r(this.l[W]);
      ++W;
      _6.w().X = null;
   }

   public final void W(_j var1) {
      if (this.o == null) {
         this.o = cx.p();
      }

      Q = var1;
      if (y == 0) {
         n = new short[]{192};
         e = new byte[]{56};
         mf var2 = new mf(-9, n[y] + 12, 135, 20);
         m9.i.addElement(var2);
         m9.c(m9.i);
         qq.W().X(n[y] + 12, 130 * _9.j);
      } else {
         if (y == this.o.length) {
            this.M(180, 240);
            return;
         }

         qq.T = true;
      }

      vo.Gx.r(this.o[y]);
      ++y;
   }

   public final void H() {
      if (this.k == null) {
         this.k = cx.g();
      }

      Q = d9.q;
      if (T == 0) {
         e = new byte[]{56};
      } else {
         if (T == this.k.length) {
            this.M(170, 170);
            return;
         }

         if (T < 4) {
            n = new short[]{12, 480, 230};
            w = new short[]{110, 110, 12};
            qq.W().X(n[T - 1] * _9.j, w[T - 1] * _9.j);
            qq.T = true;
            mf var1 = new mf(-9, n[T - 1], w[T - 1], 20);
            m9.i.addElement(var1);
            m9.c(m9.i);
         } else {
            qq.T = false;
         }
      }

      vo.Gx.r(this.k[T]);
      ++T;
   }

   private static void o() {
      for(int var0 = 0; var0 < m9.i.size(); ++var0) {
         mb var1;
         if ((var1 = (mb)m9.i.elementAt(var0)).b == 1 && ((mf)var1).u == -9) {
            m9.i.removeElement(var1);
            --var0;
         }
      }

   }

   private void M(int var1, int var2) {
      this.S = 0;
      x = true;
      o();
      mf var3 = new mf(-9, var1, var2, 20);
      m9.i.addElement(var3);
      m9.c(m9.i);
      qq.W().X(var1 * _9.j, var2 * _9.j);
      qq.T = true;
      String[] var4 = cx.i();
      vo.Gx.r(var4);
   }

   public static void L() {
      int var0 = W;
      if (W < 3) {
         var0 = 0;
      } else if (var0 == 3) {
         var0 = 1;
      } else if (var0 == 4) {
         var0 = 2;
      }

      if (var0 < n.length) {
         (vo.Gx = new d4()).D();
      }

   }

   public static void O() {
      vo.Gh = true;
      W = 0;
      P = 0;
      T = 0;
      i = 0;
      b = 0;
      y = 0;
      x = false;
      u = false;
   }

   static void L(d4 var0) {
      boolean var1 = _j.c();
      if (var0.S < var0.t.length - 1) {
         ++var0.S;
         u = true;
         var0.K();
         if (m9.r == 23) {
            if (f == 1 && var0.S == var0.t.length - 1) {
               qq.W().X(n[0], 20);
               qq.T = true;
               mf var2 = new mf(-9, n[f - 1], 50, 20);
               m9.i.addElement(var2);
               m9.c(m9.i);
               return;
            }
         } else if (m9.r == 9 && i == 1 && var0.S == var0.t.length - 1) {
            var0.C();
            return;
         }
      } else if (var0.S == var0.t.length - 1) {
         qq.T = false;
         if (100 == m9.r) {
            vo.Gx = null;
            return;
         }

         if (vo.GB == _w.wc && var0.E != null && b == var0.E.length) {
            var0.m();
            return;
         }

         if (m9.r == 24) {
            if (W == 3 || W == 4 || W == 5 || W == 6) {
               o();
               (vo.Gx = new d4()).D();
               u = true;
               return;
            }

            if (W == 7 && u && !x) {
               var0.M(470, 168);
               return;
            }
         } else {
            label73: {
               if (m9.r == 25) {
                  if (P != var0.I.length - 1) {
                     break label73;
                  }

                  vo.Gx = null;
                  if (var1) {
                     break label73;
                  }
               }

               if (m9.r == 13) {
                  var0.S = 0;
                  if (!x) {
                     var0.H();
                     return;
                  }
               }
            }
         }

         u = false;
      }

   }

   static {
      long var0 = 4416337817739532828L;
      long var10002 = 8526185782694451734L ^ var0;
      boolean var10001 = true;
      a = var10002;
      T = 0;
      y = 0;
      u = false;
      b = 0;
      i = 0;
      f = 0;
      P = 0;
      c = 0;
      W = 0;
      x = false;
      r = new byte[]{3, 7, 4, 1, 5};
   }
}
