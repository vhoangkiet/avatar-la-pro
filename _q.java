import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _q extends _j implements wz {
   public static _q Ip;
   private final li e;
   private final li Ii;
   public final li Q;
   private final li I9;
   private final li l;
   private final li IK;
   public mn[] P;
   private short ID;
   boolean IU;
   public boolean I0;
   private boolean O;
   private long s;
   public byte II = 0;
   public byte m = 1;
   public byte I7;
   public static Image Ih;
   public static Image I2;
   public static Image[] L;
   public static Image[] IY;
   private qe IT;
   public _7 IB;
   public static byte[][] r;
   private final int Ib;
   private int W;
   private int I;
   private int IQ;
   private final int In;
   private final int I8;
   private final int f;
   private int It;
   private final int IS;
   private final int d;
   private final int IJ;
   private int t;
   private final int IZ;
   private final int IX;
   private final int IG;
   private final int w;
   private t I1;
   private t I_;
   private t Ig;
   private t If;
   private boolean IN = false;
   private byte u = 0;
   private byte Ic;
   public short Iq = 0;
   public long Iz;
   public final Vector I4 = new Vector();
   private int G;
   private int S;
   private int I3 = -1;
   private int IP = 0;
   private int IR = 0;
   private byte IM;
   private boolean IF = false;
   private long Iv;
   private long IA;
   private final int[] Z = new int[]{100, 500, 1000, 2000, 5000, 10000, 20000, 30000, b(32553, 5767489933577103156L)};
   boolean Im = false;
   short IW;
   short o;
   String x;
   byte b;
   byte I5;
   byte q;
   private static final String[] a;
   private static final long[] c;
   private static final Integer[] A;
   private static final long[] cb;
   private static final Long[] db;

   public static _q x() {
      return Ip == null ? (Ip = new _q()) : Ip;
   }

   public _q() {
      (r = new byte[3][])[0] = new byte[]{0, 0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 1};
      r[1] = new byte[]{2, 2, 2, 3, 3, 3, 2, 2, 2, 3, 3, 3};
      r[2] = new byte[]{4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4};
      this.e = new li(cx.JF, 3, this);
      this.I9 = new li(cx.F, 1, this);
      this.Ii = new li(cx.Gi, 7, this);
      this.l = new li(cx.Jr, 6, this);
      this.IK = new li(cx.dp, 8, this);
      this.Q = new li(cx.JR, 2, this);
      this.Ib = 220 * _9.j;
      this.W = 240 * _9.j;
      this.In = 8 * _9.j;
      this.I8 = this.d = 23 * _9.j;
      this.f = 105 * _9.j;
      this.It = this.t = 211 * _9.j;
      this.IJ = 95 * _9.j;
      this.IS = this.Ib - this.IJ - 8 * _9.j;
      this.IG = 180 * _9.j + 10 * _9.j + 10 * _9.j;
      this.w = 110 * _9.j;
      this.IZ = (vo.N - this.IG) / 2;
      this.IX = (vo.m - this.w) / 2;
   }

   public final void P() {
      super.P();
   }

   public final void f(mn[] var1, short var2, boolean var3, boolean var4) {
      this.O = false;
      this.m = 1;
      this.G = -1;
      vo.Gs = null;
      vo.E = null;
      this.IN = false;
      if (Ih == null) {
         try {
            StringBuffer var10003 = (new StringBuffer()).append(cx.s());
            String[] var7 = a;
            this.I1 = new t(Image.createImage(var10003.append(var7[8]).toString()), 20 * _9.j, 20 * _9.j);
            this.I_ = new t(Image.createImage(cx.s() + var7[7]), 31 * _9.j, 31 * _9.j);
            this.If = new t(Image.createImage(cx.s() + var7[6]), 60 * _9.j, 24 * _9.j);
            this.Ig = new t(Image.createImage(cx.s() + var7[2]), 14 * _9.j, 14 * _9.j);
            Ih = Image.createImage(cx.s() + var7[9]);
            I2 = Image.createImage(cx.s() + var7[4]);
            L = new Image[5];
            int var5 = 0;

            try {
               while(var5 < 5) {
                  L[var5] = Image.createImage(cx.s() + a[0] + var5 + a[1]);
                  ++var5;
               }
            } catch (Exception var15) {
               throw a(var15);
            }

            IY = new Image[3];
            var5 = 0;

            try {
               while(var5 < 3) {
                  IY[var5] = Image.createImage(cx.s() + a[5] + var5 + a[3]);
                  ++var5;
               }
            } catch (Exception var14) {
               throw a(var14);
            }
         } catch (Exception var16) {
            var16.printStackTrace();
         }
      }

      label159: {
         label151: {
            try {
               if (var3) {
                  break label159;
               }

               if (!var4) {
                  break label151;
               }
            } catch (Exception var13) {
               throw a(var13);
            }

            for(int var19 = 0; var19 < m9.K.size(); ++var19) {
               mb var6;
               mb var10000 = var6 = (mb)m9.K.elementAt(var19);

               try {
                  if (var10000.b == 10) {
                     m9.d(var6);
                  }
               } catch (Exception var12) {
                  throw a(var12);
               }
            }
         }

         if (Ip != vo.GB) {
            m9.c(m9.K);
            x().P();
            f = -1;
            this.H(1);
            this.H(2);
            vo.q.X(108);
            m9.e(GameMidlet.a);
            _q var20 = x();

            try {
               qq.W().v(m9.r);
               var20.I = (vo.N - var20.Ib) / 2;
               var20.IQ = (vo.m - var20.W) / 2;
               var20.Ic = (byte)(35 * _9.j);
               if (vo.n.getHeight() <= 240) {
                  var20.Ic = (byte)b(28083, 6864419081808098721L);
                  var20.W = b(31385, 1778612853655806602L);
                  var20.It = var20.t = 185;
               }
            } catch (Exception var11) {
               throw a(var11);
            }

            qq.T = false;
         }

         this.P = null;
         this.P = var1;
         if (var1 != null) {
            int var21 = 0;

            try {
               while(var21 < 6) {
                  this.P[var21].H = b(24273, 7213204197298177728L);
                  this.P[var21].G = 80 + var21 * 12;
                  m9.K.addElement(this.P[var21]);
                  ++var21;
               }
            } catch (Exception var10) {
               throw a(var10);
            }

            qq.W().l = this.P[2];
            this.I7 = (byte)b(26924, 1766935979915751740L);
         }

         GameMidlet.a.H = GameMidlet.a.V = 0;
      }

      label88: {
         try {
            GameMidlet.a.G = GameMidlet.a.h = 96 * _9.j;
            this.I0 = var3;
            this.IU = var4;
            this.ID = var2;
            this.s = System.currentTimeMillis();
            if (var3) {
               this.II = (byte)b(8267, 322489252375591007L);
               super.g = null;
               super.J = this.e;
               super.X = this.Ii;
               break label88;
            }
         } catch (Exception var9) {
            throw a(var9);
         }

         super.X = this.Ii;
         super.J = null;
         super.g = null;
         if (!var4) {
            super.J = this.e;

            for(int var22 = 0; var22 < 6; ++var22) {
               short var23 = 0;
               int var17 = 0;

               while(var17 < this.P[var22].A.length) {
                  var23 += this.P[var22].A[var17];

                  try {
                     this.P[var22].H += this.P[var22].v[var17] * this.P[var22].A[var17];
                     ++this.P[var22].N;
                     if (var23 >= (var2 - 4) * 20) {
                        break;
                     }

                     ++var17;
                  } catch (Exception var8) {
                     throw a(var8);
                  }
               }
            }
         } else {
            sa.r().m(this.P[0].Y);
            super.g = this.I9;
         }
      }

      this.IT = new qe();
   }

   private void H(int var1) {
      Vector var2 = new Vector();
      Vector var3 = new Vector();
      Vector var4 = new Vector();
      Vector var5 = new Vector();
      Vector var6 = new Vector();

      for(int var7 = 0; var7 < k9.K.length; ++var7) {
         wn var8;
         wy var9;
         if ((var8 = k9.K[var7]).Y == -1 && var8.n < 2000 && var8.H > 0 && ((var9 = (wy)var8).L == var1 || var9.L == 0)) {
            if (var9.A == 10) {
               var2.addElement(var9);
            } else if (var8.A == 20) {
               var3.addElement(var9);
            } else if (var8.A == 30) {
               var4.addElement(var9);
            } else if (var8.A == 40) {
               var5.addElement(var9);
            } else if (var8.A == 50) {
               var6.addElement(var9);
            }
         }
      }

      for(int var10 = 0; var10 < 10; ++var10) {
         m6 var11;
         (var11 = new m6()).n = (byte)var1;
         e var12;
         (var12 = new e()).X = ((wn)var2.elementAt(tn.W(var2.size()))).n;
         var11.Q(var12);
         (var12 = new e()).X = ((wn)var3.elementAt(tn.W(var3.size()))).n;
         var11.Q(var12);
         (var12 = new e()).X = ((wn)var4.elementAt(tn.W(var4.size()))).n;
         var11.Q(var12);
         (var12 = new e()).X = ((wn)var5.elementAt(tn.W(var5.size()))).n;
         var11.Q(var12);
         (var12 = new e()).X = ((wn)var6.elementAt(tn.W(var6.size()))).n;
         var11.Q(var12);
         var11.G();
         this.I4.addElement(var11);
      }

   }

   public final void d(int var1) {
      while(true) {
         switch (var1) {
            case 0:
               sa var4;
               (var4 = sa.r()).W((byte)8);
               var4.U();
               vo.e();
               return;
            case 1:
               if (this.IP >= 0) {
                  this.IN = true;
                  super.g = this.l;
                  super.X = null;
                  super.J = this.IK;
                  return;
               }
               break;
            case 2:
               sc var3 = new sc();
               if (this.I0) {
                  vo.U(cx.JG, var3);
                  return;
               }

               vo.U(cx.Go, var3);
               return;
            case 3:
               qq var10000 = qq.W();
               mn[] var10001 = this.P;
               byte var10004 = this.I7;
               this.I7 = (byte)(var10004 + 1);
               var10000.l = var10001[var10004];
               if (this.I7 >= 6) {
                  this.I7 = 0;
                  return;
               }
            case 4:
            default:
               return;
            case 5:
               if (this.I0 || !this.IU) {
                  super.X = this.e;
               }

               super.J = null;
               return;
            case 6:
               sa.r().J(this.P[this.IP].Y, this.Z[this.IR]);
               var1 = 8;
               this = this;
               continue;
            case 7:
               Vector var2;
               (var2 = new Vector()).addElement(new li(cx.Bx, 0, this));
               var2.addElement(new li(cx.JR, 2, this));
               __.G().b(var2, 0);
               return;
            case 8:
               super.g = this.I9;
               super.X = this.Ii;
               super.J = null;
               this.IN = false;
         }

         return;
      }
   }

   public final void i() {
      if (this.IM >= 0) {
         --this.IM;
         if (this.IM == 0) {
            this.a();
         }
      }

      if ((this.I0 || !this.IU) && System.currentTimeMillis() - this.Iz >= c(21526, 3467417180813228127L)) {
         this.Iz = System.currentTimeMillis();
         --this.Iq;
         if (this.Iq < 0) {
            this.Iq = 0;
         }
      }

      GameMidlet.a.f(qq.W().u + vo.f, qq.W().g + vo.m - 40 * _9.j);
      if (System.currentTimeMillis() - this.s >= c(18566, 3076932741167768780L)) {
         this.s = System.currentTimeMillis();
         --this.ID;
         if (this.ID < 0) {
            this.ID = 0;
         } else {
            ++this.S;
            if (this.IU && !this.I0 && this.S > 0) {
               this.S = 0;
               if (this.IP >= 0 && this.P != null && this.IP < 6 && this.P[this.IP] != null && this.P[this.IP].Y != this.G) {
                  this.G = this.P[this.IP].Y;
                  sa.r().m(this.G);
               }
            }
         }
      }

      if (this.P != null) {
         int var1 = 0;

         for(int var2 = 0; var2 < 6; ++var2) {
            if ((this.I0 || !this.IU) && this.P[var2].N >= this.P[var2].v.length) {
               ++var1;
            }
         }

         if (!this.O && var1 == 6) {
            this.O = true;

            for(int var5 = 0; var5 < 6; ++var5) {
               m9.d(this.P[var5]);
            }
         }

         if (this.O && this.IB != null) {
            this.O = false;
            vo.E = this.IB;
            GameMidlet.a.kQ[0] += this.IB.L;
            vo.j(this.IB.L, vo.f, vo.m - 30 * _9.j, -1);
            this.IB = null;
         }
      }

      vo.q.r();
      if (this.I0 && this.II > 0) {
         --this.II;
      }

      if (this.IT != null && this.IT.k()) {
         this.IT.t = null;
      }

      if (this.I0 || !this.IU) {
         for(int var4 = 0; var4 < m9.K.size(); ++var4) {
            m8 var6;
            if ((var6 = (m8)m9.K.elementAt(var4)).b == 9) {
               var6 = var6;
               if (System.currentTimeMillis() / c(18566, 3076932741167768780L) - (long)var6.kU > (long)var6.kx) {
                  var6.kU = (int)(System.currentTimeMillis() / c(18566, 3076932741167768780L));
                  var6.kx = (short)(tn.W(10) + 6);
                  int var3;
                  if ((var3 = tn.W(6)) == 1) {
                     var6.B((byte)0);
                  } else if (var3 == 3) {
                     var6.B((byte)0);
                     var6.h();
                  } else if (var3 == 2) {
                     var6.B((byte)7);
                  } else {
                     var6.B((byte)2);
                  }
               }
            }
         }
      }

   }

   public final void A(int var1) {
      dj.n().p(var1, this);
      super.A(var1);
   }

   public final void l() {
      super.l();
      ++this.Iv;
      if (vo.Gx == null || !d4.u) {
         super.l();
      }

      if (vo.g(2)) {
         if (this.IN) {
            if (this.IR / 3 > 0) {
               this.IR -= 3;
            }
         } else {
            --this.IP;
            if (this.IP < 0) {
               this.IP = 0;
            }
         }
      } else if (vo.g(8)) {
         if (this.IN) {
            if (this.IR / 3 < 2) {
               this.IR += 3;
            }
         } else {
            ++this.IP;
            if (this.IP > 5) {
               this.IP = b(25461, 8163120042467015523L);
            }
         }
      } else if (vo.g(4)) {
         if (this.IN && this.IR % 3 > 0) {
            --this.IR;
         }
      } else if (vo.g(6) && this.IN && this.IR % 3 < 2) {
         ++this.IR;
      }

      if (vo.r && this.P != null && !this.I0 && this.IU) {
         if (this.IN) {
            if (vo.g(this.IZ + this.IG - 30 * _9.j, this.IX, 30 * _9.j, 30 * _9.j)) {
               vo.r = false;
               this.u = (byte)b(23883, 4856914378766681436L);
               this.IF = true;
               this.IA = this.Iv;
            } else {
               for(int var1 = 0; var1 < 9; ++var1) {
                  if (vo.g(this.IZ + 5 * _9.j + var1 % 3 * (5 * _9.j + this.If.G), this.IX + (this.w - 29 * _9.j * 3) + var1 / 3 * 29 * _9.j - 1 * _9.j, 60 * _9.j, 26 * _9.j)) {
                     this.IR = var1;
                     vo.r = false;
                     this.IF = true;
                     this.IA = this.Iv;
                     break;
                  }
               }
            }
         } else {
            for(int var2 = 0; var2 < 6; ++var2) {
               if (vo.g(this.I + this.IS + 32 * _9.j / 2 - 15 * _9.j, this.IQ + this.d + 3 * _9.j + 35 * _9.j * var2 + 31 * _9.j / 2 - 15 * _9.j, 31 * _9.j, 31 * _9.j)) {
                  this.I3 = var2;
                  this.IF = true;
                  vo.r = false;
                  this.IA = this.Iv;
                  break;
               }

               if (vo.g(this.I + this.IS + this.IJ - 1 * _9.j - this.If.G, this.IQ + this.d + 3 * _9.j + 35 * _9.j * var2 + 31 * _9.j / 2 - 15 * _9.j, 60 * _9.j, 31 * _9.j)) {
                  this.IP = var2;
                  this.IF = true;
                  vo.r = false;
                  this.IA = this.Iv;
                  break;
               }
            }
         }
      }

      if (this.IF) {
         if (vo.W) {
            if (this.IR != -1) {
               if (!vo.g(this.IZ + 5 * _9.j + this.IR % 3 * (5 * _9.j + this.If.G), this.IX + (this.w - 29 * _9.j * 3) + this.IR / 3 * 29 * _9.j - 1 * _9.j, 60 * _9.j, 26 * _9.j)) {
                  this.IR = -1;
               }
            } else if (this.u != 0) {
               if (!vo.g(this.IZ + this.IG - 30 * _9.j, this.IX, 30 * _9.j, 30 * _9.j)) {
                  this.u = 0;
               }
            } else if (this.I3 != -1) {
               if (!vo.g(this.I + this.IS + 32 * _9.j / 2 - 15 * _9.j, this.IQ + this.d + 3 * _9.j + 35 * _9.j * this.I3 + 31 * _9.j / 2 - 15 * _9.j, 31 * _9.j, 31 * _9.j)) {
                  this.I3 = -1;
               }
            } else if (this.IP != -1 && !this.IN && !vo.g(this.I + this.IS + this.IJ - 1 * _9.j - this.If.G, this.IQ + this.d + 3 * _9.j + 35 * _9.j * this.IP + 31 * _9.j / 2 - 15 * _9.j, 60 * _9.j, 31 * _9.j)) {
               this.IP = -1;
            }
         }

         if (vo.G8) {
            if (this.Iv - this.IA <= c(23099, 5556987535066625648L)) {
               this.IM = (byte)b(23883, 4856914378766681436L);
            } else {
               this.a();
            }

            this.IF = false;
            vo.G8 = false;
         }
      }

      if (this.I0 || !this.IU) {
         vo.q.U();
      }

   }

   private void a() {
      if (this.IR != -1) {
         sa.r().J(this.P[this.IP].Y, this.Z[this.IR]);
         this.IR = -1;
         this.IP = -1;
         this.IN = false;
         this.d(8);
      } else if (this.u > 0) {
         this.u = 0;
         this.IN = false;
         this.IP = -1;
      } else if (this.I3 != -1) {
         sa.r().m(this.P[this.I3].Y);
         this.I3 = -1;
      } else {
         if (this.IP != -1) {
            this.IN = true;
            super.g = this.l;
            super.X = null;
            super.J = this.IK;
         }

      }
   }

   private static void t(Graphics var0, int var1, int var2, int var3, int var4, t var5, int var6) {
      var5.L(0, var1, var2, 0, var0);
      var5.L(2, var1 + var3 - var5.G, var2, 0, var0);
      var5.L(5, var1, var2 + var4 - var5.R, 0, var0);
      var5.L(7, var1 + var3 - var5.G, var2 + var4 - var5.R, 0, var0);

      for(int var7 = 0; var7 < (var3 - (var5.G << 1)) / var5.G; ++var7) {
         var5.L(1, var1 + (var7 + 1) * var5.G, var2, 0, var0);
         var5.L(6, var1 + (var7 + 1) * var5.G, var2 + var4 - var5.R, 0, var0);
      }

      var5.L(1, var1 + var3 - (var5.G << 1), var2, 0, var0);
      var5.L(6, var1 + var3 - (var5.G << 1), var2 + var4 - var5.R, 0, var0);

      for(int var8 = 0; var8 < (var4 - (var5.R << 1)) / var5.R; ++var8) {
         var5.L(3, var1, var2 + (var8 + 1) * var5.R, 0, var0);
         var5.L(4, var1 + var3 - var5.G, var2 + (var8 + 1) * var5.R, 0, var0);
      }

      var5.L(3, var1, var2 + var4 - (var5.R << 1), 0, var0);
      var5.L(4, var1 + var3 - var5.G, var2 + var4 - (var5.R << 1), 0, var0);
      if (var6 != -1) {
         var0.setColor(var6);
         var0.fillRect(var1 + var5.G, var2 + var5.R, var3 - (var5.G << 1), var4 - (var5.R << 1));
      }

   }

   public final void y(Graphics var1) {
      label86: {
         this.v(var1);
         boolean var10000 = _j.c();
         vo.U(var1);
         boolean var2 = var10000;
         if (this.IU) {
            vo.GU.M(var1, this.I, this.IQ, this.Ib, this.W, w1.H[2], w1.H[3], 1);
            var1.translate(this.I, this.IQ);
            vo.S.R(var1, cx.F, this.Ib / 2, 6 * _9.j, 2);
            t(var1, this.In, this.I8, this.f, this.It, this.I1, -1);
            t(var1, this.IS, this.d, this.IJ, this.t, _x.r, b(23194, 7378552704108528271L));
            int var3 = 0;

            label82: {
               while(var3 < 6) {
                  var10 = this;
                  if (!var2) {
                     break label82;
                  }

                  label78: {
                     this.I_.H(this.I3 == var3 ? 1 : 0, this.IS + 32 * _9.j / 2, this.d + 3 * _9.j + this.Ic * var3 + 31 * _9.j / 2, 0, 3, var1);
                     k9.J(var1, this.P[var3].x, this.IS + 32 * _9.j / 2, this.d + 3 * _9.j + this.Ic * var3 + 31 * _9.j / 2, 3);
                     vo.a.R(var1, "x" + this.P[var3].B, this.IS + 32 * _9.j / 2 + this.I_.G / 2 - 5 * _9.j, this.d + 3 * _9.j + this.Ic * var3 + 31 * _9.j / 2 + this.I_.R / 2 - _9.z, 2);
                     this.If.L(this.IP == var3 ? 1 : 0, this.IS + this.IJ - 1 * _9.j - this.If.G, this.d + 7 * _9.j + this.Ic * var3, 0, var1);
                     if (this.P[var3].g > 0) {
                        vo.S.R(var1, "" + this.P[var3].g, this.IS + this.IJ - 1 * _9.j - this.If.G / 2, this.d + 7 * _9.j + this.Ic * var3 + this.If.R / 2 - _9.U / 2 - _9.j - 1, 2);
                        if (var2) {
                           break label78;
                        }
                     }

                     vo.S.R(var1, cx.F, this.IS + this.IJ - 1 * _9.j - this.If.G / 2, this.d + 7 * _9.j + this.Ic * var3 + this.If.R / 2 - _9.U / 2 - _9.j - 1, 2);
                  }

                  ++var3;
                  if (!var2) {
                     break;
                  }
               }

               var10 = this;
            }

            if (var10.Im && this.P != null) {
               vo.S.R(var1, this.x, this.In + this.f / 2, this.I8 + 6 * _9.j, 2);
               k9.J(var1, this.IW, this.In + this.f / 2, this.I8 + 40 * _9.j, 3);
               var3 = this.I8 + 70 * _9.j;
               vo.S.R(var1, cx.BE, this.In + 5 * _9.j, var3, 0);
               vo.GO.R(var1, this.o + "%", this.In + this.f - 8 * _9.j, var3 + _9.U / 2 - _9.z / 2, 1);
               var3 += _9.U;
               vo.S.R(var1, cx.dB, this.In + 5 * _9.j, var3, 0);
               vo.GO.R(var1, "X" + this.b, this.In + this.f - 8 * _9.j, var3 + _9.U / 2 - _9.z / 2, 1);
               var3 += _9.U;
               vo.S.R(var1, cx.GE, this.In + 5 * _9.j, var3, 0);
               vo.GO.R(var1, cx.Z[this.I5], this.In + this.f - 8 * _9.j, var3 + _9.U / 2 - _9.z / 2, 1);
               var3 += _9.U;
               vo.S.R(var1, cx.j, this.In + 5 * _9.j, var3, 0);
               vo.GO.R(var1, cx.Z[this.q], this.In + this.f - 8 * _9.j, var3 + _9.U / 2 - _9.z / 2, 1);
               this.Ig.H(0, this.In + this.Ig.G / 2 + 8 * _9.j, this.I8 + this.It - _9.C - this.Ig.R - 8 * _9.j, 0, 3, var1);
               vo.S.R(var1, String.valueOf(this.ID), this.In + 8 * _9.j + this.Ig.G + 2 * _9.j, this.I8 + this.It - _9.C - this.Ig.R - 8 * _9.j - vo.S.n() / 2, 0);
               this.Ig.H(1, this.In + this.Ig.G / 2 + 8 * _9.j, this.I8 + this.It - _9.C - _9.j, 0, 3, var1);
               vo.S.R(var1, String.valueOf(GameMidlet.a.kQ[0]), this.In + 8 * _9.j + this.Ig.G + 2 * _9.j, this.I8 + this.It - _9.C - _9.j - _9.U / 2, 0);
            }

            if (!this.IN) {
               break label86;
            }

            this.M(var1);
            if (var2) {
               break label86;
            }
         }

         qs var9;
         if (this.I0 && this.II > 0 && (var9 = k9.I((short)1065)).T != -1) {
            int var4 = var9.s / 4;
            var1.drawRegion(var9.g, 0, (3 - this.II / 12) * var4, var9.p, var4, 0, vo.N / 2, vo.m / 2, 3);
         }
      }

      vo.U(var1);
      if (this.IT != null && this.IT.t != null) {
         this.IT.r(var1);
      }

      if (vo.Gx == null || !d4.u) {
         super.y(var1);
      }

      if ((this.I0 || !this.IU) && vo.Gs == null && this.O) {
         vo.GA.R(var1, String.valueOf(this.Iq), vo.f, 5, 2);
      }

      vo.M(var1);
   }

   private void M(Graphics var1) {
      vo.U(var1);
      vo.GU.M(var1, this.IZ, this.IX, this.IG, this.w, w1.H[2], w1.H[3], 1);
      var1.translate(this.IZ, this.IX);
      vo.S.R(var1, cx.Gs, this.IG / 2, 10 * _9.j, 2);

      for(int var2 = 0; var2 < 9; ++var2) {
         this.If.L(this.IR == var2 ? 1 : 0, 5 * _9.j + var2 % 3 * (5 * _9.j + this.If.G), this.w - 29 * _9.j * 3 + var2 / 3 * 29 * _9.j, 0, var1);
         vo.p.R(var1, String.valueOf(this.Z[var2]), 5 * _9.j + var2 % 3 * (5 * _9.j + this.If.G) + this.If.G / 2, this.w - 29 * _9.j * 3 + var2 / 3 * 29 * _9.j + this.If.R / 2 - _9.N / 2, 2);
      }

   }

   public final void v(Graphics var1) {
      vo.U(var1);
      vo.q.U(var1);

      for(int var2 = 0; var2 < 6; ++var2) {
         int var10001 = 4 * m9.z;
         if (qq.W().u <= var10001 * _9.j) {
            m9.C.E(0, var2 % 2 == 0 ? 2 : 3, 3 * m9.z * _9.j, (var2 + 6) * m9.z * _9.j, 0, var1);
         }

         if (qq.W().u + vo.N >= (m9.h - 3) * m9.z * _9.j) {
            m9.C.E(0, var2 % 2 == 0 ? 2 : 3, (m9.h - 3) * m9.z * _9.j, (var2 + 6) * m9.z * _9.j, 0, var1);
         }
      }

      vo.q.m(var1);
      vo.U(var1);
   }

   public final void T(String var1) {
      if (!var1.equals("")) {
         this.IT = new qe(50, var1, (byte)0);
         this.IT.W = vo.f;
         this.IT.n = vo.m - this.IT.v - _j.v - dj.n().y.A;
         sa var2;
         (var2 = sa.r()).W((byte)9);
         var2.H(var1);
         var2.U();
      }

   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var21 = new String[10];
      int var19 = 0;
      String var18 = "\u0010\n\u0016\u001e1*(J\u0011X\u0019d\u0004\u0011\b\u0019\u001a\u0014\u0010\n\u0016\u001e1*:P\b\u0002\r{q#R\u001dY\r:b\u0004\u0011\b\u0019\u001a\f\u0010\n\u0016\u001e1*x\u0006V\u0007\u00133\u000b\u0010\n\u0016\u001e1*(J\u0011X\n\u0013\u0010\n\u0016\u001e1*:P\b\u0002\r{g>\u000fV\u0007\u00133\u0013\u0010\n\u0016\u001e1*:P\b\u0002\r{g>\u000eV\u0007\u00133";
      int var20 = "\u0010\n\u0016\u001e1*(J\u0011X\u0019d\u0004\u0011\b\u0019\u001a\u0014\u0010\n\u0016\u001e1*:P\b\u0002\r{q#R\u001dY\r:b\u0004\u0011\b\u0019\u001a\f\u0010\n\u0016\u001e1*x\u0006V\u0007\u00133\u000b\u0010\n\u0016\u001e1*(J\u0011X\n\u0013\u0010\n\u0016\u001e1*:P\b\u0002\r{g>\u000fV\u0007\u00133\u0013\u0010\n\u0016\u001e1*:P\b\u0002\r{g>\u000eV\u0007\u00133".length();
      char var17 = '\f';
      int var25 = -1;

      label82:
      while(true) {
         byte var10000 = 11;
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
                        var76 = 52;
                        break;
                     case 1:
                        var76 = 115;
                        break;
                     case 2:
                        var76 = 124;
                        break;
                     case 3:
                        var76 = 118;
                        break;
                     case 4:
                        var76 = 95;
                        break;
                     case 5:
                        var76 = 14;
                        break;
                     default:
                        var76 = 65;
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
                     a = var21;
                     long var8 = 3259013272139126098L;
                     long[] var14 = new long[9];
                     int var11 = 0;
                     String var12 = "tWa_\u007f\u0082\u0013\u001eÆ\u0089l^ç\u0098\u00ad=h\u008bpñ.ÂÐ\u000búÑ¿pb<î4\u008cdcòÄrS\u0086Ðÿí*«\u009eämÊ1à\tS;÷\u000f";
                     int var13 = "tWa_\u007f\u0082\u0013\u001eÆ\u0089l^ç\u0098\u00ad=h\u008bpñ.ÂÐ\u000búÑ¿pb<î4\u008cdcòÄrS\u0086Ðÿí*«\u009eämÊ1à\tS;÷\u000f".length();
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
                                    c = var14;
                                    A = new Integer[9];
                                    long var0 = 6717827224559534969L;
                                    long[] var6 = new long[3];
                                    int var3 = 0;
                                    String var4 = "\u0010$æü6ºµ\rw\u0089òB=C$]m$9Ê $¸Î";
                                    int var5 = "\u0010$æü6ºµ\rw\u0089òB=C$]m$9Ê $¸Î".length();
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

                                    cb = var6;
                                    db = new Long[3];
                                    return;
                                 }
                                 break;
                              default:
                                 var27[var34] = var65;
                                 if (var10 < var13) {
                                    continue label53;
                                 }

                                 var12 = "»S¤îô·`íÖ\u0012ÐHT£16";
                                 var13 = "»S¤îô·`íÖ\u0012ÐHT£16".length();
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

                  var18 = "\u000e\u0014\b\u0000/4$N\u0016\u001c\u0013eo=M\u0003XM:u3\f\u000e\u0014\b\u0000/4f\u0019H\u0019\r-";
                  var20 = "\u000e\u0014\b\u0000/4$N\u0016\u001c\u0013eo=M\u0003XM:u3\f\u000e\u0014\b\u0000/4f\u0019H\u0019\r-".length();
                  var17 = 21;
                  var25 = -1;
            }

            var10000 = 21;
            ++var25;
            var10001 = var18.substring(var25, var25 + var17);
            var10002 = 0;
         }
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22549;
      if (A[var3] == null) {
         A[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return A[var3];
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 11339) & 32767;
      if (db[var3] == null) {
         db[var3] = new Long(cb[var3] ^ var1);
      }

      return db[var3];
   }
}
