import java.util.Calendar;
import java.util.TimeZone;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class _f extends _j {
   final Vector u;
   private _j f;
   public kp x;
   public int b;
   public static q5 W;
   public static _f S;
   public static int o;
   private static int Z;
   public final li A;
   private boolean I;
   private static final String[] a;
   private static final long[] c;
   private static final Integer[] d;

   public static _f l() {
      if (S == null) {
         S = new _f();
      }

      return S;
   }

   public final void x(_j var1) {
      this.f = var1;
      _j.D = 0;
      l().b = l().u.size() - 1;
      this.k();
      w1.W().Z = this.b;
      l().y();
      this.I = this.I(this.b).I;
      this.g();
      w1.W().F(this.I(this.b).k, this.b);
      super.P();
   }

   private void k() {
      if (_l.l && vo.O == 0) {
         w1 var5 = w1.W();
         int var7 = vo.N - (o << 1);
         var5.e(this.I(this.b).k, var7, vo.T - vo.y - (o << 1), this.u.size());
      } else {
         w1 var1 = w1.W();
         int var2 = vo.N - (o << 1);
         int var3 = vo.m - vo.H - vo.y - 10;
         var1.e(this.I(this.b).k, var2, var3 + (_l.l && this.f != _u.G ? -20 : 0), this.u.size());
         var1 = w1.W();
         var2 = 10 + vo.H;
         var1.R = var2;
         Z = var2;
      }
   }

   public final void j(int var1, int var2) {
      switch (var1) {
         case 2:
            this.f.P();
            this.f = null;
            return;
         case 10:
            this.F(this.I(this.b));
            return;
         default:
      }
   }

   public final void K(int var1, int var2) {
      boolean var3 = _j.R();
      switch (var1) {
         case 1:
            sr.S().d(W.L());
            W.M("");
            return;
         case 2:
            this.f.P();
            this.f = null;
            return;
         case 3:
            if (W.L().equals("")) {
               return;
            } else {
               kp var6 = this.I(this.b);
               String var8;
               String var10000 = var8 = W.L();
               String[] var5 = a;
               if (var10000.indexOf(var5[1]) == -1) {
                  sa.r().o(var6.v, var8);
                  W.M("");
                  var6.Q("(" + W() + var5[0] + GameMidlet.a.H + var5[7] + var8);
                  return;
               } else {
                  var6.Q(GameMidlet.a.H + a[2] + var8);
                  var8 = var8 + " ";
                  int var4 = 0;

                  label37: {
                     while(var4 < var6.z.size()) {
                        var8 = var8 + (String)var6.z.elementAt(var4);
                        if (var3) {
                           break label37;
                        }

                        ++var4;
                        if (var3) {
                           break;
                        }
                     }

                     sa.r().a(var6.v, var8);
                  }

                  W.M("");
               }
            }
         case 6:
         case 7:
         case 8:
         case 9:
         default:
            return;
         case 4:
            this.f.P();
            this.f = null;
            return;
         case 5:
            Vector var7 = new Vector();
            if (this.I(this.b) != this.x) {
               var7.addElement(new li(cx.v, 10));
            }

            var7.addElement(new li(cx.dp, 2));
            __.G().b(var7, 0);
            return;
         case 10:
            this.F(this.I(this.b));
      }
   }

   public final void F() {
      if (vo.O == 0) {
         if (_l.l) {
            super.X = new li(cx.dp, 4);
         } else {
            super.X = new li(cx.Gi, 5);
         }
      } else if (this.I(this.b) == this.x) {
         super.X = new li(cx.dp, 4);
      } else {
         super.X = new li(cx.v, 10);
      }

      this.x = new kp(cx.BD, -1, (li)null, (li)null, false);
   }

   public _f() {
      label11: {
         super();
         boolean var10000 = _j.R();
         this.u = new Vector();
         boolean var1 = var10000;
         this.I = true;
         this.A = new li(cx.v, 10);
         if (vo.O == 0) {
            Z = b(31476, 3363047649480723288L);
            o = b(19419, 1172947426831301238L);
            if (!var1) {
               break label11;
            }
         }

         o = Z = _9.Y;
      }

      (W = new q5()).R = o + 5;
      this.g();
      W.F(true);
      W.z();
      this.F();
      kp var3 = this.x;
      var3.Q += 20;
      this.u.addElement(this.x);
      this.b = 0;
      this.y();
   }

   public final void g() {
      if (vo.GB == this) {
         this.k();
         this.I(this.b).s();
      }

      W.t = w1.W().R + w1.W().V - W.A - 6;
      W.D = vo.N - (w1.W().T << 1) - 10;
   }

   void y() {
      this.I(this.b).t = false;
      super.g = this.I(this.b).S;
      super.J = this.I(this.b).h;
      if (super.g != null) {
         W.M(this.I(this.b).d);
      }

      this.I = this.I(this.b).I;
      this.I(this.b).s();
      if (vo.GB == this) {
         w1.W().F(this.I(this.b).k, this.b);
      }

   }

   public final void x(int var1, String var2, String var3) {
      kp var4;
      if ((var4 = this.W(var1)) == null) {
         String[] var5 = a;
         li var10004 = var2.equals(var5[4]) ? null : new li(cx.J_, 3);
         var5 = a;
         li var10005 = var2.equals(var5[5]) ? null : W.c();
         var5 = a;
         var4 = new kp(var2, var1, var10004, var10005, !var2.equals(var5[5]));
         this.n(var4);
      } else {
         var4.t = true;
         if (vo.GB == this) {
            this.E();
         }
      }

      var4.P("(" + W() + a[3] + var2, var3);
   }

   public static String W() {
      Calendar var0 = Calendar.getInstance();
      TimeZone var1 = TimeZone.getTimeZone(a[6]);
      var0.setTimeZone(var1);
      return var0.get(11) + ":" + var0.get(12);
   }

   kp W(int var1) {
      for(int var2 = 0; var2 < this.u.size(); ++var2) {
         if (((kp)this.u.elementAt(var2)).v == var1) {
            return (kp)this.u.elementAt(var2);
         }
      }

      return null;
   }

   public final kp I(int var1) {
      return var1 < this.u.size() ? (kp)this.u.elementAt(var1) : null;
   }

   public final void y(Graphics var1) {
      this.f.v(var1);
      vo.U(var1);
      w1.W().F(var1);
      var1.translate(o, Z + w1.o + _9.M);
      this.I(this.b).Q(var1);
      if (this.I) {
         var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
         W.f(var1);
      }

      if (_l.l) {
         _l.R(var1, super.X, super.g, super.J);
      } else {
         super.y(var1);
      }
   }

   private void n(int var1) {
      this.I(this.b).d = W.L();
      this.b += var1;
      if (this.b < 0) {
         this.b = this.u.size() - 1;
      }

      if (this.b >= this.u.size()) {
         this.b = 0;
      }

      this.y();
      this.I(this.b).u();
      kp.O = kp.e;
   }

   public final void A(int var1) {
      if (var1 == -3) {
         this.n(-1);
      }

      if (var1 == -4) {
         this.n(1);
      }

      if (this.I) {
         int var2 = var1;
         if (e1.X == 1 && var1 == 432) {
            var2 = 119;
         }

         W.f(var2);
         if (e1.X > 0) {
            W.M(e1.i(W.L()));
         }
      }

      super.A(var1);
   }

   public final void l() {
      if (_l.l && vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }

      int var1;
      if (vo.r && (var1 = w1.W().A()) != 0) {
         this.n(var1);
         vo.r = false;
      }

      this.I(this.b).p();
   }

   public final void i() {
      if (this.I) {
         W.j();
      }

      if (this.f != null) {
         this.f.i();
      }

   }

   public final void F(kp var1) {
      this.u.removeElement(var1);
      if (this.b >= this.u.size()) {
         this.b = this.u.size() - 1;
      }

      w1.W().Z = this.b;
      w1.W().V(this.u.size());
      this.E();
      this.y();
   }

   public final void n(kp var1) {
      this.u.addElement(var1);
      if (vo.GB == this) {
         w1.W().V(this.u.size());
         this.E();
      }

   }

   private void E() {
      for(int var1 = 0; var1 < this.u.size(); ++var1) {
         if (this.I(var1).t) {
            w1.W().b(4, var1);
         } else {
            w1.W().b(0, var1);
         }
      }

   }

   static {
      String[] var13 = new String[8];
      int var11 = 0;
      String var10 = "z(\u0004;iaG\u0002i(\u0002z(\u00052loE-\u00052loE-";
      int var12 = "z(\u0004;iaG\u0002i(\u0002z(\u00052loE-\u00052loE-".length();
      char var9 = 2;
      int var16 = -1;

      label64:
      while(true) {
         byte var10000 = 66;
         ++var16;
         String var10001 = var10.substring(var16, var16 + var9);
         byte var10002 = -1;

         while(true) {
            label59: {
               char[] var34 = var10001.toCharArray();
               int var10004 = var34.length;
               int var14 = 0;
               byte var37 = var10000;
               var30 = var34;
               int var22 = var10004;
               char[] var48;
               int var10006;
               if (var10004 <= 1) {
                  var48 = var34;
                  var10004 = var10000;
                  var10006 = var14;
               } else {
                  var37 = var10000;
                  var22 = var10004;
                  if (var10004 <= var14) {
                     break label59;
                  }

                  var48 = var34;
                  var10004 = var10000;
                  var10006 = var14;
               }

               while(true) {
                  int var57 = var48[var10006];
                  switch (var14 % 7) {
                     case 0:
                        var57 = 17;
                        break;
                     case 1:
                        var57 = 74;
                        break;
                     case 2:
                        var57 = 64;
                        break;
                     case 3:
                        var57 = 110;
                        break;
                     case 4:
                        var57 = 1;
                        break;
                     case 5:
                        var57 = 107;
                        break;
                     default:
                        var57 = 84;
                  }

                  var48[var10006] = (char)(var57 ^ var10004 ^ var57);
                  ++var14;
                  if (var37 == 0) {
                     var10006 = var37;
                     var48 = var30;
                     var10004 = var37;
                  } else {
                     if (var22 <= var14) {
                        break;
                     }

                     var48 = var30;
                     var10004 = var37;
                     var10006 = var14;
                  }
               }
            }

            String var46 = new String(var30);
            switch (var10002) {
               case 0:
                  var13[var11++] = var46;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     long var0 = 691796613197439739L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u008d\u009c«pæ\u000fX\u0087LØì~dqi©";
                     int var5 = "\u008d\u009c«pæ\u000fX\u0087LØì~dqi©".length();
                     int var2 = 0;

                     do {
                        int var24 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var24, var2).getBytes("ISO-8859-1");
                        var24 = var3++;
                        long var47 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        boolean var39 = true;
                        var6[var24] = var47;
                     } while(var2 < var5);

                     c = var6;
                     d = new Integer[2];
                     return;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var46;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label64;
                  }

                  var10 = "\u001ascEdiq\u0004CbM\u0014lw5h\u0002a ";
                  var12 = "\u001ascEdiq\u0004CbM\u0014lw5h\u0002a ".length();
                  var9 = 16;
                  var16 = -1;
            }

            var10000 = 74;
            ++var16;
            var10001 = var10.substring(var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12717;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return d[var3];
   }
}
