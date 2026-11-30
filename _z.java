import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class _z extends _j {
   public static _z ah;
   private static String[] m;
   private static int b;
   public static int aH;
   public static int q;
   public static int L;
   public static int aJ;
   private static int aX;
   private static int ax;
   public static int aY;
   private static int c;
   private static int f;
   public static int aw;
   private int O;
   public Vector[] l;
   private Vector aM;
   private li[] P;
   private boolean[] aP;
   private String[] aB;
   public static String Q;
   public static int x;
   public static boolean A;
   private static int s;
   public static int a0;
   private static final Vector t;
   private static _j o;
   private static boolean aV;
   private int d;
   private int u = 0;
   public boolean a7 = false;
   public static boolean aI;
   public static boolean aN;
   private static boolean I;
   private static int W;
   private static int a;
   private static String S;
   private int aF;
   private int G;
   private boolean w = false;
   private int r = 0;
   private final int Z;
   public static int e;
   private static final String[] cb;
   private static final long[] db;
   private static final Integer[] gb;

   public static _z C() {
      if (ah == null) {
         ah = new _z();
      }

      return ah;
   }

   public final void P() {
      if (!(vo.GB instanceof _b)) {
         o = vo.GB;
      }

      this.d = vo.m + 50;
      this.u = vo.I();
      aI = true;
      W = b(5276, 6737006850080101389L);
      if (vo.O != 0) {
         W = 86 + 40 * vo.O;
      }

      aN = false;
      if (m != null && this.O > 0) {
         w1.W().e(m[aw], q, L, this.O);
         w1.W().F(m[aw], aw);
      }

      super.P();
   }

   public final void c() {
      this.d = vo.m + 50;
      this.u = vo.I();
      aI = true;
      W = b(24510, 1008166231909867306L);
      if (vo.O != 0) {
         W = 86 + 40 * vo.O;
      }

      if (m != null && this.O > 0) {
         w1.W().e(m[aw], q, L, this.O);
         w1.W().F(m[aw], aw);
      }

      super.P();
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            this.h();
            return;
         case 1:
            if (x < this.l[aw].size()) {
               ((li)this.l[aw].elementAt(x)).s.l();
               this.R();
            }

            return;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 14:
         default:
            return;
         case 7:
            _6.w().w(var2, 0);
            return;
         case 8:
            if (var2 < t1.s.size()) {
               ul var7 = (ul)t1.s.elementAt(var2);
               _6.w().E(var7);
               return;
            }
            break;
         case 9:
            if (var2 < t1.o.size()) {
               e6 var6 = (e6)t1.o.elementAt(var2);
               _6.w().w(var6.J, 4);
               return;
            }
            break;
         case 10:
            if (var2 < _6._z.size()) {
               y var5 = (y)_6._z.elementAt(var2);
               _6.w().b(var5.B, var5.C);
               return;
            }
            break;
         case 11:
            if (var2 < _6._f.size()) {
               e6 var4 = _6.i(((y)_6._f.elementAt(var2)).B);
               _6.w().b(var4.J, var4.w);
               return;
            }
            break;
         case 12:
         case 13:
            return;
         case 15:
            byte[] var3 = new byte[]{0, 102};
            if (var2 != 0 || m9.O == -1) {
               super.J.r();
               d9.c(var3[var2]);
            }

            C().h();
      }

   }

   public final void j(int var1, int var2) {
      if (o != null) {
         o.j(var1, var2);
      }

   }

   public final void h() {
      if (A) {
         A = false;
      } else {
         vo.G0.k = false;
         this.a7 = false;
         if (o != null) {
            o.P();
         } else {
            d9.P().P();
         }

         if (vo.Gh) {
            if (m9.r == 25 && d4.P != 0) {
               vo.Gx = new d4();
               if (d4.P == 2) {
                  d4.P = b(15409, 5437417709930806444L);
               }

               vo.Gx.U(d9.q);
               GameMidlet.a.r = (byte)b(27660, 6055489795776064659L);
               return;
            }

            if (m9.r == 57) {
               (vo.Gx = new d4()).W(d9.q);
            }
         }

      }
   }

   public _z() {
      this.Z = 80 * _9.j;
      c = _9.z;
      aJ = 30 * _9.j;
      if (vo.N < 150) {
         aJ = b(15729, 2246071148712230370L);
      }

      if (vo.O == 1) {
         aJ = b(8090, 3893682508628680450L);
      }

      A();
      super.J = new li(cx.dp, 0);
      super.g = new li(cx.dZ, 1);
      a = 25 * (2 - _9.j) + 40 * (vo.O + 1) + 10 * (_9.j - 1);
   }

   public static void A() {
      q = aJ * e + 11 + _9.M + 2;
      L = aJ * 6 + 20 + _9.M;
      b = vo.f - aJ * e / 2;
      aH = (vo.m - _j.v) / 2 - L / 2;
   }

   public static int X() {
      return s;
   }

   public static void E() {
      A = true;
      D();
   }

   public static boolean Q() {
      return A;
   }

   public static void k(String var0) {
      if (var0 != null) {
         t.addElement(new mh(var0, vo.S.Q(var0)));
      }

   }

   public final void Q(String[] var1, Vector[] var2, Vector var3) {
      if (vo.n.getWidth() < 200) {
         e = b(29521, 1189306756339250127L);
      } else if (vo.n.getWidth() < 240) {
         e = b(10024, 3512851108059965361L);
      } else if (vo.n.getWidth() < 300) {
         e = b(908, 6345532617658188567L);
      } else if (vo.n.getWidth() < 400) {
         e = b(25501, 1742517539999064847L);
      } else if (vo.n.getWidth() > 400) {
         e = b(16529, 8964748731807334401L);
      }

      A();
      aw = 0;
      this.l = var2;
      this.P = new li[var2.length];
      this.aP = new boolean[var2.length];
      this.aB = new String[var2.length];
      this.aM = var3;
      m = var1;
      (new StringBuffer()).append(cb[2]).append(this.l.length).toString();
      this.O = this.l.length;
      A = false;
      w1.W().e(m[aw], q, L, this.O);
      this.a();
   }

   public final void a() {
      x = 0;
      f = 0;
      if (aN || this.aP[aw]) {
         f = _9.z;
      }

      if (this.l[aw] != null) {
         if ((ax = this.l[aw].size() / e) >= 3 && !this.a7 && !aN && !this.aP[aw]) {
            aY = b(29521, 1189306756339250127L);
         } else {
            aY = b(14607, 5308850195737213312L);
         }

         if (this.l[aw].size() % e != 0) {
            ++ax;
         }

         if (ax < aY) {
            ax = aY;
         }
      }

      aX = 1;
      if (this.l[aw] == null) {
         aX = 1;
      } else {
         aX = this.l[aw].size();
         aX = e;
      }

      a0 = -aJ / 2;
      if (aY > 2 || aN || this.aP[aw]) {
         a0 = 0;
      }

      vo.G0.C(b, w1.W().R + w1.o + _9.M + (!aN && !this.aP[aw] ? 0 : f), aJ, aJ, aJ * aX, aJ * ax, aJ * 5, aY * aJ - a0, aX);
      this.R();
      w1.W().F(m[aw], aw);
   }

   public final void i() {
      if (!aV) {
         aV = true;

         try {
            if (o != null) {
               o.i();
            }
         } finally {
            aV = false;
         }

         if (this.d != 0) {
            this.d += -this.d >> 1;
         }

         if (this.d == -1) {
            this.d = 0;
         }

         if (this.l[aw] != null) {
            int var1 = this.l[aw].size();

            for(int var2 = 0; var2 < var1; ++var2) {
               if (aI) {
                  ((li)this.l[aw].elementAt(var2)).Z();
               }
            }
         }

         if (this.P[aw] != null) {
            super.X = this.P[aw];
         } else {
            super.X = null;
         }
      }
   }

   public static void W() {
      String[] var0 = cb;
      GameMidlet.b = var0[1];
      tn.S = var0[0];
      w1.U = vo.i(GameMidlet.b, -2);
   }

   public final void U(li var1, int var2) {
      this.P[var2] = var1;
   }

   public final void l() {
      if (A) {
         if (vo.g(4)) {
            this.H(-1);
            this.aF = b(29521, 1189306756339250127L);
         } else if (vo.g(6)) {
            this.H(1);
            this.G = b(29521, 1189306756339250127L);
         }

         if (vo.S(0, 0, vo.N, vo.m - vo.y)) {
            vo.r = false;
         }

         if (vo.G8) {
            int var1 = x % aX * aJ;
            int var2 = (x / aX + 1) * aJ;
            if (var1 + aJ / 2 - W / 2 + b + 5 < 0) {
               var1 = -aJ / 2 + W / 2 - b - 5;
            } else if (var1 + aJ / 2 - W / 2 + W > vo.N) {
               var1 = vo.N - W - aJ / 2 + W / 2;
            }

            var1 += b;
            var2 += aH + w1.o + _9.M;
            int var3 = (a - (_9.M << 1)) / 4;
            var2 += _9.M + 8;
            var1 = var1 + aJ / 2 - 35 * (vo.O + 1) / 2 - 2 - 10 - 10 * _9.j;
            var2 = var2 + var3 / 2 + var3 + _9.U / 2;
            if (vo.S(var1, var2 - 15 * _9.j - 5, 20 + 20 * _9.j, 30 * _9.j)) {
               this.H(-1);
               this.aF = b(29521, 1189306756339250127L);
            } else if (vo.S(var1 + 35 * (vo.O + 1), var2 - 15 * _9.j - 5, 20 + 20 * _9.j, 30 * _9.j)) {
               this.H(1);
               this.G = b(29521, 1189306756339250127L);
            } else if (vo.S(var1 + 20 + 20 * _9.j, var2 - 15 * _9.j - 5, var1 + 35 * (vo.O + 1) - (var1 + 20 + 20 * _9.j), 30 * _9.j)) {
               super.g.r();
            }
         }

         if (this.aF > 0) {
            --this.aF;
         }

         if (this.G > 0) {
            --this.G;
         }
      } else {
         _z var6 = this;
         if (vo.g(6)) {
            if (x % aX != aX - 1 && aX != 1 && !I) {
               ++x;
            } else {
               this.I(1);
            }

            vo.G0.G(x);
            this.R();
         } else if (vo.g(4)) {
            if (x % aX != 0 && aX != 1 && !I) {
               --x;
            } else {
               this.I(-1);
            }

            vo.G0.G(x);
            this.R();
         } else if (vo.g(2)) {
            if (this.l[aw] != null && this.l[aw].size() > 0 && !I) {
               if (x / aX > 0) {
                  x -= aX;
               } else {
                  for(int var11 = 0; var11 < var6.l.length; ++var11) {
                     if (var11 != aw) {
                        w1.W().b(4, var11);
                     }
                  }

                  I = true;
               }
            }

            vo.G0.G(x);
            var6.R();
         } else if (vo.g(8)) {
            if (I) {
               I = false;

               for(int var10 = 0; var10 < var6.l.length; ++var10) {
                  if (var10 != aw) {
                     w1.W().b(0, var10);
                  }
               }
            } else if (aX > 1 && x / aX + 1 < ax) {
               x += aX;
            }

            vo.G0.G(x);
            var6.R();
         }

         int var12;
         if (vo.r && (var12 = w1.W().A()) != 0) {
            var6.I(var12);
            vo.r = false;
         }
      }

      super.l();
   }

   private void H(int var1) {
      if ((s += var1) < 0) {
         s = b(30205, 2323604487072888161L);
      }

      if (s > 99) {
         s = 0;
      }

      this.R();
      D();
   }

   public final void Z(int var1, boolean var2) {
      if (!A) {
         if (x == var1 && super.g != null && !var2) {
            super.g.r();
         }

         x = var1;
         this.R();
      }

   }

   private static void D() {
      if (aw == 1) {
         e6 var0;
         S = vo.x((var0 = (e6)t1.o.elementAt(x)).j * s, var0.o * s, true);
      } else {
         S = vo.x(t1.F[x].K[0] * s, t1.F[x].K[1] * s, true);
      }

      if ((W = vo.S.Q(S) + 16 + 30 * vo.O) < 86 * _9.j) {
         W = 86 * _9.j;
      }

      if (vo.O != 0) {
         W = 86 + 40 * vo.O;
      }

   }

   public final void I(int var1) {
      if ((aw += var1) == this.O) {
         aw = 0;
      }

      if (aw < 0) {
         aw = this.O - 1;
      }

      this.a();
   }

   public final void R() {
      if (this.l[aw] != null && x < this.l[aw].size()) {
         super.g = (li)this.l[aw].elementAt(x);
      } else if (this.aM != null && aw < this.aM.size()) {
         li var1;
         if ((var1 = (li)this.aM.elementAt(aw)) != null) {
            super.g = var1;
         }
      } else {
         super.g = null;
      }

      aI = true;
      this.u = vo.I();
   }

   public final void o(boolean var1) {
      this.w = var1;
   }

   public final void y(Graphics var1) {
      boolean var2 = _j.R();
      if (ts.G(o)) {
         var1.setClip(0, 0, vo.N, vo.m);
         var1.setColor(0);
         var1.fillRect(0, 0, vo.N, vo.m);
      }

      if (o != null) {
         o.v(var1);
      }

      vo.U(var1);
      w1.W().F(var1);
      var1.setColor(0);
      var1.translate(b, w1.W().R + w1.o + _9.M);
      if (aN) {
         String var3 = vo.c(GameMidlet.a.kQ[0], GameMidlet.a.kQ[2], GameMidlet.a.k5);
         int var4 = vo.GO.Q(var3);
         int var5 = this.r;
         if (tn.h(this.r) > var4 + 20 - (q - 20)) {
            var5 = 0;
         }

         var1.setClip(0, 0, q - 20, 20);
         vo.GO.R(var1, var3, var5, 0, 0);
         if (var4 > q - 20) {
            if (tn.h(this.r) > var4 + 50 - (q - 20)) {
               this.r = 0;
            }

            --this.r;
         }

         var1.translate(0, f);
      }

      Graphics var10000;
      label205: {
         label184: {
            if (this.l[aw] != null) {
               if (this.aP[aw]) {
                  vo.GO.R(var1, this.aB[aw], 0, 0, 0);
                  var1.translate(0, f);
               }

               var1.setClip(0, 0, aX * aJ, aY * aJ - a0);
               var1.translate(0, -uc.I);
               int var10 = 0;

               while(var10 < ax * aX) {
                  var10000 = var1;
                  if (var2) {
                     break label205;
                  }

                  w1.K(var1, aJ * (var10 % aX), aJ * (var10 / aX), aJ, aJ);
                  ++var10;
                  if (var2) {
                     break;
                  }
               }

               if (!this.w && !I) {
                  w1.f(3 + x % aX * aJ, x / aX * aJ + 3, aJ - 5, aJ - 5, b(14359, 4662035176096692352L), var1);
               }

               var10 = this.l[aw].size();
               int var14;
               if ((var14 = uc.I / aJ * aX) < 0) {
                  var14 = 0;
               }

               int var18;
               if ((var18 = uc.I / aJ * aX + (aY + 1) * aX) > this.l[aw].size()) {
                  var18 = this.l[aw].size();
               }

               var14 = var14;

               label172: {
                  while(var14 < var18) {
                     var26 = var14;
                     if (var2) {
                        break label172;
                     }

                     if (var14 >= var10) {
                        break;
                     }

                     ((li)this.l[aw].elementAt(var14)).O(var1, aJ * (var14 % aX), aJ * (var14 / aX));
                     ++var14;
                     if (var2) {
                        break;
                     }
                  }

                  var1.translate(0, uc.I - a0);
                  var1.setClip(0, 0, q - 9, L);
                  var26 = aY;
               }

               label160: {
                  if (var26 == 2) {
                     if (aN && d9.e != null) {
                        var1.translate(0, f);
                        var1.setColor(b(1678, 6601426061830931995L));
                        var1.fillTriangle(30 * _9.j, aY * aJ - (_9.j == 2 ? 10 : 0), 8 * _9.j, aY * aJ + 40 * _9.j, 30 * _9.j + 22 * _9.j, aY * aJ + 40 * _9.j);
                        var1.setColor(b(13661, 5768127708836492747L));
                        var1.fillArc(8 * _9.j, aY * aJ + 40 * _9.j - 10 * _9.j, 44 * _9.j, 20 * _9.j, 0, 360);
                        d9.e.B(var1, 30 * _9.j, aY * aJ + 45 * _9.j, false);
                        var1.translate(60 * _9.j, 0);
                     }

                     Graphics var16 = var1;
                     if (t != null && x < this.l[aw].size()) {
                        var10 = aN ? 80 : 0;
                        var1.setClip(0, aY * aJ - 20, q - var10 + 5, L);
                        var18 = 0;

                        while(var18 < t.size()) {
                           mh var6 = (mh)t.elementAt(var18);
                           int var7 = 0;
                           if (var2) {
                              break;
                           }

                           if (var6.N > q + 5 - var10) {
                              var6.R(q + 5 - var10);
                              if (var6.t >= 0) {
                                 var7 = var6.t;
                              }
                           }

                           vo.GO.R(var16, var6.i, 2 - var7, aY * aJ + var18 * (c - 4) - 5, 0);
                           ++var18;
                           if (var2) {
                              break;
                           }
                        }
                     }
                  } else {
                     Graphics var17 = var1;
                     _z var13 = this;
                     if (vo.I() - this.u > 0 && !A && t != null && x < this.l[aw].size()) {
                        var18 = x % aX * aJ - this.Z / 2 + aJ / 2;
                        int var22 = (x / aX + 1) * aJ - uc.I + 5;
                        int var24 = t.size() * _9.z + (_9.M << 1) + 8;
                        if (var22 + var24 + aH + 12 > vo.m) {
                           var22 -= var24 + aJ + 10;
                        }

                        if (var22 + aH < 0) {
                           var22 = -aH;
                        }

                        label138: {
                           if (var18 + b + 5 + this.Z > vo.N) {
                              var18 = vo.N - (b + 5 + this.Z);
                              if (!var2) {
                                 break label138;
                              }
                           }

                           if (var18 + b < 0) {
                              var18 = -b;
                           }
                        }

                        var1.setClip(var18, var22, this.Z, var24 * _9.j);
                        vo.GU.M(var1, var18, var22, this.Z, var24, w1.H[2], w1.H[3], 1);
                        var18 += _9.M;
                        var22 += _9.M - _9.z / 2;
                        var24 = 0;

                        while(var24 < t.size()) {
                           mh var8 = (mh)t.elementAt(var24);
                           int var9 = 0;
                           if (var2) {
                              break label160;
                           }

                           if (var8.N > var13.Z + 5) {
                              var8.R(var13.Z);
                              if (var8.t >= 0) {
                                 var9 = var8.t;
                              }
                           }

                           vo.GO.R(var17, var8.i, var18 - var9, var22 + 5 + var24 * c, 0);
                           ++var24;
                           if (var2) {
                              break;
                           }
                        }
                     }
                  }

                  if (A) {
                     vo.U(var1);
                     var1.translate(b, vo.G0.v);
                     vo.GU.n(var1, x, aX, aJ, W, a, aw, s, S, this.aF, this.G);
                  }
               }

               if (!var2) {
                  break label184;
               }
            }

            var1.setClip(-5, 0, q - 10, L);
            ((li)this.aM.elementAt(aw)).O(var1, 0, 0);
         }

         if (vo.Gx == null || d4.x || !d4.u) {
            super.y(var1);
         }

         var10000 = var1;
      }

      vo.M(var10000);
   }

   public static void f() {
      aI = false;
      t.removeAllElements();
      if (A) {
         D();
      }

   }

   static {
      String[] var13 = new String[3];
      int var11 = 0;
      String var10 = "2 tcp\u0012\u00062 t`p\u0012\f56`\u0014m\u0005\u00121<pk!";
      int var12 = "2 tcp\u0012\u00062 t`p\u0012\f56`\u0014m\u0005\u00121<pk!".length();
      char var9 = 6;
      int var8 = -1;

      while(true) {
         char[] var10002;
         label59: {
            ++var8;
            char[] var10003 = var10.substring(var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var27 = 25;
            var10002 = var10003;
            int var17 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 25;
               var10006 = var14;
            } else {
               var27 = 25;
               var17 = var10004;
               if (var10004 <= var14) {
                  break label59;
               }

               var10005 = var10003;
               var10004 = 25;
               var10006 = var14;
            }

            while(true) {
               int var46 = var10005[var10006];
               switch (var14 % 7) {
                  case 0:
                     var46 = 77;
                     break;
                  case 1:
                     var46 = 75;
                     break;
                  case 2:
                     var46 = 29;
                     break;
                  case 3:
                     var46 = 72;
                     break;
                  case 4:
                     var46 = 24;
                     break;
                  case 5:
                     var46 = 121;
                     break;
                  default:
                     var46 = 102;
               }

               var10005[var10006] = (char)(var46 ^ var10004 ^ var46);
               ++var14;
               if (var27 == 0) {
                  var10006 = var27;
                  var10005 = var10002;
                  var10004 = var27;
               } else {
                  if (var17 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var27;
                  var10006 = var14;
               }
            }
         }

         String var35 = new String(var10002);
         int var19 = -1;
         var13[var11++] = var35;
         if ((var8 += var9) >= var12) {
            cb = var13;
            long var0 = 1910612806500417740L;
            long[] var6 = new long[17];
            int var3 = 0;
            String var4 = "Ñ\u0003Ã\u0007Hù,]\u008dDH6\u0016W³\u0006o\u0005øÃµ\u0012üc\u001d[\u008bìÐ¾µÎÉ¥\u009e\"0îÃÜÖL\u0010«®ôÐìzÂ\u0010û\u000e\u0005g{\u009a\u0003\u008b\u0099(3ßíÈ _0Ky\u0087;x³Sé¢G\u009bî\nK\u009eZ\u0080\u0017¦\u000fØF^\u008d-M\u001f°0\bÀÓ½ûý6\u009b;§±èM#ËyÈ^í¶ Ô\u0097";
            int var5 = "Ñ\u0003Ã\u0007Hù,]\u008dDH6\u0016W³\u0006o\u0005øÃµ\u0012üc\u001d[\u008bìÐ¾µÎÉ¥\u009e\"0îÃÜÖL\u0010«®ôÐìzÂ\u0010û\u000e\u0005g{\u009a\u0003\u008b\u0099(3ßíÈ _0Ky\u0087;x³Sé¢G\u009bî\nK\u009eZ\u0080\u0017¦\u000fØF^\u008d-M\u001f°0\bÀÓ½ûý6\u009b;§±èM#ËyÈ^í¶ Ô\u0097".length();
            int var2 = 0;

            label40:
            while(true) {
               var19 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
               long[] var10000 = var6;
               var19 = var3++;
               long var25 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
               byte var29 = -1;

               while(true) {
                  long var37 = var25 ^ var0;
                  switch (var29) {
                     case 0:
                        var10000[var19] = var37;
                        if (var2 >= var5) {
                           db = var6;
                           gb = new Integer[17];
                           aX = b(4287, 7367938829920096293L);
                           aY = b(29521, 1189306756339250127L);
                           x = 0;
                           A = false;
                           s = 0;
                           a0 = 0;
                           t = new Vector();
                           aI = false;
                           aN = false;
                           I = false;
                           W = 0;
                           S = "";
                           e = b(29521, 1189306756339250127L);
                           return;
                        }
                        break;
                     default:
                        var10000[var19] = var37;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var4 = "ê\u0010ÛkîÇ\u0080ÇJ°b\u001e hùN";
                        var5 = "ê\u0010ÛkîÇ\u0080ÇJ°b\u001e hùN".length();
                        var2 = 0;
                  }

                  var19 = var2;
                  var2 += 8;
                  var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
                  var10000 = var6;
                  var19 = var3++;
                  var25 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                  var29 = 0;
               }
            }
         }

         var9 = var10.charAt(var8);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16543;
      if (gb[var3] == null) {
         gb[var3] = new Integer((int)(db[var3] ^ var1));
      }

      return gb[var3];
   }
}
