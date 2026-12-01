package avatar;

final class cp implements Runnable {
   private final int Q;
   private final int O;
   private final int d;
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   cp(int var1, int var2, int var3) {
      this.Q = var1;
      this.O = var2;
      this.d = var3;
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }

   static {
      int var18 = 0;

      String[] var13 = new String[]{
         "Auto nâng cấp vật phẩm đang chạy! Bấm OK để tắt auto\nSố lần đã nâng: ", // [0]
         "Chúc mừng bạn đã nâng cấp thành công\nSố lần đã nâng: " // [1]
      };
      a = var13;
      long var0 = 395561471002039336L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "e2ç\u001e§3OÍVJ\u0090»±W+ü";
      int var5 = "e2ç\u001e§3OÍVJ\u0090»±W+ü".length();
      int var2 = 0;

      do {
         var18 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var18, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var18 = var3++;
         long var31 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
         boolean var25 = true;
         var6[var18] = var31;
      } while(var2 < var5);

      b = var6;
      c = new Long[2];
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 2580) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
