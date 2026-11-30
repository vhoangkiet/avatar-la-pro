package avatar;

import vn.lapro.GameMidlet;

public class mj implements hm {
   private final String V;
   private static final String b;

   mj(String var1) {
      this.V = var1;
   }

   public final void l() {
      GameMidlet.a(this.V);
   }

   private mj() {
   }

    public static boolean O(String string) {
        boolean bl;
        block9: {
            bl = _j.c();
            if (string == null) return false;
            try {
                if (to.i != null) break block9;
                return false;
            }
            catch (kd kd3) {
                throw mj.a(kd3);
            }
        }
        try {
            qk qk2 = to.i.V(b);
            int n2 = 0;
            do {
                block10: {
                    qk qk3 = qk2;
                    if (n2 >= qk3.Q.size()) return false;
                    try {
                        boolean bl2 = qk2.P(n2).equalsIgnoreCase(string);
                        if (!bl) return bl2;
                        if (!bl2) break block10;
                        return true;
                    }
                    catch (kd kd4) {
                        throw mj.a(kd4);
                    }
                }
                ++n2;
            } while (bl);
            return false;
        }
        catch (kd kd5) {
            return false;
        }
    }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      b = "BlackUsers";
   }
}
