package avatar;

final class kw implements hm {
   private final int t;
   private final byte s;
   private final int p;

   public kw(int var1, int var2, byte var3) {
      this.p = var1;
      this.t = var2;
      this.s = var3;
   }

   public final void l() {
      if (!_c._c_R().Z(this.t + "-" + this.s + "-" + this.p)) {
         sa.r().F(this.t, this.s, this.p);
         (new StringBuffer()).append(this.t).append("-").append(this.s).append("-").append(this.p).toString();
      }

   }
}
