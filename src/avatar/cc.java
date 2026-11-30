package avatar;

final class cc implements hm {
   private final cn P;
   private final _b n;
   private static final String[] a;

   cc(cn var1, _b var2) {
      this.P = var1;
      this.n = var2;
   }

   public final void l() {
      String[] var1 = a;
      this.P.Z(this.n.p(var1[4], 0));
      this.P.U(this.n.p(var1[2], 0));
      this.P.i(this.n.p(var1[1], 0));
      this.P.A = this.n.p(var1[0], 0) == 1;
      var1 = a;
      this.P.S = this.n.c(var1[5], true);
      this.P.H = this.n.c(var1[3], false);
      this.P.r();
   }

   static {
      String[] var5 = new String[]{
         "diamond", // [0]
         "bait", // [1]
         "rod", // [2]
         "keepYellow", // [3]
         "zone", // [4]
         "ticket" // [5]
      };
      a = var5;
   }
}
