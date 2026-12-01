package avatar;

import vn.lapro.GameMidlet;

public final class ww {
   private static final int[] X;
   private static final int[] p;
   private static final boolean[] u;
   private static final int[] L;
   private final r g;
   private final wa W = wa.Y();
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   public ww(r var1) {
      this.g = var1;
   }

   public final void y() {
      if (this.W.w) {
         cn var2;
         if ((var2 = dr.u()).k == -1) {
            this.W.w = false;
         } else {
            String[] var4 = a;
            h_.I(var4[1]);
            B();
            sleep(a(27055, 7985451517409229150L));
            this.R(var2);
            h_.I(var4[11]);
            sleep(a(23347, 6030956844661296075L));
            this.W.w = false;
            this.L();
         }
      }

      if (this.W.X) {
         B();
         sleep(a(28701, 6410431649306566881L));
         cn var5 = dr.u();

         for(int var3 = 0; var3 < 50; ++var3) {
            sleep(a(22192, 7795384725822588493L));
            sj.V().i(var5.u, 1);
         }

         sleep(a(25190, 4525690459094577821L));
         this.W.X = false;
         this.L();
      }

      if (this.W.U) {
         this.g();
      }

   }

   public final void L() {
      // $FF: Couldn't be decompiled
   }

   private static void B() {
      sr.S().B(13, -1);
      if (!qz.Z(13, a(15182, 6769245128500947900L))) {
         if (m9.r != -1) {
            qz.N();
         }

         _w.S().o = 1;
         sa.r().D(9);
         if (!qz.Z(13, a(32227, 2879379782998060310L))) {
            qz.N();
         }
      }

   }

   private void g() {
      if (m9.r != 13) {
         B();
         sleep(a(28701, 6410431649306566881L));
      }

      String[] var4 = a;
      h_.I(var4[3]);
      cn var1 = dr.u();
      int var2 = GameMidlet.a_m6.kQ[2] + GameMidlet.a_m6.k5;
      int var3 = GameMidlet.a_m6.kQ[0];
      if (var1.J == 15) {
         if (var3 < 12000) {
            vo.I(var4[6]);
            this.g.A(false);
         }

         sj.V().i(459, 1);
      } else if (var1.J == 16) {
         if (var2 < 2) {
            var4 = a;
            vo.I(var4[12]);
            this.g.A(false);
         }

         sj.V().i(460, 2);
      }

      h_.I(a[9]);
      sleep(a(25190, 4525690459094577821L));
      this.W.U = false;
      this.L();
   }

   private void R(cn var1) {
      int var2 = var1.k;
      int var3 = 0;

      int var10000;
      while(true) {
         if (var3 >= X.length) {
            var10000 = -1;
            break;
         }

         if (X[var3] == var2) {
            var10000 = var3;
            break;
         }

         ++var3;
      }

      var2 = var10000;
      if (var10000 != -1) {
         var3 = GameMidlet.a_m6.kQ[2] + GameMidlet.a_m6.k5;
         int var4 = GameMidlet.a_m6.kQ[0];
         if (!(u[var2] ? var3 >= p[var2] : var4 >= p[var2])) {
            String var8;
            if (u[var2]) {
               String[] var5 = a;
               var8 = var5[13];
            } else {
               var8 = a[14];
            }

            vo.I(var8);
            this.g.A(false);
         }

         sj.V().i(var1.k, L[var2]);
      }
   }

   static {
      String[] var13 = new String[]{
         "Tự động mua cần câu", // [0]
         "Đi mua cần câu nè!", // [1]
         "Tự động tìm chỗ ngồi phù hợp..", // [2]
         "Mua vé câu cá", // [3]
         "Unsupported fishing map: ", // [4]
         "Full Place", // [5]
         "Không đủ xu để mua vé câu cá lóc!", // [6]
         "Tự động dùng cần câu", // [7]
         "Không còn chỗ ngồi, đang đổi khu..", // [8]
         "Quay lại chỗ câu cá", // [9]
         "Tài khoản của bạn chưa đăng ký dịch vụ auto câu cá nên không thể sử dụng chức năng này!", // [10]
         "Quay lại chỗ câu cá", // [11]
         "Không đủ lượng để mua vé câu cá mập!", // [12]
         "Lượng còn quá ít! Không thể mua cần câu", // [13]
         "Xu còn quá ít! Không thể mua cần câu" // [14]
      };
      a = var13;
      long var0 = 7861353379445954510L;
      long[] var6 = new long[15];
      int var3 = 0;
      String var4 = "S×XAÂ\u0005£÷z\u0084¡þ®ÑôDD¸[·3õ\u0017ô>«`t®\u000e\u001a¡$\u0012à|c-Szm\u007f\u0018\u0006Àeã\u0088\u00017æ$m\u0098\u0011\u009d5ïN Rg´ÇCã\u0017\u0015\né\u008cë0è\u0013«\u0002fÛb\u0003Ë&çùö\u00adx:'å\u001f(©&,\u0017\u009a+8òËM²";
      int var5 = "S×XAÂ\u0005£÷z\u0084¡þ®ÑôDD¸[·3õ\u0017ô>«`t®\u000e\u001a¡$\u0012à|c-Szm\u007f\u0018\u0006Àeã\u0088\u00017æ$m\u0098\u0011\u009d5ïN Rg´ÇCã\u0017\u0015\né\u008cë0è\u0013«\u0002fÛb\u0003Ë&çùö\u00adx:'å\u001f(©&,\u0017\u009a+8òËM²".length();
      int var2 = 0;

      label44:
      while(true) {
         int var26 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var19 = var6;
         var26 = var3++;
         long var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var44 = -1;

         while(true) {
            long var54 = var36 ^ var0;
            switch (var44) {
               case 0:
                  var19[var26] = var54;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Long[15];
                     X = new int[]{442, 445, 446};
                     p = new int[]{12000, 30, 110};
                     u = new boolean[]{false, true, true};
                     L = new int[]{1, 2, 2};
                     break label44;
                  }
                  break;
               default:
                  var19[var26] = var54;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\u00020Ù2\u0092ÐÆ\u0099Jì¿\u0097`»\u001dÈ";
                  var5 = "\u00020Ù2\u0092ÐÆ\u0099Jì¿\u0097`»\u001dÈ".length();
                  var2 = 0;
            }

            var26 = var2;
            var2 += 8;
            var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var19 = var6;
            var26 = var3++;
            var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var44 = 0;
         }
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 4347) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }

   private static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var2) {
         throw new RuntimeException(var2);
      }
   }
}
