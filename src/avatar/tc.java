package avatar;

public class tc implements hm {
   private final _b v;
   private static final String[] a;

   tc(kn var1, _b var2) {
      this.v = var2;
   }

   public final void l() {
      String[] var2 = a;
      int var1;
      if ((var1 = this.v.p(var2[1], 5)) <= 0) {
         var1 = 1;
      }

      kn.v = var1;
      var2 = a;
      String var3;
      if ((var3 = qu.Z(this.v.p(var2[0]), "\n", var2[2])).length() > 0) {
         kn.D = var3;
      }

      tn.b(a[3], kn.D);
      d9.d9_P().y(mp.Z[6]);
   }

   public tc() {
   }

   static {
      String[] var5 = new String[]{
         "text", // [0]
         "delay", // [1]
         "/n", // [2]
         "autochat" // [3]
      };
      a = var5;
   }
}
