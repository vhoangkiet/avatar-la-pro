public class ko {
   public byte[] J;
   public int m;
   public boolean z;
   public kz H;
   private boolean S;
   private boolean t;
   private static final String[] a;

   public void V(boolean var1, vw var2) {
      this.z = var1;
      this.J();
      this.H.B(var1, var2);
   }

   public final int L() {
      return this.H.v();
   }

   public int j(int var1) {
      boolean var2 = _j.R();
      var1 += this.m;
      int var3;
      if (this.t) {
         var3 = var1 % this.J.length - (this.H.v() + 2);
         if (!var2) {
            return var1 - var3;
         }
      }

      var3 = var1 % this.J.length;
      return var1 - var3;
   }

   public int K(int var1) {
      return var1 + this.m;
   }

   public int E(byte[] param1, int param2, int param3, byte[] param4, int param5) {
      // $FF: Couldn't be decompiled
   }

   public int P(byte[] param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public final void J() {
      int var1 = 0;

      try {
         while(var1 < this.J.length) {
            this.J[var1] = 0;
            ++var1;
         }
      } catch (IllegalArgumentException var2) {
         throw a(var2);
      }

      this.m = 0;
      this.H.W();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var5 = new String[]{
         "output buffer too short", // [0]
         "data not block size aligned", // [1]
         "output buffer too short for doFinal()", // [2]
         "Can't have a negative input length!" // [3]
      };
      a = var5;
      return;
   }
}
