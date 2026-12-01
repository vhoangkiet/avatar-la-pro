package avatar;

final class c implements hm {
   private static final long[] a;
   private static final Integer[] b;

   c(d9 var1) {
   }

   public final void l() {
      m9.T = a(3568, 6509900093017030358L);
      m9.m = a(3053, 3695024337431492810L);
      sr.S().B(57, 10);
   }

   static {
      long var0 = 3111698262282734831L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "Õt\u009d¡\u008e\u0096ô³²V´É\u0084\u001fò¯";
      int var5 = "Õt\u009d¡\u008e\u0096ô³²V´É\u0084\u001fò¯".length();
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
      b = new Integer[2];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29479;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
