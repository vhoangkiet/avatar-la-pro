package avatar;

final class qt implements hm {
   private final _b G;
   private static final String[] a;

   qt(qp var1, _b var2) {
      this.G = var2;
   }

   public final void l() {
      String[] var4 = a;
      ed.y = this.G.c(var4[0], true);
      ed.J = this.G.c(var4[5], true);
      ed.n = this.G.c(var4[9], true);
      ed.P = this.G.c(var4[6], true);
      ed.b = this.G.c(var4[4], true);
      ed.X = this.G.c(var4[3], true);
      int var1;
      ed.K = (var1 = this.G.p(var4[8], 0)) == 1;
      ed.C = var1 == 2;
      var4 = a;
      r.j = (short)this.G.p(var4[1], r.j);
      e_.w = var1 == 1;
      ed.D();
      _b var10000 = this.G;
      String var10001;
      if (ed.y) {
         var4 = a;
         var10001 = var4[2];
      } else {
         var10001 = a[7];
      }

      String var3 = var10001;
      var10000.c = var3;
      if (var1 == 1 || var1 == 2) {
         var10000 = this.G;
         cy var2 = new cy(this, var1);
         var10000.u = var2;
      }

   }

   static {
      String[] var5 = new String[]{
         "farm", // [0]
         "delay", // [1]
         "Đã lưu cài đặt", // [2]
         "idleDim", // [3]
         "dragon", // [4]
         "love", // [5]
         "egg", // [6]
         "Bạn nên bật auto farm để đảm bảo có thể sử dụng được các chức năng khác!", // [7]
         "mode", // [8]
         "report" // [9]
      };
      a = var5;
   }
}
