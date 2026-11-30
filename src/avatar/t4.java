package avatar;

public final class t4 implements Runnable {
   public static boolean l;
   private int r;
   private int c;

   public t4(int var1, int var2) {
      this.c = var2;
      this.r = var1;
   }

   public final void run() {
      l = true;
      boolean var10000 = _j.R();
      vo.s(mp.p[2], new c7(this));
      boolean var1 = var10000;

      while(l) {
         sr.S().n(this.c, 0, this.r);
         _6.H(100);
         if (var1) {
            break;
         }
      }

   }
}
