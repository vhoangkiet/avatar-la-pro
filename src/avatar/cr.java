package avatar;

final class cr implements hm {
   final int j;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;

   public cr(int var1) {
      this.j = var1;
   }

   public final void l() {
      (new Thread(new qn(this))).start();
   }

   static void Z() {
      _w.S().o = a(21436, 724266678024806733L);
      sa.r().D(9);
      sa.r().M((byte)-1);
   }

   static void A(int var0, int var1) {
      _w.S().o = a(9594, 7499566257945925514L);
      sa.r().D(9);
      sr.S().B(var0, var1);
   }

   void E() {
      Z();
      sa.r().F(5, (byte)0, 2);
      qz.J(55, b(517, 7967199658323173287L));
      sleep(b(1949, 3957070152262244926L));
   }

   static {
      long var8 = 8565997749289574288L;
      long[] var14 = new long[2];
      int var11 = 0;
      String var12 = "\u001c¸â¡Sa~ß\u00007¨\u0001wl\b~";
      int var13 = "\u001c¸â¡Sa~ß\u00007¨\u0001wl\b~".length();
      int var10 = 0;

      do {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var11++;
         long var10004 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var8;
         boolean var10003 = true;
         var14[var10001] = var10004;
      } while(var10 < var13);

      a = var14;
      b = new Integer[2];
      long var0 = 8361586059493322276L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "Bà\u0004nº\u0011wò\u001a\u009b\u007fØ¢\u0002V\u0093";
      int var5 = "Bà\u0004nº\u0011wò\u001a\u009b\u007fØ¢\u0002V\u0093".length();
      int var2 = 0;

      do {
         int var17 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var17, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var17 = var3++;
         long var20 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
         boolean var19 = true;
         var6[var17] = var20;
      } while(var2 < var5);

      c = var6;
      d = new Long[2];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29425;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 23971) & 32767;
      if (d[var3] == null) {
         d[var3] = new Long(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var2) {
         throw new RuntimeException(var2);
      }
   }
}
