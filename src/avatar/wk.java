package avatar;

import javax.microedition.lcdui.Graphics;

public final class wk extends wg {
   boolean v;
   private static final long[] a;
   private static final Integer[] b;

   public wk(String var1, boolean var2) {
      super(var1);
      this.v = var2;
   }

   public final void M(boolean var1) {
      if (this.v != var1) {
         this.v = var1;
         this.F();
      }

   }

   private boolean r() {
      this.M(!this.v);
      return true;
   }

   public final boolean k() {
      return this.r();
   }

   public final boolean L() {
      return this.r();
   }

   public final boolean U() {
      return this.r();
   }

   public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
      if ((var4 = 12 * _9.j) < 10) {
         var4 = 10;
      }

      int var6 = wg.S();
      var2 += var6;
      var6 = var3 + (this.j() - var4) / 2;
      var1.setColor(var5 ? a(3361, 8866635778027811922L) : a(27002, 3525031952295071752L));
      var1.drawRect(var2, var6, var4, var4);
      if (this.v) {
         var1.drawLine(var2 + 2, var6 + 2, var2 + var4 - 2, var6 + var4 - 2);
         var1.drawLine(var2 + var4 - 2, var6 + 2, var2 + 2, var6 + var4 - 2);
      }

      var3 += (this.j() - _9.U) / 2;
      if (var5) {
         vo.GA.R(var1, this.d, var2 + var4 + 4 * _9.j, var3, 0);
      } else {
         vo.S.R(var1, this.d, var2 + var4 + 4 * _9.j, var3, 0);
      }
   }

   public final void w(t6 var1) {
      if (this.w != null) {
         var1.g(this.w, this.v);
      }

   }

   public final void j(t6 var1) {
      if (this.w != null && var1.hasKey(this.w)) {
         this.v = var1.G(this.w);
      }

   }

   static {
      long var0 = 3903079756068394388L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "sÉ÷5\u008cõzcª\u009fo´è\u009b\u009eÆ";
      int var5 = "sÉ÷5\u008cõzcª\u009fo´è\u009b\u009eÆ".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31090;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
