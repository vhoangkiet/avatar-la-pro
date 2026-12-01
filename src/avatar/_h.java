package avatar;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _h extends _j {
   private static _h mn;
   private final Image l;
   private final Image mC;
   private final Image m4;
   private final Image e;
   private final t Z;
   private final int mj;
   private int P;
   private final int S;
   private int W;
   private int s;
   private final int A;
   private int m7;
   private final ta mS;
   private boolean o;
   private boolean O;
   private boolean m8 = false;
   private _j m9;
   private short r;
   private final li mq;
   private final li mT;
   private final li b;
   private final li G;
   private final li u;
   private final li t;
   private Vector mm = new Vector();
   private long md = 0L;
   public boolean[] mg;
   public Vector q;
   public static boolean L;
   static short x;
   static int f;
   public static int w;
   static boolean mh;
   public static hm mB;
   public static int Q;
   public static int mt;
   public static int d;
   public static int m;
   private static int I;
   private static final String[] a;
   private static long[] c;
   private static Integer[] cb;
   private static long[] db;
   private static Long[] gb;

   public static _h W() {
      return mn == null ? (mn = new _h()) : mn;
   }

   public final void Z(_j var1, short var2) {
      this.m9 = var1;
      this.r = var2;
      vo.GS[5] = false;
      super.P();
   }

   public final void K(int var1, int var2) {
      label43: {
         try {
            switch (var1) {
               case 0:
                  this.m8 = true;
                  return;
               case 1:
                  return;
               case 2:
                  break;
               case 3:
                  break label43;
               default:
                  return;
            }
         } catch (Exception var5) {
            throw a(var5);
         }

         this.m7 = this.s = 90;
         this.m9.P();
         _h var6 = this;
         this.O = false;
         this.m8 = true;
         super.g = this.mq;
         super.X = this.u;
         var2 = 0;

         try {
            while(var2 < 3) {
               var6.mg[var2] = false;
               ++var2;
            }
         } catch (Exception var4) {
            throw a(var4);
         }

         var6.q.removeAllElements();

         try {
            n(var6.mm, GameMidlet.a_m6, 0);
         } catch (Exception var3) {
         }

         w = 0;
         return;
      }

      L = false;
      super.g = this.mT;
      super.J = null;
   }

   public _h() {
      String[] var1 = a;
      cs.F(var1[3]);
      this.l = cs.r("c");
      this.m4 = cs.r(var1[7]);
      this.e = cs.r("q");
      this.Z = avatar.t.j(var1[0], 11 * _9.j, 11 * _9.j);
      this.mC = cs.r(var1[6]);
      cs.V();
      if (vo.N < 200) {
         this.mj = b(17627, 1831830745471434311L);
      } else {
         this.mj = b(23597, 6763769806946838192L);
      }

      this.mS = new ta(vo.N, vo.V);
      this.S = b(1154, 9072380507277000216L);
      this.A = 360 / this.S;
      this.mq = new li(cx.i, 0);
      this.mT = new li(cx.p, 1);
      this.b = new li(cx.dp, 2);
      var1 = a;
      this.G = new li(var1[2], 3);
      this.u = new li(var1[5], new v());
      this.t = new li(var1[1], new wj(this));
      super.g = this.mq;
      super.X = this.u;
      super.J = this.b;
      this.s = b(12870, 313025812340820184L);
      this.mg = new boolean[3];
      this.q = new Vector();
   }

   private static void n(Vector var0, m6 var1, int var2) {
      try {
         for(int var3 = 0; var3 < var0.size(); ++var3) {
            qr var4 = (qr)var0.elementAt(var3);
            String var5 = "";
            switch (var4.Y) {
               case 1:
                  wn var10 = k9.J(var4.i);
                  kt var11 = k9.E[var10.S];
                  int var6 = var1.H;
                  int var7 = var1.G - 50;
                  vo.y(0, var6, var7, tn.M(var11.w * _9.j, var11.Z * _9.j, var11.p * _9.j, var11.U * _9.j, k9.j(var11.V).Z), var2);
                  break;
               case 2:
                  var5 = "+" + var4.D + cx.Gu;
                  var1.g(var1.kQ[0] + var4.D);
                  var2 += 20;
                  break;
               case 3:
                  var5 = "+" + var4.H + a[4];
                  var1.G(var1.kU + var4.H);
                  var2 += 20;
                  break;
               case 4:
                  var5 = "+" + var4.C + cx.Ji;
                  int[] var10000 = var1.kQ;
                  var10000[2] += var4.C;
                  var2 += 20;
            }

            try {
               if (!var5.equals("")) {
                  vo.V(var5, var1.H, var1.G - 50, 1, var2);
               }
            } catch (Exception var8) {
               throw a(var8);
            }
         }

      } catch (Exception var9) {
      }
   }

   public final void i() {
      this.m9.i();
      if (this.W > 0) {
         this.P -= this.W;
         if (this.P < 0) {
            this.P += 7200;
         }

         if (this.W < 10) {
            if (this.P / 20 % 30 == 0) {
               this.W = 0;
            }
         } else {
            --this.W;
         }

         if (vo.v % 8 == 4) {
            int var1 = tn.W(this.A);
            int var2;
            if ((var2 = this.P / 20 + var1 * this.S) > 360) {
               var2 -= 360;
            }

            var2 = tn.G(var2);
            var1 = this.mj * tn.L(var2) >> 10;
            var2 = -(this.mj * tn.V(var2)) >> 10;
            this.l(this.mS.e + var1, this.mS.X + var2);
         }
      } else if (this.o) {
         _h var8 = this;
         this.o = false;
         this.O = true;
         this.m8 = false;
         this.md = System.currentTimeMillis() / c(6274, 4854874674696350251L);

         for(int var14 = 0; var14 < var8.mm.size(); ++var14) {
            qr var3 = (qr)var8.mm.elementAt(var14);
            short var4;
            if (var14 == 0) {
               var4 = 150;
            } else if (var14 == 1) {
               var4 = 180;
            } else {
               var4 = 210;
            }

            int var5 = tn.G(var4);
            int var6 = var8.mj * tn.L(var5) >> 10;
            var5 = -(var8.mj * tn.V(var5)) >> 10;
            var3.J = var8.mS.e + var6;
            var3.s = var8.mS.X + var5;
         }
      }

      if (super.g == this.mT) {
         int var9 = 0;

         for(int var15 = 0; var15 < this.mg.length; ++var15) {
            if (this.mg[var15]) {
               ++var9;
            }
         }

         if (var9 == 3) {
            super.g = this.t;
            super.J = this.b;
         } else if (!L && !this.o && !this.O && this.W <= 0) {
            super.g = this.mq;
         }
      }

      for(int var10 = 0; var10 < this.q.size(); ++var10) {
         mg var16;
         mg var18;
         (var18 = var16 = (mg)this.q.elementAt(var10)).H = var18.H + var16.Y;
         if (var16.Y > 1 || var16.Y < -1) {
            int var19 = var16.Y;
            int var21 = var16.Y;
            var16.Y = var19 - var21 / tn.h(var16.Y);
         }

         var16.G += var16.v;
         ++var16.v;
         ++var16.f;
         if (var16.f > 20) {
            this.q.removeElement(var16);
         }
      }

      if (this.O) {
         for(int var11 = 0; var11 < this.mm.size(); ++var11) {
            if (!this.mg[var11] && System.currentTimeMillis() / c(21718, 8066908260155369084L) - this.md > (long)((var11 + 1) * 5)) {
               this.mg[var11] = true;
               qr var17 = (qr)this.mm.elementAt(var11);
               this.l(var17.J, var17.s);
            }
         }
      }

   }

   private void l(int var1, int var2) {
      for(int var3 = 0; var3 < 10; ++var3) {
         byte var4 = 1;
         if (var3 % 2 == 0) {
            var4 = -1;
         }

         mg var5;
         (var5 = new mg(var1, var2)).f = 0;
         var5.Y = var4 * (tn.W(80) / 10);
         var5.v = -tn.W(70) / 10;
         this.q.addElement(var5);
      }

   }

   public final void l() {
      if (!this.O) {
         if (vo.GU.E() == 1) {
            if (vo.W) {
               vo.GS[5] = true;
            }

            if (vo.G8) {
               vo.P[5] = true;
            }
         }

         if (vo.GS[5] && !this.o && this.m8) {
            if (this.s < 270) {
               this.s += 3;
            }
         } else if (this.s > 90) {
            this.s -= 3;
         }

         if (vo.P[5]) {
            if (this.s > 90 && !this.o && this.m8) {
               this.m7 = this.s;
               x = this.r;
               f = mt == 0 ? d : this.m7 - 90;
               w = 0;
               L = true;
               vo.e();
               (new Thread(new d8(this))).start();
            }

            vo.P[5] = false;
         }
      }

      super.l();
   }

   static void C(_h var0) {
      int var10003;
      if (mt == 0) {
         var10003 = d;
      } else if (mt == 2) {
         if (++I >= 180) {
            I = 0;
         }

         var10003 = I;
      } else {
         var10003 = tn.v.nextInt(180);
      }

      var0.m7 = var0.s = 90 + var10003;
      x = var0.r;
      f = var0.m7 - 90;
   }

   public final void Z(int var1, int var2, Vector var3) {
      if (var1 != GameMidlet.a_m6.Y) {
         m6 var4;
         if ((var4 = avatar.m9.E(var1)) != null) {
            n(var3, var4, var2 + 100 + 20);
         }
      } else {
         System.currentTimeMillis();
         ++w;
         if (m > 0 && w >= m) {
            L = false;
         }

         super.X = this.u;
         super.g = L ? this.G : this.mT;
         super.J = null;
         this.mm = var3;
         this.W = 0;
         this.o = true;
         vo.p();
      }
   }

    public final void v(Graphics object) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        boolean bl;
        int n9 = 0;
        block25: {
            int n10;
            int n11;
            block24: {
                bl = _j.R();
                if (this.m9 != null) {
                    this.m9.v((Graphics)object);
                }
                vo.U(object);
                n11 = this.P / 20;
                for (int i2 = 0; i2 < this.A; ++i2) {
                    n10 = n11 + i2 * this.S;
                    if (!bl) {
                        int n12 = n10;
                        if (n10 > 360) {
                            n12 -= 360;
                        }
                        if (n12 < 82 || n12 > 278) continue;
                        n8 = tn.G(n12);
                        int n13 = this.mj;
                        n7 = n13 * tn.L(n8) >> 10;
                        n13 = this.mj;
                        n6 = -(n13 * tn.V(n8)) >> 10;
                        object.drawImage(this.mC, this.mS.e + n7, this.mS.X + n6, 3);
                        if (!bl) continue;
                    }
                    break block24;
                }
                n10 = this.O ? 1 : 0;
            }
            if (n10 != 0) {
                Graphics graphics = object;
                _h _h2 = this;
                block7: for (n8 = 0; n8 < _h2.mm.size(); ++n8) {
                    long l10 = System.currentTimeMillis() / _h.c(16285, 3782604337801284917L) - _h2.md - (long)((n8 + 1) * 5);
                    n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                    if (!bl) {
                        if (n9 <= 0) continue;
                        qr qr2 = (qr)_h2.mm.elementAt(n8);
                        switch (qr2.Y) {
                            case 1: {
                                k9.J(qr2.i).K(graphics, qr2.J, qr2.s, 3);
                                vo.GA.R(graphics, qr2.q, qr2.J - 17, qr2.s - 7, 1);
                                if (!bl) continue block7;
                            }
                            case 2: {
                                vo.GA.R(graphics, cx.Gu, qr2.J, qr2.s - _9.C / 2, 2);
                                vo.GA.R(graphics, String.valueOf(qr2.D), qr2.J - 17, qr2.s - 8, 1);
                                if (!bl) continue block7;
                            }
                            case 3: {
                                vo.GA.R(graphics, a[8], qr2.J, qr2.s - _9.C / 2, 2);
                                vo.GA.R(graphics, String.valueOf(qr2.H), qr2.J - 17, qr2.s - 8, 1);
                                if (!bl) continue block7;
                            }
                            case 4: {
                                vo.GA.R(graphics, cx.Ji, qr2.J, qr2.s - _9.C / 2, 2);
                                vo.GA.R(graphics, String.valueOf(qr2.C), qr2.J - 17, qr2.s - 8, 1);
                            }
                        }
                        if (!bl) continue;
                    }
                    break;
                }
            } else {
                n9 = 0;
            }
            n5 = n9;
            for (n4 = 0; n4 < this.A; ++n4) {
                int n14;
                block27: {
                    block26: {
                        n3 = n11;
                        n2 = n4 * this.S;
                        if (bl) break block25;
                        n8 = n3 + n2;
                        if (n8 > 360) {
                            n8 -= 360;
                        }
                        if (n8 < 82 || n8 > 278) continue;
                        n14 = tn.G(n8);
                        n7 = this.mj;
                        n6 = n7 * tn.L(n14) >> 10;
                        n7 = this.mj;
                        n14 = -(n7 * tn.V(n14)) >> 10;
                        long l11 = System.currentTimeMillis() / _h.c(21718, 8066908260155369084L) - this.md;
                        if (this.O && n8 >= 150 && n8 <= 210 && (l11 > (long)((n5 + 1) * 5) || l11 <= (long)((n5 + 1) * 5 - 5))) break block26;
                        object.drawImage(this.e, this.mS.e + n6, this.mS.X + n14, 3);
                        if (!bl) break block27;
                    }
                    ++n5;
                }
                object.drawImage(this.l, this.mS.e + n6, this.mS.X + n14, 3);
                if (!bl) continue;
            }
            object.drawRegion(this.m4, 0, 0, 64, 62, 0, this.mS.e, this.mS.X, 40);
            object.drawRegion(this.m4, 0, 0, 64, 62, 1, this.mS.e, this.mS.X, 24);
            n4 = tn.G(this.s);
            int n15 = this.mj / 3 + 2;
            n2 = n15;
            n3 = n15;
        }
        n8 = n2;
        int n16 = n3 * tn.L(n4) >> 10;
        n8 = this.mj / 3 + 2;
        n7 = -(n8 * tn.V(n4)) >> 10;
        n6 = this.s + 90;
        if (n6 > 360) {
            n6 -= 360;
        }
        n6 = tn.G(n6);
        n4 = 6 * tn.L(n6) >> 10;
        n6 = -(6 * tn.V(n6)) >> 10;
        int n17 = this.s - 90;
        if (n17 < 0) {
            n17 += 360;
        }
        n17 = tn.G(n17);
        int n18 = 6 * tn.L(n17) >> 10;
        n17 = -(6 * tn.V(n17)) >> 10;
        object.setColor(_h.b(18054, 4399331854149499929L));
        object.fillTriangle(this.mS.e + n16, this.mS.X + n7, this.mS.e + n4, this.mS.X + n6, this.mS.e + n18, this.mS.X + n17);
        object.fillRoundRect(this.mS.e - 6, this.mS.X - 6, 12, 12, 12, 12);
        if (this.O || this.W > 0) {
            Graphics graphics = object;
            _h _h3 = this;
            for (n5 = 0; n5 < _h3.q.size(); ++n5) {
                mg mg2 = (mg)_h3.q.elementAt(n5);
                _h3.Z.H(mg2.f / 5, mg2.H, mg2.G, 0, 3, graphics);
                if (!bl) continue;
            }
        }
    }

   public final void y(Graphics var1) {
      this.v(var1);
      super.y(var1);
   }

   static int r(_h var0, int var1) {
      return var0.m7 = var1;
   }

   static int e(_h var0, int var1) {
      return var0.s = 90;
   }

   static Vector e(_h var0, Vector var1) {
      return var0.mm = var1;
   }

   static li m(_h var0) {
      return var0.mq;
   }

   static boolean i(_h var0, boolean var1) {
      return var0.o = false;
   }

   static boolean F(_h var0, boolean var1) {
      return var0.O = false;
   }

   static {
      String[] var21 = new String[]{
         "st", // [0]
         "Quay tiếp", // [1]
         "Dừng quay", // [2]
         "/dialLucky.av", // [3]
         " xp", // [4]
         "Menu", // [5]
         "cb", // [6]
         "sq", // [7]
         "xp" // [8]
      };
      a = var21;
      long var8 = 2117850056701059530L;
      long[] var14 = new long[6];
      int var11 = 0;
      String var12 = "iFáàâL\u001dÓ¹ÄÌ\u0002\u0083/iHhvEfp¡\u0007 (Óñ¿UC\u009fÝ";
      int var13 = "iFáàâL\u001dÓ¹ÄÌ\u0002\u0083/iHhvEfp¡\u0007 (Óñ¿UC\u009fÝ".length();
      int var10 = 0;

      label53:
      while(true) {
         int var34 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var34, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
                     cb = new Integer[6];
                     long var0 = 6133029837972925937L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "abd¾\u0011@  \u0016C\u001cïço\u00842:ï\u008cv;\u0006Ëé";
                     int var5 = "abd¾\u0011@  \u0016C\u001cïço\u00842:ï\u008cv;\u0006Ëé".length();
                     int var2 = 0;

                     do {
                        var34 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var34 = var3++;
                        var65 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        var54 = -1;
                        var6[var34] = var65;
                     } while(var2 < var5);

                     db = var6;
                     gb = new Long[3];
                     mB = null;
                     Q = b(26071, 978248465211596620L);
                     mt = 1;
                     d = 0;
                     m = 0;
                     break label53;
                  }
                  break;
               default:
                  var27[var34] = var65;
                  if (var10 < var13) {
                     continue label53;
                  }

                  var12 = "Ê\u0093µm\u00127:6\u0018c¯\u007f&Y_Ì";
                  var13 = "Ê\u0093µm\u00127:6\u0018c¯\u007f&Y_Ì".length();
                  var10 = 0;
            }

            var34 = var10;
            var10 += 8;
            var15 = var12.substring(var34, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var27 = var14;
            var34 = var11++;
            var46 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
            var54 = 0;
         }
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31391;
      if (cb[var3] == null) {
         cb[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return cb[var3];
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 29352) & 32767;
      if (gb[var3] == null) {
         gb[var3] = new Long(db[var3] ^ var1);
      }

      return gb[var3];
   }
}
