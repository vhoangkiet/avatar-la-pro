package avatar;

public final class si implements hm {
   private final _b I;
   private static final String[] a;

   public si(_b var1) {
      this.I = var1;
   }

   public final void l() {
      String[] var1 = a;
      o.E = this.I.c(var1[5], false);
      o.k = this.I.c(var1[7], false);
      o.M = this.I.c(var1[4], false);
      o.j = this.I.c(var1[6], false);
      o.G = this.I.c(var1[2], false);
      o.g = this.I.p(var1[0]);
      o.Q = this.I.p(var1[8]);
      o.P = this.I.p(var1[3]);
      o.b = this.I.p(var1[1]);
      o.F = this.I.p(var1[9], 32000);
      o.R();
   }

   static {
      String[] var5 = new String[]{
         "plantList", // [0]
         "cookList", // [1]
         "stockpile", // [2]
         "fishList", // [3]
         "buyFish", // [4]
         "plant", // [5]
         "cook", // [6]
         "buyAnimals", // [7]
         "animalList", // [8]
         "threshold" // [9]
      };
      a = var5;
   }
}
