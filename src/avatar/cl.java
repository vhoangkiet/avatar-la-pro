package avatar;

final class cl implements hm {
   private static final String[] a;

   public final void l() {
      q5[] var2 = new q5[4];
      boolean var10000 = _j.R();
      int var3 = 0;
      boolean var1 = var10000;

      while(true) {
         if (var3 < 4) {
            var2[var3] = new q5();
            if (var1) {
               break;
            }

            ++var3;
            if (!var1) {
               continue;
            }
         }

         var2[0].c(0);
         var2[1].c(2);
         var2[2].c(2);
         var2[3].c(0);
         break;
      }

      String[][] var6 = new String[4][];
      String[] var10003 = new String[2];
      String[] var4 = a;
      var10003[0] = var4[4];
      var10003[1] = "";
      var6[0] = var10003;
      var6[1] = new String[]{var4[0], ""};
      var6[2] = new String[]{var4[2], var4[1]};
      var6[3] = new String[]{var4[3], var4[6]};
      String[][] var5 = var6;
      _a.S().t(var2, var4[5], var5, new li(cx.J8, new p(var2)));
      vo.E = _a.S();
   }

   static {
      String[] var5 = new String[]{
         "Mật khẩu:", // [0]
         "mật khẩu:", // [1]
         "Nhập lại", // [2]
         "Số di động", // [3]
         "Tên:", // [4]
         "Đăng Ký", // [5]
         "hoặc email:" // [6]
      };
      a = var5;
   }
}
