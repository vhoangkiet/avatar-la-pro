import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class m6 extends m8 {
   private byte kF;
   public final int[] kQ = new int[]{0, -1, 0, 0};
   public int k5;
   public String F = "";
   public byte n;
   public Vector kS;
   public Vector q;
   public final Vector f = new Vector();
   public byte k0;
   public int kr;
   public int kd;
   public int kk;
   public String e;
   public String kC;
   public int kU;
   public boolean g;
   public boolean v = false;
   public byte kn = -1;
   private final byte ki;
   public byte Q;
   public byte o;
   public byte T;
   public short k3;
   public short kW;
   private boolean kJ = false;
   private boolean k8 = false;
   public int M = 0;
   public int k_ = -1;
   private int kA = 0;
   public short ks = (short)b(6912, 7571575327940498278L);
   public short kG = 0;
   public short kb;
   private short kw;
   private short X;
   public short kL = -1;
   public short R;
   public short s = -1;
   public short ke;
   public short kV = 0;
   public short k4 = -1;
   public short ku = -1;
   private int A = 0;
   public byte kl = -1;
   public boolean L;
   public static t E;
   public byte kP = 0;
   public byte ky = -1;
   public short k9 = (short)b(9007, 8324739234284432202L);
   public short c = (short)b(9183, 5342287546950380476L);
   public short kR = 0;
   public short kN = 0;
   public short j = (short)b(14513, 1724899242381209811L);
   public short u = (short)b(14513, 1724899242381209811L);
   public short kx;
   private short kh;
   public m6 kc;
   public static t N;
   public static t ko;
   private byte U = 0;
   private st kv;
   public String[] kj;
   private int ka;
   private static final byte[][] K;
   private static final byte[] z;
   public short k1 = 0;
   public boolean[][] kO;
   private short[] kT;
   private short[] kp;
   private short[] I;
   public int y = 0;
   public ta x;
   public boolean C;
   public boolean kz;
   public boolean kK;
   public int[] B;
   private static final String[] ab;
   private static final long[] db;
   private static final Integer[] eb;

   public m6() {
      super.b = 0;
      super.p = (short)b(22440, 5684612139894284240L);
      this.kF = (byte)tn.W(9);
      this.ki = (byte)(tn.W(30) + 10);
   }

   public final int d() {
      return this.kQ[0];
   }

   public final void g(int var1) {
      this.kQ[0] = var1;
      this.F = vo.b(this.kQ[0]) + cx.Jd;
      if (this == GameMidlet.a) {
         c4.T(var1);
      }

   }

   public final int R() {
      return d9.x ? this.kQ[3] : this.kQ[0];
   }

   public final void L(int var1) {
      if (d9.x) {
         this.kQ[3] = var1;
      } else {
         this.kQ[0] = var1;
      }
   }

   public final void b(int var1) {
      this.kQ[2] = var1;
   }

   public final void V(Graphics var1) {
      if ((super.H + 15) * mb.P >= qq.W().u && (super.H - 15) * mb.P <= qq.W().u + vo.N && !super.Z && (vo.O <= 0 || vo.GB != _k.D())) {
         if (super.w != 14) {
            var1.drawImage(m9.v, (super.H + (super.r == 2 ? 2 : -2)) * mb.P, (super.G - 1) * mb.P, 3);
         }

         int var2 = this.kS.size();
         boolean var3 = false;

         for(int var4 = 0; var4 < var2; ++var4) {
            wn var5;
            if ((var5 = k9.J(((e)this.kS.elementAt(var4)).X)) != null && (super.w != 14 || var5.A == 30 || var5.A == 40 || var5.A == 50)) {
               if (var5.A == 40) {
                  if (this.ks != 4) {
                     var5 = k9.J(this.ks);
                  } else if ((this.ks == 4 || this.ks == 6) && this.X < 1 + this.n) {
                     var3 = true;
                  }
               }

               if (m9.r != 24 && m9.r != 53 || k9.Y(var5.A) || var5.A == 52) {
                  var5.s(var1, super.a, super.H * mb.P, (super.G + super.W + this.k0 + super.t) * mb.P, super.r);
                  if (var3) {
                     var3 = false;
                     var5 = k9.J((short)606);
                     if (m9.r != 24 && m9.r != 53 || k9.Y(var5.A) || var5.A == 52) {
                        var5.s(var1, super.a, super.H * mb.P, (super.G + super.W + this.k0 + super.t) * mb.P, super.r);
                     }
                  }
               }
            }
         }

         if ((_v.i().O[0] == 0 || this == m9.u) && m9.r != 24) {
            this.d(var1, super.H * mb.P, (super.G + super.t) * mb.P - _9.N);
         }

         if (this.kv != null) {
            Graphics var7 = var1;
            st var9 = this.kv;

            for(int var6 = 0; var6 < 3; ++var6) {
               ko.H(var9.y[var6] / 3, (var9.x + var9.S[var6]) * _9.j, (var9.R + var9.P[var6]) * _9.j, 0, 3, var7);
            }
         }

         if (this.U > 0 && this.M == -2) {
            N.H(vo.v % 6 >= 3 ? 0 : 1, super.H * mb.P, super.G * mb.P - super.p / 2, 0, 3, var1);
         }

         super.V(var1);
      }

   }

   public final void B(Graphics var1, int var2, int var3, boolean var4) {
      var1.drawImage(m9.v, var2 + (super.r == 2 ? 2 : -2), var3 - 1, 3);
      if (this.kS != null) {
         int var5 = this.kS.size();

         for(int var6 = 0; var6 < var5; ++var6) {
            wn var7;
            if ((var7 = k9.J(((e)this.kS.elementAt(var6)).X)) != null) {
               if (var7.A == 40 && this.ks != 4) {
                  var7 = k9.J(this.ks);
               }

               var7.s(var1, super.a, var2, var3, super.r);
            }
         }
      }

      if (var4) {
         this.d(var1, var2, var3 - _9.N);
      }

      super.V(var1);
   }

   public final void d(Graphics var1, int var2, int var3) {
      byte var4 = 0;
      var3 = var3 - super.p * mb.P + (super.W + this.k0) * mb.P;
      if (this.s != -1) {
         var4 = 7;
         k9.J(var1, this.s, var2 + z[super.r] * mb.P - this.kw / 2, var3 + _9.N / 2, 3);
      }

      var2 += (z[super.r] + var4) * mb.P;
      if (this.k4 != -1) {
         k9.J(var1, this.k4, var2 + this.kw / 2 + 6 * mb.P, var3 + _9.N / 2, 3);
      }

      if (this.kl != -1) {
         E.H(this.kl, var2 + this.kw / 2 + 7 * mb.P, var3 + 3, 0, 3, var1);
      }

      if (super.Y == GameMidlet.a.Y) {
         vo.Ga.R(var1, super.S, var2, var3, 2);
      } else {
         vo.p.R(var1, super.S, var2, var3, 2);
      }
   }

   public final void G(int var1) {
      this.kU = var1;
      int var2 = 1;

      while(true) {
         int var3 = var2 * 100;
         if ((var1 -= var3) < 0) {
            this.kW = (byte)var2;
            this.Q = (byte)(var1 * 100 / (var2 * 100));
            return;
         }

         ++var2;
      }
   }

   public final void Q(e var1) {
      if (this.kS == null) {
         this.kS = new Vector();
      }

      this.kS.addElement(var1);
   }

   public final void Z(String var1) {
      super.S = var1;
      if (var1.length() > 7) {
         this.e = var1.substring(0, 6) + ab[5];
      } else {
         this.e = var1;
      }

      this.kw = (short)vo.Ga.Q(var1);
   }

   public final void U(int var1) {
      this.ks = (short)var1;
   }

   public final void S() {
      if (this.kv != null) {
         st var1 = this.kv;

         for(int var2 = 0; var2 < 3; ++var2) {
            int var10002 = var1.P[var2]--;
            if (var1.P[var2] < -60) {
               var1.P[var2] = 0;
               var1.g[var2] = 6;
            }

            ++var1.y[var2];
            if (var1.y[var2] == 6) {
               var1.y[var2] = 0;
            }

            int[] var8 = var1.S;
            var8[var2] += var1.B[var2] << 1;
            if (var1.B[var2] == 1) {
               if (var1.S[var2] > 10 - tn.h(var1.P[var2] / 10)) {
                  var1.B[var2] = -1;
                  if (var1.g[var2] > 0) {
                     --var1.g[var2];
                  }
               }
            } else {
               if (var1.S[var2] < -(10 - tn.h(var1.P[var2] / 10))) {
                  var1.B[var2] = 1;
               }

               if (var1.g[var2] > 0) {
                  --var1.g[var2];
               }
            }
         }
      }

      if (this.kJ && vo.v % 20 == 10) {
         this.G();
      }

      if (this.v && (!d9.T5 || super.Y != d9.P && super.Y != d9.Tq) && this.f.size() == 0 && super.H == super.V && super.G == super.h) {
         m9.e(this);
         if (d9.TM != null && d9.TM.Y == super.Y) {
            d9.TM = null;
            m9.u = null;
         }
      }

      if (super.V == super.H && super.h == super.G && this.y >= 0) {
         --this.y;
         if (this.y < 0) {
            this.y = -1;
            this.k8 = false;
            this.M = 0;
            if (this == GameMidlet.a) {
               m9.B = -1;
            }
         } else {
            int var4 = (this.I[this.y] & 255) * m9.z + m9.z / 2;
            int var6 = (this.I[this.y] >> 8) * m9.z + m9.z / 2;
            if (this.y == 1) {
               GameMidlet.a.k8 = true;
               var4 = this.x.e / _9.j;
               var6 = this.x.X / _9.j;
               this.y = 0;
            }

            if (this != GameMidlet.a) {
               super.w = 1;
               this.a(var4, var6);
            } else if (!this.z(var4 - super.H, var6 - super.G) && !this.j(var4 - super.H, var6 - super.G)) {
               if (!m9.M(m9.u(var4, var6))) {
                  super.w = 1;
                  this.a(var4, var6);
               }
            } else {
               this.y = 0;
               this.D();
               this.k8 = false;
            }
         }
      }

      this.J();
      if (this.q != null) {
         for(int var5 = 0; var5 < this.q.size(); ++var5) {
            en var7;
            if ((var7 = (en)this.q.elementAt(var5)).T == this.k1) {
               this.k1 = 0;
               this.ks = var7.M;
               this.q.removeElement(var7);
               break;
            }
         }

         ++this.k1;
      }

   }

   public final void H(int var1) {
      if (var1 < 0) {
         super.a = K[0][this.kF];
      } else {
         super.a = K[var1][this.kF];
      }
   }

   public final void J() {
      boolean var1 = _j.R();
      if (this.X <= 0) {
         this.X = (short)(10 + tn.W(70) / (this.n + 1));
      }

      --this.X;
      ++this.kF;
      if (this.kF >= 10) {
         this.kF = 0;
      }

      label354: {
         if (super.w < 0) {
            super.a = K[0][this.kF];
            if (!var1) {
               break label354;
            }
         }

         if (super.w < K.length) {
            super.a = K[super.w][this.kF];
         }
      }

      if (this.kG != 0 || this.ks == 11 || this.ks == 7 || this.ks == 9) {
         label376: {
            if (this.kG == 0) {
               this.kb = this.ks;
            }

            ++this.kG;
            if (this.kG % 10 > 5) {
               if (this.kG > 45) {
                  this.kG = 0;
               }

               this.ks = (short)b(16380, 5182739790815033245L);
               if (!var1) {
                  break label376;
               }
            }

            short var2 = this.kb;
            this.ks = var2;
         }
      }

      if ((this != GameMidlet.a || this.M != 0 || vo.GB == _u.G) && super.w != 10) {
         label361: {
            if (tn.W(super.H, super.G + super.t, super.V, super.h) <= super.O) {
               if (super.D && this.kh == 0) {
                  this.kh = 0;
                  super.D = false;
                  super.t = 0;
               }

               if (this.kc != null && this.U == 0) {
                  label372: {
                     if (this.M == -2) {
                        this.U = (byte)b(29895, 2871361640070626475L);
                        if (!var1) {
                           break label372;
                        }
                     }

                     if (this.M == 11) {
                        this.U = (byte)b(27435, 525589827891503960L);
                        this.ks = (short)b(25151, 5188896497757071950L);
                        this.kc.ks = (short)b(2293, 8345634271534792856L);
                        this.kv = new st(super.H, super.G);
                     }
                  }
               }

               label380: {
                  if (this.M == -5) {
                     this.T = super.r;
                     super.H = super.V;
                     super.G = super.h;
                     if (this.y <= 0) {
                        this.M = 0;
                     }

                     if (vo.Gs == null) {
                        d9.b(super.H, super.G, super.r, super.t);
                     }

                     if (!d9.T5 || GameMidlet.a.Y != super.Y) {
                        break label380;
                     }

                     super.r = 0;
                     if (!var1) {
                        break label380;
                     }
                  }

                  if (super.Y != GameMidlet.a.Y) {
                     super.V = super.H;
                     super.h = super.G + super.t;
                  }

                  if (this.f.size() == 0) {
                     if (super.w == 1) {
                        super.w = 0;
                     }

                     super.r = this.T;
                     if (!var1) {
                        break label380;
                     }
                  }

                  ta var4 = (ta)this.f.elementAt(0);
                  this.a(var4.e, var4.X + var4.k);
                  this.kh = var4.k;
                  if (var4.k != 0) {
                     super.D = true;
                  }

                  if (super.V == -1 && super.h == -1) {
                     super.V = super.H;
                     super.h = super.G + super.t;
                     if (super.w == 14) {
                        m9.A[super.G / m9.z * m9.h + super.H / m9.z] = 112;
                     }

                     super.w = (byte)var4.A;
                     if (super.w == 14) {
                        super.G = super.h;
                        super.H = super.V;
                        m9.A[super.G / m9.z * m9.h + super.H / m9.z] = 90;
                     }

                     int var3;
                     if ((super.w == 2 || super.w == 13 || super.w == 4) && (var3 = (super.G - m9.z) / m9.z * m9.h + super.H / m9.z) >= 0 && var3 < m9.A.length) {
                        if (super.w == 4 && m9.A[var3] == 67) {
                           this.k0 = (byte)b(1229, 693477125721574565L);
                        }

                        int var5 = m9.d(super.H, super.G - 10);
                        super.h = super.G;
                        if (var5 != -1) {
                           if ((var3 = m9.A[var5]) == 92) {
                              this.k0 = (byte)b(1229, 693477125721574565L);
                           }

                           if (var3 == 79 || var3 == 92 || var3 == 90 || var3 == 54) {
                              m9.A[var5] = 90;
                           }
                        }
                     }
                  } else {
                     this.T = (byte)var4.A;
                     super.r = this.T;
                  }

                  this.f.removeElementAt(0);
               }

               if (this.M == 0 || this.M == -5) {
                  break label361;
               }

               if (super.Y == this.kd && m9.E(this.kr) == null) {
                  this.M = 0;
                  this.kr = -1;
                  if (!var1) {
                     break label361;
                  }
               }

               if (this.kr == -1 || this.kd == -1) {
                  break label361;
               }

               m6 var6 = m9.E(this.kr);
               m6 var10;
               if ((var10 = m9.E(this.kd)) != null && var6 != null) {
                  label267: {
                     if (var10.H > var6.H) {
                        var10.r = var10.T = 2;
                        var6.r = var6.T = 0;
                        if (!var1) {
                           break label267;
                        }
                     }

                     var10.r = var10.T = 0;
                     var6.r = var6.T = 2;
                  }

                  if (super.Y == this.kr) {
                     if (this.ke > 0) {
                        --this.ke;
                        if (!var1) {
                           break label361;
                        }
                     }

                     switch (this.M) {
                        case -3:
                           if (m9.O == -1) {
                              ky var8 = new ky(2, 0);
                              vo.k.addElement(var8);
                           }

                           this.M = 0;
                           var10.M = 0;
                           break;
                        case 9:
                           label242: {
                              if (this == GameMidlet.a) {
                                 d9.x((byte)9);
                                 if (!var1) {
                                    break label242;
                                 }
                              }

                              if (GameMidlet.a.M == 8 && super.Y == GameMidlet.a.kr) {
                                 d9.x((byte)8);
                                 GameMidlet.a.M = 0;
                              }
                           }

                           d9.f(var10);
                           this.M = 0;
                           var10.M = 0;
                           if (!var1) {
                              break;
                           }
                        case 12:
                           var10.M = 0;
                           this.M = 0;
                     }

                     this.kk = -1;
                     this.kr = -1;
                     this.kd = -1;
                     break label361;
                  }
               } else {
                  if (var6 != null) {
                     var6.M = 0;
                     var6.Z = false;
                  }

                  if (var10 != null) {
                     var10.M = 0;
                     var10.Z = false;
                  }
               }

               if (!var1) {
                  break label361;
               }
            }

            this.A = tn.q(super.V - super.H, -(super.h - (super.G + super.t)));
            int var11 = super.O * tn.L(this.A) >> 10;
            int var7 = -(super.O * tn.V(this.A)) >> 10;
            if (this.k8 && this.M == -5 && GameMidlet.a.o(super.H + var11, super.G + super.t + var7)) {
               this.D();
               super.l = super.J = 0;
               if (!var1) {
                  break label361;
               }
            }

            super.l = var11;
            super.J = var7;
            super.k = 0;
            super.W = 0;
            this.k0 = 0;
            this.O(super.H + var11);
            if (super.H != super.V) {
               this.B();
            }

            if (super.G + super.t != super.h) {
               this.B();
            }

            super.w = 1;
         }
      }

      label229: {
         if (super.D) {
            super.H += super.l;
            super.t = (short)(super.t + super.J);
            if (super.Y != GameMidlet.a.Y || super.t >= -this.kV) {
               break label229;
            }

            super.t = (short)(-this.kV);
            if (!var1) {
               break label229;
            }
         }

         super.H += super.l;
         super.G += super.J;
      }

      super.W += super.k;
      if (super.w == 10) {
         ++super.k;
      }

      if (Math.abs(super.k) >= super.d || Math.abs(super.W) > 28) {
         super.w = 0;
         super.k = 0;
         super.W = 0;
      }

      if (this.k_ != -1 && super.w == 0) {
         label212: {
            ++this.k_;
            if (this.k_ > this.ki) {
               this.k_ = -1;
               if (!var1) {
                  break label212;
               }
            }

            if (this.k_ % 6 == 0) {
               this.h();
            }
         }
      }

      if (super.w == 0) {
         this.k0 = 0;
      }

      if (super.w == 1 && super.l == 0 && super.J == 0) {
         super.w = 0;
      }

      super.l = 0;
      super.J = 0;
      if (this.U > 0) {
         --this.U;
         if (this.U == 0) {
            label201: {
               if (this.M == -2) {
                  this.kc.w = (byte)b(6912, 7571575327940498278L);
                  this.kc.ks = (short)b(8521, 2729473180626708777L);
                  super.w = (byte)b(6912, 7571575327940498278L);
                  this.ks = (short)b(8521, 2729473180626708777L);
                  if (!var1) {
                     break label201;
                  }
               }

               if (this.M == 11) {
                  this.ks = (short)b(19820, 4181119780369728794L);
                  this.kc.ks = (short)b(19603, 2576025700911744230L);
               }
            }

            this.M = 0;
            this.kc.M = 0;
            this.kc = null;
            this.kv = null;
         }
      }

      if (this.kj != null) {
         super.m = new qe(100, this.kj[this.ka / 40], (byte)(this.kr >= b(10610, 7121675924666245404L) ? 1 : 0));
         ++this.ka;
         if (this.ka >= this.kj.length * 40) {
            label193: {
               if (super.Y >= b(27230, 2705247641820635690L)) {
                  this.ka = 0;
                  if (!var1) {
                     break label193;
                  }
               }

               this.kj = null;
            }
         }
      }

      super.S();
   }

   public final void g() {
      if (super.w != -1 && !super.Z && this.M == 0 && !d9.T5) {
         super.l = 0;
         super.J = 0;
         if (vo.GS[2]) {
            qq.W().A = 0L;
            this.k_ = -1;
            this.q();
            if (super.D) {
               super.J = -super.O;
            } else if (this.j(super.l, -(super.O - 1))) {
               if (!this.z(super.l, -(super.O - 1))) {
                  this.o(super.H + super.l, super.G - (super.O - 1));
               } else {
                  super.l = 0;
                  super.J = 0;
               }
            }
         } else if (vo.GS[8]) {
            qq.W().A = 0L;
            this.k_ = -1;
            this.B();
            this.V(0, 1);
            if (super.D) {
               super.J = super.O;
               if (super.t + super.O >= 0) {
                  super.t = 0;
                  if (m9.u(super.H, super.G + m9.z / 2) == 80) {
                     super.D = false;
                  } else {
                     super.J = 0;
                  }
               }
            } else if (!this.z(super.l, super.O - 1)) {
               this.j(super.l, super.O - 1);
            } else {
               super.l = 0;
               super.J = 0;
            }
         }

         if (vo.GS[4]) {
            qq.W().A = 0L;
            this.k_ = -1;
            if (this.kA == 0 && super.r == 2) {
               this.kA = b(10943, 6062022974664893141L);
            }

            super.r = (byte)b(20417, 1238420921079728042L);
            if (this.kA > 2) {
               if (super.D) {
                  super.l = -super.O;
               } else if (!this.z(-(super.O + 8), super.J)) {
                  this.j(-(super.O + 8), super.J);
                  this.V(-1, 0);
               } else {
                  super.l = 0;
                  super.J = 0;
               }
            }

            ++this.kA;
         } else if (vo.GS[6]) {
            qq.W().A = 0L;
            this.k_ = -1;
            if (this.kA == 0 && super.r == 0) {
               this.kA = b(26815, 2918047984540491983L);
            }

            super.r = 0;
            if (this.kA > 2) {
               if (super.D) {
                  super.l = super.O;
               } else if (!this.z(super.O + 6, super.J)) {
                  this.j(super.O + 6, super.J);
                  this.V(1, 0);
               } else {
                  super.l = 0;
                  super.J = 0;
               }
            }

            ++this.kA;
         } else {
            this.kA = 0;
         }

         boolean var1 = false;
         if (vo.Gw[2]) {
            if (vo.GS[4] || vo.GS[6] || vo.GS[8]) {
               var1 = true;
            }
         } else if (vo.Gw[4]) {
            if (vo.GS[2] || vo.GS[6] || vo.GS[8]) {
               var1 = true;
            }
         } else if (vo.Gw[6]) {
            if (vo.GS[4] || vo.GS[2] || vo.GS[8]) {
               var1 = true;
            }
         } else if (vo.Gw[8] && (vo.GS[4] || vo.GS[6] || vo.GS[2])) {
            var1 = true;
         }

         if (vo.P[2] || vo.P[4] || vo.P[6] || vo.P[8]) {
            var1 = true;
            vo.r();
         }

         if (var1 && super.w != 2 && super.w != 13 && super.w != 4 && !vo.P[2]) {
            d9.b(super.H, super.G, super.r, super.t);
         }

         if (super.l == 0 && super.J == 0 && super.w == 1) {
            super.w = 0;
         }

         if (super.D && (super.l != 0 || super.J != 0)) {
            super.w = 1;
         }

         vo.Gw[2] = vo.Gw[4] = vo.Gw[6] = vo.Gw[8] = false;
      }

   }

   public final void Z(byte var1) {
      if (super.w != 10) {
         if (var1 != 2 && var1 != 13 && var1 != 4) {
            if (super.w != 14) {
               super.w = 0;
            }
         } else {
            short var2;
            if ((var2 = m9.A[(super.G - 15) / m9.z * m9.h + super.H / m9.z]) != 79 && var2 != 81 && var2 != 54) {
               if (var2 == 92 || var2 == 67) {
                  this.k0 = (byte)b(1229, 693477125721574565L);
               }
            } else {
               this.k0 = (byte)b(11793, 9074028965008008830L);
               if (var2 == 81) {
                  this.k0 = (byte)(-6 * mb.P);
               }
            }

            super.w = var1;
         }

         if (var1 == 10) {
            this.h();
            return;
         }

         if (super.Y != GameMidlet.a.Y) {
            this.f.addElement(new ta(-1, -1, var1));
            return;
         }

         super.w = var1;
      }

   }

   public final void a(int var1, int var2) {
      super.V = var1;
      super.h = var2;
      this.O(var1);
   }

   private void O(int var1) {
      if (var1 > super.H) {
         super.r = 0;
      } else {
         if (var1 < super.H) {
            super.r = (byte)b(1699, 1524990115800796874L);
         }

      }
   }

   public final void B() {
      if (super.w != 2 && super.w != 13) {
         this.q();
      } else {
         int var1;
         if ((var1 = m9.d(super.H, super.G - 18)) != -1) {
            super.w = 0;
            this.k0 = 0;
            if (m9.A[var1] == 90) {
               if (m9.d[var1] == 80) {
                  m9.A[var1] = 92;
               } else if (m9.d[var1] == 97) {
                  m9.A[var1] = 54;
               } else {
                  m9.A[var1] = 79;
               }
            }
         }
      }
   }

   private void q() {
      if (super.w == 14) {
         super.w = 0;
         this.f(_o.d().w, _o.d().d);
         sj.V().N(0);
         d9.b(GameMidlet.a.H, GameMidlet.a.G, GameMidlet.a.r, GameMidlet.a.kV);
         vo.GS[8] = false;
      }

   }

   private void V(int var1, int var2) {
      if (super.w == 4) {
         if (m9.d(super.H, super.G - 18) == -1) {
            return;
         }

         if (m9.u(super.H + var1 * 12, super.G + var2 * 12 - 10) == 80) {
            super.w = 0;
            this.k0 = 0;
         }
      }

   }

   private boolean z(int var1, int var2) {
      if (this != GameMidlet.a) {
         return false;
      } else if (super.w != -1 && vo.Gs == null) {
         if ((var1 = vo.q.H(super.H + var1, super.G + var2)) && super.w == 1) {
            super.w = 0;
         }

         return (boolean)var1;
      } else {
         return false;
      }
   }

   private boolean j(int var1, int var2) {
      boolean var3;
      if (var3 = this.U(var1, var2)) {
         this.T(var1, var2);
      }

      return var3;
   }

   public final boolean o(int var1, int var2) {
      if ((super.w == 0 || super.w == 1) && (this.M == 0 || this.M == -5)) {
         short var3;
         if ((var3 = m9.A[var2 / m9.z * m9.h + var1 / m9.z]) != 79 && var3 != 81 && var3 != 54) {
            if (var3 == 92) {
               this.k0 = (byte)b(31031, 2489858070508646736L);
               super.H = var1 / m9.z * m9.z + m9.z / 2;
               super.G = var2 / m9.z * m9.z + m9.z - 1;
               d9.b(super.H, var2, super.r, super.t);
               this.V((byte)2);
               return true;
            } else if (var3 == 67) {
               this.k0 = (byte)b(1229, 693477125721574565L);
               super.H = var1 / m9.z * m9.z + m9.z / 2;
               d9.b(super.H, var2, super.r, super.t);
               this.V((byte)4);
               return true;
            } else {
               return false;
            }
         } else {
            this.k0 = (byte)b(2355, 6907704832425771351L);
            super.H = var1 / m9.z * m9.z + m9.z / 2;
            super.G = var2 / m9.z * m9.z + m9.z - 1;
            d9.b(super.H, super.G, super.r, super.t);
            this.V((byte)2);
            return true;
         }
      } else {
         return false;
      }
   }

   private void V(byte var1) {
      super.w = var1;
      d9.x(var1);
   }

   public final void h() {
      if (super.w == 0 || super.w == 1) {
         super.w = (byte)b(16954, 4789414132032145992L);
         if (this.k_ == -1) {
            this.k_ = 0;
         }

         super.k = (byte)(-super.d);
      }

   }

   public final void G() {
      this.kJ = false;

      try {
         for(int var1 = 0; var1 < this.kS.size() - 1; ++var1) {
            e var2;
            if (k9.J((var2 = (e)this.kS.elementAt(var1)).X) != null) {
               for(int var3 = var1 + 1; var3 < this.kS.size(); ++var3) {
                  e var4;
                  e var10000 = var4 = (e)this.kS.elementAt(var3);

                  try {
                     if (k9.J(var10000.X).n == -1) {
                        this.kJ = true;
                     }
                  } catch (Exception var5) {
                     throw a(var5);
                  }

                  try {
                     if (k9.J(var4.X) == null || k9.J(var2.X).A <= k9.J(var4.X).A) {
                        continue;
                     }
                  } catch (Exception var6) {
                     throw a(var6);
                  }

                  this.kS.setElementAt(var2, var3);
                  this.kS.setElementAt(var4, var1);
                  var2 = var4;
               }
            }
         }

      } catch (Exception var7) {
         this.kJ = true;
      }
   }

   public final void x(int var1, int var2) {
      for(int var3 = 0; var3 < this.kS.size() - 1; ++var3) {
         e var4;
         wn var5 = k9.J((var4 = (e)this.kS.elementAt(var3)).X);
         if (var2 == var5.A) {
            this.kS.removeElement(var4);
            break;
         }
      }

      this.Q(new e((short)var1));
   }

   public final void B(byte var1) {
      super.w = var1;
   }

   public final void H(e var1) {
      wn var2;
      if ((var2 = k9.J(var1.X)) != null && var2.Y != -2) {
         e var3;
         if ((var3 = k9.g(var2.A, this.kS)) != null) {
            this.kS.removeElement(var3);
         }

         this.kS.addElement(var1);
      }

   }

   public final void p() {
      for(int var1 = 0; var1 < this.kS.size(); ++var1) {
         e var2;
         if (k9.J((var2 = (e)this.kS.elementAt(var1)).X).A == -1) {
            this.kS.removeElement(var2);
            this.kL = var2.X;
         }
      }

   }

   public final void Y() {
      this.p();
      m9.n(this);
   }

   public final void v(short var1) {
      this.kL = var1;
      mi var2;
      if ((var2 = m9.k(super.Y)) != null) {
         m9.d(var2);
         this.kL = var1;
      }

      this.Y();
   }

   public final void E() {
      super.k = 0;
      super.W = 0;
      super.w = 0;
   }

   private void D() {
      this.y = 0;
      this.k8 = false;
      this.M = 0;
      if (this == GameMidlet.a) {
         m9.B = -1;
      } else {
         this.x = null;
         this.kT = null;
         this.kp = null;
         this.I = null;
         this.kO = null;
      }
   }

   public final void K() {
      if (this.kO == null) {
         this.w();
      }

      short var1 = 88;
      int var2 = m9.z * _9.j;
      if (this.x.X / var2 * m9.h + this.x.e / var2 > 0 && this.x.X / var2 * m9.h + this.x.e / var2 < m9.A.length) {
         var1 = m9.A[this.x.X / var2 * m9.h + this.x.e / var2];
      }

      if (this != GameMidlet.a || var1 == 80 || m9.r == 24 || m9.u(var1) || m9.w(var1)) {
         this.x.A = 0;
         if (this.M == 0 || this.M == -5) {
            this.M = b(32262, 522050678822090353L);
            this.k_ = -1;
            super.V = super.H;
            super.h = super.G;
            if (this == GameMidlet.a) {
               if (super.H > this.x.e / _9.j) {
                  m9.B = b(1699, 1524990115800796874L);
               } else {
                  m9.B = 0;
               }
            }

            this.W();
         }
      }

   }

   public final void W() {
      int var1 = m9.z * _9.j;
      if (super.H / m9.z == this.x.e / var1 && super.G / m9.z == this.x.X / var1) {
         this.a(this.x.e / var1 * m9.z + this.x.e % var1 / 2, this.x.X / var1 * m9.z + this.x.X % var1 / 2);
      } else {
         int var2 = super.H / m9.z;
         int var3 = super.G / m9.z;
         int var4 = this.x.e / var1;
         var1 = this.x.X / var1;
         m6 var5 = this;
         int var6 = 1;
         int var7 = 0;
         int[] var8 = new int[]{0, -1, 1, 0};
         int[] var9 = new int[]{-1, 0, 0, 1};
         boolean var10 = false;

         for(int var11 = 0; var11 < var5.kO.length * var5.kO[0].length; ++var11) {
            var5.kT[var11] = 0;
            var5.kp[var11] = 0;
            var5.I[var11] = 0;
            if (m9.A[var11] != 80 && !m9.u(m9.A[var11])) {
               var5.kO[var11 % m9.h][var11 / m9.h] = true;
            } else {
               var5.kO[var11 % m9.h][var11 / m9.h] = false;
            }
         }

         if (m9.w(m9.u(var4 * m9.z, var1 * m9.z))) {
            var5.kO[var4][var1] = false;
         }

         for(var5.kT[0] = (short)((var3 << 8) + var2); !var10 && var7 < var6; ++var7) {
            int var18 = var5.kT[var7] & 255;
            var2 = var5.kT[var7] >> 8;

            for(int var17 = 0; var17 < 4 && !var10; ++var17) {
               int var12 = var18 + var8[var17];
               int var13 = var2 + var9[var17];
               if (var12 >= 0 && var12 < var5.kO.length && var13 >= 0 && var13 < var5.kO[0].length && !var5.kO[var12][var13]) {
                  var5.kp[var6] = var5.kT[var7];
                  var5.kT[var6++] = (short)((var13 << 8) + var12);
                  var5.kO[var12][var13] = true;
                  if (var4 == var12 && var1 == var13) {
                     var10 = true;
                  }
               }

               if (var6 >= var5.kO.length * var5.kO[0].length) {
                  var10 = true;
                  break;
               }
            }
         }

         var5.y = 0;
         if (var10) {
            GameMidlet.a.E();
            int var19 = var6 - 1;
            var5.I[var5.y++] = var5.kT[var19];

            while(var19 > 0) {
               for(int var16 = 0; var16 < var6; ++var16) {
                  if (var5.kT[var16] == var5.kp[var19]) {
                     var19 = var16;
                     var5.I[var5.y++] = var5.kT[var16];
                     break;
                  }
               }
            }
         }

         --var5.y;
         if (!var10) {
            this.y = 0;
            if (this == GameMidlet.a) {
               m9.B = -1;
            }
         }

      }
   }

   public final void w() {
      short var1 = m9.h;
      short var2 = m9.Q;
      this.kO = new boolean[var1][var2];
      this.kT = new short[var1 * var2];
      this.kp = new short[var1 * var2];
      this.I = new short[var1 * var2];
   }

   public final void Q(int var1, int var2, int var3) {
      StringBuffer var10000 = new StringBuffer();
      String[] var6 = ab;
      var10000.append(var6[3]).append(var1).append(var6[4]).append(var2).append(var6[6]).append(var3).toString();
      if (this.kQ[0] != var1) {
         (new StringBuffer()).append(var1 - this.kQ[0]).append(var6[0]).toString();
         int var4 = super.H;
         int var5 = super.G;
         vo.j(var1 - this.kQ[0], var4, var5 - tn.W(20), -1);
         this.kQ[0] = var1;
      }

      if (this == GameMidlet.a) {
         c4.T(var1);
      }

      if (this.kQ[2] != var2) {
         var10000 = (new StringBuffer()).append(var2 - this.kQ[2]);
         var6 = ab;
         var10000.append(var6[2]).toString();
         int var7 = super.H;
         int var9 = super.G;
         vo.j(var2 - this.kQ[2], var7, var9 - tn.W(20), -1);
         this.kQ[2] = var2;
      }

      if (this.k5 != var3) {
         (new StringBuffer()).append(var3 - this.k5).append(ab[1]).toString();
         int var8 = super.H;
         int var10 = super.G;
         vo.j(var3 - this.k5, var8, var10 - tn.W(20), -1);
         this.k5 = var3;
      }

   }

   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "k\u0013\u0005\u007f\u0013-Z/\u0005\u007f\u0013-Z/\rf\u0016&U<\u0002?|\b'MrG\u00043Fb\u0014";
      int var12 = "k\u0013\u0005\u007f\u0013-Z/\u0005\u007f\u0013-Z/\rf\u0016&U<\u0002?|\b'MrG\u00043Fb\u0014".length();
      char var9 = 2;
      int var17 = -1;

      label73:
      while(true) {
         byte var10000 = 93;
         ++var17;
         String var10001 = var10.substring(var17, var17 + var9);
         byte var10002 = -1;

         while(true) {
            label68: {
               char[] var39 = var10001.toCharArray();
               int var10004 = var39.length;
               int var14 = 0;
               byte var42 = var10000;
               var33 = var39;
               int var24 = var10004;
               char[] var55;
               int var10006;
               if (var10004 <= 1) {
                  var55 = var39;
                  var10004 = var10000;
                  var10006 = var14;
               } else {
                  var42 = var10000;
                  var24 = var10004;
                  if (var10004 <= var14) {
                     break label68;
                  }

                  var55 = var39;
                  var10004 = var10000;
                  var10006 = var14;
               }

               while(true) {
                  int var64 = var55[var10006];
                  switch (var14 % 7) {
                     case 0:
                        var64 = 78;
                        break;
                     case 1:
                        var64 = 59;
                        break;
                     case 2:
                        var64 = 31;
                        break;
                     case 3:
                        var64 = 105;
                        break;
                     case 4:
                        var64 = 21;
                        break;
                     case 5:
                        var64 = 58;
                        break;
                     default:
                        var64 = 47;
                  }

                  var55[var10006] = (char)(var64 ^ var10004 ^ var64);
                  ++var14;
                  if (var42 == 0) {
                     var10006 = var42;
                     var55 = var33;
                     var10004 = var42;
                  } else {
                     if (var24 <= var14) {
                        break;
                     }

                     var55 = var33;
                     var10004 = var42;
                     var10006 = var14;
                  }
               }
            }

            String var52 = new String(var33);
            switch (var10002) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     ab = var13;
                     long var0 = 7767661509439166695L;
                     long[] var6 = new long[25];
                     int var3 = 0;
                     String var4 = "Ü\u009bZR\u0096\u00adqÚòT]Ø\u008fWo~\u0096\u009c~\u0019:àkÜ\u008b`\u0080¿Î`òwxób¥_\u009b¦JütÏ*ÆßpE(AÉ\u009dù\u0099Ë\u0085\u00003âå;©ÖAÒF¡~\u0098\u0019+´Ä\u008a³Õ×ÑV/ýdtçä°ú1\u0092\u0082\u0018\u0011ÆÆ\u001fO§®YY?\u008f$X\u000eMlgÉ°Ø\u0014\u009apS;õ\u0083íûT=B\u0013f\u008f\u0001c\u0083^\u009fï\u0099\u008c8+\u001cÌ\b\r\u0080\u008c²Â¶\u009e\u0012\u0098û\u009b\u0092¥M~þ=\u0000\u0090»¡û\u0096Óý*\u0083®Í²\"ÅVî\u0087\u009c\r\u008ajd¡EÔ\u009dñ";
                     int var5 = "Ü\u009bZR\u0096\u00adqÚòT]Ø\u008fWo~\u0096\u009c~\u0019:àkÜ\u008b`\u0080¿Î`òwxób¥_\u009b¦JütÏ*ÆßpE(AÉ\u009dù\u0099Ë\u0085\u00003âå;©ÖAÒF¡~\u0098\u0019+´Ä\u008a³Õ×ÑV/ýdtçä°ú1\u0092\u0082\u0018\u0011ÆÆ\u001fO§®YY?\u008f$X\u000eMlgÉ°Ø\u0014\u009apS;õ\u0083íûT=B\u0013f\u008f\u0001c\u0083^\u009fï\u0099\u008c8+\u001cÌ\b\r\u0080\u008c²Â¶\u009e\u0012\u0098û\u009b\u0092¥M~þ=\u0000\u0090»¡û\u0096Óý*\u0083®Í²\"ÅVî\u0087\u009c\r\u008ajd¡EÔ\u009dñ".length();
                     int var2 = 0;

                     label44:
                     while(true) {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                        long[] var19 = var6;
                        var26 = var3++;
                        long var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while(true) {
                           long var54 = var36 ^ var0;
                           switch (var44) {
                              case 0:
                                 var19[var26] = var54;
                                 if (var2 >= var5) {
                                    db = var6;
                                    eb = new Integer[25];
                                    K = new byte[][]{{0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, {0, 0, 0, 0, 0, 2, 2, 2, 2, 2}, {3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, {4, 4, 4, 4, 4, 4, 4, 4, 4, 4}, {5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, {6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, {7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, {8, 8, 8, 8, 8, 8, 8, 8, 8, 8}, {9, 9, 9, 9, 9, 9, 9, 9, 9, 9}, {10, 10, 10, 10, 10, 10, 10, 10, 10, 10}, {11, 11, 11, 11, 11, 11, 11, 11, 11, 11}, {12, 12, 12, 12, 12, 12, 12, 12, 12, 12}, {13, 13, 13, 13, 13, 13, 13, 13, -2, 13}, {14, 14, 14, 14, 14, 14, 14, 14, 14, 14}, {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}};
                                    z = new byte[]{-3, 0, 1};
                                    return;
                                 }
                                 break;
                              default:
                                 var19[var26] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u0080·>\u0089\u0083\u0096Qm©\u0086½£\u0099Ý\u0007\u001d";
                                 var5 = "\u0080·>\u0089\u0083\u0096Qm©\u0086½£\u0099Ý\u0007\u001d".length();
                                 var2 = 0;
                           }

                           var26 = var2;
                           var2 += 8;
                           var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                           var19 = var6;
                           var26 = var3++;
                           var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var52;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label73;
                  }

                  var10 = "a\u0014\u0003o\u001a>";
                  var12 = "a\u0014\u0003o\u001a>".length();
                  var9 = 2;
                  var17 = -1;
            }

            var10000 = 1;
            ++var17;
            var10001 = var10.substring(var17, var17 + var9);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18528;
      if (eb[var3] == null) {
         eb[var3] = new Integer((int)(db[var3] ^ var1));
      }

      return eb[var3];
   }
}
