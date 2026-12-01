package avatar;

public final class d5 {
   public static final String[] W;
   public static final String[] z;
   public static int K;
   public static int p;
   public static int E;
   public static int G;
   public static int Q;
   public static int w;
   public static int o;
   public static int M;
   public static boolean t;
   private static final String[] c;

   private d5() {
   }

   public static void H() {
      String[] var2 = c;
      String var0;
      if ((var0 = qm.P(var2[21])) != null) {
         try {
            t6 var15;
            t6 var10000 = var15 = new t6(var0);
            var2 = c;
            if (var10000.hasKey(var2[17])) {
               int var1;
               int var27 = var1 = var15.O(var2[17]);

               label163: {
                  try {
                     if (var27 < 0) {
                        var27 = 0;
                        break label163;
                     }
                  } catch (Exception var12) {
                     throw a(var12);
                  }

                  try {
                     if (var1 >= W.length) {
                        var27 = 0;
                        break label163;
                     }
                  } catch (Exception var13) {
                     throw a(var13);
                  }

                  var27 = var1;
               }

               K = var27;
            }

            var2 = c;
            if (var15.hasKey(var2[5])) {
               int var16;
               int var29 = var16 = var15.O(var2[5]);

               label165: {
                  try {
                     if (var29 < 0) {
                        var29 = 1;
                        break label165;
                     }
                  } catch (Exception var10) {
                     throw a(var10);
                  }

                  try {
                     if (var16 >= z.length) {
                        var29 = 1;
                        break label165;
                     }
                  } catch (Exception var11) {
                     throw a(var11);
                  }

                  var29 = var16;
               }

               p = var29;
            }

            try {
               if (var15.hasKey(c[6])) {
                  E = var15.O(c[6]);
               }
            } catch (Exception var4) {
               throw a(var4);
            }

            var2 = c;
            if (var15.hasKey(var2[1])) {
               int var17;
               int var31 = var17 = var15.O(var2[1]);

               label125: {
                  try {
                     if (var31 < 2) {
                        var31 = 2;
                        break label125;
                     }
                  } catch (Exception var9) {
                     throw a(var9);
                  }

                  var31 = var17;
               }

               G = var31;
            }

            var2 = c;
            if (var15.hasKey(var2[2])) {
               int var18;
               int var33 = var18 = var15.O(var2[2]);

               label115: {
                  try {
                     if (var33 < 0) {
                        var33 = 0;
                        break label115;
                     }
                  } catch (Exception var8) {
                     throw a(var8);
                  }

                  var33 = var18;
               }

               Q = var33;
            }

            try {
               if (var15.hasKey(c[11])) {
                  w = var15.O(c[11]);
               }
            } catch (Exception var3) {
               throw a(var3);
            }

            var2 = c;
            if (var15.hasKey(var2[8])) {
               int var19;
               int var35 = var19 = var15.O(var2[8]);

               label104: {
                  try {
                     if (var35 < 0) {
                        var35 = 0;
                        break label104;
                     }
                  } catch (Exception var7) {
                     throw a(var7);
                  }

                  var35 = var19;
               }

               o = var35;
            }

            var2 = c;
            if (var15.hasKey(var2[25])) {
               int var20;
               int var37 = var20 = var15.O(var2[25]);

               label170: {
                  try {
                     if (var37 < 100) {
                        var37 = 100;
                        break label170;
                     }
                  } catch (Exception var5) {
                     throw a(var5);
                  }

                  try {
                     if (var20 > 1000) {
                        var37 = 1000;
                        break label170;
                     }
                  } catch (Exception var6) {
                     throw a(var6);
                  }

                  var37 = var20;
               }

               M = var37;
            }

         } catch (Exception var14) {
         }
      }
   }

   public static void w() {
      try {
         t6 var0;
         t6 var10000 = var0 = new t6();
         String[] var1 = c;
         var10000.k(var1[28], K);
         var0.k(var1[4], p);
         var0.k(var1[23], E);
         var0.k(var1[26], G);
         var0.k(var1[20], Q);
         var0.k(var1[9], w);
         var0.k(var1[10], o);
         var0.k(var1[32], M);
         qm.N(var1[7], var0.toString());
      } catch (Exception var2) {
      }
   }

   static {
      String[] var13 = new String[]{
         "Oscar's Grind", // [0]
         "streak", // [1]
         "stop", // [2]
         "Paroli", // [3]
         "money", // [4]
         "money", // [5]
         "bet", // [6]
         "taixiu_config", // [7]
         "rounds", // [8]
         "take", // [9]
         "rounds", // [10]
         "take", // [11]
         "Bẻ liên tục", // [12]
         "Theo cầu bệt", // [13]
         "D'Alembert", // [14]
         "Cố định Tài", // [15]
         "Gấp thếp (x2)", // [16]
         "side", // [17]
         "Theo cửa đông", // [18]
         "Fibonacci", // [19]
         "stop", // [20]
         "taixiu_config", // [21]
         "Lặp cửa cuối", // [22]
         "bet", // [23]
         "Cầu 1-1", // [24]
         "mult", // [25]
         "streak", // [26]
         "Labouchere", // [27]
         "side", // [28]
         "Theo cửa ít", // [29]
         "Theo cầu ngắn", // [30]
         "1-3-2-6", // [31]
         "mult", // [32]
         "Cố định Xỉu", // [33]
         "Bẻ cầu bệt", // [34]
         "Cố định" // [35]
      };
      c = var13;
      long var1 = 8306025895400196969L;
      long[] var0 = new long[4];
      int var4 = 0;
      String var5 = "é¸\u00833n\u0086K¡ÿ¾~Tn\u0086Kj";
      int var6 = "é¸\u00833n\u0086K¡ÿ¾~Tn\u0086Kj".length();
      int var3 = 0;

      label45:
      while(true) {
         int var28 = var3;
         var3 += 8;
         byte[] var7 = var5.substring(var28, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var20 = var0;
         var28 = var4++;
         long var38 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var46 = -1;

         while(true) {
            long var56 = var38 ^ var1;
            switch (var46) {
               case 0:
                  var20[var28] = var56;
                  if (var3 >= var6) {
                     String[] var21 = new String[10];
                     String[] var18 = c;
                     var21[0] = var18[18];
                     var21[1] = var18[29];
                     var21[2] = var18[15];
                     var21[3] = var18[33];
                     var21[4] = var18[13];
                     var21[5] = var18[34];
                     var21[6] = var18[24];
                     var21[7] = var18[22];
                     var21[8] = var18[30];
                     var21[9] = var18[12];
                     W = var21;
                     z = new String[]{var18[35], var18[16], var18[19], var18[14], var18[3], var18[31], var18[27], var18[0]};
                     p = 1;
                     E = (int)var0[2];
                     G = (int)var0[1];
                     Q = (int)var0[3];
                     M = (int)var0[0];
                     break label45;
                  }
                  break;
               default:
                  var20[var28] = var56;
                  if (var3 < var6) {
                     continue label45;
                  }

                  var5 = "Ïàª\u0005n\u0086lyî¥s\u0089n\u0086Ko";
                  var6 = "Ïàª\u0005n\u0086lyî¥s\u0089n\u0086Ko".length();
                  var3 = 0;
            }

            var28 = var3;
            var3 += 8;
            var7 = var5.substring(var28, var3).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var20 = var0;
            var28 = var4++;
            var38 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var46 = 0;
         }
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
