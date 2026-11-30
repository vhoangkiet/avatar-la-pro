import javax.microedition.lcdui.Graphics;

public final class tr {
   public static boolean E;
   private static mr Q;
   private static int B;
   private static final mh[] J;
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   public static void e(Graphics var0) {
      if (vo.Z() && !(vo.GB instanceof _s) || vo.GB == _u.G || vo.GB == _h.W()) {
         G(var0);
      }

   }

   public static void S(Graphics var0) {
      G(var0);
   }

   public static boolean d() {
      return ed.X && System.currentTimeMillis() - vo.GC > a(31166, 3356970609418184699L);
   }

   public static void G(Graphics param0) {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var13 = new String[]{
         "label", // [0]
         " - KCX: ", // [1]
         "Hồ cá: ", // [2]
         " - LV: ", // [3]
         "xu - ", // [4]
         "Chuồng trại: ", // [5]
         "L - ", // [6]
         "LK", // [7]
         "Xu kiếm được: ", // [8]
         "Số câu đúng: ", // [9]
         ": ", // [10]
         "Farming: ", // [11]
         " + ", // [12]
         "counter", // [13]
         "Số dư : ", // [14]
         "Avatar MOD - LAPRO Community", // [15]
         "Số lần quay: ", // [16]
         "Tài khoản: ", // [17]
         "Cá mập: ", // [18]
         "number", // [19]
         "Số câu đúng: ", // [20]
         "Số cá: " // [21]
      };
      a = var13;
      long var0 = 5415312707223030755L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "\t\\e\t²Ù\"\u0080i6c\u0087Ó\u009eòÿ";
      int var5 = "\t\\e\t²Ù\"\u0080i6c\u0087Ó\u009eòÿ".length();
      int var2 = 0;

      label44:
      while(true) {
         int var26 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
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
                     c = new Long[4];
                     E = false;
                     J = new mh[15];
                     return;
                  }
                  break;
               default:
                  var19[var26] = var54;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\b¨éß )výe±TÌ\u0082}øØ";
                  var5 = "\b¨éß )výe±TÌ\u0082}øØ".length();
                  var2 = 0;
            }

            var26 = var2;
            var2 += 8;
            var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
            var19 = var6;
            var26 = var3++;
            var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var44 = 0;
         }
      }
   }

   private static kd a(kd var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24134) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
