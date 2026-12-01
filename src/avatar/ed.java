package avatar;

public final class ed {
   public static boolean K;
   public static boolean C;
   public static boolean b;
   public static boolean P;
   public static boolean y;
   public static boolean n;
   public static boolean J;
   public static boolean X;
   private static final String[] a;

   private ed() {
   }

    public static void U() {
        String[] stringArray = a;
        Object object = qm.P(stringArray[10]);
        if (object == null) {
            return;
        }
        try {
            block31: {
                object = new t6((String)object);
                try {
                    if (((t6)object).hasKey(a[4])) {
                        y = ((t6)object).G(a[4]);
                    }
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
                try {
                    if (((t6)object).hasKey(a[17])) {
                        K = ((t6)object).G(a[17]);
                    }
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
                try {
                    if (((t6)object).hasKey(a[19])) {
                        C = ((t6)object).G(a[19]);
                    }
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
                try {
                    if (((t6)object).hasKey(a[9])) {
                        J = ((t6)object).G(a[9]);
                    }
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
                try {
                    if (((t6)object).hasKey(a[13])) {
                        n = ((t6)object).G(a[13]);
                    }
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
                try {
                    if (((t6)object).hasKey(a[6])) {
                        P = ((t6)object).G(a[6]);
                    }
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
                try {
                    if (((t6)object).hasKey(a[8])) {
                        b = ((t6)object).G(a[8]);
                    }
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
                try {
                    if (((t6)object).hasKey(a[1])) {
                        X = ((t6)object).G(a[1]);
                    }
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
                stringArray = a;
                if (!((t6)object).hasKey(stringArray[18])) break block31;
                int n2 = ((t6)object).O(stringArray[18]);
                if (n2 < 30) break block31;
                try {
                    block32: {
                        if (n2 > 90) break block31;
                        break block32;
                    }
                    r.j = (short)n2;
                }
                catch (Exception exception) {
                    throw ed.a(exception);
                }
            }
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return;
        }
    }

   public static void D() {
      try {
         t6 var0;
         t6 var10000 = var0 = new t6();
         String[] var1 = a;
         var10000.g(var1[7], y);
         var0.g(var1[11], K);
         var0.g(var1[12], C);
         var0.g(var1[16], J);
         var0.g(var1[3], n);
         var0.g(var1[2], P);
         var0.g(var1[15], b);
         var0.g(var1[0], X);
         var0.k(var1[14], r.j);
         qm.N(var1[5], var0.toString());
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   static {
      String[] var5 = new String[]{
         "idleDim", // [0]
         "idleDim", // [1]
         "egg", // [2]
         "report", // [3]
         "farm", // [4]
         "auto_config", // [5]
         "egg", // [6]
         "farm", // [7]
         "dragon", // [8]
         "love", // [9]
         "auto_config", // [10]
         "coin", // [11]
         "fishing", // [12]
         "report", // [13]
         "delay", // [14]
         "dragon", // [15]
         "love", // [16]
         "coin", // [17]
         "delay", // [18]
         "fishing" // [19]
      };
      a = var5;
      y = true;
      n = true;
      J = true;
      X = true;
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
