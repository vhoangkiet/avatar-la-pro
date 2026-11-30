package avatar;

public final class we implements hm {
   private final int V;
   private final int n;
   private final int j;
   public static int K;
   public static boolean Q;
   public static boolean A;
   private static int C;
   private static boolean z;
   private static final String[] a;

   public we(int var1, int var2, int var3) {
      this.V = var1;
      this.n = var2;
      this.j = var3;
   }

   public final void l() {
      if (Q) {
         StringBuffer var10000 = new StringBuffer();
         String[] var1 = a;
         vo.s(var10000.append(var1[0]).append(K).append(var1[2]).toString(), new d0());
      } else {
         Q = true;
         A = false;
         K = 0;
         vo.s(a[1], new d0());
         (new Thread(new cp(this.V, this.n, this.j))).start();
      }
   }

   static int d() {
      return C;
   }

   static boolean H() {
      return z;
   }

   static int A(int var0) {
      C = var0;
      return var0;
   }

   static boolean u(boolean var0) {
      z = var0;
      return var0;
   }

   static {
      int var14 = 0;

      String[] var9 = new String[]{
         "Auto đang chạy (đã nâng ", // [0]
         "Auto nâng cấp item đang chạy! Bấm OK để tắt auto", // [1]
         " lần). Bấm OK để tắt." // [2]
      };
      a = var9;
      long var2 = 7493295241675098732L;
      long var18 = 2430770466146438040L ^ var2;
      var14 = true;
      long var0 = var18;
      K = 0;
      Q = false;
      A = false;
      C = (int)var0;
      z = false;
   }
}
