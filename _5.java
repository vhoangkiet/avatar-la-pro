import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _5 extends _u {
   public static _5 Nz;
   private final Vector Nu;
   private final Vector NX;
   private final Vector N1;
   private final Vector N4;
   private final Vector N_;
   final li No;
   private final li Ny;
   private int Nq;
   private int NZ;
   private byte N0;
   private byte Nk;
   private byte N9;
   byte Nb;
   byte Ns;
   byte N5;
   private byte NH;
   public static int Nh;
   public static int Nj;
   final boolean[] NW;
   public final byte[][] NR;
   byte[] NF;
   public byte N6;
   private byte ND;
   byte NJ;
   boolean Na;
   boolean Nv;
   boolean NE;
   private boolean Ni;
   public boolean Nm;
   private int[] NN;
   private Image N2;
   private static int Nn;
   private static int NY;
   private static ta[] NL;
   final Vector Nd;
   private final li Nr;
   private static final String[] db;
   private static final long[] ib;
   private static final Integer[] jb;
   private static final long lb;

   public final void P() {
      this.K();
      super.P();
   }

   private void y() {
      for(int var1 = 0; var1 < this.NF.length; ++var1) {
         this.NF[var1] = -1;
      }

      for(int var3 = 0; var3 < this.NW.length; ++var3) {
         this.NW[var3] = false;
      }

      for(int var4 = 0; var4 < this.NR.length; ++var4) {
         for(int var2 = 0; var2 < this.NR[var4].length; ++var2) {
            this.NR[var4][var2] = 0;
         }
      }

   }

   public _5() {
      // $FF: Couldn't be decompiled
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 7:
            s();
            break;
         case 8:
            this.L();
            this.Nd.removeAllElements();
            _u.Qh = false;
            _u.a = false;
            _u.Q3 = false;
            super.f = -1;
            this.NN = null;
            this.Nu.removeAllElements();
            this.NX.removeAllElements();
            this.N0 = -1;
            this.Nk = -1;
            break;
         case 9:
            if (!this.Na) {
               if (!this.NW[_u.Q(GameMidlet.a.Y)]) {
                  this.NJ = 1;
                  this.e();
               }
            } else if (this.N0 != -1) {
               this.N0 = -1;
               super.g.R = db[0];
               super.J = this.No;
            }
      }

      super.K(var1, var2);
   }

   public final void K() {
      super.K();
      if (vo.N > 150) {
         NL = new ta[]{new ta(20 * _9.j, 50 + 30 * _9.j, 6), new ta(20 * _9.j, vo.V + 60, 6), new ta(vo.f, vo.T - vo.y - 10, 33), new ta(vo.N - 14 * _9.j, vo.V + 60, 10), new ta(vo.N - 14 * _9.j, 50 + 30 * _9.j, 10)};
      } else {
         NL = new ta[]{new ta(20, 13, 6), new ta(20, vo.V - 5, 6), new ta(vo.f, vo.T - vo.y - 10, 33), new ta(vo.N - 14, vo.V - 5, 10), new ta(vo.N - 14, 13, 10)};
      }
   }

   private void t() {
      this.N0 = -1;
      this.Nk = -1;
      this.Nb = 0;
      this.Ns = 0;
      this.N5 = 0;
      this.Na = false;
      this.Nv = false;
      this.NE = false;
      this.ND = 0;
      this.Nm = false;
      this.Nu.removeAllElements();
      this.NX.removeAllElements();
      this.N4.removeAllElements();
      this.NH = 0;
      this.Ni = false;
      _u.a = false;
      super.f = -1;
      this.NJ = 0;
      _u.Q3 = false;
      this.y();

      for(int var1 = 0; var1 < this.N_.size(); ++var1) {
         ((vj)this.N_.elementAt(var1)).i = 0;
      }

   }

   private void v() {
      this.N_.removeAllElements();
      this.Nq = vo.N / 2 - Nn - Nn / 2 - 10;
      this.NZ = vo.m / 2 - NY - 12;

      for(int var1 = 0; var1 < 6; ++var1) {
         vj var2;
         (var2 = new vj()).C = var1;
         var2.O = this.Nq + var1 % 3 * (Nn + 10);
         var2.l = this.NZ + var1 / 3 * (NY + 8);
         this.N_.addElement(var2);
      }

   }

   void c() {
      if (this.N4.size() <= 0) {
         if (vo.N > 200) {
            int var3 = vo.N / 2 - 64 * _9.j;

            for(int var4 = 0; var4 < 3; ++var4) {
               this.j(var3 + (var4 << 6) * _9.j, 10, var4, var4);
            }

            return;
         }

         int var1 = vo.N / 2 - 49;

         for(int var2 = 0; var2 < 3; ++var2) {
            this.j(var1 + var2 * 49, 0, var2, var2);
         }
      }

   }

   private void D() {
      if (!this.Nv) {
         _u.b();
         this.Nm = true;
         sx.D().n(this.N0, this.Nk);
         _u.Q3 = true;
         super.f = -1;
      }

   }

   private static void s() {
      _u.b();
      _u.Q3 = true;
      sx var0 = sx.D();

      try {
         var0.s((byte)49);
      } catch (Exception var1) {
      }

      var0.U();
   }

   private void G() {
      ++((vj)this.N_.elementAt(this.N9)).i;
      _5 var1 = this;

      for(int var2 = 0; var2 < 6; ++var2) {
         vj var3 = (vj)var1.N_.elementAt(var2);
         int var4 = w(var1.N1, _u.Q(GameMidlet.a.Y));
         int var5 = var3.O + Nn / 2;
         int var6 = var3.l + NY / 2;
         int var8 = var3.i;
         int var7 = o(var4);
         v2 var9 = new v2(var5, var6, var8, var7);
         var1.Nu.addElement(var9);
      }

   }

   void T() {
      for(int var1 = 0; var1 < 6; ++var1) {
         vj var2 = (vj)this.N_.elementAt(var1);
         int var3 = w(this.N1, this.N5);
         this.s(var2.O, var2.l, var2.O, var2.l, this.NR[this.N5][var1], o(var3), var1, var1);
      }

   }

   private void Q(Graphics var1) {
      if (this.N4.size() > 0) {
         for(int var2 = 0; var2 < this.N4.size(); ++var2) {
            ((ch)this.N4.elementAt(var2)).J(var1);
         }
      }

   }

   private static int o(int var0) {
      switch (var0) {
         case 0:
            return 3;
         case 1:
            return 0;
         case 2:
            return 1;
         case 3:
            return 2;
         default:
            return -1;
      }
   }

   private void j(int var1, int var2, int var3, int var4) {
      ch var5 = new ch(var1, var2, var3, var4, false);
      this.N4.addElement(var5);
   }

   private void s(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      lm var9 = new lm(var1, var2, var3, var4, var5, var6, var7, false);
      this.NX.addElement(var9);
   }

   public final void y(Graphics var1) {
      this.v(var1);
      vo.U(var1);
      Graphics var2 = var1;
      _5 var3 = this;

      for(int var4 = 0; var4 < var3.Nd.size(); ++var4) {
         mg var5;
         if ((var5 = (mg)var3.Nd.elementAt(var4)).o >= 0) {
            vo.h.R(var2, "+" + var5.u, var5.H, var5.G, 2);
         }
      }

      super.y(var1);
   }

   public final void v(Graphics var1) {
      boolean var2;
      label258: {
         var2 = _j.c();
         super.v(var1);
         if (_u.a || _u.Q3) {
            vo.U(var1);
            Graphics var3 = var1;
            _5 var4 = this;
            if (this.N_.size() > 0) {
               if (this.N0 != -1) {
                  var1.setColor(c(7440, 1626398522276887050L));
                  if (vo.v % 20 > 10) {
                     var1.fillRect(this.Nq + this.N0 % 3 * (Nn + 10), this.NZ + this.N0 / 3 * (NY + 8), Nn, NY);
                  }
               }

               if (this.Nk != -1) {
                  var1.setColor(c(1793, 9214355789522804758L));
                  if (vo.v % 20 > 10) {
                     var1.fillRect(this.Nq + this.Nk % 3 * (Nn + 10), this.NZ + this.Nk / 3 * (NY + 8), Nn, NY);
                  }
               }

               int var5 = 0;

               while(var5 < var4.N_.size()) {
                  vj var6 = (vj)var4.N_.elementAt(var5);
                  if (!var2) {
                     break label258;
                  }

                  if (k9.I((short)(vo.N > 200 ? 872 : 873)).T != -1) {
                     int var7 = var6.C * NY;
                     int var8 = var4.Nq + var5 % 3 * (Nn + 10);
                     int var9 = var4.NZ + var5 / 3 * (NY + 8);
                     var3.drawRegion(k9.I((short)(vo.N > 200 ? 872 : 873)).g, 0, var7, Nn, NY, 0, var8, var9, 0);
                  }

                  ++var5;
                  if (!var2) {
                     break;
                  }
               }
            }
         }

         this.R(var1);
      }

      if (_u.a || _u.Q3) {
         vo.U(var1);
         Graphics var10 = var1;
         _5 var13 = this;
         int var14 = 0;

         _5 var27;
         label233: {
            while(true) {
               if (var14 < _u.QS.size()) {
                  var10000 = (m6)_u.QS.elementAt(var14);
                  if (!var2) {
                     break;
                  }

                  m6 var17 = var10000;
                  if (var10000.Y == _u.Qp || var17.Y != -1) {
                     if (var13.f != var17.Y || vo.v % 10 >= 5) {
                        vo.p.R(var10, var17.R() + cx.C(), var17.H, var17.G + 5, 2);
                     }

                     int var22;
                     if ((var22 = w(var13.N1, _u.Q(var17.Y))) != -1 && k9.I((short)871).T != -1) {
                        var10.drawRegion(k9.I((short)871).g, 0, o(var22) * 12, 12, 12, 0, var17.H, var17.G + 5 + _9.N, 17);
                     }
                  }

                  ++var14;
                  if (var2) {
                     continue;
                  }
               }

               if (_u.a || _u.Q3) {
                  if ((var14 = (int)((long)_u.QL - _u.W)) > 0 && !_u.Qh && this.N4.size() <= 0) {
                     vo.h.R(var1, String.valueOf(var14), vo.f, 10, 2);
                  }

                  if (this.NE) {
                     label181: {
                        if (this.ND < 100) {
                           ++this.ND;
                           if (var2) {
                              break label181;
                           }
                        }

                        this.ND = (byte)c(15279, 1674983180415409335L);
                     }

                     if (this.ND < 50) {
                        vo.GA.R(var1, db[3], vo.f, this.NZ - 40, 2);
                     }
                  }
               }

               label172: {
                  int var10001;
                  label238: {
                     if (this.Nu.size() > 0) {
                        var14 = 0;

                        while(var14 < this.Nu.size()) {
                           var26 = this.Nu;
                           var10001 = var14;
                           if (!var2) {
                              break label238;
                           }

                           v2 var18;
                           qs var19;
                           if ((var18 = (v2)var26.elementAt(var14)).K > 0 && (var19 = k9.I((short)(vo.N > 200 ? 870 : 871))).T != -1) {
                              var1.drawRegion(var19.g, 0, var18.t * Nj, Nh, Nj, 0, var18.N, var18.F, 3);
                              mr var20 = vo.h;
                              if (vo.N <= 200) {
                                 var20 = vo.p;
                              }

                              if (vo.O > 0) {
                                 var20 = vo.S;
                              }

                              var20.R(var1, String.valueOf(var18.K), var18.N, var18.F - _9.U / 2, 2);
                           }

                           ++var14;
                           if (!var2) {
                              break;
                           }
                        }
                     }

                     if (this.NX.size() <= 0) {
                        break label172;
                     }

                     var14 = 0;
                     if (var14 >= this.NX.size()) {
                        break label172;
                     }

                     var27 = this;
                     if (!var2) {
                        break label233;
                     }

                     var26 = this.NX;
                     var10001 = var14;
                  }

                  while(true) {
                     lm var21;
                     if ((var21 = (lm)var26.elementAt(var10001)).m > 0 && !var21.A) {
                        mr var23 = vo.h;
                        if (vo.N <= 200) {
                           var23 = vo.p;
                        }

                        if (vo.O > 0) {
                           var23 = vo.S;
                        }

                        int var24 = var21.D + Nn / 4 + var21.Z % 2 * Nn / 2;
                        int var25 = var21.R + NY / 4 + var21.Z / 2 * NY / 2;
                        if (k9.I((short)(vo.N > 200 ? 870 : 871)).T != -1) {
                           int var12 = var21.Z * Nj;
                           var1.drawRegion(k9.I((short)(vo.N > 200 ? 870 : 871)).g, 0, var12, Nh, Nj, 0, var24, var25, 3);
                        }

                        var23.R(var1, String.valueOf(var21.m), var24, var25 - var23.n() / 2, 2);
                     }

                     ++var14;
                     if (!var2 || var14 >= this.NX.size()) {
                        break;
                     }

                     var27 = this;
                     if (!var2) {
                        break label233;
                     }

                     var26 = this.NX;
                     var10001 = var14;
                  }
               }

               var10000 = GameMidlet.a;
               break;
            }

            if (var10000.Y != _u.Qp && _u.a && this.N4.size() == 0) {
               var1.drawImage(this.N2, this.Nq + Nn / 2 + this.N9 % 3 * (Nn + 10), this.NZ + NY / 2 + this.N9 / 3 * (NY + 8) + vo.v % 4 + 5, 3);
            }

            var27 = this;
         }

         var27.Q(var1);
      }

   }

   private void e() {
      _u.b();
      this.Nm = true;
      sx.D().k(this.N_);
      this.Nu.removeAllElements();
   }

   public final void l() {
      super.l();
      if (!this.NW[_u.Q(GameMidlet.a.Y)] && GameMidlet.a.Y != _u.Qp) {
         _5 var1 = this;
         if (!this.Nm && _u.a && !_u.Qh && this.N_.size() > 0 && vo.r) {
            vo.r = false;

            for(int var2 = 0; var2 < var1.N_.size(); ++var2) {
               vj var3 = (vj)var1.N_.elementAt(var2);
               if (vo.u >= var3.O && vo.u <= var3.O + Nn && vo.D >= var3.l && vo.D <= var3.l + NY) {
                  var1.N9 = (byte)var2;
                  if (!var1.Na) {
                     if (!var1.NW[_u.Q(GameMidlet.a.Y)]) {
                        if (var1.NH < 6) {
                           var1.G();
                        }

                        ++var1.NH;
                     }
                  } else if (var1.Nk == -1) {
                     if (var1.N0 == -1) {
                        var1.N0 = var1.N9;
                        var1.g.R = db[1];
                        var1.A();
                     } else {
                        var1.Nk = var1.N9;
                        var1.D();
                     }
                  }
                  break;
               }
            }
         }

         if (vo.g(6)) {
            ++this.N9;
            if (this.N9 > 5) {
               this.N9 = 0;
            }

            return;
         }

         if (vo.g(4)) {
            --this.N9;
            if (this.N9 < 0) {
               this.N9 = (byte)c(3291, 7859158162022476745L);
            }

            return;
         }

         if (vo.g(8)) {
            if (this.N9 / 3 <= 0) {
               this.N9 = (byte)(this.N9 + 3);
               return;
            }
         } else if (vo.g(2) && this.N9 > 2) {
            this.N9 = (byte)(this.N9 - 3);
         }
      }

   }

   public final void w() {
      super.w();
      if (!_u.a && !_u.Q3) {
         this.t();
      }

   }

   public final void i() {
      super.i();
      if (!_u.a && !_u.Q3) {
         this.f();
      } else {
         _u.W = (long)((int)(System.currentTimeMillis() / lb - _u.r));
         if (_u.a && !_u.Qh && !_u.Q3 && (long)_u.QL - _u.W < 0L) {
            this.Nm = true;
            if (GameMidlet.a.Y != _u.Qp) {
               if (this.NJ == 0) {
                  this.NJ = 1;
                  this.e();
               }

               if (this.NJ == 2) {
                  this.NJ = (byte)c(12651, 2466697648352859760L);
                  s();
               }
            }
         }

         _5 var1 = this;
         if (this.NX.size() > 0 && this.N_.size() > 0) {
            for(int var2 = 0; var2 < var1.NX.size(); ++var2) {
               lm var3;
               lm var4;
               if ((var4 = var3 = (lm)var1.NX.elementAt(var2)).D != var4.W) {
                  if (var4.W - var4.D >> 1 == 0) {
                     var4.D = var4.W;
                  } else {
                     var4.D += var4.W - var4.D >> 1;
                  }
               }

               if (var4.R != var4.T) {
                  if (var4.T - var4.R >> 1 == 0) {
                     var4.R = var4.T;
                  } else {
                     var4.R += var4.T - var4.R >> 1;
                  }
               }

               if (var4.M && var4.D == var4.W && var4.R == var4.T) {
                  var4.A = true;
               }

               if (var3.A) {
                  var1.NX.removeElement(var3);
                  if (var1.Nv) {
                     vj var5 = (vj)var1.N_.elementAt(var1.Ns);
                     int var9 = w(var1.N1, var1.N5);
                     var1.s(var5.O, var5.l, var5.O, var5.l, var1.NR[var1.N5][var1.Ns], o(var9), var1.Ns, var1.Ns);
                     var1.Nv = false;
                  }
               }
            }

            vj var6 = (vj)var1.N_.elementAt(var1.Ns);
            if (var1.Nv) {
               for(int var10 = 0; var10 < var1.NX.size(); ++var10) {
                  lm var13;
                  if ((var13 = (lm)var1.NX.elementAt(var10)).V == var1.Nb) {
                     var13.W = var6.O;
                     var13.T = var6.l;
                     var13.M = true;
                  }
               }
            }
         }

         if (this.N4.size() > 0) {
            for(int var7 = 0; var7 < this.N4.size(); ++var7) {
               ch var11;
               (var11 = (ch)this.N4.elementAt(var7)).q();
               if (this.Ni) {
                  var11.P = this.NF[var7];
                  var11.x = true;
               }
            }
         }

         for(int var8 = 0; var8 < this.Nd.size(); ++var8) {
            mg var12;
            int var14;
            if (tn.h((var14 = tn.q((var12 = (mg)this.Nd.elementAt(var8)).q - var12.H, -(var12.X - var12.G))) - var12.v) > 10) {
               var12.v -= var12.p * var12.b;
               var12.v = tn.G(var12.v);
            } else {
               var12.v = var14;
               var12.o = (byte)(var12.o + 2);
            }

            if (var12.f >= 4) {
               var12.f = 0;
            }

            ++var12.f;
            var14 = var12.o * tn.L(var12.v) >> 10;
            int var16 = -(var12.o * tn.V(var12.v)) >> 10;
            if (tn.W(var12.H, var12.G, var12.q, var12.X) >= var12.o) {
               var12.H += var14;
               var12.G += var16;
            } else {
               this.Nd.removeElement(var12);
            }
         }

      }
   }

   public final void B(int[] var1) {
      this.NN = var1;
      this.Ni = true;
      _u.Qh = true;
      super.J = null;
      this.NE = false;
      this.ND = 0;
      super.g = this.Ny;
      _5 var4 = this;

      for(byte var2 = 0; var2 < 5; ++var2) {
         m6 var3;
         if ((var3 = (m6)_u.QS.elementAt(var2)).Y != -1) {
            _u.p(var3.Y, String.valueOf(var4.NN[var2]));
            var3.L(var3.R() + var4.NN[var2]);
         }
      }

   }

   public final void m() {
      _u.a = false;
      _u.Q3 = true;
      this.N1.removeAllElements();
      this.O();

      for(int var1 = 0; var1 < _u.QS.size(); ++var1) {
         if (((m6)_u.QS.elementAt(var1)).Y != _u.Qp) {
            this.N1.addElement(String.valueOf(var1));
         }
      }

      this.T();
      super.g = _u.x;
   }

   public final void U() {
      if (!this.Na) {
         if (!this.NW[_u.Q(GameMidlet.a.Y)]) {
            if (this.NH < 6) {
               this.G();
            }

            ++this.NH;
            return;
         }
      } else if (this.Nk == -1) {
         if (this.N0 == -1) {
            this.N0 = this.N9;
            super.g.R = db[4];
            this.A();
            return;
         }

         this.Nk = this.N9;
         this.D();
      }

   }

   public final void o() {
      super.g = _u.QP;
      super.J = this.Nr;
      String[] var1 = db;
      super.g.R = var1[6];
      super.J.R = var1[7];
   }

   private void A() {
      super.J = this.Nr;
      super.J.R = db[5];
   }

   private static int w(Vector var0, int var1) {
      for(int var2 = 0; var2 < var0.size(); ++var2) {
         if (((String)var0.elementAt(var2)).equals(String.valueOf(var1))) {
            return var2;
         }
      }

      return -1;
   }

   public final void p() {
      super.p();
      this.N1.removeAllElements();

      for(int var1 = 0; var1 < _u.QS.size(); ++var1) {
         if (((m6)_u.QS.elementAt(var1)).Y != _u.Qp) {
            this.N1.addElement(String.valueOf(var1));
         }
      }

   }

   public final void c(byte var1) {
      super.C();
      vo.p();
      this.t();
      _u.a();
      this.N1.removeAllElements();
      this.O();

      for(int var2 = 0; var2 < _u.QS.size(); ++var2) {
         if (((m6)_u.QS.elementAt(var2)).Y != _u.Qp) {
            this.N1.addElement(String.valueOf(var2));
         }
      }

      if (GameMidlet.a.Y != _u.Qp) {
         this.o();
      } else {
         super.g = null;
         super.J = null;
      }

      _u.Qh = false;
      _u.a = true;
      _u.QL = var1;
      _u.r = (long)vo.I();
   }

   public final void O() {
      for(int var1 = 0; var1 < _u.q; ++var1) {
         m6 var2;
         if ((var2 = (m6)_u.QS.elementAt(var1)).Y != -1) {
            var2.k0 = 0;
            var2.B((byte)0);
            var2.H(var2.w);
            var2.f(NL[_u.I[var1]].e, NL[_u.I[var1]].X);
            if (_u.I[var1] != 2 && _u.I[var1] != 3 && _u.I[var1] != 4) {
               var2.r = var2.T = 0;
            } else {
               var2.r = var2.T = 2;
            }
         }
      }

   }

   private static IOException a(IOException var0) {
      return var0;
   }

   static {
      String[] var15 = new String[8];
      int var13 = 0;
      String var12 = "_\u0011ẋ\u0014\u0002HỚ\b3\u0016(U\n5Hr\n^Ỗ2ZūẼR<\rụ\u0002HỚ\b_\u0011ẋ\u0014ZwẆu";
      int var14 = "_\u0011ẋ\u0014\u0002HỚ\b3\u0016(U\n5Hr\n^Ỗ2ZūẼR<\rụ\u0002HỚ\b_\u0011ẋ\u0014ZwẆu".length();
      char var11 = 4;
      int var19 = -1;

      label73:
      while(true) {
         byte var10000 = 88;
         ++var19;
         String var10001 = var12.substring(var19, var19 + var11);
         byte var10002 = -1;

         while(true) {
            label68: {
               char[] var43 = var10001.toCharArray();
               int var10004 = var43.length;
               int var16 = 0;
               byte var46 = var10000;
               var36 = var43;
               int var26 = var10004;
               char[] var59;
               int var10006;
               if (var10004 <= 1) {
                  var59 = var43;
                  var10004 = var10000;
                  var10006 = var16;
               } else {
                  var46 = var10000;
                  var26 = var10004;
                  if (var10004 <= var16) {
                     break label68;
                  }

                  var59 = var43;
                  var10004 = var10000;
                  var10006 = var16;
               }

               while(true) {
                  int var68 = var59[var10006];
                  switch (var16 % 7) {
                     case 0:
                        var68 = 68;
                        break;
                     case 1:
                        var68 = 33;
                        break;
                     case 2:
                        var68 = 30;
                        break;
                     case 3:
                        var68 = 34;
                        break;
                     case 4:
                        var68 = 34;
                        break;
                     case 5:
                        var68 = 67;
                        break;
                     default:
                        var68 = 127;
                  }

                  var59[var10006] = (char)(var68 ^ var10004 ^ var68);
                  ++var16;
                  if (var46 == 0) {
                     var10006 = var46;
                     var59 = var36;
                     var10004 = var46;
                  } else {
                     if (var26 <= var16) {
                        break;
                     }

                     var59 = var36;
                     var10004 = var46;
                     var10006 = var16;
                  }
               }
            }

            String var56 = new String(var36);
            switch (var10002) {
               case 0:
                  var15[var13++] = var56;
                  if ((var19 += var11) >= var14) {
                     db = var15;
                     long var2 = 3402803265036424992L;
                     long[] var8 = new long[15];
                     int var5 = 0;
                     String var6 = "¾\u0003\u009b§\u008d#ÛæB\u0013Ç¨>@Lþ+óúÊ\u0093òì\u009f\u00074N$\u001dÿ<ì\u0005\u008d¯i@ÎÒ\u008f«JªfÀ[ ¦ÆÍJ|9\u008bÎ\u0082\u0081\bàó\u0004¸6\u0011\u008d/1\u0087ðø\u001c{ùR9rlc\u000bó5Jµ\u001cGT\u0001SZ®®µª~RÕ3t\u0007åÇN¦0";
                     int var7 = "¾\u0003\u009b§\u008d#ÛæB\u0013Ç¨>@Lþ+óúÊ\u0093òì\u009f\u00074N$\u001dÿ<ì\u0005\u008d¯i@ÎÒ\u008f«JªfÀ[ ¦ÆÍJ|9\u008bÎ\u0082\u0081\bàó\u0004¸6\u0011\u008d/1\u0087ðø\u001c{ùR9rlc\u000bó5Jµ\u001cGT\u0001SZ®®µª~RÕ3t\u0007åÇN¦0".length();
                     int var4 = 0;

                     label44:
                     while(true) {
                        int var28 = var4;
                        var4 += 8;
                        byte[] var9 = var6.substring(var28, var4).getBytes("ISO-8859-1");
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
                                    ib = var8;
                                    jb = new Integer[15];
                                    long var0 = 8186093894543932192L;
                                    var39 = 8186093894543931592L ^ var0;
                                    var28 = -1;
                                    lb = var39;
                                    return;
                                 }
                                 break;
                              default:
                                 var21[var28] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "XÄ^Þ\r!\u001a(\u0003BÊ\u00968,ÐÊ";
                                 var7 = "XÄ^Þ\r!\u001a(\u0003BÊ\u00968,ÐÊ".length();
                                 var4 = 0;
                           }

                           var28 = var4;
                           var4 += 8;
                           var9 = var6.substring(var28, var4).getBytes("ISO-8859-1");
                           var21 = var8;
                           var28 = var5++;
                           var39 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
                           var48 = 0;
                        }
                     }
                  }

                  var11 = var12.charAt(var19);
                  break;
               default:
                  var15[var13++] = var56;
                  if ((var19 += var11) < var14) {
                     var11 = var12.charAt(var19);
                     continue label73;
                  }

                  var12 = "ųằM\u0004;iWb";
                  var14 = "ųằM\u0004;iWb".length();
                  var11 = 3;
                  var19 = -1;
            }

            var10000 = 39;
            ++var19;
            var10001 = var12.substring(var19, var19 + var11);
            var10002 = 0;
         }
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10001;
      if (jb[var3] == null) {
         jb[var3] = new Integer((int)(ib[var3] ^ var1));
      }

      return jb[var3];
   }
}
