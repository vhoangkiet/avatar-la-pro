package avatar;

final class w3 implements hm {
   private final _b K;
   private static final String[] a;

   w3(me var1, _b var2) {
      this.K = var2;
   }

   public final void l() {
      String[] var2 = a;
      int var1;
      d5.K = (var1 = this.K.p(var2[8], 0)) < 0 ? 0 : (var1 >= d5.W.length ? 0 : var1);
      var2 = a;
      d5.p = (var1 = this.K.p(var2[7], 1)) < 0 ? 0 : (var1 >= d5.z.length ? 0 : var1);
      var2 = a;
      d5.E = (var1 = this.K.p(var2[3], 10000)) < 0 ? 0 : var1;
      var2 = a;
      d5.G = (var1 = this.K.p(var2[0], 3)) < 2 ? 2 : var1;
      var2 = a;
      d5.Q = (var1 = this.K.p(var2[6], 0)) < 0 ? 0 : var1;
      var2 = a;
      d5.w = (var1 = this.K.p(var2[2], 0)) < 0 ? 0 : var1;
      var2 = a;
      d5.o = (var1 = this.K.p(var2[1], 0)) < 0 ? 0 : var1;
      var2 = a;
      d5.M = (var1 = this.K.p(var2[4], 200)) < 100 ? 100 : (var1 > 1000 ? 1000 : var1);
      boolean var3 = d5.t;
      if ((d5.t = this.K.p(a[5], var3 ? 1 : 0) != 0) && !var3) {
         ks.F();
      }

      d5.w();
   }

   static {
      String[] var5 = new String[]{
         "streakMin", // [0]
         "maxRounds", // [1]
         "takeProfit", // [2]
         "betAmount", // [3]
         "martMultPct", // [4]
         "enabled", // [5]
         "stopLoss", // [6]
         "moneyMode", // [7]
         "sideMode" // [8]
      };
      a = var5;
   }
}
