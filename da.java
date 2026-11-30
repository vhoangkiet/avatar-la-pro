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
   private static final String a;
   private static final long[] b;
   private static final Integer[] c;

   public static da O() {
      return d == null ? (d = new da()) : d;
   }

   public final void M() {
      if (this.k == null) {
         try {
            da var10000;
            t var10001;
            t var10002;
            Image var10003;
            byte var10004;
            label22: {
               try {
                  var10000 = this;
                  var10001 = new t;
                  var10002 = var10001;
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

            var10002.<init>(var10003, var10004, 16 * _9.j);
            var10000.k = var10001;
         } catch (IOException var3) {
            var3.printStackTrace();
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

   private static IOException a(IOException var0) {
      return var0;
   }

   static {
      char[] var10003 = "HU1\u001cQX2IG*\u000f".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var34 = 4;
      char[] var10002 = var10003;
      int var19 = var10004;
      char[] var40;
      byte var50;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var40 = var10003;
         var10005 = var8;
         var50 = var10003[var8];
         var10007 = 4;
         var10006 = (char)var50;
         switch (var8 % 7) {
            case 0:
               var50 = 99;
               break;
            case 1:
               var50 = 51;
               break;
            case 2:
               var50 = 64;
               break;
            case 3:
               var50 = 108;
               break;
            case 4:
               var50 = 33;
               break;
            case 5:
               var50 = 51;
               break;
            default:
               var50 = 88;
         }
      } else {
         var34 = 4;
         var19 = var10004;
         if (var10004 <= var8) {
            String var46 = new String(var10003);
            var19 = -1;
            a = var46;
            long var9 = 2309890492473737450L;
            long[] var14 = new long[6];
            int var11 = 0;
            String var12 = "4\u009agW/í\u0081'\u0088Îu\u0014\u0087·¶æn%øÎQÈÆ;¾ÛÖ¨K\u009d\u008e`";
            int var13 = "4\u009agW/í\u0081'\u0088Îu\u0014\u0087·¶æn%øÎQÈÆ;¾ÛÖ¨K\u009d\u008e`".length();
            int var10 = 0;

            label91:
            while(true) {
               var19 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var19, var10).getBytes("ISO-8859-1");
               long[] var18 = var14;
               var19 = var11++;
               long var32 = ((long)var16[0] & 255L) << 56 | ((long)var16[1] & 255L) << 48 | ((long)var16[2] & 255L) << 40 | ((long)var16[3] & 255L) << 32 | ((long)var16[4] & 255L) << 24 | ((long)var16[5] & 255L) << 16 | ((long)var16[6] & 255L) << 8 | (long)var16[7] & 255L;
               byte var38 = -1;

               while(true) {
                  long var48 = var32 ^ var9;
                  switch (var38) {
                     case 0:
                        var18[var19] = var48;
                        if (var10 >= var13) {
                           b = var14;
                           c = new Integer[6];
                           return;
                        }
                        break;
                     default:
                        var18[var19] = var48;
                        if (var10 < var13) {
                           continue label91;
                        }

                        var12 = "è@¡oTh×D¹Ò¿NÀ©\u009bÉ";
                        var13 = "è@¡oTh×D¹Ò¿NÀ©\u009bÉ".length();
                        var10 = 0;
                  }

                  var19 = var10;
                  var10 += 8;
                  var16 = var12.substring(var19, var10).getBytes("ISO-8859-1");
                  var18 = var14;
                  var19 = var11++;
                  var32 = ((long)var16[0] & 255L) << 56 | ((long)var16[1] & 255L) << 48 | ((long)var16[2] & 255L) << 40 | ((long)var16[3] & 255L) << 32 | ((long)var16[4] & 255L) << 24 | ((long)var16[5] & 255L) << 16 | ((long)var16[6] & 255L) << 8 | (long)var16[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var40 = var10003;
         var10005 = var8;
         var50 = var10003[var8];
         var10007 = 4;
         var10006 = (char)var50;
         switch (var8 % 7) {
            case 0:
               var50 = 99;
               break;
            case 1:
               var50 = 51;
               break;
            case 2:
               var50 = 64;
               break;
            case 3:
               var50 = 108;
               break;
            case 4:
               var50 = 33;
               break;
            case 5:
               var50 = 51;
               break;
            default:
               var50 = 88;
         }
      }

      while(true) {
         var40[var10005] = (char)(var10006 ^ var10007 ^ var50);
         ++var8;
         if (var34 == 0) {
            var40 = var10002;
            var10005 = var34;
            var50 = var10002[var34];
            var10007 = var34;
            var10006 = (char)var50;
            switch (var8 % 7) {
               case 0:
                  var50 = 99;
                  break;
               case 1:
                  var50 = 51;
                  break;
               case 2:
                  var50 = 64;
                  break;
               case 3:
                  var50 = 108;
                  break;
               case 4:
                  var50 = 33;
                  break;
               case 5:
                  var50 = 51;
                  break;
               default:
                  var50 = 88;
            }
         } else {
            if (var19 <= var8) {
               String var43 = new String(var10002);
               var19 = -1;
               a = var43;
               long var0 = 2309890492473737450L;
               long[] var6 = new long[6];
               int var3 = 0;
               String var4 = "4\u009agW/í\u0081'\u0088Îu\u0014\u0087·¶æn%øÎQÈÆ;¾ÛÖ¨K\u009d\u008e`";
               int var5 = "4\u009agW/í\u0081'\u0088Îu\u0014\u0087·¶æn%øÎQÈÆ;¾ÛÖ¨K\u009d\u008e`".length();
               int var2 = 0;

               label37:
               while(true) {
                  var19 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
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
                              return;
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

                     var19 = var2;
                     var2 += 8;
                     var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
                     var10000 = var6;
                     var19 = var3++;
                     var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                     var36 = 0;
                  }
               }
            }

            var40 = var10002;
            var10005 = var8;
            var50 = var10002[var8];
            var10007 = var34;
            var10006 = (char)var50;
            switch (var8 % 7) {
               case 0:
                  var50 = 99;
                  break;
               case 1:
                  var50 = 51;
                  break;
               case 2:
                  var50 = 64;
                  break;
               case 3:
                  var50 = 108;
                  break;
               case 4:
                  var50 = 33;
                  break;
               case 5:
                  var50 = 51;
                  break;
               default:
                  var50 = 88;
            }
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
