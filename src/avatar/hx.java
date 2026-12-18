package avatar;

import java.util.Random;

public final class hx extends Thread {
   private int S = 0;
   private qk x;
   public static int[] d;
   private static Random N;
   public static int I;
   private static String[] a;
   private static long[] b;
   private static Integer[] c;
   private static long[] e;
   private static Long[] f;

   private int A() {
      int var1 = N.nextInt(this.x.Q.size());
      t6 var3;
      t6 var10000 = var3 = this.x.V(var1);
      String[] var2 = a;
      I = var10000.O(var2[3]);
      return var3.O(var2[1]);
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var21 = new String[]{
         "dataMap", // [0]
         "map", // [1]
         "NPC đang ở trong khu vực hiện tại", // [2]
         "maxArea" // [3]
      };
      a = var21;
      long var8 = 961637666615633699L;
      long[] var14 = new long[3];
      int var11 = 0;
      String var12 = "\u0081,V±\u0017¶\u009aåÀ\u0006=G¡\u008b\u0005¶áJp°B®\u00137";
      int var13 = "\u0081,V±\u0017¶\u009aåÀ\u0006=G¡\u008b\u0005¶áJp°B®\u00137".length();
      int var10 = 0;

      do {
         int var34 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var34, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var34 = var11++;
         long var64 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var8;
         boolean var54 = true;
         var14[var34] = var64;
      } while(var10 < var13);

      b = var14;
      c = new Integer[3];
      long var0 = 5363095233578889336L;
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "J¶C&Cèª\u0084\u000eù\u0006Y\u009f#\u008c\u007fHf¬\\>\u0084üß";
      int var5 = "J¶C&Cèª\u0084\u000eù\u0006Y\u009f#\u008c\u007fHf¬\\>\u0084üß".length();
      int var2 = 0;

      label49:
      while (var2 < var5 || e == null) {
         int var36 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var27 = var6;
         var36 = var3++;
         long var46 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var55 = -1;

         while(true) {
            long var66 = var46 ^ var0;
            switch (var55) {
               case 0:
                  var27[var36] = var66;
                  if (var2 >= var5) {
                     e = var6;
                     f = new Long[5];
                     N = new Random();
                  }
                  break;
               default:
                  var27[var36] = var66;
                  if (var2 < var5) {
                     continue label49;
                  }

                  var4 = "\nX Ü\"ÙïI\u001a*NJ+Ê\n ";
                  var5 = "\nX Ü\"ÙïI\u001a*NJ+Ê\n ".length();
                  var2 = 0;
            }

            if (var2 >= var5) {
               break;
            }
            var36 = var2;
            var2 += 8;
            var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var27 = var6;
            var36 = var3++;
            var46 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var55 = 0;
         }
      }
   }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9384;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30624) & 32767;
      if (f[var3] == null) {
         f[var3] = new Long(e[var3] ^ var1);
      }

      return f[var3];
   }
}
