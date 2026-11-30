package avatar;

public final class uf implements hm {
   private static final String[] a;

   public final void l() {
      long var1;
      t6 var3 = vu.Q(var1 = System.currentTimeMillis());

      try {
         String[] var4 = a;
         vu.k(var4[2], var4[0], var3, new g(this, var1));
      } catch (Exception var5) {
         vo.I(a[1]);
      }
   }

   static {
      String[] var5 = new String[]{
         "getFishing", // [0]
         "Có lỗi xảy ra!", // [1]
         "_getFishing" // [2]
      };
      a = var5;
   }
}
