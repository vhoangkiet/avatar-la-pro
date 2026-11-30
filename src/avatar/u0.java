package avatar;

final class u0 implements Runnable {
   private final qf T;
   private static final long a;

   u0(qf var1) {
      this.T = var1;
   }

   public final void run() {
      try {
         Thread.sleep(a);
      } catch (InterruptedException var3) {
      }

      if (this.T.c.t) {
         try {
            w9.o(this.T.c).close();
            w9.u(this.T.c).l.removeAllElements();
         } catch (Exception var2) {
         }

         w9.h = true;
         this.T.c.t = false;
         this.T.c.r = false;
         this.T.c.n.W();
      }

   }

   static {
      long var0 = 9079975577697271677L;
      long var10002 = 9079975577697284445L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
