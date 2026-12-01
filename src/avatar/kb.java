package avatar;

import java.util.Vector;
import vn.lapro.GameMidlet;

public final class kb {
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] d;
   private static final Long[] e;

   public void d(int var1, int var2) {
      boolean var3 = _j.R();

      while(m9.r != 23) {
         vo.p();
         sleep(b(11823, 965945678491602413L));
         e7.R = null;
         e7.m = true;
         sr.S().S((byte)23);
         sleep(b(20869, 1049116179195474501L));
         e7.m = false;
         sr var10000 = sr.S();
         byte var4 = 89;
         int[] var5;
         var10000.B(23, (var5 = h_.v(e7.R, var1)).length > 0 ? var5[c2.X().e(0, var5.length - 1)] : c2.X().e(var1, var4));
         sleep(b(14228, 675446639116244050L));
         if (var3) {
            break;
         }
      }

   }

   public void P() {
      sleep(b(30436, 2067146068284020001L));
      GameMidlet.a_m6.H = a(16384, 6016551064290939494L);
      GameMidlet.a_m6.G = a(4767, 7761334366502027512L);
      d9.d9_P();
      d9.s();
      sleep(b(17424, 1469248837424588759L));
      String[] var6 = a;
      String var2 = var6[3];
      boolean var10000 = _j.c();
      Vector var3 = m9.K;
      boolean var1 = var10000;
      int var4 = 0;
      m6 var10;

      while(true) {
         if (var4 < var3.size()) {
            mb var5;
            if ((var5 = (mb)var3.elementAt(var4)).b == 0 && ((m8)var5).S.equals(var2)) {
               var10 = (m6)var5;
               break;
            }

            ++var4;
            if (var1) {
               continue;
            }
         }

         var10 = null;
         break;
      }

      m6 var7 = var10;
      if (var10 == null) {
         qz.N();
      }

      int var8 = var7.Y;
      var6 = a;
      vo.U(var6[0], new eo());
      this.p(var8, 7, 2135, e7.a);
      if (!X()) {
         vo.U(var6[1], new eo());
         this.p(var8, 8, 2136, e7.G);
      }

      sleep(b(3373, 3312842549733388014L));
   }

   private void p(int var1, int var2, int var3, boolean var4) {
      boolean var5 = _j.R();
      t4.l = true;
      e7.m();

      boolean var10000;
      while(true) {
         if (t4.l) {
            label38: {
               var10000 = X();
               if (var5) {
                  break;
               }

               if (var10000) {
                  vo.I(a[2]);
                  t4.l = false;
                  if (!var5) {
                     break label38;
                  }
               }

               sr.S().n(var1, 0, var2);
               sleep(b(2962, 2775005976329480275L));
               if (!var5) {
                  continue;
               }
            }
         }

         var10000 = var4;
         break;
      }

      if (var10000) {
         var1 = var3;
         var2 = 0;

         while(var2 < 50) {
            sa.r().f(var1, 1);
            sleep(b(30032, 4026671570026534548L));
            ++var2;
            if (var5) {
               break;
            }
         }
      }

   }

   private static boolean X() {
      return System.currentTimeMillis() - e7.t > (long)(e7.e * 60 * 1000);
   }

   static {
      String[] var21 = new String[]{
         "Đang auto bán kim cương xanh. Có muốn dừng bán luôn không?", // [0]
         "Đang auto bán ngọc huyền bí. Có muốn dừng bán luôn không?", // [1]
         "Đã hết thời gian bán đá", // [2]
         "tho.kim.hoan" // [3]
      };
      a = var21;
      long var8 = 719450220919496410L;
      long[] var14 = new long[2];
      int var11 = 0;
      String var12 = "ß¼W\u001f)\u0019\u001e\u001a¶yþ\u0082ãtÎ\u0011";
      int var13 = "ß¼W\u001f)\u0019\u001e\u001a¶yþ\u0082ãtÎ\u0011".length();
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
      c = new Integer[2];
      long var0 = 1033220796830123474L;
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "\u001a5nß¨Â+e\u0007\t\u0017ô\u0094ÚZ8\u0012ùF²³q\u0019\u00939· ¢G\u0003\u0093t#¯(h\u00043`\u0084\u00031\u0006\u00ad'KË×";
      int var5 = "\u001a5nß¨Â+e\u0007\t\u0017ô\u0094ÚZ8\u0012ùF²³q\u0019\u00939· ¢G\u0003\u0093t#¯(h\u00043`\u0084\u00031\u0006\u00ad'KË×".length();
      int var2 = 0;

      label49:
      while(true) {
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
                     d = var6;
                     e = new Long[8];
                     break label49;
                  }
                  break;
               default:
                  var27[var36] = var66;
                  if (var2 < var5) {
                     continue label49;
                  }

                  var4 = "(Ôqìµ/m³\u0000Ù\u0089Ll\u0094¾S";
                  var5 = "(Ôqìµ/m³\u0000Ù\u0089Ll\u0094¾S".length();
                  var2 = 0;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4711;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 25543) & 32767;
      if (e[var3] == null) {
         e[var3] = new Long(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var2) {
         throw new RuntimeException(var2);
      }
   }
}
