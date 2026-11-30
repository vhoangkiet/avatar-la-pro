import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class _3 extends _u {
   public static _3 RL;
   private Vector Re;
   private byte[] R4;
   private byte RF;
   private Vector Ro;
   private byte[] RP;
   private byte RS;
   private Vector Rz;
   private final li RX;
   private final li RM;
   private boolean R8 = false;
   private static int R_;
   private static int RI;
   private int Rt = -1;
   private int RR;
   private int Rx;
   private boolean Rj = false;
   private boolean RK = false;
   private int Rb = 0;
   private boolean RQ = false;
   public boolean Rp = true;
   private static final String[] db;
   private static final long[] ib;
   private static final Integer[] jb;
   private static final long lb;

   public static _3 f() {
      return RL == null ? (RL = new _3()) : RL;
   }

   public final void E() {
      this.Re = new Vector();
      this.RF = -1;
      this.R4 = new byte[0];
      super.S = -1;
      this.RP = new byte[0];
      this.RS = -1;
      super.f = -1;
      this.Ro = new Vector();
      super.E();
   }

   private static void f(Vector var0) {
      int var1 = var0.size();

      for(int var2 = 0; var2 < var1 - 1; ++var2) {
         for(int var3 = var2 + 1; var3 < var1; ++var3) {
            di var4 = (di)var0.elementAt(var2);
            di var5 = (di)var0.elementAt(var3);
            if (var4.D > var5.D) {
               Object var6 = var0.elementAt(var3);
               var0.setElementAt(var0.elementAt(var2), var3);
               var0.setElementAt(var6, var2);
            }
         }
      }

   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 20:
            this.Rt = -1;
            break;
         case 21:
            vo.F(cx.db, 70);
            break;
         case 70:
            super.f = -1;
            this.RQ = false;
            sx.D().c();
            vo.p();
      }

      super.K(var1, var2);
   }

   public _3() {
      this.RM = new li(cx.GP, 20);
      this.RX = new li(cx.JT, 21);
      this.o();
   }

   private void o() {
      this.Rx = vo.m - vo.y;
      if (vo.N < 150) {
         R_ = c(24970, 8537760581751947054L);
         RI = c(28460, 1796429669659718022L);
         this.Rx = vo.T - vo.y - 10;
      } else {
         R_ = c(27552, 6270776779208602886L);
         RI = c(31064, 7691878752748185593L);
      }

      if (_9.j == 2) {
         R_ = c(22973, 6591660242324752157L);
         RI = c(21783, 7683659659365092286L);
      }

      String[] var10000 = new String[]{"3", "4", "5", "6", "7", "8", "9", null, null, null, null, null, null};
      String[] var1 = db;
      var10000[7] = var1[1];
      var10000[8] = "J";
      var10000[9] = "Q";
      var10000[10] = "K";
      var10000[11] = "A";
      var10000[12] = var1[0];
   }

   public final void K() {
      super.K();
      this.o();
      if (_u.a) {
         this.L(false);
      }

      this.Re = null;
   }

   public final void L() {
      this.E();
      super.L();
   }

   private void c() {
      ((di)this.Rz.elementAt(super.S)).l = !((di)this.Rz.elementAt(super.S)).l;
      this.RP = this.m();
      this.RS = wj.k(this.RP);
      if (this.RS != -1) {
         _u.s(cx.GG[this.RS], 10, -1);
      }

      this.L(false);
   }

   protected final void U() {
      super.U();
      if (this.RQ) {
         boolean var1 = false;

         for(int var2 = 0; var2 < this.RP.length; ++var2) {
            if (this.RP[var2] == 0) {
               var1 = true;
            }
         }

         if (!var1) {
            _u.p(GameMidlet.a.Y, cx.w);
            return;
         }

         this.RQ = false;
      }

      if (this.Re != null && this.Re.size() != 0) {
         boolean var6;
         label103: {
            byte var7 = this.RF;
            byte[] var5 = this.R4;
            byte var3 = this.RS;
            byte[] var4 = this.RP;
            switch (var7) {
               case -1:
                  if (var3 != -1) {
                     var6 = true;
                     break label103;
                  }
               case 0:
                  if (var3 == 0 && var4[0] > var5[0]) {
                     var6 = true;
                     break label103;
                  }

                  if (var5[0] / 4 == 12 && (var3 == 4 || var3 == 5 || var3 == 6)) {
                     var6 = true;
                     break label103;
                  }
                  break;
               case 1:
                  if (var3 == 1 && var4.length == var5.length && var4[var4.length - 1] > var5[var5.length - 1]) {
                     var6 = true;
                     break label103;
                  }
                  break;
               case 2:
                  if (var3 == 2 && var4[1] > var5[1]) {
                     var6 = true;
                     break label103;
                  }

                  if (var5[0] / 4 == 12 && (var3 == 6 || var3 == 5)) {
                     var6 = true;
                     break label103;
                  }
                  break;
               case 3:
                  if (var3 == 3 && var4[2] > var5[2]) {
                     var6 = true;
                     break label103;
                  }
                  break;
               case 4:
                  if (var3 == 4 && var4[5] > var5[5] || var3 == 6 || var3 == 5) {
                     var6 = true;
                     break label103;
                  }
                  break;
               case 5:
                  if (var3 == 5 && var4[7] > var5[7]) {
                     var6 = true;
                     break label103;
                  }
                  break;
               case 6:
                  if (var3 == 6 && var4[3] > var5[3] || var3 == 5) {
                     var6 = true;
                     break label103;
                  }
            }

            var6 = false;
         }

         if (!var6) {
            _u.p(GameMidlet.a.Y, cx.G4);
            return;
         }
      }

      sx.D().U(this.RP);
      super.f = -1;
      super.J = null;
   }

   private void x(boolean var1) {
      ((di)this.Rz.elementAt(super.S)).l = var1;
      this.RP = this.m();
      this.RS = wj.k(this.RP);
      this.L(false);
   }

   private void z(int var1) {
      if (this.Rt == -1) {
         super.S += var1;
         if (super.S >= this.Rz.size()) {
            super.S = 0;
         }

         if (super.S < 0) {
            super.S = this.Rz.size() - 1;
            return;
         }
      } else {
         if (this.Rt > 0 || this.Rt < this.Rz.size() - 1) {
            di var2 = (di)this.Rz.elementAt(this.Rt + var1);
            this.Rz.setElementAt(this.Rz.elementAt(this.Rt), this.Rt + var1);
            this.Rz.setElementAt(var2, this.Rt);
            this.Rt += var1;
            super.S = this.Rt;
         }

         this.L(true);
      }

   }

   public final void l() {
      super.l();
      if (_u.a) {
         int var1 = this.Rz.size();
         if (this.Rz != null && var1 > 0) {
            if (vo.r && vo.S(this.RR - R_ / 2, this.Rx - RI / 2 - 30, super.t * (var1 - 1) + R_, RI + 15)) {
               this.RK = true;
               vo.r = false;
               this.Rb = (vo.Gj - (this.RR - R_ / 2)) / super.t;
               this.Rj = true;
               super.S = this.Rb;
            }

            if (this.RK) {
               var1 = vo.u();
               int var2 = vo.Z();
               if (vo.W) {
                  if (var2 > 10) {
                     this.x(true);
                  } else if (var2 < -10) {
                     this.x(false);
                  } else if (tn.h(var1) > 10) {
                     if (this.Rj) {
                        this.Rt = super.S;
                     }

                     this.Rj = false;
                     int var3 = (vo.u - (this.RR - R_ / 2)) / super.t;
                     if (super.S != var3) {
                        if (this.Rt != -1) {
                           if (var3 < this.Rt) {
                              this.z(-1);
                           } else if (var3 > this.Rt) {
                              this.z(1);
                           }

                           super.S = this.Rt;
                           this.Rj = true;
                           return;
                        }

                        this.Rj = false;
                     }

                     super.S = var3;
                     if (super.S < 0) {
                        super.S = 0;
                     }

                     if (super.S >= this.Rz.size()) {
                        super.S = this.Rz.size() - 1;
                     }

                     this.L(true);
                  }
               }

               if (vo.G8) {
                  this.RK = false;
                  this.Rt = -1;
                  if (tn.h(var1) <= 10 && tn.h(var2) <= 10) {
                     this.x(!((di)this.Rz.elementAt(super.S)).l);
                  }
               }
            }
         }

         if (vo.g(6)) {
            this.z(1);
         } else if (vo.g(4)) {
            this.z(-1);
         }

         if (vo.g(2)) {
            if (this.Rt != -1) {
               this.Rt = -1;
               this.L(true);
               return;
            }

            this.c();
            this.L(true);
         }

         if (vo.g(8)) {
            if (((di)this.Rz.elementAt(super.S)).l) {
               this.c();
               this.L(true);
               return;
            }

            this.Rt = super.S;
            this.L(true);
         }
      }

   }

   public final void i() {
      super.i();
      di var1;
      int var2;
      if (_u.a && this.Rz != null && this.Rz.size() > 0) {
         for(int var3 = this.Rz.size() - 1; var3 >= 0 && (var2 = (var1 = (di)this.Rz.elementAt(var3)).Y()) != 1; --var3) {
            if (var2 == -1) {
               var1.Q = false;
            }
         }
      }

      if (_u.W != 0L && (_u.r = System.currentTimeMillis()) > _u.W) {
         if (super.f == GameMidlet.a.Y) {
            sx.D().c();
            super.f = -1;
         }

         _u.W = 0L;
      }

      if (!_u.a && !_u.Q3) {
         this.f();
         super.J = null;
      } else {
         if (this.Rt != -1) {
            super.X = null;
            super.J = null;
            if (vo.O == 0) {
               super.g = this.RM;
               return;
            }
         } else {
            if (_u.Qh) {
               super.X = null;
               super.g = _u.O;
               super.J = null;
            } else if (super.f == GameMidlet.a.Y) {
               super.J = this.RX;
               if (this.m().length > 0) {
                  if (this.RS != -1) {
                     super.g = _u.QP;
                  } else {
                     super.g = null;
                  }
               } else {
                  super.g = null;
               }
            } else {
               super.J = null;
               super.g = null;
            }

            _3 var7 = this;
            if (this.Re != null && this.R8) {
               for(int var4 = 0; var4 < var7.Re.size(); ++var4) {
                  di var5;
                  if ((var5 = (di)var7.Re.elementAt(var4)) != null) {
                     int var6 = var5.Y();
                     if (var4 == var7.Re.size() - 1 && var6 == 0) {
                        var7.R8 = false;
                     }
                  }
               }
            }
         }

      }
   }

   private void L(boolean var1) {
      if (this.Rz.size() > 0 && !var1) {
         int var2 = 12;
         if (vo.K && (var2 = (vo.N - R_ / 2) / this.Rz.size()) > R_ / 3 << 1) {
            var2 = R_ / 3 << 1;
         }

         super.t = (vo.N - 60) / this.Rz.size() + 1;
         if (super.t > var2) {
            super.t = var2;
         }

         if (super.t < 9) {
            super.t = c(9541, 7653913071958719458L);
         }

         if (vo.K) {
            super.t = var2;
         }

         this.RR = (vo.N - (super.t * this.Rz.size() + (R_ - super.t)) >> 1) + R_ / 2;
         if (this.RR < R_ / 2) {
            this.RR = R_ / 2;
         }
      }

      int var7 = this.Rz.size();
      int var3 = this.RR;

      for(int var4 = 0; var4 < var7; ++var4) {
         di var5 = (di)this.Rz.elementAt(var4);
         int var6 = 0;
         if (var5.l) {
            var6 = -8 * (vo.O + 1);
         }

         var6 = this.Rx + var6;
         var5.N = var3;
         var5.J = var6;
         var5.a = tn.W(var5.Y, var5.k, var5.N, var5.J);
         if (var4 == this.Rt && !vo.K) {
            var5.J += 8 * (vo.O + 1);
         }

         var3 += super.t;
         if (var1) {
            var5.Y = var5.N;
            var5.k = var5.J;
         }
      }

   }

   public final void y(Graphics var1) {
      int var19;
      label130: {
         label129: {
            boolean var2;
            Graphics var5;
            _3 var6;
            int var7;
            label140: {
               super.v(var1);
               var19 = _j.c();
               this.R(var1);
               var2 = (boolean)var19;
               if ((_u.a || _u.Q3) && this.Re != null && this.Re.size() != 0) {
                  label134: {
                     var5 = var1;
                     var6 = this;
                     var7 = this.Re.size();
                     int var8 = 0;

                     while(var8 < var7) {
                        var18 = var6.Re;
                        if (!var2) {
                           break label140;
                        }

                        label116: {
                           di var9 = (di)((Vector)var18).elementAt(var8);
                           if (vo.N < 150) {
                              var9.J(var5, false);
                              if (var2) {
                                 break label116;
                              }
                           }

                           if (var8 == var7 - 1) {
                              var9.C(var5);
                              if (!var2) {
                                 var9.c(var5);
                              }
                           } else {
                              var9.c(var5);
                           }
                        }

                        ++var8;
                        if (!var2) {
                           if (!this.R8) {
                              this.R8 = true;
                           }
                           break label134;
                        }
                     }

                     if (!this.R8) {
                        this.R8 = true;
                     }
                  }
               }

               if (!_u.a && !_u.Q3) {
                  var19 = _u.a;
                  break label130;
               }

               var5 = var1;
               var6 = this;
               var7 = 0;
               if (var7 >= 4) {
                  break label129;
               }

               var18 = _u.QS.elementAt(var7);
            }

            while(true) {
               m6 var14;
               var19 = (var14 = (m6)var18).Y;
               if (!var2) {
                  break label130;
               }

               if (var19 != -1) {
                  byte var16 = 0;
                  byte var10 = 0;
                  if (_u.I[var7] == 2) {
                     var16 = -80;
                  }

                  label82: {
                     if (_u.I[var7] == 1) {
                        var10 = -10;
                        if (var2) {
                           break label82;
                        }
                     }

                     if (_u.I[var7] == 3) {
                        var10 = 10;
                     }
                  }

                  if (vo.N > 160) {
                     vo.p.R(var5, var14.R() + " " + cx.C(), _u.l[_u.I[var7]].e + var10, _u.l[_u.I[var7]].X + 5 + var16, _u.l[_u.I[var7]].A);
                  }

                  if (var14.Y == var6.f && var6.g != _u.O) {
                     String var15 = "";
                     if (_u.W != 0L) {
                        long var12 = (_u.r - _u.W) / lb;
                        var15 = var15 + -var12;
                     }

                     int var17 = _u.l[_u.I[var7]].e;
                     int var13 = _u.l[_u.I[var7]].X + 13 * _9.j;
                     if (_u.I[var7] == 2) {
                        var13 = var6.Rx - RI / 2 - 20 * _9.j;
                     }

                     w1.f(var17 - 10 * _9.j, var13, 20 * _9.j, _9.z, c(24054, 6656744546413839189L), var5);
                     var5.setColor(c(1028, 4903244920046443183L));
                     var5.drawRect(var17 - 10 * _9.j, var13, 20 * _9.j, _9.z);
                     vo.GO.R(var5, var15, var17, var13 + 1, 2);
                  }
               }

               ++var7;
               if (!var2 || var7 >= 4) {
                  break;
               }

               var18 = _u.QS.elementAt(var7);
            }
         }

         var19 = _u.a;
      }

      if (var19 != 0) {
         this.g(var1);
      }

      if (_u.a || _u.Q3) {
         this.M(var1);
      }

      _u.f(var1);
      vo.U(var1);
      super.y(var1);
   }

   public final void R(Graphics var1) {
      for(int var2 = 0; var2 < _u.q; ++var2) {
         m6 var3;
         if ((var3 = (m6)_u.QS.elementAt(var2)).Y != -1) {
            if (var3.Y != GameMidlet.a.Y || !_u.a) {
               var3.B(var1, var3.H, var3.G, false);
            }

            var3.d(var1, var3.H, var3.G);
            _u.F(var1, var3.H, var3.G - 50, var3);
         }
      }

   }

   private void g(Graphics var1) {
      if (_u.a && this.Rz != null && this.Rz.size() > 0) {
         int var2 = this.Rz.size();
         int var3 = 0;
         int var4 = 0;

         for(int var5 = 0; var5 < var2; ++var5) {
            di var6 = (di)this.Rz.elementAt(var5);
            di var7;
            (var7 = new di((byte)-1, false)).Y = var6.Y;
            var7.k = var6.k;
            if (!var6.Q) {
               var7 = (di)this.Rz.elementAt(var5);
            }

            if (vo.N < 150) {
               var7.J(var1, false);
            } else if (var5 != var2 - 1 && var5 != this.Rt && !var6.l && var5 != this.Rt - 1 && (var7 == null || !var7.l)) {
               if (super.t <= 14 && var7.Y == var7.N && var7.k == var7.J) {
                  var7.c(var1);
               } else {
                  var7.u(var1);
               }
            } else {
               var7.C(var1);
            }

            if (var5 == super.S) {
               var4 = var7.k - RI / 2 - 2 + (vo.v % 10 > 4 ? 2 : 0);
               var3 = var7.Y - R_ / 2 + 5 * _9.j;
            }

            if (vo.O == 0 && var5 == this.Rt && vo.v % 10 > 6 && _9.j == 1) {
               w1.j.L(0, var6.Y - 40, var6.k - 30, 0, var1);
               w1.j.L(0, var6.Y - 10, var6.k - 30, 3, var1);
            }
         }

         if (vo.O == 0) {
            _w.S().wt.H(0, var3, var4, 0, 33, var1);
         }
      }

   }

   private void M(Graphics var1) {
      if (this.Ro != null && this.Ro.size() != 0) {
         int var2 = this.Ro.size();
         int var3;
         if ((var3 = (vo.N - 60) / var2 + 1) > 12) {
            var3 = 12;
         }

         int var4 = vo.f - (var3 * var2 >> 1) + 6;
         int var5 = (vo.m + vo.y) / 2;

         for(int var6 = 0; var6 < var2; ++var6) {
            di var7;
            (var7 = (di)this.Ro.elementAt(var6)).Y = var4;
            var7.k = var5;
            var4 += var3 * _9.j;
            if (vo.N < 150) {
               var7.J(var1, false);
            } else if (var6 == var2 - 1) {
               var7.C(var1);
            } else {
               var7.c(var1);
            }
         }
      }

   }

   public final void p(int var1, byte var2, Vector var3) {
      _j.V();
      this.o();
      super.C();
      _u.a = true;
      this.RQ = false;
      if (this.Rp && var1 == GameMidlet.a.Y) {
         for(int var4 = 0; var4 < var3.size(); ++var4) {
            if (((di)var3.elementAt(var4)).D == 0) {
               this.RQ = true;
               break;
            }
         }
      }

      this.Ro = null;
      this.Re = new Vector();
      this.RF = -1;
      this.R4 = new byte[0];
      _u.Qh = false;
      this.Rz = var3;
      f(var3);

      for(int var6 = 0; var6 < this.Rz.size(); ++var6) {
         di var5;
         (var5 = (di)this.Rz.elementAt(var6)).Y = vo.f;
         var5.k = (vo.m + vo.y) / 2;
         var5.Q = true;
      }

      for(int var7 = 0; var7 < _u.q; ++var7) {
         _u.QS.elementAt(var7);
      }

      _u.QL = var2;
      _u.W = System.currentTimeMillis() + (long)(var2 * 1000);
      if (var1 == GameMidlet.a.Y) {
         super.J = this.RX;
      }

      m6 var8 = _u.j(var1);
      _u.s(var8.H + cx.Jo, 20, var8.Y);
      this.RF = -1;
      this.R4 = new byte[0];
      super.S = c(8881, 850499728406084628L);
      super.f = var1;
      this.O();
      this.L(false);
   }

   public final void Y(int var1, byte[] var2, int var3) {
      this.RQ = false;
      if (var1 != -1) {
         int var4 = _u.Q(var1);
         var4 = _u.I[var4];
         byte[] var5 = var2;
         _3 var6 = this;
         int var7 = 0;
         int var8 = 0;
         switch (var4) {
            case 0:
               var7 = vo.f;
               var8 = -27;
               break;
            case 1:
               var7 = -10;
               var8 = (vo.m + vo.y) / 2 - 20;
               break;
            case 2:
               var7 = vo.f;
               var8 = vo.m + vo.y - 20;
               var4 = this.Rz.size() - 1;

               for(; var4 >= 0; --var4) {
                  di var9 = (di)var6.Rz.elementAt(var4);

                  for(int var10 = 0; var10 < var5.length; ++var10) {
                     if (var9.D == var5[var10]) {
                        var7 = var9.Y;
                        var8 = var9.k;
                        break;
                     }
                  }
               }
               break;
            case 3:
               var7 = vo.N + 10;
               var8 = (vo.m + vo.y) / 2 - 20;
         }

         var4 = vo.f + tn.v.nextInt(20);
         int var18 = vo.m / 2 - 20 * _9.j + tn.v.nextInt(25);
         int var19 = var5.length;
         int var11;
         if ((var11 = (vo.N - 60) / var19 + 1) > 12) {
            var11 = 12;
         }

         int var12 = (var11 * var19 >> 1) + 6;
         var6.R8 = true;
         var6.Re = new Vector();
         var6.R4 = var5;

         for(int var13 = 0; var13 < var19; ++var13) {
            di var14;
            (var14 = new di(var5[var13])).Y = var7 + var13 * var6.t;
            var14.k = var8;
            var14.N = var4 - var12;
            var14.J = var18;
            var12 -= var11 * _9.j;
            var6.Re.addElement(var14);
         }

         var6.RF = wj.k(var6.R4);
      }

      if (var1 == GameMidlet.a.Y) {
         this.A(var2);
         super.S = 0;
         this.L(false);
      }

      super.f = var3;
      if (super.f == GameMidlet.a.Y) {
         if (this.m().length == 0) {
            super.J = this.RX;
         } else {
            super.J = _u.QP;
         }
      } else {
         super.J = null;
      }

      if (_u.QL == 0) {
         _u.QL = c(8441, 7176248094448156251L);
      }

      _u.W = System.currentTimeMillis() + (long)(_u.QL * 1000);
   }

   public final void D(int var1, int var2, boolean var3) {
      if (var3) {
         _j.V();
      }

      m6 var4;
      String var5;
      if ((var4 = _u.j(var1)).S.equals("")) {
         var5 = cx.J4;
      } else {
         var5 = cx.JT;
      }

      _u.s(var5, 60, var4.Y);
      super.f = var2;
      if (var3) {
         this.Re = new Vector();
         this.RF = -1;
         this.R4 = new byte[0];
      }

      if (super.f == GameMidlet.a.Y) {
         if (this.m().length == 0) {
            super.J = this.RX;
         } else {
            super.J = _u.QP;
         }
      } else {
         super.J = null;
      }

      _u.W = System.currentTimeMillis() + (long)(_u.QL * 1000);
   }

   public final void p(int var1, byte[] var2) {
      m6 var3 = _u.j(var1);
      wj.t(var2);
      this.Ro = new Vector();

      for(int var4 = 0; var4 < var2.length; ++var4) {
         this.Ro.addElement(new di(var2[var4]));
      }

      if (var3 != null && var3.Y == var1 && this.Rz != null) {
         this.Rz.removeAllElements();
      }

   }

   public static void w(int var0, byte var1, int var2, int var3) {
      m6 var4;
      if ((var4 = _u.j(var0)) != null) {
         var4.g = false;
         if ((var3 = var4.kU + var3) < 0) {
            var3 = 0;
         }

         var4.G(var3);
         var4.L(var4.R() + var2);
         if (var4.Y == GameMidlet.a.Y) {
            GameMidlet.a.L(var4.R());
         }
      }

      _u.p(var0, cx.GU + (var1 + 1));
   }

   public static void y() {
      _u.Qh = true;
   }

   public final void c(String var1) {
      _u.s(var1, 100, GameMidlet.a.Y);
      super.f = GameMidlet.a.Y;
   }

   public static void Q() {
      _j.V();
      _u.a = false;
   }

   private void A(byte[] var1) {
      for(int var2 = this.Rz.size() - 1; var2 >= 0; --var2) {
         di var3 = (di)this.Rz.elementAt(var2);

         for(int var4 = 0; var4 < var1.length; ++var4) {
            if (var3.D == var1[var4]) {
               this.Rz.removeElementAt(var2);
            }
         }
      }

   }

   private byte[] m() {
      Vector var1 = new Vector();
      int var2 = this.Rz.size();

      for(int var3 = 0; var3 < var2; ++var3) {
         di var4;
         if ((var4 = (di)this.Rz.elementAt(var3)).l) {
            var1.addElement(var4);
         }
      }

      int var6;
      byte[] var7 = new byte[var6 = var1.size()];

      for(int var5 = 0; var5 < var6; ++var5) {
         var7[var5] = ((di)var1.elementAt(var5)).D;
      }

      wj.t(var7);
      return var7;
   }

   static {
      String[] var15 = new String[2];
      int var13 = 0;
      String var12 = "\u001d_j\u0002d\n";
      int var14 = "\u001d_j\u0002d\n".length();
      char var11 = 3;
      int var10 = -1;

      while(true) {
         char[] var10002;
         label59: {
            ++var10;
            char[] var10003 = var12.substring(var10, var10 + var11).toCharArray();
            int var10004 = var10003.length;
            int var16 = 0;
            byte var31 = 61;
            var10002 = var10003;
            int var19 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 61;
               var10006 = var16;
            } else {
               var31 = 61;
               var19 = var10004;
               if (var10004 <= var16) {
                  break label59;
               }

               var10005 = var10003;
               var10004 = 61;
               var10006 = var16;
            }

            while(true) {
               int var50 = var10005[var10006];
               switch (var16 % 7) {
                  case 0:
                     var50 = 104;
                     break;
                  case 1:
                     var50 = 7;
                     break;
                  case 2:
                     var50 = 56;
                     break;
                  case 3:
                     var50 = 121;
                     break;
                  case 4:
                     var50 = 117;
                     break;
                  case 5:
                     var50 = 91;
                     break;
                  default:
                     var50 = 47;
               }

               var10005[var10006] = (char)(var50 ^ var10004 ^ var50);
               ++var16;
               if (var31 == 0) {
                  var10006 = var31;
                  var10005 = var10002;
                  var10004 = var31;
               } else {
                  if (var19 <= var16) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var31;
                  var10006 = var16;
               }
            }
         }

         String var39 = new String(var10002);
         int var21 = -1;
         var15[var13++] = var39;
         if ((var10 += var11) >= var14) {
            db = var15;
            long var2 = 442914701173887280L;
            long[] var8 = new long[11];
            int var5 = 0;
            String var6 = "ÓB\bG\u0094?nÈ±A\u009a\u007f,ãouN®6@\u001dª¶\u0081Ò'#=\u0002\u0091\u0096½ÞYÀ\u0081ö\u0095êÛ£\u0012õµC;¤\u0000þì\u009b\u0013Äqm&\u001da\u0013Fiì®\u0004¬?\u0096\u000fOZØ\u009f";
            int var7 = "ÓB\bG\u0094?nÈ±A\u009a\u007f,ãouN®6@\u001dª¶\u0081Ò'#=\u0002\u0091\u0096½ÞYÀ\u0081ö\u0095êÛ£\u0012õµC;¤\u0000þì\u009b\u0013Äqm&\u001da\u0013Fiì®\u0004¬?\u0096\u000fOZØ\u009f".length();
            int var4 = 0;

            label40:
            while(true) {
               var21 = var4;
               var4 += 8;
               byte[] var9 = var6.substring(var21, var4).getBytes("ISO-8859-1");
               long[] var10000 = var8;
               var21 = var5++;
               long var28 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
               byte var33 = -1;

               while(true) {
                  long var41 = var28 ^ var2;
                  switch (var33) {
                     case 0:
                        var10000[var21] = var41;
                        if (var4 >= var7) {
                           ib = var8;
                           jb = new Integer[11];
                           long var0 = 7692690087205289507L;
                           var28 = 7692690087205289419L ^ var0;
                           var21 = -1;
                           lb = var28;
                           tn.v.setSeed(System.currentTimeMillis());
                           return;
                        }
                        break;
                     default:
                        var10000[var21] = var41;
                        if (var4 < var7) {
                           continue label40;
                        }

                        var6 = "\u009a|<D±N \u0096Õ3Z\u0015î0\u001aL";
                        var7 = "\u009a|<D±N \u0096Õ3Z\u0015î0\u001aL".length();
                        var4 = 0;
                  }

                  var21 = var4;
                  var4 += 8;
                  var9 = var6.substring(var21, var4).getBytes("ISO-8859-1");
                  var10000 = var8;
                  var21 = var5++;
                  var28 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
                  var33 = 0;
               }
            }
         }

         var11 = var12.charAt(var10);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24227;
      if (jb[var3] == null) {
         jb[var3] = new Integer((int)(ib[var3] ^ var1));
      }

      return jb[var3];
   }
}
