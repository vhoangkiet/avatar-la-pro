package avatar;

final class wm extends Thread {
   private static final String a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long d;

   wm(w7 var1) {
   }

   public final void run() {
      boolean var1 = _j.R();
      kb var2 = new kb();

      try {
         try {
            _w.S().o = a(16937, 1352139604537894958L);
            sa.r().D(9);
            if (!qz.Z(17, d)) {
               vo.I(a);
               if (!var1) {
                  return;
               }
            }
         } catch (InterruptedException var3) {
            throw a(var3);
         }

         var2.d(40, 89);
         e7.e = a(30437, 6398141178181246179L);
         var2.P();
      } catch (InterruptedException var4) {
      }
   }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }

   static {
      int var19 = 0;

      a = "Không vào được khu mua sắm";
                     long var2 = 2757533874333792306L;
                     long[] var8 = new long[2];
                     int var5 = 0;
                     String var6 = "èµ\u0015Ý´òP\u001alÖ\u001e\u0082o\u008fdí";
                     int var7 = "èµ\u0015Ý´òP\u001alÖ\u001e\u0082o\u008fdí".length();
                     int var4 = 0;

                     do {
                        var19 = var4;
                        var4 += 8;
                        byte[] var9 = var6.substring(var19, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var19 = var5++;
                        long var40 = (((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L) ^ var2;
                        boolean var34 = true;
                        var8[var19] = var40;
                     } while(var4 < var7);

                     b = var8;
                     c = new Integer[2];
                     long var0 = 2628751887138778467L;
                     long var30 = 2628751887138776231L ^ var0;
                     var19 = -1;
                     d = var30;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10759;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }
}
