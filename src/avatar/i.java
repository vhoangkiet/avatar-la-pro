package avatar;

public final class i implements tt {
   public static i M;
   private static final String a;
   private static final long[] b;
   private static final Integer[] c;

   public final void C(hj param1) {
      // $FF: Couldn't be decompiled
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      int var16 = 0;

      a = "Chọn";
                     long var0 = 6149849277020195861L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0003\u0012õø\u0089\u0086\u001fÔæ?õøRR\u009d\u0096M²áùû7=½";
                     int var5 = "\u0003\u0012õø\u0089\u0086\u001fÔæ?õøRR\u009d\u0096M²áùû7=½".length();
                     int var2 = 0;

                     do {
                        var16 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var16, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var16 = var3++;
                        long var33 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        boolean var27 = true;
                        var6[var16] = var33;
                     } while(var2 < var5);

                     b = var6;
                     c = new Integer[3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2375;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }
}
