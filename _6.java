import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _6 extends _j {
   public static _6 _s;
   public static int _v;
   private String _w;
   public static Vector _h;
   private static Vector _n;
   public static Vector _2;
   public static Vector _f;
   public static Vector _z;
   public static Vector W;
   public static Vector _r;
   public static Vector _S;
   public static final Vector[] _E;
   public static Image[] _N;
   public static String _4;
   public static Image t;
   public static Image _Q;
   public static Image d;
   public static t _W;
   public static t r;
   public static t _c;
   public static t _d;
   public static t _b;
   public static t G;
   public ta[] _C;
   public static int _K;
   public static int l;
   private final short[] _6 = new short[]{33, 34, 35, 36, 37};
   private final short[] _T = new short[]{33, 120, 121, 122, 123};
   private final short[] _q = new short[]{33, 126, 127, 128, 129};
   private final Vector _y;
   public static boolean _H;
   public static boolean _e;
   public static ta _L;
   public static ta c;
   public static ta _J;
   public static ta _A;
   public static byte Q;
   public static byte I;
   private ta P;
   private int _Z;
   public static int _o;
   public static int __;
   private int _7;
   private long b;
   private long _X;
   private static int u;
   private static final byte[][] _B;
   private static li _0;
   private static li e;
   private static li _p;
   private static li a;
   private static li _8;
   private static li _G;
   public static md m;
   public final Vector _Y;
   private boolean _a;
   private boolean _9;
   public static int L;
   mq s;
   private long o;
   public static boolean Z;
   private boolean w;
   private final Vector _R;
   private boolean _P;
   private int _m;
   public static byte _g;
   public static byte _x;
   public static byte S;
   public static boolean x;
   public static int O;
   public static int _D;
   public static int _U;
   public static short q;
   private boolean A;
   private int _O;
   public static int _I;
   public static int _5;
   private static final String[] f;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long[] gb;
   private static final Long[] hb;

   public static _6 w() {
      try {
         if (_s == null) {
            _s = new _6();
         }
      } catch (NumberFormatException var0) {
         throw a(var0);
      }

      return _s;
   }

   public final void P() {
      super.P();
   }

   public static void T() {
      if (_b == null) {
         String[] var1 = f;
         cs.F(var1[26]);
         t = cs.r(var1[12]);
         _b = t.j(var1[20], 24 * _9.j, 24 * _9.j);
         _W = t.j(var1[41], 16 * _9.j, 16 * _9.j);
         (_N = new Image[2])[0] = cs.r("w");
         _N[1] = cs.r("g");
         r = t.j(var1[45], 13 * _9.j, 9 * _9.j);
         _c = t.j("m", 27 * _9.j, 17 * _9.j);
         _d = t.j(var1[62], 13 * _9.j, 13 * _9.j);
         d = cs.r(var1[35]);
         cs.V();
      }

   }

   public final void F() {
      _0 = new li(cx.dZ, 0);
      e = new li(cx.Gi, 7);
      _p = new li((String)null, 2);
      a = new li((String)null, 3);
      super.X = e;
   }

   public _6() {
      short[] var10000 = new short[]{33, 130, 131, 132, 133};
      this._y = new Vector();
      this._Y = new Vector();
      this._a = false;
      this._9 = false;
      this.o = c(28571, 3373068209678235479L);
      this._R = new Vector();
      this._P = false;
      this._m = 0;
      this.A = true;
      this._O = 0;
      _E[0] = new Vector();
      _E[1] = new Vector();
      this.F();
      String[] var1 = f;
      cs.F(var1[50]);
      _Q = cs.r(var1[57]);
      G = t.j(var1[0], 9 * _9.j, 13 * _9.j);
      cs.V();
      this.g();
      T();
      _8 = new li(cx.J8, 8);
      _G = new li(cx.JF, 9);
      new li(cx.JF, 16, this);
      new li(cx.dp, 18, this);
   }

   public static int Q(int param0) {
      // $FF: Couldn't be decompiled
   }

   private void v() {
      // $FF: Couldn't be decompiled
   }

   private void g() {
      this._Y.addElement(d9.P().TV);
      li var1 = new li(cx.JR, 20);
      this._Y.addElement(var1);
   }

   private void j() {
      Vector var1 = new Vector();

      for(int var2 = 0; var2 < _n.size(); ++var2) {
         y var3;
         y var10000 = var3 = (y)_n.elementAt(var2);

         try {
            if (t1.q(var10000.B) != null) {
               var1.addElement(new u7(var3.C + "(" + var3.c + ")", var2, var3));
            }
         } catch (NumberFormatException var4) {
            throw a(var4);
         }
      }

      i(var1);
   }

   public final void h() {
      vo.e();
      sa.r().D(8);
   }

   private void c() {
      // $FF: Couldn't be decompiled
   }

   public static void e(String var0) {
      Vector var1;
      (var1 = new Vector()).addElement(new li(cx.Gu, 51));
      var1.addElement(new li(cx.Ji, 52));
      var1.addElement(vo.Gp);
      vo.b(var0, var1);
   }

   private void Z(hm var1) {
      try {
         if (Q != -1) {
            this._y.addElement(var1);
            return;
         }
      } catch (NumberFormatException var2) {
         throw a(var2);
      }

      var1.l();
   }

   private boolean T(int var1, int var2) {
      boolean var3 = false;
      int var4 = 0;

      while(var4 < _2.size()) {
         e6 var5;
         e6 var10000 = var5 = i(((y)_2.elementAt(var4)).B);

         label34: {
            try {
               if (var10000.Y == 0 && var5.l == var2) {
                  break label34;
               }
            } catch (NumberFormatException var7) {
               throw a(var7);
            }

            ++var4;
            continue;
         }

         this.Z(new qm(this, var5, var1));
         var3 = true;
         break;
      }

      try {
         if (!var3) {
            vo.I(cx.GI);
         }

         return var3;
      } catch (NumberFormatException var6) {
         throw a(var6);
      }
   }

   private void p(mu param1) {
      // $FF: Couldn't be decompiled
   }

   public static void i(Vector var0) {
      int var1 = m9.z * _9.j;
      if (vo.K) {
         var1 += var1 / 3;
      }

      __.G().p(var0, vo.f, var1, var1);
   }

   public final void d(int var1) {
      label124: {
         label123: {
            label122: {
               label121: {
                  label120: {
                     label119: {
                        label118: {
                           label117: {
                              label116: {
                                 label115: {
                                    label114: {
                                       label113: {
                                          label112: {
                                             label111: {
                                                label110: {
                                                   label109: {
                                                      label108: {
                                                         label107: {
                                                            label106: {
                                                               label105: {
                                                                  label126: {
                                                                     try {
                                                                        switch (var1) {
                                                                           case 0:
                                                                              vo.h(cx.n, 1, this);
                                                                              return;
                                                                           case 1:
                                                                              break label124;
                                                                           case 2:
                                                                              break;
                                                                           case 3:
                                                                              break label123;
                                                                           case 4:
                                                                              break label122;
                                                                           case 5:
                                                                              break label121;
                                                                           case 6:
                                                                              break label120;
                                                                           case 7:
                                                                              break label119;
                                                                           case 8:
                                                                              break label118;
                                                                           case 9:
                                                                              break label117;
                                                                           case 10:
                                                                              break label116;
                                                                           case 11:
                                                                              break label115;
                                                                           case 12:
                                                                              break label114;
                                                                           case 13:
                                                                              break label113;
                                                                           case 14:
                                                                              break label112;
                                                                           case 15:
                                                                              break label111;
                                                                           case 16:
                                                                              break label110;
                                                                           case 17:
                                                                              break label109;
                                                                           case 18:
                                                                              break label108;
                                                                           case 19:
                                                                              break label107;
                                                                           case 20:
                                                                              break label106;
                                                                           case 21:
                                                                              break label105;
                                                                           case 22:
                                                                              break label126;
                                                                           default:
                                                                              return;
                                                                        }
                                                                     } catch (NumberFormatException var2) {
                                                                        throw a(var2);
                                                                     }

                                                                     _z.C().h();
                                                                     if (_U == 0) {
                                                                        ep var5;
                                                                        (var5 = ep.u()).W((byte)92);
                                                                        var5.U();
                                                                        return;
                                                                     }

                                                                     ep.u().n(0);
                                                                     return;
                                                                  }

                                                                  this.G();
                                                                  return;
                                                               }

                                                               r.c().A(false);
                                                               return;
                                                            }

                                                            super.X = null;
                                                            return;
                                                         }

                                                         ep var3;
                                                         (var3 = ep.u()).W((byte)98);
                                                         var3.U();
                                                         return;
                                                      }

                                                      w().M();
                                                      return;
                                                   }

                                                   ep var4;
                                                   (var4 = ep.u()).W((byte)95);
                                                   var4.U();
                                                   return;
                                                }

                                                ep.u().F(0);
                                                return;
                                             }

                                             _c.R().A(true);
                                             return;
                                          }

                                          ep.u().Q(1, 2);
                                          return;
                                       }

                                       ep.u().Q(1, 1);
                                       return;
                                    }

                                    vo.U(cx.Gt, new eq());
                                    return;
                                 }

                                 ep.u().n(1);
                                 return;
                              }

                              ep.u().o(1, 2);
                              return;
                           }

                           ep.u().o(1, 1);
                           return;
                        }

                        ep.u().v((int)1);
                        return;
                     }

                     ep.u().e(1);
                     return;
                  }

                  ep.u().U(1, 1);
                  return;
               }

               ep.u().U(1, 0);
               return;
            }

            ep.u().T(1, 1);
            return;
         }

         ep.u().T(1, 0);
         return;
      }

      ep.u().G((short)-1);
      _z.C().h();
   }

   public final void j(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private void c(int var1) {
      (new Thread(new cg(this, var1))).start();
   }

   public final void O(mq param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public final void C(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private void t() {
      Vector var1 = new Vector();

      for(int var2 = 0; var2 < _n.size(); ++var2) {
         y var3;
         y var10000 = var3 = (y)_n.elementAt(var2);

         try {
            if (t1.q(var10000.B) != null) {
               var1.addElement(new ly(var3.C + "(" + var3.c + ")", var2, var3));
            }
         } catch (NumberFormatException var4) {
            throw a(var4);
         }
      }

      i(var1);
   }

   public static boolean F(short param0, int param1) {
      // $FF: Couldn't be decompiled
   }

   private static void f() {
      try {
         if (GameMidlet.a.Y != _v) {
            vo.I(f[7]);
            return;
         }
      } catch (NumberFormatException var4) {
         throw a(var4);
      }

      boolean var0 = false;

      for(int var1 = 0; var1 < _h.size(); ++var1) {
         mu var2;
         (var2 = (mu)_h.elementAt(var1)).O = false;
         if (var2.Z == 5) {
            var0 = true;
            ep.u().n(_v, var1);
         }

         try {
            if (!var0) {
               vo.I(f[4]);
            }
         } catch (NumberFormatException var3) {
            throw a(var3);
         }
      }

   }

   public static void W() {
      // $FF: Couldn't be decompiled
   }

   private static void Q(int param0) {
      // $FF: Couldn't be decompiled
   }

   static void f(_6 param0) {
      // $FF: Couldn't be decompiled
   }

   static void Z(_6 var0, int var1) {
      Q(var1);
   }

   static void J(_6 param0, int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   static void f(_6 param0, int param1, int param2, int param3) {
      // $FF: Couldn't be decompiled
   }

   public static void r(int param0) {
      // $FF: Couldn't be decompiled
   }

   private void q(int var1) {
      __ = 0;
      super.X = new li(cx.J8, 5);
      super.J = null;
      qq.T = true;
      super.g = null;
      this._a = true;
      L = var1;
   }

   private void O(e6 var1, short var2, mq var3) {
      this.Z(new k(this, var1, var2, var3));
   }

   protected final void O(y var1, int var2) {
      byte var10000;
      label56: {
         try {
            if (GameMidlet.a.r == 0) {
               var10000 = 1;
               break label56;
            }
         } catch (NumberFormatException var12) {
            throw a(var12);
         }

         var10000 = -1;
      }

      byte var3 = var10000;
      int var4 = _E[var2].size();

      try {
         if (var1.c - var4 <= 0) {
            vo.I(cx.m);
            return;
         }
      } catch (NumberFormatException var11) {
         throw a(var11);
      }

      int var5 = 0;

      while(true) {
         try {
            if (var5 >= 3 || var5 >= var1.c - var4) {
               return;
            }
         } catch (NumberFormatException var10) {
            throw a(var10);
         }

         mg var6 = new mg(GameMidlet.a.H, GameMidlet.a.G - 40);
         e6 var7 = i(var1.B);
         var6.C = var1.B;
         var6.n = var6.v = 2;
         var6.Y = -(4 + tn.W(3));
         var6.I = var3 * (2 + tn.W(3));
         int var8 = GameMidlet.a.G - 20;
         var6.J = var8 + tn.W(4) * 5;
         if (var7.Y == 4) {
            int var13 = m9.d(GameMidlet.a.H, GameMidlet.a.G + 23);

            try {
               if (m9.d[var13] == 14) {
                  var6.J = 50 + tn.W(50);
                  var6.I = var3 * tn.W(3);
               }
            } catch (NumberFormatException var9) {
               throw a(var9);
            }
         }

         var6.K = new tj(var6);
         _E[var2].addElement(var6);
         m9.F.addElement(var6);
         ++var5;
      }
   }

   public static void J(int var0, int var1, mu var2, mq var3) {
      try {
         if (m9.r == 25 || var0 == var1) {
            return;
         }
      } catch (NumberFormatException var6) {
         throw a(var6);
      }

      String var4 = "";
      if (var1 - var0 > 0) {
         var4 = var4 + "+";
      }

      int var5;
      int var7;
      if (var2 != null) {
         var5 = var2.x * m9.z + m9.z / 2;
         var7 = var2.W * m9.z - m9.z / 2;
      } else {
         var5 = var3.H;
         var7 = var3.G - 30;
      }

      vo.V(var4 + (var1 - var0), var5, var7, 0, -1);
   }

   private void C() {
      if (GameMidlet.a.Y == _v) {
         int var1 = this.q(_L.e, _L.X);
         GameMidlet.a.getClass();
         ep.u().n(_v, var1);
      }

   }

   private static void A(int var0, int var1) {
      try {
         if (vo.Gh) {
            d4.L();
         }
      } catch (NumberFormatException var2) {
         throw a(var2);
      }

      y var3 = (y)_n.elementAt(var0);
      ep.u().B(_v, var1, var3.B);
   }

   private int q(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private void q(byte var1, int var2) {
      label20: {
         try {
            _o = var2;
            Q = var1;
            GameMidlet.a.M = -1;
            GameMidlet.a.kr = -1;
            GameMidlet.a.kd = -1;
            if (Q == 4) {
               this.P = new ta(m9.u.H / m9.z, m9.u.G / m9.z);
               break label20;
            }
         } catch (NumberFormatException var3) {
            throw a(var3);
         }

         this.P = new ta(_L.e, _L.X);
      }

      GameMidlet.a.h = this.P.X * m9.z + m9.z / 2;
      GameMidlet.a.V = this.P.e * m9.z;
      if (GameMidlet.a.r == 2) {
         m6 var4;
         (var4 = GameMidlet.a).V = var4.V + m9.z;
      }

   }

   private void N() {
      // $FF: Couldn't be decompiled
   }

   public final void i() {
      // $FF: Couldn't be decompiled
   }

   private void I() {
      // $FF: Couldn't be decompiled
   }

   private void J() {
      try {
         if (_H) {
            this.j(10, -1);
            return;
         }
      } catch (NumberFormatException var3) {
         throw a(var3);
      }

      if (this._y.size() > 0) {
         hm var1;
         (var1 = (hm)this._y.elementAt(0)).l();
         this._y.removeElement(var1);
      } else {
         try {
            if (this._9) {
               this.m();
            }

         } catch (NumberFormatException var2) {
            throw a(var2);
         }
      }
   }

   private void e() {
      // $FF: Couldn't be decompiled
   }

   public final void l() {
      // $FF: Couldn't be decompiled
   }

   private void m() {
      try {
         if (this._R.size() <= 0 || L == -1) {
            return;
         }
      } catch (NumberFormatException var3) {
         throw a(var3);
      }

      this.w = true;
      ta var1 = (ta)this._R.elementAt(0);

      try {
         if (GameMidlet.a.kO == null) {
            m9.g = new ta();
            GameMidlet.a.w();
         }
      } catch (NumberFormatException var2) {
         throw a(var2);
      }

      m9.g.e = var1.e * 24 - 24;
      m9.g.X = var1.X * 24 + 12;
      GameMidlet.a.M = b(28420, 6184011834870503403L);
      GameMidlet.a.k_ = -1;
      GameMidlet.a.V = GameMidlet.a.H;
      GameMidlet.a.h = GameMidlet.a.G;
      GameMidlet.a.x = m9.g;
      GameMidlet.a.W();
   }

   public final void y(Graphics param1) {
      // $FF: Couldn't be decompiled
   }

   public final void v(Graphics param1) {
      // $FF: Couldn't be decompiled
   }

   public static void x(Vector var0, Vector var1, Vector var2, Vector var3, byte var4, boolean var5) {
      _n = var0;
      _e = var5;
      _g = (byte)var4;
      int var9 = _n.size();

      for(int var10 = 0; var10 < var9; ++var10) {
         k7 var6;
         y var12;
         k7 var10000 = var6 = t1.q((var12 = (y)_n.elementAt(var10)).B);

         try {
            if (var10000 != null) {
               var12.C = var6.H;
            }
         } catch (NumberFormatException var8) {
            throw a(var8);
         }
      }

      _z = var1;
      var4 = 0;

      try {
         while(var4 < _z.size()) {
            k((y)_z.elementAt(var4));
            ++var4;
         }
      } catch (NumberFormatException var7) {
         throw a(var7);
      }

      _2 = var2;
      _f = var3;
   }

   private static void k(y param0) {
      // $FF: Couldn't be decompiled
   }

   public static e6 i(int var0) {
      for(int var1 = 0; var1 < t1.o.size(); ++var1) {
         e6 var2;
         e6 var10000 = var2 = (e6)t1.o.elementAt(var1);

         try {
            if (var10000.J == var0) {
               return var2;
            }
         } catch (NumberFormatException var3) {
            throw a(var3);
         }
      }

      return null;
   }

   public static void t(y param0, int param1, int param2, int param3) {
      // $FF: Couldn't be decompiled
   }

   public final void K(int param1, Vector param2, Vector param3, byte param4, byte param5, short param6, int param7) {
      // $FF: Couldn't be decompiled
   }

   public static int S() {
      int var0 = 0;

      for(int var1 = 0; var1 < _S.size(); ++var1) {
         mq var2;
         if (!((var2 = (mq)_S.elementAt(var1)) instanceof mo)) {
            w();
            var0 += R(var2.A);
         }
      }

      return var0;
   }

   public static int t() {
      int var0 = 0;

      for(int var1 = 0; var1 < _S.size(); ++var1) {
         mq var2;
         if ((var2 = (mq)_S.elementAt(var1)) instanceof mo) {
            w();
            var0 += h(var2.A);
         }
      }

      return var0;
   }

   public static int R(int param0) {
      // $FF: Couldn't be decompiled
   }

   public static int h(int param0) {
      // $FF: Couldn't be decompiled
   }

   private static void M(int var0, ta var1, byte var2, int var3, Vector var4) {
      int var5 = 0;

      for(int var6 = 0; var6 < _S.size(); ++var6) {
         mq var7;
         ul var8;
         ul var10000 = var8 = t1.L((var7 = (mq)_S.elementAt(var6)).A);

         try {
            if (var10000.Q != var0 || var8.O == -1) {
               continue;
            }
         } catch (NumberFormatException var11) {
            throw a(var11);
         }

         boolean var13 = false;
         int var9 = 0;

         label37: {
            while(true) {
               try {
                  if (var9 >= var4.size()) {
                     break label37;
                  }

                  if (((ta)var4.elementAt(var9)).A == var7.A) {
                     break;
                  }
               } catch (NumberFormatException var10) {
                  throw a(var10);
               }

               ++var9;
            }

            var13 = true;
         }

         if (!var13) {
            var9 = var1.e + var5 * 24;
            var4.addElement(new ta(var9, var1.X, var7.A));
            int var12 = m9.d(var9, var1.X);
            m9.A[var12] = (short)var2;
            m9.G(var3, var9, var1.X);
            ++var5;
         }
      }

   }

   public static void a() {
      // $FF: Couldn't be decompiled
   }

   public final void Z(int var1, int var2) {
      try {
         if (m9.r != 24 && m9.r != 53) {
            return;
         }
      } catch (NumberFormatException var5) {
         throw a(var5);
      }

      y var3;
      if ((var3 = y.w(_n, var2)) != null) {
         mu var6;
         mu var10000 = var6 = (mu)_h.elementAt(var1);

         try {
            var10000.V = var2;
            this.I(var6, 4);
            m9.d[var6.W * m9.h + var6.x] = var6.f;
            var6.Z = 0;
            var6.y = false;
            var6.A = false;
            var6.B = 0;
            var6.X = 0L;
            var6.C = (byte)b(20493, 8606540401168984298L);
            var6.m = 0;
            --var3.c;
            if (var3.c <= 0) {
               _n.removeElement(var3);
            }
         } catch (NumberFormatException var4) {
            throw a(var4);
         }
      }

   }

   public final void X(int param1) {
      // $FF: Couldn't be decompiled
   }

   public final void I(mu var1, int var2) {
      try {
         if (var1.j == 2) {
            var1.f = this._T[var2];
            return;
         }
      } catch (NumberFormatException var3) {
         throw a(var3);
      }

      try {
         if (var1.j == 3) {
            var1.f = this._q[var2];
            return;
         }
      } catch (NumberFormatException var4) {
         throw a(var4);
      }

      var1.f = this._6[var2];
   }

   public static void L(int var0, int var1) {
      mu var9 = (mu)_h.elementAt(var0);
      if (var1 > 0) {
         label62: {
            k7 var2;
            k7 var10000 = var2 = t1.q(var9.V);

            try {
               if (var10000.A) {
                  vo.u(var1, var9.x * m9.z + 11, var9.W * m9.z, var2.y[var9.Z]);
                  break label62;
               }
            } catch (NumberFormatException var8) {
               throw a(var8);
            }

            kt var3 = t1.m[var2.y[var9.Z]];
            int var10 = var9.x * m9.z + 11;
            int var4 = var9.W * m9.z;
            vo.y(var1, var10, var4, tn.M(var3.w * _9.j, var3.Z * _9.j, var3.p * _9.j, var3.U * _9.j, t1.N[var3.V]), -1);
         }
      }

      try {
         if (_v == GameMidlet.a.Y) {
            var9.Z = b(14067, 3598561954473299485L);
            var9.m = (byte)b(9172, 6556703187987913529L);
            var9.y = false;
            var9.A = false;
         }
      } catch (NumberFormatException var5) {
         throw a(var5);
      }

      k7 var11;
      label65: {
         if ((var11 = t1.q(var9.V)).A) {
            y var14;
            y var17 = var14 = x(var11.N);

            try {
               if (var17 == null) {
                  break label65;
               }

               var14.c += var1;
            } catch (NumberFormatException var6) {
               throw a(var6);
            }
         } else {
            y var12;
            y var16 = var12 = y.w(_z, var11.V);

            try {
               if (var16 != null) {
                  var12.c += var1;
                  return;
               }
            } catch (NumberFormatException var7) {
               throw a(var7);
            }

            (var12 = new y()).B = var11.V;
            var12.c = var1;
            var12.f[0] = t1.q(var11.V).L;
            var12.C = t1.q(var11.V).H;
            _z.addElement(var12);
         }

         return;
      }

      y var15;
      (var15 = new y()).B = var11.N;
      var15.c = var1;
      var15.f[0] = var11.L;
      var15.C = var11.H;
      _f.addElement(var15);
   }

   public static void m(int var0, int var1) {
      mq var7 = o(var0);

      try {
         if (var1 <= 0 || var7 == null) {
            return;
         }
      } catch (NumberFormatException var6) {
         throw a(var6);
      }

      ul var2 = t1.L(var7.A);
      y var3;
      y var10000 = var3 = y.w(_z, var2.p);

      label39: {
         try {
            if (var10000 != null) {
               var3.c += var1;
               break label39;
            }
         } catch (NumberFormatException var5) {
            throw a(var5);
         }

         (var3 = new y()).B = (short)var2.p;
         var3.c = var1;
         var3.C = var2.V;
         var3.f[0] = var2.H;
         k(var3);
         _z.addElement(var3);
      }

      if (k9.I(var2.O) != null) {
         ta var9 = null;
         if (var2.Q == 1) {
            var9 = n(W, var7.A);
         } else if (var2.Q == 2) {
            var9 = n(_r, var7.A);
         }

         try {
            if (var9 != null) {
               vo.y(var1, var9.e, var9.X - 25, k9.I(var2.O).g, -1);
            }
         } catch (NumberFormatException var4) {
            throw a(var4);
         }
      }

   }

   private static ta n(Vector var0, int var1) {
      for(int var2 = 0; var2 < var0.size(); ++var2) {
         ta var3;
         ta var10000 = var3 = (ta)var0.elementAt(var2);

         try {
            if (var10000.A == var1) {
               return var3;
            }
         } catch (NumberFormatException var4) {
            throw a(var4);
         }
      }

      return null;
   }

   public static void Z(int var0, int var1, byte var2, String var3, int var4, int var5, int var6) {
      try {
         if (var0 == _v) {
            (new StringBuffer()).append(f[5]).append(var1).append(f[42]).append(var2).toString();
            GameMidlet.a.Q(var4, var5, var6);
            vo.I(var3);
         }

      } catch (NumberFormatException var7) {
         throw a(var7);
      }
   }

   public final void R(int var1, boolean var2) {
      this.A = var2;
      ep.u().U(var1);
   }

   public final void b(int var1, String var2) {
      vo.U(cx.JL + " " + var2 + "?", new k0(var1));
   }

   public final void b() {
      // $FF: Couldn't be decompiled
   }

   private Vector B() {
      // $FF: Couldn't be decompiled
   }

   private Vector o() {
      Vector var1 = new Vector();
      int var2 = _z.size();

      for(int var3 = 0; var3 < var2; ++var3) {
         y var4;
         y var10000 = var4 = (y)_z.elementAt(var3);

         try {
            if (t1.q(var10000.B) == null && var4.B < 50) {
               continue;
            }
         } catch (NumberFormatException var7) {
            throw a(var7);
         }

         uy var5 = new uy(cx.d7, new d2(var3), var3, var4);
         var1.addElement(var5);
      }

      for(int var8 = 0; var8 < _f.size(); ++var8) {
         y var9;
         e6 var10 = i((var9 = (y)_f.elementAt(var8)).B);
         StringBuffer var11 = new StringBuffer();
         String[] var6 = f;
         var11.append(var6[11]).append(var10).append(var6[36]).append(var9.B).toString();
         var1.addElement(new un("", var8, var10, var8, var9));
      }

      return var1;
   }

   public final void L() {
      try {
         if (GameMidlet.a.Y != _v) {
            vo.I(cx.k);
            return;
         }
      } catch (NumberFormatException var5) {
         throw a(var5);
      }

      Vector var1 = new Vector();

      for(int var2 = 0; var2 < _n.size(); ++var2) {
         y var3;
         if (t1.q((var3 = (y)_n.elementAt(var2)).B) != null) {
            lu var8 = new lu("", var2, var3, var2);
            var1.addElement(var8);
         }
      }

      for(int var6 = 0; var6 < _2.size(); ++var6) {
         ui var9 = new ui("", var6, var6);
         var1.addElement(var9);
      }

      _z.C().P();
      _z.C().Q(new String[]{cx.Gd, cx.dI}, new Vector[]{this.o(), var1}, (Vector)null);
      int var7 = 0;

      try {
         while(var7 < _z.size()) {
            _z.elementAt(var7);
            ++var7;
         }

      } catch (NumberFormatException var4) {
         throw a(var4);
      }
   }

   public final void w(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public final void K(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public final void E(ul var1) {
      vo.B(var1.D[0], var1.D[1], new sv(this, var1), new dp(this, var1), (hm)null);
   }

   public static void X() {
      // $FF: Couldn't be decompiled
   }

   public static boolean y(short var0, int var1) {
      try {
         if (y.w(_2, var0) == null) {
            return false;
         }
      } catch (NumberFormatException var2) {
         throw a(var2);
      }

      ep.u().U(_v, var1, var0);
      return false;
   }

   public final void f(byte param1) {
      // $FF: Couldn't be decompiled
   }

   private static void b(mq var0) {
      ep.u().d(_v, var0.Y);
   }

   public static void j(int param0, int param1, Vector param2) {
      // $FF: Couldn't be decompiled
   }

   public final void R(int param1, int param2, short param3) {
      // $FF: Couldn't be decompiled
   }

   public static void E(int var0, int var1) {
      mq var6;
      if ((var6 = o(var0)) != null) {
         int var2 = var1 - GameMidlet.a.kQ[0];
         m9.u = null;
         Image var3 = k9.I(t1.L(var6.A).A[var6.M]).g;
         int var4 = var6.H;
         int var5 = var6.G - 7;
         vo.y(var2, var4, var5, tn.M(0, var6.U * var6.p, var3.getWidth(), var6.p, var3), -1);
         _S.removeElement(var6);
         m9.K.removeElement(var6);
      }

      _z.aI = true;
      GameMidlet.a.kQ[0] = var1;
   }

   public final void f(byte var1, String var2) {
      vo.U(var2, new ek(var1));
   }

   public final void M() {
      mt.c = -1;
      mw.C = -1;
      super.J = null;
      sr.S().B(25, 0);
   }

   public static mq o(int var0) {
      for(int var1 = 0; var1 < _S.size(); ++var1) {
         mq var2;
         mq var10000 = var2 = (mq)_S.elementAt(var1);

         try {
            if (var10000.Y == var0) {
               return var2;
            }
         } catch (NumberFormatException var3) {
            throw a(var3);
         }
      }

      return null;
   }

   public final void R() {
      if (GameMidlet.a.Y == _v) {
         Vector var1 = new Vector();

         try {
            if (m.o > 0) {
               var1.addElement(new uk(cx.c + "(" + m.o + ")"));
            }
         } catch (NumberFormatException var2) {
            throw a(var2);
         }

         Vector var10000;
         lc var10001;
         lc var10002;
         String var10003;
         label27: {
            try {
               var10000 = var1;
               var10001 = new lc;
               var10002 = var10001;
               if (m.x > 0) {
                  var10003 = cx.Gl;
                  break label27;
               }
            } catch (NumberFormatException var3) {
               throw a(var3);
            }

            var10003 = cx.G;
         }

         var10002.<init>(var10003);
         var10000.addElement(var10001);
         var1.addElement(new u1(cx.J1));
         i(var1);
      }

   }

   private static void W(int param0) {
      // $FF: Couldn't be decompiled
   }

   public final void G() {
      // $FF: Couldn't be decompiled
   }

   public static void m(short var0, short var1) {
      try {
         int var2 = 0;

         try {
            while(var2 < m.q.length) {
               vo.u(0, m.H + m.q[var2], m.G - 45 + m.J[var2], m.s);
               ++var2;
            }
         } catch (Exception var4) {
            throw a(var4);
         }

         vo.j(var1, GameMidlet.a.H, GameMidlet.a.G - GameMidlet.a.p, 10);
         m.o = 0;
         y var6;
         y var10000 = var6 = x(var0);

         label25: {
            try {
               if (var10000 != null) {
                  var6.c += var1;
                  break label25;
               }
            } catch (Exception var3) {
               throw a(var3);
            }

            (var6 = new y()).B = var0;
            var6.c = var1;
            _f.addElement(var6);
         }

         vo.p();
      } catch (Exception var5) {
      }
   }

   public static y x(int var0) {
      for(int var1 = 0; var1 < _f.size(); ++var1) {
         y var2;
         y var10000 = var2 = (y)_f.elementAt(var1);

         try {
            if (var10000.B == var0) {
               return var2;
            }
         } catch (NumberFormatException var3) {
            throw a(var3);
         }
      }

      return null;
   }

   public static y Z(int var0) {
      for(int var1 = 0; var1 < _z.size(); ++var1) {
         y var2;
         y var10000 = var2 = (y)_z.elementAt(var1);

         try {
            if (var10000.B == var0) {
               return var2;
            }
         } catch (NumberFormatException var3) {
            throw a(var3);
         }
      }

      return null;
   }

   public static void A() {
      _c.R().A(true);
   }

   static void f(_6 var0, byte var1, int var2) {
      var0.q(var1, var2);
   }

   static void B(_6 param0, mu param1) {
      // $FF: Couldn't be decompiled
   }

   static void l(int var0, int var1) {
      A(var0, var1);
   }

   static void i(_6 var0) {
      var0.m();
   }

   public static Vector c() {
      return _n;
   }

   static void i(_6 var0, e6 var1, short var2, mq var3) {
      var0.O(var1, var2, var3);
   }

   public static String P() {
      return GameMidlet.a.getAppProperty(f[47]);
   }

   public final Vector q() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      String[] var2 = f;
      var10000.addElement(var2[2].concat(P()));
      var1.addElement(var2[60]);
      return var1;
   }

   public static void H(int var0) {
      try {
         Thread.sleep((long)var0);
      } catch (InterruptedException var1) {
         var1.printStackTrace();
      }
   }

   static {
      String[] var21 = new String[63];
      int var19 = 0;
      String var18 = "%4\u0015\u0007\u001e´NzAt¿V6IỚ\u00027+\u009a`Lý\f9\u000e\r\u0000!T|\u00137\u00007\u0010rRAa\u000f$\u00134\u0000i\tb#\u0015`C|\u0012rq\u0015\u0007\u001e´NzAt¿V6IỚ\u00027+\u009a`Lý\f9\f#\u0018\u000fPx\u000f[-\u0018$\u001a=\u0014Ŝ\u0017.G=\fb-V6ẍiAg$ở-\u000e3O=\u0007\u001e´NzAc$ẵ`SỰAsẩ\u0018'\u0000~\tỾ/V.ģs\u00067\"\u00969\u0000iỀ~l\u0018´NzAc>ỗ)\u0000~Ẇvl\u0018'ƐỀ\b7'\u001e¡C3\u0011Ŝ\u0095`CuŢzl\u0005³C=\u0019x\"\u0011n\tŜŵ.G=\u0019bứ\u0002\rlŧǡN=\u0017Ờl\u001eẓ\u0000~\u0080\f-\u0017!A|\u0000v-\u0017!\u001a=\u0007.\u00039l|\u000fs\b%\u0012`C|\u0013rq\u0012=\u0003)CvLu9\u000fmPo\u000es9\u00154S\u0011lŧǡN=\u0017Ờl\u0018´NzAc>ỗ)=\u0007\u001e´NzAc$ẵ`SỰAsẩ\u0018'\u0000~\tỾ/V.ģs\u00067\"\u00969\u0000iỀ~l\u0018´NzAc>ỗ)\u0000~Ẇvl\u0018'ƐỀ\b7'\u001e¡C3\u000e\u000f\u0085`LỊ\b74ổ9\u0000o\u00009\u0019Ŝ\u0017.G=\u0002\u007fŏ\u001b`Sî\u00027:ớ4\u0000s\u0014ã%Xn\u000e\n\u001d\u0003ợNzAy+\u001eẉ\u0003/\u00034\t\u0018\u001e5\u0000i\bzvV\n=\u0003)CvLt-\u0004%\u000e\u001c\u001e¢N=\u0015e9\u0018'\u0000~Ễg\u0006l\u0015!SxA\u000e\u000f\u0085`LỊ\b74ổ9\u0000o\u00009\bc\u0010!RpOv:\r\u001c\u001e¢M=\u0006~ữ\u001b`\u0011(\u0011\r\u001c\u001e¢N=2~¦\u0003`cẸ\u0011\u000b\u0018\u0004ẓNzAcầV´\u001a\u0002\u0003=\u0005l\u0018'Àd\u0002`V\u0013\t\u001b`CuǑvl\u001aẛN=\f÷l\u0017.H3\u000f\u000f\u001eŃM=\u0002\u007f#V\"ẁsAu¤\u0005*\u0019#Un\u0004lV`\u0000\u0006\u000f7\u000ecX-\u0010\u0018\u001eẝI=\u0006~-\u0018`SỌ\u000fpvV\u0002`V\t\u0018ǆẛI=\u000fƧẗ\u0015\u0002:\u0006\u0004lV`\u0000\b\u000e\u0085.\u0000m\tõ\"\u0011\u0018ẇ`ıỄ\u000fplŧ)\u0000\u007f\u0080ylŧ¡\u0002;\u0011\u000b\u0018\u0004ẓNzAcầV´\u001a\u000e\u0001?\u0004Lx\u0015:\u001a\u00132St\u000ey\f\u000f\u001eŃM=\u0012ä/V(ẟi\u001aŜ\u0017.G=\u0002\u007fŏ\u001b`Sî\u00027/\u00949\u0000i\u0013Ễ\"\u0011n\u000e3\bc\u0010!RpOv:\n\u000e\u0097/\u0000y\u0000y$L`\r\u001c\u001e¢M=\u0006~ữ\u001b`\u0013-\u0011\u0004\u000e\u0097.\u0000\u000e\u0018ẇ`ıỄ\u000fpl\u0014ẏ\u0000S)U\u0013\r\u00034O=\u0005~-\u001b/NyAt#\u0018&Iz\u000e\u0018ẇ`ıỄ\u000fpl\u0014ẏ\u0000V\"O\u0004/\u0019)N\u0010\u000f\u001e5YỞ\u000f78\u0096)\u0000v\txữ\u0018\r\u001c\u001e¢M=\u0006~ữ\u001b`\u0016-\u0011\u001fŜǆảC=\u0002\u007f%\u0017`SẦAcử\u001f`Ak\u00159)\f7AdOz#\u0014)";
      int var20 = "%4\u0015\u0007\u001e´NzAt¿V6IỚ\u00027+\u009a`Lý\f9\u000e\r\u0000!T|\u00137\u00007\u0010rRAa\u000f$\u00134\u0000i\tb#\u0015`C|\u0012rq\u0015\u0007\u001e´NzAt¿V6IỚ\u00027+\u009a`Lý\f9\f#\u0018\u000fPx\u000f[-\u0018$\u001a=\u0014Ŝ\u0017.G=\fb-V6ẍiAg$ở-\u000e3O=\u0007\u001e´NzAc$ẵ`SỰAsẩ\u0018'\u0000~\tỾ/V.ģs\u00067\"\u00969\u0000iỀ~l\u0018´NzAc>ỗ)\u0000~Ẇvl\u0018'ƐỀ\b7'\u001e¡C3\u0011Ŝ\u0095`CuŢzl\u0005³C=\u0019x\"\u0011n\tŜŵ.G=\u0019bứ\u0002\rlŧǡN=\u0017Ờl\u001eẓ\u0000~\u0080\f-\u0017!A|\u0000v-\u0017!\u001a=\u0007.\u00039l|\u000fs\b%\u0012`C|\u0013rq\u0012=\u0003)CvLu9\u000fmPo\u000es9\u00154S\u0011lŧǡN=\u0017Ờl\u0018´NzAc>ỗ)=\u0007\u001e´NzAc$ẵ`SỰAsẩ\u0018'\u0000~\tỾ/V.ģs\u00067\"\u00969\u0000iỀ~l\u0018´NzAc>ỗ)\u0000~Ẇvl\u0018'ƐỀ\b7'\u001e¡C3\u000e\u000f\u0085`LỊ\b74ổ9\u0000o\u00009\u0019Ŝ\u0017.G=\u0002\u007fŏ\u001b`Sî\u00027:ớ4\u0000s\u0014ã%Xn\u000e\n\u001d\u0003ợNzAy+\u001eẉ\u0003/\u00034\t\u0018\u001e5\u0000i\bzvV\n=\u0003)CvLt-\u0004%\u000e\u001c\u001e¢N=\u0015e9\u0018'\u0000~Ễg\u0006l\u0015!SxA\u000e\u000f\u0085`LỊ\b74ổ9\u0000o\u00009\bc\u0010!RpOv:\r\u001c\u001e¢M=\u0006~ữ\u001b`\u0011(\u0011\r\u001c\u001e¢N=2~¦\u0003`cẸ\u0011\u000b\u0018\u0004ẓNzAcầV´\u001a\u0002\u0003=\u0005l\u0018'Àd\u0002`V\u0013\t\u001b`CuǑvl\u001aẛN=\f÷l\u0017.H3\u000f\u000f\u001eŃM=\u0002\u007f#V\"ẁsAu¤\u0005*\u0019#Un\u0004lV`\u0000\u0006\u000f7\u000ecX-\u0010\u0018\u001eẝI=\u0006~-\u0018`SỌ\u000fpvV\u0002`V\t\u0018ǆẛI=\u000fƧẗ\u0015\u0002:\u0006\u0004lV`\u0000\b\u000e\u0085.\u0000m\tõ\"\u0011\u0018ẇ`ıỄ\u000fplŧ)\u0000\u007f\u0080ylŧ¡\u0002;\u0011\u000b\u0018\u0004ẓNzAcầV´\u001a\u000e\u0001?\u0004Lx\u0015:\u001a\u00132St\u000ey\f\u000f\u001eŃM=\u0012ä/V(ẟi\u001aŜ\u0017.G=\u0002\u007fŏ\u001b`Sî\u00027/\u00949\u0000i\u0013Ễ\"\u0011n\u000e3\bc\u0010!RpOv:\n\u000e\u0097/\u0000y\u0000y$L`\r\u001c\u001e¢M=\u0006~ữ\u001b`\u0013-\u0011\u0004\u000e\u0097.\u0000\u000e\u0018ẇ`ıỄ\u000fpl\u0014ẏ\u0000S)U\u0013\r\u00034O=\u0005~-\u001b/NyAt#\u0018&Iz\u000e\u0018ẇ`ıỄ\u000fpl\u0014ẏ\u0000V\"O\u0004/\u0019)N\u0010\u000f\u001e5YỞ\u000f78\u0096)\u0000v\txữ\u0018\r\u001c\u001e¢M=\u0006~ữ\u001b`\u0016-\u0011\u001fŜǆảC=\u0002\u007f%\u0017`SẦAcử\u001f`Ak\u00159)\f7AdOz#\u0014)".length();
      char var17 = 2;
      int var26 = -1;

      label91:
      while(true) {
         byte var10000 = 56;
         ++var26;
         String var10001 = var18.substring(var26, var26 + var17);
         byte var10002 = -1;

         while(true) {
            label86: {
               char[] var54 = var10001.toCharArray();
               int var10004 = var54.length;
               int var22 = 0;
               byte var57 = var10000;
               var46 = var54;
               int var34 = var10004;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var54;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var57 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label86;
                  }

                  var74 = var54;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var83 = var74[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var83 = 116;
                        break;
                     case 1:
                        var83 = 78;
                        break;
                     case 2:
                        var83 = 120;
                        break;
                     case 3:
                        var83 = 24;
                        break;
                     case 4:
                        var83 = 37;
                        break;
                     case 5:
                        var83 = 89;
                        break;
                     default:
                        var83 = 47;
                  }

                  var74[var10006] = (char)(var83 ^ var10004 ^ var83);
                  ++var22;
                  if (var57 == 0) {
                     var10006 = var57;
                     var74 = var46;
                     var10004 = var57;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var74 = var46;
                     var10004 = var57;
                     var10006 = var22;
                  }
               }
            }

            String var69 = new String(var46);
            switch (var10002) {
               case 0:
                  var21[var19++] = var69;
                  if ((var26 += var17) >= var20) {
                     f = var21;
                     long var8 = 6568413932396798998L;
                     long[] var14 = new long[12];
                     int var11 = 0;
                     String var12 = "\u0093\u0090XP¼¡*\rwõGwµ\u0087\u008c\u0006\u0083\u0085¡\u0094&KÞ\u0017Â¸\u008a\u000f+\u008c?Kå¤±nª)Â\u0013W\u0093V0È\u008a\u0016%\u0015\u0017\u0095é\f©çñ}Üêf£oñï;\u0017Zû¥óÙÜPÃ\u0085?\u0096\u0085L\u0098";
                     int var13 = "\u0093\u0090XP¼¡*\rwõGwµ\u0087\u008c\u0006\u0083\u0085¡\u0094&KÞ\u0017Â¸\u008a\u000f+\u008c?Kå¤±nª)Â\u0013W\u0093V0È\u008a\u0016%\u0015\u0017\u0095é\f©çñ}Üêf£oñï;\u0017Zû¥óÙÜPÃ\u0085?\u0096\u0085L\u0098".length();
                     int var10 = 0;

                     label62:
                     while(true) {
                        int var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10).getBytes("ISO-8859-1");
                        long[] var28 = var14;
                        var36 = var11++;
                        long var49 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                        byte var59 = -1;

                        while(true) {
                           long var71 = var49 ^ var8;
                           switch (var59) {
                              case 0:
                                 var28[var36] = var71;
                                 if (var10 >= var13) {
                                    cb = var14;
                                    db = new Integer[12];
                                    long var0 = 8204978405797633879L;
                                    long[] var6 = new long[13];
                                    int var3 = 0;
                                    String var4 = "\u001d\u000b&Ó\u0093\u0015Ó\u0098T¹@\u009cW\u0085ûõ?(\u0001¾]}*m í\u00846Å¦×ÿ\u0006p\u009aG¯ÎkaxSç\u0084\\\u0085[äO\u0004ðs\u0089ad«\b\u0000±Ã½7P\u0091tì?gP©&\u0093Ù\u008bò\u0015©e1)\bà\u000f\u0098Á\u0014\u001d\u0099";
                                    int var5 = "\u001d\u000b&Ó\u0093\u0015Ó\u0098T¹@\u009cW\u0085ûõ?(\u0001¾]}*m í\u00846Å¦×ÿ\u0006p\u009aG¯ÎkaxSç\u0084\\\u0085[äO\u0004ðs\u0089ad«\b\u0000±Ã½7P\u0091tì?gP©&\u0093Ù\u008bò\u0015©e1)\bà\u000f\u0098Á\u0014\u001d\u0099".length();
                                    int var2 = 0;

                                    label52:
                                    while(true) {
                                       var36 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                                       var28 = var6;
                                       var36 = var3++;
                                       var49 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                       var59 = -1;

                                       while(true) {
                                          var71 = var49 ^ var0;
                                          switch (var59) {
                                             case 0:
                                                var28[var36] = var71;
                                                if (var2 >= var5) {
                                                   gb = var6;
                                                   hb = new Long[13];
                                                   _n = new Vector();
                                                   _2 = new Vector();
                                                   _f = new Vector();
                                                   _S = new Vector();
                                                   _E = new Vector[2];
                                                   _H = false;
                                                   _e = false;
                                                   Q = -1;
                                                   _o = -1;
                                                   __ = -1;
                                                   u = 0;
                                                   _B = new byte[][]{{0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, {2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, {4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, {6, 6, 6, 6, 6, 7, 7, 7, 7, 7}, {8, 8, 8, 8, 8, 9, 9, 9, 9, 9}};
                                                   L = -1;
                                                   Z = false;
                                                   x = false;
                                                   O = -1;
                                                   _D = -1;
                                                   q = 0;
                                                   return;
                                                }
                                                break;
                                             default:
                                                var28[var36] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "aÍ¿ÛöýÊÂ w2K«&2\u0093";
                                                var5 = "aÍ¿ÛöýÊÂ w2K«&2\u0093".length();
                                                var2 = 0;
                                          }

                                          var36 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                                          var28 = var6;
                                          var36 = var3++;
                                          var49 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                          var59 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var36] = var71;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var12 = "\u008f+£\"\u0085\u0011\u0099}I9Çµo¬\u008c\\";
                                 var13 = "\u008f+£\"\u0085\u0011\u0099}I9Çµo¬\u008c\\".length();
                                 var10 = 0;
                           }

                           var36 = var10;
                           var10 += 8;
                           var15 = var12.substring(var36, var10).getBytes("ISO-8859-1");
                           var28 = var14;
                           var36 = var11++;
                           var49 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var26);
                  break;
               default:
                  var21[var19++] = var69;
                  if ((var26 += var17) < var20) {
                     var17 = var18.charAt(var26);
                     continue label91;
                  }

                  var18 = "HQû\u00015\u000e,kỺ/\u0002'Oxkẘ{O5Gẉm^!\u0002wZ";
                  var20 = "HQû\u00015\u000e,kỺ/\u0002'Oxkẘ{O5Gẉm^!\u0002wZ".length();
                  var17 = 24;
                  var26 = -1;
            }

            var10000 = 119;
            ++var26;
            var10001 = var18.substring(var26, var26 + var17);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30958;
      if (db[var3] == null) {
         db[var3] = new Integer((int)(cb[var3] ^ var1));
      }

      return db[var3];
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 22735) & 32767;
      if (hb[var3] == null) {
         hb[var3] = new Long(gb[var3] ^ var1);
      }

      return hb[var3];
   }
}
