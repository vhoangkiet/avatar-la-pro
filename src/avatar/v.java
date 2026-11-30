package avatar;

public final class v implements hm {
   private static final String[] a;

   public final void l() {
      String[] var4 = a;
      _b var1;
      (var1 = _b.v(var4[3])).y(var4[14], var4[5], 50, 1000, 50, _h.Q, var4[9], (hm)null);
      var1.r(var4[13], var4[0], new String[]{var4[2], var4[7], var4[8]}, _h.mt, new v6(this, var1));
      var1.Y(var4[10], var4[6], _h.d, (hm)null);
      var1.Y(var4[11], var4[4], _h.m, (hm)null);
      var1.C(var4[1]).s(_h.mt == 0);
      String var3 = a[12];
      var1.c = var3;
      er var5 = new er(this, var1);
      var1.l = var5;
      var1.y();
   }

   static {
      String[] var5 = new String[]{
         "spinMode", // [0]
         "spinAngle", // [1]
         "1 góc", // [2]
         "Cài đặt quay số", // [3]
         "maxSpins", // [4]
         "delayWheel", // [5]
         "spinAngle", // [6]
         "Ngẫu nhiên", // [7]
         "Tuyến tính", // [8]
         "ms", // [9]
         "Góc quay", // [10]
         "Số lần quay", // [11]
         "Đã lưu cài đặt", // [12]
         "Chế độ quay", // [13]
         "Delay" // [14]
      };
      a = var5;
   }
}
