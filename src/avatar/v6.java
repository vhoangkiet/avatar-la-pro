package avatar;

final class v6 implements hm {
   private final _b O;
   private static final String[] a;

   v6(v var1, _b var2) {
      this.O = var2;
   }

   public final void l() {
      String[] var2 = a;
      _h.mt = this.O.p(var2[0], 1);
      wg var1;
      if ((var1 = this.O.C(var2[1])) != null) {
         var1.s(_h.mt == 0);
      }

   }

   static {
      String[] var5 = new String[]{
         "spinMode", // [0]
         "spinAngle" // [1]
      };
      a = var5;
   }
}
