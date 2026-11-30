package avatar;

final class u extends Thread {
   private final int E;
   private final wt S;
   private static final long a;

   u(wt var1, int var2) {
      this.S = var1;
      this.E = var2;
   }

   public final void run() {
      boolean var1 = _j.R();

      try {
         int var2 = 0;

         while(var2 < this.E) {
            _6.w();
            (new vk(this.S.k.O)).l();
            Thread.sleep(a);
            ++var2;
            if (var1) {
               break;
            }
         }

      } catch (InterruptedException var4) {
      }
   }

   static {
      long var0 = 3055680197290003774L;
      long var10002 = 3055680197290002474L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
