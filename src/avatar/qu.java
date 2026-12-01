package avatar;

import java.util.Vector;

public final class qu {
   public static final String[] X;
   public static final String[] A;
   public static final String[] Q;
   public static final String[] m;
   public static final String[] Y;
   public static final String[] O;
   public static final String[] x;
   public static final String[] W;
   public static final String[] b;
   public static final String[] Z;
   public static final String[] D;
   public static final String[] L;
   public static final String[] U;
   public static final String[] V;
   public static final String[] F;
   public static final String[] S;
   public static final String[] k;
   public static final String[] c;
   public static final String[] G;
   private static final String[] t;

   public static String[] E(String var0, String var1) {
      Vector var2 = new Vector();
      String var3 = var1;
      if (!var0.endsWith(var1)) {
         var0 = var0 + var1;
      }

      int var4 = 0;

      for(int var5 = var0.indexOf(var1); var5 != -1; var5 = var0.indexOf(var3, var4)) {
         var2.addElement(var0.substring(var4, var5));
         var4 = var5 + var3.length();
      }

      String[] var1arr = new String[var2.size()];
      var2.copyInto(var1arr);
      return var1arr;
   }

   public static String Z(String var0, String var1, String var2) {
      int var4 = 0;
      boolean var10000 = _j.R();
      StringBuffer var6 = new StringBuffer();
      boolean var3 = var10000;
      StringBuffer var7 = null;

      while(true) {
         int var5;
         if ((var5 = var0.indexOf(var1, var4)) != -1) {
            var6.append(var0.substring(var4, var5));
            var7 = var6;
            if (var3) {
               break;
            }

            var6.append(var2);
            var4 = var5 + var1.length();
            if (!var3) {
               continue;
            }
         }

         var6.append(var0.substring(var4));
         var7 = var6;
         break;
      }

      return var7.toString();
   }

   public static String v(boolean var0) {
      if (var0) {
         String[] var1 = t;
         return var1[79];
      } else {
         return t[64];
      }
   }

   public static String R(String var0) {
      StringBuffer var2 = new StringBuffer();
      boolean var10000 = _j.c();
      int var3 = 0;
      boolean var1 = var10000;
      String var4;

      while(true) {
         if (var3 < var0.length()) {
            var4 = var0;
            if (!var1) {
               break;
            }

            if (var0.charAt(var3) >= '0' && var0.charAt(var3) <= '9') {
               var2.append(var0.charAt(var3));
            }

            ++var3;
            if (var1) {
               continue;
            }
         }

         var4 = var2.toString();
         break;
      }

      return var4;
   }

   public static void I() {
      new qu();
   }

   static {
      int var4 = 0;
      int var7 = 0;

      String[] var5 = new String[]{
         "đã đầy, bạn không thể mua thêm", // [0]
         "Khu mua mồi", // [1]
         "Báo danh hằng ngày: ", // [2]
         "Bỏ hết NHB", // [3]
         "Khu mua sắm", // [4]
         "Khu cá mập", // [5]
         "Auto chat", // [6]
         "Số cá câu được: ", // [7]
         "Bạn cần thẻ quay số miễn phí", // [8]
         "Chặn mời oẳn tù xì: ", // [9]
         "Danh sách lệnh chat", // [10]
         "Thời gian về farm", // [11]
         "Cài đặt auto", // [12]
         "Fishing Rod", // [13]
         "Vì lý do nào đó mà không thể chuyển khu được\nCó thể do game lag hoặc khu đầy!", // [14]
         "pharaoh", // [15]
         "Bến xe công viên", // [16]
         "Bán hết", // [17]
         "nu.hoang", // [18]
         "Khu mặt trời", // [19]
         "Bỏ hết bột magic", // [20]
         "Để dùng auto hôn, bạn cần chỉ vào người đó trước", // [21]
         "chức năng nhận đồ ngày", // [22]
         "Vật nuôi", // [23]
         "Khu giải trí", // [24]
         "ô trống trong rương để tiến hành câu cá", // [25]
         "Khu bên phải mặt trời", // [26]
         "Bán vật nuôi", // [27]
         "Chăm sóc smart", // [28]
         "Nhà bếp", // [29]
         "Bật", // [30]
         "Khu sinh thái", // [31]
         "Unikey: ", // [32]
         "Cây trồng", // [33]
         "nhận được một ngọc huyền bí", // [34]
         "cần sử dụng mồi câu để câu cá", // [35]
         "Event Support", // [36]
         "Bán rùa", // [37]
         "Thường", // [38]
         "Telex", // [39]
         "Khu thú nuôi", // [40]
         "Cài đặt", // [41]
         "lai.buon", // [42]
         "Khu clan", // [43]
         "Khu ăn xin trái", // [44]
         "Rương đồ", // [45]
         "Bỏ hết KCX", // [46]
         "Khu cá rô", // [47]
         "Đóng băng mũi tên: ", // [48]
         "Bán trâu", // [49]
         "Công viên", // [50]
         "Bán heo", // [51]
         "VNI", // [52]
         "Số kim cương: ", // [53]
         "Thu tim nhà đôi: ", // [54]
         "Auto hôn", // [55]
         "Tự bỏ KCX: ", // [56]
         "Chặn thông báo trắng: ", // [57]
         "Giữ cần câu VIP/Sắt: ", // [58]
         "Cửa hàng", // [59]
         "Thu nông phẩm", // [60]
         "Bán đá", // [61]
         "tho.kim.hoan", // [62]
         "3 ô trống trong rương", // [63]
         "Tắt", // [64]
         "Bỏ hết mồi", // [65]
         "Khu ngoại ô", // [66]
         "Tự bỏ kim cương: ", // [67]
         "nhận được một kim cương xanh", // [68]
         "Khu cô giáo", // [69]
         "Bán bò", // [70]
         "mời bạn chơi oẳn tù xì", // [71]
         "Khu saitama", // [72]
         "Bán cá", // [73]
         "Bán vịt", // [74]
         "Khu tiệc cưới", // [75]
         "của bạn đã đầy", // [76]
         "Bán gà", // [77]
         "Tự bỏ NHB: ", // [78]
         "Bật", // [79]
         "Khu ăn xin phải", // [80]
         "Tự động xoá đồ ngày: ", // [81]
         "Smart auto", // [82]
         "Tắt", // [83]
         "Đã tắt auto hôn", // [84]
         "Lệnh chuyển khu:\nk + số khu VD: k1,k2,k3\n\n\nLệnh chuyển map:\nm + số map VD: m1,m2,m3\n\n\nRotate Command: \nr + mã rotate VD: r25", // [85]
         "Thời gian về farm (phút)", // [86]
         "Đã bật auto hôn", // [87]
         "Khu cá lóc", // [88]
         "Bán cừu", // [89]
         "Khu hồ nước", // [90]
         "Auto chơi: ", // [91]
         "Bạn không đủ tiền" // [92]
      };
      t = var5;
      String[] var11 = new String[5];
      String[] var9 = t;
      var11[0] = var9[28];
      var11[1] = var9[33];
      var11[2] = var9[23];
      var11[3] = var9[59];
      var11[4] = var9[29];
      X = var11;
      A = new String[]{var9[82], var9[30], var9[83], var9[41], var9[11], var9[2], var9[54], var9[86]};
      Q = new String[]{var9[16], var9[19], var9[40], var9[75], var9[43], var9[69], var9[90], var9[44], var9[80], var9[72], var9[26]};
      m = new String[]{var9[50], var9[31], var9[4], var9[24], var9[66]};
      Y = new String[]{var9[1], var9[47], var9[88], var9[5]};
      O = new String[]{var9[55], var9[21], var9[87], var9[84]};
      x = new String[]{var9[73], var9[77], var9[74], var9[70], var9[51], var9[89], var9[49], var9[17], var9[37]};
      W = new String[]{var9[27], var9[60]};
      b = new String[]{var9[32], var9[38], var9[39], var9[52]};
      Z = new String[]{var9[42], var9[15], var9[18], var9[62]};
      D = new String[]{var9[71], var9[9], var9[57]};
      L = new String[]{var9[10], var9[85]};
      U = new String[]{var9[7], var9[35], var9[0], var9[14], var9[25], var9[53], var9[67], var9[48]};
      V = new String[]{var9[46], var9[3], var9[65], var9[20]};
      F = new String[]{var9[91], var9[61], var9[45], var9[6], var9[12]};
      S = new String[]{var9[56], var9[78]};
      k = new String[]{var9[76], var9[68], var9[34]};
      c = new String[]{var9[63], var9[92], var9[8], var9[22], var9[81], var9[58], var9[13]};
      G = new String[]{var9[36]};
   }
}
