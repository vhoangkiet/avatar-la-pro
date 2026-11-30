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
        String[] stringArray = a;
        String[] stringArray2 = tn.R(stringArray[0]);
        if (stringArray2 == null) {
            return;
        }
        try {
            qk qk2 = new qk((String)stringArray2);
            int n2 = 0;
            while (true) {
                Object object;
                Object object2;
                block23: {
                    String string;
                    Object object3;
                    block24: {
                        block22: {
                            t6 t62;
                            object2 = qk2;
                            if (n2 >= ((qk)object2).Q.size()) break;
                            int n3 = n2;
                            object2 = qk2;
                            object3 = ((qk)object2).y(n3);
                            try {
                                t62 = object3 instanceof t6 ? (t6)object3 : null;
                            }
                            catch (kd kd2) {
                                throw uu.a(kd2);
                            }
                            object2 = t62;
                            try {
                                if (t62 != null) break block22;
                                object = null;
                                break block23;
                            }
                            catch (kd kd3) {
                                throw uu.a(kd3);
                            }
                        }
                        stringArray = a;
                        string = ((t6)object2).b(stringArray[6], "");
                        try {
                            if (string.length() != 0) break block24;
                            object = null;
                            break block23;
                        }
                        catch (kd kd4) {
                            throw uu.a(kd4);
                        }
                    }
                    stringArray = a;
                    object3 = new ki(string, ((t6)object2).b(stringArray[7], ""));
                    new ki(string, ((t6)object2).b(stringArray[7], "")).r = ((t6)object2).A(stringArray[1], 0L);
                    object = object3;
                }
                object2 = object;
                try {
                    if (object != null) {
                        Q.addElement(object2);
                    }
                }
                catch (kd kd5) {
                    throw uu.a(kd5);
                }
                ++n2;
            }
            return;
        }
        catch (kd kd6) {
            String[] stringArray3 = stringArray2;
            String[] stringArray4 = qu.E((String)stringArray2, mp.t[0]);
            for (int i2 = 0; i2 < stringArray4.length; ++i2) {
                String string;
                block26: {
                    block25: {
                        stringArray2 = qu.E(stringArray4[i2], mp.t[1]);
                        try {
                            try {
                                try {
                                    if (stringArray2.length == 0 || stringArray2[0].trim().length() == 0) continue;
                                }
                                catch (kd kd7) {
                                    throw uu.a(kd7);
                                }
                                if (stringArray2.length <= 1) break block25;
                            }
                            catch (kd kd8) {
                                throw uu.a(kd8);
                            }
                            string = stringArray2[1];
                            break block26;
                        }
                        catch (kd kd9) {
                            throw uu.a(kd9);
                        }
                    }
                    string = "";
                }
                String string2 = string;
                try {
                    if (uu.D(stringArray2[0]) != null) continue;
                    Q.addElement(new ki(stringArray2[0], string2));
                    continue;
                }
                catch (kd kd10) {
                    throw uu.a(kd10);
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
