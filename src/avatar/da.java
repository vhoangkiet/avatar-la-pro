package avatar;

import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class da extends d1 {
   private t k;
   public static da d;
   private int E;
   private int i;
   private int L;
   private int n;
   private int x;
   private int h;
   private int W;
   private int[] r;
   private static String a;
   private static long[] b;
   private static Integer[] c;

   public static da O() {
      return d == null ? (d = new da()) : d;
   }

   public final void M() {
      if (this.k == null) {
         {
            da var10000;
            t var10001;
            t var10002;
            Image var10003;
            byte var10004;
            label22: {
               try {
                  var10000 = this;
                  var10001 = null;
                  var10003 = Image.createImage(cx.s() + a);
                  if (_9.j == 2) {
                     var10004 = 112;
                     break label22;
                  }
               } catch (IOException var2) {
                  throw a(var2);
               }

               var10004 = 52;
            }

            var10001 = new t(var10003, var10004, 16 * _9.j);
            var10000.k = var10001;
         }

         this.L = this.k.G * 3 + 30 * _9.j;
         this.n = this.k.R * 3 + 60 * _9.j;
         this.E = (vo.N - this.L) / 2;
         this.i = (vo.m - this.n) / 2;
         this.x = this.n / 3;
         this.h = this.L / 3;
         this.r = new int[]{100, 1000, 10000, a(11662, 8829006183113885057L), a(30983, 58794350453870862L), a(1956, 2697690422354456490L), a(23616, 8400931402128553036L), a(25216, 1800149784746707597L), a(9643, 4775933908145540515L)};
         super.g = new li(cx.dZ, 0, this);
         super.J = new li(cx.dp, 1, this);
      }

      vo.Gs = this;
   }

   public final void i() {
   }

   public final void l() {
      boolean var1;
      label55: {
         var1 = _j.R();
         super.l();
         if (vo.g(2)) {
            if (this.W / 3 <= 0) {
               break label55;
            }

            this.W -= 3;
            if (!var1) {
               break label55;
            }
         }

         if (vo.g(4)) {
            if (this.W % 3 <= 0) {
               break label55;
            }

            --this.W;
            if (!var1) {
               break label55;
            }
         }

         if (vo.g(6)) {
            if (this.W % 3 >= 2) {
               break label55;
            }

            ++this.W;
            if (!var1) {
               break label55;
            }
         }

         if (vo.g(8) && this.W / 3 < 2) {
            this.W += 3;
         }
      }

      if (vo.r) {
         int var2 = 0;

         while(var2 < this.r.length) {
            if (vo.g(this.E + var2 % 3 * this.h, this.i + var2 / 3 * this.x, this.h, this.x)) {
               vo.r = false;
               this.W = var2;
               return;
            }

            ++var2;
            if (var1) {
               break;
            }
         }
      }

   }

   public final void y(Graphics var1) {
      vo.GB.v(var1);
      vo.U(var1);
      vo.GU.S(var1, this.E, this.i, this.L, this.n);
      var1.translate(this.E, this.i);

      for(int var2 = 0; var2 < this.r.length; ++var2) {
         this.k.H(this.W == var2 ? 1 : 0, this.h / 2 + var2 % 3 * this.h, this.x / 2 + var2 / 3 * this.x, 0, 3, var1);
         vo.p.R(var1, String.valueOf(this.r[var2]), this.h / 2 + var2 % 3 * this.h, this.x / 2 + var2 / 3 * this.x - _9.N / 2, 2);
      }

      vo.U(var1);
      _l.R(var1, super.X, super.g, super.J);
   }

   private static RuntimeException a(IOException var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      int var19 = 0;

      a = "/button.png";
                     long var0 = 2309890492473737450L;
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "4\u009agW/í\u0081'\u0088Îu\u0014\u0087·¶æn%øÎQÈÆ;¾ÛÖ¨K\u009d\u008e`";
                     int var5 = "4\u009agW/í\u0081'\u0088Îu\u0014\u0087·¶æn%øÎQÈÆ;¾ÛÖ¨K\u009d\u008e`".length();
                     int var2 = 0;

                     label37:
                     while (var2 < var5 || b == null) {
                        var19 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var19, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var10000 = var6;
                        var19 = var3++;
                        long var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var36 = -1;

                        while(true) {
                           long var45 = var30 ^ var0;
                           switch (var36) {
                              case 0:
                                 var10000[var19] = var45;
                                 if (var2 >= var5) {
                                    b = var6;
                                    c = new Integer[6];
                                 }
                                 break;
                              default:
                                 var10000[var19] = var45;
                                 if (var2 < var5) {
                                    continue label37;
                                 }

                                 var4 = "è@¡oTh×D¹Ò¿NÀ©\u009bÉ";
                                 var5 = "è@¡oTh×D¹Ò¿NÀ©\u009bÉ".length();
                                 var2 = 0;
                           }

                           if (var2 >= var5) {
                              break;
                           }
                           var19 = var2;
                           var2 += 8;
                           var7 = var4.substring(var19, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var6;
                           var19 = var3++;
                           var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var36 = 0;
                        }
                     }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10253;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }
}
