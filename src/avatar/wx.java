package avatar;

import java.util.Vector;

public final class wx implements hm {
   public static boolean i;
   private int O;
   public static boolean D;
   public static String[] L;
   public static String Z;
   public static boolean A;
   public static int K;
   public static String T;
   public static boolean I;
   public static final Vector h;
   public static boolean n;
   public static boolean X;
   public static String x;
   public static int d;
   private static final String[] b;
   private static final long[] a;
   private static final Integer[] c;

   public wx(int var1) {
      this.O = var1;
   }

   public final void l() {
      // $FF: Couldn't be decompiled
   }

   private void K() {
      boolean var1 = _j.c();
      String[] var8 = b;
      _b var2 = _b.v(var8[22]);
      String[] var10000;
      if (Z == null) {
         var10000 = new String[0];
      } else {
         c2.X();
         String var4 = ";";
         String var3 = Z;
         Vector var5 = new Vector();
         if (!var3.endsWith(var4)) {
            var3 = var3 + var4;
         }

         int var6 = 0;
         int var7 = var3.indexOf(var4);

         Vector var17;
         label70: {
            while(var7 != -1) {
               var17 = var5;
               if (!var1) {
                  break label70;
               }

               var5.addElement(var3.substring(var6, var7));
               var6 = var7 + var4.length();
               var7 = var3.indexOf(var4, var6);
               if (!var1) {
                  break;
               }
            }

            var17 = var5;
         }

         String[] var13 = new String[var17.size()];
         var5.copyInto(var13);
         var10000 = var13;
      }

      String[] var9 = var10000;
      boolean var10 = false;
      int var12 = 0;

      label59: {
         while(true) {
            if (var12 < var9.length) {
               var10000 = var9;
               if (!var1) {
                  break;
               }

               if (var9[var12].length() > 0) {
                  var10 = true;
                  if (!var1) {
                     ++var12;
                     if (var1) {
                        continue;
                     }
                  }
               } else {
                  ++var12;
                  if (var1) {
                     continue;
                  }
               }
            }

            if (!var10) {
               break label59;
            }

            var8 = b;
            var2.A(var8[20]);
            var12 = 0;
            if (var12 >= var9.length) {
               break label59;
            }

            var10000 = var9;
            break;
         }

         while(true) {
            if (var10000[var12].length() > 0) {
               String var10001 = var9[var12];
               StringBuffer var10002 = new StringBuffer();
               var8 = b;
               var2.v(var10001, var10002.append(var8[2]).append(var12).toString(), h.contains(var9[var12]));
            }

            ++var12;
            if (!var1 || var12 >= var9.length) {
               break;
            }

            var10000 = var9;
         }
      }

      var8 = b;
      var2.A(var8[14]);
      var2.v(var8[5], var8[16], n);
      var2.v(x, var8[4], X);
      var2.v(var8[10], var8[15], I);
      var2.A(var8[3]);
      var2.f(var8[24], var8[23], 2500, 6000, 500, K, var8[11]);
      q1 var11 = new q1(this, var2, var9);
      var2.l = var11;
      var2.y();
   }

   private static void D(String var0) {
      StringBuffer var10000 = new StringBuffer();
      String[] var1 = b;
      String var2;
      vo.B(var2 = var10000.append(var1[18]).append(var0).append(var1[21]).toString());
      vo.I(var2);
   }

   static void y(wx var0, _b var1, String[] var2) {
      String[] var5 = var2;
      _b var4 = var1;
      String[] var3 = b;
      n = var1.c(var3[6], n);
      X = var1.c(var3[8], X);
      I = var1.c(var3[12], I);

      for(int var6 = 0; var6 < var5.length; ++var6) {
         if (var5[var6].length() != 0) {
            StringBuffer var10001 = new StringBuffer();
            var3 = b;
            if (var4.c(var10001.append(var3[1]).append(var6).toString(), true)) {
               if (!h.contains(var5[var6])) {
                  h.addElement(var5[var6]);
               }
            } else {
               h.removeElement(var5[var6]);
            }
         }
      }

      K = var4.p(b[25], K);
   }

   static {
      int var17 = 0;

      String[] var13 = new String[]{
         "auto đánh boss", // [0]
         "npc", // [1]
         "npc", // [2]
         "Thông số", // [3]
         "rotate", // [4]
         "Auto đánh boss", // [5]
         "boss", // [6]
         "NPC Shortcut", // [7]
         "rotate", // [8]
         "auto use rotate code", // [9]
         "Tự kết nối lại", // [10]
         "ms", // [11]
         "autoLogin", // [12]
         "Vào khu trống", // [13]
         "Auto", // [14]
         "autoLogin", // [15]
         "boss", // [16]
         "Báo danh sự kiện", // [17]
         "Bạn đã khởi động chức năng ", // [18]
         "Bạn nên tắt auto tìm npc trước khi thực hiện các thao tác khác nhé", // [19]
         "Tìm NPC nào?", // [20]
         ". Auto này sẽ chặn hết tất cả thông báo cho đến khi bạn tắt auto tìm npc!. Bạn nên tắt auto tìm npc trước khi thực hiện các thao tác khác nhé", // [21]
         "Cài đặt event", // [22]
         "roam", // [23]
         "Delay chuyển khu", // [24]
         "roam", // [25]
         "Auto tìm npc" // [26]
      };
      b = var13;
      long var0 = 5045424608479513222L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "vÙ52`È\u007f\u0015mú\u0083$gBØ\u0004";
      int var5 = "vÙ52`È\u007f\u0015mú\u0083$gBØ\u0004".length();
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
                     a = var6;
                     c = new Integer[4];
                     h = new Vector();
                     n = false;
                     X = false;
                     x = "";
                     d = 0;
                     break label44;
                  }
                  break;
               default:
                  var19[var26] = var54;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\u008cîÖ\u008b\u0085Á\u0017ïË} yÚu|!";
                  var5 = "\u008cîÖ\u008b\u0085Á\u0017ïË} yÚu|!".length();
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28819;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return c[var3];
   }
}
