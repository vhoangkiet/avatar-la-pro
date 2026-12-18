package avatar;

public final class ti implements Runnable {
   public static boolean I;
   private static boolean[] j;
   public static Thread f;
   public static hx w;
   private static final String a;
   private static final long[] b;
   private static final Long[] c;

   public final void run() {
      // $FF: Couldn't be decompiled
   }

    public static void Q() {
        block11: {
            try {
                f.interrupt();
            }
            catch (Exception exception) {}
            try {
                w.interrupt();
            }
            catch (Exception exception) {}
            try {
                I = false;
                if (r.V) {
                    r.c().n();
                    ti.j[0] = true;
                    f = new Thread(new ti());
                    f.start();
                    return;
                }
            }
            catch (Exception exception) {
                throw ti.a(exception);
            }
            try {
                try {
                    if (!wx.I || !wx.D) break block11;
                }
                catch (Exception exception) {
                    throw ti.a(exception);
                }
                ti.j[1] = true;
                wx.D = false;
                f = new Thread(new ti());
                f.start();
            }
            catch (Exception exception) {
                throw ti.a(exception);
            }
        }
    }

   static {
      a = "Tự động đăng nhập lại sau 16 giây";
      b = new long[]{2482512963637153323L, 5889643393972970155L, 29178752036876107L, 6064637170008189589L};
      c = new Long[4];
      j = new boolean[2];
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 21086) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
