package avatar;

import java.io.*;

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
   public static Vector[] _E;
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
   private final short[] _6arr = new short[]{33, 34, 35, 36, 37};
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
   private static byte[][] _B;
   private static li _0;
   private static li e;
   private static li _p;
   private static li a;
   private static li _8;
   private static li _G;
   public static md m;
   public final Vector _Y;
   private boolean _a;
   private boolean _9b;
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
   private static long[] gb;
   private static Long[] hb;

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
         _b = avatar.t.j(var1[20], 24 * _9.j, 24 * _9.j);
         _W = avatar.t.j(var1[41], 16 * _9.j, 16 * _9.j);
         (_N = new Image[2])[0] = cs.r("w");
         _N[1] = cs.r("g");
         r = avatar.t.j(var1[45], 13 * _9.j, 9 * _9.j);
         _c = avatar.t.j("m", 27 * _9.j, 17 * _9.j);
         _d = avatar.t.j(var1[62], 13 * _9.j, 13 * _9.j);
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
      this._9b = false;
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
      G = avatar.t.j(var1[0], 9 * _9.j, 13 * _9.j);
      cs.V();
      this.g();
      T();
      _8 = new li(cx.J8, 8);
      _G = new li(cx.JF, 9);
      new li(cx.JF, 16, this);
      new li(cx.dp, 18, this);
   }

    public static int int_Q(int n2) {
        int n3 = 1;
        while (true) {
            block5: {
                try {
                    try {
                        if (n3 > 60) break;
                        if (t1.L((int)n2).Z.indexOf(f[38] + n3 + f[31]) == -1) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    return n3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            ++n3;
        }
        return 0;
    }

    private void v() {
        Vector<l0> vector = new Vector<l0>();
        for (int i2 = 0; i2 < _2.size(); ++i2) {
            avatar.y y2 = (avatar.y)_2.elementAt(i2);
            e6 e62 = _6.i(y2.B);
            try {
                block7: {
                    try {
                        try {
                            if (e62.l != 5) continue;
                            if (e62.Y == 4) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        if (e62.Y != 101) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                vector.addElement(new l0(e62.w, new s8(this, y2), e62));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
        _6.i(vector);
    }

   private void g() {
      this._Y.addElement(d9.d9_P().TV);
      li var1 = new li(cx.JR, 20);
      this._Y.addElement(var1);
   }

   private void j() {
      Vector var1 = new Vector();

      for(int var2 = 0; var2 < _n.size(); ++var2) {
         avatar.y var3;
         avatar.y var10000 = var3 = (avatar.y)_n.elementAt(var2);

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

    private void void_c() {
        block38: {
            Object object;
            block39: {
                block43: {
                    block44: {
                        block45: {
                            int n2 = this.q(_6._L.e, _6._L.X);
                            try {
                                if (n2 - _h.size() == 0) {
                                    vo.e();
                                    ep.u().L(_v);
                                    return;
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            try {
                                if (n2 < 0 || n2 >= _h.size()) break block38;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            object = (mu)_h.elementAt(n2);
                            try {
                                if (((mu)object).Z == 5) {
                                    this.C();
                                    return;
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            try {
                                try {
                                    block41: {
                                        try {
                                            try {
                                                block42: {
                                                    try {
                                                        try {
                                                            block40: {
                                                                try {
                                                                    try {
                                                                        if (((mu)object).V != -1) break block39;
                                                                        if (((mu)object).j != 1) break block40;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw numberFormatException;
                                                                    }
                                                                    if (((mu)object).f == this._6arr[1]) break block41;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw numberFormatException;
                                                                }
                                                            }
                                                            if (((mu)object).j != 2) break block42;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                        if (((mu)object).f == this._T[1]) break block41;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                }
                                                if (((mu)object).j != 3) break block39;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                            if (((mu)object).f != this._q[1]) break block39;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                    }
                                    if (_n.size() == 0) break block43;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                if (Q != -1) break block44;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            object = new Vector();
                            int n3 = this.q(_6._L.e, _6._L.X);
                            mu mu2 = (mu)_h.elementAt(n3);
                            mu mu3 = null;
                            if (n3 > 0) {
                                mu3 = (mu)_h.elementAt(n3 - 1);
                            }
                            for (int i2 = 0; i2 < _n.size(); ++i2) {
                                avatar.y y2 = (avatar.y)_n.elementAt(i2);
                                try {
                                    if (t1.q(y2.B) == null) continue;
                                    ((Vector)object).addElement(new ls(y2.C + "(" + y2.c + ")", i2, y2));
                                    continue;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                            }
                            try {
                                block47: {
                                    try {
                                        try {
                                            block46: {
                                                try {
                                                    try {
                                                        if (_v != GameMidlet.a_m6.Y) break block45;
                                                        if (mu2.j != 1) break block46;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    if (n3 == 0) break block47;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw numberFormatException;
                                                }
                                            }
                                            if (n3 <= 0) break block45;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        if (mu2.j >= mu3.j) break block45;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                }
                                ((Vector)object).addElement(new lk(cx.G));
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        _6.i((Vector)object);
                    }
                    return;
                }
                vo.I(cx.J0);
                return;
            }
            this.p((mu)object);
        }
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
         e6 var10000 = var5 = i(((avatar.y)_2.elementAt(var4)).B);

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

    private void p(mu mu2) {
        Object object;
        Object object2;
        Object vector;
        block58: {
            int n2;
            block60: {
                block59: {
                    block57: {
                        block56: {
                            block53: {
                                block55: {
                                    n2 = this.q(_6._L.e, _6._L.X);
                                    vector = (mu)_h.elementAt(n2);
                                    object2 = null;
                                    if (n2 > 0) {
                                        object2 = (mu)_h.elementAt(n2 - 1);
                                    }
                                    object = null;
                                    try {
                                        try {
                                            block54: {
                                                try {
                                                    try {
                                                        if (_v != GameMidlet.a_m6.Y) break block53;
                                                        if (((mu)((Object)vector)).j >= 3) break block54;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    if (n2 == 0) break block55;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw numberFormatException;
                                                }
                                            }
                                            if (n2 <= 0) break block53;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        if (((mu)((Object)vector)).j >= ((mu)object2).j) break block53;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                }
                                object = new l5(cx.G);
                            }
                            try {
                                try {
                                    try {
                                        if (mu2.V == -1 || mu2.Z >= 6) break block56;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    if (mu2.f != 36) break block56;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                this.Z(new sn(this));
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        try {
                            if (mu2.V != -1 && mu2.Z < 6) break block57;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        vector = new q(this, mu2);
                        if (object != null) {
                            Vector<li> vector2 = new Vector<li>();
                            vector2.addElement(new lw(cx.BB, (hm)((Object)vector)));
                            vector2.addElement((li)object);
                            _6.i(vector2);
                            return;
                        }
                        this.Z((hm)((Object)vector));
                    }
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        if (mu2.V == -1 || mu2.Z >= 6) break block58;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    if (n2 >= _h.size()) break block58;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                if (_2.size() <= 0) break block58;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            if (!mu2.A) break block59;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        this.T(n2, 7);
                        break block58;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                try {
                    if (!mu2.y) break block60;
                    this.T(n2, 3);
                    break block58;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                if (mu2.C < 80) {
                    this.T(n2, 2);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
        if (Q == -1) {
            vector = new Vector<li>();
            u6 u62 = new u6(cx.Gz);
            try {
                ((Vector)vector).addElement(u62);
                if (_v == GameMidlet.a_m6.Y) {
                    ((Vector)vector).addElement(new ll(cx.BB, new q9(this, mu2)));
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            try {
                if (object != null) {
                    ((Vector)vector).addElement((li)object);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            for (int i2 = 0; i2 < _2.size(); ++i2) {
                block62: {
                    object2 = (avatar.y)_2.elementAt(i2);
                    object = _6.i(((avatar.y)object2).B);
                    try {
                        try {
                            block63: {
                                try {
                                    try {
                                        block61: {
                                            try {
                                                try {
                                                    if (((e6)object).Y != 0) continue;
                                                    if (((e6)object).l != 3) break block61;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw numberFormatException;
                                                }
                                                if (mu2.y) break block62;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                        }
                                        if (((e6)object).l != 7) break block63;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    if (mu2.A) break block62;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                            }
                            if (((e6)object).l == 3) continue;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        if (((e6)object).l == 7) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                object2 = ((e6)object).w + "(" + ((avatar.y)object2).c + ")";
                ((Vector)vector).addElement(new l0((String)object2, i2, (e6)object));
            }
            _6.i((Vector)vector);
        }
    }

   public static void i(Vector var0) {
      int var1 = m9.z * _9.j;
      if (vo.K) {
         var1 += var1 / 3;
      }

      avatar.__.G().p(var0, vo.f, var1, var1);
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

                                                                     avatar._z.C().h();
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

                                                               avatar.r.c().A(false);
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

                                             avatar._c._c_R().A(true);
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
      avatar._z.C().h();
   }

    public final void j(int var1_1, int var2_7) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 19[SWITCH]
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

   private void c(int var1) {
      (new Thread(new cg(this, var1))).start();
   }

    public final void O(mq mq2, int n2) {
        while (true) {
            boolean bl = false;
            for (int i2 = 0; i2 < _2.size(); ++i2) {
                avatar.y y2 = (avatar.y)_2.elementAt(i2);
                _6.i(y2.B);
                if (y2.B != n2) continue;
                de.Y = true;
                String[] stringArray = f;
                vo.a(stringArray[18]);
                ep.u().U(_v, mq2.Y, y2.B);
                bl = true;
                long l10 = System.currentTimeMillis();
                while (true) {
                    block12: {
                        try {
                            try {
                                if (!de.Y) break;
                                if (System.currentTimeMillis() - l10 <= _6.c(27925, 4528650972946281948L)) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            de.Y = false;
                            _6.H(1000);
                            vo.I(f[25]);
                            return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    _6.H(10);
                }
                _6.H(550);
                break;
            }
            if (bl) break;
            de.N = true;
            ep.u().b((short)n2, (byte)50, 1);
            long l11 = System.currentTimeMillis();
            while (true) {
                block13: {
                    try {
                        try {
                            if (!de.N) break;
                            if (System.currentTimeMillis() - l11 <= _6.c(5733, 8623665567768759982L)) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        de.N = false;
                        vo.I(f[25]);
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                _6.H(10);
            }
            _6.H(550);
        }
    }

   public final void C(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private void t() {
      Vector var1 = new Vector();

      for(int var2 = 0; var2 < _n.size(); ++var2) {
         avatar.y var3;
         avatar.y var10000 = var3 = (avatar.y)_n.elementAt(var2);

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

    public static boolean F(short s10, int n2) {
        block12: {
            int n3;
            int n4;
            avatar.y y2 = avatar.y.w(_n, s10);
            try {
                n3 = n4 = y2 != null ? y2.c : 0;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            if (n3 < n2) {
                int n5;
                byte by;
                short s11;
                ep ep2;
                block14: {
                    block13: {
                        k7 k72 = t1.q(s10);
                        try {
                            try {
                                if (k72 == null) break block12;
                                de.N = true;
                                ep2 = ep.u();
                                s11 = s10;
                                by = (byte)(99 - n4);
                                if (k72.K[0] <= 0) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            n5 = 1;
                            break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    n5 = 2;
                }
                ep2.b(s11, by, n5);
                long l10 = System.currentTimeMillis();
                while (true) {
                    block15: {
                        try {
                            try {
                                if (!de.N) break;
                                if (System.currentTimeMillis() - l10 <= _6.c(19175, 5689719636785664554L)) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            de.N = false;
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    _6.H(100);
                }
                _6.H(1000);
            }
        }
        return true;
    }

   private static void f() {
      try {
         if (GameMidlet.a_m6.Y != _v) {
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
        for (int i2 = 0; i2 < _S.size(); ++i2) {
            ul ul2;
            mq mq2;
            block7: {
                mq2 = (mq)_S.elementAt(i2);
                ul2 = t1.L(mq2.A);
                try {
                    try {
                        if (mq2.I <= 0) continue;
                        mq2.I = 0;
                        if (ul2.Q != 1) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    _6.b(mq2);
                    _6.W(-50);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                if (ul2.Q != 2) continue;
                _6.b(mq2);
                _6.W(-51);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

    public static int int_Q2(int n2) {
        int n3 = 1;
        while (true) {
            block5: {
                try {
                    try {
                        if (n3 > 60) break;
                        if (t1.L((int)n2).Z.indexOf(f[38] + n3 + f[31]) == -1) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    return n3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            ++n3;
        }
        return 0;
    }

    static void f(_6 _62) {
        block19: {
            block20: {
                Object object;
                try {
                    if (GameMidlet.a_m6.Y != _v) {
                        vo.I(f[16]);
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                try {
                    String[] stringArray = f;
                    object = avatar.r.I.V(stringArray[14]);
                    sa.r().F(Integer.parseInt(((qk)object).P(0)), (byte)Integer.parseInt(((qk)object).P(1)), Integer.parseInt(((qk)object).P(2)));
                    object = avatar.r.I.V(stringArray[22]);
                    sr.S().C(Integer.parseInt(((qk)object).P(0)), Integer.parseInt(((qk)object).P(1)), Integer.parseInt(((qk)object).P(2)));
                }
                catch (NumberFormatException numberFormatException) {
                    object = numberFormatException;
                    numberFormatException.printStackTrace();
                }
                catch (kd kd2) {
                    object = kd2;
                    kd2.printStackTrace();
                }
                ep.u().U(_v, 0, 100);
                _62.j(12, -1);
                block15: for (int i2 = 0; i2 < _h.size(); ++i2) {
                    mu mu2 = (mu)_h.elementAt(i2);
                    try {
                        ((mu)_h.elementAt(i2)).O = false;
                        if (mu2.Z != 5 || mu2.V == -1) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    de.O = true;
                    ep.u().n(_v, i2);
                    long l10 = System.currentTimeMillis();
                    while (true) {
                        block18: {
                            try {
                                try {
                                    if (!de.O) continue block15;
                                    if (System.currentTimeMillis() - l10 <= _6.c(22830, 8781247007624167910L)) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                de.O = false;
                                vo.I(f[17]);
                                return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        _6.H(100);
                    }
                }
                try {
                    try {
                        if (q == 0) break block19;
                        _62.G();
                        if (_U != 0) break block20;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    _62.d(2);
                    _6.H(500);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            avatar._z.C().h();
        }
        _6.W();
        _6.H(1000);
        vo.I(f[8]);
    }

   static void Z(_6 var0, int var1) {
   }

    static void J(_6 _62, int n2, int n3) {
        try {
            --n2;
            --n3;
            if (GameMidlet.a_m6.Y != _v) {
                vo.I(f[7]);
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw numberFormatException;
        }
        int n4 = 0;
        while (true) {
            block11: {
                try {
                    try {
                        if (n4 >= _h.size()) break;
                        if (n4 < n2) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    if (n4 > n3) break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                mu mu2 = (mu)_h.elementAt(n4);
                try {
                    ((mu)_h.elementAt(n4)).O = false;
                    _62.I(mu2, 1);
                    mu2.Z = 0;
                    m9.d[mu2.W * m9.h + mu2.x] = mu2.f;
                    if (mu2.V != -1) {
                        ep.u().B(_v, n4, -1);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                mu2.V = -1;
            }
            ++n4;
        }
    }

    static void f(_6 _62, int n2, int n3, int n4) {
        try {
            --n3;
            --n4;
            if (GameMidlet.a_m6.Y != _v) {
                vo.I(f[7]);
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw numberFormatException;
        }
        avatar.y y2 = (avatar.y)_n.elementAt(n2);
        try {
            if (!_6.F(y2.B, _h.size())) {
                vo.I(f[61]);
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw numberFormatException;
        }
        int n5 = 0;
        while (true) {
            block20: {
                boolean bl;
                block21: {
                    block22: {
                        try {
                            try {
                                if (n5 >= _h.size()) break;
                                if (n5 < n3) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            if (n5 > n4) break block20;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        bl = false;
                        mu mu2 = (mu)_h.elementAt(n5);
                        try {
                            try {
                                try {
                                    ((mu)_h.elementAt(n5)).O = false;
                                    if (mu2.V != -1 && mu2.Z < 6) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                _62.I(mu2, 1);
                                mu2.Z = 0;
                                m9.d[mu2.W * m9.h + mu2.x] = mu2.f;
                                if (mu2.V == -1) break block22;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            ep.u().B(_v, n5, -1);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    ((mu)_h.elementAt(n5)).V = -1;
                    bl = true;
                    ep.u().B(_v, n5, y2.B);
                }
                try {
                    if (!bl) {
                        vo.I(f[1]);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            ++n5;
        }
    }

    public static void r(int n2) {
        for (int i2 = 0; i2 < t1.s.size(); ++i2) {
            ul ul2;
            block5: {
                ul2 = (ul)t1.s.elementAt(i2);
                try {
                    try {
                        if (ul2.p != n2) continue;
                        if (ul2.D[0] <= 0) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    ep.u().X(ul2, 1);
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            ep.u().X(ul2, 2);
            return;
        }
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
            if (GameMidlet.a_m6.r == 0) {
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

         mg var6 = new mg(GameMidlet.a_m6.H, GameMidlet.a_m6.G - 40);
         e6 var7 = i(var1.B);
         var6.C = var1.B;
         var6.n = var6.v = 2;
         var6.Y = -(4 + tn.W(3));
         var6.I = var3 * (2 + tn.W(3));
         int var8 = GameMidlet.a_m6.G - 20;
         var6.J = var8 + tn.W(4) * 5;
         if (var7.Y == 4) {
            int var13 = m9.d(GameMidlet.a_m6.H, GameMidlet.a_m6.G + 23);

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
      if (GameMidlet.a_m6.Y == _v) {
         int var1 = this.q(_L.e, _L.X);
         GameMidlet.a_m6.getClass();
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

      avatar.y var3 = (avatar.y)_n.elementAt(var0);
      ep.u().B(_v, var1, var3.B);
   }

    private int q(int n2, int n3) {
        for (int i2 = 0; i2 < this._C.length; ++i2) {
            for (int i3 = 0; i3 < 12; ++i3) {
                int n4 = this._C[i2].e + i3 / 4;
                int n5 = this._C[i2].X + i3 % 4;
                try {
                    try {
                        if (n2 != n4 || n3 != n5) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    return i2 * 12 + i3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
        }
        return -1;
    }

   private void q(byte var1, int var2) {
      label20: {
         try {
            _o = var2;
            Q = var1;
            GameMidlet.a_m6.M = -1;
            GameMidlet.a_m6.kr = -1;
            GameMidlet.a_m6.kd = -1;
            if (Q == 4) {
               this.P = new ta(m9.u.H / m9.z, m9.u.G / m9.z);
               break label20;
            }
         } catch (NumberFormatException var3) {
            throw a(var3);
         }

         this.P = new ta(_L.e, _L.X);
      }

      GameMidlet.a_m6.h = this.P.X * m9.z + m9.z / 2;
      GameMidlet.a_m6.V = this.P.e * m9.z;
      if (GameMidlet.a_m6.r == 2) {
         m6 var4;
         (var4 = GameMidlet.a_m6).V = var4.V + m9.z;
      }

   }

    private void N() {
        for (int i2 = 0; i2 < this._C.length; ++i2) {
            for (int i3 = 0; i3 < 12; ++i3) {
                int n2 = this._C[i2].e + i3 / 4;
                int n3 = this._C[i2].X + i3 % 4;
                if (i2 * 12 + i3 < _h.size()) {
                    m9.D(n2, n3);
                    mu mu2 = (mu)_h.elementAt(i2 * 12 + i3);
                    ((mu)_h.elementAt(i2 * 12 + i3)).k = (short)(i2 * 12 + i3);
                    mu2.x = n2;
                    mu2.W = n3;
                    mu2.H = n2 * m9.z + m9.z / 2;
                    mu2.G = n3 * m9.z + 18;
                    this.X(i2 * 12 + i3);
                    m9.i.addElement(mu2);
                    continue;
                }
                try {
                    if (i2 * 12 + i3 == _h.size()) {
                        m9.i.addElement(new mf(-3, n2 * m9.z + 20, n3 * m9.z + 20, t.getWidth()));
                        m9.D(n2, n3);
                        m9.c(m9.i);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                try {
                    if (m9.d[n3 * m9.h + n2] == this._6arr[0]) {
                        m9.c(m9.i);
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                try {
                    try {
                        if (n2 != this._C[i2].e || n3 != this._C[i2].X) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    m9.d[n3 * m9.h + n2] = 4;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
        }
        m9.c(m9.i);
    }

   public final void i() {
      // $FF: Couldn't be decompiled
   }

    private void I() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[TRYBLOCK]], but top level block is 8[SWITCH]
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

   private void J_void() {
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
            if (this._9b) {
               this.m();
            }

         } catch (NumberFormatException var2) {
            throw a(var2);
         }
      }
   }

    private void e() {
        block34: {
            block40: {
                block41: {
                    block43: {
                        int n2;
                        block44: {
                            block39: {
                                int n3;
                                block38: {
                                    block36: {
                                        block37: {
                                            block42: {
                                                block35: {
                                                    try {
                                                        if (m9.r == 25) break block34;
                                                        if (GameMidlet.a_m6.r != 2) break block35;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    n2 = GameMidlet.a_m6.H - 23;
                                                    break block42;
                                                }
                                                n2 = GameMidlet.a_m6.H + 23;
                                            }
                                            n3 = GameMidlet.a_m6.G / m9.z;
                                            short s10 = m9.A[n3 * m9.h + (n2 /= m9.z)];
                                            int n4 = this.q(n2, n3);
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (s10 != 51 || n4 > _h.size()) break block36;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                        _6._L.e = n2;
                                                        _6._L.X = n3;
                                                        if (Q == 0) break block37;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    if (Q == 1) break block37;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw numberFormatException;
                                                }
                                                this.g = _0;
                                                return;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                        }
                                        this.g = null;
                                        return;
                                    }
                                    try {
                                        try {
                                            if (this.g != _0 && this.g != a) break block38;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        this.g = null;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                }
                                _6._L.e = -1;
                                _6._L.X = -1;
                                if (m9.u != null) break block43;
                                n3 = m9.d(GameMidlet.a_m6.H + 12, GameMidlet.a_m6.G);
                                n2 = m9.d(GameMidlet.a_m6.H, GameMidlet.a_m6.G + 12);
                                try {
                                    try {
                                        if (m9.d[n3] == 100 && GameMidlet.a_m6.r == 0) break block39;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    if (m9.d[n2] == 14) break block39;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                this.g = null;
                                n2 = 0;
                                break block44;
                            }
                            this.g = a;
                            n2 = 1;
                        }
                        try {
                            if (n2 != 0) {
                                return;
                            }
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    try {
                        try {
                            try {
                                if (m9.u == null || this.g != null) break block40;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            if (this.J != null) break block41;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        this.J = m9.b;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                this.g = _p;
            }
            try {
                if (m9.u == null) {
                    this.J = null;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            try {
                try {
                    if (m9.u != null || this.g != _p) break block34;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                this.g = null;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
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
         if (GameMidlet.a_m6.kO == null) {
            m9.g = new ta();
            GameMidlet.a_m6.w();
         }
      } catch (NumberFormatException var2) {
         throw a(var2);
      }

      m9.g.e = var1.e * 24 - 24;
      m9.g.X = var1.X * 24 + 12;
      GameMidlet.a_m6.M = b(28420, 6184011834870503403L);
      GameMidlet.a_m6.k_ = -1;
      GameMidlet.a_m6.V = GameMidlet.a_m6.H;
      GameMidlet.a_m6.h = GameMidlet.a_m6.G;
      GameMidlet.a_m6.x = m9.g;
      GameMidlet.a_m6.W();
   }

    public final void y(Graphics graphics) {
        block4: {
            try {
                try {
                    this.v(graphics);
                    if (vo.Gx != null && d4.u) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                super.y(graphics);
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
        vo.M(graphics);
    }

    public final void v(Graphics graphics) {
        block22: {
            String string;
            Graphics graphics2;
            mr mr2;
            block24: {
                block23: {
                    block20: {
                        block21: {
                            block18: {
                                block19: {
                                    try {
                                        try {
                                            vo.q.U(graphics);
                                            vo.q.m(graphics);
                                            if (__ < 0) break block18;
                                            if (this._m < 8) break block19;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        this._m = 0;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                }
                                mu mu2 = (mu)_h.elementAt(__);
                                graphics.drawImage(d9.l, mu2.H * _9.j, (mu2.G - 24 + this._m / 2) * _9.j, 3);
                                ++this._m;
                                break block20;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (vo.O != 0 || _L == null) break block20;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                            if (_6._L.e == -1) break block20;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        if (m9.r == 25) break block20;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    if (this._m < 8) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                this._m = 0;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        graphics.drawImage(d9.l, (_6._L.e * m9.z + m9.z / 2) * _9.j, (_6._L.X * m9.z - 4 + this._m / 2) * _9.j, 3);
                        ++this._m;
                    }
                    try {
                        try {
                            if (m9.r == 25) break block22;
                            mr2 = vo.GO;
                            graphics2 = graphics;
                            if (this._w == null) break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        string = this._w;
                        break block24;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                string = "";
            }
            mr2.R(graphics2, string, (_6.c.e + 26) * _9.j, (_6.c.X - 14) * _9.j + (_9.j - 1) * 7, 2);
        }
        vo.U(graphics);
        m9.h(graphics);
    }

   public static void x(Vector var0, Vector var1, Vector var2, Vector var3, byte var4, boolean var5) {
      _n = var0;
      _e = var5;
      _g = (byte)var4;
      int var9 = _n.size();

      for(int var10 = 0; var10 < var9; ++var10) {
         k7 var6;
         y var12;
         k7 var10000 = var6 = t1.q((var12 = (avatar.y)_n.elementAt(var10)).B);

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
            k((avatar.y)_z.elementAt(var4));
            ++var4;
         }
      } catch (NumberFormatException var7) {
         throw a(var7);
      }

      _2 = var2;
      _f = var3;
   }

    private static void k(avatar.y y2) {
        block11: {
            block13: {
                block12: {
                    try {
                        if (y2.B < 50) {
                            y2.f[0] = t1.q((int)y2.B).L;
                            y2.C = t1.q((int)y2.B).H;
                            return;
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    try {
                        try {
                            if (y2.B >= 100) break block11;
                            y2.f[0] = t1.L((int)y2.B).H;
                            if (t1.L((int)y2.B).Q != 1) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        y2.C = cx.d8 + " " + t1.L((int)y2.B).V;
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                try {
                    try {
                        if (t1.L((int)y2.B).Q != 2) break block11;
                        if (y2.B != 55) break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    y2.C = cx.Jc + " " + t1.L((int)y2.B).V;
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            y2.C = cx.o + " " + t1.L((int)y2.B).V;
        }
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

    public static void t(avatar.y y2, int n2, int n3, int n4) {
        block16: {
            block20: {
                block19: {
                    block17: {
                        Object object;
                        block18: {
                            block15: {
                                try {
                                    try {
                                        GameMidlet.a_m6.Q(n2, n3, n4);
                                        avatar._z.aI = true;
                                        if (y2.B < 50 || y2.B > 100) break block15;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    _h = null;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                            }
                            try {
                                if (y2.c <= 0) break block16;
                                if (y2.B < 111) break block17;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            object = avatar.y.w(_2, y2.B);
                            try {
                                if (object == null) break block18;
                                ((avatar.y)object).c += y2.c;
                                break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        object = _6.i(y2.B);
                        y2.C = ((e6)object).w;
                        _2.addElement(y2);
                        return;
                    }
                    try {
                        if (y2.B > 100 || y2.B >= 50) break block16;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    avatar.y y3 = avatar.y.w(_n, y2.B);
                    try {
                        if (y3 == null) break block19;
                        y3.c += y2.c;
                        break block20;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                _n.addElement(y2);
                y2.C = t1.q((int)y2.B).H;
            }
            try {
                if (_n.size() == 0) {
                    _n.addElement(y2);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

    public final void K(int n2, Vector vector, Object object, byte by, byte by2, short s10, int n3) {
        block66: {
            block67: {
                block77: {
                    block78: {
                        block65: {
                            block75: {
                                eu eu2 = eu.v();
                                Vector vector2 = vector;
                                int n4 = 0;
                                for (int i2 = 0; i2 < vector2.size(); ++i2) {
                                    mu mu2 = (mu)vector2.elementAt(i2);
                                    ((mu)vector2.elementAt(i2)).I = i2;
                                    n4 += mu2.j;
                                }
                                eu2.w(n4, by + 10, by2 + 2, _6.m.X);
                                _x = by;
                                S = by2;
                                q = s10;
                                _U = n3;
                                _v = n2;
                                if (n2 != GameMidlet.a_m6.Y) {
                                    String string;
                                    m6 m62 = avatar._c.V(n2);
                                    try {
                                        if (m62 == null) {
                                            vo.I(cx.d2);
                                            return;
                                        }
                                    }
                                    catch (Exception exception) {
                                        throw exception;
                                    }
                                    try {
                                        if (m62.e == null) {
                                            m62.Z(m62.S);
                                        }
                                    }
                                    catch (Exception exception) {
                                        throw exception;
                                    }
                                    try {
                                        _6 _62 = this;
                                        string = m62.e != null ? m62.e : "";
                                    }
                                    catch (Exception exception) {
                                        throw exception;
                                    }
                                    this._w = string;
                                    _E[0].removeAllElements();
                                    _E[1].removeAllElements();
                                } else {
                                    this._w = GameMidlet.a_m6.e;
                                }
                                _h = vector;
                                if (m9.r == 24) break block65;
                                if (m9.r == 53) break block65;
                                break block75;
                            }
                            try {
                                block76: {
                                    if (_S.size() != 0) break block65;
                                    break block76;
                                }
                                _S = (Vector)object;
                            }
                            catch (Exception exception) {
                                throw exception;
                            }
                        }
                        _6.a();
                        if (!this.A) break block66;
                        if (x) break block77;
                        break block78;
                    }
                    try {
                        block79: {
                            if (m9.r == 24) break block67;
                            break block79;
                        }
                        if (m9.r == 53) break block67;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                }
                x = false;
                _L = new ta();
                Q = (byte)-1;
                this._7 = 0;
                mt.c = (short)-1;
                mw.C = (short)-1;
                this._C = new ta[4];
                vo.q.X(25);
                vo.GL = 0;
                try {
                    l = _6.b(24296, 1587891366868100610L);
                    _K = _6.b(2783, 7169286684905239092L);
                    n2 = _6._A.e / 24;
                    int n5 = _6._J.e / 24 + 2;
                    InputStream is = m9.u_stream(25);
                    m9.d = new short[is.available()];
                    try {
                        for (by = 0; by < m9.d.length; by = (byte)(by + 1)) {
                            m9.d[by] = (short)is.read();
                        }
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    short[] sArray = new short[m9.d.length + (m9.Q << 2)];
                    int n6 = 0;
                    by2 = 0;
                    while (true) {
                        block68: {
                            try {
                                if (by2 >= m9.d.length) break;
                                sArray[n6] = m9.d[by2];
                                ++n6;
                                if (by2 % m9.h != n2) break block68;
                            }
                            catch (Exception exception) {
                                throw exception;
                            }
                            try {
                                for (s10 = 0; s10 < 2; s10 = (short)(s10 + 1)) {
                                    sArray[n6] = m9.d[by2];
                                    ++n6;
                                }
                            }
                            catch (Exception exception) {
                                throw exception;
                            }
                        }
                        if (by2 % m9.h == n5) {
                            try {
                                for (s10 = 0; s10 < 2; s10 = (short)(s10 + 1)) {
                                    sArray[n6] = m9.d[by2];
                                    ++n6;
                                }
                            }
                            catch (Exception exception) {
                                throw exception;
                            }
                        }
                        by2 = (byte)(by2 + 1);
                    }
                    m9.h = (short)(m9.h + 2 + 2);
                    m9.d = sArray;
                    m9.i.removeAllElements();
                    m9.v(null, m9.r + 1, true);
                    m6 m63 = GameMidlet.a_m6;
                    m63.H += 48;
                    int n7 = _6._A.e + 12;
                    s10 = (short)n7;
                    s10 = (short)(n7 + tn.W(l - 2) * 24);
                    n2 = _6._A.X + 12;
                    m9.G(849, s10, n2 + tn.W(3) * 24);
                }
                catch (Exception exception) {
                    Exception exception2 = exception;
                    exception.printStackTrace();
                }
                W = new Vector();
                _r = new Vector();
                _6.M(1, mk.s, (byte)87, -8, W);
                _6.M(2, mt.x, (byte)86, -7, _r);
                n2 = _S.size();
                for (int i3 = 0; i3 < n2; ++i3) {
                    block70: {
                        block73: {
                            block72: {
                                block71: {
                                    block69: {
                                        object = (mq)_S.elementAt(i3);
                                        try {
                                            if (!(object instanceof mo)) break block69;
                                            ((mo)object).q();
                                            break block70;
                                        }
                                        catch (Exception exception) {
                                            throw exception;
                                        }
                                    }
                                    try {
                                        if (!(object instanceof mk)) break block71;
                                        ((mk)object).q();
                                        break block70;
                                    }
                                    catch (Exception exception) {
                                        throw exception;
                                    }
                                }
                                try {
                                    if (!(object instanceof mw)) break block72;
                                    ((mw)object).q();
                                    break block70;
                                }
                                catch (Exception exception) {
                                    throw exception;
                                }
                            }
                            try {
                                if (!(object instanceof mt)) break block73;
                                ((mt)object).q();
                                break block70;
                            }
                            catch (Exception exception) {
                                throw exception;
                            }
                        }
                        ((mq)object).q();
                    }
                    m9.K.addElement(object);
                }
                vo.GL = 1;
                vo.p();
            }
            for (n2 = 0; n2 < m9.i.size(); ++n2) {
                mf mf2 = (mf)m9.i.elementAt(n2);
                try {
                    block74: {
                        try {
                            try {
                                try {
                                    if (mf2.u < 800 && mf2.u >= 100) break block74;
                                }
                                catch (Exception exception) {
                                    throw exception;
                                }
                                if (mf2.u == -3) break block74;
                            }
                            catch (Exception exception) {
                                throw exception;
                            }
                            if (!(mf2 instanceof mu)) continue;
                        }
                        catch (Exception exception) {
                            throw exception;
                        }
                    }
                    m9.i.removeElement(mf2);
                    --n2;
                    continue;
                }
                catch (Exception exception) {
                    throw exception;
                }
            }
            try {
                this.N();
                this.b = System.currentTimeMillis();
                this._X = System.currentTimeMillis();
                if (vo.GB != this) {
                    this.P();
                }
            }
            catch (Exception exception) {
                throw exception;
            }
            try {
                if (vo.Gh) {
                    d4.L();
                }
            }
            catch (Exception exception) {
                throw exception;
            }
            GameMidlet.a_m6.V = GameMidlet.a_m6.H;
            GameMidlet.a_m6.h = GameMidlet.a_m6.G;
        }
        try {
            this.A = true;
            if (O != -1) {
                GameMidlet.a_m6.H = GameMidlet.a_m6.V = O;
                GameMidlet.a_m6.G = GameMidlet.a_m6.h = _D;
                O = -1;
                _D = -1;
            }
        }
        catch (Exception exception) {
            throw exception;
        }
        this.X = e;
        this.J = null;
        this.g = null;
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

   public static int t_int() {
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

    public static int R(int n2) {
        int n3 = 1;
        while (true) {
            block5: {
                try {
                    try {
                        if (n3 > 5) break;
                        if (t1.L((int)n2).Z.indexOf(n3 + f[15]) == -1) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    return n3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            ++n3;
        }
        return 0;
    }

    public static int h(int n2) {
        int n3 = 1;
        while (true) {
            block5: {
                try {
                    try {
                        if (n3 > 5) break;
                        if (t1.L((int)n2).Z.indexOf(n3 + f[10]) == -1) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    return n3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            ++n3;
        }
        return 0;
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
        Vector<ta> vector = new Vector<ta>();
        for (int i2 = 0; i2 < _S.size(); ++i2) {
            int n2;
            mq mq2 = (mq)_S.elementAt(i2);
            ul ul2 = t1.L(mq2.A);
            if (mq2 instanceof ms) {
                n2 = 0;
                for (int i3 = 0; i3 < vector.size(); ++i3) {
                    ta ta2 = (ta)vector.elementAt(i3);
                    if (ta2.A != mq2.A) continue;
                    ((ms)mq2).g = ta2.e;
                    n2 = 1;
                    break;
                }
                try {
                    if (n2 == 0) {
                        ((ms)mq2).g = mq2.Y;
                        vector.addElement(new ta(mq2.Y, 0, mq2.A));
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            n2 = ul2.Y * 60 / 3;
            try {
                if (n2 > 0) {
                    mq2.M = mq2.E / n2;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            try {
                if (mq2.M > 2) {
                    mq2.M = _6.b(27922, 25709137519384059L);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            try {
                try {
                    if (mq2.E != -1 && ul2.Q != 3) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                mq2.M = 0;
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

   public final void Z(int var1, int var2) {
      try {
         if (m9.r != 24 && m9.r != 53) {
            return;
         }
      } catch (NumberFormatException var5) {
         throw a(var5);
      }

      avatar.y var3;
      if ((var3 = avatar.y.w(_n, var2)) != null) {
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

    public final void X(int n2) {
        mu mu2;
        block18: {
            block22: {
                block21: {
                    block17: {
                        mu2 = (mu)_h.elementAt(n2);
                        try {
                            if (mu2.V != -1) break block17;
                            this.I(mu2, 2);
                            break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    k7 k72 = t1.I(mu2.V);
                    int n3 = k72.i * 60 / 5;
                    try {
                        mu2.Z = mu2.B / n3;
                        if (mu2.Z >= 5) {
                            mu2.Z = _6.b(31498, 2721609736185512930L);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    try {
                        block19: {
                            try {
                                try {
                                    block20: {
                                        try {
                                            try {
                                                if (mu2.B < 0) break block19;
                                                if (k72.v == -1) break block20;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                            if (mu2.B - k72.i * 60 > k72.v * 60) break block19;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                    }
                                    if (mu2.m == 100) break block19;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                if (mu2.Z >= 0) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        mu2.Z = _6.b(17706, 8021791014065749452L);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                try {
                    if (!mu2.T) break block22;
                    this.I(mu2, 3);
                    break block18;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            this.I(mu2, 4);
        }
        m9.d[mu2.W * m9.h + mu2.x] = mu2.f;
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

      var1.f = this._6arr[var2];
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
         if (_v == GameMidlet.a_m6.Y) {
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
            y var16 = var12 = avatar.y.w(_z, var11.V);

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
      avatar.y var3;
      avatar.y var10000 = var3 = avatar.y.w(_z, var2.p);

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
            GameMidlet.a_m6.Q(var4, var5, var6);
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
        block6: {
            int n2;
            Vector<Object> vector = new Vector<Object>();
            for (n2 = 0; n2 < t1.F.length; ++n2) {
                u8 u82 = new u8(cx.dZ, (int)t1.F[n2].V, n2);
                vector.addElement(u82);
            }
            n2 = t1.s.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                Object object = (ul)t1.s.elementAt(i2);
                object = new ld(cx.dZ, i2, (ul)object, i2);
                vector.addElement(object);
            }
            try {
                try {
                    avatar._z.C().P();
                    avatar._z.C().Q(new String[]{cx.GY, cx.JN, cx.Gd}, new Vector[]{vector, this.B(), this.o()}, null);
                    if (!vo.Gh || d4.x) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                vo.Gx = new d4();
                vo.Gx.U(avatar._z.ah);
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

    private Vector B() {
        Vector<ux> vector = new Vector<ux>();
        for (int i2 = 0; i2 < t1.o.size(); ++i2) {
            e6 e62 = (e6)t1.o.elementAt(i2);
            try {
                block7: {
                    try {
                        try {
                            if (!e62.B) continue;
                            if (e62.o > 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        if (e62.j <= 0) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                vector.addElement(new ux(cx.dZ, i2, e62, i2));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
        return vector;
    }

   private Vector o() {
      Vector var1 = new Vector();
      int var2 = _z.size();

      for(int var3 = 0; var3 < var2; ++var3) {
         y var4;
         avatar.y var10000 = var4 = (avatar.y)_z.elementAt(var3);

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
         e6 var10 = i((var9 = (avatar.y)_f.elementAt(var8)).B);
         StringBuffer var11 = new StringBuffer();
         String[] var6 = f;
         var11.append(var6[11]).append(var10).append(var6[36]).append(var9.B).toString();
         var1.addElement(new un("", var8, var10, var8, var9));
      }

      return var1;
   }

   public final void L() {
      try {
         if (GameMidlet.a_m6.Y != _v) {
            vo.I(cx.k);
            return;
         }
      } catch (NumberFormatException var5) {
         throw a(var5);
      }

      Vector var1 = new Vector();

      for(int var2 = 0; var2 < _n.size(); ++var2) {
         avatar.y var3;
         if (t1.q((var3 = (avatar.y)_n.elementAt(var2)).B) != null) {
            lu var8 = new lu("", var2, var3, var2);
            var1.addElement(var8);
         }
      }

      for(int var6 = 0; var6 < _2.size(); ++var6) {
         ui var9 = new ui("", var6, var6);
         var1.addElement(var9);
      }

      avatar._z.C().P();
      avatar._z.C().Q(new String[]{cx.Gd, cx.dI}, new Vector[]{this.o(), var1}, (Vector)null);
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

    public final void w(int n2, int n3) {
        block12: {
            e6 e62;
            block11: {
                block13: {
                    try {
                        try {
                            try {
                                if (n3 == 3 || avatar._z.Q()) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            avatar._z.E();
                            if (!vo.Gh) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        vo.Gx = new d4();
                        if (d4.P <= 2) break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    --d4.P;
                }
                vo.Gx.U(avatar._z.ah);
                return;
            }
            int n4 = avatar._z.X();
            int n5 = 0;
            int n6 = 0;
            if (n3 == 0) {
                k7 k72 = t1.I(n2);
                n5 = k72.K[0];
                n6 = k72.K[1];
            } else if (n3 == 2) {
                n5 = t1.O((int)n2).f[0];
                n6 = t1.O((int)n2).f[1];
            } else if (n3 == 4 && (e62 = _6.i(n2)) != null) {
                n5 = e62.j;
                n6 = e62.o;
            }
            vo.B(n5 * n4, n6 * n4, new sl(n2, n4, n5), new dt(n2, n4, n6), null);
        }
    }

    public final void K(int var1_1, int var2_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 21[SWITCH]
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

   public final void E(ul var1) {
      vo.B(var1.D[0], var1.D[1], new sv(this, var1), new dp(this, var1), (hm)null);
   }

    public static void X() {
        block4: {
            try {
                try {
                    if (m9.r != 24 && m9.r != 53) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                vo.j = null;
                vo.U(cx.y, 54, null);
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

   public static boolean y(short var0, int var1) {
      try {
         if (avatar.y.w(_2, var0) == null) {
            return false;
         }
      } catch (NumberFormatException var2) {
         throw a(var2);
      }

      ep.u().U(_v, var1, var0);
      return false;
   }

    static void f_2(_6 _62) {
        block19: {
            block20: {
                Object object;
                try {
                    if (GameMidlet.a_m6.Y != _v) {
                        vo.I(f[16]);
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                try {
                    String[] stringArray = f;
                    object = avatar.r.I.V(stringArray[14]);
                    sa.r().F(Integer.parseInt(((qk)object).P(0)), (byte)Integer.parseInt(((qk)object).P(1)), Integer.parseInt(((qk)object).P(2)));
                    object = avatar.r.I.V(stringArray[22]);
                    sr.S().C(Integer.parseInt(((qk)object).P(0)), Integer.parseInt(((qk)object).P(1)), Integer.parseInt(((qk)object).P(2)));
                }
                catch (NumberFormatException numberFormatException) {
                    object = numberFormatException;
                    numberFormatException.printStackTrace();
                }
                catch (kd kd2) {
                    object = kd2;
                    kd2.printStackTrace();
                }
                ep.u().U(_v, 0, 100);
                _62.j(12, -1);
                block15: for (int i2 = 0; i2 < _h.size(); ++i2) {
                    mu mu2 = (mu)_h.elementAt(i2);
                    try {
                        ((mu)_h.elementAt(i2)).O = false;
                        if (mu2.Z != 5 || mu2.V == -1) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    de.O = true;
                    ep.u().n(_v, i2);
                    long l10 = System.currentTimeMillis();
                    while (true) {
                        block18: {
                            try {
                                try {
                                    if (!de.O) continue block15;
                                    if (System.currentTimeMillis() - l10 <= _6.c(22830, 8781247007624167910L)) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                de.O = false;
                                vo.I(f[17]);
                                return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        _6.H(100);
                    }
                }
                try {
                    try {
                        if (q == 0) break block19;
                        _62.G();
                        if (_U != 0) break block20;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    _62.d(2);
                    _6.H(500);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            avatar._z.C().h();
        }
        _6.W();
        _6.H(1000);
        vo.I(f[8]);
    }

   private static void b(mq var0) {
      ep.u().d(_v, var0.Y);
   }

    public static void j(int n2, int n3, Vector vector) {
        block17: {
            try {
                try {
                    if (GameMidlet.a_m6.Y != _v || n3 < 0) break block17;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                if (n3 >= vector.size()) break block17;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            ta ta2 = (ta)vector.elementAt(n3);
            for (int i2 = 0; i2 < _S.size(); ++i2) {
                ul ul2;
                mq mq2;
                block18: {
                    mq2 = (mq)_S.elementAt(i2);
                    ul2 = t1.L(mq2.A);
                    try {
                        try {
                            try {
                                try {
                                    if (mq2.I <= 0 || ta2.A != mq2.A) continue;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                mq2.I = 0;
                                if (n2 != 1) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            if (ul2.Q != n2) break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        _6.b(mq2);
                        _6.W(-50);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                try {
                    try {
                        if (n2 != 2 || ul2.Q != n2) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    _6.b(mq2);
                    _6.W(-51);
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
        }
    }

    public final void R(int n2, int n3, short s10) {
        block6: {
            block7: {
                GameMidlet.a_m6.kQ[0] = n3;
                avatar._z.aI = true;
                vo.I(cx.dH + n2 + cx.Jd);
                avatar.y y2 = avatar.y.w(_z, s10);
                if (y2 == null) {
                    y2 = avatar.y.w(_f, s10);
                    _f.removeElement(y2);
                } else {
                    _z.removeElement(y2);
                }
                try {
                    try {
                        if (vo.GB != avatar._z.C()) break block6;
                        avatar._z.C().h();
                        if (m9.r != 25) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    this.b();
                    avatar._z.C().I(2);
                    break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            this.L();
        }
        vo.p();
    }

   public static void E(int var0, int var1) {
      mq var6;
      if ((var6 = o(var0)) != null) {
         int var2 = var1 - GameMidlet.a_m6.kQ[0];
         m9.u = null;
         Image var3 = k9.I(t1.L(var6.A).A[var6.M]).g;
         int var4 = var6.H;
         int var5 = var6.G - 7;
         vo.y(var2, var4, var5, tn.M(0, var6.U * var6.p, var3.getWidth(), var6.p, var3), -1);
         _S.removeElement(var6);
         m9.K.removeElement(var6);
      }

      avatar._z.aI = true;
      GameMidlet.a_m6.kQ[0] = var1;
   }

   public final void f(byte by) {
      Vector<l0> vector = new Vector<l0>();
      for (int i2 = 0; i2 < _2.size(); ++i2) {
         y y2 = (y)_2.elementAt(i2);
         e6 e62 = i(y2.B);
         try {
            if (e62.Y != by && e62.Y != 101) continue;
            if (e62.l != 5) continue;
         } catch (NumberFormatException numberFormatException) {
            throw a((Exception)numberFormatException);
         }
         vector.addElement(new l0(e62.w + "(" + y2.c + ")", new m4(by, y2), e62));
      }
      avatar.__.G().p(vector, vo.f, m9.z * _9.j, m9.z * _9.j);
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

   public final void R_void() {
      if (GameMidlet.a_m6.Y == _v) {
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
               var10001 = null;
               if (m.x > 0) {
                  var10003 = cx.Gl;
                  break label27;
               }
            } catch (NumberFormatException var3) {
               throw a(var3);
            }

            var10003 = cx.G;
         }

         var10001 = new lc(var10003);
         var10000.addElement(var10001);
         var1.addElement(new u1(cx.J1));
         i(var1);
      }

   }

    private static void W(int n2) {
        for (int i2 = 0; i2 < m9.i.size(); ++i2) {
            mf mf2 = (mf)m9.i.elementAt(i2);
            try {
                try {
                    if (mf2.b != 8 || mf2.u != n2) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                m9.i.removeElement(mf2);
                return;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

    public final void G() {
        if (_v == GameMidlet.a_m6.Y) {
            Vector<Object> vector;
            Vector<lo> vector2;
            block15: {
                String string;
                lz lz2;
                lz lz3;
                Object object;
                block17: {
                    block16: {
                        vector2 = new Vector<lo>();
                        object = new Vector();
                        int n2 = 0;
                        while (true) {
                            block14: {
                                try {
                                    try {
                                        if (n2 >= t1.v.size()) break;
                                        if (((Vector)object).contains(t1.v.elementAt(n2))) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    ((Vector)object).addElement(t1.v.elementAt(n2));
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                            }
                            ++n2;
                        }
                        t1.v = (Vector)object;
                        for (n2 = 0; n2 < t1.v.size(); ++n2) {
                            object = (l)t1.v.elementAt(n2);
                            vector2.addElement(new lo(cx.dz, new wr((l)object), (l)object, n2));
                        }
                        vector = new Vector<Object>();
                        try {
                            try {
                                lz lz4 = null;
                                if (q <= 0) break block15;
                                vector.addElement(null);
                                lz3 = lz4;
                                lz2 = lz4;
                                if (_U != 0) break block16;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            string = cx.JP;
                            break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    string = cx.BC;
                }
                lz3 = new lz(string, this);
                object = lz2;
                vector.addElement(object);
            }
            try {
                avatar._z.C().P();
                avatar._z.C().a7 = true;
                if (q > 0) {
                    avatar._z.C().Q(new String[]{cx.dz, cx.Jk}, new Vector[]{vector2, null}, vector);
                    avatar._z.C().U(new li(cx.z, 0, this), 1);
                    avatar._z.aw = 1;
                    avatar._z.C().a();
                    avatar._z.C().R_void();
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            avatar._z.C().Q(new String[]{cx.dz}, new Vector[]{vector2}, null);
        }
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

         vo.j(var1, GameMidlet.a_m6.H, GameMidlet.a_m6.G - GameMidlet.a_m6.p, 10);
         m.o = 0;
         y var6;
         avatar.y var10000 = var6 = x(var0);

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
         avatar.y var10000 = var2 = (avatar.y)_f.elementAt(var1);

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
         avatar.y var10000 = var2 = (avatar.y)_z.elementAt(var1);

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
      avatar._c._c_R().A(true);
   }

   static void f(_6 var0, byte var1, int var2) {
      var0.q(var1, var2);
   }

    static void B(_6 _62, mu mu2) {
        block4: {
            try {
                try {
                    if (mu2.V == -1 || mu2.Z >= 6) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                vo.F(cx.GT, 53);
                return;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
        _62.q((byte)0, -1);
        vo.p();
    }

   static void l(int var0, int var1) {
      A(var0, var1);
   }

   static void i(_6 var0) {
      var0.m();
   }

   public static Vector c_vec() {
      return _n;
   }

   static void i(_6 var0, e6 var1, short var2, mq var3) {
      var0.O(var1, var2, var3);
   }

   public static String P_str() {
      return GameMidlet.a_midlet.getAppProperty(f[47]);
   }

   public final Vector q() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      String[] var2 = f;
      var10000.addElement(var2[2].concat(P_str()));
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
      String[] var21 = new String[]{
         "iB", // [0]
         "Không có việc gì làm.", // [1]
         "Avatar LAPRO v", // [2]
         "het thuoc case=", // [3]
         "Không có việc gì làm.", // [4]
         "onOpenLand: ", // [5]
         "Đang mua vật phẩm...", // [6]
         "Không thể sử dụng chức năng này tại nông trại của người khác.", // [7]
         "Đã chăm sóc xong.", // [8]
         "Đăng xuất", // [9]
         " đơn vị hồ cá", // [10]
         "aaaaaaaaaa: ", // [11]
         "buyLand", // [12]
         "id care=", // [13]
         "quick-buy-products", // [14]
         " đơn vị nông trại", // [15]
         "Không thể sử dụng chức năng này tại nông trại của người khác.", // [16]
         "Có lỗi xảy ra.", // [17]
         "Đang chăm sóc vật nuôi...", // [18]
         "Quảng nghỉ", // [19]
         "cut", // [20]
         "Thu tim: ", // [21]
         "quick-care", // [22]
         "Phân trung cấp", // [23]
         " case ", // [24]
         "Có lỗi xảy ra.", // [25]
         "/farm.av", // [26]
         "Phâm giảm 15p", // [27]
         "Phân Siêu Cấp", // [28]
         "Trồng từ ô:", // [29]
         "OK", // [30]
         " ngày", // [31]
         ", ", // [32]
         "Em chưa lớn mà anh.", // [33]
         "Chăm cho bạn bè", // [34]
         "focus", // [35]
         "    ", // [36]
         "CANCEL", // [37]
         "Thời gian sống: ", // [38]
         ", ", // [39]
         "Tưới nước", // [40]
         "vp", // [41]
         "    ", // [42]
         "Bón phân", // [43]
         "Tự động đi bán đá", // [44]
         "wg", // [45]
         "Trồng từ ô:", // [46]
         "MIDlet-Version", // [47]
         "Chăm sóc hết", // [48]
         "Đang chăm sóc cây trồng...", // [49]
         "/farm.av", // [50]
         "Báo danh: ", // [51]
         "Phâm giảm 30p", // [52]
         "Bán ", // [53]
         "Tự động bỏ NHB", // [54]
         "Auto diamond config", // [55]
         "Tự động bỏ KCX", // [56]
         "coin", // [57]
         "Chuyển tài khoản", // [58]
         "Phâm giảm 60p", // [59]
         "Được chia sẻ tại avt.ezway.mobi", // [60]
         "Không thể mua hạt giống.", // [61]
         "tc" // [62]
      };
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
         byte[] var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
                        byte[] var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
                                    break label62;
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
                           var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
            var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var28 = var14;
            var36 = var11++;
            var49 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
            var59 = 0;
         }
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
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
