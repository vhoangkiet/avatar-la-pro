import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class w1 {
   public static t M;
   public static t j;
   public static w1 i;
   public static int[] H;
   public int V;
   public int e;
   public int T;
   public int R;
   private int W;
   public int t;
   public int G = a(1302, 4288162261970979428L);
   public static String U;
   public int Z;
   private int N = 0;
   private int r;
   public int[] z;
   public int[] A;
   private String O;
   public static byte o;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;

   public static w1 W() {
      if (i == null) {
         i = new w1();
      }

      return i;
   }

   public w1() {
      o = (byte)(_9.U << 1);
      if (vo.n != null && vo.K) {
         this.G = a(10532, 6945468975854495312L);
      } else {
         this.G = a(20347, 3516238983162609674L);
      }

      if (vo.O != 0) {
         this.G *= vo.O + 1;
      }

   }

   public final void e(String var1, int var2, int var3, int var4) {
      this.e = var2;
      this.V = var3;
      this.W = var4;
      if (var1 != null) {
         this.O = var1;
         if (vo.S.Q(this.O) > this.e / 2 && this.O.length() > 10) {
            this.O = this.O.substring(0, 10);
         }

         this.t = vo.S.Q(this.O) + 10 + (vo.O != 0 ? 35 * vo.O : 0);
      }

      if (this.t < 40) {
         this.t = a(21511, 2664692408059976564L);
      }

      this.P();
      this.Z = 0;
      this.z = new int[this.W];
      this.A = new int[this.W];
      this.r = (this.e - this.t) / this.G;
      this.N = 0;
   }

   public final void P() {
      this.T = vo.f - this.e / 2;
      this.R = (vo.T - vo.y) / 2 - this.V / 2;
   }

   public final void b(int var1, int var2) {
      if (var2 != this.Z) {
         this.z[var2] = var1;
         this.A[var2] = tn.W(20);
      }

   }

   public final void F(String var1, int var2) {
      if (this.z != null && var2 < this.z.length) {
         this.z[var2] = 0;
      }

      this.O = var1;
      int var3;
      if ((var3 = vo.S.Q(this.O) + 10) > this.t) {
         this.t = var3;
         this.r = (this.e - this.t) / this.G;
      }

      this.Z = var2;
      if (this.Z >= this.r && this.r > 0) {
         this.N = this.Z - (this.r - 1);
      }

      if (this.Z < this.N) {
         this.N = this.Z;
      }

   }

   public static void V() {
      String[] var0 = a;
      GameMidlet.c = var0[0];
      U = var0[1];
      _w.c = vo.i(GameMidlet.c, 5);
   }

   public final void V(int var1) {
      this.z = new int[var1];
      this.A = new int[var1];
      this.W = var1;
   }

   public final int A() {
      boolean var1 = _j.c();
      int var6;
      if (vo.r) {
         int var2 = this.Z - 1;

         label45: {
            while(var2 >= this.N) {
               int var3 = var2 - this.N;
               var6 = this.T;
               if (!var1) {
                  break label45;
               }

               if (vo.S(var6 + 3 + var3 * this.G, this.R + 3, this.G, o)) {
                  return var2 - this.Z;
               }

               --var2;
               if (!var1) {
                  break;
               }
            }

            var2 = this.W;
            var6 = this.W;
         }

         if (var6 >= this.r) {
            var2 = this.r + this.N;
         }

         int var5 = this.Z + 1;

         while(var5 < var2) {
            var6 = var5 - this.N;
            if (!var1) {
               return var6;
            }

            int var4 = var6;
            if (vo.S(this.T + 3 + var4 * this.G + (this.t - this.G), this.R + 3, this.G, o)) {
               return var5 - this.Z;
            }

            ++var5;
            if (!var1) {
               break;
            }
         }
      }

      var6 = 0;
      return var6;
   }

   public final void F(Graphics var1) {
      vo.GU.q(var1, this.T, this.R, this.V, this.e, this.Z, this.N, this.G, this.t, o, this.W, this.r, this.A, this.z, this.O);
      vo.U(var1);
   }

   public static void K(Graphics var0, int var1, int var2, int var3, int var4) {
      f(var1, var2, var3, var4, H[0], var0);
      var0.setColor(H[2]);
      var0.drawRect(var1, var2, var3, var4);
      var0.setColor(a(25117, 6709797816018398568L));
      var0.drawRect(var1 + 1, var2 + 1, var3 - 2, var4 - 2);
      var0.setColor(a(8114, 3927672165710500034L));
      var0.drawRect(var1 + 2, var2 + 2, var3 - 4, var4 - 4);
   }

   public static void f(int var0, int var1, int var2, int var3, int var4, Graphics var5) {
      var5.setColor(var4);
      var5.fillRect(var0, var1, var2, var3);
   }

   static {
      String[] var13 = new String[2];
      int var11 = 0;
      String var10 = "Q\u001cq\u000e\u0003H\u0017I";
      int var12 = "Q\u001cq\u000e\u0003H\u0017I".length();
      char var9 = 4;
      int var8 = -1;

      while(true) {
         char[] var10002;
         label59: {
            ++var8;
            char[] var10003 = var10.substring(var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var27 = 126;
            var10002 = var10003;
            int var17 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 126;
               var10006 = var14;
            } else {
               var27 = 126;
               var17 = var10004;
               if (var10004 <= var14) {
                  break label59;
               }

               var10005 = var10003;
               var10004 = 126;
               var10006 = var14;
            }

            while(true) {
               int var46 = var10005[var10006];
               switch (var14 % 7) {
                  case 0:
                     var46 = 70;
                     break;
                  case 1:
                     var46 = 5;
                     break;
                  case 2:
                     var46 = 80;
                     break;
                  case 3:
                     var46 = 92;
                     break;
                  case 4:
                     var46 = 106;
                     break;
                  case 5:
                     var46 = 34;
                     break;
                  default:
                     var46 = 97;
               }

               var10005[var10006] = (char)(var46 ^ var10004 ^ var46);
               ++var14;
               if (var27 == 0) {
                  var10006 = var27;
                  var10005 = var10002;
                  var10004 = var27;
               } else {
                  if (var17 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var27;
                  var10006 = var14;
               }
            }
         }

         String var35 = new String(var10002);
         int var19 = -1;
         var13[var11++] = var35;
         if ((var8 += var9) >= var12) {
            a = var13;
            long var0 = 3742121054196415790L;
            long[] var6 = new long[6];
            int var3 = 0;
            String var4 = "\u0014È¥5\u001d*ý.ÿ¾rÀÊé¼«\u009aöî\u0085/ûfrR\u0087ó\u0017!ç7@";
            int var5 = "\u0014È¥5\u001d*ý.ÿ¾rÀÊé¼«\u009aöî\u0085/ûfrR\u0087ó\u0017!ç7@".length();
            int var2 = 0;

            label40:
            while(true) {
               var19 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
               long[] var10000 = var6;
               var19 = var3++;
               long var25 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
               byte var29 = -1;

               while(true) {
                  long var37 = var25 ^ var0;
                  switch (var29) {
                     case 0:
                        var10000[var19] = var37;
                        if (var2 >= var5) {
                           b = var6;
                           c = new Integer[6];
                           return;
                        }
                        break;
                     default:
                        var10000[var19] = var37;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var4 = "pRÃÛç)*îÕ{\u0087°\u008d®\u009bo";
                        var5 = "pRÃÛç)*îÕ{\u0087°\u008d®\u009bo".length();
                        var2 = 0;
                  }

                  var19 = var2;
                  var2 += 8;
                  var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
                  var10000 = var6;
                  var19 = var3++;
                  var25 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                  var29 = 0;
               }
            }
         }

         var9 = var10.charAt(var8);
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3953;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }
}
