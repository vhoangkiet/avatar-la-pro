public final class co implements hm {
   public static int r;

   private static int M(int var0) {
      try {
         if (Math.abs(var0) > 100) {
            return 100;
         }
      } catch (NumberFormatException var1) {
         throw a(var1);
      }

      return Math.abs(var0);
   }

   public final void l() {
      vo.J.c(mp.X[1], new x(), 1);
      vo.J.v.F(true);
      vo.J.v.M(String.valueOf(r));
   }

   static int g(int var0) {
      return M(var0);
   }

   static {
      long var2 = 8318333060834396241L;
      long var10002 = -6602819659787138973L ^ var2;
      boolean var10001 = true;
      long var0 = var10002;
      r = (int)var0;
      String var4;
      if ((var4 = tn.R(mp.d[3])) != null) {
         try {
            r = M(Integer.parseInt(var4));
            return;
         } catch (NumberFormatException var5) {
            var5.printStackTrace();
         }
      }

   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
