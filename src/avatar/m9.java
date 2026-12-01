package avatar;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class m9 {
   public static int r;
   public static Image U;
   public static t C;
   public static short[] d;
   public static short h;
   public static short Q;
   public static short[] A;
   public static final byte[] G;
   public static int z;
   public static byte s;
   public static byte O;
   public static Vector i;
   public static Vector K;
   public static final Vector F;
   public static Vector x;
   private static int N;
   private ta[] p;
   private static final Vector v9;
   private static final int[] W;
   public static mb u;
   public static li b;
   public static Image v;
   private static t R;
   private static final int[] H;
   public static int E;
   public static int f;
   private static int v0;
   public static ta g;
   public static Vector c;
   public static Vector a;
   public static Vector S;
   public static int P;
   private static final th k;
   private boolean w;
   private static int Y;
   private static int o;
   public static int B;
   public static int y;
   public static int T;
   public static int m;
   private mb X;
   private mb l;
   private mb D;
   private int Z;
   private int L;
   private int J;
   private static int j;
   private static byte q;
   public static int e;
   public static int n;
   public static Vector V;
   public static Vector M;
   public static int I;
   public static int t;
   private static final String[] ab;
   private static final long[] bb;
   private static final Integer[] cb;
   private static final long db;

   public m9() {
      b = new li(cx.JF, new ck());
      N = tn.W(3);
      z = a(3566, 8521562833868141538L);
      String[] var1 = ab;
      cs.F(var1[2]);
      cs.r(var1[15]);
      v = cs.r(var1[0]);
      if (vo.K) {
         if (vo.O == 0) {
            R = new t(cs.r(var1[8]), 21 * _9.j, 15 * _9.j);
         } else {
            R = new t(cs.r(ab[14]), 32 * _9.j, 11 * _9.j);
         }

         g = new ta();
      }

      cs.V();
   }

   public final void U() {
      if (_z.C() != vo.GB && vo.K) {
         if (vo.Gs != null || vo.E != null || vo.j != null) {
            return;
         }

         if (vo.g(0, 0, vo.N, vo.m)) {
            int var1 = vo.u();
            int var2 = vo.Z();
            if (vo.r) {
               vo.r = false;
               Y = qq.W().u;
               o = qq.W().g;
               this.w = true;
            }

            if (this.w) {
               if (vo.W && (tn.h(var1) > 20 || tn.h(var2) > 20)) {
                  qq.W().j = Y + var1;
                  qq.W().c = o + var2;
                  qq.W().X(qq.W().j + vo.f, qq.W().c + vo.V);
                  qq.W().A = System.currentTimeMillis() / db;
               }

               if (vo.G8) {
                  vo.G8 = false;
                  this.w = false;
                  if (tn.h(var1) < 10 && tn.h(var2) < 10 && !d9.T5) {
                     g.e = vo.u + qq.W().u;
                     g.X = vo.D + qq.W().g;
                     if (g.X < 0) {
                        g.X = 0;
                     }

                     GameMidlet.a_m6.x = g;
                     GameMidlet.a_m6.K();
                  }
               }
            }
         }
      }

   }

    public final void r() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [99[WHILELOOP]], but top level block is 19[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

   public static void t() {
      if (u != null) {
         int var0 = 0;
         int var1 = K.size();

         for(int var2 = 0; var2 < var1; ++var2) {
            mb var3;
            if ((var3 = (mb)K.elementAt(var2)).b != 4 && var3 == u) {
               var0 = var2;
               break;
            }
         }

         u = null;

         for(int var4 = var0 + 1; var4 < var1 && !q(var4); ++var4) {
         }

         if (u == null) {
            for(int var5 = 0; var5 <= var0 && !q(var5); ++var5) {
            }
         }
      }

   }

   private static boolean q(int var0) {
      mb var1;
      if ((var1 = (mb)K.elementAt(var0)).b != 4 && var1 != GameMidlet.a_m6 && var1.b != 6 && Math.abs(var1.H - GameMidlet.a_m6.H) / z < (var1.b == 7 ? y << 1 : y) && Math.abs(var1.G - GameMidlet.a_m6.G) / z < (var1.b == 7 ? y << 1 : y)) {
         if (var1.b != 0 || !((m6)var1).Z) {
            u = var1;
         }

         if (var1.b == 0 && !((m6)var1).Z) {
            d9.TM = (m6)K.elementAt(var0);
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean u(int var0) {
      if (var0 >= -125 && var0 < 0) {
         return true;
      } else {
         return var0 == -1 || var0 == 108 || var0 == 109 || var0 == 57 || var0 == 62 || var0 == 0 || var0 == 1 || var0 == 2 || var0 == 3 || var0 == 4 || var0 == 5 || var0 == 6 || var0 == 7 || var0 == 8 || var0 == 12 || var0 == 11 || var0 == 14 || var0 == 15 || var0 == 16 || var0 == 13 || var0 == 25 || var0 == 24 || var0 == 52 || var0 == 53 || var0 == 9 || var0 == 58 || var0 == 63 || var0 == 59 || var0 == 64 || var0 == 56 || var0 == 21 || var0 == 68 || var0 == 69 || var0 == 70 || var0 == 17 || var0 == 18 || var0 == 51 || var0 == 71 || var0 == 95 || var0 == 96 || var0 == 107 || var0 == 10 || var0 == 19;
      }
   }

   public static boolean w(int var0) {
      if (var0 >= -125 && var0 < 0) {
         return true;
      } else {
         return var0 == 55 || var0 == 93 || var0 == 78 || var0 == 89 || var0 == 27 || var0 == 28 || var0 == 29 || var0 == 84 || var0 == 85 || var0 == 86 || var0 == 83 || var0 == 87 || var0 == 54 || var0 == 67 || var0 == 81 || var0 == 71 || var0 == 79 || var0 == 92 || var0 == 52 || var0 == 94 || var0 == 95 || var0 == 96 || var0 == 97 || var0 == 98 || var0 == 100 || var0 == 103 || var0 == 101 || var0 == 104 || var0 == 23;
      }
   }

   public static boolean M(int var0) {
      if (var0 >= -125 && var0 < 0) {
         return true;
      } else {
         return var0 == 55 || var0 == 93 || var0 == 78 || var0 == 89 || var0 == 27 || var0 == 28 || var0 == 29 || var0 == 84 || var0 == 85 || var0 == 86 || var0 == 83 || var0 == 87 || var0 == 54 || var0 == 71 || var0 == 52 || var0 == 94 || var0 == 95 || var0 == 96 || var0 == 97 || var0 == 98 || var0 == 100 || var0 == 103 || var0 == 101 || var0 == 104 || var0 == 23;
      }
   }

   private void W() {
      vo.U(cx.JH, new dw());
   }

   public final boolean H(int var1, int var2) {
      int var3 = u(var1, var2);
      if ((vo.Gx == null || d4.t(var3)) && var3 != -2) {
         switch (var3) {
            case -1:
               d9.d9_P();
               d9.s();
               if (r == 25) {
                  _6.w();
               }

               if (U != null) {
                  k.b((byte)-1);
               } else {
                  d9.d9_P().a();
               }
               break;
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
               d9.d9_P();
               d9.s();
               sr.S().B(var3, -1);
               break;
            case 9:
               this.W();
               break;
            case 10:
               vo.e();
               d9.d9_P();
               d9.s();
               f = -1;
               sr.S().B(10, -1);
               break;
            case 12:
               this.W();
               break;
            case 17:
               this.W();
               break;
            case 19:
               vo.e();
               d9.d9_P();
               d9.s();
               f = -1;
               sr.S().B(19, -1);
               break;
            case 20:
               sa.r().m((short)0);
               vo.e();
               break;
            case 21:
               _o.d().J();
               break;
            case 22:
            case 26:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 60:
            case 61:
            case 65:
            case 66:
            case 67:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 90:
            case 91:
            case 92:
            case 99:
            case 102:
            case 105:
            case 106:
            default:
               if (var3 >= -125 && var3 < 0) {
                  vo.e();
                  n = var3;
                  sa.r().m((short)(var3 - -125));
                  break;
               }

               if (!GameMidlet.a_m6.D && var2 / z == 0 && var3 == 88) {
                  if (d9.m) {
                     GameMidlet.a_m6.D = true;
                  } else {
                     sr var15 = sr.S();
                     if (!d9.u) {
                        d9.u = true;
                        var15.W((byte)92);
                        var15.U();
                     }
                  }
               }

               return false;
            case 23:
               sa.r().D(9);
               vo.e();
               break;
            case 24:
               if (_6._h != null && _6._v == GameMidlet.a_m6.Y) {
                  _6.w().K(_6._v, _6._h, _6._S, _6._x, _6.S, _6.q, _6._U);
               } else {
                  vo.e();
                  _6.w().R(GameMidlet.a_m6.Y, true);
               }
               break;
            case 25:
               _6.w().M();
               break;
            case 27:
            case 56:
               if (r != 18 && r != 109 && r != 108) {
                  d9.d9_P().q();
               }
               break;
            case 28:
               _6.w().L();
               break;
            case 29:
               vo.e();
               sr.S().S(d9.Td);
               break;
            case 52:
               _6.w().b();
               break;
            case 53:
               _6.w();
               _6.A();
               break;
            case 54:
               return _p.K().i(var1, var2);
            case 55:
               vo.e();
               sa var14;
               (var14 = sa.r()).W((byte)-23);
               var14.U();
               break;
            case 57:
               d9.d9_P();
               d9.s();
               d9.d9_P().P((byte)1);
               break;
            case 58:
               d9.d9_P().P((byte)2);
               break;
            case 59:
               d9.d9_P().P((byte)3);
               break;
            case 62:
               d9.d9_P();
               d9.s();
               d9.d9_P().P((byte)6);
               break;
            case 63:
               d9.d9_P().P((byte)7);
               break;
            case 64:
               d9.d9_P().P((byte)8);
               break;
            case 68:
            case 69:
            case 70:
               d9.d9_P();
               d9.V(var3 - 67);
               break;
            case 71:
               vo.e();
               sa.r().M((byte)-1);
               break;
            case 78:
               d9.d9_P().l(cx.Gg, 5);
               break;
            case 83:
               var1 /= z;
               var3 = var2 / z;
               var2 = var1;
               if (k9.q != null) {
                  for(int var12 = 0; var12 < k9.q.size(); ++var12) {
                     uv var20 = (uv)k9.q.elementAt(var12);

                     for(int var5 = 0; var5 < var20.J.size(); ++var5) {
                        ta var6;
                        if ((var6 = (ta)var20.J.elementAt(var5)).e == var2 && var6.X == var3 && r + 1 == var6.A) {
                           Vector var13;
                           (var13 = new Vector()).addElement(new li(cx.Jr, new wv(var20)));
                           var13.addElement(new li(cx.dp, new h8()));
                           vo.b(var20.I, var13);
                           return true;
                        }
                     }
                  }
               }
               break;
            case 84:
               _6.w().f((byte)2);
               break;
            case 85:
               _6.w().f((byte)3);
               break;
            case 86:
               var1 = d(var1, var2);
               var2 = d(mt.x.e, mt.x.X);
               _6.w();
               _6.j(2, var1 - var2, _6._r);
               break;
            case 87:
               var1 = d(var1, var2);
               var2 = d(mk.s.e, mk.s.X);
               _6.w();
               _6.j(1, var1 - var2, _6.W);
               break;
            case 89:
               if (r != 108 && r != 109) {
                  if (r == 13) {
                     var1 = 2;
                  } else {
                     var1 = 3;
                  }
               } else {
                  var1 = 1;
               }

               sa.r().C(var1);
               vo.e();
               break;
            case 93:
               d9.d9_P().l(cx.Gg, 4);
               break;
            case 94:
               sa.r().C(4);
               vo.e();
               break;
            case 95:
               vo.e();
               _6.O = GameMidlet.a_m6.H;
               _6._D = GameMidlet.a_m6.G;
               ep.u().T(0, 0);
               break;
            case 96:
               vo.e();
               _6.O = GameMidlet.a_m6.H;
               _6._D = GameMidlet.a_m6.G;
               ep.u().U(0, 0);
               break;
            case 97:
               _6.w().R();
               break;
            case 98:
               _6.w().G();
               break;
            case 100:
               d9.d9_P();
               d9.W(5);
               break;
            case 101:
               d9.d9_P();
               d9.W(6);
               break;
            case 103:
               d9.d9_P();
               d9.W(3);
               break;
            case 104:
               d9.d9_P();
               d9.W(4);
               break;
            case 107:
               vo.e();
               d9.TW = r;
               sa.r().D(12);
               break;
            case 108:
            case 109:
               T = GameMidlet.a_m6.H;
               m = GameMidlet.a_m6.G;
               vo.e();
               d9.T6 = 1;
               sa.r().m((short)4);
               break;
            case 110:
               vo.e();
               sj.V().c(GameMidlet.a_m6.Y);
               break;
            case 111:
               vo.e();
               sa var4;
               (var4 = sa.r()).W((byte)-105);
               var4.U();
               break;
            case 112:
               if (GameMidlet.a_m6.w != 14) {
                  _o.d().d = GameMidlet.a_m6.G;
                  if ((var1 = var1 / z * z + z / 2 + 1) < GameMidlet.a_m6.H) {
                     _o.d().w = var1 + z;
                  } else {
                     _o.d().w = var1 - z;
                  }

                  GameMidlet.a_m6.f(var1, var2 / z * z + 5);
                  d9.d9_P();
                  d9.b(GameMidlet.a_m6.H, GameMidlet.a_m6.G, GameMidlet.a_m6.r, GameMidlet.a_m6.kV);
                  GameMidlet.a_m6.Z((byte)14);
                  sj.V().N(14);
               }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void h(Graphics var0) {
      if (a != null) {
         for(int var1 = 0; var1 < a.size(); ++var1) {
            ((my)a.elementAt(var1)).V(var0);
         }
      }

   }

   public final void U(Graphics var1) {
      vo.U(var1);
      vo.U(var1);
      var1.translate(-qq.W().u, -qq.W().g);
      this.Y(var1);
   }

   public final void Y(Graphics var1) {
      if (U == null) {
         var1.setColor(1);
         var1.fillRect(qq.W().u, qq.W().g, vo.N, vo.m);
      } else {
         var1.setColor(E);
         var1.fillRect(qq.W().u, qq.W().g, vo.N, vo.m);
         int var2 = qq.W().u * 30 / 210;
         int var3 = (qq.W().u - var2) / (96 * _9.j);
         int var4 = -(94 - z + z / 2) * _9.j;
         if (r == 107) {
            var4 += 41 * _9.j;
         }

         for(int var5 = var3; var5 <= var3 + vo.N / (96 * _9.j) + 1; ++var5) {
            var1.drawImage(U, var2 + var5 * 96 * _9.j, var4, 0);
         }

         if (x != null) {
            for(int var12 = 0; var12 < x.size(); ++var12) {
               ta var6 = (ta)x.elementAt(var12);
               int var7 = qq.W().u * (30 + var6.k * 3) / 210;
               k9.J(var1, var6.A, var6.e + var7, var6.X, 33);
            }
         }

         int var13;
         if ((var13 = v9.size()) > 0) {
            for(int var15 = 0; var15 < var13; ++var15) {
               ta var20 = (ta)v9.elementAt(var15);
               var1.setColor(W[var20.A]);
               var1.fillRect(var20.e + var2, var20.X, 1, 1);
            }
         }

         if (this.p != null) {
            for(int var16 = 0; var16 < this.p.length; ++var16) {
               var1.drawImage(_w.wq[0], this.p[var16].e, this.p[var16].X, 0);
            }
         }

         if (vo.k.size() > 0) {
            for(int var17 = 0; var17 < vo.k.size(); ++var17) {
               vo.k.elementAt(var17);
            }
         }

         if (c != null) {
            for(int var18 = 0; var18 < c.size(); ++var18) {
               ((my)c.elementAt(var18)).V(var1);
            }
         }

         if (vo.N > h * z) {
            var1.setColor(0);
            var1.fillRect(qq.W().u, qq.W().g, -qq.W().u, vo.m);
            var1.fillRect(h * z * _9.j, qq.W().g, -qq.W().u, vo.m);
         }
      }

      int var9;
      if ((var9 = (qq.W().u + vo.N) / z + 1) > h) {
         var9 = h;
      }

      int var10;
      if ((var10 = (qq.W().g + vo.m) / z + 1) > Q) {
         var10 = Q;
      }

      int var11;
      if ((var11 = qq.W().u / (z * _9.j)) < 0) {
         var11 = 0;
      }

      for(int var14 = 0; var14 < var10; ++var14) {
         for(int var19 = var11; var19 < var9; ++var19) {
            short var21;
            if ((var21 = d[var14 * h + var19]) != -1) {
               int var8 = var21 / C.b;
               C.h(var8, var21 % C.b, var19 * z * _9.j, var14 * z * _9.j, var1);
            }
         }
      }

      if (R != null && B != -1 && GameMidlet.a_m6.y > 0) {
         R.H(g.A / 2, g.e, g.X, B, 3, var1);
      }

   }

   public final void m(Graphics var1) {
      this.Z = 0;
      this.L = 0;
      this.J = 0;

      while(this.Z < K.size() || this.L < i.size() || this.J < F.size()) {
         this.X = this.l = this.D = null;
         if (this.Z < K.size()) {
            this.X = (mb)K.elementAt(this.Z);
         }

         if (this.L < i.size()) {
            this.l = (mb)i.elementAt(this.L);
         }

         if (this.J < F.size()) {
            this.D = (mg)F.elementAt(this.J);
         }

         if (this.X == null || this.l != null && this.X.G >= this.l.G || this.D != null && this.X.G >= this.D.G) {
            if (this.l == null || this.D != null && this.l.G >= this.D.G) {
               if (this.D != null) {
                  this.D.V(var1);
                  ++this.J;
               }
            } else {
               this.l.V(var1);
               ++this.L;
            }
         } else {
            this.X.V(var1);
            ++this.Z;
         }
      }

      if (vo.O == 0 && u != null) {
         var1.drawImage(d9.l, u.H * _9.j, (u.G - (u.b == 7 ? 10 : u.p)) * _9.j - j / 2, 3);
      }

      if (th.i) {
         k.G(var1);
      }

   }

   private static void i() {
      v9.removeAllElements();
      if (s != 0 && N != 0 && O == -1) {
         if (r != 9 && r != 12) {
            int var2 = tn.W(vo.N / 10);

            for(int var3 = 0; var3 < var2; ++var3) {
               v9.addElement(new ta(tn.W(h * z), -(38 + tn.W(vo.V)), tn.W(4)));
            }

            return;
         }

         int var0 = tn.W(vo.N / 10);

         for(int var1 = 0; var1 < var0; ++var1) {
            v9.addElement(new ta(tn.W(h * z), -(98 + tn.W(vo.V)), tn.W(4)));
         }
      }

   }

   public static InputStream u_stream(int var0) {
      cs.h = new cs(ab[3]);
      String var3 = "" + var0;
      byte[] var4 = cs.h.b(var3);
      ByteArrayInputStream var1 = null;
      if (var4 != null) {
         try {
            var1 = new ByteArrayInputStream(var4);
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }

      return var1;
   }

    public final void X(int var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [16[TRYBLOCK]], but top level block is 23[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void v(InputStream var0, int var1_1, boolean var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [48[TRYBLOCK]], but top level block is 202[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

   private static ta E_ta(int var0) {
      if (var0 + 1 < A.length && A[var0] == A[var0 + 1]) {
         for(int var3 = var0; var3 < A.length; ++var3) {
            if (A[var3] != A[var3 + 1]) {
               int var4 = z;
               if (var0 / h == Q - 1) {
                  var4 = -z;
               }

               return new ta(V(var0) + (var3 - var0 + 1) * z / 2, q_int(var0) + z / 2 + var4);
            }
         }
      } else if (var0 + h < A.length && A[var0] == A[var0 + h]) {
         for(int var1 = var0; var1 < A.length; var1 += h) {
            if (A[var1] != A[var1 + h]) {
               int var2 = -z;
               if (var0 % h == 0) {
                  var2 = z;
               }

               return new ta(V(var0) + z / 2 + var2, q_int(var0) + ((var1 - var0) / h + 1) * z / 2);
            }
         }
      }

      return null;
   }

   public static void G(int var0, int var1, int var2) {
      if (P == -1) {
         Object var3;
         if (var0 > 0) {
            var3 = new mv(var0, var1, var2);
         } else {
            var3 = new mf(var0, var1, var2, 0);
         }

         i.addElement(var3);
      }

   }

   private static void z(int var0, int var1) {
      if (P == -1) {
         mv var2 = new mv(var0, V(var1) + P(var1, d), q_int(var1) + z - 4);
         i.addElement(var2);
      }

   }

   private static int V(int var0) {
      return var0 % h * z;
   }

   private static int q_int(int var0) {
      return var0 / h * z;
   }

   private static void L(int var0, byte var1, int var2) {
      A[var0] = (short)var1;
      d[var0] = (short)var2;
   }

   private static void Z(int var0, byte var1) {
      A[var0] = (short)var1;
      if (var0 / h == 0) {
         d[var0] = 43;
      } else {
         d[var0] = 6;
      }
   }

   public static void D(int var0, int var1) {
      A[var1 * h + var0] = 51;
   }

   private static void Y(String var0, int var1, int var2) {
      if (w9.g().r) {
         i.addElement(new m3(var0, var1, var2));
      }

   }

   public static void n() {
      if (M != null && V != null) {
         for(int var0 = 0; var0 < M.size(); ++var0) {
            m5 var1;
            v4 var2 = F((var1 = (m5)M.elementAt(var0)).f);
            x(var1, var2);
            m5 var3;
            (var3 = new m5(var1.u, var1.H * z, var1.G * z, var1.X, var1.f)).h = var1.h;
            i.addElement(var3);
         }

         c(i);
      }

   }

   private static void y(int var0) {
      for(int var1 = 0; var1 < k9.Q.size(); ++var1) {
         m5 var2;
         if ((var2 = (m5)k9.Q.elementAt(var1)).u == var0) {
            v4 var3 = k9.p(var2.f);
            x(var2, var3);
            i.addElement(new m5(var2.u, var2.H * z, var2.G * z, var2.X, var2.f));
         }
      }

      if (k9.q != null) {
         for(int var5 = 0; var5 < k9.q.size(); ++var5) {
            uv var6 = (uv)k9.q.elementAt(var5);

            for(int var7 = 0; var7 < var6.J.size(); ++var7) {
               ta var4;
               if ((var4 = (ta)var6.J.elementAt(var7)).A == var0) {
                  if (var4.X * h + var4.e >= 0 && var4.X * h + var4.e < A.length) {
                     A[var4.X * h + var4.e] = 83;
                  }

                  Y(var6.y, var4.e * z + z / 2, var4.X * z + z / 2);
               }
            }
         }
      }

   }

   private void O() {
      this.p = null;
      if (s != 1) {
         this.p = new ta[4];

         for(int var1 = 0; var1 < this.p.length; ++var1) {
            int var2 = qq.W().u + tn.W(vo.N / 20 + 5) * 20;
            int var3 = -110 - tn.W(3) * 10;
            this.p[var1] = new ta(var2, var3);
         }

         tn.h();
      }

   }

   public static Vector c(Vector var0) {
      try {
         int var1 = var0.size();

         for(int var2 = 0; var2 < var1 - 1; ++var2) {
            mb var3 = (mb)var0.elementAt(var2);

            for(int var4 = var2 + 1; var4 < var1; ++var4) {
               mb var5 = (mb)var0.elementAt(var4);
               if (var3.G > var5.G) {
                  var0.setElementAt(var3, var4);
                  var0.setElementAt(var5, var2);
                  var3 = var5;
               }
            }
         }
      } catch (Exception var6) {
      }

      return var0;
   }

   private static void A() {
      vo.k.removeAllElements();
      i.removeAllElements();
      K.removeAllElements();
      F.removeAllElements();
      c = null;
      a = null;
      S = null;
      System.gc();
   }

   public static boolean R(int var0, int var1) {
      if ((var0 = u(var0, var1)) != 80 && var0 != 51) {
         return GameMidlet.a_m6.M == -5 && (var0 == 79 || var0 == 81 || var0 == 92 || var0 == 67);
      } else {
         return true;
      }
   }

   public static int u(int var0, int var1) {
      return var0 >= 0 && var0 <= h * z && var1 / z * h + var0 / z >= 0 && var1 / z * h + var0 / z < A.length ? A[var1 / z * h + var0 / z] : -2;
   }

   public static int d(int var0, int var1) {
      return var0 >= 0 && var0 <= h * z && var1 / z * h + var0 / z < A.length ? var1 / z * h + var0 / z : -1;
   }

   public static m6 E(int var0) {
      for(int var1 = 0; var1 < K.size(); ++var1) {
         mb var2;
         if ((var2 = (mb)K.elementAt(var1)).b == 0 && ((m8)var2).Y == var0) {
            return (m6)var2;
         }
      }

      return null;
   }

   public static void J(byte var0) {
      for(int var1 = 0; var1 < vo.k.size(); ++var1) {
         ((k6)vo.k.elementAt(var1)).H = true;
      }

      if (var0 != -1) {
         ky var2 = new ky(var0, 0);
         vo.k.addElement(var2);
      }

      O = var0;
   }

   public static void n(m6 var0) {
      if (var0.kL != -1) {
         mi var1 = new mi(var0);
         K.addElement(var1);
      }

   }

   public static mi k(int var0) {
      for(int var1 = 0; var1 < K.size(); ++var1) {
         mb var2;
         if ((var2 = (mb)K.elementAt(var1)).b == 4 && ((mi)var2).g.Y == var0) {
            return (mi)var2;
         }
      }

      return null;
   }

   public static void M(m6 var0) {
      K.addElement(var0);
      var0.Y();
   }

   public static void e(m6 var0) {
      K.removeElement(var0);
      mi var1;
      if ((var1 = k(var0.Y)) != null) {
         K.removeElement(var1);
      }

   }

   public static void d(mb var0) {
      if (u == var0) {
         u = null;
      }

      K.removeElement(var0);
   }

   public final void M(byte var1, byte[] var2) {
      P = var1;
      C = new t(tn.N(var2), z * _9.j, _9.j * z);
      this.G();
      vo.GL = 0;
   }

   private static void B(int var0, short[] var1) {
      if (var0 % h == 0) {
         var1[var0] = var1[var0 + 1];
      } else {
         var1[var0] = var1[var0 - 1];
      }
   }

   public final void G() {
      th.i = false;
      A();
      M(GameMidlet.a_m6);
      short[] var1 = new short[d.length];
      A = new short[d.length];
      byte[] var2 = new byte[100];
      byte var3 = 0;

      for(int var4 = 0; var4 < d.length; ++var4) {
         var1[var4] = d[var4];
      }

      for(int var7 = 0; var7 < d.length; ++var7) {
         if (d[var7] < C.b) {
            d[var7] = -4;
         } else if (d[var7] < C.b << 1) {
            d[var7] = -5;
         } else {
            int var5;
            switch (var5 = d[var7] - (C.b << 1)) {
               case 0:
                  d[var7] = 98;
                  mv var6 = new mv(846, V(var7) + z / 2, q_int(var7) + z / 2);
                  i.addElement(var6);
                  break;
               case 1:
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 10:
               case 11:
               default:
                  Y(var7, var2[var5], 0);
                  A[var7] = (byte)(var5 + -125);
                  d[var7] = -3;
                  break;
               case 2:
                  d[var7] = 139;
                  break;
               case 3:
                  d[var7] = 152;
                  break;
               case 12:
                  d[var7] = 150;
                  break;
               case 13:
                  d[var7] = 151;
                  break;
               case 14:
                  Y(var7, var3, 0);
                  ++var3;
                  d[var7] = 184;
                  var1[var7] = 33;
                  break;
               case 15:
                  var1[var7] = 0;
                  d[var7] = 185;
            }

            if (var5 > 0 && var2[var5] == 0 && var5 - 1 < d9.TX.length && d9.TX[var5 - 1] != -1) {
               mv var8 = new mv(d9.TX[var5 - 1], V(var7) + P(var7, var1), q_int(var7) + z - 4);
               i.addElement(var8);
            }

            if (var5 != 14) {
               B(var7, var1);
            }

            ++var2[var5];
         }
      }

      qq.n = false;
      GameMidlet.a_m6.w = 0;
      v((InputStream)null, d9.Td + 1, false);
      r = d9.Td;
      d = var1;
      qq.W().v(d9.Td + 1);
      vo.p();
      v0 = -1;
      f = -1;
      n();
      sr.S().B(d9.Td, -1);
   }

   private static int P(int var0, short[] var1) {
      for(int var2 = var0; var2 < var1.length; ++var2) {
         if (var1[var2] != var1[var2 + 1]) {
            return (var2 - var0 + 1) * z / 2;
         }
      }

      return 0;
   }

   private static void Y(int var0, byte var1, int var2) {
      if (var1 == 0) {
         if (var0 + 1 < d.length && d[var0] == d[var0 + 1]) {
            for(int var5 = var0; var5 < d.length; ++var5) {
               if (d[var5] != d[var5 + 1]) {
                  String var10000;
                  if (var2 != 1) {
                     var10000 = cx.BN;
                  } else {
                     String[] var3 = ab;
                     var10000 = var3[11];
                  }

                  Y(var10000, V(var0) + (var5 - var0 + 1) * z / 2, q_int(var0) + (P == -1 ? z / 2 : z) + (var2 == 2 ? z / 2 : 0));
                  return;
               }
            }

            return;
         }

         if (var0 + h < d.length && d[var0] == d[var0 + h]) {
            for(int var4 = var0; var4 < d.length; var4 += h) {
               if (d[var4] != d[var4 + h]) {
                  Y(var2 != 1 ? cx.BN : ab[5], V(var0) + 3, q_int(var0) + ((var4 - var0) / h + 1) * z / 2);
                  return;
               }
            }
         }
      }

   }

   private static void x(m5 var0, v4 var1) {
      byte var2 = 88;
      if (var1.b == 1) {
         var2 = 79;
      } else if (var1.b == 2) {
         var2 = 67;
      }

      for(int var3 = 0; var3 < var1.f.size(); ++var3) {
         ta var4 = (ta)var1.f.elementAt(var3);
         A[(var0.G + var4.X) * h + var0.H + var4.e] = (short)var2;
      }

   }

   public static void q(byte var0, byte var1, int var2, int var3) {
      I = var2;
      t = var3;
      P = -1;
      vo.e();
      if (GameMidlet.a_int != 9) {
         sa.r().D(9);
      }

      sr.S().B(var0, var1);
   }

   public static v4 F(int var0) {
      var0 = var0;
      int var1 = V.size();

      for(int var2 = 0; var2 < var1; ++var2) {
         v4 var3;
         if ((var3 = (v4)V.elementAt(var2)).S == var0) {
            return var3;
         }
      }

      return null;
   }

   static {
      String[] var15 = new String[]{
         "s0", // [0]
         "/wedding.png", // [1]
         "/effect.av", // [2]
         "/a.clazz", // [3]
         "/data/data", // [4]
         "thoat", // [5]
         "chu hon", // [6]
         "/data.png", // [7]
         "focus", // [8]
         "/tileDuaXe.png", // [9]
         "/data/h", // [10]
         "thoat", // [11]
         "/bg.av", // [12]
         "index: ", // [13]
         "focus", // [14]
         "den" // [15]
      };
      ab = var15;
      long var2 = 3492700205342119002L;
      long[] var8 = new long[25];
      int var5 = 0;
      String var6 = "\u0091\t9üXªùf®\u009a\tø+\bÚVê\u0090g\u0002×±Vh¬»GÉÌ!\u0015{¥Yg÷n\u0091>}cF¹G8uûBË\\K\u0000g$\u0085Ü\u0083\b\u001e\u000b\u0014*Þ\u000fÅÇa\têW\u0006?5¬\u001fADOQ¨\u001a\u0004« \u0087b^±êêt¶¿Ì\r\fJÐHÜz\u0090U.eÜ\u001b\u001e[3'gS\u008aÆÙ:T\u0017\u008aèiii\u0096\u007f\u0016|\u0087\u0094bI{\u0089Þ ;HwÒ\u0000Uy¸ÝW\u00919m¸g jø\u0011¨\bJ*\u00adöþf<¦\u0087\u009e\u0084¾\u001aÐ+7ò\u0004×È\":tÙ\u0088+Þ";
      int var7 = "\u0091\t9üXªùf®\u009a\tø+\bÚVê\u0090g\u0002×±Vh¬»GÉÌ!\u0015{¥Yg÷n\u0091>}cF¹G8uûBË\\K\u0000g$\u0085Ü\u0083\b\u001e\u000b\u0014*Þ\u000fÅÇa\têW\u0006?5¬\u001fADOQ¨\u001a\u0004« \u0087b^±êêt¶¿Ì\r\fJÐHÜz\u0090U.eÜ\u001b\u001e[3'gS\u008aÆÙ:T\u0017\u008aèiii\u0096\u007f\u0016|\u0087\u0094bI{\u0089Þ ;HwÒ\u0000Uy¸ÝW\u00919m¸g jø\u0011¨\bJ*\u00adöþf<¦\u0087\u009e\u0084¾\u001aÐ+7ò\u0004×È\":tÙ\u0088+Þ".length();
      int var4 = 0;

      label44:
      while(true) {
         int var28 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var28, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var21 = var8;
         var28 = var5++;
         long var39 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
         byte var48 = -1;

         while(true) {
            long var58 = var39 ^ var2;
            switch (var48) {
               case 0:
                  var21[var28] = var58;
                  if (var4 >= var7) {
                     bb = var8;
                     cb = new Integer[25];
                     long var0 = 2711004760243080810L;
                     var39 = 2711004760243080718L ^ var0;
                     var28 = -1;
                     db = var39;
                     r = -1;
                     G = new byte[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 3, 3, 3, 3, 3, 2, -1, -1, -1, 0, 0, 0, 2, 2};
                     z = a(27755, 166544353606423165L);
                     s = 0;
                     O = -1;
                     i = new Vector();
                     K = new Vector();
                     F = new Vector();
                     N = 0;
                     v9 = new Vector();
                     W = new int[]{a(7033, 1598980222698857832L), a(16914, 9165390964640087045L), a(12619, 7024032746888597331L), a(12235, 3740199644113801681L)};
                     H = new int[]{a(11429, 9167450652599653027L), 21};
                     f = -1;
                     v0 = -1;
                     P = -1;
                     k = new th();
                     B = -1;
                     y = a(15405, 5166543949357679153L);
                     T = -1;
                     m = -1;
                     j = 0;
                     e = 0;
                     n = -1;
                     I = -1;
                     t = -1;
                     break label44;
                  }
                  break;
               default:
                  var21[var28] = var58;
                  if (var4 < var7) {
                     continue label44;
                  }

                  var6 = ",ÁG¬B~ý0\u001cVÌÛú$x\u000e";
                  var7 = ",ÁG¬B~ý0\u001cVÌÛú$x\u000e".length();
                  var4 = 0;
            }

            var28 = var4;
            var4 += 8;
            var9 = var6.substring(var28, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var21 = var8;
            var28 = var5++;
            var39 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
            var48 = 0;
         }
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15902;
      if (cb[var3] == null) {
         cb[var3] = new Integer((int)(bb[var3] ^ var1));
      }

      return cb[var3];
   }
}