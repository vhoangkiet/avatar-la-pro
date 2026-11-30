package avatar;

final class cg implements Runnable {
   private final int S;
   private static final String[] a;

   cg(_6 var1, int var2) {
      this.S = var2;
   }

   public final void run() {
      byte var2 = 0;
      int var10000 = _j.c();
      int var3 = 0;
      boolean var1 = (boolean)var10000;

      while(true) {
         if (var3 < _6._h.size()) {
            mu var4;
            var10000 = (var4 = (mu)_6._h.elementAt(var3)).V;
            if (!var1) {
               break;
            }

            if (var10000 != -1 && var4.Z < 5) {
               de.Y = true;
               String[] var5 = a;
               vo.a(var5[0]);
               ep.u().U(_6._v, var3, this.S);
               var2 = 1;
               _6.H(600);
            }

            ++var3;
            if (var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      if (var10000 != 0) {
         vo.I(a[1]);
      }

   }

   static {
      String[] var5 = new String[]{
         "Đang bón phân cây trồng...", // [0]
         "Đã bón cây trồng xong!" // [1]
      };
      a = var5;
   }
}
