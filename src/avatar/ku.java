package avatar;

public final class ku {
   private static qk F;
   private static final String[] a;

   private ku() {
   }

    public static boolean c(String string) {
        boolean bl;
        block9: {
            bl = _j.c();
            if (string == null) return false;
            try {
                if (string.length() != 0) break block9;
                return false;
            }
            catch (kd kd3) {
                throw ku.a(kd3);
            }
        }
        try {
            int n2 = 0;
            do {
                block10: {
                    qk qk2 = F;
                    if (n2 >= qk2.Q.size()) return false;
                    try {
                        boolean bl2 = F.P(n2).equalsIgnoreCase(string);
                        if (!bl) return bl2;
                        if (!bl2) break block10;
                        return true;
                    }
                    catch (kd kd4) {
                        throw ku.a(kd4);
                    }
                }
                ++n2;
            } while (bl);
            return false;
        }
        catch (kd kd5) {
            kd kd6 = kd5;
            kd5.printStackTrace();
        }
        return false;
    }

   public static void R(String var0) {
      if (var0 != null && var0.length() != 0 && !c(var0)) {
         F.c(var0);
         k();
      }
   }

   public static void b() {
      F = new qk();
      k();
   }

   private static qk Z() {
      String var0;
      if ((var0 = tn.R(a[0])) != null) {
         try {
            return new qk(var0);
         } catch (kd var1) {
            var1.printStackTrace();
         }
      }

      return new qk();
   }

   private static void k() {
      tn.b(a[1], F.toString());
   }

   static {
      String[] var5 = new String[]{
         "listBlock", // [0]
         "listBlock" // [1]
      };
      a = var5;
      F = Z();
   }

   private static kd a(kd var0) {
      return var0;
   }
}
