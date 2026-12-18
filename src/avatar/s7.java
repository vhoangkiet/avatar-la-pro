package avatar;

public final class s7 extends el implements tt {
   public static final s7 g;
   public tt C;
   public static _u m;
   private static final long[] b;
   private static final Integer[] c;

   public static void b() {
      s9.j().h = g;
   }

    public final void C(hj var1_1) { }

   static {
      long var0 = 8301819310317477625L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "fÕ³*-\u0010Ã[\u000bk7\u0001\u0011\u0084\u0081ô";
      int var5 = "fÕ³*-\u0010Ã[\u000bk7\u0001\u0011\u0084\u0081ô".length();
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

      b = var6;
      c = new Integer[2];
      g = new s7();
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6546;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }
}
