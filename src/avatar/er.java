package avatar;

final class er implements hm {
   private final _b J;
   private static final String[] a;

   er(v var1, _b var2) {
      this.J = var2;
   }

   public final void l() {
      String[] var2 = a;
      _h.Q = this.J.p(var2[0], 400);
      _h.mt = this.J.p(var2[2], 1);
      int var1;
      if ((var1 = this.J.p(var2[3], 0)) < 0) {
         var1 = 0;
      }

      if (var1 > 179) {
         var1 = 179;
      }

      _h.d = var1;
      _h.m = (var1 = this.J.p(a[1], 0)) < 0 ? 0 : var1;
   }

   static {
      String[] var5 = new String[]{
         "delayWheel", // [0]
         "maxSpins", // [1]
         "spinMode", // [2]
         "spinAngle" // [3]
      };
      a = var5;
   }
}
