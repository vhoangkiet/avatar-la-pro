import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _l extends _j {
   public static _l s;
   private final li gO;
   private int A = 0;
   private int f;
   private int u;
   private int I;
   private int gu;
   private int W;
   private int gI;
   private static t d;
   private static int P;
   private static int gM;
   private static int q;
   private static int G;
   private static int w;
   public static boolean l;
   private static boolean o;
   private static Image gx;
   public static int Z;
   private int e = 0;
   private int b;
   private int S;
   private int L;
   private int t;
   private int a;
   private int gm;
   private boolean O = false;
   private int m;
   private int x = 0;
   private int Q = b(1832, 1063743627504561374L);
   private int r = 1;
   private static final String[] c;
   private static final long[] cb;
   private static final Integer[] db;

   public static void z() {
      d = null;
      gx = null;
      _8.c = null;
   }

   public static _l X() {
      if (s == null) {
         s = new _l();
      }

      return s;
   }

   public final void P() {
      super.K = b(12873, 1160260130869385658L);
      vo.j = null;
      vo.p();
      if (d == null) {
         String[] var2 = c;
         cs.F(var2[1]);
         t.j(var2[0], 13 * _9.j, 11 * _9.j);
         cs.V();

         try {
            int var1 = 70 * _9.j;
            if (vo.O == 0) {
               var1 = 40;
            }

            try {
               d = new t(Image.createImage(cx.s() + c[5]), var1, var1);
               gx = Image.createImage(cx.s() + c[2]);
               if (_8.c == null) {
                  _8.c = Image.createImage(cx.s() + c[3]);
               }
            } catch (IOException var5) {
               throw a(var5);
            }
         } catch (IOException var6) {
            var6.printStackTrace();
         }
      }

      try {
         super.P();
         this.u = vo.m / 2 - _9.U;
         this.W = b(29974, 8141474313797852900L);
         this.gI = 70 * _9.j;
         if (vo.O == 0) {
            this.gI = b(9104, 6334014989841041504L);
         }
      } catch (IOException var4) {
         throw a(var4);
      }

      try {
         this.I = vo.N / this.W;
         if (this.I > 100 * _9.j) {
            this.I = 100 * _9.j;
         }
      } catch (IOException var8) {
         throw a(var8);
      }

      try {
         this.gu = d.R + _9.U + 5 * _9.j;
         this.f = (vo.N - this.W * this.I) / 2 + this.I / 2;
         if ((w = this.W * this.I - vo.N) < 0) {
            w = 0;
         }
      } catch (IOException var3) {
         throw a(var3);
      }

      try {
         x();
         if (vo.GL == 0) {
            vo.GL = 1;
         }
      } catch (IOException var7) {
         throw a(var7);
      }

      o = true;
      l = true;
   }

   private static void x() {
      vo.y = _j.i;
      if (vo.O == 0) {
         vo.y = _9.C + 5;
      }

      vo.m = vo.n.getHeight() - vo.y;

      for(int var0 = 0; var0 < 3; ++var0) {
         vo.l[var0].X = vo.T - vo.y;
      }

   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            switch (this.A) {
               case 0:
               case 1:
               case 2:
               case 3:
                  var1 = this.A;
                  vo.e();
                  sa.r().D(3);
                  d9.Tx = (byte)var1;
                  return;
               case 4:
                  da.O().M();
               default:
                  return;
            }
         case 1:
            Z = 1;
            vo.G0.k = false;
            sa var3;
            (var3 = sa.r()).W((byte)-96);
            var3.U();
            vo.e();
            return;
         case 2:
            sa.r().C(1);
            vo.e();
            return;
         case 3:
            this.b();
         default:
      }
   }

   public _l() {
      this.gO = new li(cx.dZ, 0);
      super.J = new li(cx.JR, 1);
      super.X = new li(c[4], 2);
      if (vo.O == 0) {
         super.g = new li(cx.dZ, 3);
      }

   }

   public final void h() {
      this.K(1, -1);
   }

   private void b() {
      o = true;
      this.gO.r();
   }

   public final void i() {
      if (this.L > 0) {
         --this.L;
         if (this.L == 0 && vo.GB != _z.ah) {
            this.b();
         }
      }

      if (this.b != 0) {
         if (gM < 0 || gM > w) {
            if (this.b > 500) {
               this.b = b(12372, 2802110781024738213L);
            } else if (this.b < -500) {
               this.b = b(10671, 5466532978864915035L);
            }

            this.b -= this.b / 5;
            if (tn.h(this.b / 10) <= 10) {
               this.b = 0;
            }
         }

         P = gM += this.b / 15;
         this.b -= this.b / 20;
      } else if (gM < 0) {
         P = 0;
      } else if (gM > w) {
         P = w;
      }

      if (gM != P) {
         G = P - gM << 2;
         q += G;
         gM += q >> 4;
         q &= 15;
      }

      if (this.x >= 0) {
         this.Q += this.r * this.x;
         int var10001 = this.x;
         int var10002 = this.r;
         this.getClass();
         this.x = var10001 + (var10002 << 1);
         if (this.x <= 0) {
            this.r = -this.r;
         }

         if (this.Q > 0) {
            this.r = -this.r;
            var10001 = this.x;
            this.getClass();
            this.x = var10001 - 4;
         }
      }

   }

   public final void l() {
      boolean var1;
      label148: {
         var1 = _j.c();
         ++this.t;
         if (vo.g(4)) {
            if (this.A % this.W <= 0) {
               break label148;
            }

            --this.A;
            if (var1) {
               break label148;
            }
         }

         if (vo.g(6)) {
            if (this.A >= d.b - 1 || this.A % this.W >= this.W - 1) {
               break label148;
            }

            ++this.A;
            if (var1) {
               break label148;
            }
         }

         if (vo.g(2)) {
            if (this.A / this.W <= 0) {
               break label148;
            }

            this.A -= this.W;
            if (var1) {
               break label148;
            }
         }

         if (vo.g(8) && this.A / this.W < d.b / this.W && this.A + this.W < d.b) {
            this.A += this.W;
         }
      }

      label159: {
         int var2;
         int var10000;
         int var10001;
         label151: {
            if (vo.r) {
               var2 = 0;

               while(var2 < cx.BP.length) {
                  var10000 = this.f;
                  var10001 = var2;
                  if (!var1) {
                     break label151;
                  }

                  if (vo.g(var10000 + var2 % this.W * this.I - this.gI / 2, this.u + var2 / this.W * this.gu - this.gI / 2, this.gI, this.gI + _9.U + 10)) {
                     this.m = vo.Gj;
                     this.a = this.t;
                     this.e = gM;
                     this.b = 0;
                     vo.r = false;
                     this.O = true;
                     if (var1) {
                        break;
                     }
                  }

                  ++var2;
                  if (!var1) {
                     break;
                  }
               }
            }

            if (!this.O) {
               break label159;
            }

            var2 = this.t - this.a;
            var10000 = this.m;
            var10001 = vo.u;
         }

         int var3 = var10000 - var10001;
         this.m = vo.u;
         if (vo.W) {
            label161: {
               if (this.t % 2 == 0) {
                  this.S = vo.u;
                  this.gm = this.t;
               }

               label103: {
                  this.b = 0;
                  if (P > 0 && P < w) {
                     P = this.e + var3;
                     this.e = P;
                     if (var1) {
                        break label103;
                     }
                  }

                  P = this.e + vo.u() / 2;
               }

               gM = P;
               if (var2 < 20) {
                  var3 = (P + vo.u - (this.f - this.I / 2)) / this.I;
                  int var4 = (vo.D - (this.u - this.I / 2)) / this.gu;
                  this.A = var4 * this.W + var3;
                  if (this.A < 0) {
                     this.A = 0;
                  }

                  if (this.A >= cx.BP.length) {
                     this.A = cx.BP.length - 1;
                  }
               }

               if (tn.h(vo.Z()) >= 10 * _9.j || tn.h(vo.u()) >= 10 * _9.j) {
                  o = true;
                  if (var1) {
                     break label161;
                  }
               }

               if (var2 > 3 && var2 < 8) {
                  o = false;
               }
            }
         }

         if (vo.G8) {
            var3 = this.S - vo.u;
            int var7 = this.t - this.gm;
            if (tn.h(var3) > 40 && var7 < 20 && P > 0 && P < w) {
               this.b = var3 / var7 * 10;
            }

            this.gm = -1;
            if (tn.h(vo.Z()) < 10 * _9.j && tn.h(vo.u()) < 10 * _9.j) {
               label158: {
                  if (var2 <= 4) {
                     this.L = b(7274, 752077938360170397L);
                     o = false;
                     if (var1) {
                        break label158;
                     }
                  }

                  if (!o) {
                     this.b();
                  }
               }
            }

            this.O = false;
            vo.G8 = false;
         }
      }

      if (vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }
   }

   public final void v(Graphics var1) {
      vo.GU.y(var1);
      if (vo.b != 2) {
         vo.GU.s(var1, vo.f, (this.u - d.R / 2) / 2);
      }

      var1.translate(this.f, this.u);
      var1.translate(-gM, 0);

      for(int var2 = 0; var2 < cx.BP.length; ++var2) {
         d.H(var2, var2 % this.W * this.I, var2 / this.W * this.gu, 0, 3, var1);
         vo.a.R(var1, cx.BP[var2], var2 % this.W * this.I, var2 / this.W * this.gu + d.R / 2 + 5, 2);
         if (this.A == var2 && (!vo.K || !o)) {
            var1.drawImage(gx, var2 % this.W * this.I, var2 / this.W * this.gu, 3);
         }
      }

   }

   public final void y(Graphics var1) {
      vo.U(var1);
      this.v(var1);
      R(var1, super.X, super.g, super.J);
      vo.U(var1);
      vo.k(var1);
   }

   public static void R(Graphics var0, li var1, li var2, li var3) {
      vo.U(var0);
      vo.GU.F(var0);
      if (vo.j == null && (vo.Gs == null || vo.Gs == da.d)) {
         vo.GU.L(var0, var1, var2, var3);
      }

   }

   public static void G() {
      if (l && _v.P) {
         _v.P = false;
         _v.i().O[4] = 0;
         vo.n.f();
         x();
      }

   }

   static {
      String[] var13 = new String[6];
      int var11 = 0;
      String var10 = "]:\b\u0007';q\u00105\u0018^\r\u0007%47\r~\u0015M).6\u0011u\u000b\u0007%47\u0012t\u001eGd5v";
      int var12 = "]:\b\u0007';q\u00105\u0018^\r\u0007%47\r~\u0015M).6\u0011u\u000b\u0007%47\u0012t\u001eGd5v".length();
      char var9 = 2;
      int var17 = -1;

      label73:
      while(true) {
         byte var10000 = 4;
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
                        var64 = 44;
                        break;
                     case 1:
                        var64 = 78;
                        break;
                     case 2:
                        var64 = 94;
                        break;
                     case 3:
                        var64 = 28;
                        break;
                     case 4:
                        var64 = 122;
                        break;
                     case 5:
                        var64 = 31;
                        break;
                     default:
                        var64 = 125;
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
                     c = var13;
                     long var0 = 1406205452516219167L;
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "PsÉå[\u0091\u0007ÿv\b\u0086%\u008döÀ§\u0080ï\u000epa\u000bÑWYêã\u0098\"7ÃN\u0010âm·\u0018ó\n\u0019";
                     int var5 = "PsÉå[\u0091\u0007ÿv\b\u0086%\u008döÀ§\u0080ï\u000epa\u000bÑWYêã\u0098\"7ÃN\u0010âm·\u0018ó\n\u0019".length();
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
                                    cb = var6;
                                    db = new Integer[7];
                                    l = true;
                                    Z = 0;
                                    return;
                                 }
                                 break;
                              default:
                                 var19[var26] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "RÓ¡né/î\u00877ßÄ&g¾%H";
                                 var5 = "RÓ¡né/î\u00877ßÄ&g¾%H".length();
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

                  var10 = "0if\u0010Kix{[4Z\nAw9Wg\u001b\u000bh";
                  var12 = "0if\u0010Kix{[4Z\nAw9Wg\u001b\u000bh".length();
                  var9 = 3;
                  var17 = -1;
            }

            var10000 = 72;
            ++var17;
            var10001 = var10.substring(var17, var17 + var9);
            var10002 = 0;
         }
      }
   }

   private static IOException a(IOException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11250;
      if (db[var3] == null) {
         db[var3] = new Integer((int)(cb[var3] ^ var1));
      }

      return db[var3];
   }
}
