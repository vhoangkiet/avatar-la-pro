package avatar;

public final class e7 {
   public static int e;
   public static long X;
   public static boolean Q;
   public static boolean w;
   public static boolean i;
   public static boolean W;
   public static boolean a;
   public static boolean G;
   public static long t;
   public static long N;
   public static int[] R;
   public static boolean m;
   private static final String[] b;

   private e7() {
   }

   public static void m() {
      t = System.currentTimeMillis();
   }

   public static void O() {
      N = System.currentTimeMillis();
   }

   public static void N() {
      String[] var1 = b;
      String var0;
      if ((var0 = qm.P(var1[8])) != null) {
         try {
            t6 var10;
            t6 var10000 = var10 = new t6(var0);

            try {
               if (var10000.hasKey(b[7])) {
                  w = var10.G(b[7]);
               }
            } catch (Exception var5) {
               throw a(var5);
            }

            try {
               if (var10.hasKey(b[0])) {
                  _d.s8 = var10.G(b[0]);
               }
            } catch (Exception var8) {
               throw a(var8);
            }

            try {
               if (var10.hasKey(b[14])) {
                  _d.sn = var10.G(b[14]);
               }
            } catch (Exception var4) {
               throw a(var4);
            }

            try {
               if (var10.hasKey(b[4])) {
                  W = var10.G(b[4]);
               }
            } catch (Exception var7) {
               throw a(var7);
            }

            try {
               if (var10.hasKey(b[10])) {
                  a = var10.G(b[10]);
               }
            } catch (Exception var3) {
               throw a(var3);
            }

            try {
               if (var10.hasKey(b[15])) {
                  G = var10.G(b[15]);
               }
            } catch (Exception var6) {
               throw a(var6);
            }

            var1 = b;
            if (var10.hasKey(var1[6])) {
               int var11;
               int var13 = var11 = var10.O(var1[6]);

               try {
                  if (var13 > 0) {
                     e = var11;
                  }
               } catch (Exception var2) {
                  throw a(var2);
               }
            }

         } catch (Exception var9) {
            var9.printStackTrace();
         }
      }
   }

   public static void W() {
      try {
         t6 var0;
         t6 var10000 = var0 = new t6();
         String[] var1 = b;
         var10000.g(var1[11], w);
         var0.g(var1[3], _d.s8);
         var0.g(var1[1], _d.sn);
         var0.g(var1[9], W);
         var0.g(var1[12], a);
         var0.g(var1[13], G);
         var0.k(var1[2], e);
         qm.N(var1[5], var0.toString());
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   static {
      String[] var9 = new String[]{
         "removeKCX", // [0]
         "removeNHB", // [1]
         "sellInterval", // [2]
         "removeKCX", // [3]
         "resetTimer", // [4]
         "diamond_config", // [5]
         "sellInterval", // [6]
         "autoSell", // [7]
         "diamond_config", // [8]
         "resetTimer", // [9]
         "deleteKCX", // [10]
         "autoSell", // [11]
         "deleteKCX", // [12]
         "deleteNHB", // [13]
         "removeNHB", // [14]
         "deleteNHB" // [15]
      };
      b = var9;
      long var2 = 4058625703493573132L;
      long var28 = 7299967956199479814L ^ var2;
      boolean var20 = true;
      long var0 = var28;
      e = (int)var0;
      w = true;
      W = true;
      a = true;
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
