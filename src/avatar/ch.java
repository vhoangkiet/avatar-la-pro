package avatar;

import javax.microedition.lcdui.Graphics;

public final class ch {
   private final int U;
   private int r;
   private int C;
   private final int A;
   private final int t;
   int P;
   private static int[][] M;
   boolean x;
   private static byte z;
   private static byte W;
   private static long[] a;
   private static Integer[] b;

   public ch(int var1, int var2, int var3, int var4, boolean var5) {
      this.U = var1;
      this.A = var2;
      this.t = var3;
      this.P = var4;
      this.x = false;
      W = (byte)a(28218, 7135828182319343395L);
      z = (byte)a(28476, 3888847975231104548L);
      if (_9.j == 2) {
         W = (byte)a(19822, 3776625916336637044L);
         z = (byte)a(6724, 8242460615826658143L);
      }

   }

   public final void J(Graphics var1) {
      if (k9.I((short)874).T != -1) {
         int var2 = this.C * W;
         var1.drawRegion(k9.I((short)874).g, 0, var2, z, W, 0, this.U, this.A, 17);
      }

   }

   public final void q() {
      if (!this.x) {
         if (vo.v % 2 == 0) {
            ++this.r;
            if (this.r > M[this.t].length - 1) {
               this.r = 0;
            }
         }

         this.C = M[this.t][this.r];
      } else {
         this.C = this.P;
      }
   }

   static {
      long var0 = 963062685273289421L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "V\u0097\u0086\u0015\u0014âvÕå\u0081ßÙ\u009d[!þ";
      int var5 = "V\u0097\u0086\u0015\u0014âvÕå\u0081ßÙ\u009d[!þ".length();
      int var2 = 0;

      label20:
      while (var2 < var5 || ch.z == 0) {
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
                     b = new Integer[4];
                     M = new int[][]{{6, 0, 7, 1, 6, 2, 7, 3}, {6, 5, 7, 4, 6, 3, 7, 2}, {7, 4, 6, 1, 7, 3, 6, 5}};
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "dÕ\u00052Á\u0000TßîWuËUxUÜ";
                  var5 = "dÕ\u00052Á\u0000TßîWuËUxUÜ".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18714;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
