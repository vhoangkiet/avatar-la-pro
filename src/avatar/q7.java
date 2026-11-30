package avatar;

public class q7 implements hm {
   private final _b M;
   private static final String[] a;

   q7(_b var1) {
      this.M = var1;
   }

   public final void l() {
      String[] var1 = a;
      e7.w = this.M.c(var1[4], true);
      _d.s8 = this.M.c(var1[3], false);
      _d.sn = this.M.c(var1[0], false);
      e7.W = this.M.c(var1[6], true);
      e7.a = this.M.c(var1[5], true);
      e7.G = this.M.c(var1[1], false);
      e7.e = this.M.p(var1[2], 5);
      e7.W();
   }

   public q7() {
   }

   static {
      String[] var5 = new String[]{
         "dropNhb", // [0]
         "delNhb", // [1]
         "interval", // [2]
         "dropKcx", // [3]
         "autosell", // [4]
         "delKcx", // [5]
         "resetTimer" // [6]
      };
      a = var5;
   }
}
