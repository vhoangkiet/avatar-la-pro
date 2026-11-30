package avatar;

import vn.lapro.GameMidlet;

final class sk extends Thread {
   private final int V;
   private static final String[] a;
   private static final long b;

   sk(int var1) {
      this.V = var1;
   }

    public final void run() {
        block6: {
            boolean bl = _j.c();
            for (int i2 = this.V; i2 > 0; --i2) {
                String[] stringArray = a;
                vo.s(stringArray[1] + i2 + stringArray[0], new tm(this));
                if (bl) {
                    try {
                        Thread.sleep(b);
                        continue;
                    }
                    catch (InterruptedException interruptedException) {
                        try {
                            if (bl) break;
                            if (bl) continue;
                            break;
                        }
                        catch (InterruptedException interruptedException2) {
                            throw sk.a(interruptedException2);
                        }
                    }
                }
                break block6;
            }
            GameMidlet.a_midlet.var_java_lang_Thread_a = null;
            vo.d.removeAllElements();
            vo.p();
        }
    }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }

   static {
      int var12 = 0;

      String[] var7 = new String[]{
         " giây", // [0]
         "Vui lòng đăng nhập lại sau " // [1]
      };
      a = var7;
      long var0 = 5758671855131558849L;
      long var16 = 5758671855131557929L ^ var0;
      var12 = true;
      b = var16;
   }
}
