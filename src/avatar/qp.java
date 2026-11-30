package avatar;

public final class qp implements hm {
   private static final String[] A;
   private static final String[] p;
   private static final String[] c;

   public final void l() {
      ed.U();
      String[] var4 = c;
      _b var1;
      _b var10000 = var1 = _b.v(var4[30]);
      String var3 = var4[25];
      var10000.W = var3;
      StringBuffer var10001 = (new StringBuffer()).append(var4[5]);
      String var10002;
      if (!r.V) {
         var10002 = var4[2];
      } else if (ed.K) {
         var4 = c;
         var10002 = var4[3];
      } else if (ed.C) {
         var4 = c;
         var10002 = var4[12];
      } else {
         var4 = c;
         var10002 = var4[0];
      }

      var1.A(var10001.append(var10002).toString());
      var4 = c;
      var1.r(var4[32], var4[26], p, ed.K ? 1 : (ed.C ? 2 : 0), new lj(this, var1));
      var4 = c;
      var1.A(var4[18]);
      var1.o(A[0], var4[23], ed.y, (hm)null);
      var1.o(A[1], var4[8], ed.J, (hm)null);
      var1.o(A[2], var4[17], ed.n, (hm)null);
      var1.o(A[3], var4[19], ed.P, (hm)null);
      var1.o(A[4], var4[16], ed.b, (hm)null);
      var1.o(var4[21], var4[13], ed.X, (hm)null);
      var1.Y(var4[31], var4[7], r.j, (hm)null);
      var1.m(var4[9], var4[22]);
      var1.i(var4[1], new kc(this));
      var1.i(var4[11], new te(this));
      qt var5 = new qt(this, var1);
      var1.l = var5;
      var1.y();
   }

   static String g(int var0) {
      if (var0 == 1) {
         String[] var2 = c;
         return var2[20];
      } else if (var0 == 2) {
         String[] var1 = c;
         return var1[10];
      } else {
         return c[14];
      }
   }

   static void o(int var0) {
      if (var0 == 1) {
         vq.z();
      } else if (var0 == 2) {
         q_.l();
      } else {
         vo.I(c[33]);
      }
   }

   static {
      String[] var5 = new String[]{
         "Đang chạy Auto Farm", // [0]
         "Cài đặt Auto farm", // [1]
         "Đang dừng", // [2]
         "Đang chạy Auto KC", // [3]
         "Auto câu cá", // [4]
         "Trạng thái: ", // [5]
         "Auto chăm farm", // [6]
         "delay", // [7]
         "love", // [8]
         "delay", // [9]
         "Cài đặt Auto câu cá", // [10]
         "Lưu ý", // [11]
         "Đang chạy Auto Fish", // [12]
         "idleDim", // [13]
         "Cài đặt chi tiết", // [14]
         "Auto luyện rồng", // [15]
         "dragon", // [16]
         "report", // [17]
         "Farm", // [18]
         "egg", // [19]
         "Cài đặt Auto kim cương", // [20]
         "Tối màn hình khi rảnh", // [21]
         "farm", // [22]
         "farm", // [23]
         "Auto thu tim", // [24]
         "auto_config", // [25]
         "mode", // [26]
         "Auto ấp trứng", // [27]
         "Auto báo danh nông trại", // [28]
         "Auto KC", // [29]
         "Cài đặt Auto", // [30]
         "Tự về nông trại sau", // [31]
         "Mode", // [32]
         "Hãy chọn Auto kim cương hoặc Auto câu cá trước", // [33]
         "Tắt" // [34]
      };
      c = var5;
      String[] var11 = new String[5];
      String[] var9 = c;
      var11[0] = var9[6];
      var11[1] = var9[24];
      var11[2] = var9[28];
      var11[3] = var9[27];
      var11[4] = var9[15];
      A = var11;
      p = new String[]{var9[34], var9[29], var9[4]};
   }
}
