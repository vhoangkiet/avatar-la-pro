package avatar;

public final class tq {
   public final int f;
   public final int H;
   private static final String[] a;

   public tq(int var1, int var2) {
      this.f = var1;
      this.H = var2;
   }

   public final String toString() {
      StringBuffer var10000 = (new StringBuffer()).append(this.getClass().getName());
      String[] var1 = a;
      return var10000.append(var1[2]).append(this.f).append(var1[0]).append(this.H).append(var1[1]).toString();
   }

   static {
      String[] var5 = new String[]{
         "\n\tposY: ", // [0]
         "\n}", // [1]
         "{\n\tposX: " // [2]
      };
      a = var5;
   }
}
