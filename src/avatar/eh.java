package avatar;

public final class eh {
   private static final char[] E;
   private static final byte[] g;
   private static final String[] a;

   public static char[] V(byte[] var0) {
      int var1 = var0.length;
      int var2 = ((var1 << 2) + 2) / 3;
      char[] var3 = new char[(var1 + 2) / 3 << 2];
      int var4 = 0;

      for(int var5 = 0; var4 < var1; ++var5) {
         int var6 = var0[var4++] & 255;
         int var7 = 0;
         if (var4 < var1) {
            var7 = var0[var4++] & 255;
         }

         int var8 = 0;
         if (var4 < var1) {
            var8 = var0[var4++] & 255;
         }

         int var9 = var6 >>> 2;
         var6 = (var6 & 3) << 4 | var7 >>> 4;
         var7 = (var7 & 15) << 2 | var8 >>> 6;
         var8 &= 63;
         var3[var5++] = E[var9];
         var3[var5++] = E[var6];
         int var10 = var5;
         char var11 = var5 < var2 ? E[var7] : '=';
         var3[var10] = var11;
         int var12 = ++var5;
         char var13 = var5 < var2 ? E[var8] : '=';
         var3[var12] = var13;
         ++var5;
      }

      return var3;
   }

    public static byte[] O(String object) {
        boolean var1 = _j.c();
        char[] var2 = object.toCharArray();
        int var3;
        try {
            var3 = var2.length;
            if (var3 % 4 != 0) {
                throw new IllegalArgumentException(a[1]);
            }
        }
        catch (IllegalArgumentException var4) {
            throw a(var4);
        }
        for (var3 = var2.length; var3 > 0; --var3) {
            if (!var1) {
                break;
            }
            if (var2[var3 - 1] != '=') {
                break;
            }
        }
        int var5 = var3 * 3 / 4;
        byte[] var6 = new byte[var5];
        int var7 = 0;
        int var8 = 0;
        while (var7 < var3) {
            int var9 = var2[var7++];
            int var10 = var2[var7++];
            int var11 = var7 < var3 ? var2[var7++] : 65;
            int var12 = var7 < var3 ? var2[var7++] : 65;
            if (var9 > 127 || var10 > 127 || var11 > 127 || var12 > 127) {
                throw new IllegalArgumentException(a[0]);
            }
            var9 = g[var9];
            var10 = g[var10];
            var11 = g[var11];
            var12 = g[var12];
            if (var9 < 0 || var10 < 0 || var11 < 0 || var12 < 0) {
                throw new IllegalArgumentException(a[2]);
            }
            var9 = var9 << 2 | var10 >>> 4;
            var10 = (var10 & 15) << 4 | var11 >>> 2;
            var11 = (var11 & 3) << 6 | var12;
            var6[var8++] = (byte)var9;
            if (var8 < var5) {
                var6[var8++] = (byte)var10;
            }
            if (var8 >= var5) {
                continue;
            }
            var6[var8++] = (byte)var11;
            if (!var1) {
                throw new IllegalArgumentException(a[2]);
            }
        }
        return var6;
    }

   private eh() {
   }

   static {
      int var22 = 0;
      int var23 = 0;

      String[] var5 = new String[]{
         "Illegal character in Base64 encoded data.", // [0]
         "Length of Base64 encoded input string is not a multiple of 4.", // [1]
         "Illegal character in Base64 encoded data." // [2]
      };
      a = var5;
      E = new char[64];
      int var7 = 0;

      for(char var8 = 'A'; var8 <= 'Z'; E[var7++] = var8++) {
      }

      for(char var15 = 'a'; var15 <= 'z'; E[var7++] = var15++) {
      }

      for(char var16 = '0'; var16 <= '9'; E[var7++] = var16++) {
      }

      E[var7++] = '+';
      E[var7] = '/';
      g = new byte[128];
      var7 = 0;

      try {
         while(var7 < g.length) {
            g[var7] = -1;
            ++var7;
         }
      } catch (IllegalArgumentException var10) {
         throw a(var10);
      }

      var7 = 0;

      try {
         while(var7 < 64) {
            g[E[var7]] = (byte)var7;
            ++var7;
         }

      } catch (IllegalArgumentException var9) {
         throw a(var9);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }
}
