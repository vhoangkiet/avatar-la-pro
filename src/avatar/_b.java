package avatar;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _b extends _j {
   private String x;
   private Vector O = new Vector();
   private Vector P = new Vector();
   private int b;
   private int q;
   private _j Q;
   public String W;
   public hm l;
   public String c;
   public hm u;
   private int[] s = new int[0];
   private int G;
   private int f;
   private int o;
   private int m;
   private int A;
   private int I;
   private boolean S;
   private int L;
   private static final long[] a;
   private static final Integer[] d;

   public static _b v(String var0) {
      _b var1;
      (var1 = new _b()).x = var0;
      var1.X = new li(cx.JS, 0);
      var1.J = new li(cx.dp, 1);
      return var1;
   }

   public final _b A(String var1) {
      this.O.addElement(new wi(var1));
      return this;
   }

   public final _b o(String var1, String var2, boolean var3, hm var4) {
      wk var5;
      (var5 = new wk(var1, var3)).F(var2);
      var5.G(var4);
      this.O.addElement(var5);
      return this;
   }

   public final _b v(String var1, String var2, boolean var3) {
      return this.o(var1, var2, var3, (hm)null);
   }

   public final _b r(String var1, String var2, String[] var3, int var4, hm var5) {
      w8 var6;
      (var6 = new w8(var1, var3, var4)).F(var2);
      var6.G(var5);
      this.O.addElement(var6);
      return this;
   }

   public final _b y(String var1, String var2, int var3, int var4, int var5, int var6, String var7, hm var8) {
      ws var9;
      (var9 = new ws(var1, var3, var4, var5, var6, var7)).F(var2);
      var9.G((hm)null);
      this.O.addElement(var9);
      return this;
   }

   public final _b f(String var1, String var2, int var3, int var4, int var5, int var6, String var7) {
      return this.y(var1, var2, var3, var4, var5, var6, var7, (hm)null);
   }

   public final _b Y(String var1, String var2, int var3, hm var4) {
      wq var5;
      wq var10000 = var5 = new wq(var1, String.valueOf(var3), false);
      var3 = 1;
      var10000.S = true;
      var5.F(var2);
      var5.G((hm)null);
      this.O.addElement(var5);
      return this;
   }

   public final _b e(String var1, String var2, String var3, boolean var4, hm var5) {
      wq var6;
      (var6 = new wq(var1, var3, var4)).F(var2);
      var6.G((hm)null);
      this.O.addElement(var6);
      return this;
   }

   public final _b o(String var1, String var2, String var3, boolean var4) {
      return this.e(var1, var2, var3, false, (hm)null);
   }

   public final _b i(String var1, hm var2) {
      wo var3 = new wo(var1, var2);
      this.O.addElement(var3);
      return this;
   }

   public final _b m(String var1, String var2) {
      String var10001 = var1;
      boolean var4 = true;
      String var3 = var2;
      var2 = var10001;
      this.P.addElement(new qj(var2, var3, true));
      return this;
   }

   private void T() {
      for(int var1 = 0; var1 < this.P.size(); ++var1) {
         qj var2 = (qj)this.P.elementAt(var1);
         wg var3 = this.C(var2.m);
         wg var4 = this.C(var2.q);
         if (var3 != null && var4 instanceof wk) {
            wk var5;
            var3.s((var5 = (wk)var4).v == var2.j);
         }
      }

   }

   public final wg C(String var1) {
      if (var1 == null) {
         return null;
      } else {
         for(int var2 = 0; var2 < this.O.size(); ++var2) {
            wg var3 = (wg)this.O.elementAt(var2);
            if (var1.equals(var3.y())) {
               return var3;
            }
         }

         return null;
      }
   }

   public final boolean c(String var1, boolean var2) {
      wg var3;
      wk var4;
      return (var3 = this.C(var1)) instanceof wk ? (var4 = (wk)var3).v : var2;
   }

   public final int p(String var1, int var2) {
      wg var5;
      if ((var5 = this.C(var1)) instanceof ws) {
         ws var8;
         return (var8 = (ws)var5).G;
      } else if (var5 instanceof w8) {
         w8 var7;
         return (var7 = (w8)var5).i;
      } else {
         wq var3;
         if (var5 instanceof wq && (var3 = (wq)var5).S) {
            try {
               wq var6;
               return Integer.parseInt((var6 = (wq)var5).P.L().trim());
            } catch (Exception var4) {
               return var2;
            }
         } else {
            return var2;
         }
      }
   }

   public final String p(String var1) {
      wg var2;
      wq var3;
      return (var2 = this.C(var1)) instanceof wq ? (var3 = (wq)var2).P.L() : "";
   }

   public final void y() {
      this.Q = vo.GB;
      _b var1 = this;
      String var2;
      if (this.W != null && (var2 = qm.P(this.W)) != null) {
         try {
            t6 var6 = new t6(var2);
            int var3 = 0;

            try {
               while(var3 < var1.O.size()) {
                  ((wg)var1.O.elementAt(var3)).j(var6);
                  ++var3;
               }
            } catch (Exception var4) {
               throw a(var4);
            }
         } catch (Exception var5) {
            var5.printStackTrace();
         }
      }

      this.T();
      this.Z();
      this.q = 0;
      this.I();
      this.U();
      super.P();
   }

    public final void K(int n2, int n3) {
        block25: {
            block24: {
                block22: {
                    _b _b2;
                    block23: {
                        if (n2 == 0) {
                            _b _b3 = this;
                            if (_b3.W != null) {
                                Object object;
                                try {
                                    object = new t6();
                                    try {
                                        for (int i2 = 0; i2 < _b3.O.size(); ++i2) {
                                            ((wg)_b3.O.elementAt(i2)).w((t6)object);
                                        }
                                    }
                                    catch (Exception exception) {
                                        throw _b.a(exception);
                                    }
                                    qm.N(_b3.W, ((t6)object).toString());
                                }
                                catch (Exception exception) {
                                    object = exception;
                                    exception.printStackTrace();
                                }
                                for (int i3 = 0; i3 < _b3.O.size(); ++i3) {
                                    wg wg2 = (wg)_b3.O.elementAt(i3);
                                    try {
                                        if (!(wg2 instanceof wq)) continue;
                                        wg2.F();
                                        continue;
                                    }
                                    catch (Exception exception) {
                                        throw _b.a(exception);
                                    }
                                }
                            }
                            try {
                                if (this.l != null) {
                                    this.l.l();
                                }
                            }
                            catch (Exception exception) {
                                throw _b.a(exception);
                            }
                            try {
                                if (this.c != null) {
                                    vo.I(this.c);
                                }
                            }
                            catch (Exception exception) {
                                throw _b.a(exception);
                            }
                        }
                        _b2 = this;
                        try {
                            try {
                                if (_b2.Q == null) break block22;
                                if (!(_b2.Q instanceof _z)) break block23;
                            }
                            catch (Exception exception) {
                                throw _b.a(exception);
                            }
                            ((_z)_b2.Q).c_void();
                            break block24;
                        }
                        catch (Exception exception) {
                            throw _b.a(exception);
                        }
                    }
                    _b2.Q.P();
                    break block24;
                }
                d9.d9_P().P();
            }
            try {
                if (n2 != 0 || this.u == null) break block25;
            }
            catch (Exception exception) {
                throw _b.a(exception);
            }
            hm hm2 = this.u;
            this.u = null;
            hm2.l();
        }
    }

   private wg Z() {
      return this.b >= 0 && this.b < this.O.size() ? (wg)this.O.elementAt(this.b) : null;
   }

   private void Z_void() {
      for(int var1 = 0; var1 < this.O.size(); ++var1) {
         wg var2;
         if ((var2 = (wg)this.O.elementAt(var1)).N() && var2.e()) {
            this.b = var1;
            return;
         }
      }

      this.b = 0;
   }

   private void G(int var1) {
      int var2;
      if ((var2 = this.O.size()) > 0) {
         for(int var3 = 0; var3 < var2; ++var3) {
            this.b += var1;
            if (this.b < 0) {
               this.b = var2 - 1;
            }

            if (this.b >= var2) {
               this.b = 0;
            }

            wg var4;
            if ((var4 = (wg)this.O.elementAt(this.b)).N() && var4.e()) {
               this.U();
               return;
            }
         }

      }
   }

   private void U() {
      wg var1 = this.Z();

      for(int var2 = 0; var2 < this.O.size(); ++var2) {
         wg var3;
         if ((var3 = (wg)this.O.elementAt(var2)) instanceof wq) {
            wq var10000 = (wq)var3;
            boolean var4 = var3 == var1 && var3.N();
            var10000.P.F(var4);
         }
      }

   }

   public final void l() {
      boolean var1 = vo.g(5);
      super.l();
      if (vo.g(2)) {
         this.G(-1);
      } else if (vo.g(8)) {
         this.G(1);
      }

      wg var2;
      if ((var2 = this.Z()) != null) {
         if (var2 instanceof wq) {
            if (var1 && this.g == null) {
               ((wq)var2).q();
            }
         } else if (vo.g(4)) {
            var2.k();
         } else if (vo.g(6)) {
            var2.L();
         } else if (var1 && this.g == null) {
            var2.U();
         }

         if (!(var2 instanceof wq)) {
            if (vo.g(1)) {
               this.V(-this.C());
            } else if (vo.g(3)) {
               this.V(this.C());
            }
         }
      }

      if (!vo.S(this.f, this.o, this.m, this.A)) {
         this.S = false;
      } else {
         if (vo.W) {
            if (!this.S) {
               this.S = true;
               this.L = vo.D;
            } else {
               int var7 = vo.D - this.L;
               this.L = vo.D;
               if (var7 < -2 || var7 > 2) {
                  vo.r = false;
               }

               this.V(-var7);
            }
         }

         if (vo.G8) {
            this.S = false;
         }
      }

      if (vo.r) {
         _b var6 = this;
         if (vo.S(this.f, this.o, this.m, this.A)) {
            vo.r = false;
            int var8 = vo.D - this.o + this.q;

            for(int var3 = 0; var3 < var6.O.size(); ++var3) {
               wg var4;
               if ((var4 = (wg)var6.O.elementAt(var3)).N()) {
                  int var5 = var6.s[var3];
                  if (var8 >= var5 && var8 < var5 + var4.j()) {
                     if (var4.e()) {
                        if (var6.b != var3) {
                           var6.b = var3;
                           var6.U();
                        } else {
                           if (!(var4 instanceof wq)) {
                              var4.o();
                              return;
                           }

                           ((wq)var4).q();
                        }
                     }
                     break;
                  }
               }
            }
         }
      }

   }

   public final void A(int var1) {
      for(int var2 = 0; var2 < this.O.size(); ++var2) {
         wg var3;
         if ((var3 = (wg)this.O.elementAt(var2)) instanceof wq && ((wq)var3).N() && ((wq)var3).P.m()) {
            ((wq)var3).P.f(var1);
         }
      }

      super.A(var1);
   }

   public final void i() {
      if (this.Q != null) {
         this.Q.i();
      }

      for(int var1 = 0; var1 < this.O.size(); ++var1) {
         wg var2;
         if ((var2 = (wg)this.O.elementAt(var1)) instanceof wq && var2.N()) {
            wq var3;
            (var3 = (wq)var2).P.j();
         }
      }

   }

   private int C() {
      int var1;
      return (var1 = this.A * 3 / 4) > 0 ? var1 : this.A;
   }

   private int S() {
      int var1;
      return (var1 = this.G - this.A) < 0 ? 0 : var1;
   }

   private void V(int var1) {
      if (var1 != 0) {
         this.q += var1;
         this.W();
      }
   }

   private void W() {
      int var1 = this.S();
      if (this.q < 0) {
         this.q = 0;
      }

      if (this.q > var1) {
         this.q = var1;
      }

   }

   private static int F_int() {
      int var0;
      if ((var0 = 3 * _9.j) < 2) {
         var0 = 2;
      }

      return var0;
   }

   private void I() {
      boolean var1 = _j.R();
      this.T();
      wg var2;
      if ((var2 = this.Z()) == null || !var2.N() || !var2.e()) {
         this.Z();
      }

      int var13 = this.O.size();
      this.s = new int[var13];
      int var9;
      int var3 = (var9 = 2 * _9.j) < 2 ? 2 : var9;
      int var4 = 0;
      int var5 = 0;

      _b var32;
      label176:
      while(true) {
         if (var5 < var13) {
            Object var10000 = this.O.elementAt(var5);

            boolean var33;
            label171: {
               label170:
               while(true) {
                  wg var6 = (wg)var10000;
                  var32 = this;
                  if (var1) {
                     break label176;
                  }

                  this.s[var5] = var4;
                  if (!var6.N()) {
                     break label171;
                  }

                  var4 += var6.j();
                  _b var27 = this;
                  int var11 = var5 + 1;

                  while(var11 < var27.O.size()) {
                     var10000 = var27.O;
                     if (var1) {
                        continue label170;
                     }

                     if (((wg)((Vector)var10000).elementAt(var11)).N()) {
                        var33 = true;
                        break label170;
                     }

                     ++var11;
                     if (var1) {
                        break;
                     }
                  }

                  var33 = false;
                  break;
               }

               if (var33) {
                  var4 += var3;
               }
            }

            ++var5;
            if (!var1) {
               continue;
            }
         }

         var32 = this;
         break;
      }

      var32.G = var4;
      var5 = 8 * _9.j;
      if (vo.N > 300 * _9.j) {
         var5 = 20 * _9.j;
      }

      int var24 = 400 * _9.j;
      if ((var3 = 176 * _9.j) > vo.N - 8) {
         var3 = vo.N - 8;
      }

      if (var3 < 20) {
         var3 = 20;
      }

      if ((var4 = vo.N - (var5 << 1)) > var24) {
         var4 = var24;
      }

      if (var4 < var3) {
         var4 = var3;
      }

      if (var4 > vo.N - 4) {
         var4 = vo.N - 4;
      }

      var3 = w1.o;
      var5 = _9.M;
      if ((var24 = vo.T - vo.y - 8) < 40) {
         var24 = 40;
      }

      int var7 = var5 + 6 * _9.j;
      int var8;
      if ((var8 = var3 + var5 + this.G + var7) > var24) {
         var7 = var5;
         if (var5 < 4) {
            var7 = 4;
         }

         if ((var8 = var3 + var5 + this.G + var7) > var24) {
            var8 = var24;
         }
      }

      int var34 = var3 + var5;
      _b var28 = this;
      int var10 = 0;
      int var30 = 0;

      int var10001 = 0;
      while(true) {
         if (var30 < var28.O.size()) {
            wg var12;
            boolean var35 = (var12 = (wg)var28.O.elementAt(var30)).N();
            if (var1) {
               break;
            }

            int var31;
            if (var35 && (var31 = var12.j()) > var10) {
               var10 = var31;
            }

            ++var30;
            if (!var1) {
               continue;
            }
         }

         var34 += var10;
         var10001 = var7;
         break;
      }

      int var29 = var34 + var10001;
      if (var8 < var29) {
         var8 = var29;
      }

      if (var8 > var24) {
         var8 = var24;
      }

      w1.W().e(this.x, var4, var8, 1);
      w1 var19;
      if ((var19 = w1.W()).T < 4) {
         var19.T = b(28125, 4978250115836183613L);
      }

      if (var19.R < 4) {
         var19.R = b(7616, 3897862953078780963L);
      }

      if (var19.T + var19.e > vo.N - 4) {
         var19.T = vo.N - 4 - var19.e;
      }

      var24 = vo.T - vo.y - 4;
      if (var19.R + var19.V > var24) {
         var19.R = var24 - var19.V;
      }

      if (var19.R < 4) {
         var19.R = b(7616, 3897862953078780963L);
      }

      this.f = w1.W().T + 6 * _9.j;
      this.m = w1.W().e - 12 * _9.j;
      if (this.m < 20) {
         this.m = b(22896, 589013799369191574L);
      }

      this.o = w1.W().R + var3 + var5;
      this.A = var19.V - var3 - var5 - var7;
      if (this.A < 0) {
         this.A = 0;
      }

      this.W();
      this.I = 0;
      if (this.S() > 0 && this.A > 0) {
         this.I = F_int() + 2;
         if (this.I >= this.m) {
            this.I = 0;
         }
      }

      wg var17;
      if ((var17 = this.Z()) != null && var13 > 0) {
         if ((var13 = this.s[this.b]) < this.q) {
            int var20 = var13;
            if (this.b > 0) {
               var5 = this.s[this.b - 1];
               if (var13 + var17.j() - var5 <= this.A) {
                  var20 = var5;
               }
            }

            this.q = var20;
            return;
         }

         if (var13 + var17.j() > this.q + this.A) {
            this.q = var13 + var17.j() - this.A;
         }
      }

   }

   public final void y(Graphics var1) {
      if (ts.G(this.Q)) {
         var1.setClip(0, 0, vo.N, vo.m);
         var1.setColor(b(7728, 187116282131642321L));
         var1.fillRect(0, 0, vo.N, vo.m);
      }

      if (this.Q != null) {
         this.Q.v(var1);
      }

      this.I();
      w1.W().F(var1);
      var1.setClip(this.f, this.o, this.m, this.A);
      int var2;
      if ((var2 = this.m - this.I) < 20) {
         var2 = this.m;
      }

      for(int var3 = 0; var3 < this.O.size(); ++var3) {
         wg var4;
         int var5;
         if ((var4 = (wg)this.O.elementAt(var3)).N() && (var5 = this.o + this.s[var3] - this.q) + var4.j() >= this.o && var5 <= this.o + this.A) {
            if (var3 == this.b && var4.e()) {
               var1.setColor(b(9356, 2857813032658128233L));
               var1.fillRect(this.f, var5, var2, var4.j());
            }

            var4.t(var1, this.f, var5, var2, var3 == this.b);
            var1.setClip(this.f, this.o, this.m, this.A);
         }
      }

      int var8;
      if ((var8 = this.S()) > 0 && this.A > 0) {
         int var9 = F_int();
         int var10 = this.f + this.m - var9;
         var1.setColor(b(13727, 3040158384829783160L));
         var1.fillRect(var10, this.o, var9, this.A);
         if ((var2 = this.A * this.A / this.G) < 8) {
            var2 = 8;
         }

         if (var2 > this.A) {
            var2 = this.A;
         }

         int var6 = this.o;
         if (this.A > var2) {
            var6 += (this.A - var2) * this.q / var8;
         }

         var1.setColor(b(8328, 5416726750258907500L));
         var1.fillRect(var10, var6, var9, var2);
      }

      var1.setClip(0, 0, vo.N + 20, vo.m);
      super.y(var1);
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      int var33 = 0;

      long var0 = 9120245619188814097L;
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = ".kf\u0019\u001a5¹ÿxVH\u0010\u000e\u00ad½ú·¶â\u001c@°Â,ÔÆyïË;á\u0093T\u0017\u0091!¤==ä";
      int var5 = ".kf\u0019\u001a5¹ÿxVH\u0010\u000e\u00ad½ú·¶â\u001c@°Â,ÔÆyïË;á\u0093T\u0017\u0091!¤==ä".length();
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
                     a = var6;
                     d = new Integer[7];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "¹Ò\u0089@qyU(rÒæÇñe¥6";
                  var5 = "¹Ò\u0089@qyU(rÒæÇñe¥6".length();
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

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27109;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return d[var3];
   }
}
