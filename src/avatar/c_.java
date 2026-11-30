package avatar;

final class c_ extends Thread {
   private final int v;
   private final t0 T;
   private static final long a;

   c_(t0 var1, int var2) {
      this.T = var1;
      this.v = var2;
   }

   public final void run() {
      boolean var1 = _j.R();

      try {
         int var2 = 0;

         while(var2 < this.v) {
            _6.w();
            (new ci(this.T.w.O)).l();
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
      long var0 = 8644129244545418139L;
      long var10002 = 8644129244545418895L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
