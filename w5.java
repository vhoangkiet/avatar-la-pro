final class w5 implements Runnable {
   private final w9 d;
   private static final String a;
   private static final long b;

   w5(w9 var1) {
      this.d = var1;
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   private void l(hj var1) {
      byte var2 = var1.A.readByte();
      this.d.V = new byte[var2];

      for(int var3 = 0; var3 < var2; ++var3) {
         this.d.V[var3] = var1.A.readByte();
      }

      for(int var5 = 0; var5 < this.d.V.length - 1; ++var5) {
         this.d.V[var5 + 1] ^= this.d.V[var5];
      }

      this.d.W = true;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      a = "Kb";
                     long var0 = 726086596978306867L;
                     long var11 = 726086596978306759L ^ var0;
                     var4 = -1;
                     b = var11;
                     return;
   }
}
