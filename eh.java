public final class eh {
   private static final char[] E;
   private static final byte[] g;
   private static final String[] a;

   public static char[] V(byte[] var0) {
      int var1 = var0.length;
      var0 = var0;
      int var2 = ((var1 << 2) + 2) / 3;
      char[] var3 = new char[(var1 + 2) / 3 << 2];
      int var4 = 0;

      for(int var5 = 0; var4 < var1; ++var5) {
         int var6 = var0[var4++] & 255;

         int var10000;
         label63: {
            try {
               if (var4 < var1) {
                  var10000 = var0[var4++] & 255;
                  break label63;
               }
            } catch (IllegalArgumentException var13) {
               throw a(var13);
            }

            var10000 = 0;
         }

         int var7 = var10000;

         label55: {
            try {
               if (var4 < var1) {
                  var10000 = var0[var4++] & 255;
                  break label55;
               }
            } catch (IllegalArgumentException var12) {
               throw a(var12);
            }

            var10000 = 0;
         }

         int var8 = var10000;
         int var9 = var6 >>> 2;
         var6 = (var6 & 3) << 4 | var7 >>> 4;
         var7 = (var7 & 15) << 2 | var8 >>> 6;
         var8 &= 63;

         int var28;
         char var10002;
         label47: {
            try {
               var3[var5++] = E[var9];
               var3[var5++] = E[var6];
               var22 = var3;
               var28 = var5;
               if (var5 < var2) {
                  var10002 = E[var7];
                  break label47;
               }
            } catch (IllegalArgumentException var11) {
               throw a(var11);
            }

            var10002 = '=';
         }

         label40: {
            try {
               var22[var28] = var10002;
               var23 = var3;
               ++var5;
               var28 = var5;
               if (var5 < var2) {
                  var10002 = E[var8];
                  break label40;
               }
            } catch (IllegalArgumentException var10) {
               throw a(var10);
            }

            var10002 = '=';
         }

         var23[var28] = var10002;
      }

      return var3;
   }

   public static byte[] O(String param0) {
      // $FF: Couldn't be decompiled
   }

   private eh() {
   }

   static {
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

         return;
      } catch (IllegalArgumentException var9) {
         throw a(var9);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }
}
