package avatar;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class d9 extends _j implements wz {
   public static d9 q;
   public static byte Td;
   public static byte G;
   public static Image l;
   private li f;
   public li d;
   public li TV;
   private li O;
   private li b;
   public static byte Z;
   public static m6 TM;
   public static byte Tx;
   public static String t;
   public static Image o;
   public static final Vector S;
   public static int TW;
   public static Vector L;
   public static Vector I;
   public static Vector Tz;
   public static Vector Tu;
   public static boolean u;
   public static boolean m;
   public static boolean T5;
   public static boolean x;
   public static int a;
   static final byte[] Tt;
   private byte W = 0;
   private byte A = -1;
   public static boolean w;
   private final Vector Q = new Vector();
   private int c;
   public boolean r = true;
   public static byte T6;
   public static short[] TX;
   public static m6 e;
   public static int s;
   public static int P;
   public static int Tq;
   public static int Tg;
   static boolean T9;
   static long TC;
   static final Vector T4;
   private static final String[] cb;
   private static final long[] db;
   private static final Integer[] gb;
   private static final long[] hb;
   private static final Long[] ib;

   static void B() {
      String var0 = "";
      if (T4.size() > 0) {
         for(int var1 = 0; var1 < T4.size(); ++var1) {
            var0 = var0 + (String)T4.elementAt(var1);
            if (var1 < T4.size() - 1) {
               var0 = var0 + mp.t[0];
            }
         }
      }

      tn.b(mp.d[1], var0);
   }

   private static void O(String var0, String var1) {
      if (T4.size() > 0) {
         for(int var2 = 0; var2 < T4.size(); ++var2) {
            String[] var3 = qu.E((String)T4.elementAt(var2), mp.t[1]);

            try {
               if (var0.toLowerCase().equals(var3[0])) {
                  vo.I(cb[46]);
                  return;
               }
            } catch (NumberFormatException var4) {
               throw a((Exception)var4);
            }
         }
      }

      T4.addElement(var0.toLowerCase() + mp.t[1] + var1);
      B();
   }

   public final void P() {
      this.F();
      super.P();
   }

   public static d9 d9_P() {
      try {
         if (q == null) {
            q = new d9();
         }
      } catch (NumberFormatException var0) {
         throw a((Exception)var0);
      }

      return q;
   }

   public final void F() {
      d9 var10000;
      li var10001;
      li var10002;
      String var10003;
      label34: {
         label33: {
            label32: {
               try {
                  this.f = new li(cx.Gi, 0, this);
                  super.X = this.f;
                  this.TV = _k.D().i(cx.JB, new ee(this), 15);
                  var10000 = this;
                  var10001 = null;
                  if (vo.K) {
                     if (vo.O == 0) {
                        break label33;
                     }
                     break label32;
                  }
               } catch (NumberFormatException var2) {
                  throw a((Exception)var2);
               }

               var10003 = "";
               break label34;
            }

            var10003 = cx.Gi;
            break label34;
         }

         var10003 = cx.dZ;
      }

      var10001 = new li(var10003, 1, this);
      var10000.d = var10001;
      if (vo.O > 0) {
         try {
            if (vo.Gx == null) {
               super.X = this.d;
            }
         } catch (NumberFormatException var1) {
            throw a((Exception)var1);
         }
      }

      this.O = new li(cx.JR, 2, this);
      this.b = new li(cx.dg, 2);
   }

   public final void d(int var1) {
      label215: {
         label214: {
            label213: {
               label212: {
                  label211: {
                     label210: {
                        label209: {
                           label208: {
                              label207: {
                                 label206: {
                                    label205: {
                                       label218: {
                                          label219: {
                                             label220: {
                                                label221: {
                                                   label222: {
                                                      label223: {
                                                         label224: {
                                                            label197: {
                                                               try {
                                                                  switch (var1) {
                                                                     case 0:
                                                                        this.r();
                                                                        return;
                                                                     case 1:
                                                                        break;
                                                                     case 2:
                                                                        break label215;
                                                                     case 3:
                                                                        break label214;
                                                                     case 4:
                                                                        break label213;
                                                                     case 5:
                                                                        break label212;
                                                                     case 6:
                                                                        break label211;
                                                                     case 7:
                                                                        break label210;
                                                                     case 8:
                                                                        break label209;
                                                                     case 9:
                                                                        break label208;
                                                                     case 10:
                                                                        break label197;
                                                                     case 11:
                                                                        break label224;
                                                                     case 12:
                                                                        break label223;
                                                                     case 13:
                                                                        break label222;
                                                                     case 14:
                                                                        break label221;
                                                                     case 15:
                                                                        break label207;
                                                                     case 16:
                                                                        break label206;
                                                                     case 17:
                                                                        break label220;
                                                                     case 18:
                                                                        break label205;
                                                                     case 19:
                                                                        break label219;
                                                                     case 20:
                                                                        break label218;
                                                                     default:
                                                                        return;
                                                                  }
                                                               } catch (NumberFormatException var12) {
                                                                  throw a((Exception)var12);
                                                               }

                                                               try {
                                                                  if (!T5) {
                                                                     _k.D().r();
                                                                     return;
                                                                  }

                                                                  return;
                                                               } catch (NumberFormatException var4) {
                                                                  throw a((Exception)var4);
                                                               }
                                                            }

                                                            li var24;
                                                            li var25;
                                                            boolean var26;
                                                            label129: {
                                                               try {
                                                                  var24 = null;
                                                                  if (!T9) {
                                                                     var26 = true;
                                                                     break label129;
                                                                  }
                                                               } catch (NumberFormatException var11) {
                                                                  throw a((Exception)var11);
                                                               }

                                                               var26 = false;
                                                            }

                                                            var24 = new li(qu.v(var26), 11, this);
                                                            Vector var14;
                                                            (var14 = new Vector()).addElement(var24);
                                                            var14.addElement(vo.Gp);
                                                            vo.b(qu.O[1], var14);
                                                            return;
                                                         }

                                                         boolean var21;
                                                         String var22;
                                                         label122: {
                                                            try {
                                                               if (!T9) {
                                                                  var21 = true;
                                                                  break label122;
                                                               }
                                                            } catch (NumberFormatException var10) {
                                                               throw a((Exception)var10);
                                                            }

                                                            var21 = false;
                                                         }

                                                         label115: {
                                                            try {
                                                               T9 = var21;
                                                               if (var21) {
                                                                  var22 = qu.O[2];
                                                                  break label115;
                                                               }
                                                            } catch (NumberFormatException var9) {
                                                               throw a((Exception)var9);
                                                            }

                                                            var22 = qu.O[3];
                                                         }

                                                         vo.I(var22);
                                                         return;
                                                      }

                                                      __ var20;
                                                      byte var23;
                                                      label108: {
                                                         try {
                                                            e1.X = ++e1.X % 3;
                                                            this.I();
                                                            var20 = __.G();
                                                            if (eu.v().K()) {
                                                               var23 = 9;
                                                               break label108;
                                                            }
                                                         } catch (NumberFormatException var8) {
                                                            throw a((Exception)var8);
                                                         }

                                                         var23 = 6;
                                                      }

                                                      var20.E = var23;
                                                      __.G().B = false;
                                                      __.G().g();
                                                      return;
                                                   }

                                                   boolean var19;
                                                   label101: {
                                                      try {
                                                         if (!eg.d) {
                                                            var19 = true;
                                                            break label101;
                                                         }
                                                      } catch (NumberFormatException var7) {
                                                         throw a((Exception)var7);
                                                      }

                                                      var19 = false;
                                                   }

                                                   eg.d = var19;
                                                   return;
                                                }

                                                boolean var10000;
                                                label94: {
                                                   try {
                                                      if (!avatar.f.b) {
                                                         var10000 = true;
                                                         break label94;
                                                      }
                                                   } catch (NumberFormatException var6) {
                                                      throw a((Exception)var6);
                                                   }

                                                   var10000 = false;
                                                }

                                                avatar.f.b = var10000;
                                                return;
                                             }

                                             Vector var13 = new Vector();

                                             for(int var18 = T4.size() - 1; var18 >= 0; --var18) {
                                                String[] var3 = qu.E((String)T4.elementAt(var18), mp.t[1]);
                                                var13.addElement(new li(var3[0], new v5(this, Integer.parseInt(var3[1]))));
                                             }

                                             var13.addElement(new li(cb[17], 18, this));
                                             __.G().b(var13, 2);
                                             return;
                                          }

                                          li var10001;
                                          li var10002;
                                          boolean var10003;
                                          label80: {
                                             try {
                                                var10001 = null;
                                                if (!kh.X) {
                                                   var10003 = true;
                                                   break label80;
                                                }
                                             } catch (NumberFormatException var5) {
                                                throw a((Exception)var5);
                                             }

                                             var10003 = false;
                                          }

                                          var10001 = new li(qu.v(var10003), 20, this);
                                          Vector var2;
                                          (var2 = new Vector()).addElement(var10001);
                                          var2.addElement(new li(mp.F[1], new kh()));
                                          __.G().b(var2, 2);
                                          return;
                                       }

                                       kh.k();
                                       return;
                                    }

                                    T4.removeAllElements();
                                    B();
                                    return;
                                 }

                                 O(TM.S, String.valueOf(TM.Y));
                                 return;
                              }

                              (new c1()).start();
                              return;
                           }

                           X();
                           return;
                        }

                        Vector var15;
                        (var15 = new Vector()).addElement(new li(qu.Y[0], 5, 13));
                        var15.addElement(new li(qu.Y[1], 5, 14));
                        var15.addElement(new li(qu.Y[2], 5, 15));
                        var15.addElement(new li(qu.Y[3], 5, 16));
                        __.G().b(var15, 2);
                        return;
                     }

                     Vector var16;
                     (var16 = new Vector()).addElement(new li(qu.Q[0], 5, 11));
                     var16.addElement(new li(qu.Q[1], 5, 0));
                     var16.addElement(new li(qu.Q[2], 5, 7));
                     var16.addElement(new li(qu.Q[3], 5, 10));
                     var16.addElement(new li(qu.Q[4], 5, 4));
                     var16.addElement(new li(qu.Q[5], 5, 6));
                     var16.addElement(new li(qu.Q[6], 5, 8));
                     var16.addElement(new li(qu.Q[7], 5, 3));
                     var16.addElement(new li(qu.Q[8], 5, 5));
                     var16.addElement(new li(qu.Q[9], 5, 2));
                     var16.addElement(new li(qu.Q[10], 5, 1));
                     __.G().b(var16, 2);
                     return;
                  }

                  Vector var17;
                  (var17 = new Vector()).addElement(new li(qu.m[0], 7, this));
                  var17.addElement(new li(qu.m[1], 8, this));
                  var17.addElement(new li(qu.m[2], 5, 23));
                  var17.addElement(new li(qu.m[3], 5, 9));
                  var17.addElement(new li(qu.m[4], 5, 17));
                  __.G().b(var17, 2);
                  return;
               }

               vo.e();
               sr.S().S(Td);
               return;
            }

            this.I();
            return;
         }

         X();
         return;
      }

      this.a();
   }

   private void I() {
      Vector var1 = new Vector();
      if (eu.v().K()) {
         String[] var3 = cb;
         var1.addElement(new li(var3[66], new wp(this)));
         var1.addElement(new li(var3[7], new h1(this)));
         var1.addElement(new li(var3[15], new c(this)));
      }

      String[] var4 = cb;
      var1.addElement(new li(var4[9], 5, this));
      var1.addElement(new li(var4[48], 6, this));
      var1.addElement(new li(qu.O[0], 10, this));
      var1.addElement(new li(mp.Z[0], new kn(2)));
      var1.addElement(new li(mp.F[0], 19, this));
      var1.addElement(new li(mp.X[0], new co()));
      var1.addElement(new li(qu.b[0] + qu.b[e1.X + 1], 12, this));
      __.G().b(var1, 0);
   }

   public final void h() {
      this.O.r();
   }

   public d9() {
      this.F();
   }

   public final void a() {
      try {
         vo.e();
         Z = -1;
         Tx = -1;
         if (GameMidlet.a_int == 8) {
            this.K();
            return;
         }
      } catch (NumberFormatException var1) {
         throw a((Exception)var1);
      }

      sa.r().D(8);
   }

   protected static void Z() {
      _f._f_l().x(vo.GB);
   }

   protected static void Y() {
      try {
         if (TM != null) {
            c(100);
         }

      } catch (NumberFormatException var0) {
         throw a((Exception)var0);
      }
   }

   protected static void c_void() {
      try {
         if (TM != null) {
            sr.S().k(0, TM.Y);
         }

      } catch (NumberFormatException var0) {
         throw a((Exception)var0);
      }
   }

    public final void G(byte by, int n2) {
        block7: {
            block8: {
                vo.p();
                m6 m62 = m9.E(n2);
                try {
                    try {
                        if (m62 == null) break block7;
                        if (by != 0) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    vo.U(cx.Jl + m62.S + cb[27] + cx.B1, new b(n2));
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                if (by == 1) {
                    a = n2;
                    sa.r().D(11);
                    vo.e();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

    protected final void d() {
        String string = d9.TM.S;
        int n2 = d9.TM.Y;
        _f _f2 = _f._f_l();
        kp kp2 = _f2.W(n2);
        if (kp2 == null) {
            kp2 = new kp(string, n2, new li(cx.J_, 3), _f.W.c(), true);
            _f2.n(kp2);
            kp2.Q(String.valueOf(cx.JA) + string);
        }
        n2 = 0;
        while (true) {
            block6: {
                try {
                    try {
                        if (n2 >= _f2.u.size()) break;
                        if (_f2.u.elementAt(n2) != kp2) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    _f2.b = n2;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            ++n2;
        }
        _f2.y();
        _f._f_l().x(this);
    }

    private void r() {
        String[] stringArray;
        short[] sArray;
        Vector<li> vector;
        block38: {
            boolean bl;
            StringBuffer stringBuffer;
            li li2;
            li li3;
            li li4;
            Vector<li> vector2;
            block36: {
                block37: {
                    block35: {
                        block34: {
                            block33: {
                                vector = new Vector<li>();
                                sArray = null;
                                try {
                                    try {
                                        if (TM == null || !mj.O(GameMidlet.a_m6.S)) break block33;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    vector.addElement(new li(cb[30] + d9.TM.S, new qx(this)));
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                            }
                            try {
                                if (avatar.r.V) {
                                    vector.addElement(new li(cb[2], 21, _6._s));
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            try {
                                if (wx.i) {
                                    vector.addElement(new li(qu.G[0], new wx(1)));
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            try {
                                try {
                                    if (TM == null || d9.TM.Y <= d9.b(4210, 8175302331362128658L)) break block34;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                vector.addElement(new li(cb[41] + d9.TM.S, 16, this));
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        try {
                            if (m9.r != 6) break block35;
                            vector.addElement(new li(cb[42] + qu.v(eg.d), 13, this));
                            break block36;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    try {
                        if (m9.r != 58) break block37;
                        vector.addElement(new li(mp.N[0] + qu.v(avatar.f.b), 14, this));
                        break block36;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                try {
                    if (m9.r == 33) {
                        vector.addElement(new li(cb[58], 15, this));
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                if (T4.size() > 0) {
                    vector.addElement(new li(cb[37], 17, this));
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            try {
                vector2 = vector;
                stringBuffer = new StringBuffer();
                bl = !_j.T;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            stringArray = cb;
            li4 = new li(stringBuffer.append(qu.v(bl)).append(stringArray[0]).toString(), new q8(this));
            li3 = li4;
            li2 = li4;
            vector2.addElement(li2);
            vector.addElement(new li(stringArray[14], new tx(this)));
            if (m9.r != 25) {
                try {
                    if (L == null || L.size() <= 0) break block38;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                stringArray = cb;
                vector.addElement(new li(stringArray[63], 4, this));
                sArray = new short[L.size()];
                for (int i2 = 0; i2 < L.size(); ++i2) {
                    mh mh2 = (mh)L.elementAt(i2);
                    sArray[i2] = (short)mh2.t;
                    vector.addElement(new li(mh2.i, 2, i2));
                }
            }
        }
        stringArray = cb;
        vector.addElement(new li(stringArray[19], new tb()));
        vector.addElement(new li(stringArray[26], 9, this));
        vector.addElement(this.O);
        __ __2 = __.G();
        try {
            __2.b(vector, 0);
            __.Z = sArray;
            if (sArray != null) {
                __2.P += __2.i;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw numberFormatException;
        }
    }

   public static void x(byte var0) {
      GameMidlet.a_m6.Z(var0);
      sj.V().N(var0);
   }

   public static void U(int var0) {
      GameMidlet.a_m6.U(var0);
      GameMidlet.a_m6.kb = GameMidlet.a_m6.ks;
      GameMidlet.a_m6.kG = 0;
      sj.V().N(var0 + 100);
   }

    public static void p(int n2, byte by) {
        block4: {
            m6 m62;
            block5: {
                m62 = m9.E(n2);
                try {
                    try {
                        if (m62 == null) break block4;
                        if (by < 100) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    m62.U(by - 100);
                    m62.kb = m62.ks;
                    m62.kG = 0;
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            m62.Z(by);
        }
    }

   protected final void t() {
      Vector var1 = new Vector();

      for(int var2 = 0; var2 < 4; ++var2) {
         li var3 = _k.D().i(cx.BT[var2], new ts(this, var2), var2 + 7);
         var1.addElement(var3);
      }

      _k.D();
      _k.D().c(var1);
   }

    public final void i() {
        block101: {
            block102: {
                block100: {
                    block99: {
                        block96: {
                            block98: {
                                m6 m62;
                                Object object;
                                block97: {
                                    block89: {
                                        m6 m63;
                                        block94: {
                                            block92: {
                                                block93: {
                                                    block90: {
                                                        block91: {
                                                            block88: {
                                                                block85: {
                                                                    block87: {
                                                                        block86: {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                vo.q.r();
                                                                                                if (vo.O != 0 || m9.u == null) break block85;
                                                                                            }
                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                throw numberFormatException;
                                                                                            }
                                                                                            if (TM == null) break block86;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw numberFormatException;
                                                                                        }
                                                                                        if (m9.u.b == 5) break block86;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw numberFormatException;
                                                                                    }
                                                                                    if (d9.TM.Y <= d9.b(18225, 8568956699486839872L)) break block86;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw numberFormatException;
                                                                                }
                                                                                this.g = this.b;
                                                                                break block87;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw numberFormatException;
                                                                            }
                                                                        }
                                                                        this.g = null;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            this.J = m9.b;
                                                                            if (m9.u.b != 0) break block85;
                                                                            this.J.R = ((m6)m9.u).S;
                                                                            if (this.J.R.length() <= 8) break block85;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw numberFormatException;
                                                                        }
                                                                        this.J.R = this.J.R.substring(0, 8) + cb[21];
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw numberFormatException;
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (m9.u != null || this.J != m9.b) break block88;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw numberFormatException;
                                                                    }
                                                                    this.J = null;
                                                                    this.g = null;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw numberFormatException;
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (!T5) break block89;
                                                                    if (this.W != 1) break block90;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw numberFormatException;
                                                                }
                                                                if (vo.GL != -1) break block90;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw numberFormatException;
                                                            }
                                                            String cfr_ignored_0 = cb[38] + this.W;
                                                            this.W = (byte)d9.b(32527, 885869827675479138L);
                                                            object = m9.E(-100);
                                                            m62 = m9.E(P);
                                                            m63 = m9.E(Tq);
                                                            try {
                                                                try {
                                                                    if (m62 == null || m63 == null) break block91;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw numberFormatException;
                                                                }
                                                                qq.W().l = (m8)object;
                                                                ((m8)object).q(150, cx.dU[0] + m62.H + cx.dU[1] + m63.H + cx.dU[2], (byte)1);
                                                                break block90;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw numberFormatException;
                                                            }
                                                        }
                                                        this.L();
                                                    }
                                                    try {
                                                        try {
                                                            if (this.W != 2 || vo.v % 4 != 2) break block92;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                        if (m9.E((int)-100).m != null) break block92;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    this.W = (byte)d9.b(10378, 5800427623837567998L);
                                                    object = m9.E(P);
                                                    m62 = m9.E(Tq);
                                                    try {
                                                        try {
                                                            if (object == null || m62 == null) break block93;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                        m62.V = 26 * m9.z - m9.z;
                                                        m62.M = d9.b(30207, 4735381328783431326L);
                                                        ((m6)object).V = 26 * m9.z - (m9.z << 1);
                                                        ((m6)object).M = d9.b(30843, 3808840175261145864L);
                                                        qq.W().l = (m8)object;
                                                        break block92;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                }
                                                this.L();
                                            }
                                            if (this.W == 3) {
                                                object = m9.E(P);
                                                m62 = m9.E(Tq);
                                                try {
                                                    try {
                                                        try {
                                                            if (object == null || m62 == null) break block94;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                        if (((m6)object).M != 0) break block94;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    if (m62.M != 0) break block94;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw numberFormatException;
                                                }
                                                this.W = (byte)d9.b(13706, 7536539762879272688L);
                                                m63 = m9.E(-100);
                                                qq.W().l = m63;
                                                m63.q(200, cx.B3[0] + ((m6)object).H + cx.dU[1] + m62.H, (byte)1);
                                                m63.q(200, cx.B3[1], (byte)1);
                                                m63.q(150, cx.B3[2], (byte)1);
                                                m63.q(100, cx.B3[3], (byte)1);
                                            }
                                        }
                                        if (this.W == 4) {
                                            block95: {
                                                object = m9.E(P);
                                                m62 = m9.E(Tq);
                                                ((m6)object).O = d9.b(13706, 7536539762879272688L);
                                                m62.O = d9.b(13706, 7536539762879272688L);
                                                m63 = m9.E(-100);
                                                try {
                                                    try {
                                                        try {
                                                            if (m63.m != null || m63.i.size() != 0) break block89;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                        if (P != GameMidlet.a_m6.Y) break block95;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    sr.S().Z(Tq, 101);
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw numberFormatException;
                                                }
                                            }
                                            this.A = 0;
                                            this.W = (byte)d9.b(18143, 7982090261776688561L);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                if (this.W != 5 || this.A < 0) break block96;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                            this.A = (byte)(this.A + 1);
                                            if (this.A <= 20) break block96;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        if (this.A != 21) break block97;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    object = new ky(2, 0);
                                    vo.k.addElement(object);
                                    qq.W().l = GameMidlet.a_m6;
                                    GameMidlet.a_m6.O = d9.b(13706, 7536539762879272688L);
                                }
                                try {
                                    if (GameMidlet.a_m6.Y != P) {
                                        T5 = false;
                                        this.A = (byte)-1;
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                try {
                                    if (GameMidlet.a_m6.M != 0 || GameMidlet.a_m6.Y != P) break block96;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                T5 = false;
                                object = m9.E(P);
                                m62 = m9.E(Tq);
                                try {
                                    try {
                                        if (object == null || m62 == null) break block98;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    ((m6)object).O = d9.b(13706, 7536539762879272688L);
                                    m62.O = d9.b(13706, 7536539762879272688L);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                            }
                            this.W = (byte)d9.b(6902, 257781349763135878L);
                            this.A = (byte)-1;
                            sr.S().Z(Tq, 102);
                        }
                        try {
                            try {
                                try {
                                    if (this.g != null || vo.O != 0) break block99;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                if (vo.Gx != null) break block99;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            this.g = this.d;
                            break block100;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    try {
                        if (vo.Gx != null) {
                            this.g = null;
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                if (S.size() > 0) {
                    try {
                        for (int i2 = 0; i2 < S.size(); ++i2) {
                            ((lq)S.elementAt(i2)).y();
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                try {
                    try {
                        try {
                            if (this.c <= 0) break block101;
                            --this.c;
                            if (this.c != 0) break block101;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        if (this.Q.size() <= 0) break block102;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    this.Q.removeElementAt(0);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                if (this.Q.size() > 0) {
                    this.getClass();
                    this.c = d9.b(8967, 5627772438582755450L);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

   private void L() {
      T5 = false;
      this.W = 0;

      for(int var1 = 0; var1 < m9.K.size(); ++var1) {
         mb var2;
         mb var10000 = var2 = (mb)m9.K.elementAt(var1);

         try {
            if (var10000.b == 0) {
               ((m6)var2).O = b(13706, 7536539762879272688L);
            }
         } catch (NumberFormatException var3) {
            throw a((Exception)var3);
         }
      }

   }

    public final void void_l() {
        block9: {
            block8: {
                try {
                    try {
                        if (!vo.r || !vo.S(0, 0, vo.N, 0)) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    vo.r = false;
                    sa.r().Y(GameMidlet.a_m6.Y);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                try {
                    if (vo.Gx != null && d4.u) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                super.l();
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
        vo.q.U();
        GameMidlet.a_m6.g();
    }

    public final void y(Graphics graphics0) {
        block13: {
            block12: {
                try {
                    try {
                        this.v(graphics0);
                        if (vo.Gx != null && d4.u) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    super.y(graphics0);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                vo.M(graphics0);
                if (m9.r != 23 || System.currentTimeMillis() - e7.t >= (long)(e7.e * 60 * 1000)) break block13;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            Graphics graphics = graphics0;
            Object object;
            StringBuffer stringBuffer = new StringBuffer().append(cb[31]);
            long l10 = (long)(e7.e * 60 * 1000) - (System.currentTimeMillis() - e7.t);
            long l11 = (l10 /= d9.c(29572, 3366087364457122069L)) / d9.c(16583, 2229029316114905680L);
            long l12 = l10 % d9.c(18457, 8012653448529343119L);
            object = new StringBuffer();
            try {
                if (l11 < d9.c(11557, 5130427210556053425L)) {
                    ((StringBuffer)object).append("0");
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            try {
                ((StringBuffer)object).append(l11).append(":");
                if (l12 < d9.c(3891, 8699975548939023779L)) {
                    ((StringBuffer)object).append("0");
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            ((StringBuffer)object).append(l12);
            vo.GA.R(graphics, stringBuffer.append(((StringBuffer)object).toString()).toString(), vo.f, 14, 2);
        }
    }

   public final void v(Graphics var1) {
      vo.U(var1);
      vo.q.U(var1);
      if (S.size() > 0) {
         int var2 = 0;

         try {
            while(var2 < S.size()) {
               ((lq)S.elementAt(var2)).m(var1);
               ++var2;
            }
         } catch (NumberFormatException var6) {
            throw a((Exception)var6);
         }
      }

      vo.q.m(var1);
      vo.U(var1);
      if (this.Q.size() != 0) {
         String var7 = (String)this.Q.elementAt(0);
         this.getClass();
         int var3;
         if ((var3 = 60 - this.c) > 10) {
            var3 = 10;
         }

         int var4 = vo.N;

         for(int var5 = 0; var5 < var3; ++var5) {
            var4 >>= 1;
         }

         vo.GA.R(var1, var7, var4 + 15, 2, 0);
      }

      vo.U(var1);
   }

    public final void K(int var1_1, int var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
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

    public final void E(byte by, byte by2, short s10, short s11, Vector vector, Vector vector2, Vector vector3) {
        block105: {
            block90: {
                block101: {
                    block103: {
                        block104: {
                            block102: {
                                block100: {
                                    block99: {
                                        block98: {
                                            block95: {
                                                block96: {
                                                    block106: {
                                                        block93: {
                                                            block94: {
                                                                block89: {
                                                                    try {
                                                                        if (by2 != -1) break block89;
                                                                        vo.U(cx.JD, 52, null);
                                                                        break block90;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw numberFormatException;
                                                                    }
                                                                }
                                                                try {
                                                                    if (m9.P == -1) {
                                                                        m9.V = vector2;
                                                                        m9.M = vector3;
                                                                    }
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw numberFormatException;
                                                                }
                                                                try {
                                                                    try {
                                                                        block91: {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            block92: {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            vo.GU.k(by);
                                                                                                            vo.r();
                                                                                                            Td = by;
                                                                                                            G = by2;
                                                                                                            TM = null;
                                                                                                            m9.u = null;
                                                                                                            GameMidlet.a_m6.M = 0;
                                                                                                            if (vo.Gh || by != m9.r) break block91;
                                                                                                        }
                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                            throw numberFormatException;
                                                                                                        }
                                                                                                        if (by != m9.r) break block92;
                                                                                                    }
                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                        throw numberFormatException;
                                                                                                    }
                                                                                                    if (m9.P == -1) break block91;
                                                                                                }
                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                    throw numberFormatException;
                                                                                                }
                                                                                            }
                                                                                            if (m9.P != -1) break block93;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw numberFormatException;
                                                                                        }
                                                                                        if (m9.r == 14) break block91;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw numberFormatException;
                                                                                    }
                                                                                    if (m9.r == 15) break block91;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw numberFormatException;
                                                                                }
                                                                                if (m9.r != 16) break block93;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw numberFormatException;
                                                                            }
                                                                        }
                                                                        GameMidlet.a_m6.Z = false;
                                                                        if (by == m9.r) break block94;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw numberFormatException;
                                                                    }
                                                                    GameMidlet.a_m6.H = s10;
                                                                    GameMidlet.a_m6.G = s11;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw numberFormatException;
                                                                }
                                                            }
                                                            m9.i.removeAllElements();
                                                            vo.q.X(by + 1);
                                                            break block106;
                                                        }
                                                        S.removeAllElements();
                                                        m9.K.removeAllElements();
                                                        m9.F.removeAllElements();
                                                        vo.k.removeAllElements();
                                                        m9.M(GameMidlet.a_m6);
                                                    }
                                                    try {
                                                        if (vector2 != null) {
                                                            m9.n();
                                                        }
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    try {
                                                        if (m9.T != -1) {
                                                            GameMidlet.a_m6.f(m9.T, m9.m);
                                                            m9.m = -1;
                                                            m9.T = -1;
                                                        }
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    try {
                                                        if (m9.I != -1) {
                                                            GameMidlet.a_m6.H = m9.I;
                                                            GameMidlet.a_m6.G = m9.t;
                                                            m9.t = -1;
                                                            m9.I = -1;
                                                            d9.b(GameMidlet.a_m6.H, GameMidlet.a_m6.G, GameMidlet.a_m6.r, 0);
                                                        }
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    try {
                                                        try {
                                                            vo.n.f();
                                                            if (vo.GB == this) break block95;
                                                            if (_l.Z != 0) break block96;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                        d9.d9_P().P();
                                                        break block95;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                }
                                                _l.Z = d9.b(20283, 2033084341332012119L);
                                                _0._0_c().P();
                                            }
                                            for (by = 0; by < vector.size(); by = (byte)(by + 1)) {
                                                mb mb2 = (mb)vector.elementAt(by);
                                                if (mb2.b == 0) {
                                                    block97: {
                                                        mb2 = (m6)mb2;
                                                        try {
                                                            try {
                                                                try {
                                                                    ((m6)mb2).V = ((m6)mb2).H;
                                                                    ((m6)mb2).h = ((m6)mb2).G;
                                                                    ((m6)mb2).T = ((m6)mb2).r;
                                                                    ((m6)mb2).G();
                                                                    if (((m6)mb2).Y == GameMidlet.a_m6.Y || s9.I.contains(((m6)mb2).S.toLowerCase())) continue;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw numberFormatException;
                                                                }
                                                                if (!ku.c(((m6)mb2).S)) break block97;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw numberFormatException;
                                                            }
                                                            sa.r().R(107, ((m6)mb2).Y);
                                                            continue;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                    }
                                                    d9.Y((m6)mb2);
                                                    m9.M((m6)mb2);
                                                    continue;
                                                }
                                                if (mb2.b != 5) continue;
                                                mb2 = (m0)mb2;
                                                ((m0)mb2).f = ((m0)mb2).H;
                                                ((m0)mb2).E = ((m0)mb2).G;
                                                m9.K.addElement(mb2);
                                            }
                                            try {
                                                if (!th.i) break block98;
                                                d9.b(th.t.e, th.t.X, GameMidlet.a_m6.r, GameMidlet.a_m6.t);
                                                break block99;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                        }
                                        ++GameMidlet.a_m6.G;
                                        d9.s();
                                    }
                                    try {
                                        try {
                                            d9.U(GameMidlet.a_m6.ks);
                                            if (vo.O != 0 || vo.Gx != null) break block100;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        this.X = this.f;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                }
                                try {
                                    TM = null;
                                    if (m9.r != 25) {
                                        vo.p();
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                try {
                                    try {
                                        try {
                                            vo.n.sizeChanged(0, 0);
                                            if (!vo.Gh) break block101;
                                            if (m9.r != 9) break block102;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        if (d4.i == 0) break block102;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    vo.Gx = new d4();
                                    vo.Gx.C();
                                    break block103;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                            }
                            try {
                                try {
                                    if (th.i || m9.r != 23) break block104;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                vo.Gx = new d4();
                                vo.Gx.S();
                                break block103;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        try {
                            try {
                                if (m9.r != 25 || d4.P <= 0) break block103;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            vo.Gx = new d4();
                            vo.Gx.U(q);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    this.X = null;
                    this.g = null;
                }
                try {
                    GameMidlet.a_m6.D = false;
                    GameMidlet.a_m6.t = 0;
                    GameMidlet.a_m6.O = d9.b(31364, 344455725094132216L);
                    u = false;
                    T5 = false;
                    vo.E = null;
                    if (m9.r == 108) {
                        qq.W().D();
                        qq.W().b();
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                try {
                    if (vo.GL == 0) {
                        vo.GL = 1;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                try {
                    try {
                        if (Td != 13 || GameMidlet.a_m6.kK) break block90;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    vo.I(cb[40]);
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                if (Td == 6) {
                    eg.b();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            try {
                try {
                    try {
                        if (Td != 23 || s10 != 685) break block105;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    if (s11 != 56) break block105;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                sa.r().F(_d.s1, (byte)0, 0);
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
        try {
            if (wx.A) {
                kn.k = System.currentTimeMillis() - (long)(kn.v * 1000) + d9.c(19568, 408508529282152165L);
                kn.P = true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw numberFormatException;
        }
        de.A = false;
    }

   public static void y() {
      byte var0 = 0;
      switch (Tx) {
         case 0:
            var0 = 3;
            break;
         case 1:
            var0 = 7;
            break;
         case 2:
            var0 = 21;
            break;
         case 3:
            var0 = 22;
            break;
         case 4:
            var0 = 21;
            break;
         case 5:
            var0 = 22;
      }

      sa.r().e(var0);
   }

   public final void P(byte var1) {
      try {
         if (Z == -1) {
            s();
            (new StringBuffer()).append(cb[32]).append(var1).toString();
            vo.e();
            Z = var1;
            sa.r().D(8);
         }

      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }
   }

    public static void b(int n2, int n3, int n4, int n5) {
        block6: {
            try {
                try {
                    try {
                        if (GameMidlet.a_int != 9 && GameMidlet.a_int != 11) break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    if (T5) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                GameMidlet.a_m6.V = n2;
                GameMidlet.a_m6.h = n3;
                sr.S().m(n2, n3, n4, n5);
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

   public static void s() {
      b(GameMidlet.a_m6.H, GameMidlet.a_m6.G, GameMidlet.a_m6.r, GameMidlet.a_m6.t);
   }

    public static void s(int n2, int n3, int n4, int n5, short s10) {
        block14: {
            m6 m62;
            block15: {
                m62 = m9.E(n2);
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (n2 == GameMidlet.a_m6.Y || T5) break block14;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                if (m62 == null) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            if (!m62.Z) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        if (m62.M != 0) break block15;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    m62.Z = false;
                    m62.f(n3, n4);
                    m62.t = s10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                if (m62.w == -3) {
                    m62.w = 0;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            m62.k_ = -1;
            if (m62.M == 0) {
                ta ta2 = new ta(n3, n4, n5);
                new ta(n3, n4, n5).k = s10;
                m62.f.addElement(ta2);
            }
        }
    }

   public static void z(m6 var0) {
      try {
         if (ku.c(var0.S)) {
            sa.r().R(107, TM.Y);
            return;
         }
      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }

      if (!s9.I.contains(var0.S.toLowerCase())) {
         Y(var0);
         var0.G();
         var0.Z = true;
         m6 var1;
         m6 var10000 = var1 = m9.E(var0.Y);

         try {
            if (var10000 != null) {
               m9.K.removeElement(var1);
            }
         } catch (NumberFormatException var3) {
            throw a((Exception)var3);
         }

         m9.M(var0);
      }

   }

   private static void Y(m6 var0) {
      wy var1;
      wy var10000 = var1 = k9.I(var0.kS, 50);

      try {
         if (var10000 != null) {
            var0.n = var1.L;
         }

      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }
   }

   public static void S(int var0) {
      m6 var1;
      if ((var1 = m9.E(var0)) != null) {
         var1.B();
         var1.v = true;
         lq var3;
         lq var10000 = var3 = _p.E(var0);

         try {
            if (var10000 != null) {
               S.removeElement(var3);
            }
         } catch (NumberFormatException var2) {
            throw a((Exception)var2);
         }
      }

   }

   public final void A(int var1) {
      dj.n().p(var1, this);
      super.A(var1);
   }

   private static boolean O(String var0) {
      try {
         Integer.parseInt(var0);
         return true;
      } catch (NumberFormatException var1) {
         return false;
      }
   }

    public final void T(String string) {
        block43: {
            block52: {
                int n2;
                block54: {
                    block53: {
                        block51: {
                            block49: {
                                block50: {
                                    block47: {
                                        block48: {
                                            block46: {
                                                block45: {
                                                    block44: {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (string.trim().equals("")) break block43;
                                                                    if (string.indexOf(cb[35]) == -1) break block44;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw numberFormatException;
                                                                }
                                                                if (TM == null) break block43;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw numberFormatException;
                                                            }
                                                            sa.r().a(d9.TM.Y, string);
                                                            return;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (string.indexOf(cb[61]) != 0 || TM == null) break block45;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw numberFormatException;
                                                            }
                                                            if (d9.TM.m == null) break block45;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw numberFormatException;
                                                        }
                                                        if (d9.TM.m.t == null) break block45;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    String[] stringArray = cb;
                                                    string = string + stringArray[11];
                                                    for (int i2 = 0; i2 < d9.TM.m.t.length; ++i2) {
                                                        string = string + " " + d9.TM.m.t[i2];
                                                    }
                                                    stringArray = cb;
                                                    string = string + stringArray[50];
                                                    sa.r().a(d9.TM.Y, string);
                                                    return;
                                                }
                                                try {
                                                    try {
                                                        if (!string.startsWith("k") || !d9.O(string.substring(1, string.length()))) break block46;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    sr.S().B(m9.r, Integer.parseInt(string.substring(1, string.length())));
                                                    return;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw numberFormatException;
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (!string.startsWith("m") || !d9.O(string.substring(1, string.length()))) break block47;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw numberFormatException;
                                                    }
                                                    if (Integer.parseInt(string.substring(1, string.length())) == m9.r) break block48;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw numberFormatException;
                                                }
                                                m9.T = d9.b(32060, 6386980126287650379L);
                                                m9.m = d9.b(24715, 1245392758718284786L);
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                        }
                                        sr.S().B(Integer.parseInt(string.substring(1, string.length())), -1);
                                        return;
                                    }
                                    try {
                                        try {
                                            try {
                                                if (!string.startsWith("r") || !d9.O(string.substring(1, string.length()))) break block49;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw numberFormatException;
                                            }
                                            if (TM == null) break block50;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        sa.r().R(Integer.parseInt(string.substring(1, string.length())), d9.TM.Y);
                                        return;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                }
                                sa.r().R(Integer.parseInt(string.substring(1, string.length())), -1);
                                return;
                            }
                            try {
                                try {
                                    if (!string.startsWith(cb[55]) || !d9.O(string.substring(10, string.length()))) break block51;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                _h.Q = Integer.parseInt(string.substring(10, string.length()));
                                vo.I(cb[12] + _h.Q);
                                return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        try {
                            try {
                                if (!string.equals(cb[52])) break block52;
                                if (dj.W != 2000) break block53;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            n2 = 600;
                            break block54;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    n2 = 2000;
                }
                dj.W = n2;
                return;
            }
            try {
                if (string.equals(cb[18])) {
                    tr.E = true;
                    vo.I(cb[67]);
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            try {
                if (string.equals(cb[59])) {
                    vo.I(cb[39]);
                    ku.b();
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            sr.S().d(string);
        }
    }

    public static void y(int n2, String string) {
        block21: {
            block24: {
                boolean bl;
                String string2;
                int n3;
                m6 m62;
                m6 m63;
                block23: {
                    block22: {
                        try {
                            if (m9.r == 24 || m9.r == 53) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        m63 = m9.E(n2);
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            if (m63 == null || _k.A(m63.S)) break block21;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        if (ku.c(m63.S)) break block21;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    if (s9.I.contains(m63.S.toLowerCase())) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                m63.m = null;
                                m62 = m63;
                                n3 = 100;
                                string2 = string;
                                if (n2 < d9.b(18225, 8568956699486839872L)) break block22;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            bl = true;
                            break block23;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    bl = false;
                }
                m62.q(n3, string2, (byte)(bl ? 1 : 0));
                if (n2 < d9.b(18225, 8568956699486839872L)) {
                    _f _f2 = _f._f_l();
                    String[] stringArray = cb;
                    string = "(" + _f.W() + stringArray[54] + m63.S + stringArray[20] + string;
                    _f2.x.Q(string);
                }
                try {
                    try {
                        if (n2 < d9.b(18225, 8568956699486839872L) || m9.r != 6) break block24;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    eg.N(m63.S, string);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            try {
                try {
                    if (n2 < d9.b(18225, 8568956699486839872L) || m9.r != 58) break block21;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                avatar.f.E(string);
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

    protected static void S() {
        block4: {
            try {
                try {
                    if (TM == null || d9.TM.M != 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                sr.S().Z(d9.TM.Y, 101);
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

   public final void N(int var1) {
      if (TM != null) {
         wy var2;
         vo.B((var2 = (wy)k9.J((short)var1)).P[0], var2.P[1], new h_(var2), new vy(var2), (hm)null);
      }

   }

   public static void c(int var0) {
      sr.S().Z(TM.Y, var0);
   }

   public final void Z(int var1, int var2, int var3, String var4, int var5) {
      try {
         if (var3 == -1) {
            vo.I(var4);
            return;
         }
      } catch (NumberFormatException var6) {
         throw a((Exception)var6);
      }

      this.d(1, var1, var2, var3, var5);
   }

   public final void K(int var1, int var2, int var3, String var4, int var5, int var6, int var7, int var8) {
      try {
         if (var3 == -1) {
            vo.I(var4);
            return;
         }
      } catch (NumberFormatException var9) {
         throw a((Exception)var9);
      }

      try {
         if (var1 == GameMidlet.a_m6.Y) {
            (new StringBuffer()).append(cb[47]).append(var5).toString();
            GameMidlet.a_m6.Q(var6, var7, var8);
         }
      } catch (NumberFormatException var10) {
         throw a((Exception)var10);
      }

      this.d(0, var1, var2, var3, 0);
   }

    private void d(int var1_1, int var2_2, int var3_4, int var4_5, int var5_6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[TRYBLOCK]], but top level block is 12[SWITCH]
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

   public static void f(m6 var0) {
      e var1;
      e var10000 = var1 = k9.g(((wy)k9.J((short)var0.kk)).A, var0.kS);

      try {
         if (var10000 == null) {
            var0.Q(new e((short)var0.kk));
            var0.G();
            return;
         }
      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }

      var1.X = (short)var0.kk;
   }

   public static void G(m6 var0) {
      try {
         if (var0 != null) {
            sr.S().B(var0.Y);
            vo.I(cx.p + " " + var0.S + cb[13] + cx.d0);
         }

      } catch (NumberFormatException var1) {
         throw a((Exception)var1);
      }
   }

   public final void v(m6 var1, String var2) {
      kp var4;
      (var4 = new kp(cx.BX, -2, new li(cx.d0, new v3(var1)), new li(cx.GW, new ke(var1)), false)).Q(var2);
      _f var5 = _f._f_l();

      try {
         var4.t = true;
         var5.n(var4);
         if (vo.GB != _f._f_l()) {
            ++_j.D;
         }

      } catch (NumberFormatException var3) {
         throw a((Exception)var3);
      }
   }

   public static void D(boolean var0, String var1) {
      try {
         if (var0) {
            _c._c_R();
            _c.Y();
         }
      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }

      vo.I(var1);
   }

   protected static void g() {
      try {
         if (TM != null) {
            vo.k(cx.p);
            sr.S().a(TM.Y);
         }

      } catch (NumberFormatException var0) {
         throw a((Exception)var0);
      }
   }

   public static void i(int var0, int var1) {
      m6 var3;
      if (var0 != GameMidlet.a_m6.Y && (var3 = m9.E(var0)) != null) {
         e var4;
         e var10000 = var4 = k9.e(var3.kS, var1);

         try {
            if (var10000 != null) {
               var3.kS.removeElement(var4);
            }
         } catch (NumberFormatException var2) {
            throw a((Exception)var2);
         }
      }

   }

    public final void g(int[] nArray) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        int n10;
        uc uc2;
        Object object;
        Object object2;
        block13: {
            String string;
            block12: {
                try {
                    if (e7.m) {
                        e7.m = false;
                        e7.R = nArray;
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                wa.Y().l = nArray;
                object2 = nArray;
                try {
                    if (nArray != null) break block12;
                    string = cb[25];
                    break block13;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            object = new StringBuffer();
            ((StringBuffer)object).append("[");
            int n11 = 0;
            while (true) {
                block14: {
                    try {
                        try {
                            if (n11 >= ((int[])object2).length) break;
                            if (n11 <= 0) break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        ((StringBuffer)object).append(cb[53]);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                ((StringBuffer)object).append(((int[])object2)[n11]);
                ++n11;
            }
            ((StringBuffer)object).append("]");
            string = ((StringBuffer)object).toString();
        }
        object = nArray;
        object2 = _2.f();
        try {
            _2.f().I = (int[])object;
            uc2 = vo.G0;
            int n12 = ((_2)object2).w;
            object2.getClass();
            n10 = vo.f - (n12 * 5 + 10) / 2 + 4;
            n9 = vo.V - ((_2)object2).w * ((_2)object2).u / 2;
            n8 = ((_2)object2).w;
            n7 = ((_2)object2).w;
            object2.getClass();
            n6 = 5 * ((_2)object2).w;
            int n13 = ((_2)object2).I.length;
            object2.getClass();
            n5 = n13 / 5 * ((_2)object2).w;
            int n14 = ((_2)object2).w;
            object2.getClass();
            n4 = n14 * 5;
            n3 = ((_2)object2).w * ((_2)object2).u;
            n2 = vo.O == 0 ? 30 : 0;
        }
        catch (NumberFormatException numberFormatException) {
            throw numberFormatException;
        }
        uc2.C(n10, n9, n8, n7, n6, n5, n4, n3 - n2, ((int[])object).length);
        _2.f().h(this);
    }

   public final void E(Vector var1) {
      try {
         GameMidlet.a_vec = var1;
         if (_k.D().Q) {
            _k.D();
            _k.b();
            return;
         }
      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }

      this.O();
   }

   public static void E(int param0, short param1) {
      // $FF: Couldn't be decompiled
   }

   public final li y(Vector var1, int var2, int var3, boolean var4) {
      li var6 = new li(cx.C, new l8(this, var1, var2, var3));

      try {
         return var4 ? new li(cx.Gi, new va(var6)) : var6;
      } catch (NumberFormatException var5) {
         throw a((Exception)var5);
      }
   }

    protected final void O() {
        block4: {
            m6 m62 = GameMidlet.a_m6;
            try {
                try {
                    if (vo.GB == _k.c) break block4;
                    _z.C().a7 = false;
                    _z.C().Q(new String[]{cx.D}, new Vector[]{this.g(GameMidlet.a_vec, m62.Y, 1)}, null);
                    _z.C().U(this.y(GameMidlet.a_vec, 1, 0, true), 0);
                    if (vo.GB == _z.C()) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                _z.C().P();
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

    public static void x2(byte by) {
        GameMidlet.a_m6.Z(by);
        sj.V().N(by);
    }

    public final Vector x(m6 m62) {
        m6 m63 = new m6();
        m63.H = m62.H;
        m63.g(m62.d());
        m63.Y = m62.Y;
        m63.kL = m62.kL;
        m63.R = m62.R;
        for (int i2 = 0; i2 < m62.kS.size(); ++i2) {
            e e10 = (e)m62.kS.elementAt(i2);
            wn wn2 = k9.J(e10.X);
            try {
                if (wn2 == null || wn2.A == 30) continue;
                if (wn2.A == 40) continue;
            } catch (NumberFormatException numberFormatException) {
                throw a((Exception)numberFormatException);
            }
            m63.Q(e10);
        }
        if (m63.kL != -1) {
            e e11 = new e(m63.kL);
            e11.I = (byte)(100 - m63.R);
            m63.kS.addElement(e11);
        }
        return this.g(m63.kS, m63.Y, 0);
    }

    public final Vector g(Vector vector, int n2, int n3) {
        Vector<Object> vector2 = new Vector<Object>();
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            String string;
            Object object;
            block7: {
                block9: {
                    object = (e)vector.elementAt(i2);
                    wn wn2 = k9.J(((e)object).X);
                    string = null;
                    try {
                        block8: {
                            try {
                                try {
                                    if (n2 != GameMidlet.a_m6.Y) break block7;
                                    if (!k9.Y(wn2.A)) break block8;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                if (n3 == 0) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        if (n3 != 1) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    string = cx.V;
                    break block7;
                }
                string = n3 == 4 ? cb[64] : cx.BH;
            }
            object = new lp(string, new vu((e)object, n2, n3, i2), (e)object, i2, n3);
            vector2.addElement(object);
        }
        return vector2;
    }

   private li K(cv var1) {
      return new uo(var1);
   }

   public final void z(cv var1) {
      Vector var2;
      Vector var10000 = var2 = new Vector();

      try {
         var10000.addElement(this.K(var1));
         _z.C().a7 = true;
         _z.C().Q(new String[]{cx.BA}, new Vector[1], var2);
         if (vo.GB != _z.C()) {
            _z.C().P();
         }

      } catch (NumberFormatException var3) {
         throw a((Exception)var3);
      }
   }

   public static void U(Graphics var0, String var1, int var2, int var3, int var4) {
      var0.drawImage(o, var2, var3 + 2, 17);
      int var5 = o.getWidth() - 4 * _9.j;
      int var6;
      if ((var6 = var4 * var5 / 100) > var5) {
         var6 = var5;
      }

      if (var6 < 0) {
         var6 = 0;
      }

      vo.GO.R(var0, var1, var2 - 32 * _9.j, var3 + 4 * _9.j - _9.z / 2, 1);
      int var10000 = var5 = var2 - 27 * _9.j;

      try {
         w1.f(var10000, var3 + 4 * _9.j - 1, var6, 4 * _9.j, b(14154, 779739421569848365L), var0);
         w1.f(var5, var3 + 5 * _9.j - 1, var6, 1 * _9.j, b(20336, 7771085999200136206L), var0);
         w1.f(var5 + var6, var3 + 4 * _9.j - 1, 1, 4 * _9.j, 13379, var0);
         if (!var1.equals("")) {
            vo.GO.R(var0, String.valueOf(var4), var2 + 29 * _9.j + vo.GO.Q(cb[3]), var3 + 4 * _9.j - _9.z / 2, 1);
         }

      } catch (NumberFormatException var7) {
         throw a((Exception)var7);
      }
   }

   public static String J_str() {
      return cx.Je + cb[44] + vo.b(GameMidlet.a_m6.kQ[0]) + cx.Jd;
   }

   private static void q(int var0, int var1) {
      StringBuffer var10000;
      String var10001;
      label22: {
         label21: {
            try {
               if (var0 == var1) {
                  return;
               }

               var10000 = new StringBuffer();
               if (var1 - var0 > 0) {
                  break label21;
               }
            } catch (NumberFormatException var2) {
               throw a((Exception)var2);
            }

            var10001 = "";
            break label22;
         }

         var10001 = "+";
      }

      vo.V(var10000.append(var10001).append(var1 - var0).toString(), GameMidlet.a_m6.H, GameMidlet.a_m6.G - 40, 0, -1);
   }

    public final void h(int n2, cv cv2, m6 m62, String text, short s10, byte by, byte by2, String string, short s11, String string2) {
        block25: {
            block28: {
                Vector<Object> vector;
                Object object;
                Vector vector2;
                block29: {
                    block26: {
                        block27: {
                            try {
                                if (n2 == GameMidlet.a_m6.Y) {
                                    d9.q(GameMidlet.a_cv.z, cv2.z);
                                    d9.q(GameMidlet.a_cv.V, cv2.V);
                                    d9.q(GameMidlet.a_cv.i, cv2.i);
                                    d9.q(GameMidlet.a_cv.C, cv2.C);
                                    d9.q(GameMidlet.a_cv.v, cv2.v);
                                    d9.q(GameMidlet.a_cv.r, cv2.r);
                                    GameMidlet.a_cv = cv2;
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            vo.p();
                            m6 m63 = m9.E(n2);
                            try {
                                if (m63 == null || !w) break block25;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            w = false;
                            vector2 = new Vector();
                            if (m63.Y != GameMidlet.a_m6.Y) {
                                vector2 = this.x(m63);
                            }
                            vector = new Vector<Object>();
                            Object object2 = cx.Je + cb[44] + vo.c(GameMidlet.a_m6.kQ[0], GameMidlet.a_m6.kQ[2], GameMidlet.a_m6.k5);
                            object2 = new mh((String)object2, vo.GO.Q((String)object2));
                            mi mi2 = m9.k(m63.Y);
                            object2 = new lf(m63, mi2, (mh)object2);
                            m63.r = 0;
                            vector.addElement(object2);
                            if (m62 != null) {
                                m62.k4 = m63.k4;
                                object = new um("", text, m63, m62, s10, by, by2, string);
                                vector.addElement(object);
                            }
                            try {
                                if (GameMidlet.a_m6.Y != m63.Y) {
                                    vector.addElement(this.K(cv2));
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            if (vo.GB == _k.c) break block25;
                                            _z.C().a7 = true;
                                            if (GameMidlet.a_m6.Y != m63.Y) break block26;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw numberFormatException;
                                        }
                                        if (m62 == null) break block27;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    _z.C().Q(new String[]{cx.BA, cx.J9}, new Vector[2], vector);
                                    if (s11 == -1) break block28;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                                _z.C().U(new li(string2, new qi(s11)), 1);
                                break block28;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        _z.C().Q(new String[]{cx.BA}, new Vector[1], vector);
                        break block28;
                    }
                    try {
                        try {
                            if (m62 == null) break block29;
                            _z.C().Q(new String[]{cx.BA, cx.J9, cx.Jn, cx.BA}, new Vector[]{null, null, null, vector2}, vector);
                            if (s11 == -1) break block28;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        _z.C().U(new li(string2, new sg(s11)), 1);
                        break block28;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                _z.C().Q(new String[]{cx.BA, cx.Jn, cx.BA}, new Vector[]{null, null, vector2}, vector);
            }
            try {
                if (vo.GB != _z.C()) {
                    _z.C().P();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

   public final void l(String var1, int var2) {
      Vector var3 = new Vector();

      for(int var4 = 0; var4 < k9.B.size(); ++var4) {
         y var5;
         y var10000 = var5 = (y)k9.B.elementAt(var4);

         try {
            if (var10000.M == var2) {
               var3.addElement(var5);
            }
         } catch (NumberFormatException var6) {
            throw a((Exception)var6);
         }
      }

      Vector var9 = new Vector();

      for(int var10 = 0; var10 < var3.size(); ++var10) {
         y var7 = (y)var3.elementAt(var10);
         u_ var8 = new u_(cx.B5, new cq(this, var7), var7, var10);
         var9.addElement(var8);
      }

      _z.C().P();
      _z.C().Q(new String[]{var1}, new Vector[]{var9}, (Vector)null);
   }

   protected final void P(y var1) {
      vo.U(cx.A, new su(var1));
   }

    public static void T(short s10, int n2) {
        block4: {
            block5: {
                vo.p();
                _z.aI = true;
                y y2 = avatar.y.w(k9.B, s10);
                try {
                    try {
                        if (y2 == null) break block4;
                        if (y2.M != 5) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    sj.V().I(GameMidlet.a_m6.Y);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            GameMidlet.a_m6.g(n2);
        }
    }

   public final void U(byte param1, int param2, String param3, short[] param4, int param5, String[] param6) {
      // $FF: Couldn't be decompiled
   }

   public static void M(int var0, byte var1) {
      try {
         if (var0 == GameMidlet.a_m6.Y) {
            GameMidlet.a_m6.R = (short)var1;
            return;
         }
      } catch (NumberFormatException var3) {
         throw a((Exception)var3);
      }

      m6 var4;
      m6 var10000 = var4 = m9.E(var0);

      try {
         if (var10000 != null) {
            var4.R = (short)var1;
         }

      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }
   }

    public final void l(int n2, int n3, String string, String[] stringArray) {
        block11: {
            try {
                if (string.indexOf(qu.D[0]) != -1 && GameMidlet.a_m6.C) break block11;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
            Vector<li> vector = new Vector<li>();
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                int n4;
                d9 d92;
                block13: {
                    d92 = this;
                    n4 = i2;
                    try {
                        try {
                            block12: {
                                try {
                                    try {
                                        if (string.indexOf(cb[43]) != -1 && string.indexOf(cb[8]) != -1) break block12;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw numberFormatException;
                                    }
                                    if (string.indexOf(cb[34]) == -1) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw numberFormatException;
                                }
                            }
                            if (stringArray[i2].indexOf(cb[6]) == -1) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                        vector.addElement(new li(stringArray[i2], new so(this, d92, n2, n3, n4, string, stringArray)));
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                vector.addElement(new li(stringArray[i2], new t5(this, d92, n2, n3, n4)));
            }
            vo.b(string, vector);
        }
    }

   public static void g(int var0, short var1) {
      m6 var3;
      m6 var10000 = var3 = m9.E(var0);

      try {
         if (var10000 != null) {
            var3.s = var1;
         }

      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }
   }

   public final void y(String var1) {
      try {
         this.Q.addElement(var1);
         if (this.c == 0) {
            this.getClass();
            this.c = b(12978, 4700799103800086992L);
         }

      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }
   }

   public final void a(Vector var1) {
      if (var1.size() != 0) {
         Vector var2 = new Vector();

         for(int var3 = 0; var3 < var1.size(); ++var3) {
            mh var4 = (mh)var1.elementAt(var3);
            var2.addElement(new lv(var4.i, new s(var4), var4));
         }

         _k.D().c(var2);
      }

   }

   public static void p(byte var0, int var1, short var2, int var3, short var4, short var5) {
      m0 var8;
      m0 var10000 = var8 = new m0(var0, (short)var2, var3);
      short var10002 = var4;
      var4 = var5;
      var3 = var10002;
      var2 = (short)var1;
      m0 var9 = var10000;

      label33: {
         try {
            if (var2 == -2) {
               var9.H = var3;
               var9.G = var4;
               var9.K = (byte)b(32527, 885869827675479138L);
               break label33;
            }
         } catch (NumberFormatException var7) {
            throw a((Exception)var7);
         }

         m6 var11;
         m6 var14 = var11 = m9.E(var2);

         try {
            if (var14 != null) {
               var9.H = var11.H;
               var9.G = var11.G;
               var9.K = 0;
               var9.A = (byte)b(22021, 734388404930999651L);
               var9.n = 0;
               break label33;
            }
         } catch (NumberFormatException var6) {
            throw a((Exception)var6);
         }

         var9.K = (byte)b(13706, 7536539762879272688L);
         var9.H = var3;
         var9.G = var5;
         var9.n = (short)b(11894, 232917485513674003L);
         var9.A = 0;
      }

      var9.f = var3;
      var9.E = var5;
      m9.K.addElement(var8);
      m9.c(m9.i);
   }

   public static void f(int var0, int var1) {
      int var2 = 0;
      m0 var5 = null;

      while(true) {
         if (var2 >= m9.K.size()) {
            var5 = null;
            break;
         }

         mb var3;
         if ((var3 = (mb)m9.K.elementAt(var2)).b == 5 && (var5 = (m0)var3).z == var0) {
            break;
         }

         ++var2;
      }

      if (var5 != null) {
         m0 var6 = var5;
         m6 var7;
         m6 var9 = var7 = m9.E(var1);

         label26: {
            try {
               if (var9 != null) {
                  var6.f = var7.H;
                  var6.E = var7.G;
                  var6.K = 1;
                  var6.n = 0;
                  break label26;
               }
            } catch (NumberFormatException var4) {
               throw a((Exception)var4);
            }

            var5.n = 0;
            var5.K = (byte)b(1901, 3269237816343995406L);
         }

         var5.A = (byte)b(6902, 257781349763135878L);
      }

   }

   public static void w(km var0) {
      try {
         if (m9.S == null) {
            m9.S = new Vector();
         }
      } catch (NumberFormatException var1) {
         throw a((Exception)var1);
      }

      m9.S.addElement(var0);
   }

   public static void s(int var0, Vector var1) {
      m6 var3;
      m6 var10000 = var3 = m9.E(var0);

      try {
         if (var10000 != null) {
            var3.q = var1;
            var3.k1 = 0;
         }

      } catch (NumberFormatException var2) {
         throw a((Exception)var2);
      }
   }

    public final void f() {
        block7: {
            block8: {
                try {
                    try {
                        if (!this.r) break block7;
                        this.r = true;
                        vo.e();
                        if (_w.S().o != 2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    sa.r().M((byte)-1);
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
            byte[] byArray = new byte[]{0, 13, 20, 9, 23, 11, 17};
            try {
                if (_w.S().o < byArray.length) {
                    sr.S().B(byArray[_w.S().o], -1);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

    public final void K() {
        block24: {
            block25: {
                block23: {
                    if (GameMidlet.a_m6.n != 0) break block23;
                    {
                        block27: {
                            if (qb.n) break block24;
                            break block27;
                        }
                        _n.C().P();
                        vo.p();
                        return;
                    }
                }
                if (vo.GB == _f.S) break block25;
                {
                    block28: {
                        if (vo.GB == _v.G) break block25;
                        break block28;
                    }
                    vo.GL = 0;
                }
            }
            {
                if (!this.r) {
                    sa.r().D(9);
                    sa.r().M((byte)0);
                    return;
                }
            }
            int n2 = 16 * _9.j;
            m9.P = -1;
            String[] stringArray = cb;
            cs.F(stringArray[29]);
            avatar.t t10 = avatar.t.j(stringArray[62], n2, n2);
            cs.V();
            Vector<k5> vector = new Vector<k5>();
            byte[] byArray = new byte[884];
            int n3 = 0;
            InputStream inputStream = tn.J(cx.s() + stringArray[24]);
            try {
                block20: for (int i2 = 0; i2 < 26; ++i2) {
                    int n4 = 0;
                    while (true) {
                        block26: {
                            try {
                                if (n4 >= 34) continue block20;
                                byArray[i2 * 34 + n4] = (byte)inputStream.read();
                                if (byArray[i2 * 34 + n4] != 69) break block26;
                            }
                            catch (IOException iOException) {
                                throw iOException;
                            }
                            k5 k52 = new k5();
                            new k5().z = (byte)n4;
                            k52.E = (byte)i2;
                            k52.M = (short)(n3 + 819);
                            k52.W = cx.K[n3];
                            vector.addElement(k52);
                            ++n3;
                        }
                        ++n4;
                    }
                }
                inputStream.close();
            }
            catch (IOException iOException) {
                IOException iOException2 = iOException;
                iOException.printStackTrace();
            }
            {
                {
                    {
                        m9.r = -1;
                        _w.A = true;
                        _w.S().j(t10, byArray, vector, 16 * _9.j, new li(cx.dZ, new w()));
                        _w.S().t = new du();
                        _w.S().o = d9.b(10378, 5800427623837567998L);
                        _w.S().P();
                        vo.p();
                        if (_w.wX == null || _w.f != 0) break block24;
                    }
                    if (vo.Gh) break block24;
                }
                _w.wX.l();
                _w.f = 1;
            }
        }
    }

    private void g(m6 m62, int n2) {
        block39: {
            byte[] byArray;
            String[] stringArray;
            Vector[] vectorArray;
            d9.K(m62);
            byte[] byArray2 = null;
            byte[] byArray3 = new byte[2];
            try {
                if (Z == 3) {
                    byArray3[0] = 3;
                    byArray3[1] = 8;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw a(numberFormatException);
            }
            String cfr_ignored_0 = cb[60] + Z;
            switch (Z) {
                case 1: 
                case 6: {
                    byArray2 = new byte[]{10, 20};
                    Vector[] vectorArray2 = new Vector[2];
                    vectorArray = vectorArray2;
                    vectorArray2[0] = new Vector();
                    vectorArray[1] = new Vector();
                    String[] stringArray2 = new String[2];
                    stringArray = stringArray2;
                    stringArray2[0] = cx.dd;
                    stringArray[1] = cx.Bs;
                    byArray3[0] = 1;
                    byArray3[1] = 6;
                    byArray = new byte[2];
                    break;
                }
                case 2: 
                case 7: {
                    byArray2 = new byte[]{40, 50};
                    Vector[] vectorArray3 = new Vector[2];
                    vectorArray = vectorArray3;
                    vectorArray3[0] = new Vector();
                    vectorArray[1] = new Vector();
                    String[] stringArray3 = new String[2];
                    stringArray = stringArray3;
                    stringArray3[0] = cx.dw;
                    stringArray[1] = cx.Ja;
                    byArray = new byte[2];
                    byArray3[0] = 2;
                    byArray3[1] = 7;
                    break;
                }
                default: {
                    Vector[] vectorArray4 = new Vector[1];
                    vectorArray = vectorArray4;
                    vectorArray4[0] = new Vector();
                    String[] stringArray4 = new String[1];
                    stringArray = stringArray4;
                    stringArray4[0] = cx.Gk;
                    byArray = new byte[1];
                }
            }
            int n3 = 0;
            while (true) {
                block33: {
                    byte by;
                    wn wn2;
                    block37: {
                        try {
                            if (n3 >= k9.K.length) break;
                            if (k9.K[n3].Y == -2) break block33;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw a(numberFormatException);
                        }
                        wn2 = k9.K[n3];
                        by = wn2.Y >= 0 ? ((wy)k9.K[wn2.Y]).L : ((wy)wn2).L;
                        try {
                            try {
                                block36: {
                                    try {
                                        try {
                                            block35: {
                                                try {
                                                    try {
                                                        block34: {
                                                            try {
                                                                try {
                                                                    if (wn2 == null) break block33;
                                                                    if (wn2.P[0] > 0) break block34;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw a(numberFormatException);
                                                                }
                                                                if (wn2.P[1] <= 0) break block33;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw a(numberFormatException);
                                                            }
                                                        }
                                                        if (m62.n == by) break block35;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw a(numberFormatException);
                                                    }
                                                    if (by != 0) break block33;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw a(numberFormatException);
                                                }
                                            }
                                            if (byArray3[0] == wn2.H) break block36;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw a(numberFormatException);
                                        }
                                        if (byArray3[1] != wn2.H) break block33;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw a(numberFormatException);
                                    }
                                }
                                if (wn2.Y <= -2) break block33;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw a(numberFormatException);
                            }
                            if (byArray2 != null) break block37;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw a(numberFormatException);
                        }
                        by = byArray[0];
                        vectorArray[0].addElement(new lt(this, cx.dZ, new ty(this, wn2), wn2, by));
                        byArray[0] = (byte)(byArray[0] + 1);
                        break block33;
                    }
                    by = 0;
                    while (true) {
                        block38: {
                            try {
                                if (by >= vectorArray.length) break;
                                if (byArray2[by] != wn2.A) break block38;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw a(numberFormatException);
                            }
                            byte by2 = byArray[by];
                            vectorArray[by].addElement(new uq(this, cx.dZ, new ue(this, wn2), wn2, by2));
                            byte by3 = by;
                            byArray[by3] = (byte)(byArray[by3] + 1);
                        }
                        ++by;
                    }
                }
                ++n3;
            }
            try {
                try {
                    _z.C().P();
                    _z.aN = true;
                    _z.C().Q(stringArray, vectorArray, null);
                    _z.aw = n2;
                    _z.C().a();
                    vo.p();
                    if (m9.r != 57 || !vo.Gh) break block39;
                }
                catch (NumberFormatException numberFormatException) {
                    throw a(numberFormatException);
                }
                vo.Gx = new d4();
                vo.Gx.W(_z.ah);
            }
            catch (NumberFormatException numberFormatException) {
                throw a(numberFormatException);
            }
        }
    }

   protected final void C() {
      q5[] var1 = new q5[3];
      int var2 = 0;

      try {
         while(var2 < 3) {
            var1[var2] = new q5();
            var1[var2].c(2);
            ++var2;
         }
      } catch (NumberFormatException var3) {
         throw a((Exception)var3);
      }

      var1[0].F(true);
      li var4 = new li(cx.J8, new c9(this, var1));
      _a.S().t(var1, cx.dn, cx.f, var4);
      vo.E = _a.S();
   }

   public static boolean A(q5[] var0) {
      int var1 = -1;
      int var2 = 0;

      while(true) {
         label35: {
            try {
               if (var2 >= 3) {
                  break;
               }

               if (!var0[var2].L().equals("")) {
                  break label35;
               }
            } catch (NumberFormatException var4) {
               throw a((Exception)var4);
            }

            var1 = var2;
         }

         ++var2;
      }

      if (!var0[1].L().equals(var0[2].L())) {
         var1 = 3;
      }

      if (var0[0].L().equals(var0[1].L())) {
         var1 = 4;
      }

      try {
         if (var1 != -1) {
            vo.I(cx.Bv[var1]);
            return false;
         } else {
            return true;
         }
      } catch (NumberFormatException var3) {
         throw a((Exception)var3);
      }
   }

   public static void F(byte[] var0, byte var1, byte var2, byte var3, Image var4, short[] var5, Vector var6, Vector var7) {
      TX = var5;
      vo.GL = 0;
      Td = var1;
      m9.V = var6;
      m9.M = var7;
      ByteArrayInputStream var13 = new ByteArrayInputStream(var0);
      m9.d = new short[var0.length];
      m9.h = (short)var3;
      m9.Q = (short)(var0.length / var3);
      m9.U = var4;
      if (var4 != null) {
         int[] var11 = new int[4];
         var4.getRGB(var11, 0, 2, 0, 0, 2, 2);
         m9.E = var11[0];
      }

      try {
         int var12 = 0;

         try {
            while(var12 < m9.d.length) {
               m9.d[var12] = (short)var13.read();
               ++var12;
            }
         } catch (Exception var9) {
            throw a(var9);
         }
      } catch (Exception var10) {
         var10.printStackTrace();
      }

      try {
         if (var2 != m9.P) {
            sa.r().n(var2);
            return;
         }
      } catch (Exception var8) {
         throw a(var8);
      }

      vo.q.G();
   }

   public final void W() {
      vo.U(cx.JH, new vb());
   }

   public static void X() {
      try {
         if (GameMidlet.a_m6.kS != null) {
            GameMidlet.a_m6.kS.removeAllElements();
         }
      } catch (NumberFormatException var0) {
         throw a((Exception)var0);
      }

      m9.f = -1;
      m9.C = null;
      m9.z = b(5278, 3326361151764248549L);
      w9.g().O();
      _t.o().P();
      _t.o().L();
      _l.l = false;
      _6._z = null;
      _l.Z = 0;
      _c.x = null;
      m9.K.removeAllElements();
      GameMidlet.a_m6 = new m6();
      GameMidlet.a_cv = new cv();
      vo.d.removeAllElements();
      s9.j().h = null;
      l_.m();
   }

   public final void j(int var1, int var2) {
      label35: {
         label34: {
            label33: {
               label32: {
                  try {
                     switch (var1) {
                        case 0:
                           sj.V().y(GameMidlet.a_m6.Y);
                           vo.e();
                           return;
                        case 1:
                           break label35;
                        case 2:
                           break label34;
                        case 3:
                           break label33;
                        case 4:
                           break label32;
                        case 5:
                           break;
                        default:
                           return;
                     }
                  } catch (NumberFormatException var3) {
                     throw a((Exception)var3);
                  }

                  m9.T = b(2741, 5009290063029053895L);
                  m9.m = b(24715, 1245392758718284786L);
                  sr.S().B(var2, -1);
                  return;
               }

               d9.d9_P().g(GameMidlet.a_m6, 1);
               return;
            }

            d9.d9_P().g(GameMidlet.a_m6, 0);
            return;
         }

         sa.r().C(var2);
         return;
      }

      _o.d().Q();
   }

    public static void V(int n2) {
        block4: {
            try {
                try {
                    _o.d().P = (byte)n2;
                    if (GameMidlet.a_m6.kn == n2 || GameMidlet.a_m6.kn == -1) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                _o.d().Q();
                return;
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
        Vector<li> vector = new Vector<li>();
        vector.addElement(new li(cx.R, 0));
        vector.addElement(new li(cx.t, 1));
        __.G().b(vector, 2);
    }

   public static void K(m6 var0) {
      (e = new m6()).kS = new Vector();
      e.r = 0;
      e.n = var0.n;
      e.kW = var0.kW;

      for(int var1 = 0; var1 < var0.kS.size(); ++var1) {
         e var2;
         (var2 = new e()).X = ((e)var0.kS.elementAt(var1)).X;
         e.Q(var2);
      }

   }

    public static void g2(int n2, short s10) {
        m6 m62 = m9.E(n2);
        try {
            if (m62 != null) {
                m62.s = s10;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw numberFormatException;
        }
    }

   public static void G(wn var0) {
      (e = new m6()).r = 0;
      e.kS = new Vector();
      boolean var1 = false;

      for(int var2 = 0; var2 < GameMidlet.a_m6.kS.size(); ++var2) {
         e var3;
         (var3 = new e()).X = ((e)GameMidlet.a_m6.kS.elementAt(var2)).X;
         if (k9.J(var3.X).A == var0.A) {
            var3.X = var0.n;
            var1 = true;
         }

         e.Q(var3);
      }

      if (!var1) {
         e var4;
         (var4 = new e()).X = var0.n;
         e.Q(var4);
         e.G();
      }

   }

   public static void s(int var0) {
      D(k9.J((short)var0));
   }

   public static void D(wn var0) {
      vo.B(var0.P[0], var0.P[1], new t8(var0), new ei(var0), (hm)null);
   }

    public static void x(short s10, String text, int n2, int n3, int n4) {
        Object object;
        block14: {
            vo.I(text);
            GameMidlet.a_m6.g(n2);
            GameMidlet.a_m6.b(n3);
            GameMidlet.a_m6.k5 = n4;
            object = k9.J(s10);
            if (((wn)object).Y != -2) {
                block12: {
                    block13: {
                        block11: {
                            e e10 = k9.g(((wn)object).A, GameMidlet.a_m6.kS);
                            try {
                                if (e10 == null) break block11;
                                e10.X = s10;
                                break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        try {
                            try {
                                if (((wn)object).A != -1 || GameMidlet.a_m6.kL == -1) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                            GameMidlet.a_m6.v(s10);
                            sj.V().I(GameMidlet.a_m6.Y);
                            break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw numberFormatException;
                        }
                    }
                    GameMidlet.a_m6.Q(new e(s10));
                    GameMidlet.a_m6.G();
                }
                try {
                    try {
                        GameMidlet.a_m6.U(11);
                        if (((wn)object).A != -1 || GameMidlet.a_m6.kL != -1) break block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    GameMidlet.a_m6.Y();
                    sj.V().I(GameMidlet.a_m6.Y);
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
            }
        }
        GameMidlet.a_vec = null;
    }

   public static void u() {
      sr.S().B(Td, -1);
      Z = -1;
   }

   public final void q() {
      this.j(3, -1);
   }

    public final void t(byte by, Vector vector, Vector vector2, Vector objects) {
        Object object;
        block15: {
            byte[] byArray;
            block14: {
                block13: {
                    byArray = new byte[]{59, 60, 58, 104, 105, 101, 102};
                    try {
                        m9.V = vector2;
                        m9.M = objects;
                        vo.q.X(byArray[by]);
                        if (vector2 != null) {
                            m9.n();
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                    for (int i2 = 0; i2 < vector.size(); ++i2) {
                        object = (mb)vector.elementAt(i2);
                        if (((mb)object).b == 0) {
                            object = (m6)object;
                            try {
                                ((m6)object).V = ((m6)object).H;
                                ((m6)object).h = ((m6)object).G;
                                ((m6)object).T = ((m6)object).r;
                                ((m6)object).G();
                                if (((m6)object).Y == GameMidlet.a_m6.Y) continue;
                                d9.Y((m6)object);
                                m9.M((m6)object);
                                continue;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw numberFormatException;
                            }
                        }
                        if (((mb)object).b != 5) continue;
                        object = (m0)object;
                        ((m0)object).f = ((m0)object).H;
                        ((m0)object).E = ((m0)object).G;
                        m9.K.addElement(object);
                    }
                    try {
                        if (!th.i) break block13;
                        d9.b(th.t.e, th.t.X, GameMidlet.a_m6.r, GameMidlet.a_m6.t);
                        break block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw numberFormatException;
                    }
                }
                ++GameMidlet.a_m6.G;
                d9.s();
            }
            try {
                try {
                    d9.U(GameMidlet.a_m6.ks);
                    if (!vo.Gh || byArray[by] != 101) break block15;
                }
                catch (NumberFormatException numberFormatException) {
                    throw numberFormatException;
                }
                vo.Gx = new d4();
                vo.Gx.w();
            }
            catch (NumberFormatException numberFormatException) {
                throw numberFormatException;
            }
        }
    }

   public static void W(int var0) {
      s = var0;
      Tg = m9.r;
      d9_P();
      s();
      sa.r().D(8);
      vo.e();
   }

   public final void s(int var1, int var2) {
      try {
         if (vo.GB == _z.ah) {
            _z.C().h();
         }
      } catch (NumberFormatException var11) {
         throw a((Exception)var11);
      }

      vo.GL = 1;
      P = var1;
      Tq = var2;
      T5 = true;
      this.W = 0;

      for(int var3 = 0; var3 < Tz.size() - 1; ++var3) {
         ta var4 = (ta)Tz.elementAt(var3);

         for(int var5 = var3 + 1; var5 < Tz.size(); ++var5) {
            ta var6 = (ta)Tz.elementAt(var5);
            if (var4.j > var6.j) {
               Tz.setElementAt(var6, var3);
               Tz.setElementAt(var4, var5);
               var4 = var6;
            }
         }
      }

      for(int var15 = 0; var15 < m9.K.size() - 1; ++var15) {
         mb var18;
         if ((var18 = (mb)m9.K.elementAt(var15)).b == 0) {
            for(int var21 = var15 + 1; var21 < m9.K.size(); ++var21) {
               mb var24;
               mb var10000 = var24 = (mb)m9.K.elementAt(var21);

               try {
                  if (var10000.b != 0 || ((m6)var18).Y <= ((m6)var24).Y) {
                     continue;
                  }
               } catch (NumberFormatException var10) {
                  throw a((Exception)var10);
               }

               m9.K.setElementAt(var24, var15);
               m9.K.setElementAt(var18, var21);
               var18 = var24;
            }
         }
      }

      for(int var16 = 0; var16 < m9.K.size(); ++var16) {
         mb var19;
         if ((var19 = (mb)m9.K.elementAt(var16)).b == 0) {
            m6 var22;
            m6 var26 = var22 = (m6)var19;

            try {
               var26.f.removeAllElements();
               if (var22.Y == var2) {
                  var22.H = var22.V = 0;
                  var22.G = var22.h = 8 * m9.z + m9.z / 2 - m9.z / 2;
                  var22.O = b(32527, 885869827675479138L);
                  this.W = 1;
                  var22.x(2475, 20);
                  var22.x(2476, 10);
                  var22.x(300, 60);
                  var22.x(302, 70);
                  var22.G();
                  continue;
               }
            } catch (NumberFormatException var9) {
               throw a((Exception)var9);
            }

            try {
               if (var22.Y == var1) {
                  var22.H = var22.V = 0;
                  var22.G = var22.h = 8 * m9.z + m9.z / 2 + m9.z / 2;
                  var22.O = b(32527, 885869827675479138L);
                  this.W = 1;
                  var22.x(2477, 20);
                  var22.x(2478, 10);
                  var22.G();
               }
            } catch (NumberFormatException var8) {
               throw a((Exception)var8);
            }
         }
      }

      m6 var17 = m9.E(var1);
      m6 var20 = m9.E(var2);
      m9.K.removeElement(var17);
      m9.K.removeElement(var20);
      int var23 = 0;

      for(int var25 = 0; var25 < m9.K.size(); ++var25) {
         mb var12;
         m0 var13;
         if ((var12 = (mb)m9.K.elementAt(var25)).b == 0 && (var13 = (m0)var12).Y != -100) {
            ta var14;
            vo.u = vo.Gj = (var14 = (ta)Tz.elementAt(var23 / 2)).e - qq.W().u + m9.z / 2;
            vo.D = vo.GR = var14.X - qq.W().g + m9.z / 2 + var25 % 2 * (m9.z - 5);
            ++var23;
            var13.f(vo.u + qq.W().u, vo.D + qq.W().g);
         }
      }

      m9.K.addElement(var17);
      m9.K.addElement(var20);
      m9.c(m9.K);
      vo.p();
      StringBuffer var27 = new StringBuffer();
      String[] var7 = cb;
      var27.append(var7[22]).append(T5).append(var7[16]).append(this.W).toString();
   }

   static {
      int var22 = 0;

      String[] var21 = new String[]{
         " hiện thông tin", // [0]
         "Trang sức", // [1]
         "Dừng auto treo", // [2]
         "100", // [3]
         "Đá", // [4]
         "tặng quà", // [5]
         "Yes", // [6]
         "NPC Thủy Tổ", // [7]
         "8000 xu", // [8]
         "Chuyển khu", // [9]
         "Đá", // [10]
         " (", // [11]
         "Đã set tốc độ quay số = ", // [12]
         "  ", // [13]
         "Auto Tài Xỉu", // [14]
         "Thợ Rèn", // [15]
         "     ", // [16]
         "Xoá hết danh sách", // [17]
         "iamdev", // [18]
         "Chuyển tài khoản", // [19]
         ": ", // [20]
         "..", // [21]
         "onWeddingStart 2222222222222222222: ", // [22]
         "tho.kim.hoan", // [23]
         "/citiMap", // [24]
         "[]", // [25]
         "Đăng xuất", // [26]
         ". ", // [27]
         "Tặng", // [28]
         "/main.av", // [29]
         "Chặn vĩnh viễn ", // [30]
         "Time: ", // [31]
         "doJoinShop: ", // [32]
         "Nón", // [33]
         "Bạn có muốn biến hình tiếp nữa không?", // [34]
         "dmw", // [35]
         "Tặng", // [36]
         "Danh sách NPC", // [37]
         "updateWedding1111111111111: ", // [38]
         "Đã gỡ hết tất cả người bị chặn", // [39]
         "Để sử dụng auto câu cá các bạn hãy ra chỗ chọn map, mở menu rồi cài đặt auto (Treo game)", // [40]
         "Thêm NPC ", // [41]
         "Auto anh - việt: ", // [42]
         "muốn biến hình kirby", // [43]
         ": ", // [44]
         "Cầm tay", // [45]
         "Đã có NPC này trong danh sách.", // [46]
         "onGiftGiving: ", // [47]
         "Chuyển map", // [48]
         "Áo", // [49]
         ").", // [50]
         "Quần", // [51]
         "xyzcaophim", // [52]
         ", ", // [53]
         ") ", // [54]
         "delaywheel", // [55]
         "Menu", // [56]
         "Khác", // [57]
         "Tự động cứu nữ hoàng", // [58]
         "unblock", // [59]
         "typeJoin: ", // [60]
         "ptw", // [61]
         "ct", // [62]
         "Nâng cao", // [63]
         "Bỏ ra", // [64]
         "tho.kim.hoan", // [65]
         "GM Tools", // [66]
         "Turn on dev mode" // [67]
      };
      cb = var21;
      long var8 = 5190180769987448086L;
      long[] var14 = new long[28];
      int var11 = 0;
      String var12 = "Ûã\u0006¢{\u0019Æë0\u0086°\u0001eë+.\u000ec\u000fe[¾´\u008b\u0003©'2\u0095ð\u0092q{ï#õÍpt\u0096\u00934«\fä\u0082=VÞÚ%èÄ\u0097åýµ\u0004\n60xéåYè>Òt?\u0094êçò¬Tm_ÍP(\u0085§ÝNýzîñ\u0092\u0092\u001a0áR\u0013.\u008düù#s8\u009fçÌfzÆ\u0015\u000e\u0080}ìuØ±,Ûâ8ØEm¦»zëY\u0001xä,\u001cÌ2ì>¿êI/@aF[\u0004qX9¸sù¶w\u00073 î×ìÆ\u0098ÇÌ\\ê\u0004\u0086âj_\u001eòäs[ðÆY]PÜú\u008b\u0085Á\u0003R_i\u001b]EdP\u0090ª¡CÍyíÇpÿ\u0011v";
      int var13 = "Ûã\u0006¢{\u0019Æë0\u0086°\u0001eë+.\u000ec\u000fe[¾´\u008b\u0003©'2\u0095ð\u0092q{ï#õÍpt\u0096\u00934«\fä\u0082=VÞÚ%èÄ\u0097åýµ\u0004\n60xéåYè>Òt?\u0094êçò¬Tm_ÍP(\u0085§ÝNýzîñ\u0092\u0092\u001a0áR\u0013.\u008düù#s8\u009fçÌfzÆ\u0015\u000e\u0080}ìuØ±,Ûâ8ØEm¦»zëY\u0001xä,\u001cÌ2ì>¿êI/@aF[\u0004qX9¸sù¶w\u00073 î×ìÆ\u0098ÇÌ\\ê\u0004\u0086âj_\u001eòäs[ðÆY]PÜú\u008b\u0085Á\u0003R_i\u001b]EdP\u0090ª¡CÍyíÇpÿ\u0011v".length();
      int var10 = 0;

      label78:
      while(true) {
         int var40 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var40, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var32 = var14;
         var40 = var11++;
         long var53 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
         byte var63 = -1;

         while(true) {
            long var75 = var53 ^ var8;
            switch (var63) {
               case 0:
                  var32[var40] = var75;
                  if (var10 >= var13) {
                     db = var14;
                     gb = new Integer[28];
                     long var0 = 296479003449882850L;
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "C/¾H\u0094ÌïY\u0001¶\u001eBüi\u008dïk/çÎø\u001b\u008aQ\u001aòTOW\b\u0002\u008e";
                     int var5 = "C/¾H\u0094ÌïY\u0001¶\u001eBüi\u008dïk/çÎø\u001b\u008aQ\u001aòTOW\b\u0002\u008e".length();
                     int var2 = 0;

                     label68:
                     while(true) {
                        var40 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var40, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var32 = var6;
                        var40 = var3++;
                        var53 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        var63 = -1;

                        while(true) {
                           var75 = var53 ^ var0;
                           switch (var63) {
                              case 0:
                                 var32[var40] = var75;
                                 if (var2 >= var5) {
                                    hb = var6;
                                    ib = new Long[6];
                                    Z = -1;
                                    Tx = -1;
                                    S = new Vector();
                                    TW = -1;
                                    u = false;
                                    m = false;
                                    T5 = false;
                                    x = false;
                                    a = -1;
                                    Tt = new byte[]{10, 4, 3, 5};
                                    w = false;
                                    s = -1;
                                    Tg = -1;
                                    T4 = new Vector();
                                    String var23;
                                    if ((var23 = tn.R(mp.d[1])) != null) {
                                       String[] var23arr = qu.E(var23, mp.t[0]);
                                       int var24 = 0;

                                       try {
                                          while(var24 < var23arr.length) {
                                             T4.addElement(var23arr[var24]);
                                             ++var24;
                                          }
                                       } catch (NumberFormatException var25) {
                                          throw a((Exception)var25);
                                       }
                                    }
                                    break label78;
                                 }
                                 break;
                              default:
                                 var32[var40] = var75;
                                 if (var2 < var5) {
                                    continue label68;
                                 }

                                 var4 = "|¡Ë¿æåÍK*«ð\u008a\u009a\u00982\u001f";
                                 var5 = "|¡Ë¿æåÍK*«ð\u008a\u009a\u00982\u001f".length();
                                 var2 = 0;
                           }

                           var40 = var2;
                           var2 += 8;
                           var7 = var4.substring(var40, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var32 = var6;
                           var40 = var3++;
                           var53 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var32[var40] = var75;
                  if (var10 < var13) {
                     continue label78;
                  }

                  var12 = "È\u008eÌþ\u0001g¨¢Ì\u0011¶C\u008a$Ä\\";
                  var13 = "È\u008eÌþ\u0001g¨¢Ì\u0011¶C\u008a$Ä\\".length();
                  var10 = 0;
            }

            var40 = var10;
            var10 += 8;
            var15 = var12.substring(var40, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var32 = var14;
            var40 = var11++;
            var53 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
            var63 = 0;
         }
      }
   }

   private static RuntimeException a(Exception var0) {
      return new RuntimeException(var0);
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9076;
      if (gb[var3] == null) {
         gb[var3] = new Integer((int)(db[var3] ^ var1));
      }

      return gb[var3];
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 14996) & 32767;
      if (ib[var3] == null) {
         ib[var3] = new Long(hb[var3] ^ var1);
      }

      return ib[var3];
   }
}