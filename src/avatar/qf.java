package avatar;

import java.io.*;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

final class qf implements Runnable {
   private final String i;
   final w9 c;
   private static final long a;

   qf(w9 var1, String var2) {
      this.c = var1;
      this.i = var2;
   }

    public final void run() {
        w9.h = false;
        new Thread(new u0(this)).start();
        this.c.t = true;
        this.c.r = true;
        try {
            String string = this.i;
            w9.o(this.c, (SocketConnection)Connector.open((String)string));
            w9.u(this.c, w9.o(this.c).openDataOutputStream());
            this.c.O = w9.o(this.c).openDataInputStream();
            new Thread(w9.u(this.c)).start();
            this.c.k = new Thread(new w5(this.c));
            this.c.k.start();
            this.c.J = System.currentTimeMillis();
            w9.D(this.c, new hj((byte)-27));
            this.c.t = false;
            return;
        }
        catch (Exception exception) {
            block8: {
                try {
                    Thread.sleep(a);
                }
                catch (InterruptedException interruptedException) {}
                try {
                    try {
                        if (w9.h || this.c.n == null) break block8;
                    }
                    catch (Exception exception2) {
                        throw qf.a(exception2);
                    }
                    this.c.O();
                    this.c.n.W();
                }
                catch (Exception exception3) {
                    throw qf.a(exception3);
                }
            }
            return;
        }
    }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      long var0 = 1446886761343873087L;
      long var10002 = 1446886761343873483L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
