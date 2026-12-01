package avatar;

import vn.lapro.GameMidlet;

final class c0 implements Runnable {
    public final void run() {
        try {
            block8: {
                if (GameMidlet.a_m6 == null) break block8;
                try {
                    block9: {
                        if (GameMidlet.a_m6.Y != _6._v) break block8;
                        break block9;
                    }
                    r.c().r().X(r.I);
                }
                catch (Exception exception) {
                    throw c0.a(exception);
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
        finally {
            boolean bl = false;
            hg.Z = false;
        }
    }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
