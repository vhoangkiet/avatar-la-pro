package avatar;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class mi extends mq {
   public final m6 g;
   private final Vector v = new Vector();
   private int j;
   private int X;
   private final int F;
   private int e;
   private int z;
   private boolean C;
   public static final Image[] x;
   private static final byte[][] c;
   private static final long[] s;
   private static final Integer[] eb;

   public mi(m6 var1) {
      super.b = (byte)c(11670, 8569527418282006988L);
      this.g = var1;
      super.u = new ta();
      super.u.e = this.g.H - 40 + tn.W(80);
      super.u.X = this.g.G - 20 + tn.W(40);
      super.V = super.H = super.u.e;
      super.h = super.G = super.u.X;
      wy var2 = (wy)k9.J(this.g.kL);
      this.F = var2.l;
   }

   public final void t() {
      if (this.v.size() > 0) {
         ta var1 = (ta)this.v.elementAt(0);
         super.u.e = var1.e;
         super.u.X = var1.X;
         this.v.removeElementAt(0);
      } else {
         int var2 = tn.W(20) - 10;
         if (tn.h(super.u.e + var2 - GameMidlet.a_m6.H) >= 35) {
            var2 = 0;
         }

         ta var10000 = super.u;
         var10000.e += var2;
         super.u.X = super.G;
      }

      if (super.u.e < 0) {
         super.u.e = c(9348, 3976047055070712026L);
      } else if (super.u.e > m9.h * 24) {
         super.u.e = m9.h * 24 - 5;
      } else if (super.u.X < 0) {
         super.u.X = c(32337, 8120479258299566605L);
      } else {
         if (super.u.X > m9.Q * 24 - 24) {
            super.u.X = m9.Q * 24 - 30;
         }

      }
   }

   public final void U() {
      this.t();
   }

   public final void S() {
      boolean var1 = _j.c();
      if (vo.v % (3 - this.F) == 0) {
         ++super.a;
      }

      if (super.w == 1 && super.G == super.h && this.C) {
         label79: {
            if (this.z == 1) {
               ++this.e;
               if (this.e <= 3) {
                  break label79;
               }

               this.z = -1;
               if (var1) {
                  break label79;
               }
            }

            --this.e;
            if (this.e < -3) {
               this.z = 1;
            }
         }
      }

      if (super.a >= 12) {
         super.a = 0;
      }

      if ((this.j != this.g.H || this.X != this.g.G) && tn.W(this.j, this.X, this.g.H, this.g.G) > 40) {
         int var2 = 10 + tn.W(20);
         if (this.g.r == 0) {
            var2 = -(10 + tn.W(20));
         }

         if (m9.u(this.g.H + var2, this.g.G) != 80) {
            var2 = 0;
         }

         this.v.addElement(new ta(this.g.H + var2, this.g.G));
         this.j = this.g.H + var2;
         this.X = this.g.G;
      }

      if (super.w != 1) {
         if (super.f <= 0) {
            label53: {
               this.t();
               if (super.u.e > super.H) {
                  super.r = 0;
                  if (var1) {
                     break label53;
                  }
               }

               super.r = (byte)c(14361, 1801513659977419844L);
            }

            this.h();
            super.w = 1;
            return;
         }

         if (super.a == 0) {
            label61: {
               super.w = (byte)tn.W(3 + (this.F << 1));
               if (super.w != 2) {
                  super.w = 0;
                  if (var1) {
                     break label61;
                  }
               }

               super.r = (byte)tn.p(0, 2);
            }

            if (this.C) {
               super.w = (byte)c(14361, 1801513659977419844L);
            }
         }

         --super.f;
         if (tn.W(super.H, super.G, this.g.H, this.g.G) > 35) {
            super.P();
            super.f = 0;
            super.O = c(30788, 7993986651259571231L);
            return;
         }
      } else {
         this.H();
      }

   }

   public final void P() {
      super.P();
      super.f = 50 + tn.W(100);
      if (this.v.size() > 0) {
         this.t();
         if (super.u.e > super.H) {
            super.r = 0;
         } else {
            super.r = (byte)c(12523, 4052355823240496317L);
         }

         this.h();
         super.w = 1;
         super.f = 0;
         super.N = 1;
         super.O = 2 + this.F;
      } else {
         super.O = 1 + tn.W(this.F);
      }
   }

   public final void V(Graphics var1) {
      wy var2;
      if ((super.H + 15) * mb.P >= qq.W().u && (super.H - 15) * mb.P <= qq.W().u + vo.N && !this.g.Z && (vo.O <= 0 || vo.GB != _k.D()) && (var2 = (wy)k9.J(this.g.kL)).n != -1) {
         if (var2.n >= 2000) {
            qs var10;
            if ((var10 = k9.m(var2.d[c[super.w][super.a]])).T != -1) {
               if (!this.C && var2.y[0] + var10.s < -10 && var10.s > 0) {
                  this.C = true;
                  this.z = 1;
               }

               var1.drawImage(x[this.C ? 0 : 1], super.H * mb.P, (super.G - 1) * mb.P, 3);
               var1.drawRegion(var10.g, 0, 0, var10.p, var10.s, super.r, super.H * mb.P + var2.t[c[super.w][super.a]] * mb.P - (super.r == 2 ? (var2.t[c[super.w][super.a]] * _9.j << 1) + var10.p * _9.j : 0), (super.G + this.e) * mb.P + var2.y[c[super.w][super.a]] * mb.P, 0);
               return;
            }

            return;
         }

         kt var3 = k9.E[var2.d[c[super.w][super.a]]];
         if (!this.C && var2.y[0] + var3.U < -10 && var3.U > 0) {
            this.C = true;
            this.z = 1;
         }

         var1.drawImage(x[this.C ? 0 : 1], super.H * mb.P, (super.G - 1) * mb.P, 3);
         int var4 = var3.w * mb.P;
         int var5 = var3.Z * mb.P;
         int var6 = var3.p * mb.P;
         int var7 = var3.U * mb.P;
         int var8 = super.H * mb.P + var2.t[c[super.w][super.a]] * mb.P - (super.r == 2 ? (var2.t[c[super.w][super.a]] * _9.j << 1) + var3.p * _9.j : 0);
         int var9 = (super.G + this.e) * mb.P + var2.y[c[super.w][super.a]] * mb.P;
         var1.drawRegion(k9.j(var3.V).Z, var4, var5, var6, var7, super.r, var8, var9, 0);
      }

   }

   public final void N(Graphics var1, int var2, int var3, int var4) {
      wy var5;
      if ((var5 = (wy)k9.J(this.g.kL)).n != -1) {
         int var6 = var3 + var5.y[c[super.w][super.a]];
         w1.f(var2 - 10, var6 - 10, 20, 3, c(11203, 3739827740178538396L), var1);
         var1.setColor(c(14861, 7905650541119458901L));
         var1.drawRect(var2 - 10, var6 - 10, 20, 3);
         w1.f(var2 - 9, var6 - 9, var4 * 20 / 100, 2, c(22690, 674598927756963067L), var1);
         if (var5.n >= 2000) {
            qs var13;
            if ((var13 = k9.m(var5.d[c[super.w][super.a]])).T != -1) {
               var1.drawImage(x[this.C ? 0 : 1], var2, var3 - 1, 3);
               var1.drawRegion(var13.g, 0, 0, var13.p, var13.s, super.r, var2 + var5.t[c[super.w][super.a]] * mb.P - (super.r == 2 ? (var5.t[c[super.w][super.a]] * _9.j << 1) + var13.p * _9.j : 0), var6 + this.e, 0);
               return;
            }

            return;
         }

         kt var12 = k9.E[var5.d[c[super.w][super.a]]];
         var1.drawImage(x[this.C ? 0 : 1], var2, var3 - 1, 3);
         var3 = var12.w * mb.P;
         int var7 = var12.Z * mb.P;
         int var8 = var12.p * mb.P;
         int var9 = var12.U * mb.P;
         var2 = var2 + var5.t[c[super.w][super.a]] * mb.P - (super.r == 2 ? (var5.t[c[super.w][super.a]] * _9.j << 1) + var12.p * _9.j : 0);
         int var14 = var6 + this.e;
         var1.drawRegion(k9.j(var12.V).Z, var3, var7, var8, var9, super.r, var2, var14, 0);
      }

   }

   public final void H() {
      int var1 = super.O * this.g.R / 100;
      if (this.g.R >= 70) {
         var1 = super.O;
      }

      if (var1 <= 0) {
         var1 = 1;
      }

      int var2 = var1 * (super.N * tn.L(tn.G(super.Q)) >> 10);
      var1 = -var1 * super.N * tn.V(tn.G(super.Q)) >> 10;
      super.H = super.V + var2;
      super.G = super.h + var1;
      var1 = tn.W(super.V, super.h, super.H, super.G);
      ++super.N;
      if (var1 > super.q) {
         this.P();
      }

   }

   static {
      long var0 = 2404245433972797700L;
      long[] var6 = new long[9];
      int var3 = 0;
      String var4 = "v\tl/ãwáÛ¯Z\u001e\u0005\u0002\u001eBØ°Ë\t6\u0098\u0012;\f%7h\u008fä:}BsÓ8r\u007ffèÌz\u009do¥»G=\u001f8\u0012\u0092ÿ\u0019©\u008dI";
      int var5 = "v\tl/ãwáÛ¯Z\u001e\u0005\u0002\u001eBØ°Ë\t6\u0098\u0012;\f%7h\u008fä:}BsÓ8r\u007ffèÌz\u009do¥»G=\u001f8\u0012\u0092ÿ\u0019©\u008dI".length();
      int var2 = 0;

      label20:
      while(true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var10003 = -1;

         while(true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     s = var6;
                     eb = new Integer[9];
                     x = new Image[2];
                     c = new byte[][]{{3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, {0, 0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 1}, {2, 2, 2, 3, 3, 3, 2, 2, 2, 3, 3, 3}};
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "\u0085ha»jàgÿuM\u0087ZGqõ»";
                  var5 = "\u0085ha»jàgÿuM\u0087ZGqõ»".length();
                  var2 = 0;
            }

            var10001 = var2;
            var2 += 8;
            var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29790;
      if (eb[var3] == null) {
         eb[var3] = new Integer((int)(s[var3] ^ var1));
      }

      return eb[var3];
   }
}
