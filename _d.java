import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class _d extends _u {
   public static _d sI;
   private final mg[][] sW = new mg[8][8];
   private int st;
   private int s_;
   private int sh;
   private int sO;
   private int sY = -1;
   private int sX;
   private int sz;
   private byte sH = -1;
   private final Vector sK = new Vector();
   private boolean sU = false;
   private boolean so = false;
   private final li s0;
   private final li sC;
   private final t sr;
   private byte sd;
   private int sl = 0;
   public int sJ = -1;
   private boolean sv = false;
   public boolean sb = false;
   private boolean se = false;
   private final int[][] s6 = new int[][]{{1, -2}, {1, -1}, {1, -1}, {1, 3}, {1, 2}, {1, 2}, new int[2], {0, -1}, {0, 1}, new int[2], {0, -1}, {0, 1}, {-1, 1}, {-1, 1}, {-1, -1}, {1, 1}};
   private final int[][] sw = new int[][]{new int[2], {0, -1}, {0, 1}, new int[2], {0, -1}, {0, 1}, {1, 3}, {1, 2}, {1, 2}, {1, -2}, {1, -1}, {1, -1}, {-1, -1}, {1, 1}, {-1, 1}, {-1, 1}};
   private final int[][] sc = new int[][]{{-1, -2}, new int[2], {1, 2}, new int[2], {-1, 1}, new int[2]};
   private final int[][] su = new int[][]{new int[2], {-1, -2}, new int[2], {1, 2}, new int[2], {-1, 1}};
   private boolean sj = false;
   private int si;
   private final Vector sp = new Vector();
   private boolean sx = false;
   private boolean ss = false;
   private e_ sG;
   private boolean sP;
   public static int s1;
   public static boolean s8;
   public static boolean sn;
   public static int s4;
   public static int sE;
   public static boolean s2;
   private static final String[] db;
   private static final long[] ib;
   private static final Integer[] jb;
   private static final long[] lb;
   private static final Long[] mb;

   public static _d D() {
      return sI == null ? (sI = new _d()) : sI;
   }

   public _d() {
      this.s0 = new li(cx.dZ, 20);
      this.sC = new li(cx.JT, 21);
      String[] var1 = db;
      cs.F(var1[1]);
      this.sr = t.j(var1[0], 11 * _9.j, 11 * _9.j);
      cs.V();
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            li var6 = new li(cx.GB, 1);
            li var7 = new li(cx.B4, 2);
            int var3 = 0;

            for(int var4 = 0; var4 < _u.q; ++var4) {
               if (((m6)_u.QS.elementAt(var4)).Y != -1) {
                  ++var3;
               }
            }

            Vector var8 = new Vector();
            if (!r.V) {
               String[] var5 = db;
               var8.addElement(new li(var5[6], 24));
            } else {
               r.c();
               if (!r.K()) {
                  var8.addElement(new li(db[5], 22));
               }
            }

            var8.addElement(new li(qu.F[2], 18));
            var8.addElement(new li(qu.F[3], new kn(2)));
            if (_u.Qp == GameMidlet.a.Y && !_u.a) {
               var8.addElement(var6);
               if (var3 > 1) {
                  var8.addElement(var7);
               }
            }

            if (var3 > 1) {
               var8.addElement(new li(cx.BX, 3));
            }

            var8.addElement(new li(cx.dD, 4));
            var8.addElement(new li(cx.J4, 5));
            __.G().b(var8, 0);
            return;
         case 20:
            if (!this.sU) {
               if (this.sO == -1 && super.g == this.s0 && super.d == GameMidlet.a.Y && !this.so) {
                  this.sO = this.sl;
               } else {
                  this.sO = -1;
               }
            }
         default:
            super.K(var1, var2);
            return;
         case 21:
            this.y();
            return;
         case 22:
      }
   }

   private void y() {
      sx var1 = sx.D();

      try {
         var1.s((byte)49);
      } catch (Exception var2) {
      }

      var1.U();
      super.d = -1;
      super.g = _u.x;
      super.J = null;
   }

   public final void j(int var1, int var2) {
      switch (var1) {
         case 16:
            e_.w = !e_.w;
            return;
         case 17:
            this.d(0);
            sa.r().D(9);
            _l.Z = 1;
            vo.G0.k = false;
            m9.T = c(5239, 4184991514156312315L);
            m9.m = c(20572, 8700379449171895001L);
            sr.S().B(23, c2.X().e(20, 40));
            return;
         case 18:
            _k.D().j(6, -1);
            return;
         case 19:
            Vector var3;
            (var3 = new Vector()).addElement(new li(qu.S[0] + qu.v(s8), 20));
            var3.addElement(new li(qu.S[1] + qu.v(sn), 21));
            __.G().b(var3, 0);
            return;
         case 20:
            s8 = !s8;
            return;
         case 21:
            sn = !sn;
            return;
         case 22:
            e7.Q = true;
            return;
         case 23:
            e7.w = !e7.w;
            return;
         case 24:
            vo.I(db[2]);
            return;
         default:
            super.j(var1, var2);
      }
   }

   public final void K() {
      super.K();
      if (vo.T > 250) {
         this.sh = 24 * _9.j;
         this.sd = (byte)(24 * _9.j);
      } else {
         this.sh = c(5419, 6359884250282633145L);
         this.sd = (byte)c(17622, 3311078278990558807L);
      }

      this.si = 40 * _9.j;
      if (this.sH == -1 || !_u.a) {
         this.st = (vo.N - (this.sh << 3)) / 2;
      }

      this.s_ = this.sh / 2 + 2;
      if (vo.N < 160) {
         this.s_ = 0;
      }

   }

   public final void e(int var1, int var2, byte[][] var3) {
      _j.V();
      super.C();
      this.sv = false;
      super.d = var1;
      _u.QL = var2;
      super.g = null;
      super.J = null;
      this.sJ = -1;
      _u.W = System.currentTimeMillis() + (long)(_u.QL * 1000);
      System.currentTimeMillis();
      if (GameMidlet.a.Y == super.d) {
         this.se = true;
      }

      this.K();
      this.O();
      _u.a = true;
      this.sO = -1;
      this.W(var3);
      vo.p();
   }

   public final void O() {
      qq.W().f();
      int var1 = this.st;
      int var2 = this.sh << 3;
      if (vo.T < 250) {
         var2 = vo.N - 50;
         var1 = 25;
      }

      for(int var3 = 0; var3 < _u.q; ++var3) {
         m6 var4;
         if ((var4 = (m6)_u.QS.elementAt(var3)).Y != -1) {
            if (var4.Y != GameMidlet.a.Y) {
               m9.M(var4);
            }

            var4.h = var4.G = vo.T - vo.y - _9.N / 2;
            if (var4.G < this.sh << 3 && (var1 = this.st - this.si - 15 * _9.j) < 0) {
               var1 = 0;
            }

            if (vo.N < 160) {
               var4.h = var4.G = vo.T - 10;
            }

            if (vo.O == 0 && vo.N > 200) {
               var4.h = var4.G -= 10;
            }

            if (var4.Y == GameMidlet.a.Y) {
               this.sX = var1 + 15 * _9.j + this.si;
               var4.V = var4.H = this.sX;
               var4.r = var4.T = 0;
            } else {
               this.sz = var1 + var2 - 15 * _9.j - this.si;
               var4.V = var4.H = this.sz;
               var4.r = var4.T = 2;
            }

            var4.k0 = 0;
            var4.B((byte)0);
            var4.H(var4.w);
         }
      }

   }

   private void W(byte[][] var1) {
      this.so = true;

      for(int var2 = 7; var2 >= 0; --var2) {
         int var3 = 20;

         for(int var4 = 7; var4 >= 0; --var4) {
            this.sW[var2][var4] = new mg(var4 * this.sh, var2 * this.sh, var1[var2][var4]);
            this.sW[var2][var4].f = this.sW[var2][var4].G;
            this.sW[var2][var4].v = -var3;
            --var3;
            this.sW[var2][var4].Z = true;
            this.sW[var2][var4].G = -(var4 * this.sh + 24);
         }
      }

   }

   public final void i() {
      boolean var1 = _j.c();
      super.i();
      if (!_u.a && !_u.Q3) {
         if (e7.X == 0L) {
            e7.X = System.currentTimeMillis();
         }

         if (r.V && e_.w && e7.X != 0L && System.currentTimeMillis() - e7.X > d(22788, 5160409948547771400L) && !e7.i) {
            e7.i = true;
         }

         this.f();
      } else {
         e7.X = System.currentTimeMillis();
         if (_u.W != 0L && (_u.r = System.currentTimeMillis()) > _u.W) {
            _u.W = 0L;
            if (super.d == GameMidlet.a.Y && super.g == this.s0) {
               this.y();
            }
         }

         int var2 = 0;
         int var3 = 0;
         int var4 = 63;

         _d var38;
         label542: {
            label577: {
               while(true) {
                  if (var4 >= 0) {
                     var38 = this;
                     if (!var1) {
                        break;
                     }

                     if (this.sW[var4 / 8][var4 % 8] != null) {
                        if (this.sW[var4 / 8][var4 % 8].b == 1) {
                           mg var5;
                           int var33;
                           if ((var5 = this.sW[var4 / 8][var4 % 8]).H == var5.q && var5.G == var5.X) {
                              var33 = -1;
                           } else if (Math.abs((var5.q - var5.H) / 2) <= 1 && Math.abs((var5.X - var5.G) / 2) <= 1) {
                              var5.H = var5.q;
                              var5.G = var5.X;
                              var33 = 0;
                           } else {
                              if (var5.H != var5.q) {
                                 var5.H += (var5.q - var5.H) / 2;
                              }

                              if (var5.G != var5.X) {
                                 var5.G += (var5.X - var5.G) / 2;
                              }

                              var33 = tn.W(var5.H, var5.G, var5.q, var5.X) <= var5.u / 5 ? 2 : 1;
                           }

                           if (var33 == -1) {
                              this.sW[var4 / 8][var4 % 8].b = 0;
                              var3 = 1;
                              if (!var1) {
                                 var2 = 1;
                              }
                           } else {
                              var2 = 1;
                           }

                           --var4;
                           if (var1) {
                              continue;
                           }
                        } else {
                           --var4;
                           if (var1) {
                              continue;
                           }
                        }
                     } else {
                        --var4;
                        if (var1) {
                           continue;
                        }
                     }
                  }

                  if (var3 && this.sU) {
                     label272: {
                        if (!this.s(this.sl) && !this.s(this.sO)) {
                           var4 = this.sl;
                           this.sl = this.sO;
                           this.sO = var4;
                           this.B();
                           super.g = this.s0;
                           super.J = this.sC;
                           if (var1) {
                              break label272;
                           }
                        }

                        if (super.d == GameMidlet.a.Y) {
                           sx.D().m(this.sO, this.sl);
                        }
                     }

                     this.sU = false;
                     this.sO = -1;
                  }

                  if (!var2) {
                     var4 = 0;
                     int var16 = 63;

                     while(var16 >= 0) {
                        var34 = this.sW;
                        if (!var1) {
                           break label577;
                        }

                        if (((Object[])((Object[])var34)[var16 / 8])[var16 % 8] != null && this.sW[var16 / 8][var16 % 8].Z) {
                           mg var6;
                           (var6 = this.sW[var16 / 8][var16 % 8]).H = var6.H + this.sW[var16 / 8][var16 % 8].Y;
                           if (this.sW[var16 / 8][var16 % 8].Y > 1 || this.sW[var16 / 8][var16 % 8].Y < -1) {
                              var2 = (var6 = this.sW[var16 / 8][var16 % 8]).Y;
                              var3 = this.sW[var16 / 8][var16 % 8].Y;
                              var6.Y = var2 - var3 / tn.h(this.sW[var16 / 8][var16 % 8].Y);
                           }

                           (var6 = this.sW[var16 / 8][var16 % 8]).G = var6.G + this.sW[var16 / 8][var16 % 8].v;
                           mg var35 = this.sW[var16 / 8][var16 % 8];
                           var35.v += 2;
                           if (this.sW[var16 / 8][var16 % 8].G >= this.sW[var16 / 8][var16 % 8].f) {
                              this.sW[var16 / 8][var16 % 8].G = this.sW[var16 / 8][var16 % 8].f;
                              this.sW[var16 / 8][var16 % 8].Z = false;
                              if (!var1) {
                                 var4 = 1;
                              }
                           } else {
                              var4 = 1;
                           }
                        }

                        --var16;
                        if (!var1) {
                           break;
                        }
                     }

                     if (var4 == 0) {
                        if (this.so) {
                           if (super.d == GameMidlet.a.Y) {
                              if (!this.se) {
                                 if (this.ss) {
                                    this.T();
                                    if (!var1) {
                                       if (this.V()) {
                                          super.g = this.s0;
                                          super.J = this.sC;
                                          this.sP = true;
                                          if (!var1) {
                                             sx.D().E();
                                          }
                                       } else {
                                          sx.D().E();
                                       }

                                       this.se = false;
                                       this.so = false;
                                       var38 = this;
                                    } else {
                                       this.se = false;
                                       this.so = false;
                                       var38 = this;
                                    }
                                 } else {
                                    this.se = false;
                                    this.so = false;
                                    var38 = this;
                                 }
                              } else {
                                 if (this.V()) {
                                    super.g = this.s0;
                                    super.J = this.sC;
                                    this.sP = true;
                                    if (!var1) {
                                       sx.D().E();
                                    }
                                 } else {
                                    sx.D().E();
                                 }

                                 this.se = false;
                                 this.so = false;
                                 var38 = this;
                              }
                           } else {
                              this.so = false;
                              var38 = this;
                           }
                        } else {
                           var38 = this;
                        }
                     } else {
                        var38 = this;
                     }
                  } else {
                     var38 = this;
                  }
                  break;
               }

               if (var38.sY != -1) {
                  int var10001;
                  label264: {
                     if (this.sY % 10 == 0) {
                        _d var15 = this;
                        int var17 = 4 - this.sY / 10;

                        while(var17 < 4 + var15.sY / 10) {
                           var36 = 4;
                           var10001 = var15.sY;
                           if (!var1) {
                              break label264;
                           }

                           int var23 = 4 - var10001 / 10;

                           label258: {
                              while(var23 < 4 + var15.sY / 10) {
                                 var15.o(var15.sW[var17][var23].H + 12, var15.sW[var17][var23].G + 12, var15.sW[var17][var23].C);
                                 var15.sW[var17][var23].C = -1;
                                 if (!var1) {
                                    break label258;
                                 }

                                 ++var23;
                                 if (!var1) {
                                    break;
                                 }
                              }

                              ++var17;
                           }

                           if (!var1) {
                              break;
                           }
                        }
                     }

                     this.sY += 2;
                     var36 = this.sY;
                     var10001 = 50;
                  }

                  if (var36 >= var10001) {
                     this.H();
                     this.sY = -1;
                  }
               }

               var4 = 0;

               while(true) {
                  if (var4 < this.sK.size()) {
                     var34 = this.sK;
                     if (!var1) {
                        break label577;
                     }

                     label562: {
                        mg var18;
                        if ((var18 = (mg)((Vector)var34).elementAt(var4)).J > 0) {
                           ++var18.J;
                           if (var18.J == 3) {
                              this.sK.removeElement(var18);
                              if (var1) {
                                 break label562;
                              }
                           }
                        }

                        if (!var18.Z) {
                           int var24;
                           if (tn.h((var24 = tn.q(var18.q - var18.H, -(var18.X - var18.G))) - var18.v) > 10) {
                              var18.v -= var18.p * var18.b;
                              var18.v = tn.G(var18.v);
                              if (!var1) {
                                 var18.v = var24;
                                 var18.o = (byte)(var18.o + 2);
                                 if (var18.f >= 4) {
                                    var18.f = 0;
                                 }
                              } else if (var18.f >= 4) {
                                 var18.f = 0;
                              }
                           } else {
                              var18.v = var24;
                              var18.o = (byte)(var18.o + 2);
                              if (var18.f >= 4) {
                                 var18.f = 0;
                              }
                           }

                           ++var18.f;
                           var3 = var18.o * tn.L(var18.v) >> 10;
                           var24 = -(var18.o * tn.V(var18.v)) >> 10;
                           if (tn.W(var18.H, var18.G, var18.q, var18.X) >= var18.o) {
                              var18.H += var3;
                              var18.G += var24;
                              if (var1) {
                                 break label562;
                              }
                           }

                           this.sK.removeElement(var18);
                           if (var1) {
                              break label562;
                           }
                        }

                        var18.H += var18.Y;
                        if (var18.Y <= 1) {
                           if (var18.Y < -1) {
                              int var26 = var18.Y;
                              var2 = var18.Y;
                              var18.Y = var26 - var2 / tn.h(var18.Y);
                           }
                        } else {
                           int var27 = var18.Y;
                           var2 = var18.Y;
                           var18.Y = var27 - var2 / tn.h(var18.Y);
                        }

                        var18.G += var18.v;
                        ++var18.v;
                        if (var18.b == 1 && var18.f < 19) {
                           ++var18.f;
                        }

                        if (var18.G + this.s_ > vo.m) {
                           this.sK.removeElement(var18);
                        }
                     }

                     ++var4;
                     if (var1) {
                        continue;
                     }

                     var4 = 0;
                     break;
                  }

                  var4 = 0;
                  break;
               }

               while(true) {
                  if (var4 >= 2) {
                     var4 = 0;
                     if (var4 >= this.sp.size()) {
                        if (!e_.w) {
                           return;
                        }

                        var38 = this;
                        break label542;
                     }

                     var38 = this;
                     if (!var1) {
                        break label542;
                     }

                     var34 = this.sp.elementAt(var4);
                     break;
                  }

                  var34 = (m6)_u.QS.elementAt(var4);
                  if (!var1) {
                     break;
                  }

                  Object var19 = var34;
                  if (((m6)var34).M == -1) {
                     int var37 = ((m6)var19).V;
                     Object var40 = var19;

                     label465:
                     while(tn.h(var37 - ((m6)var40).H) < 10) {
                        if (this.sH == -2) {
                           this.sH = -1;
                           ((m6)var19).M = 0;
                           if (((m6)var19).Y == this.sJ) {
                              ((m6)var19).Z((byte)10);
                              ((m6)var19).U(10);
                              if (!var1) {
                                 ((m6)var19).w = 0;
                                 if (this.sJ != -1) {
                                    ((m6)var19).U(9);
                                 }
                              }
                           } else {
                              ((m6)var19).w = 0;
                              if (this.sJ != -1) {
                                 ((m6)var19).U(9);
                              }
                           }

                           this.sb = false;
                           if (((m6)var19).Y != GameMidlet.a.Y) {
                              break;
                           }

                           ((m6)var19).r = 0;
                           if (var1) {
                              break;
                           }
                        }

                        if (((m6)var19).M != -1) {
                           break;
                        }

                        if (((m6)var19).L && vo.v % 6 == 3) {
                           this.R(((m6)var19).H, ((m6)var19).G - ((m6)var19).p, 0);
                        }

                        int var28;
                        if (this.sH != -1) {
                           if (this.sH < 0) {
                              break;
                           }

                           --this.sH;
                           if (this.sH != -1) {
                              break;
                           }

                           this.sH = (byte)c(16844, 2173333321399661403L);
                           if (((m6)var19).Y == GameMidlet.a.Y) {
                              ((m6)var19).V = this.sX;
                              if (var1) {
                                 break;
                              }
                           }

                           ((m6)var19).V = this.sz;
                           if (var1) {
                              break;
                           }

                           var28 = 0;
                        } else {
                           var28 = 0;
                        }

                        while(var28 < 2) {
                           m6 var10;
                           var37 = (var10 = (m6)_u.QS.elementAt(var28)).Y;
                           var40 = var19;
                           if (!var1) {
                              continue label465;
                           }

                           if (var37 != ((m6)var19).Y) {
                              var10.U(20);
                              var10.w = (byte)c(28343, 7794879701293947966L);
                              var10.Z = true;
                              ((m6)var19).Z = true;
                           }

                           ++var28;
                           if (!var1) {
                              this.sH = (byte)c(19313, 4421383701830269439L);
                              if (this.sb) {
                                 this.sH = (byte)c(3644, 7279071693122976958L);
                              }
                              break label465;
                           }
                        }

                        this.sH = (byte)c(19313, 4421383701830269439L);
                        if (this.sb) {
                           this.sH = (byte)c(3644, 7279071693122976958L);
                        }
                        break;
                     }
                  }

                  label471: {
                     if (((m6)var19).kR > 0) {
                        int var29 = ((m6)var19).j / 100 + 1;
                        if (((m6)var19).kR - var29 < 0) {
                           var29 = ((m6)var19).kR;
                        }

                        ((m6)var19).kR = (short)(((m6)var19).kR - var29);
                        ((m6)var19).k9 = (short)(((m6)var19).k9 + var29);
                        if (var1) {
                           break label471;
                        }
                     }

                     if (((m6)var19).kR < 0) {
                        int var30 = ((m6)var19).j / 100 + 1;
                        if (((m6)var19).kR + var30 > 0) {
                           var30 = -((m6)var19).kR;
                        }

                        ((m6)var19).k9 = (short)(((m6)var19).k9 - var30);
                        ((m6)var19).kR = (short)(((m6)var19).kR + var30);
                     }
                  }

                  label477: {
                     if (((m6)var19).kN > 0) {
                        int var31 = ((m6)var19).j / 100 + 1;
                        if (((m6)var19).kN - var31 < 0) {
                           var31 = ((m6)var19).kN;
                        }

                        ((m6)var19).kN = (short)(((m6)var19).kN - var31);
                        ((m6)var19).c = (short)(((m6)var19).c + var31);
                        if (var1) {
                           break label477;
                        }
                     }

                     if (((m6)var19).kN < 0) {
                        int var32 = ((m6)var19).j / 100 + 1;
                        if (((m6)var19).kN + var32 > 0) {
                           var32 = -((m6)var19).kN;
                        }

                        ((m6)var19).c = (short)(((m6)var19).c - var32);
                        ((m6)var19).kN = (short)(((m6)var19).kN + var32);
                     }
                  }

                  ++var4;
                  if (!var1) {
                     var4 = 0;
                     if (var4 >= this.sp.size()) {
                        if (!e_.w) {
                           return;
                        }

                        var38 = this;
                        break label542;
                     }

                     var38 = this;
                     if (!var1) {
                        break label542;
                     }

                     var34 = this.sp.elementAt(var4);
                     break;
                  }
               }
            }

            while(true) {
               mg var20;
               --(var20 = (mg)var34).J;
               if (var20.J <= 0) {
                  this.sp.removeElement(var20);
               }

               ++var4;
               if (!var1) {
                  if (!e_.w) {
                     return;
                  }

                  var38 = this;
                  break;
               }

               if (var4 >= this.sp.size()) {
                  if (!e_.w) {
                     return;
                  }

                  var38 = this;
                  break;
               }

               var38 = this;
               if (!var1) {
                  break;
               }

               var34 = this.sp.elementAt(var4);
            }
         }

         if (var38.sP) {
            label221: {
               this.sG = new e_(this.sW);
               if (this.sG.N() != -1) {
                  this.sl = this.sG.K();
                  this.sO = this.sG.N();
                  this.so = false;
                  this.B();
                  if (var1) {
                     break label221;
                  }
               }

               this.y();
            }

            this.sP = false;
         }

      }
   }

   private boolean V() {
      for(int var1 = 0; var1 < 8; ++var1) {
         for(int var2 = 0; var2 < 8; ++var2) {
            for(int var3 = 0; var3 < this.s6.length; ++var3) {
               if (var1 + this.sw[var3][0] >= 0 && var1 + this.sw[var3][0] < 8 && var1 + this.sw[var3][1] >= 0 && var1 + this.sw[var3][1] < 8 && var2 + this.s6[var3][0] >= 0 && var2 + this.s6[var3][0] < 8 && var2 + this.s6[var3][1] >= 0 && var2 + this.s6[var3][1] < 8 && this.sW[var1][var2].C == this.sW[var1 + this.sw[var3][0]][var2 + this.s6[var3][0]].C && this.sW[var1][var2].C == this.sW[var1 + this.sw[var3][1]][var2 + this.s6[var3][1]].C) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private void o(int var1, int var2, int var3) {
      m6 var4;
      if (var3 != -1 && (var4 = _u.j(super.d)) != null) {
         int var5 = 0;
         int var6 = 0;
         switch (var3) {
            case 0:
               this.R(var1 + this.st, var2 + this.s_, 0);
               return;
            case 1:
               var5 = var4.H;
               var6 = var4.G - var4.p / 2;
               if (var4.kx > 0) {
                  if (var4.Y == GameMidlet.a.Y) {
                     var5 = this.sX - 20 - 7;
                  } else {
                     var5 = this.sz + 7 + 20;
                  }

                  var6 = var4.G - 22;
               }
               break;
            case 2:
               if (var4.Y == GameMidlet.a.Y) {
                  var5 = this.sX - 20 - this.si + var4.k9 * this.si / var4.j;
               } else {
                  var5 = this.sz + (this.si - var4.k9 * this.si / var4.j) + 20 - var4.k9 * this.si / var4.j;
               }

               var6 = var4.G - 2 - 10 * _9.j;
               break;
            case 3:
               if (var4.Y == GameMidlet.a.Y) {
                  var5 = this.sX - 20 - this.si + var4.c * this.si / var4.u;
               } else {
                  var5 = this.sz + (this.si - var4.c * this.si / var4.u) + 20 - var4.k9 * this.si / var4.j;
               }

               var6 = var4.G - 5 * _9.j;
               break;
            case 4:
               this.R(var1 + this.st, var2 + this.s_, 4);
               return;
            case 5:
               return;
         }

         mg var10;
         (var10 = new mg(var1 + this.st, var2 + this.s_)).J = 1;
         this.sK.addElement(var10);

         for(int var11 = 0; var11 < (var3 != 1 ? 3 : 1); ++var11) {
            mg var7;
            (var7 = new mg(var1 + this.st, var2 + this.s_)).u = (short)var3;
            var7.f = tn.W(3);
            int var8 = tn.q(var5 - var1, -(var6 - var2));
            var7.Y = var8;
            var7.b = (byte)tn.p(-1, 1);
            var7.v = tn.G(var7.Y + var7.b * 90);
            var8 = 10 * tn.L(var7.v) >> 10;
            int var9 = -(10 * tn.V(var7.v)) >> 10;
            var7.q = (short)var5;
            var7.X = (short)var6;
            var7.H += var8;
            var7.G += var9;
            var7.f = 0;
            var7.o = (byte)(tn.W(4) + 4);
            var7.p = (short)(10 + tn.W(5));
            this.sK.addElement(var7);
         }
      }

   }

   private void R(int var1, int var2, int var3) {
      if (var3 != -1) {
         mg var4;
         (var4 = new mg(var1, var2)).J = 1;
         this.sK.addElement(var4);

         for(int var7 = 0; var7 < 3; ++var7) {
            int var5 = tn.p(-1, 1);
            mg var6;
            (var6 = new mg(var1, var2)).Z = true;
            var6.f = tn.W(3);
            var6.Y = var5 * (tn.W(100) / 10);
            var6.v = -tn.W(100) / 10;
            var6.o = (byte)var3;
            var6.b = 1;
            var6.J = 0;
            this.sK.addElement(var6);
         }
      }

   }

   private boolean s(int var1) {
      if (this.sO != -1 && !this.so) {
         for(int var2 = 0; var2 < this.sc.length; ++var2) {
            if (var1 / 8 + this.su[var2][0] >= 0 && var1 / 8 + this.su[var2][0] < 8 && var1 / 8 + this.su[var2][1] >= 0 && var1 / 8 + this.su[var2][1] < 8 && var1 % 8 + this.sc[var2][0] >= 0 && var1 % 8 + this.sc[var2][0] < 8 && var1 % 8 + this.sc[var2][1] >= 0 && var1 % 8 + this.sc[var2][1] < 8 && this.sW[var1 / 8][var1 % 8].C == this.sW[var1 / 8 + this.su[var2][0]][var1 % 8 + this.sc[var2][0]].C && this.sW[var1 / 8][var1 % 8].C == this.sW[var1 / 8 + this.su[var2][1]][var1 % 8 + this.sc[var2][1]].C) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public final void l() {
      super.l();
      if (vo.r && vo.S(this.st, this.s_, this.sh << 3, this.sh << 3) && this.sO == -1) {
         vo.r = false;
         this.sj = true;
         int var1 = (vo.u - this.st) / this.sh;
         int var2 = (vo.D - this.s_) / this.sh;
         this.sl = (var2 << 3) + var1;
      }

      if (!this.sU && !this.so && super.g == this.s0 && super.g != _u.x && this.sj) {
         if (vo.W) {
            int var3 = vo.u();
            int var4 = vo.Z();
            if (var3 < -this.sh / 2) {
               if (this.sl % 8 < 7) {
                  this.sO = this.sl++;
                  this.sj = false;
                  this.B();
               }
            } else if (var3 > this.sh / 2) {
               if (this.sl % 8 > 0) {
                  this.sO = this.sl--;
                  this.sj = false;
                  this.B();
               }
            } else if (var4 < -this.sh / 2) {
               if (this.sl / 8 < 7) {
                  this.sO = this.sl;
                  this.sl += 8;
                  this.sj = false;
                  this.B();
               }
            } else if (var4 > this.sh / 2 && this.sl >= 8) {
               this.sO = this.sl;
               this.sl -= 8;
               this.sj = false;
               this.B();
            }
         }

         if (vo.G8) {
            vo.G8 = false;
            this.sj = false;
         }
      }

      if (_u.a && super.g != _u.x) {
         if (vo.g(2)) {
            if (!this.sU && !this.so) {
               if (this.sl >= 8) {
                  this.sl -= 8;
               }

               this.B();
               return;
            }
         } else if (vo.g(4)) {
            if (!this.sU && !this.so) {
               if (this.sl % 8 > 0) {
                  --this.sl;
               }

               this.B();
               return;
            }
         } else if (vo.g(6)) {
            if (!this.sU && !this.so) {
               if (this.sl % 8 < 7) {
                  ++this.sl;
               }

               this.B();
               return;
            }
         } else if (vo.g(8) && !this.sU && !this.so) {
            if (this.sl / 8 < 7) {
               this.sl += 8;
            }

            this.B();
         }
      }

   }

   private void B() {
      if (this.sO != -1 && !this.so) {
         super.g = _u.x;
         super.J = null;
         this.sU = true;
         this.sj = false;
         mg var1 = this.sW[this.sl / 8][this.sl % 8];
         mg var2 = this.sW[this.sO / 8][this.sO % 8];
         int var3 = var1.H;
         int var4 = var1.G;
         short var5 = var1.C;
         var1.H = var2.H;
         var1.G = var2.G;
         var1.C = var2.C;
         var2.H = var3;
         var2.G = var4;
         var2.C = var5;
         var2.b = 1;
         var1.b = 1;
      }

   }

   private void T() {
      boolean var1 = false;

      for(int var2 = 0; var2 < 64; ++var2) {
         if (this.sW[var2 / 8][var2 % 8].C != -2) {
            int var3 = 0;

            for(int var4 = var2 + 1; var4 % 8 < 8 && var4 < 64 && var4 / 8 == var2 / 8 && this.sW[var2 / 8][var2 % 8].C == this.sW[var4 / 8][var4 % 8].C; ++var4) {
               ++var3;
            }

            if (var3 > 1) {
               for(int var6 = var2; var6 < var2 + var3 + 1; ++var6) {
                  this.sW[var6 / 8][var6 % 8].j = true;
                  var1 = true;
               }
            }

            var3 = 0;

            for(int var7 = var2 + 8; var7 < 64 && var7 % 8 == var2 % 8 && this.sW[var2 / 8][var2 % 8].C == this.sW[var7 / 8][var7 % 8].C; var7 += 8) {
               ++var3;
            }

            if (var3 > 1) {
               for(int var8 = var2; var8 < var2 + (var3 + 1 << 3); var8 += 8) {
                  this.sW[var8 / 8][var8 % 8].j = true;
                  var1 = true;
               }
            }
         }
      }

      if (var1) {
         sx.D().r(this.sW);
      } else {
         if (this.sx) {
            this.sx = false;
            this.y();
         }

      }
   }

   private void H() {
      for(int var1 = 0; var1 < 8; ++var1) {
         for(int var2 = 7; var2 >= 0; --var2) {
            if (this.sW[((var2 << 3) + var1) / 8][((var2 << 3) + var1) % 8].C == -1) {
               int var3 = (var2 << 3) + var1;
               int var4 = 4;
               _d var5 = this;
               this.so = true;

               for(int var6 = var3; var6 / 8 > 0; var6 -= 8) {
                  var5.sW[var6 / 8][var6 % 8].C = var5.sW[(var6 - 8) / 8][(var6 - 8) % 8].C;
                  var5.sW[var6 / 8][var6 % 8].f = var6 / 8 * var5.sh;
                  if (!var5.sW[var6 / 8][var6 % 8].Z) {
                     var5.sW[var6 / 8][var6 % 8].v = -var4;
                     ++var4;
                     var5.sW[var6 / 8][var6 % 8].Z = true;
                  }

                  var5.sW[var6 / 8][var6 % 8].G = var5.sW[(var6 - 8) / 8][(var6 - 8) % 8].G;
               }

               var5.sW[0][var3 % 8].C = (short)c(7438, 4606295896068337567L);
               var5.sW[0][var3 % 8].f = 0;
               if (!var5.sW[0][var3 % 8].Z) {
                  var5.sW[0][var3 % 8].v = -var4;
                  var5.sW[0][var3 % 8].Z = true;
                  var5.sW[0][var3 % 8].G = 0;
               }

               mg var10000 = var5.sW[0][var3 % 8];
               var10000.G -= 24;
               ++var2;
            }
         }
      }

   }

   public final void y(Graphics var1) {
      this.v(var1);
      super.y(var1);
   }

   public final void v(Graphics var1) {
      super.v(var1);
      if (!_u.a) {
         this.R(var1);
      } else {
         vo.U(var1);
         Graphics var2 = var1;
         _d var3 = this;
         var1.translate(this.st, this.s_);
         if (k9.I((short)876).T != -1) {
            for(int var4 = 0; var4 < var3.sp.size(); ++var4) {
               mg var5 = (mg)var3.sp.elementAt(var4);
               int var6 = var4 * 17 - var3.sh / 2 + 8;
               if (var5.f != GameMidlet.a.Y) {
                  var6 = (var3.sh << 3) - var4 * 17 + var3.sh / 2 - 8;
               }

               int var7 = var5.C << 4;
               int var8 = (var3.sh << 3) + var3.sh;
               var2.drawRegion(k9.I((short)876).g, 0, var7, 16, 16, 0, var6, var8, 3);
               vo.p.R(var2, String.valueOf(var5.o), var6, (var3.sh << 3) + var3.sh - _9.N / 2, 2);
            }
         }

         var2.setClip(-var3.sh / 2, -var3.sh / 2, (var3.sh << 3) + var3.sh, (var3.sh << 3) + var3.sh);
         qs var10;
         if (var3.sl >= 0 && var3.sW[var3.sl / 8][var3.sl % 8] != null && (var3.d != GameMidlet.a.Y || vo.v % 10 != 5) && (var10 = k9.I((short)(vo.T > 250 ? 878 : 879))).T != -1) {
            var2.drawRegion(var10.g, 0, (var3.sO != -1 && vo.v % 6 < 3 ? 1 : 0) * var3.sh, var3.sh, var3.sh, 0, var3.sW[var3.sl / 8][var3.sl % 8].H, var3.sW[var3.sl / 8][var3.sl % 8].G, 0);
         }

         if ((var10 = k9.I((short)(vo.T > 250 ? 875 : 876))).T != -1) {
            for(int var12 = 0; var12 < 8; ++var12) {
               for(int var14 = 0; var14 < 8; ++var14) {
                  if (var3.sW[var12][var14] != null && var3.sW[var12][var14].C >= 0) {
                     var2.drawRegion(var10.g, 0, var3.sW[var12][var14].C * var3.sd, var3.sd, var3.sd, 0, var3.sW[var12][var14].H, var3.sW[var12][var14].G, 0);
                  }
               }
            }
         }

         vo.U(var1);
         if (vo.N > 160) {
            this.R(var1);
         }

         this.l(var1);
         vo.U(var1);
         String var13 = "";
         if (_u.W != 0L) {
            long var15 = (_u.r - _u.W) / d(1623, 1120618303150895962L);
            var13 = var13 + -var15;
         }

         if (!s2) {
            mr var10000 = vo.GA;
            StringBuffer var10002 = new StringBuffer();
            String[] var9 = db;
            var10000.R(var1, var10002.append(var9[3]).append(sE).append(var9[7]).append(s4).toString(), this.st + (this.sh << 3) / 2, this.s_ + (this.sh << 3) + vo.h.n() - 15, 2);
         } else {
            vo.GA.R(var1, db[8], this.st + (this.sh << 3) / 2, this.s_ + (this.sh << 3) + vo.h.n() - 15, 2);
         }

         vo.h.R(var1, var13, this.st + (this.sh << 3) / 2, this.s_ + (this.sh << 3) + vo.h.n() + 2, 2);
         this.S(var1);
         tr.S(var1);
      }
   }

   public final void B(Graphics var1) {
      var1.setClip(this.st - this.sh / 2, this.s_ - this.sh / 2, (this.sh << 3) + this.sh + 1, (this.sh << 3) + this.sh + 1);

      for(int var2 = 0; var2 < 10; ++var2) {
         for(int var3 = 0; var3 < 10; ++var3) {
            if (var3 % 2 == var2 % 2) {
               var1.setColor(c(1346, 2380277943858968518L));
            } else {
               var1.setColor(c(5985, 781656438650185195L));
            }

            var1.fillRect(this.st - this.sh + var2 * this.sh, this.s_ + var3 * this.sh - this.sh, this.sh, this.sh);
         }
      }

      var1.setColor(0);
      var1.drawRect(this.st - this.sh / 2, this.s_ - this.sh / 2, (this.sh << 3) + this.sh, (this.sh << 3) + this.sh);
      var1.drawRect(this.st - this.sh / 2 + 1, this.s_ - this.sh / 2 + 1, (this.sh << 3) + this.sh - 2, (this.sh << 3) + this.sh - 2);
   }

   private void l(Graphics var1) {
      int var2 = 0;
      int var3 = 0;

      for(int var4 = 0; var4 < 2; ++var4) {
         m6 var5 = (m6)_u.QS.elementAt(var4);
         qs var6;
         if (this.sH != -1 && var5.M == -1 && var5.w == 0 && (var6 = k9.I((short)(this.sb ? 882 : 881))).T != -1) {
            var1.drawRegion(var6.g, 0, 48 * _9.j * (vo.v % 6 < 3 ? 0 : 1), 48 * _9.j, 48 * _9.j, 0, var5.H, var5.G - var5.p / 2, 3);
         }

         int var7;
         int var8;
         int var9;
         int var10;
         int var11;
         int var12;
         byte var13;
         if (var5.Y == GameMidlet.a.Y) {
            var12 = this.sX - (10 + 10 * _9.j + this.si);
            var2 = 0;
            var10 = 0;
            var11 = 0;
            var3 = 0;
            var7 = -2;
            var13 = 1;
            var8 = this.si - 7;
            var9 = this.si - 16 * _9.j;
            if (vo.N > 160) {
               vo.p.R(var1, var5.R() + " " + cx.C(), var12 + this.si, var5.G, 1);
            }
         } else {
            var12 = this.sz + 10 + 10 * _9.j;
            var2 += this.si - var5.k9 * this.si / var5.j;
            var3 += this.si - var5.c * this.si / var5.u;
            var11 = this.si - (var5.k9 + var5.kR) * this.si / var5.j;
            var10 = this.si - (var5.c + var5.kN) * this.si / var5.u;
            var7 = this.si + 2;
            var8 = 8;
            var13 = 0;
            var9 = 16 * _9.j;
            if (vo.N > 160) {
               vo.p.R(var1, var5.R() + " " + cx.C(), var12, var5.G, 0);
            }
         }

         vo.p.R(var1, String.valueOf(var5.k9), var12 + var7, var5.G - (_9.N << 1) + 3 * _9.j - _9.N / 2, var13);
         vo.p.R(var1, String.valueOf(var5.c), var12 + var7, var5.G - _9.N + 3 * _9.j - _9.N / 2, var13);
         if (var5.kx > 0 && var5.ky <= 0 || var5.ky > 0 && vo.v % 6 < 3) {
            k9.J(var1, 880, var12 + var8, var5.G - _9.N * 3, 3);
            vo.p.R(var1, String.valueOf(var5.kx), var12 + var9, var5.G - _9.N * 3 - _9.N / 2, var13);
            if (var5.ky > 0) {
               --var5.ky;
            }
         }

         if (var5.kR != 0 && vo.v % 6 >= 3) {
            var1.setColor(c(19265, 8244316388944837063L));
         } else {
            var1.setColor(0);
         }

         var1.fillRect(var12, var5.G - (_9.N << 1), this.si, 6 * _9.j);
         var1.fillRect(var12, var5.G - _9.N, this.si, 6 * _9.j);
         if (var5.kR > 0) {
            var1.setColor(c(6038, 6495561085046662430L));
            var1.fillRect(var12 + var11, var5.G - 4 - 10 * _9.j, (var5.k9 + var5.kR) * this.si / var5.j, 6 * _9.j);
         }

         if (var5.kR != 0 && vo.v % 6 >= 3) {
            var1.setColor(c(29101, 6337313965882852138L));
         } else {
            var1.setColor(c(31949, 3563408282769837638L));
         }

         var1.fillRect(var12 + var2, var5.G - (_9.N << 1), var5.k9 * this.si / var5.j, 6 * _9.j);
         var1.setColor(c(20317, 538202720589118926L));
         var1.drawRect(var12, var5.G - (_9.N << 1), this.si, 6 * _9.j);
         var1.drawRect(var12, var5.G - _9.N, this.si, 6 * _9.j);
         if (var5.kN > 0) {
            var1.setColor(c(22533, 1979351098608675462L));
            var1.fillRect(var12 + var10, var5.G - _9.N + 1, (var5.c + var5.kN) * this.si / var5.u, 6 * _9.j - 1);
         }

         if ((var5.kN != 0 || var5.L) && vo.v % 6 >= 3) {
            var1.setColor(c(26320, 6201111335519441984L));
         } else {
            var1.setColor(c(27576, 3232869288328911160L));
         }

         var1.fillRect(var12 + var3, var5.G - _9.N + 1, var5.c * this.si / var5.u, 6 * _9.j - 1);
      }

   }

   private void S(Graphics var1) {
      for(int var2 = 0; var2 < this.sK.size(); ++var2) {
         mg var3;
         if ((var3 = (mg)this.sK.elementAt(var2)).J > 0) {
            k9.J(var1, 877, var3.H, var3.G, 3);
         } else if (var3.Z) {
            this.sr.H(var3.f / 5, var3.H, var3.G, 0, 3, var1);
         } else if (var3.o >= 0) {
            this.sr.H(var3.f / 2 + 1, var3.H, var3.G, 0, 3, var1);
         }
      }

   }

   public final void V(byte[] var1, ta[] var2, byte var3, Vector var4) {
      for(int var5 = 0; var5 < var1.length; ++var5) {
         this.sW[var1[var5] / 8][var1[var5] % 8].j = true;
         if (vo.m > 300) {
            boolean var6 = false;

            for(int var7 = 0; var7 < this.sp.size(); ++var7) {
               mg[] var8 = this.sW[var1[var5] / 8];
               mg var9;
               if ((var9 = (mg)this.sp.elementAt(var7)).C == var8[var1[var5] % 8].C) {
                  var9.J += 20;
                  var6 = true;
                  ++var9.o;
                  break;
               }
            }

            if (!var6) {
               mg var15;
               (var15 = new mg()).C = this.sW[var1[var5] / 8][var1[var5] % 8].C;
               var15.J = c(10539, 7929155002139745188L);
               var15.o = 1;
               var15.f = super.d;
               this.sp.addElement(var15);
            }
         }
      }

      _d var10 = this;

      for(int var11 = 0; var11 < 8; ++var11) {
         for(int var16 = 0; var16 < 8; ++var16) {
            if (var10.sW[var11][var16].j) {
               var10.sW[var11][var16].j = false;
               var10.o(var10.sW[var11][var16].H + 12, var10.sW[var11][var16].G + 12, var10.sW[var11][var16].C);
               var10.sW[var11][var16].C = -1;
            }
         }
      }

      var10.H();

      for(int var12 = 0; var12 < var2.length; ++var12) {
         int var17 = var2[var12].A;
         this.sW[var17 / 8][var17 % 8].C = var2[var12].k;
      }

      if (var3 > 1) {
         vo.V(db[4] + var3, vo.f, vo.V, 1, 20);
      }

      if (var4.size() > 0) {
         for(int var13 = 0; var13 < var4.size(); ++var13) {
            vo.V((String)var4.elementAt(var13), vo.f, vo.V + 40, 1, var13 * 30);
         }
      }

      for(int var14 = 0; var14 < 2; ++var14) {
         m6 var18;
         (var18 = (m6)_u.QS.elementAt(var14)).U(4);
         if (var18.Y != super.d && var18.kP > 0) {
            m6 var19;
            if ((var19 = _u.j(super.d)).M != -1) {
               var19.a(var18.H, var18.G);
            }

            var19.M = -1;
            if (var18.kx > 0) {
               var18.ky = (byte)c(10173, 8466012276668863792L);
            }
         }
      }

      vo.p();
   }

   public final void k(int var1, int var2, int var3) {
      if (!this.sv) {
         m6 var4;
         if ((var4 = _u.j(var1)) != null && var4.w == 4) {
            var4.w = 0;
         }

         if (var1 == GameMidlet.a.Y) {
            this.sx = true;
            this.T();
            this.ss = true;
            return;
         }

         super.g = _u.x;
         super.J = null;
         this.sO = var2;
         this.sl = var3;
         this.B();
         if (var1 == -1) {
            this.sU = false;
            this.sO = -1;
         }
      }

   }

   public final void D(int var1) {
      if (!this.sv) {
         this.sO = -1;
         _u.W = System.currentTimeMillis() + (long)(_u.QL * 1000);
         super.d = var1;
         this.ss = false;
         if (var1 == GameMidlet.a.Y) {
            if (!this.V()) {
               sx.D().E();
               return;
            }

            super.J = this.sC;
            super.g = this.s0;
            if (e_.w) {
               this.sG = new e_(this.sW);
               if (this.sG.N() != -1) {
                  this.sl = this.sG.K();
                  this.sO = this.sG.N();
                  this.so = false;
                  this.B();
                  return;
               }

               this.y();
               return;
            }
         } else {
            this.sx = false;
            super.g = null;
            super.J = null;
         }
      }

   }

   public final void X(int var1, byte[][] var2) {
      super.d = var1;
      if (var1 == GameMidlet.a.Y) {
         this.se = true;
      }

      this.W(var2);
   }

   public final void L() {
      super.L();
      _u.a = false;
      this.sv = false;
      dm.m().x();
      this.sJ = -1;

      for(int var1 = 0; var1 < _u.QS.size(); ++var1) {
         m6 var2;
         (var2 = (m6)_u.QS.elementAt(var1)).E();
         var2.U(4);
      }

   }

   public final void l(Vector var1) {
      dm var2 = dm.m();
      String var3 = "";
      dm var4 = var2;
      var2.A = var3;
      var2.S = vo.S.Q(var2.A) + 20 * _9.j;
      if (var2.S < 50 + 20 * _9.j) {
         var2.S = 50 + 20 * _9.j;
      }

      var2.L = var1;
      var2.d = var2.L.size() * _9.z + (_9.M << 1) + 10 + w1.o;
      var2.k = 0;

      for(int var5 = 0; var5 < var4.L.size(); ++var5) {
         var3 = (String)var4.L.elementAt(var5);
         if (vo.S.Q(var3) + 20 > var4.k) {
            var4.k = vo.S.Q(var3) + 20;
         }
      }

      if (var4.k < 176) {
         var4.k = c(13858, 7280246374234260660L);
      }

      if (vo.N >= 240 && var4.k < 240 * _9.j) {
         var4.k = 240 * _9.j;
      }

      var4.p = (vo.N - var4.k) / 2;
      var4.c = vo.m - vo.y - var4.d - 10;
      dm.m().g = new li(cx.Jr, -1, this);
      super.g = _u.O;
      super.J = null;
      super.d = -1;
      _u.a();
      super.X = null;
      this.sv = true;
      if (e_.w) {
         _6.H(2000);
         e_.O = 0L;
         this.L();
      }

   }

   public final void t(byte[][] var1) {
      for(int var2 = 7; var2 >= 0; --var2) {
         for(int var3 = 7; var3 >= 0; --var3) {
            this.sW[var2][var3].C = (short)var1[var2][var3];
         }
      }

   }

   static {
      String[] var21 = new String[9];
      int var19 = 0;
      String var18 = "`\u001d\r<\r\u00060{Pgp\u0002\u0016\u007fvj[P\u0001Ẇ27rđ}\u000eO0bh}3\u0002\u0006<7\u007fƢƲ\u0007\bqttớ3\u0002\u00822\u007f<z|Ỉ\u001bqĆƬựpIẰqtufjI\u00020g<:p\u0001ẸqĆỉ{3\u0004Ể%7wzẺ\u001cF}7~gg\u001d\u0000?7h`v\u0006O6vqw\u0005X*7k7\u0007P\u0006\u00023x<j\u000bQ\u0088\u0001qĆý2}\u000e\u000e(\u000eR\u001c\u001b>7w{~I\fǡƶru";
      int var20 = "`\u001d\r<\r\u00060{Pgp\u0002\u0016\u007fvj[P\u0001Ẇ27rđ}\u000eO0bh}3\u0002\u0006<7\u007fƢƲ\u0007\bqttớ3\u0002\u00822\u007f<z|Ỉ\u001bqĆƬựpIẰqtufjI\u00020g<:p\u0001ẸqĆỉ{3\u0004Ể%7wzẺ\u001cF}7~gg\u001d\u0000?7h`v\u0006O6vqw\u0005X*7k7\u0007P\u0006\u00023x<j\u000bQ\u0088\u0001qĆý2}\u000e\u000e(\u000eR\u001c\u001b>7w{~I\fǡƶru".length();
      char var17 = 2;
      int var25 = -1;

      label82:
      while(true) {
         byte var10000 = 29;
         ++var25;
         String var10001 = var18.substring(var25, var25 + var17);
         byte var10002 = -1;

         while(true) {
            label77: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               byte var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label77;
                  }

                  var67 = var49;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var76 = var67[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var76 = 14;
                        break;
                     case 1:
                        var76 = 116;
                        break;
                     case 2:
                        var76 = 114;
                        break;
                     case 3:
                        var76 = 76;
                        break;
                     case 4:
                        var76 = 10;
                        break;
                     case 5:
                        var76 = 1;
                        break;
                     default:
                        var76 = 15;
                  }

                  var67[var10006] = (char)(var76 ^ var10004 ^ var76);
                  ++var22;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var10004 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var10004 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var63 = new String(var43);
            switch (var10002) {
               case 0:
                  var21[var19++] = var63;
                  if ((var25 += var17) >= var20) {
                     db = var21;
                     long var8 = 460497470616797265L;
                     long[] var14 = new long[22];
                     int var11 = 0;
                     String var12 = "Ò_û'ÿ&¼ñê\u009en\u008a2tg(<ç¼\u009b<\rI\u0086T\u009bû\u0016\u009eªö\u0016ú9¾G.õg\u0088a7eôÊz\u001a\"W=\u0084\u001cÂ2øØ\u0099ë9\rRëb°»´/\u0088Æ\u0019\u008c\u0093Ð\u0000ÐÈhÅÎ\u0017í\u0083yb/ç/E é \u008ar\u0093ÜkwMô\"__ùºy\u001a1;»\u0099\u009bÝGÅC\u007f\u0091[$\u0007/\\\u0006äòå\u0015u\u000e\u0015Ë©ò¦'ø\bK: ¥\u001fÊ&v<\n³â;\u0095î\u00015\u001c¿Ô\u0095P0";
                     int var13 = "Ò_û'ÿ&¼ñê\u009en\u008a2tg(<ç¼\u009b<\rI\u0086T\u009bû\u0016\u009eªö\u0016ú9¾G.õg\u0088a7eôÊz\u001a\"W=\u0084\u001cÂ2øØ\u0099ë9\rRëb°»´/\u0088Æ\u0019\u008c\u0093Ð\u0000ÐÈhÅÎ\u0017í\u0083yb/ç/E é \u008ar\u0093ÜkwMô\"__ùºy\u001a1;»\u0099\u009bÝGÅC\u007f\u0091[$\u0007/\\\u0006äòå\u0015u\u000e\u0015Ë©ò¦'ø\bK: ¥\u001fÊ&v<\n³â;\u0095î\u00015\u001c¿Ô\u0095P0".length();
                     int var10 = 0;

                     label53:
                     while(true) {
                        int var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10).getBytes("ISO-8859-1");
                        long[] var27 = var14;
                        var34 = var11++;
                        long var46 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                        byte var54 = -1;

                        while(true) {
                           long var65 = var46 ^ var8;
                           switch (var54) {
                              case 0:
                                 var27[var34] = var65;
                                 if (var10 >= var13) {
                                    ib = var14;
                                    jb = new Integer[22];
                                    long var0 = 6160358336921205274L;
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "ZðÁ,iQÊ¨\u0012à\u0088ÅoÙür";
                                    int var5 = "ZðÁ,iQÊ¨\u0012à\u0088ÅoÙür".length();
                                    int var2 = 0;

                                    do {
                                       var34 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                                       var34 = var3++;
                                       var65 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                                       var54 = -1;
                                       var6[var34] = var65;
                                    } while(var2 < var5);

                                    lb = var6;
                                    mb = new Long[2];
                                    s1 = 0;
                                    return;
                                 }
                                 break;
                              default:
                                 var27[var34] = var65;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var12 = "ÜT\u009e¯9\u009b\u0084Uf>%º\u009b`\u008cô";
                                 var13 = "ÜT\u009e¯9\u009b\u0084Uf>%º\u009b`\u008cô".length();
                                 var10 = 0;
                           }

                           var34 = var10;
                           var10 += 8;
                           var15 = var12.substring(var34, var10).getBytes("ISO-8859-1");
                           var27 = var14;
                           var34 = var11++;
                           var46 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                           var54 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var63;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label82;
                  }

                  var18 = "Y.%u54BY\f+ƳƤU\u001aVũ\u009a#Ĕẜ\u0004";
                  var20 = "Y.%u54BY\f+ƳƤU\u001aVũ\u009a#Ĕẜ\u0004".length();
                  var17 = '\b';
                  var25 = -1;
            }

            var10000 = 119;
            ++var25;
            var10001 = var18.substring(var25, var25 + var17);
            var10002 = 0;
         }
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12930;
      if (jb[var3] == null) {
         jb[var3] = new Integer((int)(ib[var3] ^ var1));
      }

      return jb[var3];
   }

   private static long d(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 13581) & 32767;
      if (mb[var3] == null) {
         mb[var3] = new Long(lb[var3] ^ var1);
      }

      return mb[var3];
   }
}
