package avatar;

final class h1 implements hm {
   private static final long[] a;
   private static final Integer[] b;

   h1(d9 var1) {
   }

   public final void l() {
      m9.T = a(28305, 1745581357009795073L);
      m9.m = a(25695, 4189002746989146830L);
      sr.S().B(3, 10);
   }

   static {
      long var0 = 7219414415067889867L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = " ÑV\u0019÷h8øþM\u0015\u0089É\u0018²a";
      int var5 = " ÑV\u0019÷h8øþM\u0015\u0089É\u0018²a".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5776;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
