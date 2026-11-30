package avatar;

public final class kx implements hm {
   private final _b X;
   private static final String[] a;

   public kx(_b var1) {
      this.X = var1;
   }

   public final void l() {
      boolean var1 = _j.R();
      String[] var5 = a;
      if (this.X.c(var5[4], false)) {
         String[] var10000 = new String[4];
         var5 = a;
         var10000[0] = var5[2];
         var10000[1] = var5[1];
         var10000[2] = var5[0];
         var10000[3] = var5[3];
         String[] var2 = var10000;
         int var3 = 0;

         while(var3 < var2.length) {
            wg var4;
            if ((var4 = this.X.C(var2[var3])) instanceof wk) {
               ((wk)var4).M(false);
            }

            ++var3;
            if (var1) {
               break;
            }
         }

      }
   }

   static {
      String[] var5 = new String[]{
         "buyFish", // [0]
         "buyAnimals", // [1]
         "plant", // [2]
         "cook", // [3]
         "stockpile" // [4]
      };
      a = var5;
   }
}
