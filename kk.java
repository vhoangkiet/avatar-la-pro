public final class kk extends ko {
   private m1 T;
   private static final String[] b;

   private kk(kz var1, m1 var2) {
      super.H = var1;
      this.T = var2;
      super.J = new byte[var1.v()];
      super.m = 0;
   }

   public kk(kz var1) {
      this(var1, new m1());
   }

   public final void V(boolean var1, vw var2) {
      super.z = var1;
      this.J();
      if (var2 instanceof dv) {
         var2 = var2;
         super.H.B(var1, (vw)null);
      } else {
         super.H.B(var1, var2);
      }
   }

   public final int K(int param1) {
      // $FF: Couldn't be decompiled
   }

   public final int j(int var1) {
      int var2;
      int var4;
      int var10000 = var2 = (var4 = var1 + super.m) % super.J.length;

      try {
         if (var10000 == 0) {
            return var4 - super.J.length;
         }
      } catch (IllegalArgumentException var3) {
         throw b(var3);
      }

      return var4 - var2;
   }

   public final int E(byte[] param1, int param2, int param3, byte[] param4, int param5) {
      // $FF: Couldn't be decompiled
   }

   public final int P(byte[] param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private static IllegalArgumentException b(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var5 = new String[]{
         "last block incomplete in decryption", // [0]
         "Can't have a negative input length!", // [1]
         "output buffer too short", // [2]
         "output buffer too short" // [3]
      };
      b = var5;
      return;
   }
}
