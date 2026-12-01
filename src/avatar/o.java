package avatar;

public final class o {
   public static boolean E;
   public static boolean k;
   public static boolean M;
   public static boolean j;
   public static boolean G;
   public static String g;
   public static String Q;
   public static String P;
   public static String b;
   public static int F;
   private static final String[] a;

   private o() {
   }

   public static void D() {
      String[] var1 = a;
      String var0;
      if ((var0 = qm.P(var1[16])) != null) {
         try {
            t6 var13;
            t6 var10000 = var13 = new t6(var0);

            try {
               if (var10000.hasKey(a[4])) {
                  E = var13.G(a[7]);
               }
            } catch (Exception var11) {
               throw a(var11);
            }

            try {
               if (var13.hasKey(a[22])) {
                  k = var13.G(a[6]);
               }
            } catch (Exception var6) {
               throw a(var6);
            }

            try {
               if (var13.hasKey(a[0])) {
                  M = var13.G(a[12]);
               }
            } catch (Exception var10) {
               throw a(var10);
            }

            try {
               if (var13.hasKey(a[24])) {
                  j = var13.G(a[21]);
               }
            } catch (Exception var5) {
               throw a(var5);
            }

            try {
               if (var13.hasKey(a[23])) {
                  G = var13.G(a[19]);
               }
            } catch (Exception var9) {
               throw a(var9);
            }

            try {
               if (var13.hasKey(a[11])) {
                  g = var13.Q(a[9]);
               }
            } catch (Exception var4) {
               throw a(var4);
            }

            try {
               if (var13.hasKey(a[25])) {
                  Q = var13.Q(a[1]);
               }
            } catch (Exception var8) {
               throw a(var8);
            }

            try {
               if (var13.hasKey(a[13])) {
                  P = var13.Q(a[2]);
               }
            } catch (Exception var3) {
               throw a(var3);
            }

            try {
               if (var13.hasKey(a[5])) {
                  b = var13.Q(a[20]);
               }
            } catch (Exception var7) {
               throw a(var7);
            }

            try {
               if (var13.hasKey(a[3])) {
                  F = var13.O(a[15]);
               }

            } catch (Exception var2) {
               throw a(var2);
            }
         } catch (Exception var12) {
            var12.printStackTrace();
         }
      }
   }

   public static void R() {
      try {
         t6 var0;
         t6 var10000 = var0 = new t6();
         String[] var1 = a;
         var10000.g(var1[7], E);
         var0.g(var1[6], k);
         var0.g(var1[12], M);
         var0.g(var1[21], j);
         var0.g(var1[19], G);
         var0.g(var1[9], g);
         var0.g(var1[1], Q);
         var0.g(var1[2], P);
         var0.g(var1[20], b);
         var0.k(var1[15], F);
         qm.N(var1[8], var0.toString());
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   static {
      String[] var9 = new String[]{
         "buyFish", // [0]
         "animalList", // [1]
         "fishList", // [2]
         "threshold", // [3]
         "plant", // [4]
         "cookList", // [5]
         "buyAnimals", // [6]
         "plant", // [7]
         "farm_settings", // [8]
         "plantList", // [9]
         "41:29,44:3,3:4,0:4,2:5,5:3", // [10]
         "plantList", // [11]
         "buyFish", // [12]
         "fishList", // [13]
         "54:10", // [14]
         "threshold", // [15]
         "farm_settings", // [16]
         "50:10,56:10", // [17]
         "23:5,14:5,10:5", // [18]
         "stockpile", // [19]
         "cookList", // [20]
         "cook", // [21]
         "buyAnimals", // [22]
         "stockpile", // [23]
         "cook", // [24]
         "animalList" // [25]
      };
      a = var9;
      long var2 = 1201252457426863463L;
      long var29 = 2063572222768724071L ^ var2;
      boolean var21 = true;
      long var0 = var29;
      String[] var13 = a;
      g = var13[10];
      Q = var13[17];
      P = var13[14];
      b = var13[18];
      F = (int)var0;
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
