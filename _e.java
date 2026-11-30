import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _e extends _u {
   public static _e s7;
   private final int[] s_ = new int[4];
   private di[][] sG = new di[4][4];
   private ta sX;
   private ta so;
   public static ta[] sj;
   public static ta[] sV;
   public static ta[] s8;
   private ta sS;
   private final int[] se = new int[10];
   private boolean s5;
   private di sY;
   private di[] sp = new di[10];
   private final di[] s0 = new di[3];
   private final int[][] sP = new int[4][12];
   private int[][] sv = new int[4][3];
   private final int[] sm = new int[4];
   private final int[] sH = new int[4];
   private int[][] s3 = new int[4][11];
   private final byte[] sO = new byte[4];
   private final byte[] sn = new byte[4];
   private int sT;
   private int sN;
   private int sQ;
   private int sI;
   private int sW;
   private di sb;
   private int si;
   private boolean s6;
   private int sE;
   private boolean sw;
   private boolean sL;
   private final int[] sc = new int[4];
   private int sF;
   private boolean sd;
   private boolean sl;
   private boolean s2;
   private ta sZ;
   private di sK;
   private di sD;
   private static int sx;
   private static int sM;
   private final li su;
   private final li ss;
   private final li sy;
   private int sU;
   private int sg = 0;
   private boolean sA = false;
   private int s9 = c(17289, 747139001179894450L);
   private int sR;
   private di sk = null;
   private final int[] sq = new int[5];
   private int s4 = 0;
   private static final String db;
   private static final long[] ib;
   private static final Integer[] jb;

   public static _e e() {
      if (s7 == null) {
         s7 = new _e();
      }

      return s7;
   }

   public final void E() {
      this.t();
      super.E();
   }

   private void t() {
      for(int var1 = 0; var1 < 10; ++var1) {
         this.sp[var1] = new di((byte)-1, true);
         this.se[var1] = -1;
         if (var1 < 3) {
            this.s0[var1] = new di((byte)-1, true);
         }
      }

      this.sG = new di[4][4];
      super.S = 0;
      this.sI = -1;
      this.so = new ta();
      this.so.e = this.sX.e;
      this.so.X = this.sX.X;
      this.s5 = false;

      for(int var3 = 0; var3 < 4; ++var3) {
         for(int var2 = 0; var2 < 4; ++var2) {
            if (var2 < 3) {
               this.sv[var3][var2] = -1;
            }
         }

         for(int var4 = 0; var4 < 12; ++var4) {
            this.sP[var3][var4] = -1;
            if (var4 < 11) {
               this.s3[var3][var4] = -1;
            }
         }

         this.sc[var3] = -1;
         this.s_[var3] = 0;
         this.sm[var3] = 0;
         this.sH[var3] = 0;
         this.sO[var3] = 0;
         this.sn[var3] = 0;
      }

      this.sT = 0;
      this.sN = c(22822, 2479146111267563548L);
      this.sb = new di((byte)-1, true);
      this.si = -1;
      this.sF = 1;
      this.s6 = false;
      this.sE = -1;
      this.sw = false;
      this.sL = false;
      this.s9 = c(23541, 1212102323649342144L);
      this.sd = false;
      this.sW = -1;
      this.sl = false;
      this.s2 = false;
      this.sZ = new ta(vo.f, vo.V, 3);
      this.sK = new di((byte)-1, true);
      this.sD = new di((byte)-1, true);
   }

   public final void K() {
      try {
         super.K();
         this.T();
         if (_u.a) {
            this.s(false);
         }
      } catch (IOException var2) {
         throw a(var2);
      }

      this.sZ = new ta(vo.f, vo.V, 3);
      if (_u.P == null) {
         try {
            _u.P = Image.createImage(cx.s() + db);
            return;
         } catch (IOException var3) {
            var3.printStackTrace();
         }
      }

   }

   private void T() {
      this.sX = new ta();
      this.sS = new ta();
      this.sX.e = vo.f - 27;
      this.sX.X = vo.m - vo.y;
      if (vo.N < 200) {
         ta var10000 = this.sX;
         var10000.X += 10;
      }

      this.sS.e = this.sX.e - 24;
      this.sS.X = this.sX.X - _u.w / 2 - 4;
      vo.GU.Z();
   }

   public final void K(int var1, int var2) {
      label115:
      switch (var1) {
         case 30:
            _e var3 = this;
            this.o();
            this.W();

            for(int var8 = 0; var8 < var3.sq.length; ++var8) {
               var3.sq[var8] = -1;
            }

            int var9 = 0;

            for(int var12 = 0; var12 < 10; ++var12) {
               if (var3.se[var12] == 0) {
                  if (var9 == 5) {
                     vo.I(cx.dA);
                     break label115;
                  }

                  var3.sq[var9] = var3.sp[var12].D;
                  ++var9;
               }
            }

            if (var9 < 2) {
               vo.I(cx.di);
            } else {
               int[] var13 = new int[6];

               for(int var10 = 0; var10 < 5; ++var10) {
                  if (var3.sq[var10] != -1) {
                     var13[var10] = var3.sq[var10];
                  } else {
                     var13[var10] = -1;
                  }
               }

               var13[5] = var3.sI;
               var9 = -1;
               if (E(var13)) {
                  var9 = 1;
               }

               if (c(var13)) {
                  var9 = 0;
               }

               if (var9 == -1) {
                  vo.I(cx.dv);
               } else {
                  for(int var14 = 0; var14 < var13.length; ++var14) {
                     if (var13[var14] != -1) {
                        for(int var15 = 0; var15 < 10; ++var15) {
                           if (var13[var14] == var3.sp[var15].D) {
                              if (!var3.e(var15)) {
                                 vo.I(cx.dv);
                                 break label115;
                              }
                              break;
                           }
                        }
                     }
                  }

                  var3.e();
                  _u.b();
                  sx.D().V(var3.sq, (byte)var9);
               }
            }
            break;
         case 31:
            this.y();
            break;
         case 32:
            _e var5 = this;
            this.o();
            if (GameMidlet.a.Y != super.f) {
               vo.I(cx.GM);
            } else {
               this.W();
               int[] var4 = new int[12];
               byte var6 = -1;

               for(int var7 = 0; var7 < 10; ++var7) {
                  if (var5.sp[var7].q != 0 && (var6 == -1 || var6 == var5.sp[var7].q)) {
                     var6 = var5.sp[var7].q;
                     var4[var7] = var5.sp[var7].D;
                  } else {
                     var4[var7] = -1;
                  }
               }

               var5.e();
               _u.b();
               sx.D().Q(var5.sp);
            }
      }

      super.K(var1, var2);
   }

   public _e() {
      this.t();
      this.su = new li(cx.B, 30);
      this.ss = new li(cx.dM, 31);
      this.sy = new li(cx.G3, 32);
      vo.GU.Z();
   }

   private void M() {
      super.g = this.su;
      super.J = this.ss;
   }

   private void G() {
      super.g = _u.QP;
      super.J = null;
   }

   private void e() {
      super.g = null;
      super.J = null;
   }

   private void H() {
      super.g = this.sy;
      super.J = null;
   }

   private void k() {
      super.g = _u.O;
      super.J = null;
   }

   public final void L() {
      this.s6 = false;
      this.E();
      super.L();
   }

   private void W() {
      if (this.si != -1 && this.sb.D != -1) {
         if (vo.K) {
            this.K(super.S);
            this.m(this.si);
            this.sp[this.si] = this.sb;
            this.sb = new di((byte)-1, true);
            return;
         }

         this.K(super.S);
         this.m(this.si);
         this.sp[this.si] = this.sb;
         this.sb = new di((byte)-1, true);
      }

   }

   private void R(int var1) {
      this.sp[var1] = new di((byte)-1, true);
   }

   private void o() {
      if (this.sA && this.sg == 2) {
         this.sg = 0;
         this.sA = false;
         if (this.sb.D != -1) {
            this.z();
         }

         this.se[super.S] = -1;
         vo.W = false;
      }

   }

   private void q() {
      for(int var1 = 0; var1 < 3; ++var1) {
         if (this.s0[var1].D == this.sp[super.S].D && this.s0[var1].D != -1) {
            return;
         }
      }

      if (this.sF < 2) {
         ++this.sF;
      }

      if (this.sF > 0 && this.sb.D != -1) {
         this.z();
      }

      if (this.sF == 2) {
         this.se[super.S] = 0;
      }

   }

   public final void l() {
      super.l();
      if (!this.sd && !_u.Q3 && _u.a && super.g != _u.x && !this.s5) {
         int var1;
         if ((var1 = this.o()) == -1) {
            var1 = 10;
         }

         if (vo.r && this.sb.D != -1) {
            vo.r = false;
            this.sA = true;
         }

         if (vo.r && vo.S(this.sU - _u.QH / 2, this.sX.X - _u.w / 2 - 20, var1 * sx, _u.w)) {
            vo.r = false;
            if (this.sb.D != -1) {
               this.q();
               this.sA = false;
               return;
            }

            if ((var1 = this.o()) == -1) {
               var1 = 9;
            } else {
               --var1;
            }

            int var2 = (vo.u - (this.sU - _u.QH / 2)) / sx;
            this.sA = true;
            if (var2 <= var1) {
               super.S = var2;
            }
         }

         if (this.sA) {
            var1 = vo.u();
            int var12 = vo.Z();
            if (vo.W) {
               int var3 = (vo.u - (this.sU - _u.QH / 2)) / sx;
               if (this.sg != 2 && var12 > 10) {
                  vo.Gw[2] = true;
                  if (this.se[super.S] != -1) {
                     this.sg = 1;
                  }
               } else if (this.sg != 2 && var12 < -10) {
                  if (this.sg == 1) {
                     this.sA = false;
                     this.sg = 0;
                     vo.Gw[8] = true;
                  }
               } else if (tn.h(var1) > 10) {
                  if (this.sg != 2) {
                     for(int var4 = 0; var4 < 3; ++var4) {
                        if (this.s0[var4].D == this.sp[super.S].D) {
                           return;
                        }
                     }

                     this.sb = this.sp[super.S];
                     this.R(super.S);
                     this.si = super.S;
                  }

                  this.sg = c(17323, 8047496588241433244L);
                  if (super.S - var3 > 0) {
                     if (this.sb.D != -1 && var3 >= 0) {
                        this.sp[super.S] = this.sp[var3];
                        this.R(var3);
                        super.S = var3;
                     }
                  } else {
                     int var14;
                     if ((var14 = this.o()) == -1) {
                        var14 = 9;
                     } else {
                        --var14;
                     }

                     if (this.sb.D != -1 && var3 <= var14) {
                        this.sp[super.S] = this.sp[var3];
                        this.R(var3);
                        super.S = var3;
                     }
                  }
               }

               this.s(true);
            }

            if (vo.G8) {
               if (this.sb.D != -1) {
                  this.o();
               } else if (tn.h(var1) <= 10 && tn.h(var12) <= 10) {
                  if (this.sF == 1) {
                     this.sF = c(26622, 6576798362180146887L);
                     this.se[super.S] = -1;
                  } else if (this.sF == 2) {
                     this.sF = 1;
                     this.se[super.S] = 0;
                  }
               }

               this.s(false);
            }
         }

         if (vo.g(2)) {
            this.q();
         } else {
            if (vo.g(8)) {
               if (this.sF > 0) {
                  --this.sF;
               }

               if (this.sF < 2) {
                  this.se[super.S] = -1;
               }

               if (this.sF == 0 && this.sb.D == -1) {
                  for(int var13 = 0; var13 < 3; ++var13) {
                     if (this.s0[var13].D == this.sp[super.S].D) {
                        return;
                     }
                  }

                  this.sb = this.sp[super.S];
                  this.R(super.S);
                  this.si = super.S;
               }

               this.s(false);
               return;
            }

            if (vo.g(4)) {
               if ((var1 = this.o()) == -1) {
                  var1 = 9;
               } else {
                  --var1;
               }

               if (this.sb.D != -1) {
                  if (super.S > 0) {
                     this.sp[super.S] = this.sp[super.S - 1];
                     this.R(super.S - 1);
                  } else {
                     this.K(0);
                  }
               }

               if (super.S > 0) {
                  --super.S;
               } else {
                  super.S = var1;
               }

               this.s(false);
               return;
            }

            if (!vo.g(6)) {
               return;
            }

            if ((var1 = this.o()) == -1) {
               var1 = 9;
            } else {
               --var1;
            }

            if (this.sb.D != -1) {
               if (super.S < var1) {
                  this.sp[super.S] = this.sp[super.S + 1];
                  this.R(super.S + 1);
               } else {
                  this.m(0);
               }
            }

            if (super.S < var1) {
               ++super.S;
            } else {
               super.S = 0;
            }
         }

         this.s(false);
      }

   }

   public final void i() {
      super.i();
      if (!_u.a && !_u.Q3) {
         this.f();
      } else {
         if (_u.a && _u.a && this.sp != null) {
            for(int var1 = this.sp.length - 1; var1 >= 0; --var1) {
               if (this.sp[var1].Y() == -1) {
                  this.sp[var1].Q = false;
               }
            }
         }

         _e var7 = this;
         int var2;
         if (this.s5 && (var2 = _u.Q(this.sQ)) != -1) {
            var2 = _u.I[var2];
            int var3 = sV[var2].e;
            var2 = sV[var2].X;
            this.so.e += (var3 - this.so.e) / 2;
            this.so.X += (var2 - this.so.X) / 2;
            if (Math.abs(var3 - this.so.e) <= 1 && Math.abs(var2 - this.so.X) <= 1) {
               var3 = _u.Q(this.sQ);
               this.sG[var3][this.sn[var3]] = new di((byte)this.sI, true);
               if (this.sQ == GameMidlet.a.Y) {
                  for(int var12 = 0; var12 < 10; ++var12) {
                     if (var7.sp[var12].D == var7.sI) {
                        var7.K(var12);
                        break;
                     }
                  }

                  if (var7.sp[var7.S].D == -1) {
                     var7.S = var7.o() - 1;
                  }
               }

               var7.s5 = false;
               var7.Z();
            }

            var7.s(false);
         }

         if (this.sl) {
            var2 = this.sX.e + this.s4 * sx;
            int var19 = this.sX.X;
            this.sZ.e += (var2 - this.sZ.e) / 2;
            this.sZ.X += (var19 - this.sZ.X) / 2;
            if (Math.abs((var2 - this.sZ.e) / 2) <= 1 && Math.abs((var19 - this.sZ.X) / 2) <= 1) {
               this.sp[this.s4] = this.sK;
               if (S(this.sG[_u.s]) == 3) {
                  if (GameMidlet.a.Y == super.f) {
                     this.H();
                  }
               } else if (GameMidlet.a.Y == super.f) {
                  this.G();
               }

               if (!this.sL) {
                  this.s();
                  this.A();
               } else {
                  var2 = this.sp[this.s4].D;
                  var7 = this;
                  int[] var20 = new int[6];

                  for(int var4 = 0; var4 < 5; ++var4) {
                     var20[var4] = -1;
                  }

                  int var23 = 0;

                  for(int var5 = 0; var5 < 12; ++var5) {
                     if (var7.sP[_u.s][var5] != -1) {
                        var20[var23] = var7.sP[_u.s][var5];
                        ++var23;
                     } else {
                        var23 = 0;
                        var20[5] = var2;
                        D(var20);
                        if (E(var20) || c(var20)) {
                           var7.o();
                           sx.D().P(var20);
                           break;
                        }

                        for(int var6 = 0; var6 < 6; ++var6) {
                           var20[var6] = -1;
                        }
                     }
                  }
               }

               this.s4 = 0;
               this.sl = false;
               this.sZ = new ta(vo.f, vo.V, 3);
               this.s(false);
            }
         }

         if (this.s2) {
            var2 = _u.Q(super.f);
            int var21 = (_u.l[_u.I[var2]].e - this.sD.Y) / 2;
            var2 = (_u.l[_u.I[var2]].X - this.sD.k) / 2;
            di var10000 = this.sD;
            var10000.Y += var21;
            var10000 = this.sD;
            var10000.k += var2;
            if (Math.abs(var21) <= 1 && Math.abs(var2) <= 1) {
               this.s2 = false;
            }
         }

         var7 = this;
         _u.W = (long)((int)((long)vo.I() - _u.r));
         if ((long)_u.QL - _u.W < 0L) {
            if (super.g == this.su && super.J == this.ss) {
               this.y();
               this.e();
            } else if (super.g != _u.QP) {
               if (super.g == this.sy) {
                  this.W();
                  this.sy.r();
               }

            } else {
               var2 = 0;

               for(int var22 = 1; var22 < 10; ++var22) {
                  if (var7.sp[var22].q == 0 && var7.sp[var22].D > var7.sp[var2].D) {
                     var2 = var22;
                  }
               }

               var7.W();
               sx.D().c(var7.sp[var2].D);
            }
         }
      }
   }

   private void s(boolean var1) {
      if (!var1) {
         int var2;
         if ((var2 = this.o()) == -1) {
            var2 = 10;
         }

         if (vo.K && _u.a && var2 != 0 && (sx = (vo.N - _u.QH / 2) / var2) > _u.QH / 3 << 1) {
            sx = _u.QH / 3 << 1;
         }

         if ((sM = sx) > _u.QH / 4) {
            sM = _u.QH / 4;
         }

         if (vo.N < 160) {
            sM = c(18078, 94063975525644200L);
         }

         this.sU = (vo.N - (sx * var2 + (_u.QH - sx)) >> 1) + _u.QH / 2;
         if (this.sU < _u.QH / 2) {
            this.sU = _u.QH / 2;
         }
      }

      for(int var4 = 0; var4 < 10; ++var4) {
         int var3 = 0;
         if (this.se[var4] == 0) {
            var3 = 10 * (vo.O + 1);
         }

         this.sp[var4].N = this.sU + var4 * sx;
         this.sp[var4].J = this.sX.X - var3;
         if (var1) {
            this.sp[var4].Y = this.sp[var4].N;
            this.sp[var4].k = this.sp[var4].J;
         }
      }

   }

   private void z() {
      int var1 = -1;

      for(int var2 = 0; var2 < 3; ++var2) {
         if (this.sb.q == this.s0[var2].q) {
            var1 = this.s0[var2].D;
         }
      }

      this.sp[super.S] = this.sb;
      if (var1 != -1) {
         if (!this.e(super.S)) {
            this.sb = this.sp[super.S];
            this.R(super.S);
            this.W();
            return;
         }

         this.R(super.S);
      }

      if (this.sb.q == 0 || (super.S <= 0 || this.sp[super.S - 1].q != this.sb.q) && (super.S >= 9 || this.sp[super.S + 1].q != this.sb.q)) {
         if (var1 != -1 && this.sb.q != 0) {
            if (var1 != -1) {
               this.s9 = -1;
               if (this.si != super.S) {
                  this.H(this.sb, var1);
                  return;
               }
            }
         } else {
            if (super.S < 9) {
               for(int var7 = 0; var7 < 3; ++var7) {
                  if (this.s0[var7].q != 0 && this.sp[super.S + 1].q == this.s0[var7].q) {
                     int[] var5 = new int[10];
                     boolean var3 = false;

                     for(int var4 = 0; var4 < 10; ++var4) {
                        if (this.sp[var4].q == this.s0[var7].q) {
                           var5[var4] = this.sp[var4].D;
                        } else {
                           var5[var4] = -1;
                           if (!var3) {
                              var3 = true;
                              var5[var4] = this.sb.D;
                           }
                        }
                     }

                     int[] var10;
                     if (!c(var10 = D(var5)) && !E(var10)) {
                        this.W();
                        return;
                     }

                     this.s9 = this.sb.q;
                     this.sb.q = this.s0[var7].q;
                     this.sp[super.S] = this.sb;
                     if (this.si != super.S) {
                        this.H(this.s0[var7], this.s0[var7].D);
                     }

                     return;
                  }
               }
            }

            _e var8 = this;
            var1 = 0;

            int var9;
            while(true) {
               if (var1 >= 10) {
                  var9 = -1;
                  break;
               }

               if (var8.sp[var1].D == -1) {
                  var9 = var1;
                  break;
               }

               if (var8.H(var8.sp[var1].q)) {
                  var9 = var1;
                  break;
               }

               ++var1;
            }

            if (super.S < var9 || var9 == -1) {
               this.sp[super.S] = this.sb;
               this.sb = new di((byte)-1, true);
               if (this.si != super.S) {
                  this.sp[super.S].q = 0;
                  this.s();
                  this.A();
               }

               return;
            }

            this.W();
         }
      } else {
         this.sp[super.S] = this.sb;
         this.sb = new di((byte)-1, true);
      }

   }

   private void H(di var1, int var2) {
      this.o();
      this.sd = true;
      int[] var3 = new int[5];

      for(int var4 = 0; var4 < 5; ++var4) {
         var3[var4] = -1;
      }

      int[] var12 = new int[6];

      for(int var5 = 0; var5 < 6; ++var5) {
         var12[var5] = -1;
      }

      int var13 = 0;

      for(int var6 = 0; var6 < 10; ++var6) {
         if (this.sp[var6].q == var1.q) {
            var12[var13] = this.sp[var6].D;
            ++var13;
         }
      }

      if (var12[5] != -1) {
         D(var12);
         int var15 = 0;

         for(int var7 = 0; var7 < var12.length; ++var7) {
            if (var12[var7] == var2) {
               var15 = var7;
            }
         }

         var13 = 0;
         if (var15 < 3) {
            for(int var19 = 0; var19 < var12.length; ++var19) {
               if (var19 > 2) {
                  for(int var9 = 0; var9 < 10; ++var9) {
                     if (var12[var19] == this.sp[var9].D) {
                        this.sp[var9].q = 0;
                     }
                  }
               } else {
                  var3[var13] = var12[var19];
                  ++var13;

                  for(int var8 = 0; var8 < 10; ++var8) {
                     if (var12[var19] == this.sp[var8].D) {
                        di var16 = this.sp[var8];
                        this.K(var8);
                        this.sp[this.o()] = var16;
                     }
                  }
               }
            }
         } else {
            for(int var20 = 0; var20 < var12.length; ++var20) {
               if (var20 < 3) {
                  for(int var11 = 0; var11 < 10; ++var11) {
                     if (var12[var20] == this.sp[var11].D) {
                        this.sp[var11].q = 0;
                     }
                  }
               } else {
                  var3[var13] = var12[var20];
                  ++var13;

                  for(int var10 = 0; var10 < 10; ++var10) {
                     if (var12[var20] == this.sp[var10].D) {
                        di var17 = this.sp[var10];
                        this.K(var10);
                        this.sp[this.o()] = var17;
                     }
                  }
               }
            }
         }
      } else {
         int var18 = 0;

         for(int var21 = 0; var21 < 10; ++var21) {
            if (this.sp[var21].q == var1.q) {
               var3[var18] = this.sp[var21].D;
               ++var18;
            }
         }
      }

      D(var3);
      sx.D().M(var3, var2);
   }

   public final void c(byte var1) {
      this.o();
      this.sd = false;
      if (var1 == 0) {
         if (this.s9 == -1) {
            this.sp[super.S] = this.sb;
            this.sp[super.S].q = 0;
            this.sb = new di((byte)-1, true);
            if (this.si != super.S) {
               this.s();
               this.A();
            }

            this.si = -1;
         } else if (this.s9 >= 0) {
            this.sb = new di((byte)-1, true);
            if (this.si != super.S) {
               this.sp[super.S].q = 0;
               this.s();
               this.A();
            }
         }
      } else if (this.s9 == -1) {
         this.R(super.S);
         this.W();
      } else if (this.s9 >= 0) {
         this.R(super.S);
         this.W();
         this.sp[this.si].q = (byte)this.s9;
      }

      this.s9 = c(23541, 1212102323649342144L);
      this.s(false);
   }

   private void m(int var1) {
      for(int var2 = 9; var2 > var1; --var2) {
         this.sp[var2] = this.sp[var2 - 1];
      }

      this.R(var1);
   }

   private void K(int var1) {
      for(int var2 = var1; var2 < 9; ++var2) {
         this.sp[var2] = this.sp[var2 + 1];
      }

      this.R(9);
      this.se[var1] = -1;
   }

   public final void y(Graphics var1) {
      this.v(var1);
      super.y(var1);
   }

   public final void R(Graphics var1) {
      int var2 = _9.j;
      if (_u.a || _u.Q3) {
         var2 = 1;
      }

      for(int var3 = 0; var3 < _u.q; ++var3) {
         m6 var4;
         if ((var4 = (m6)_u.QS.elementAt(var3)).Y != -1) {
            if (var4.Y != GameMidlet.a.Y || !_u.a) {
               var4.B(var1, var4.H * var2, var4.G * var2, false);
            }

            var4.d(var1, var4.H * var2, var4.G * var2);
            _u.F(var1, var4.H * var2, (var4.G - 50) * var2 - 10 * (var2 - 1), var4);
         }
      }

   }

   public final void v(Graphics var1) {
      super.v(var1);
      this.R(var1);
      long var2;
      if (_u.a && !_u.Qh && (var2 = (long)_u.QL - _u.W) > 0L && sj != null && sj[0] != null) {
         vo.h.R(var1, String.valueOf(var2), vo.f, sj[0].X + _9.N + 10, 2);
      }

      if (_u.a) {
         Graphics var3 = var1;
         _e var7 = this;

         for(int var4 = 0; var4 < 4; ++var4) {
            m6 var5;
            if ((var5 = (m6)_u.QS.elementAt(var4)).Y != -1 && (vo.N >= 160 || var5.Y == var7.f)) {
               int var6 = _u.Q(var7.f);
               if (var4 != var6 || vo.v % 20 > 5 && var4 == var6 || var7.s6) {
                  vo.p.R(var3, var5.R() + " " + cx.C(), sj[_u.I[var4]].e, sj[_u.I[var4]].X, sj[_u.I[var4]].A);
               }
            }
         }

         this.G(var1);
         if (this.sl) {
            this.sK.Y = this.sZ.e;
            this.sK.k = this.sZ.X;
            if (vo.N > 176) {
               this.sK.C(var1);
            } else {
               this.sK.J(var1, false);
            }
         }

         if (this.s2) {
            if (vo.N > 176) {
               this.sD.C(var1);
            } else {
               this.sD.J(var1, false);
            }
         }

         if (this.s5) {
            di var8;
            (var8 = new di((byte)this.sI, true)).Y = this.so.e;
            var8.k = this.so.X;
            if (vo.N > 176) {
               var8.C(var1);
            } else {
               var8.J(var1, false);
            }
         }

         if (vo.O == 0 && super.S != -1 && !_u.Q3 && !this.s6) {
            if (this.sR == 4) {
               ta var10000 = this.sS;
               var10000.X += 2;
            }

            if (this.sR == 8) {
               ta var11 = this.sS;
               var11.X -= 2;
               this.sR = 0;
            }

            ++this.sR;
            int var9 = 0;
            if (this.se[super.S] == 0) {
               var9 = 10 * (vo.O + 1);
            }

            if (this.sb.D != -1) {
               var9 = -10;
            }

            if (this.sp[super.S] != null) {
               _w.S().wt.H(0, this.sU - _u.QH / 2 + super.S * sx + _w.S().wt.G / 2, this.sX.X - _u.w / 2 - 4 - var9, 0, 33, var1);
            }
         }

         if (!this.s6) {
            int var10 = _u.Q(this.sW);
            var1.drawImage(_u.P, sj[_u.I[var10]].e, sj[_u.I[var10]].X - 8, 3);
         }
      }

      _u.f(var1);
   }

   private void G(Graphics param1) {
      // $FF: Couldn't be decompiled
   }

   private void v(int var1, int var2, int var3, Graphics var4) {
      int var5 = 0;
      switch (var1) {
         case 1:
         case 4:
            this.getClass();
            var5 = c(16969, 8541101855497778039L);
            break;
         case 2:
         case 5:
            this.getClass();
            var5 = c(21130, 2733938591058158518L);
            break;
         case 3:
         case 6:
            this.getClass();
            var5 = c(31205, 2266610290785896664L);
      }

      var4.setColor(var5);
      var4.fillRect(var2 - _u.QH / 2 + 2, var3 - _u.w / 2 + 22, 7, 2);
   }

   private void A() {
      this.sN = c(19540, 832045130996120928L);
      _e var1 = this;

      label147:
      for(int var2 = 0; var2 < 8 && !var1.H(var1.sp[var2].q); ++var2) {
         int[] var3 = new int[6];

         for(int var4 = 0; var4 < 6; ++var4) {
            var3[var4] = -1;
         }

         for(int var11 = 0; var11 < 3; ++var11) {
            if (var1.sp[var2 + var11].q != 0) {
               break label147;
            }

            var3[var11] = var1.sp[var2 + var11].D;
         }

         if (E(var3) || c(var3)) {
            ++var1.sN;

            for(int var12 = 0; var12 < 3; ++var12) {
               var1.sp[var2 + var12].q = (byte)var1.sN;
            }

            var2 += 2;
         }
      }

      for(int var9 = 0; var9 < 10; ++var9) {
         if (!this.H(this.sp[var9].q) && this.sp[var9].q == 0 && this.sp[var9].D != -1) {
            int var10 = var9;
            var1 = this;
            if (this.sp[var9].q == 0 && this.sp[var9].D != -1) {
               int var13 = 0;
               int var5 = 0;
               if (var9 > 0 && this.sp[var9 - 1].q != 0 && this.sp[var9 - 1].D != -1) {
                  int[] var6 = new int[10];

                  for(int var7 = 0; var7 < 10; ++var7) {
                     if (var1.sp[var7].q == var1.sp[var10 - 1].q) {
                        var6[var7] = var1.sp[var7].D;
                        var13 += var6[var7] / 4 + 1;
                     } else {
                        var6[var7] = -1;
                     }
                  }

                  int[] var17;
                  (var17 = D(var6))[9] = var1.sp[var10].D;
                  if (!E(var6 = D(var17)) && !c(var6)) {
                     var13 = 0;
                  }
               }

               if (var10 < 9 && (var10 == 0 || var10 != 0 && var1.sp[var10 + 1].q != var1.sp[var10 - 1].q) && var1.sp[var10 + 1].q != 0 && var1.sp[var10 + 1].D != -1) {
                  int[] var15 = new int[10];

                  for(int var18 = 0; var18 < 10; ++var18) {
                     if (var1.sp[var18].q == var1.sp[var10 + 1].q) {
                        var15[var18] = var1.sp[var18].D;
                        var5 += var15[var18] / 4 + 1;
                     } else {
                        var15[var18] = -1;
                     }
                  }

                  int[] var19;
                  (var19 = D(var15))[9] = var1.sp[var10].D;
                  if (!E(var15 = D(var19)) && !c(var15)) {
                     var5 = 0;
                  }
               }

               if (var13 < var5) {
                  var1.sp[var10].q = var1.sp[var10 + 1].q;
               } else if (var13 > 0) {
                  var1.sp[var10].q = var1.sp[var10 - 1].q;
               }
            }
         }
      }

      if (this.sT + (this.sN - 3) == 3) {
         super.g = this.sy;
      }

   }

   private void s() {
      byte var1 = 0;

      for(int var2 = 0; var2 < 10; ++var2) {
         if (this.H(this.sp[var2].q)) {
            return;
         }

         if (this.sp[var2].q != 0 && var1 != this.sp[var2].q) {
            var1 = this.sp[var2].q;
            --this.sN;
         }

         this.sp[var2].q = 0;
      }

   }

   private boolean H(int var1) {
      for(int var2 = 0; var2 < 3; ++var2) {
         if (this.s0[var2].q == 0) {
            return false;
         }

         if (this.s0[var2].q == var1) {
            return true;
         }
      }

      return false;
   }

   public final void z(byte var1, Vector var2, int var3, int var4) {
      super.C();
      this.T();
      this.t();
      _u.r = (long)vo.I();
      super.f = var3;
      this.sQ = super.f;
      _u.QL = var1;
      this.sW = var4;
      _u.a = true;
      var1 = var2.size();

      for(int var6 = 0; var6 < var1; ++var6) {
         di var7 = (di)var2.elementAt(var6);
         this.sp[var6] = new di(var7.D, true);
         this.sp[var6].Y = vo.f;
         this.sp[var6].k = vo.V;
         this.sp[var6].Q = true;
      }

      D(this.sp);
      this.A();
      if (super.f != GameMidlet.a.Y) {
         this.e();
      }

      this.O();
      this.s(false);
   }

   public final void U() {
      this.o();
      super.U();
      this.W();
      int var1 = 0;
      int var2 = -1;

      for(int var3 = 0; var3 < 10; ++var3) {
         if (this.se[var3] == 0) {
            ++var1;
            var2 = var3;
         }
      }

      if (var1 > 1) {
         vo.I(cx.de);
      } else if (var2 == -1) {
         vo.I(cx.BY);
      } else {
         boolean var4;
         if (this.sp[var2].q != 0 && !this.e(var2)) {
            vo.I(cx.Bg);
            var4 = false;
         } else {
            var4 = true;
         }

         if (var4) {
            this.e();
            _u.b();
            sx.D().c(this.sp[var2].D);
         }

      }
   }

   public final void D(int var1, int var2, int var3, byte var4) {
      if (var3 == -1) {
         this.G();
         vo.I(cx.d_);
      } else {
         if (var1 == GameMidlet.a.Y) {
            this.o();
         }

         this.e();
         _u.r = (long)vo.I();
         int var5;
         if ((var5 = _u.Q(var2)) != -1) {
            this.so.e = _u.l[_u.I[var5]].e;
            if (var2 == GameMidlet.a.Y) {
               this.so.e = this.sX.e + super.S * sx;
            }

            if (var1 == GameMidlet.a.Y) {
               if (S(this.sG[_u.s]) != -1 && S(this.sG[_u.s]) <= 3) {
                  this.M();
               }

               this.s();
               this.A();
            }

            this.so.X = _u.l[_u.I[var5]].X;
            this.sI = var3;
            super.f = var1;
            this.sQ = var2;
            this.sn[var5] = var4;
            this.s5 = true;
            int var10002 = this.s_[var5]++;
         }

      }
   }

   public final void v(int var1, int var2) {
      if (_u.Q(var1) != -1) {
         this.sW = var2;
         if (var1 == GameMidlet.a.Y && super.f != var1) {
            this.M();
            this.s(false);
         }

         super.f = var1;
         _u.r = (long)vo.I();
      }

   }

   private void Z() {
      for(int var1 = 0; var1 < this.se.length; ++var1) {
         this.se[var1] = -1;
      }

   }

   public final void Y(boolean var1, int[] var2, boolean var3, int var4) {
      int var5 = _u.Q(var4);
      if (!var1) {
         vo.I(cx.Jm);
      } else {
         if (var4 == GameMidlet.a.Y) {
            this.o();
         }

         this.Z();
         this.sw = var3;
         var1 = 1;

         for(int var8 = 0; var8 < this.sP[var5].length; ++var8) {
            if (this.sP[var5][var8] == -1) {
               if (var1 == 1) {
                  var1 = var8;
                  break;
               }

               var1 = 1;
            } else {
               var1 = 0;
            }
         }

         for(int var9 = var1; var9 < var2.length; ++var9) {
            if (var2[var9 - var1] != -1) {
               this.sP[var5][var9] = var2[var9 - var1];
            }
         }

         if (GameMidlet.a.Y == var4) {
            this.sL = true;

            for(int var10 = 0; var10 < 10; ++var10) {
               for(int var7 = 0; var7 < var2.length; ++var7) {
                  if (this.sp[var10].D == var2[var7]) {
                     this.R(var10);
                     break;
                  }
               }
            }

            this.G();
            this.sp = D(this.sp);
            if (this.sp[super.S].D == -1) {
               super.S = this.o() - 1;
            }

            this.s(false);
         }

         if (this.sw) {
            this.s6 = true;
            this.k();
         }

         this.sH[var5] = 0;

         for(int var11 = 0; var11 < this.sP[var5].length; ++var11) {
            if (this.sP[var5][var11] != -1) {
               int var10002 = this.sH[var5]++;
            }
         }

      }
   }

   public final void l(int[] var1, int[][] var2) {
      this.o();
      int var3 = 1000;

      for(int var4 = 0; var4 < 4; ++var4) {
         if (var1[var4] >= 0 && var1[var4] < var3) {
            var3 = var1[var4];
            this.sE = var4;
         }

         this.sc[var4] = var1[var4];
      }

      this.s3 = var2;

      for(int var6 = 0; var6 < 4; ++var6) {
         this.sO[var6] = (byte)Y(var2[var6]);
      }

      this.s6 = true;
      this.k();

      for(int var7 = 0; var7 < 4; ++var7) {
         m6 var5;
         if ((var5 = (m6)_u.QS.elementAt(var7)) != null && var5.Y != -1 && this.sc[var7] != -1) {
            if (this.sc[var7] == -2) {
               _u.p(var5.Y, cx.J6);
            } else if (var7 == this.sE) {
               _u.p(var5.Y, cx.BE);
            } else {
               _u.p(var5.Y, cx.Ge);
            }

            var5.g = false;
         }
      }

      GameMidlet.a.g = false;
      this.s(false);
   }

   public final void u() {
      this.s6 = true;
      this.k();
      if (!_u.Q3) {
         this.sE = _u.s;
         _u.p(((m6)_u.QS.elementAt(this.sE)).Y, cx.BE);
      }

      _u.a = true;
   }

   public final void t(int var1) {
      this.s6 = true;
      this.k();
      this.sE = var1;
      this.sw = true;
      _u.p(this.sE, cx.BG);
      _u.p(this.sQ, cx.Jj);
   }

   private boolean e(int var1) {
      int var2 = -1;

      for(int var3 = 0; var3 < 3; ++var3) {
         if (this.s0[var3].q != 0 && this.s0[var3].q == this.sp[var1].q) {
            var2 = var3;
            break;
         }
      }

      if (var2 == -1) {
         if (this.sp[var1].q != 0) {
            int[] var15 = new int[10];

            for(int var18 = 0; var18 < 10; ++var18) {
               if (this.sp[var18].q == this.sp[var1].q && this.se[var18] == -1 && var18 != var1) {
                  var15[var18] = this.sp[var18].D;
               } else {
                  var15[var18] = -1;
               }
            }

            if (!E(var15 = D(var15)) && !c(var15)) {
               for(int var19 = 0; var19 < 10; ++var19) {
                  if (var19 != var1 && this.sp[var19].q == this.sp[var1].q) {
                     this.sp[var19].q = 0;
                  }
               }

               this.sp[var1].q = 0;
            }
         }

         return true;
      } else {
         int[] var12 = new int[10];

         for(int var4 = 0; var4 < 10; ++var4) {
            if (this.sp[var4].q == this.s0[var2].q && this.se[var4] == -1 && var4 != var1) {
               var12[var4] = this.sp[var4].D;
            } else {
               var12[var4] = -1;
            }
         }

         var12 = D(var12);
         int var17 = -1;
         var1 = 0;

         for(int var5 = 0; var5 < 10; ++var5) {
            if (var12[var5] == this.s0[var2].D) {
               var17 = var5;
            }
         }

         for(int var20 = 0; var20 < 9 && var12[var20 + 1] != -1 && (var12[var20 + 1] / 4 == var12[var20] / 4 || var12[var20 + 1] / 4 - var12[var20] / 4 == 1 && var12[var20] % 4 == var12[var20 + 1] % 4); ++var20) {
            var1 = var20 + 1;
         }

         if (var17 > var1 && var1 > 1) {
            return false;
         } else if (var1 > 1) {
            for(int var22 = var1 + 1; var22 < 10; ++var22) {
               for(int var11 = 0; var11 < 10; ++var11) {
                  if (var12[var22] == this.sp[var11].D) {
                     this.sp[var11].q = 0;
                  }
               }
            }

            return true;
         } else {
            int[] var21 = new int[3];

            for(int var8 = 0; var8 < 3; ++var8) {
               var21[var8] = -1;
            }

            for(int var9 = 0; var9 <= var1; ++var9) {
               var21[var9] = var12[var9];
               var12[var9] = -1;
            }

            if (!E(var12 = D(var12)) && !c(var12)) {
               return false;
            } else {
               for(int var10 = 0; var10 < 3; ++var10) {
                  for(int var7 = 0; var7 < 10; ++var7) {
                     if (var21[var10] == this.sp[var7].D) {
                        this.sp[var7].q = 0;
                     }
                  }
               }

               return true;
            }
         }
      }
   }

   public final void F(boolean var1, int var2, int var3, byte var4) {
      int var5;
      if ((var5 = _u.Q(super.f)) != -1) {
         if (super.f == GameMidlet.a.Y) {
            this.o();
         }

         if (var1) {
            this.s2 = true;
            this.sD = new di((byte)this.sI, true);
            var1 = _u.Q(this.sQ);
            this.sD.Y = _u.l[_u.I[var1]].e;
            this.sD.k = _u.l[_u.I[var1]].X;
            int var6;
            if ((var6 = _u.Q(this.sQ)) != -1) {
               var1 = _u.Q(this.sW);
               if (var6 != var1) {
                  this.sG[var6][this.sn[var6]] = this.sG[var1][this.sn[var1]];
               }

               this.sG[var1][this.sn[var1]] = null;
               this.sW = var3;
               this.sn[var1] = var4;
               this.s_[var5] = this.sn[var5];
               this.s_[var1] = this.sn[var1];
            }

            int var10002 = this.sm[var5]++;
            if (super.f == GameMidlet.a.Y) {
               ++this.sT;
               if (S(this.sG[_u.s]) == 3) {
                  this.H();
               } else {
                  this.G();
               }

               --var2;

               while(var2 >= 0) {
                  for(int var9 = 0; var9 < 10; ++var9) {
                     if (this.sp[var9].D == this.sq[var2]) {
                        this.sp[var9].q = (byte)this.sT;
                        this.sp[this.o()] = this.sp[var9];
                        this.K(var9);
                     }
                  }

                  --var2;
               }

               var1 = this.o();
               this.sp[var1] = new di((byte)this.sI, true);
               this.sp[var1].q = (byte)this.sT;

               for(int var12 = 0; var12 < 3; ++var12) {
                  if (this.s0[var12].D == -1) {
                     this.s0[var12] = this.sp[var1];
                     break;
                  }
               }

               this.s();
               this.A();
            }

            this.sv[var5][Y(this.sv[var5])] = this.sI;
            this.Z();
         } else if (super.f == GameMidlet.a.Y) {
            vo.I(cx.dv);
            this.M();
         }

         if (GameMidlet.a.Y == super.f || GameMidlet.a.Y == this.sQ) {
            this.s(false);
         }
      }

   }

   private void y() {
      this.o();
      this.W();
      this.e();
      _u.b();
      sx.D().a();
   }

   public final void q(int var1) {
      this.o();
      _e var2 = this;
      int var3 = 0;

      while(true) {
         if (var3 >= 10) {
            var5 = -1;
            break;
         }

         if (var2.sp[var3].D == -1) {
            var5 = var3;
            break;
         }

         if (var2.H(var2.sp[var3].q)) {
            for(int var4 = 9; var4 > var3; --var4) {
               var2.sp[var4] = var2.sp[var4 - 1];
            }

            var5 = var3;
            break;
         }

         ++var3;
      }

      this.s4 = var5;
      this.sl = true;
      this.sK = new di((byte)var1, true);
   }

   public final void y(boolean var1, byte var2) {
      int var3;
      if ((var3 = _u.Q(super.f)) != -1) {
         if (super.f == GameMidlet.a.Y) {
            this.o();
         }

         if (var1) {
            if (GameMidlet.a.Y == super.f) {
               for(int var7 = 0; var7 < 10 && this.sp[var7].D != -1; ++var7) {
                  if (var2 == this.sp[var7].D) {
                     this.R(var7);
                     break;
                  }
               }

               this.s(false);
            }

            var1 = 0;
            int[] var4 = new int[6];

            for(int var5 = 0; var5 < 6; ++var5) {
               var4[var5] = -1;
            }

            for(int var9 = 0; var9 < this.sP[var3].length; ++var9) {
               if (this.sP[var3][var9] != -1) {
                  var4[var1] = this.sP[var3][var9];
                  ++var1;
               } else {
                  var1 = 0;
                  var4[5] = var2;
                  D(var4);
                  if (E(var4) || c(var4)) {
                     for(int var6 = 11; var6 > var9; --var6) {
                        if (var6 - 1 >= 0) {
                           this.sP[var3][var6] = this.sP[var3][var6 - 1];
                        }
                     }

                     this.sP[var3][var9] = var2;
                  }

                  for(int var10 = 0; var10 < 6; ++var10) {
                     var4[var10] = -1;
                  }
               }
            }
         }
      }

   }

   private int o() {
      for(int var1 = 0; var1 < 10; ++var1) {
         if ((this.sb.D == -1 || var1 != super.S) && this.sp[var1].D == -1) {
            return var1;
         }
      }

      return -1;
   }

   private static int S(di[] var0) {
      for(int var1 = 0; var1 < var0.length; ++var1) {
         if (var0[var1] == null) {
            return var1;
         }
      }

      return -1;
   }

   private static int Y(int[] var0) {
      for(int var1 = 0; var1 < var0.length; ++var1) {
         if (var0[var1] == -1) {
            return var1;
         }
      }

      return -1;
   }

   public final void Q(byte var1, byte var2, int var3, int var4, Vector var5) {
      super.Q(var1, var2, var3, var4, var5);
      GameMidlet.a.g = false;
      _u.Qq = 0;
   }

   private static int[] D(int[] var0) {
      for(int var1 = 0; var1 < var0.length - 1; ++var1) {
         for(int var2 = var1 + 1; var2 < var0.length; ++var2) {
            int var3;
            if (var0[var2] != -1 && ((var3 = var0[var1]) > var0[var2] || var3 == -1)) {
               var0[var1] = var0[var2];
               var0[var2] = var3;
            }
         }
      }

      return var0;
   }

   private static di[] D(di[] var0) {
      for(int var1 = 0; var1 < var0.length - 1; ++var1) {
         for(int var2 = var1 + 1; var2 < var0.length; ++var2) {
            di var3;
            if (var0[var2].D != -1 && ((var3 = var0[var1]).D > var0[var2].D || var3.D == -1)) {
               var0[var1] = var0[var2];
               var0[var2] = var3;
            }
         }
      }

      return var0;
   }

   private static boolean E(int[] var0) {
      var0 = D(var0);
      int var1 = 0;
      int var2 = 0;

      while(true) {
         if (var2 < var0.length - 1 && var0[var2 + 1] != -1) {
            if (var0[var2] - var0[var2 + 1] != 0 && var0[var2 + 1] / 4 - var0[var2] / 4 == 1 && var0[var2] % 4 - var0[var2 + 1] % 4 == 0) {
               ++var1;
               ++var2;
               continue;
            }

            return false;
         }

         if (var1 > 1) {
            return true;
         }

         return false;
      }
   }

   private static boolean c(int[] var0) {
      var0 = D(var0);
      int var1 = 0;
      int var2 = 0;

      while(true) {
         if (var2 < var0.length - 1 && var0[var2 + 1] != -1) {
            if (var0[var2] / 4 - var0[var2 + 1] / 4 == 0 && var0[var2] - var0[var2 + 1] != 0) {
               ++var1;
               ++var2;
               continue;
            }

            return false;
         }

         if (var1 > 1) {
            return true;
         }

         return false;
      }
   }

   public final void S(int var1, int var2, int var3, int[][] var4, int[][] var5, int var6) {
      this.t();
      _u.Q3 = true;
      _u.r = (long)vo.I();

      for(int var7 = 0; var7 < var4.length; ++var7) {
         for(int var8 = 0; var8 < var5[var7].length; ++var8) {
            if (var4[var7][var8] != -1) {
               this.sG[var7][var8] = new di((byte)var4[var7][var8], true);
            }
         }
      }

      this.sv = var5;
      _u.QL = var1;
      super.f = var2;
      this.sQ = var3;
      this.sW = var6;
      _u.a = true;

      for(int var9 = 0; var9 < 4; ++var9) {
         this.sG[_u.s][var9] = null;
      }

      for(int var10 = 0; var10 < 3; ++var10) {
         this.sv[_u.s][var10] = -1;
      }

      for(int var11 = 0; var11 < this.sP.length; ++var11) {
         this.sP[_u.s][var11] = -1;
      }

      for(int var12 = 0; var12 < this.s3.length; ++var12) {
         this.s3[_u.s][var12] = -1;
      }

      this.O();
      _j.V();
      if (vo.K && (sx = (vo.N - _u.QH / 2) / 10) > _u.QH / 3 << 1) {
         sx = _u.QH / 3 << 1;
      }

   }

   static {
      char[] var10003 = ":exZ\u0017\u0018\u000fg$y\u001b".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var34 = 85;
      char[] var10002 = var10003;
      int var19 = var10004;
      char[] var40;
      byte var50;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var40 = var10003;
         var10005 = var8;
         var50 = var10003[var8];
         var10007 = 85;
         var10006 = (char)var50;
         switch (var8 % 7) {
            case 0:
               var50 = 64;
               break;
            case 1:
               var50 = 95;
               break;
            case 2:
               var50 = 67;
               break;
            case 3:
               var50 = 32;
               break;
            case 4:
               var50 = 49;
               break;
            case 5:
               var50 = 57;
               break;
            default:
               var50 = 59;
         }
      } else {
         var34 = 85;
         var19 = var10004;
         if (var10004 <= var8) {
            String var46 = new String(var10003);
            var19 = -1;
            db = var46;
            long var9 = 5771115571058441024L;
            long[] var14 = new long[12];
            int var11 = 0;
            String var12 = "-\u0018K4\u0085ñ2Ïô[MØ+ÐLe(¼ÉÉßnü\u000eåÞF¢è'Ë\u0086\u008cä\u0015fÎÍ\u0013_\u0089kÏsv|ö\fÞ«0ßåþ},kÆyÑÛ·\u00ad\u0085»ý©îõô\fâW@Jùså\u0089Þ";
            int var13 = "-\u0018K4\u0085ñ2Ïô[MØ+ÐLe(¼ÉÉßnü\u000eåÞF¢è'Ë\u0086\u008cä\u0015fÎÍ\u0013_\u0089kÏsv|ö\fÞ«0ßåþ},kÆyÑÛ·\u00ad\u0085»ý©îõô\fâW@Jùså\u0089Þ".length();
            int var10 = 0;

            label91:
            while(true) {
               var19 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var19, var10).getBytes("ISO-8859-1");
               long[] var18 = var14;
               var19 = var11++;
               long var32 = ((long)var16[0] & 255L) << 56 | ((long)var16[1] & 255L) << 48 | ((long)var16[2] & 255L) << 40 | ((long)var16[3] & 255L) << 32 | ((long)var16[4] & 255L) << 24 | ((long)var16[5] & 255L) << 16 | ((long)var16[6] & 255L) << 8 | (long)var16[7] & 255L;
               byte var38 = -1;

               while(true) {
                  long var48 = var32 ^ var9;
                  switch (var38) {
                     case 0:
                        var18[var19] = var48;
                        if (var10 >= var13) {
                           ib = var14;
                           jb = new Integer[12];
                           sx = c(1558, 2264305337512867625L);
                           sM = c(14168, 8627390941245179488L);
                           return;
                        }
                        break;
                     default:
                        var18[var19] = var48;
                        if (var10 < var13) {
                           continue label91;
                        }

                        var12 = "69\u008c8d´\u0006#þ)|½ÍÝn~";
                        var13 = "69\u008c8d´\u0006#þ)|½ÍÝn~".length();
                        var10 = 0;
                  }

                  var19 = var10;
                  var10 += 8;
                  var16 = var12.substring(var19, var10).getBytes("ISO-8859-1");
                  var18 = var14;
                  var19 = var11++;
                  var32 = ((long)var16[0] & 255L) << 56 | ((long)var16[1] & 255L) << 48 | ((long)var16[2] & 255L) << 40 | ((long)var16[3] & 255L) << 32 | ((long)var16[4] & 255L) << 24 | ((long)var16[5] & 255L) << 16 | ((long)var16[6] & 255L) << 8 | (long)var16[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var40 = var10003;
         var10005 = var8;
         var50 = var10003[var8];
         var10007 = 85;
         var10006 = (char)var50;
         switch (var8 % 7) {
            case 0:
               var50 = 64;
               break;
            case 1:
               var50 = 95;
               break;
            case 2:
               var50 = 67;
               break;
            case 3:
               var50 = 32;
               break;
            case 4:
               var50 = 49;
               break;
            case 5:
               var50 = 57;
               break;
            default:
               var50 = 59;
         }
      }

      while(true) {
         var40[var10005] = (char)(var10006 ^ var10007 ^ var50);
         ++var8;
         if (var34 == 0) {
            var40 = var10002;
            var10005 = var34;
            var50 = var10002[var34];
            var10007 = var34;
            var10006 = (char)var50;
            switch (var8 % 7) {
               case 0:
                  var50 = 64;
                  break;
               case 1:
                  var50 = 95;
                  break;
               case 2:
                  var50 = 67;
                  break;
               case 3:
                  var50 = 32;
                  break;
               case 4:
                  var50 = 49;
                  break;
               case 5:
                  var50 = 57;
                  break;
               default:
                  var50 = 59;
            }
         } else {
            if (var19 <= var8) {
               String var43 = new String(var10002);
               var19 = -1;
               db = var43;
               long var0 = 5771115571058441024L;
               long[] var6 = new long[12];
               int var3 = 0;
               String var4 = "-\u0018K4\u0085ñ2Ïô[MØ+ÐLe(¼ÉÉßnü\u000eåÞF¢è'Ë\u0086\u008cä\u0015fÎÍ\u0013_\u0089kÏsv|ö\fÞ«0ßåþ},kÆyÑÛ·\u00ad\u0085»ý©îõô\fâW@Jùså\u0089Þ";
               int var5 = "-\u0018K4\u0085ñ2Ïô[MØ+ÐLe(¼ÉÉßnü\u000eåÞF¢è'Ë\u0086\u008cä\u0015fÎÍ\u0013_\u0089kÏsv|ö\fÞ«0ßåþ},kÆyÑÛ·\u00ad\u0085»ý©îõô\fâW@Jùså\u0089Þ".length();
               int var2 = 0;

               label37:
               while(true) {
                  var19 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
                  long[] var10000 = var6;
                  var19 = var3++;
                  long var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                  byte var36 = -1;

                  while(true) {
                     long var45 = var30 ^ var0;
                     switch (var36) {
                        case 0:
                           var10000[var19] = var45;
                           if (var2 >= var5) {
                              ib = var6;
                              jb = new Integer[12];
                              sx = c(1558, 2264305337512867625L);
                              sM = c(14168, 8627390941245179488L);
                              return;
                           }
                           break;
                        default:
                           var10000[var19] = var45;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "69\u008c8d´\u0006#þ)|½ÍÝn~";
                           var5 = "69\u008c8d´\u0006#þ)|½ÍÝn~".length();
                           var2 = 0;
                     }

                     var19 = var2;
                     var2 += 8;
                     var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
                     var10000 = var6;
                     var19 = var3++;
                     var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                     var36 = 0;
                  }
               }
            }

            var40 = var10002;
            var10005 = var8;
            var50 = var10002[var8];
            var10007 = var34;
            var10006 = (char)var50;
            switch (var8 % 7) {
               case 0:
                  var50 = 64;
                  break;
               case 1:
                  var50 = 95;
                  break;
               case 2:
                  var50 = 67;
                  break;
               case 3:
                  var50 = 32;
                  break;
               case 4:
                  var50 = 49;
                  break;
               case 5:
                  var50 = 57;
                  break;
               default:
                  var50 = 59;
            }
         }
      }
   }

   private static IOException a(IOException var0) {
      return var0;
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12606;
      if (jb[var3] == null) {
         jb[var3] = new Integer((int)(ib[var3] ^ var1));
      }

      return jb[var3];
   }
}
