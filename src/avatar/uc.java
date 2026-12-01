package avatar;

public final class uc {
   public int B;
   public int g;
   public int E;
   private int n;
   private int L;
   public int K;
   private int M;
   private int y;
   private int C;
   private int j;
   private int W;
   public int v;
   private int T;
   public int w;
   public int Z;
   public int u;
   public static int I;
   public static int G;
   public static int l;
   public static int q;
   private int X;
   public boolean k = false;
   private long r;
   private long h = 0L;
   private boolean e;
   private int F = 0;
   private int R = 0;
   public int p;
   public int H;
   private int m;
   private int t;
   private int i;
   public boolean x = false;
   private long f = 0L;
   private long A = 0L;
   private int J;
   private int Q;
   private static final long o;
   private static long[] a;
   private static Long[] b;

   public final void C(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      this.W = var1;
      this.v = var2;
      this.y = var6 / var4;
      this.M = var5 / var3;
      this.T = var9;
      this.C = var3;
      this.j = var4;
      this.n = var5;
      this.L = var8;
      this.K = var7;
      this.X = 0;
      G = 0;
      I = 0;
      this.E = var6 - this.L;
      if (this.E < 0) {
         this.E = 0;
      }

      q = 0;
      l = 0;
      this.u = var5 - this.K;
      if (this.u < 0) {
         this.u = 0;
      }

      this.k = true;
      this.h = 0L;
   }

   public final void G(int var1) {
      this.X = var1;
      this.V();
   }

   public final void r() {
      boolean var1;
      label169: {
         ++this.h;
         boolean var10000 = _j.c();
         this.e = false;
         var1 = var10000;
         if (vo.Gw[8]) {
            this.X += this.M;
            if (this.X < this.T) {
               break label169;
            }

            this.X = 0;
            if (var1) {
               break label169;
            }
         }

         if (vo.Gw[2]) {
            this.X -= this.M;
            if (this.X >= 0) {
               break label169;
            }

            this.X = this.T - 1;
            if (var1) {
               break label169;
            }
         }

         if (vo.Gw[6]) {
            ++this.X;
            if (this.X < this.T) {
               break label169;
            }

            this.X = 0;
            if (var1) {
               break label169;
            }
         }

         if (vo.Gw[4]) {
            --this.X;
            if (this.X < 0) {
               this.X = this.T - 1;
            }
         }
      }

      if (vo.Gw[4] || vo.Gw[6] || vo.Gw[8] || vo.Gw[2]) {
         this.e = true;
         vo.GB.Z(this.X, false);
         vo.Gw[4] = false;
         vo.Gw[6] = false;
         vo.Gw[8] = false;
         vo.Gw[2] = false;
      }

      if (this.e) {
         this.V();
      }

      if (vo.j == null && vo.Gs == null) {
         if (this.i > 0) {
            --this.i;
            if (this.i == 0 && vo.GB != _z.ah) {
               vo.GB.Z(this.X, true);
               return;
            }
         } else {
            if (vo.r && vo.S(this.W, this.v, this.n, this.L)) {
               this.Q = vo.GR;
               this.J = vo.Gj;
               vo.r = false;
               this.r = this.h;
               this.F = I;
               this.R = l;
               this.x = true;
               this.p = 0;
               this.H = 0;
            }

            if (this.x) {
               long var2 = this.h - this.r;
               int var4 = this.Q - vo.D;
               this.Q = vo.D;
               int var5 = this.J - vo.u;
               this.J = vo.u;
               if (vo.W) {
                  label180: {
                     if (this.h % a(21858, 6121437047235607288L) == 0L) {
                        this.m = vo.D;
                        this.t = vo.u;
                        this.f = this.h;
                        this.A = this.h;
                     }

                     label131: {
                        this.p = 0;
                        this.H = 0;
                        if (G > 0 && G < this.E) {
                           G = this.F + var4;
                           this.F = G;
                           if (var1) {
                              break label131;
                           }
                        }

                        G = this.F + vo.Z() / 2;
                     }

                     label125: {
                        if (q > 0 && q < this.u) {
                           q = this.R + var5;
                           this.R = q;
                           if (var1) {
                              break label125;
                           }
                        }

                        q = this.R + vo.u() / 2;
                     }

                     I = G;
                     l = q;
                     if (var2 < a(6814, 7983948436991554816L)) {
                        var4 = (G + vo.D - this.v) / this.j;
                        var5 = (q + vo.u - this.W) / this.C;
                        this.X = var4 * this.M + var5;
                        if (this.X < 0) {
                           this.X = 0;
                        }

                        if (this.X >= this.y * this.M) {
                           this.X = this.y * this.M - 1;
                        }

                        vo.GB.Z(this.X, false);
                     }

                     if (tn.h(vo.Z()) >= 10 * _9.j || tn.h(vo.u()) >= 10 * _9.j) {
                        vo.GB.o(true);
                        if (var1) {
                           break label180;
                        }
                     }

                     if (var2 > a(18104, 1113516978134444325L) && var2 < a(19760, 2709196837935473324L)) {
                        vo.GB.o(false);
                     }
                  }
               }

               if (vo.G8) {
                  this.x = false;
                  var4 = (int)(this.h - this.f);
                  var5 = this.m - vo.D;
                  int var6 = this.t - vo.u;
                  if (tn.h(var5) > 40 && var4 < 20 && G > 0 && G < this.E) {
                     this.p = var5 / var4 * 10;
                  }

                  var4 = (int)(this.h - this.A);
                  if (tn.h(var6) > 40 && var4 < 20 && q > 0 && q < this.u) {
                     this.H = var6 / var4 * 10;
                  }

                  this.f = a(6702, 8005968443064137142L);
                  this.A = a(29265, 2018497779577249230L);
                  if (tn.h(vo.Z()) < 10 * _9.j && tn.h(vo.u()) < 10 * _9.j) {
                     label176: {
                        if (var2 <= a(3749, 8834111174709027134L)) {
                           this.i = (int)o;
                           vo.GB.o(false);
                           if (var1) {
                              break label176;
                           }
                        }

                        vo.GB.Z(this.X, true);
                        if (vo.GB != _z.ah) {
                           vo.GB.o(true);
                        }
                     }
                  }

                  vo.G8 = false;
               }
            }
         }
      }

   }

   private void V() {
      if (!vo.W) {
         if ((G = this.X / this.M * this.j - this.L / 2 + this.j / 2) < 0) {
            G = 0;
         }

         if (G > this.E) {
            G = this.E;
         }

         if (this.X / this.M > this.y - 1 || this.X / this.M == 0) {
            I = G;
         }

         if ((q = this.X % this.M * this.C - this.K / 2 + this.C / 2) < 0) {
            q = 0;
         }

         if (q > this.u) {
            q = this.u;
         }

         if (this.X % this.M > this.M - 1 || this.X % this.M == 0) {
            l = q;
         }
      }

   }

   static {
      long var8 = 4087631151850156913L;
      long var10002 = 255323449576747892L ^ var8;
      int var10001 = -1;
      o = var10002;
      long var0 = 6585824224343886713L;
      long[] var6 = new long[7];
      int var3 = 0;
      String var4 = "5©\"ð^Ä¾m¸\u0099VËáL)H~ü\u008c\u0016ªïiÝT\u0011\u008d÷\u0098?â_\u000f\u0096:²îJñ\u0083";
      int var5 = "5©\"ð^Ä¾m¸\u0099VËáL)H~ü\u008c\u0016ªïiÝT\u0011\u008d÷\u0098?â_\u000f\u0096:²îJñ\u0083".length();
      int var2 = 0;

      label23:
      while(true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var10003 = -1;

         while(true) {
            long var17 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var17;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Long[7];
                     break label23;
                  }
                  break;
               default:
                  var10000[var10001] = var17;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "!ü\u009dsÏù*CË\u0080\u009a#q\u0002Á0";
                  var5 = "!ü\u009dsÏù*CË\u0080\u009a#q\u0002Á0".length();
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

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 12190) & 32767;
      if (b[var3] == null) {
         b[var3] = new Long(a[var3] ^ var1);
      }

      return b[var3];
   }
}
