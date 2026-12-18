package avatar;

public class qz implements hm {
   private short u;
   private static final String a;
   private static final long[] b;
   private static final Long[] c;

   public qz(short var1) {
      this.u = var1;
   }

   public final void l() {
      _z.C().h();
      _h.W().Z(vo.GB, this.u);
   }

   private qz() {
   }

    public static boolean Z(int n2, long l10) {
        boolean bl = _j.R();
        long l11 = System.currentTimeMillis();
        while (m9.r != n2) {
            sleep(qz.a(30502, 5154114149652250820L));
            long l12 = System.currentTimeMillis() - l11 - l10;
            long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            while (l13 > 0) {
                l13 = 0;
                if (bl) continue;
                return false;
            }
        }
        return true;
    }

   public static void D(int var0, long var1) {
      try {
         if (!Z(var0, a(23040, 3059013626250391011L))) {
            N();
         }

      } catch (RuntimeException var3) {
         throw a(var3);
      }
   }

   public static void J(int var0, long var1) {
      try {
         if (!Z(var0, var1)) {
            throw new RuntimeException(new InterruptedException());
         }
      } catch (RuntimeException var3) {
         throw a(var3);
      }
   }

   public static void N() {
      s9.j().X();
      throw new RuntimeException(a);
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   static {
      int var16 = 0;

      a = ">>>>>>>>>>> DISCONNECTED";
                     long var0 = 1657867362560478261L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "=r!:\u0095\u009a\u008b¶P\u0086ú\u0017ó÷Í\u0005";
                     int var5 = "=r!:\u0095\u009a\u008b¶P\u0086ú\u0017ó÷Í\u0005".length();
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
                     c = new Long[2];
   }

   private static void sleep(long ms) {
      try {
         Thread.sleep(ms);
      } catch (InterruptedException e) {
      }
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 14307) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
