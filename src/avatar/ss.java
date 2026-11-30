package avatar;

public final class ss implements hm {
   private final int S;
   private final int C;
   private final int G;
   public static boolean W;
   private static final String[] a;

   public ss(String var1, int var2, int var3, int var4) {
      this.S = var2;
      this.C = var3;
      this.G = var4;
   }

   public final void l() {
      m6 var1;
      if ((var1 = m9.E(this.S)) != null) {
         String[] var2 = a;
         if (var1.S.equalsIgnoreCase(var2[1]) && this.C == 0) {
            if (this.G == 11) {
               (new kr(this.S)).S();
               return;
            }

            if (this.G == 12) {
               kr var3;
               (var3 = new kr(this.S)).S();
               var3.S();
               var3.S();
               sr.S().n(var3.R, 0, 5);
               return;
            }

            if (this.G == 7 || this.G == 8) {
               (new Thread(new t4(this.G, this.S))).start();
               return;
            }
         }
      }

      if (W) {
         vo.J.c(a[0], new s5(this), 1);
         vo.J.v.F(true);
         vo.J.v.M(String.valueOf("1"));
      } else {
         (new StringBuffer()).append(this.S).append("-").append(this.C).append("-").append(this.G).toString();
         sr.S().n(this.S, this.C, this.G);
      }
   }

   static int z(ss var0) {
      return var0.S;
   }

   static int Y(ss var0) {
      return var0.C;
   }

   static int e(ss var0) {
      return var0.G;
   }

   static {
      String[] var5 = new String[]{
         "Số lượng: ", // [0]
         "tho.kim.hoan" // [1]
      };
      a = var5;
      W = false;
   }
}
