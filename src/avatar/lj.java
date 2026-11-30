package avatar;

final class lj implements hm {
   private final _b Y;
   private static final String[] a;

   lj(qp var1, _b var2) {
      this.Y = var2;
   }

   public final void l() {
      String[] var2 = a;
      wg var1;
      if ((var1 = this.Y.C(var2[1])) != null) {
         var1.T(qp.g(this.Y.p(var2[0], 0)));
      }

   }

   static {
      String[] var5 = new String[]{
         "mode", // [0]
         "detail" // [1]
      };
      a = var5;
   }
}
