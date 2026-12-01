package avatar;

import javax.microedition.lcdui.Graphics;

public final class wi extends wg {
   private static final long[] a;
   private static final Integer[] b;

   public wi(String var1) {
      super(var1);
      this.q(false);
   }

   public final int j() {
      return _9.U + 6;
   }

   public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
      var1.setColor(a(2070, 322465079297245597L));
      var1.fillRect(var2, var3 + 1, var4, _9.U + 6 - 2);
      var1.setColor(a(21636, 1983327158819151118L));
      vo.GA.R(var1, this.d, var2 + var4 / 2, var3 + 3, 2);
   }

   static {
      long var0 = 3382263006430901610L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = " íê\u0006=q\u0017\u009bÿ\"'=<²{²";
      int var5 = " íê\u0006=q\u0017\u009bÿ\"'=<²{²".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2442;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
