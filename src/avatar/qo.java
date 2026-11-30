package avatar;

final class qo implements q4 {
   private final long X;
   private static final String[] a;

   qo(s6 var1, long var2) {
      this.X = var2;
   }

   public final void T(String var1) {
      try {
         String[] var2 = a;
         t6 var4;
         (var4 = vu.d(var2[2], var1)).toString();
         if (!vu.b(var4, this.X)) {
            vo.I(var2[0]);
         } else {
            vo.I(var4.Q(a[1]));
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public final void J() {
      vo.I(a[3]);
   }

   static {
      String[] var5 = new String[]{
         "Có lỗi xảy ra!", // [0]
         "message", // [1]
         "_getPeriodCaptcha", // [2]
         "Kết nối thất bại hãy kiểm tra lại internet" // [3]
      };
      a = var5;
   }
}
