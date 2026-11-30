package avatar;

public final class s6 implements hm {
   private static final String[] a;

   public final void l() {
      long var1;
      t6 var3 = vu.Q(var1 = System.currentTimeMillis());

      try {
         String[] var4 = a;
         vu.k(var4[0], var4[1], var3, new qo(this, var1));
      } catch (Exception var5) {
         vo.I(a[2]);
      }
   }

   static {
      String[] var5 = new String[]{
         "_getPeriodCaptcha", // [0]
         "getPeriodCaptcha", // [1]
         "Có lỗi xảy ra!" // [2]
      };
      a = var5;
   }
}
