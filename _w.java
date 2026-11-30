import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextField;
import vn.lapro.GameMidlet;

public final class _w extends _j {
   public static _w wc;
   private t r;
   public final t wt;
   private byte[] b;
   private Vector u;
   private byte wH;
   private byte L;
   private byte wk = (byte)b(10300, 525811198285844848L);
   private int wK;
   private int d;
   private static Image m;
   private static Image wW;
   public int o;
   private static int w;
   private static int G;
   private static int Q;
   private static int wz;
   private static int wu;
   private static int O;
   private static int I;
   private static int P;
   private static int s;
   private static int x;
   public hm t;
   public static String c;
   private boolean w9;
   public static boolean A;
   public static final Image[] wq;
   private static final Vector l;
   private static t wi;
   public final li wy;
   private li wC;
   private int wM;
   private int Z;
   private int wU;
   private int W;
   boolean e = false;
   private int q;
   private int S;
   private long wJ;
   private long wP;
   public static hm wX;
   public static byte f;
   private static final String[] a;
   private static final long[] cb;
   private static final Integer[] db;
   private static final long gb;

   public static _w S() {
      return wc == null ? (wc = new _w()) : wc;
   }

   public final void P() {
      super.P();
      if (!qb.n) {
         vo.p();
      }

      if (m9.P != -1) {
         vo.p();
      }

      super.X = this.wy;
      if (vo.Gh) {
         (vo.Gx = new d4()).m();
         super.X = null;
      } else if (_j.D > 0 && f == 1) {
         _f.l().x(vo.GB);
      }

      if (vo.GL == 0) {
         vo.GL = 1;
      }

      vo.k.removeAllElements();
      this.r();
      d9.Tg = -1;
   }

   public _w() {
      String[] var1 = a;
      cs.F(var1[11]);
      this.wt = t.j(var1[2], 13 * _9.j, 11 * _9.j);
      cs.V();
      cs.F(var1[0]);
      m = cs.r(var1[7]);
      wW = cs.r(var1[10]);
      cs.V();
      this.wy = new li(cx.Gi, 0);
      super.X = this.wy;
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            if (vo.Gx == null || !d4.u) {
               Vector var4;
               Vector var10000 = var4 = new Vector();
               String[] var3 = a;
               var10000.addElement(new li(var3[3], new k_(this)));
               var4.addElement(new li(var3[8], new qh()));
               var4.addElement(new li(var3[4], new tb()));
               if (vo.O == 0) {
                  var4.addElement(d9.P().TV);
               }

               var4.addElement(new li(cx.GB, 1));
               var4.addElement(new li(cx.J1, 2));
               if (!_t.c) {
                  var4.addElement(new li(cx.dn, 3));
               }

               var4.addElement(new li(cx.dh, 4));
               var4.addElement(new li(cx.GQ, 5));
               var4.addElement(new li(cx.JR, 6));
               __.G().b(var4, 0);
            }

            return;
         case 1:
            d9.P().P();
            wi = null;
         default:
      }
   }

   public final void j(int var1, int var2) {
      switch (var1) {
         case 1:
            _v.i().P();
            return;
         case 2:
            sa.r().W((byte)6, "");
            return;
         case 3:
            d9.P().C();
            return;
         case 4:
            Form var5 = new Form(cx.Gw);
            TextField var6 = new TextField(cx.Jq, "", 50, 3);
            var5.append(var6);
            var5.append(cx.JV);
            Command var3 = new Command(cx.Jr, 4, 1);
            var5.addCommand(var3);
            Command var4 = new Command(cx.dp, 2, 1);
            var5.addCommand(var4);
            var5.setCommandListener(new tg(var3, var6));
            Display.getDisplay(GameMidlet.a).setCurrent(var5);
            return;
         case 5:
            sa.r().W((byte)3, (String)null);
            return;
         case 6:
            d9.P().W();
            return;
         case 7:
            d4.O();
            (vo.Gx = new d4()).m();
            super.X = null;
         default:
      }
   }

   public final void h() {
      if (!A && vo.GB != _r.t) {
         d9.P().P();
         wi = null;
      } else {
         d9.P().W();
      }
   }

   public final void j(t var1, byte[] var2, Vector var3, int var4, li var5) {
      k9.I((short)839);
      GameMidlet.a.Z = false;
      this.wk = (byte)var4;
      this.r = var1;
      this.b = var2;
      this.u = var3;
      this.wH = (byte)b(19889, 7757205521335252220L);
      this.wC = var5;
      if (vo.O == 0) {
         super.g = var5;
      }

      this.L = (byte)(var2.length / this.wH);
      super.J = null;
      this.w();
      this.t = null;
      l.removeAllElements();

      for(int var6 = 0; var6 < 7; ++var6) {
         int var7 = var6 * this.wH * this.wk / 10 + 50;
         int var8 = tn.W(10) * (this.L * this.wk / 10) + 20;
         l.addElement(new ta(var7, var8, tn.W(2)));
      }

      O = I = G = w = this.o = 0;
      this.r();
      if (A) {
         cs.F(a[1]);
         wi = new t(cs.r("k"), 40 * _9.j, 40 * _9.j);
         cs.V();
      }

   }

   public final void w() {
      this.wK = (vo.N - this.wH * this.wk) / 2;
      this.d = (vo.T - vo.y - this.L * this.wk) / 2;
      if (this.wK < 0) {
         this.wK = 0;
      }

      if (this.d < 0) {
         this.d = 0;
      }

      wu = this.wH * this.wk - vo.N;
      x = this.L * this.wk - vo.T;
      if (wu < 0) {
         G = 0;
         wu = 0;
      }

      if (x < 0) {
         I = 0;
         x = 0;
      }

   }

   public final void i() {
      if (this.wM != 0) {
         if (I < 0 || I > x) {
            this.wM -= this.wM / 4;
            I += this.wM / 20;
            if (this.wM / 10 <= 1) {
               this.wM = 0;
            }
         }

         O = I += this.wM / 10;
         this.wM -= this.wM / 10;
         if (this.wM / 10 == 0) {
            this.wM = 0;
         }
      }

      if (I < 0) {
         O = 0;
         this.wM = 0;
      } else if (I > x) {
         O = x;
         this.wM = 0;
      }

      if (this.Z != 0) {
         if (G < 0 || G > wu) {
            this.Z -= this.Z / 4;
            G += this.Z / 20;
            if (this.Z / 10 <= 1) {
               this.Z = 0;
            }
         }

         G += this.Z / 10;
         this.Z -= this.Z / 10;
         w = G;
         if (this.Z / 10 == 0) {
            this.Z = 0;
         }
      }

      if (G < 0) {
         w = 0;
         this.Z = 0;
      } else if (G > wu) {
         w = wu;
         this.Z = 0;
      }

      if (I != O) {
         s = O - I << 2;
         P += s;
         I += P >> 4;
         P &= 15;
      }

      if (G != w) {
         wz = w - G << 2;
         Q += wz;
         G += Q >> 4;
         Q &= 15;
      }

      if (O < 0 || I < 0) {
         I = 0;
         O = 0;
      }

      if (O > x || I > x) {
         O = I = x;
      }

      if (w < 0 || G < 0) {
         G = 0;
         w = 0;
      }

      if (w > wu || G > wu) {
         w = G = wu;
      }

      for(int var1 = 0; var1 < l.size(); ++var1) {
         ta var2;
         (var2 = (ta)l.elementAt(var1)).e = var2.e - (var2.A + (vo.v % 5 == 1 ? 1 : 0));
         if (var2.e < -this.wK - 50) {
            int var3 = this.wK;
            var2.e = var3 + tn.W(4) * 50 + this.wH * this.wk;
            var2.X = tn.W(10) * (this.L * this.wk / 10) + 10;
            var2.A = tn.W(2);
         }
      }

   }

   public static void s() {
      _6._4 = "e";
      _z.Q = "f";
      _t.f = "a";
      d9.t = vo.i(c, -2);
   }

   public final void l() {
      ++this.wP;
      if (vo.Gx == null || !d4.u) {
         super.l();
      }

      this.e = false;
      if (vo.S(0, 0, vo.N, vo.m)) {
         int var1 = vo.u();
         int var2 = vo.Z();
         if (vo.Gx == null && vo.r) {
            vo.r = false;

            for(int var3 = 0; var3 < this.u.size(); ++var3) {
               k5 var4 = (k5)this.u.elementAt(var3);
               if (vo.S(this.wK + var4.z * this.wk + this.wk / 2 - 24 * _9.j - G, this.d + var4.E * this.wk - 56 * _9.j - I, 48 * _9.j, 56 * _9.j)) {
                  this.o = var3;
                  return;
               }
            }
         }

         if (vo.W) {
            if (vo.v % 3 == 0) {
               this.q = vo.D;
               this.S = vo.u;
               this.wJ = this.wP;
            }

            this.wM = 0;
            this.Z = 0;
            if (!this.w9) {
               this.w9 = true;
               this.wU = G;
               this.W = I;
            }

            O = this.W + var2;
            w = this.wU + var1;
            S();
            I = O;
            G = w;
         }

         if (vo.G8) {
            int var6 = (int)(this.wP - this.wJ);
            int var7 = this.q - vo.D;
            if (var6 < 10) {
               if (O >= 0 && O < x) {
                  this.wM = var7 / var6 * 10;
               }

               var7 = this.S - vo.u;
               if (w >= 0 && w < wu) {
                  this.Z = var7 / var6 * 10;
               }
            }

            this.wJ = gb;
            this.w9 = false;
            if (tn.h(var1) < 10 && tn.h(var2) < 10) {
               k5 var5 = (k5)this.u.elementAt(this.o);
               if (vo.S(this.wK + var5.z * this.wk + this.wk / 2 - 24 * _9.j - G, this.d + var5.E * this.wk - 56 * _9.j - I, 48 * _9.j, 56 * _9.j)) {
                  this.wC.r();
                  return;
               }

               w = vo.u + G - vo.f;
               O = vo.D + I - vo.f;
               S();
            }
         }
      }

      if (this.t == null) {
         if (!vo.g(2) && !vo.g(4)) {
            if (vo.g(8) || vo.g(6)) {
               ++this.o;
               if (this.o >= this.u.size()) {
                  this.o = 0;
               }

               this.e = true;
            }
         } else {
            --this.o;
            if (this.o < 0) {
               this.o = this.u.size() - 1;
            }

            this.e = true;
         }
      } else if (vo.Gx == null) {
         this.t.l();
      }

      if (this.e) {
         this.r();
      }

   }

   private void r() {
      k5 var1;
      w = (var1 = (k5)this.u.elementAt(this.o)).z * this.wk - vo.N / 2;
      O = var1.E * this.wk - vo.T / 2;
      S();
   }

   private static void S() {
      if (O < 0) {
         O = 0;
      }

      if (O > x) {
         O = x;
      }

      if (w < 0) {
         w = 0;
      }

      if (w > wu) {
         w = wu;
      }

   }

   public final void y(Graphics var1) {
      this.v(var1);
      if (vo.Gx == null || !d4.u) {
         super.y(var1);
      }

      vo.M(var1);
   }

   public final void v(Graphics var1) {
      vo.U(var1);
      var1.setColor(0);
      var1.fillRect(0, 0, vo.N, vo.T);
      var1.translate(this.wK, this.d);
      boolean var10000 = _j.R();
      var1.translate(-G, -I);
      int var3 = 0;
      boolean var2 = var10000;

      while(true) {
         if (var3 < this.b.length) {
            byte var4;
            int var5 = (var4 = this.b[var3]) / this.r.b;
            this.r.h(var5, var4 % this.r.b, var3 % this.wH * this.wk, var3 / this.wH * this.wk, var1);
            if (var2) {
               break;
            }

            ++var3;
            if (!var2) {
               continue;
            }
         }

         var3 = 0;
         break;
      }

      while(var3 < this.u.size()) {
         label79: {
            k5 var10 = (k5)this.u.elementAt(var3);
            if (var3 == this.o) {
               var1.drawImage(wW, var10.z * this.wk + this.wk / 2, var10.E * this.wk, 33);
               if (A) {
                  wi.H(var3, var10.z * this.wk + this.wk / 2, var10.E * this.wk - 12 * _9.j, 0, 33, var1);
                  if (!var2) {
                     break label79;
                  }
               }

               k9.J(var1, var10.M, var10.z * this.wk + this.wk / 2, var10.E * this.wk - 12 * _9.j, 33);
               if (!var2) {
                  break label79;
               }
            }

            var1.drawImage(m, var10.z * this.wk + this.wk / 2, var10.E * this.wk - var10.o / 3, 33);
            ++var10.o;
            if (var10.o >= 9) {
               var10.o = 0;
            }
         }

         ++var3;
         if (var2) {
            break;
         }
      }

      Graphics var9 = var1;
      _w var11 = this;
      int var12 = 0;

      while(var12 < var11.u.size()) {
         k5 var6;
         int var7 = (var6 = (k5)var11.u.elementAt(var12)).z * var11.wk;
         int var8;
         if ((var8 = var6.E * var11.wk) < I + 50) {
            var8 = I + 50;
         }

         if (var8 > I + vo.T - 20) {
            var8 = I + vo.T - 20;
         }

         if (var7 < G + 20) {
            var7 = G + 20;
         }

         if (var7 > G + vo.N - 47) {
            var7 = G + vo.N - 47;
         }

         vo.GA.R(var9, var6.W, var7 + 10, var8 - (var12 == var11.o ? 70 * _9.j : 35 * _9.j) - var6.o / 3, 2);
         ++var12;
         if (var2) {
            break;
         }
      }

      Graphics var13 = var1;
      int var14 = 0;

      while(var14 < l.size()) {
         ta var15;
         if ((var15 = (ta)l.elementAt(var14)).e > G - 30 && var15.e < G + 30 + vo.N && var15.X > I - 20 && var15.X < I + 20 + vo.m) {
            var13.drawImage(wq[var15.A], var15.e, var15.X, 3);
         }

         ++var14;
         if (var2) {
            break;
         }
      }

      vo.U(var1);
   }

   public final void o(byte var1, String var2, String var3, String var4) {
      StringBuffer var10000 = new StringBuffer();
      String[] var5 = a;
      var10000.append(var5[9]).append(var3).append(var5[5]).append(var4).toString();
      if (var1 == 0) {
         wX = new mc(this, var2);
      } else if (var1 == 1) {
         wX = new q0(this, var2);
      } else {
         if (var1 == 2) {
            _t.o().HD.M(var3);
            _t.o().Hb.M(var4);
            _t.o().O();
            vo.I(a[6]);
            wX = null;
         }

      }
   }

   static {
      String[] var15 = new String[12];
      int var13 = 0;
      String var12 = "@tB@|C\\ApR\n@tB@|C\\ApR\u0002\u001aa\t;cAI9gI\u0002t\u0010,yQ_ỚN\b\u001bñM\u0006rHGỌ\u007f\u0003O1\u0004\u0013ſĒJA9KÕOeLÆwH\b\fåJA7\u0003\u001cXG\u000f'ñJN9ıự\u0001v\u0004HqAF\u0007\u0013\u0000\u007fvC~I[\u001btVd`eE\u000exH\u001c9";
      int var14 = "@tB@|C\\ApR\n@tB@|C\\ApR\u0002\u001aa\t;cAI9gI\u0002t\u0010,yQ_ỚN\b\u001bñM\u0006rHGỌ\u007f\u0003O1\u0004\u0013ſĒJA9KÕOeLÆwH\b\fåJA7\u0003\u001cXG\u000f'ñJN9ıự\u0001v\u0004HqAF\u0007\u0013\u0000\u007fvC~I[\u001btVd`eE\u000exH\u001c9".length();
      char var11 = '\n';
      int var18 = -1;

      label64:
      while(true) {
         byte var10000 = 123;
         ++var18;
         String var10001 = var12.substring(var18, var18 + var11);
         byte var10002 = -1;

         while(true) {
            label59: {
               char[] var38 = var10001.toCharArray();
               int var10004 = var38.length;
               int var16 = 0;
               byte var41 = var10000;
               var33 = var38;
               int var24 = var10004;
               char[] var52;
               int var10006;
               if (var10004 <= 1) {
                  var52 = var38;
                  var10004 = var10000;
                  var10006 = var16;
               } else {
                  var41 = var10000;
                  var24 = var10004;
                  if (var10004 <= var16) {
                     break label59;
                  }

                  var52 = var38;
                  var10004 = var10000;
                  var10006 = var16;
               }

               while(true) {
                  int var61 = var52[var10006];
                  switch (var16 % 7) {
                     case 0:
                        var61 = 20;
                        break;
                     case 1:
                        var61 = 106;
                        break;
                     case 2:
                        var61 = 95;
                        break;
                     case 3:
                        var61 = 93;
                        break;
                     case 4:
                        var61 = 98;
                        break;
                     case 5:
                        var61 = 91;
                        break;
                     default:
                        var61 = 83;
                  }

                  var52[var10006] = (char)(var61 ^ var10004 ^ var61);
                  ++var16;
                  if (var41 == 0) {
                     var10006 = var41;
                     var52 = var33;
                     var10004 = var41;
                  } else {
                     if (var24 <= var16) {
                        break;
                     }

                     var52 = var33;
                     var10004 = var41;
                     var10006 = var16;
                  }
               }
            }

            String var50 = new String(var33);
            switch (var10002) {
               case 0:
                  var15[var13++] = var50;
                  if ((var18 += var11) >= var14) {
                     a = var15;
                     long var2 = 8787398523190387845L;
                     long[] var8 = new long[2];
                     int var5 = 0;
                     String var6 = "ÔÍúóNlÐ[E\u0006Æ\u001b\u008eN5å";
                     int var7 = "ÔÍúóNlÐ[E\u0006Æ\u001b\u008eN5å".length();
                     int var4 = 0;

                     do {
                        int var26 = var4;
                        var4 += 8;
                        byte[] var9 = var6.substring(var26, var4).getBytes("ISO-8859-1");
                        var26 = var5++;
                        long var51 = (((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L) ^ var2;
                        boolean var43 = true;
                        var8[var26] = var51;
                     } while(var4 < var7);

                     cb = var8;
                     db = new Integer[2];
                     long var0 = 5758894015724293672L;
                     long var36 = -5758894015724293673L ^ var0;
                     boolean var28 = true;
                     gb = var36;
                     A = false;
                     wq = new Image[2];
                     l = new Vector();
                     return;
                  }

                  var11 = var12.charAt(var18);
                  break;
               default:
                  var15[var13++] = var50;
                  if ((var18 += var11) < var14) {
                     var11 = var12.charAt(var18);
                     continue label64;
                  }

                  var12 = "z9#\b7\u000b28\u0000y>n";
                  var14 = "z9#\b7\u000b28\u0000y>n".length();
                  var11 = 3;
                  var18 = -1;
            }

            var10000 = 12;
            ++var18;
            var10001 = var12.substring(var18, var18 + var11);
            var10002 = 0;
         }
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14669;
      if (db[var3] == null) {
         db[var3] = new Integer((int)(cb[var3] ^ var1));
      }

      return db[var3];
   }
}
