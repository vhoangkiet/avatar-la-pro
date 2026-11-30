import javax.microedition.lcdui.Graphics;

public final class _s extends _j {
   private static boolean d;
   private static int oW;
   private static String ow;
   private static int oo;
   private static long s;
   private static long oe;
   private static boolean c;
   private static boolean Q;
   private static int oE;
   private static int G;
   private _j q;
   private int od = -1;
   private long Z;
   private String oc = "";
   private boolean a;
   private int w = -1;
   private boolean m;
   private boolean oa;
   private String oV = "";
   private String o = "";
   private String u = "";
   private int ox = b(11722, 1197744670195780357L);
   private boolean l;
   private int[] P;
   private String O = "";
   private String t = "";
   private String x = "";
   private long o1;
   private long L;
   private int b;
   private int oL;
   private int r;
   private int oj;
   private int W;
   private int A;
   private int f;
   private int e;
   private int S;
   private int oT;
   private int oi;
   private int I;
   private static final String[] cb;
   private static final long[] db;
   private static final Integer[] gb;
   private static final long[] hb;
   private static final Long[] ib;

   private _s(_j var1) {
      this.q = var1;
      String[] var2 = cb;
      super.X = new li(var2[43], 0);
      super.g = new li(d5.t ? var2[20] : cb[9], 2);
      super.J = new li(cx.dp, 1);
   }

   public static void j() {
      d5.H();
      _s var0 = new _s(vo.GB);
      long var1 = (long)vo.I();
      var0.o1 = var1;
      var0.L = var1;
      ks.p();
      ks.T();
      var0.T();
      var0.P();
   }

   public static void b() {
      ++oW;
   }

   public static boolean q(String param0) {
      // $FF: Couldn't be decompiled
   }

   private void T() {
      // $FF: Couldn't be decompiled
   }

   private void L() {
      // $FF: Couldn't be decompiled
   }

   public final void i() {
      // $FF: Couldn't be decompiled
   }

   public final void l() {
      // $FF: Couldn't be decompiled
   }

   public final void K(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public final void v(Graphics param1) {
      // $FF: Couldn't be decompiled
   }

   private int W(Graphics param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public final void y(Graphics var1) {
      this.v(var1);
      super.y(var1);
   }

   private static int c(String var0) {
      String var1;
      String var10000 = var1 = var0.toLowerCase();
      String[] var5 = cb;
      int var2;
      if ((var2 = var10000.indexOf(var5[25])) == -1) {
         var2 = var1.indexOf(var5[36]);
      }

      try {
         if (var2 == -1) {
            return -1;
         }
      } catch (NumberFormatException var11) {
         throw a(var11);
      }

      StringBuffer var12 = new StringBuffer();
      boolean var3 = false;
      var2 = var2;

      while(var2 < var0.length()) {
         char var4;
         char var14 = var4 = var0.charAt(var2);

         label59: {
            label58: {
               try {
                  if (var14 >= '0' && var4 <= '9') {
                     break label58;
                  }
               } catch (NumberFormatException var10) {
                  throw a(var10);
               }

               try {
                  if (var3) {
                     break;
                  }
                  break label59;
               } catch (NumberFormatException var9) {
                  var15 = var9;
                  boolean var10001 = false;
                  throw a(var15);
               }
            }

            var12.append(var4);
            var3 = true;
         }

         try {
            ++var2;
         } catch (NumberFormatException var8) {
            var15 = var8;
            boolean var16 = false;
            throw a(var15);
         }
      }

      try {
         if (var12.length() == 0) {
            return -1;
         }
      } catch (NumberFormatException var7) {
         throw a(var7);
      }

      try {
         return Integer.parseInt(var12.toString());
      } catch (NumberFormatException var6) {
         return -1;
      }
   }

   private static long[] i(String param0) {
      // $FF: Couldn't be decompiled
   }

   private static String d(long param0) {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var21 = new String[]{
         "10 ván gần nhất", // [0]
         "Auto: ", // [1]
         "Đang tự tải, chờ giây lát...", // [2]
         " giây", // [3]
         "Dừng auto", // [4]
         "Trạng thái ván chơi", // [5]
         "Xu: ", // [6]
         "Bật", // [7]
         "bệt", // [8]
         "Bắt đầu auto", // [9]
         "Cửa: ", // [10]
         " (", // [11]
         "AUTO TÀI XỈU", // [12]
         " (", // [13]
         "Thời gian chờ", // [14]
         "Tiền: ", // [15]
         "Xu kiếm được: --", // [16]
         "đặt", // [17]
         "Đã bật auto Tài Xỉu.", // [18]
         "Xu: --", // [19]
         "Dừng auto", // [20]
         "%)", // [21]
         "...", // [22]
         "Đã dừng auto Tài Xỉu.", // [23]
         "Còn ", // [24]
         "còn lại", // [25]
         "Bật", // [26]
         "Tắt", // [27]
         "Tài: ", // [28]
         "Tắt", // [29]
         "Cầu ", // [30]
         "Bắt đầu auto", // [31]
         "Thời gian chờ", // [32]
         "Chưa có dữ liệu ván Tài Xỉu", // [33]
         "%)", // [34]
         "Xu kiếm được: ", // [35]
         "thời gian", // [36]
         "Trạng thái ván chơi", // [37]
         "Cửa: ", // [38]
         "Auto: ", // [39]
         "Xỉu: ", // [40]
         "...", // [41]
         "Tiền: ", // [42]
         "Cài đặt", // [43]
         "Cầu: chưa rõ", // [44]
         "Bạn đã đặt: " // [45]
      };
      cb = var21;
      long var8 = 3156227575345443386L;
      long[] var14 = new long[10];
      int var11 = 0;
      String var12 = "Aô\u0088,\u000bGI³wd\nNïA\u0081+a¹×UUa¬\u0097\b}Ðº\u009cbù\r\u0014\u0017ÎÂK¢\u001eáí\u0096óós°\u008d\u0099\u00860¾m\u0002Â]ÂÇ\u0094d¹k¸\u0086µ";
      int var13 = "Aô\u0088,\u000bGI³wd\nNïA\u0081+a¹×UUa¬\u0097\b}Ðº\u009cbù\r\u0014\u0017ÎÂK¢\u001eáí\u0096óós°\u008d\u0099\u00860¾m\u0002Â]ÂÇ\u0094d¹k¸\u0086µ".length();
      int var10 = 0;

      label53:
      while(true) {
         int var34 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var34, var10).getBytes("ISO-8859-1");
         long[] var27 = var14;
         var34 = var11++;
         long var46 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
         byte var54 = -1;

         while(true) {
            long var65 = var46 ^ var8;
            switch (var54) {
               case 0:
                  var27[var34] = var65;
                  if (var10 >= var13) {
                     db = var14;
                     gb = new Integer[10];
                     long var0 = 3566895525589985705L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "mñ\u0090\u0001\u009c° XhqÆ\u001eo\u008c\u0091=\u0016\u009f*ALÿ*a";
                     int var5 = "mñ\u0090\u0001\u009c° XhqÆ\u001eo\u008c\u0091=\u0016\u009f*ALÿ*a".length();
                     int var2 = 0;

                     do {
                        var34 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                        var34 = var3++;
                        var65 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        var54 = -1;
                        var6[var34] = var65;
                     } while(var2 < var5);

                     hb = var6;
                     ib = new Long[3];
                     ow = "";
                     oo = -1;
                     return;
                  }
                  break;
               default:
                  var27[var34] = var65;
                  if (var10 < var13) {
                     continue label53;
                  }

                  var12 = "B\u008fM\u0014\u001eÊ\b§Âõu\"A×74";
                  var13 = "B\u008fM\u0014\u001eÊ\b§Âõu\"A×74".length();
                  var10 = 0;
            }

            var34 = var10;
            var10 += 8;
            var15 = var12.substring(var34, var10).getBytes("ISO-8859-1");
            var27 = var14;
            var34 = var11++;
            var46 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
            var54 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9932;
      if (gb[var3] == null) {
         gb[var3] = new Integer((int)(db[var3] ^ var1));
      }

      return gb[var3];
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 19982) & 32767;
      if (ib[var3] == null) {
         ib[var3] = new Long(hb[var3] ^ var1);
      }

      return ib[var3];
   }
}
