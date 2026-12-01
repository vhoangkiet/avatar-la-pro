package avatar;

public final class qq {
   private static qq X;
   public int u;
   public int g;
   public int j;
   public int c;
   private int r;
   private int K;
   public long A;
   private int p;
   private int C;
   private int Z;
   private int Q;
   private static int R;
   private static int d;
   public static boolean n;
   public static boolean T;
   public m8 l;
   private static final long[] a;
   private static final Long[] b;

   public static qq W() {
      if (X == null) {
         X = new qq();
      }

      return X;
   }

   public static void G(int var0) {
      R = var0;
   }

   public final void v(int var1) {
      boolean var2 = _j.R();
      if (this.l != null) {
         label57: {
            T = false;
            d = m9.z * _9.j;
            R = vo.N / 10;
            if (this.l.H * _9.j > vo.f) {
               if (this.l.H * _9.j < m9.h * d - vo.f - d) {
                  this.j = this.l.H * _9.j - vo.f;
                  if (!var2) {
                     break label57;
                  }
               }

               this.j = m9.h * d - vo.N;
               if (this.j >= 0) {
                  break label57;
               }
            }

            this.j = 0;
         }

         if (vo.N > m9.h * d) {
            this.j = -(vo.N - m9.h * d) / 2;
         }

         label63: {
            if (vo.m <= m9.Q * d || var1 - 1 != 57 && var1 - 1 != 58 && var1 - 1 != 59 && var1 - 1 != 108) {
               this.c = m9.Q * d - vo.m;
               if (!var2) {
                  break label63;
               }
            }

            this.c = -(vo.m - m9.Q * d) / 2;
         }

         this.r = m9.h * d - vo.N;
         this.K = m9.Q * d - vo.m;
         this.u = this.j;
         if (this.u < 0) {
            this.u = 0;
         }

         if (this.u > this.r) {
            this.u = this.r;
         }

         if (this.g > this.K) {
            this.g = this.K;
         }

         if (this.c > this.K) {
            this.c = this.K;
         }
      }

   }

   public final void b() {
      this.u = this.j;
      this.g = this.c;
   }

   public final void H() {
      label36: {
         boolean var1 = _j.c();
         if (!n) {
            if (this.u == this.j) {
               break label36;
            }

            this.p = this.j - this.u << 1;
            this.C += this.p;
            this.u += this.C >> 4;
            this.C &= 15;
            if (this.u < 0) {
               this.u = 0;
            }

            if (this.u <= this.r) {
               break label36;
            }

            this.u = this.r;
            if (var1) {
               break label36;
            }
         }

         if (this.u < 0) {
            this.u = 0;
         }

         if (this.u > m9.h * m9.z * _9.j - vo.N) {
            this.u = m9.h * m9.z * _9.j - vo.N;
         }
      }

      if (this.g != this.c) {
         this.Z = this.c - this.g << 1;
         this.Q += this.Z;
         this.g += this.Q >> 4;
         this.Q &= 15;
         if (this.g > this.K) {
            this.g = this.K;
         }
      }

   }

   public final void X(int var1, int var2) {
      this.A = 0L;
      this.j = var1 - vo.f;
      this.c = var2 - vo.V;
      if (this.j < 0) {
         this.j = 0;
      }

      if (this.j > m9.h * d - vo.N) {
         this.j = m9.h * d - vo.N;
      }

      if (this.c > m9.Q * d - vo.m) {
         this.c = m9.Q * d - vo.m;
      }

      this.F();
   }

   public final void f() {
      this.u = this.j = 0;
      this.g = this.c = 0;
   }

   public final void D() {
      this.H();
      if (System.currentTimeMillis() / a(6566, 6898166182245382474L) - this.A >= a(15624, 7131303350092144101L) && !T) {
         int var1;
         if (this.l.r == 0) {
            var1 = this.l.H * _9.j + R;
         } else {
            var1 = this.l.H * _9.j - R;
         }

         this.j = var1 - vo.f;
         this.c = (this.l.G + this.l.t) * _9.j - (vo.m - (vo.V - d));
         if (this.l.r == 2) {
            if (this.l.H * _9.j < vo.f) {
               this.j = 0;
            }
         } else if (this.l.H * _9.j > m9.h * d - vo.f) {
            this.j = m9.h * d - vo.N;
         }

         this.F();
      }

   }

   private void F() {
      if (m9.r >= 0 && m9.r < m9.G.length && m9.G[m9.r] == -1 && m9.U == null && vo.m > m9.Q * d) {
         this.g = this.c = -(vo.m - m9.Q * d) / 2;
      }

      if (vo.N > m9.h * d) {
         this.u = this.j = -(vo.N - m9.h * d) / 2;
      }

   }

   static {
      long var0 = 2019335452162556052L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "C½+}*Ù¹º~ñdx\u0003K\u001de";
      int var5 = "C½+}*Ù¹º~ñdx\u0003K\u001de".length();
      int var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
         boolean var10003 = true;
         var6[var10001] = var10004;
      } while(var2 < var5);

      a = var6;
      b = new Long[2];
      n = false;
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 8428) & 32767;
      if (b[var3] == null) {
         b[var3] = new Long(a[var3] ^ var1);
      }

      return b[var3];
   }
}
