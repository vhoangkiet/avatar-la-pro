package avatar;

import java.util.Vector;

public final class uu {
   private static final Vector Q;
   private static final String[] a;

   private uu() {
   }

   public static int J() {
      return Q.size();
   }

   public static ki m(int var0) {
      return (ki)Q.elementAt(var0);
   }

   public static ki D(String var0) {
      if (var0 == null) {
         return null;
      } else {
         for(int var1 = 0; var1 < Q.size(); ++var1) {
            ki var2;
            if ((var2 = (ki)Q.elementAt(var1)).C(var0)) {
               return var2;
            }
         }

         return null;
      }
   }

   public static void q(ki var0) {
      Q.addElement(var0);
      t();
   }

   public static void s(ki var0) {
      Q.removeElement(var0);
      t();
   }

   public static void D() {
      b();
   }

   public static void t() {
      qk var0 = new qk();

      try {
         for(int var1 = 0; var1 < Q.size(); ++var1) {
            ki var2 = (ki)Q.elementAt(var1);
            t6 var3;
            t6 var10001 = var3 = new t6();
            String[] var4 = a;
            var10001.g(var4[2], var2.b);
            var3.g(var4[4], var2.j);
            var3.t(var4[5], var2.r);
            var0.c(var3);
         }
      } catch (kd var5) {
         var5.printStackTrace();
         return;
      }

      tn.b(a[3], var0.toString());
   }

    private static void b() {
        Q.removeAllElements();
        String str0 = tn.R(a[0]);
        if (str0 == null) {
            return;
        }
        try {
            qk qk0 = new qk(str0);
            int n0 = 0;
            while (n0 < qk0.Q.size()) {
                Object obj = qk0.y(n0);
                t6 t = obj instanceof t6 ? (t6)obj : null;
                if (t != null) {
                    String key = t.b(a[6], "");
                    if (key.length() != 0) {
                        ki item = new ki(key, t.b(a[7], ""));
                        item.r = t.A(a[1], 0L);
                        Q.addElement(item);
                    }
                }
                ++n0;
            }
            return;
        }
        catch (kd kd0) {
            String[] lines = qu.E(str0, mp.t[0]);
            for (int i0 = 0; i0 < lines.length; ++i0) {
                String[] parts = qu.E(lines[i0], mp.t[1]);
                if (parts.length == 0 || parts[0].trim().length() == 0) {
                    continue;
                }
                String value = parts.length > 1 ? parts[1] : "";
                if (uu.D(parts[0]) == null) {
                    Q.addElement(new ki(parts[0], value));
                }
            }
            uu.t();
            return;
        }
    }

   static {
      String[] var5 = new String[]{
         "listacc", // [0]
         "lastUsed", // [1]
         "user", // [2]
         "listacc", // [3]
         "pass", // [4]
         "lastUsed", // [5]
         "user", // [6]
         "pass" // [7]
      };
      a = var5;
      Q = new Vector();
      b();
   }

   private static kd a(kd var0) {
      return var0;
   }
}
