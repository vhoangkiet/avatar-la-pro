package avatar;

public final class eu {
   private static final String[] c;
   private static final eu i;
   private boolean O;
   private boolean B;
   private int E;
   private int v;
   private int j;
   private int u;
   private int V;
   private int d;

   private eu() {
   }

   public static eu v() {
      return i;
   }

   public final boolean Y(String var1) {
      boolean var10001;
      label25: {
         boolean var2 = _j.R();
         if ((var1 = var1) != null) {
            int var3 = 0;

            while(var3 < c.length) {
               var10001 = c[var3].equalsIgnoreCase(var1);
               if (var2) {
                  break label25;
               }

               if (var10001) {
                  var10001 = true;
                  break label25;
               }

               ++var3;
               if (var2) {
                  break;
               }
            }
         }

         var10001 = false;
      }

      this.O = var10001;
      return this.O;
   }

   public final boolean K() {
      return this.O;
   }

   public final boolean Y() {
      this.B = !this.B;
      return this.B;
   }

   public final void w(int var1, int var2, int var3, int var4) {
      this.E = var1;
      this.v = var2;
      this.j = var3;
      this.u = var4;
   }

   public final int X() {
      return this.E;
   }

   public final int u() {
      return this.v;
   }

   public final int n() {
      return this.j;
   }

   public final int j() {
      return this.u;
   }

   public final void F(int var1) {
      this.V = var1;
   }

   public final int D() {
      return this.V;
   }

   public final void s(int var1) {
      this.d = var1;
   }

   public final int A() {
      return this.d;
   }

   static {
      String[] var0 = new String[]{
         "pkocarry", // [0]
         "tanloj0203", // [1]
         "ChuBeMap" // [2]
      };
      c = new String[]{var0[2], var0[0], var0[1]};
      i = new eu();
   }
}
