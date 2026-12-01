package avatar;

public final class mw extends mq {
   public static ta z;
   public static byte g;
   public static short C;
   private static final long[] c;
   private static final Integer[] e;

   public mw() {
   }

   public mw(int var1, byte var2) {
      super(0, 0, var1, var2);
      ++g;
   }

   public final void q() {
      this.f((_6._K + 3) * 24 + (tn.W((m9.h - _6.l - _6._K - 5) * 6) << 2), 48 + (tn.W(30) << 2));
   }

   public final void z() {
      if (C == -1) {
         super.T = false;
      } else {
         if (super.R && !super.T) {
            super.T = true;
         }

      }
   }

   public final void U() {
      super.u = new ta();
      this.t();
   }

   public final void t() {
      if (super.T) {
         super.O = c(14783, 7957131135472323954L);
         super.u = z;
      } else {
         super.u = new ta(288 + (tn.W(126) << 2), 24 + (tn.W(36) << 2));
      }
   }

   public final void P() {
      if (!super.T && tn.e() == 0) {
         super.f = c(9964, 6984991501785256482L);
      }

      if (super.T && tn.W(z.e, z.X, super.H, super.G) < 18) {
         super.T = false;
         super.R = false;
         super.f = c(11385, 8062070747989727414L);
         _6.w();
         _6.y(C, super.Y);
      }

      super.P();
   }

   static {
      long var0 = 6394376815048857177L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "\u0098\u001fC¢ó\u0005Î'>8ììÛóD³\u0017J\u0001Yuü[)";
      int var5 = "\u0098\u001fC¢ó\u0005Î'>8ììÛóD³\u0017J\u0001Yuü[)".length();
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

      c = var6;
      e = new Integer[3];
      g = 0;
      C = -1;
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29903;
      if (e[var3] == null) {
         e[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return e[var3];
   }
}
