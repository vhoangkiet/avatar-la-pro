import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class _k extends _j {
   public static _k c;
   private int b;
   private int e;
   private int q;
   private int o;
   private int r;
   private int A;
   private boolean Z = false;
   private Vector d;
   private short[] f;
   private _j l;
   private li I;
   public boolean Q = false;
   private boolean x;
   private long L = 0L;
   private static Vector m;
   private static final String[] a;
   private static final long s;
   private static final long[] t;
   private static final Long[] u;

   public static _k D() {
      return c == null ? (c = new _k()) : c;
   }

   public final void P() {
      if (vo.GB != this) {
         this.l = vo.GB;
      }

      this.F();
      super.P();
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            this.Z();
            return;
         case 1:
            this.Z();
            li var3;
            if ((var3 = (li)this.d.elementAt(this.b)).s != null) {
               var3.s.l();
               return;
            } else {
               this.j(var3.I, var3.v);
            }
         default:
      }
   }

   public final void F() {
      if (vo.O == 0) {
         super.J = new li(cx.dp, 0);
      } else {
         this.Z = true;
      }

      this.I = new li(cx.dZ, 1);
   }

   private void Z() {
      this.l.P();
      if (d9.TM != null) {
         d9.TM.Z = false;
      }

      super.g = null;
      this.x = false;
   }

   public final void j(int var1, int var2) {
      boolean var3 = _j.R();
      switch (var1) {
         case 1:
            d9.P().t();
            return;
         case 2:
            byte[] var15 = new byte[]{4, 5, 6, 7, 8, 9, 10, 11, 12};
            Vector var19 = new Vector();
            int var21 = 0;

            while(true) {
               if (var21 < var15.length) {
                  var19.addElement(new ug("", var21, var15, var21));
                  if (var3) {
                     break;
                  }

                  ++var21;
                  if (!var3) {
                     continue;
                  }
               }

               this.c(var19);
               break;
            }

            return;
         case 3:
            this.q();
            return;
         case 4:
            d9.w = true;
            sr.S().a(GameMidlet.a.Y);
            return;
         case 5:
            _c.R().A(false);
            return;
         case 6:
            this.Q = false;
            sa.r().Y(GameMidlet.a.Y);
            return;
         case 7:
            d9.G(d9.TM);
            return;
         case 8:
            sa.r().k(26);
            vo.e();
            return;
         case 9:
            d9.P();
            d9.Y();
            return;
         case 10:
            d9.S();
            return;
         case 11:
            d9.w = true;
            d9.g();
            return;
         case 12:
            d9.P().d();
            return;
         case 13:
            d9.c();
            return;
         case 14:
         default:
            return;
         case 15:
            d9.P().z(GameMidlet.a);
            return;
         case 16:
            mh var20;
            if ((var20 = (mh)d9.I.elementAt(var2)).u == 1) {
               if (var20.T != 33 && var20.T != 34) {
                  int var18;
                  label81: {
                     var11 = sa.r();
                     var18 = var20.T;
                     if (d9.TM != null) {
                        var2 = d9.TM.Y;
                        if (!var3) {
                           break label81;
                        }
                     }

                     var2 = -1;
                  }

                  var11.R(var18, var2);
                  return;
               }

               String[] var25 = a;
               vo.J.c(var25[2], new ql(this, var20), 1);
               vo.J.v.F(true);
               vo.J.v.M(String.valueOf("1"));
               return;
            }
            break;
         case 17:
            sa.r().C(var2);
            return;
         case 18:
            mh var9;
            if ((var9 = (mh)d9.I.elementAt(var2)).u == 0) {
               sa var17 = sa.r();
               var2 = var9.T;
               int var10;
               if (d9.TM != null) {
                  var10 = d9.TM.Y;
               } else {
                  var10 = -1;
               }

               var17.R(var2, var10);
               return;
            }
            break;
         case 19:
            byte[] var16 = new byte[]{4, 5, 6, 7, 8, 9, 10, 11, 12};
            if (var2 == 0) {
               d9.U(4);
               return;
            }

            d9.U(var16[var2]);
            return;
         case 20:
            if ((GameMidlet.a.M == 0 || GameMidlet.a.M == -5) && !th.i) {
               if (m9.u != null && m9.u.b == 5) {
                  sr.S().A(((m0)m9.u).z);
                  return;
               }

               Vector var12 = new Vector();
               li var8 = this.w(cx.J1, 4, 17);
               li var4 = this.w(cx.Gy, 6, 14);
               li var5 = this.w(cx.Gm, 21, 14);
               li var6 = this.w(cx.Jn, 15, 17);
               var12.addElement(var8);
               var12.addElement(var6);
               var12.addElement(var5);
               var12.addElement(var4);
               if (vo.GB != _z.C()) {
                  D().c(var12);
               }

               return;
            }

            return;
         case 21:
            sa.r().Y(GameMidlet.a.Y);
            this.Q = true;
            return;
         case 22:
            if (A(d9.TM.S)) {
               N(d9.TM.S);
               String[] var24 = a;
               vo.I(var24[1] + d9.TM.H);
               return;
            }

            m.addElement(d9.TM.S);
            String[] var23 = a;
            vo.I(var23[5] + d9.TM.H);
            return;
         case 23:
            d9 var26 = d9.P();
            String[] var22 = a;
            var26.T(var22[4]);
            return;
         case 24:
            d9 var10000 = d9.P();
            String[] var7 = a;
            var10000.T(var7[0]);
            return;
         case 25:
            d9.P().T(a[3]);
            return;
      }

   }

   private static void N(String var0) {
      for(int var1 = 0; var1 < m.size(); ++var1) {
         if (((String)m.elementAt(var1)).equalsIgnoreCase(var0)) {
            m.removeElementAt(var1);
         }
      }

   }

   public static boolean A(String var0) {
      for(int var1 = 0; var1 < m.size(); ++var1) {
         if (((String)m.elementAt(var1)).equalsIgnoreCase(var0)) {
            return true;
         }
      }

      return false;
   }

   public final void q() {
      if (d9.TM != null) {
         Vector var1;
         (var1 = new Vector()).addElement(this.w(cx.Bk, 9, 13));
         var1.addElement(this.w(cx.Bh, 12, 2));
         var1.addElement(this.w(cx.Bu, 10, 21));
         var1.addElement(this.w(cx.BX, 7, 11));
         var1.addElement(this.w(cx.BR, 8, 12));
         var1.addElement(this.w(cx.Gj, 11, 19));
         var1.addElement(this.w(cx.a, 13, 22));
         if (d9.I.size() > 0) {
            for(int var2 = 0; var2 < d9.I.size(); ++var2) {
               mh var3;
               if ((var3 = (mh)d9.I.elementAt(var2)).u == 1) {
                  var1.addElement(new lh(var3.i, var2, var3));
               }
            }
         }

         this.c(var1);
      }

   }

   public final void r() {
      if ((GameMidlet.a.M == 0 || GameMidlet.a.M == -5) && !th.i) {
         if (m9.u != null && m9.u.b == 5) {
            sr.S().A(((m0)m9.u).z);
            return;
         }

         if (m9.u != null && m9.u.b == 0 && ((m6)m9.u).Y == -100) {
            vo.U(cx.Bq, new v8());
            return;
         }

         Vector var1 = new Vector();
         li var2 = this.w(cx.Ba, 1, 1);
         li var3 = this.w(cx.Jz, 2, 0);
         li var4 = this.w(cx.dg, 3, 20);
         li var5 = this.w(cx.BA, 20, 17);
         li var6 = this.w(cx.Jw, 5, 18);
         if (vo.O == 0) {
            var1.addElement(var4);
         }

         var1.addElement(var5);
         var1.addElement(var3);
         if (vo.O == 0) {
            var1.addElement(d9.P().TV);
         }

         if (GameMidlet.a.w != 14) {
            var1.addElement(var2);
         }

         var1.addElement(var6);
         if (vo.O > 0 && d9.L != null && d9.L.size() > 0) {
            for(int var7 = 0; var7 < d9.L.size(); ++var7) {
               mh var9 = (mh)d9.L.elementAt(var7);
               var1.addElement(new ut(var9.i, var7, var9));
            }
         }

         if (d9.I.size() > 0) {
            for(int var8 = 0; var8 < d9.I.size(); ++var8) {
               mh var10;
               if ((var10 = (mh)d9.I.elementAt(var8)).u == 0) {
                  var1.addElement(new l3(var10.i, var8, var10));
               }
            }
         }

         if (vo.GB != _z.C()) {
            D().c(var1);
         }
      }

   }

   public static void b() {
      m6 var0 = GameMidlet.a;
      if (vo.GB != c) {
         _z.C().a7 = false;
         _z.C().Q(new String[]{cx.Gm, cx.D}, new Vector[]{d9.P().x(var0), d9.P().g(GameMidlet.a, var0.Y, 1)}, (Vector)null);
         _z.C().U(d9.P().y(var0.kS, 0, 0, false), 0);
         _z.C().U(d9.P().y(GameMidlet.a, 1, 0, true), 1);
         if (vo.GB != _z.C()) {
            _z.C().P();
         }
      }

   }

   private li w(String var1, int var2, int var3) {
      return new uj(var1, var2, var3);
   }

   public final li i(String var1, hm var2, int var3) {
      return new u9(var1, new kf(var2), var3);
   }

   public final void c(Vector var1) {
      this.d = var1;
      if (vo.K) {
         this.o = 40 * _9.j + (_9.j - 1) * 20;
         if (vo.O == 1 && vo.N > 300) {
            this.o += 20;
         }
      } else {
         this.o = (int)s;
      }

      this.r = this.o + 2 * _9.j;
      this.q = _9.C << 1;
      this.e = 0;
      this.A = vo.N / this.r;
      if (var1.size() * this.r < vo.N) {
         this.e = (vo.N - var1.size() * this.r) / 2;
      } else {
         this.e = (vo.N - this.A * this.r) / 2;
      }

      this.f = new short[var1.size()];

      for(int var2 = 0; var2 < this.f.length; ++var2) {
         this.f[var2] = -40;
      }

      if (this.b >= var1.size()) {
         this.b = 0;
      }

      if (d9.TM != null && vo.O > 0) {
         d9.TM.Z = true;
      }

      if (vo.O > 0) {
         this.q = vo.V - (var1.size() / this.A + 1) * this.o / 2;
      }

      this.P();
      if (vo.O == 0) {
         super.g = this.I;
      }

   }

   public final void i() {
      this.l.i();

      for(int var1 = 0; var1 < this.f.length; ++var1) {
         if (this.f[var1] != var1 % this.A * this.r) {
            short[] var2;
            (var2 = this.f)[var1] = (short)(var2[var1] + (var1 % this.A * this.r - this.f[var1]) / 3);
         }
      }

   }

   public final void l() {
      if (vo.r) {
         boolean var1 = false;

         for(int var2 = this.d.size() - 1; var2 >= 0; --var2) {
            if (vo.S(this.f[var2] + this.e, this.q + var2 / this.A * this.r, this.o, this.o)) {
               this.b = var2;
               this.x = true;
               this.Z = false;
               var1 = true;
               this.L = System.currentTimeMillis() / b(9265, 1941276088375451461L);
               break;
            }
         }

         if (!var1) {
            this.Z();
         }
      }

      if (this.x) {
         if (System.currentTimeMillis() / b(32454, 6467409453492487600L) - this.L > b(18870, 7571268747087934147L)) {
            this.Z = false;
         }

         if (vo.G8) {
            this.x = false;
            this.Z = true;

            for(int var3 = this.d.size() - 1; var3 >= 0; --var3) {
               if (vo.S(this.f[var3] + this.e, this.q + var3 / this.A * this.r, this.o, this.o)) {
                  if (var3 == this.b) {
                     this.Z();
                     this.K(1, -1);
                  }
                  break;
               }
            }

            vo.G8 = false;
         }
      }

      if (vo.g(4)) {
         --this.b;
         if (this.b < 0) {
            this.b = this.d.size() - 1;
         }
      } else if (vo.g(6)) {
         ++this.b;
         if (this.b >= this.d.size()) {
            this.b = 0;
         }
      } else if (vo.g(2)) {
         int var4;
         if ((var4 = this.b - this.A) >= 0 || (var4 = this.d.size() / this.A * this.A + this.A + var4) < this.d.size()) {
            this.b = var4;
         }
      } else if (vo.g(8)) {
         this.b += this.A;
         if (this.b >= this.d.size()) {
            this.b %= this.A;
         }
      }

      super.l();
   }

   public final void y(Graphics var1) {
      this.l.v(var1);
      vo.U(var1);
      _k var2 = this;
      if (GameMidlet.a.w != 14) {
         GameMidlet.a.B(var1, GameMidlet.a.H * _9.j - qq.W().u, GameMidlet.a.G * _9.j - qq.W().g, false);
      }

      li var3 = (li)this.d.elementAt(this.b);
      vo.GA.R(var1, var3.R, vo.f, this.q - 20, 2);
      var1.translate(this.e, this.q);

      for(int var6 = this.d.size() - 1; var6 >= 0; --var6) {
         byte var4 = 0;
         li var5 = (li)var2.d.elementAt(var6);
         if (var6 == var2.b && !var2.Z) {
            var4 = 4;
         }

         vo.GU.b(var1, var2.f[var6], var6 / var2.A * var2.r, var2.o, var2.o, var4);
         var5.O(var1, var2.r / 2 + var2.f[var6], var2.r / 2 + var6 / var2.A * var2.r);
      }

      super.y(var1);
   }

   static {
      String[] var15 = new String[6];
      int var13 = 0;
      String var12 = "\u000bC\u0004TWK\u0010ūÔSTỹ\u0005\u0002\u0013Ẁ\u001d\u0016UM\u0000\u000f\u0017\n(ỦSZƆỆ\u000f\u001c\rS\t\u000bC\u0004Z]Q\u0013\u001eX";
      int var14 = "\u000bC\u0004TWK\u0010ūÔSTỹ\u0005\u0002\u0013Ẁ\u001d\u0016UM\u0000\u000f\u0017\n(ỦSZƆỆ\u000f\u001c\rS\t\u000bC\u0004Z]Q\u0013\u001eX".length();
      char var11 = 6;
      int var18 = -1;

      label67:
      while(true) {
         byte var10000 = 40;
         ++var18;
         String var10001 = var12.substring(var18, var18 + var11);
         byte var10002 = -1;

         while(true) {
            label62: {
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
                     break label62;
                  }

                  var52 = var38;
                  var10004 = var10000;
                  var10006 = var16;
               }

               while(true) {
                  int var61 = var52[var10006];
                  switch (var16 % 7) {
                     case 0:
                        var61 = 83;
                        break;
                     case 1:
                        var61 = 31;
                        break;
                     case 2:
                        var61 = 91;
                        break;
                     case 3:
                        var61 = 30;
                        break;
                     case 4:
                        var61 = 30;
                        break;
                     case 5:
                        var61 = 13;
                        break;
                     default:
                        var61 = 73;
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
                     long var8 = 9129600708716283628L;
                     long var36 = 6786974281024685810L ^ var8;
                     int var26 = -1;
                     s = var36;
                     long var0 = 5955246162141255895L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "HU\u0084\u0084&ä\u0007ö;·Ä\u001a¥Aj\u001e\u000be\u0092tØ\u001c]\u0003";
                     int var5 = "HU\u0084\u0084&ä\u0007ö;·Ä\u001a¥Aj\u001e\u000be\u0092tØ\u001c]\u0003".length();
                     int var2 = 0;

                     do {
                        var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                        var26 = var3++;
                        long var51 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        boolean var43 = true;
                        var6[var26] = var51;
                     } while(var2 < var5);

                     t = var6;
                     u = new Long[3];
                     m = new Vector();
                     return;
                  }

                  var11 = var12.charAt(var18);
                  break;
               default:
                  var15[var13++] = var50;
                  if ((var18 += var11) < var14) {
                     var11 = var12.charAt(var18);
                     continue label67;
                  }

                  var12 = "m%b<? l\rč²538Ỵi=2}1$c";
                  var14 = "m%b<? l\rč²538Ỵi=2}1$c".length();
                  var11 = 7;
                  var18 = -1;
            }

            var10000 = 78;
            ++var18;
            var10001 = var12.substring(var18, var18 + var11);
            var10002 = 0;
         }
      }
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 15220) & 32767;
      if (u[var3] == null) {
         u[var3] = new Long(t[var3] ^ var1);
      }

      return u[var3];
   }
}
