package avatar;

final class d8 implements Runnable {
   private final _h m;

   d8(_h var1) {
      this.m = var1;
   }

    public final void run() {
        block13: {
            boolean bl = _j.c();
            try {
                if (!_h.mh) {
                    _h.mB.l();
                }
            }
            catch (InterruptedException interruptedException) {
                throw d8.a(interruptedException);
            }
            while (_h.L) {
                try {
                    sa.r().i(_h.x, _h.f);
                    Thread.sleep(_h.Q);
                    _h.C(this.m);
                    if (!bl) break block13;
                    try {
                        block14: {
                            if (w9.g().O()) continue;
                            break block14;
                        }
                        _h.L = false;
                    }
                    catch (InterruptedException interruptedException) {
                        throw d8.a(interruptedException);
                    }
                }
                catch (InterruptedException interruptedException) {
                    if (bl) continue;
                }
            }
            try {
                if (!_h.mh) {
                    _h.mB.l();
                }
            }
            catch (InterruptedException interruptedException) {
                throw d8.a(interruptedException);
            }
        }
    }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }
}
