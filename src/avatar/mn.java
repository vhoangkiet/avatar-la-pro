package avatar;

import javax.microedition.lcdui.Image;

import javax.microedition.lcdui.Graphics;

public final class mn extends m8 {
   public byte B;
   public byte N;
   private byte Q = (byte)b(1971, 5558892960567201097L);
   private byte F = -1;
   private byte q = -1;
   private byte K;
   private byte s = (byte)b(24736, 4639526452802480731L);
   public short j;
   public short x;
   public short[] A;
   public short[] v;
   public int g;
   private int T = 0;
   private static long[] c;
   private static Integer[] e;

   public final void S() {
      boolean var1 = _j.R();
      ++this.K;
      if (this.K >= 10) {
         this.K = 0;
      }

      if (this.s < 9) {
         ++this.s;
      }

      ++this.T;
      if (this.T >= 6) {
         this.T = 0;
      }

      ++super.a;
      if (super.a == 12) {
         super.a = 0;
      }

      if (super.H < (m9.h + 1) * m9.z) {
         label91: {
            if (this.A != null && this.N < this.A.length && _q.x().II <= 0) {
               label74: {
                  super.H += this.v[this.N];
                  if (this.v[this.N] == 0) {
                     super.w = (byte)b(10652, 118466083243696996L);
                     if (!var1) {
                        break label74;
                     }
                  }

                  super.w = 1;
               }

               --this.A[this.N];
               if (this.A[this.N] > 0) {
                  break label91;
               }

               ++this.N;
               if (this.N >= this.v.length) {
                  break label91;
               }

               if (this.s == 9 && this.v[this.N] == 0) {
                  this.s = 0;
                  if (!var1) {
                     break label91;
                  }
               }

               if (this.F == -1 && this.v[this.N] == 2) {
                  this.F = (byte)b(14518, 5245149191074067023L);
                  if (!var1) {
                     break label91;
                  }
               }

               if (this.q != -1 || this.v[this.N] != 5) {
                  break label91;
               }

               this.q = (byte)b(23465, 1576823025192522069L);
               if (!var1) {
                  break label91;
               }
            }

            super.w = 0;
            if (this.v != null && _q.x().II <= 0) {
               super.H += this.v[this.v.length - 1];
            }

            if (this.Q == 10 && this.A != null && this.N >= this.A.length) {
               _q var2 = _q.x();
               byte var10003 = var2.m;
               var2.m = (byte)(var10003 + 1);
               this.Q = var10003;
            }
         }

         if (this.F >= 0) {
            --this.F;
         }

         if (this.q >= 0) {
            --this.q;
         }
      }

   }

   public final void V(Graphics var1) {
      qs var2;
      if ((var2 = k9.I(this.j)).T != -1) {
         int var3 = var2.s / 5;
         var1.drawRegion(var2.g, 0, _q.r[super.w][super.a] * var3, var2.p, var3, 0, super.H * mb.P, super.G * mb.P, 33);
         if (_q.x().I0 && this.g > 0) {
            vo.a.R(var1, "" + this.g, super.H * mb.P - var2.p / 2 - 8 * mb.P, super.G * mb.P - _9.z / 2 - 3 * mb.P, 1);
         }

         if (this.F >= 0) {
            var1.drawImage(_q.Ih, super.H * mb.P + var2.p / 2, super.G * mb.P - var3, 33);
         }

         if (this.s < 9) {
            var1.drawImage(_q.IY[this.s / 3], super.H * mb.P, super.G * mb.P, 3);
         }

         if (this.q >= 0) {
            var1.drawImage(_q.I2, super.H * mb.P + var2.p / 2, super.G * mb.P - var3, 33);
            var1.drawImage(_q.L[this.K / 2], super.H * mb.P - var2.p / 2, super.G * mb.P, 3);
         }

         if (super.Y == qq.W().l.Y) {
            var1.drawImage(d9.l, super.H * mb.P, super.G * mb.P - var3 - this.T / 2 - 10 * mb.P, 3);
         }
      }

   }

   static {
      long var0 = 5930329474496588702L;
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "á\u009dRÞÉÉÈøæÝôm\u0097\u0080YÅ\u000f\u000bd\n£bæÝ";
      int var5 = "á\u009dRÞÉÉÈøæÝôm\u0097\u0080YÅ\u000f\u000bd\n£bæÝ".length();
      int var2 = 0;

      label20:
      while (var2 < var5 || c == null) {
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
                     c = var6;
                     e = new Integer[5];
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = ">ÑÙmá4\u0001Ã¨Íª~B$:ß";
                  var5 = ">ÑÙmá4\u0001Ã¨Íª~B$:ß".length();
                  var2 = 0;
            }

            if (var2 >= var5) {
               break;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2808;
      if (e[var3] == null) {
         e[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return e[var3];
   }
}
