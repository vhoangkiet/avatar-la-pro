package avatar;

import vn.lapro.GameMidlet;

public final class vh implements q4 {
   private final hm O;
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   public vh(hm var1) {
      this.O = var1;
   }

   public final void T(String var1) {
      boolean var2 = _j.R();

      try {
         String[] var3 = a;
         t6 var6;
         t6 var10000 = var6 = new t6((new dh(var3[1])).H(var1));

         try {
            if (var10000.O(var3[2]) == 1) {
               vo.J.v.M(var6.Q(var3[0]));
               Thread.sleep(a(7464, 2525810531376432810L));
               this.O.l();
               if (!var2) {
                  return;
               }
            }
         } catch (Exception var4) {
            throw a(var4);
         }

         GameMidlet.a_m6.kz = true;
         Thread.sleep(a(21977, 7495274215943229018L));
         vo.I(var6.Q(a[3]));
      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }

   public final void J() {
      vo.I(a[4]);
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var13 = new String[]{
         "captcha", // [0]
         "k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb", // [1]
         "status", // [2]
         "message", // [3]
         "Không thể lấy dữ liệu captcha" // [4]
      };
      a = var13;
      long var0 = 2537994634531695055L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "K<T\u009cVk,-\u00005¿ç\u009d¹äÝ";
      int var5 = "K<T\u009cVk,-\u00005¿ç\u009d¹äÝ".length();
      int var2 = 0;

      do {
         int var24 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var24, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var24 = var3++;
         long var47 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
         boolean var39 = true;
         var6[var24] = var47;
      } while(var2 < var5);

      b = var6;
      c = new Long[2];
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 7043) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
