package avatar;

public final class vq {
   private static final String[] i;
   private static final String[] b;

   private vq() {
   }

   public static void z() {
      e7.N();
      String[] var3 = b;
      _b var0;
      (var0 = _b.v(var3[14])).o(i[0], var3[4], e7.w, (hm)null);
      var0.o(i[1], var3[5], _d.s8, (hm)null);
      var0.o(i[2], var3[12], _d.sn, (hm)null);
      var0.o(i[3], var3[0], e7.W, (hm)null);
      var0.o(i[4], var3[10], e7.a, (hm)null);
      var0.o(i[5], var3[15], e7.G, (hm)null);
      var0.Y(var3[13], var3[2], e7.e, (hm)null);
      String var2 = var3[9];
      var0.c = var2;
      q7 var4 = new q7(var0);
      var0.l = var4;
      var0.y();
   }

   static {
      String[] var5 = new String[]{
         "resetTimer", // [0]
         "Bỏ KCX nếu ko bán được", // [1]
         "interval", // [2]
         "Tự động đi bán KCX + NHB", // [3]
         "autosell", // [4]
         "dropKcx", // [5]
         "Bỏ NHB nếu ko bán được", // [6]
         "Bỏ hẳn NHB", // [7]
         "Bỏ hẳn KCX", // [8]
         "Đã lưu cài đặt", // [9]
         "delKcx", // [10]
         "Đếm lại time khi bán được đá", // [11]
         "dropNhb", // [12]
         "Thời gian bán", // [13]
         "Chi tiết Auto KC", // [14]
         "delNhb" // [15]
      };
      b = var5;
      String[] var11 = new String[6];
      String[] var9 = b;
      var11[0] = var9[3];
      var11[1] = var9[8];
      var11[2] = var9[7];
      var11[3] = var9[11];
      var11[4] = var9[1];
      var11[5] = var9[6];
      i = var11;
   }
}
