package avatar;

import javax.microedition.lcdui.Graphics;

public final class _2 extends _j {
   public static _2 O;
   int[] I;
   private _j q;
   int w;
   int u = b(7115, 7619380053709358754L);
   private static final long[] a;
   private static final Integer[] b;

   public static _2 f() {
      if (O == null) {
         O = new _2();
      }

      return O;
   }

   public final void h(_j var1) {
      super.P();
      this.q = var1;
      super.K = 0;
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            vo.G0.k = false;
            this.q.P();
            return;
         case 1:
            vo.G0.k = false;
            this.q.P();
            sr.S().B(d9.Td, super.K);
         default:
      }
   }

   public _2() {
      super.J = new li(cx.dp, 0);
      super.g = new li(cx.dZ, 1);
      this.w = b(12017, 7923305901267301273L);
      if (vo.O > 0) {
         this.w = vo.O * 30;
      }

      if (vo.N < 176) {
         this.w = b(22357, 996224687131249215L);
      }

      if (this.u * this.w > vo.m - vo.y) {
         this.u = (vo.m - vo.y) / this.w;
      }

   }

   public final void Z(int var1, boolean var2) {
      if (var2 && super.K == var1 && super.g != null) {
         super.g.r();
      }

      super.Z(var1, var2);
   }

   public final void l() {
      super.l();
   }

   public final void i() {
      this.q.i();
   }

   public final void y(Graphics var1) {
      var1.translate(0, 0);
      var1.setClip(0, 0, vo.N, vo.m);
      this.q.v(var1);
      mx var10000 = vo.GU;
      int var10002 = vo.f;
      int var10003 = this.w;
      this.getClass();
      var10002 -= (var10003 * 5 + 10) / 2;
      var10003 = vo.V - this.w * this.u / 2;
      int var10004 = this.w;
      this.getClass();
      var10000.f(var1, var10002, var10003, var10004 * 5 + 10, this.w * this.u);
      var10000 = vo.GU;
      var10002 = this.w;
      this.getClass();
      var10000.j(var1, var10002, 5, this.u, super.B, super.K, this.I);
      super.y(var1);
   }

   static {
      long var0 = 9156901615187582898L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "\u0006`\u0092S+¿ì?R\u0097ª×Ö\u007fÙ\u0017ÎaMÞÐ\u009a\u0015\u0082";
      int var5 = "\u0006`\u0092S+¿ì?R\u0097ª×Ö\u007fÙ\u0017ÎaMÞÐ\u009a\u0015\u0082".length();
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
      b = new Integer[3];
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7528;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
