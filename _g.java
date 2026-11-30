import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _g extends _j {
   public static _g x;
   public static byte P;
   public static t f;
   private static Image t;
   private static Image d;
   private static Image S;
   private static Image r;
   private int Q;
   Vector Z;
   private int I;
   private int l;
   public byte q;
   private short A;
   private final li W;
   public static Image m;
   int o;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;

   public static _g c() {
      return x == null ? (x = new _g()) : x;
   }

   public final void P() {
      _l.G();
      _j.V();
      super.K = 0;
      vo.GU.i(P);
      if (t == null) {
         try {
            StringBuffer var10000 = (new StringBuffer()).append(cx.s());
            String[] var2 = a;
            t = Image.createImage(var10000.append(var2[4]).toString());
            d = Image.createImage(cx.s() + var2[1]);
            S = Image.createImage(cx.s() + var2[3]);
            r = Image.createImage(cx.s() + var2[5]);
         } catch (IOException var3) {
            var3.printStackTrace();
         }
      }

      vo.GL = 1;
      super.B = true;
      GameMidlet.a.Z = false;
      super.P();
   }

   public _g() {
      boolean var1;
      label35: {
         super();
         boolean var10000 = _j.c();
         this.W = new li(cx.dZ, 1);
         super.J = new li(cx.dp, 2);
         var1 = var10000;
         if (vo.O != 0) {
            super.g = new li(cx.G6, 5);
            if (var1) {
               break label35;
            }
         }

         super.g = this.W;
      }

      label30: {
         super.X = new li(cx.Gi, 6);
         this.A = (short)(110 * _9.j);
         if (vo.O == 1) {
            this.A = (short)b(1175, 1856106519897491810L);
            if (var1) {
               break label30;
            }
         }

         if (vo.O == 0) {
            this.A = (short)(vo.N / 4);
            if (this.A < 70) {
               this.A = (short)(vo.N / 3);
            }

            if (vo.N < 180) {
               this.A = (short)(vo.N / 2);
            }
         }
      }

      this.Q = vo.N / this.A + 1;
      if (this.Q * this.A > vo.N - this.A / 2) {
         --this.Q;
      }

      this.I = this.A / 2;
      this.l = this.A / 2;
      this.l += 10;
      if (vo.N > this.Q * this.A) {
         this.I = (vo.N - this.Q * this.A) / 2 + this.A / 2;
      }

   }

   public final void h() {
      vo.e();
      G();
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 1:
            m var4 = (m)this.Z.elementAt(super.K);
            if (d9.x && var4.k > GameMidlet.a.kQ[3]) {
               c().w();
               return;
            } else {
               if (!var4.L) {
                  sx.D().J(this.q, var4.h, "");
                  vo.e();
                  return;
               }

               vo.J.c(cx.G9, new ef(this), 2);
               return;
            }
         case 2:
            G();
            return;
         case 3:
            this.j(1, -1);
            return;
         case 4:
            this.k();
            return;
         case 5:
            vo.e();
            sx.D().Y();
            return;
         case 6:
            Vector var3;
            (var3 = new Vector()).addElement(new li(cx.G6, 5));
            var3.addElement(new li(a[2], 6));
            var3.addElement(d9.P().TV);
            var3.addElement(new li(cx.GN, 7));
            __.G().b(var3, 0);
         default:
      }
   }

   public final void j(int var1, int var2) {
      switch (var1) {
         case 1:
            vo.a(cx.p);
            sx.D().A(this.q);
            return;
         case 3:
            vo.e();
            sa.r().G(GameMidlet.a.Y);
            return;
         case 4:
            G();
            return;
         case 5:
            vo.e();
            sx.D().Y();
            return;
         case 6:
            this.k();
            return;
         case 7:
            vo.e();
            sa.r().G(GameMidlet.a.Y);
         case 2:
         default:
      }
   }

   private void k() {
      vo.J.c(cx.dS, new qd(this), 3);
   }

   protected final void r() {
      vo.J.c(cx.b, new e9(this), 0);
   }

   public final void w() {
      vo.U(a[6], new d6());
   }

   private static void G() {
      vo.G0.k = false;
      sx.D().L();
      vo.e();
   }

   public final void y(Graphics var1) {
      vo.U(var1);
      _i.b(var1, a[0] + _i.t + " " + this.q);
      this.F(var1);
      _l.R(var1, super.X, super.g, super.J);
      vo.k(var1);
   }

   private void F(Graphics var1) {
      var1.translate(this.I, this.l);
      boolean var10000 = _j.R();
      var1.translate(0, -uc.I);
      boolean var2 = var10000;
      int var3;
      if ((var3 = uc.I / this.A * this.Q - this.Q) < 0) {
         var3 = 0;
      }

      int var4;
      if ((var4 = var3 + vo.m / this.A * this.Q + (this.Q << 1) + this.Q) > this.Z.size()) {
         var4 = this.Z.size();
      }

      var3 = var3;

      while(var3 < var4) {
         int var5 = var3 % this.Q * this.A;
         int var6 = var3 / this.Q * this.A;
         m var7 = (m)this.Z.elementAt(var3);
         if ((!vo.K || !super.B) && var3 == super.K) {
            var1.drawImage(m, var5, var6, 3);
         }

         f.H(var7.W, var5, var6, 0, 3, var1);
         var1.drawImage(t, var5 - this.A / 4, var6 - 30 * _9.j, 3);
         vo.p.R(var1, "" + var7.h, var5 - this.A / 4, var6 - 30 * _9.j - _9.N / 2, 2);
         if (var7.k > 0) {
            vo.p.R(var1, var7.J, var5, var6 - 30 * _9.j - _9.N / 2, 2);
         }

         if (P == 1 && var7.Y < 4) {
            var1.drawImage(d, var5 + this.A / 4, var6 - 30 * _9.j, 3);
            vo.Ga.R(var1, "" + var7.Y, var5 + this.A / 4, var6 - 30 * _9.j - _9.N / 2, 2);
         }

         if (var7.y) {
            var1.drawImage(d, var5 - this.A / 4, var6 + this.A / 3, 3);
            var1.drawImage(S, var5 - this.A / 4, var6 + this.A / 3, 3);
         }

         if (var7.L) {
            var1.drawImage(d, var5 + this.A / 4, var6 + this.A / 3, 3);
            var1.drawImage(r, var5 + this.A / 4, var6 + this.A / 3, 3);
         }

         ++var3;
         if (var2) {
            break;
         }
      }

   }

   public final void l() {
      if (_l.l && vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }
   }

   public final void K(Vector var1) {
      this.Z = var1;
   }

   public final void Q() {
      int var1 = this.Z.size() / this.Q;
      if (this.Z.size() % this.Q != 0) {
         ++var1;
      }

      this.l = 100 * _9.j;
      if (vo.N < 200) {
         this.l = b(2867, 7053394639419950791L);
      }

      vo.G0.C(this.I - this.A / 2, this.l - this.A / 2, this.A, this.A, this.Q * this.A, var1 * this.A + 10, this.Q * this.A, vo.m - (this.l - this.A / 2) - 4, this.Z.size());
   }

   public final void Z(int var1, boolean var2) {
      if (var2 && super.K == var1 && this.W != null) {
         this.W.r();
      }

      if (var1 >= 0 && var1 < this.Z.size()) {
         super.Z(var1, var2);
      }

   }

   public final void i() {
   }

   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "&XÕae\u0018\u0013Y_I kUZ8EJ_nYD\u0013B\t`l\u0007ŦẏI/`ØS\u000eY_I kUZ&\\Fv,WS\u0014Y_I kUZ\u001dXRaeKR\u0014QI!mV";
      int var12 = "&XÕae\u0018\u0013Y_I kUZ8EJ_nYD\u0013B\t`l\u0007ŦẏI/`ØS\u000eY_I kUZ&\\Fv,WS\u0014Y_I kUZ\u001dXRaeKR\u0014QI!mV".length();
      char var9 = 6;
      int var16 = -1;

      label64:
      while(true) {
         byte var10000 = 117;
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
                        var57 = 3;
                        break;
                     case 1:
                        var57 = 69;
                        break;
                     case 2:
                        var57 = 82;
                        break;
                     case 3:
                        var57 = 122;
                        break;
                     case 4:
                        var57 = 119;
                        break;
                     case 5:
                        var57 = 77;
                        break;
                     default:
                        var57 = 72;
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
                     long var0 = 8775348750360254335L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u000f²Ñ`\u0002!Q\u008a\u0004<\u0093>b¢ÞB";
                     int var5 = "\u000f²Ñ`\u0002!Q\u008a\u0004<\u0093>b¢ÞB".length();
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

                     b = var6;
                     c = new Integer[2];
                     P = 1;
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

                  var10 = "km{\u0012Ygh\bmvV\u001eeaQ\fkỒS\u0010~Ắ-\"wẜ^*d,ö{Z\u0010ěỨdZýSW*Ğẇ\"aUQg/#kt\u001d]êada}ƜY&/&ả{\u001dSù/)wỄS\u0010dẮ4\"aUÚg/\u001cê{Z\u0010ag°lr\u0002";
                  var12 = "km{\u0012Ygh\bmvV\u001eeaQ\fkỒS\u0010~Ắ-\"wẜ^*d,ö{Z\u0010ěỨdZýSW*Ğẇ\"aUQg/#kt\u001d]êada}ƜY&/&ả{\u001dSù/)wỄS\u0010dẮ4\"aUÚg/\u001cê{Z\u0010ag°lr\u0002".length();
                  var9 = 14;
                  var16 = -1;
            }

            var10000 = 71;
            ++var16;
            var10001 = var10.substring(var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19956;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }
}
