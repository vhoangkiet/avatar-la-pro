package avatar;

public final class mh extends mf {
   public String i;
   public String W;
   public int N;
   public int t = 0;
   public int T = 0;
   private static final long a;

   public mh() {
   }

   public mh(String var1, int var2) {
      this.i = var1;
      this.N = var2;
   }

   public mh(int var1, int var2, String var3) {
      super.H = var1;
      super.G = var2;
      this.i = var3;
   }

   public final void R(int var1) {
      int var10001 = this.t;
      this.getClass();
      this.t = var10001 + 1;
      if (this.t > this.N - var1) {
         this.t = (int)a;
      }

   }

   public final int hashCode() {
      return 31;
   }

   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         mh var2 = (mh)var1;
         return (this.i != null || var2.i == null) && this.T == var2.T;
      }
   }

   static {
      long var0 = 7431556941719743897L;
      long var10002 = -3887019508636528011L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
