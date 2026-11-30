package avatar;

final class kc implements hm {
   private static final String[] a;

   kc(qp var1) {
   }

   public final void l() {
      o.D();
      String[] var4 = a;
      _b var1;
      (var1 = _b.v(var4[29])).o(var4[17], var4[11], o.E, (hm)null);
      var1.o(var4[27], var4[8], o.k, (hm)null);
      var1.o(var4[24], var4[21], o.M, (hm)null);
      var1.o(var4[3], var4[14], o.j, (hm)null);
      var1.o(var4[4], var4[23], o.G, new kx(var1));
      var1.o(var4[5], var4[19], o.g, false);
      var1.o(var4[28], var4[7], o.Q, false);
      var1.o(var4[22], var4[0], o.P, false);
      var1.o(var4[26], var4[16], o.b, false);
      var1.Y(var4[2], var4[18], o.F, (hm)null);
      var1.m(var4[1], var4[13]);
      var1.m(var4[25], var4[12]);
      var1.m(var4[6], var4[10]);
      var1.m(var4[15], var4[9]);
      String var3 = var4[20];
      var1.c = var3;
      si var5 = new si(var1);
      var1.l = var5;
      var1.y();
   }

   static {
      String[] var5 = new String[]{
         "fishList", // [0]
         "plantList", // [1]
         "Ngưỡng tích trữ (áp dụng tất cả)", // [2]
         "Nấu ăn", // [3]
         "Tích nông sản", // [4]
         "Cây trồng (id:số lượng,...)", // [5]
         "fishList", // [6]
         "animalList", // [7]
         "buyAnimals", // [8]
         "cook", // [9]
         "buyFish", // [10]
         "plant", // [11]
         "buyAnimals", // [12]
         "plant", // [13]
         "cook", // [14]
         "cookList", // [15]
         "cookList", // [16]
         "Trồng cây", // [17]
         "threshold", // [18]
         "plantList", // [19]
         "Đã lưu cài đặt", // [20]
         "buyFish", // [21]
         "Cá (id:số lượng,...)", // [22]
         "stockpile", // [23]
         "Hồ cá", // [24]
         "animalList", // [25]
         "Món ăn (id:số lượng...)", // [26]
         "Mua vật nuôi", // [27]
         "Vật nuôi (id:số lượng,...)", // [28]
         "Cài đặt Auto farm" // [29]
      };
      a = var5;
   }
}
