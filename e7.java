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
               if (var10000.V(b[7])) {
                  w = var10.G(b[7]);
               }
            } catch (Exception var5) {
               throw a(var5);
            }

            try {
               if (var10.V(b[0])) {
                  _d.s8 = var10.G(b[0]);
               }
            } catch (Exception var8) {
               throw a(var8);
            }

            try {
               if (var10.V(b[14])) {
                  _d.sn = var10.G(b[14]);
               }
            } catch (Exception var4) {
               throw a(var4);
            }

            try {
               if (var10.V(b[4])) {
                  W = var10.G(b[4]);
               }
            } catch (Exception var7) {
               throw a(var7);
            }

            try {
               if (var10.V(b[10])) {
                  a = var10.G(b[10]);
               }
            } catch (Exception var3) {
               throw a(var3);
            }

            try {
               if (var10.V(b[15])) {
                  G = var10.G(b[15]);
               }
            } catch (Exception var6) {
               throw a(var6);
            }

            var1 = b;
            if (var10.V(var1[6])) {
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
      String[] var9 = new String[16];
      int var7 = 0;
      String var6 = "x$\u0018&\u001d\u0017II\u0019\tx$\u0018&\u001d\u0017LB\u0003\fy$\u0019%\"\u001cvo3\u0003(\u0007\tx$\u0018&\u001d\u0017II\u0019\nx$\u0006,\u001f&kg$\u0007\u000en(\u0014$\u0004\u001cfU\"\u001a'\r\u001be\fy$\u0019%\"\u001cvo3\u0003(\u0007\bk4\u0001&8\u0017nf\u000en(\u0014$\u0004\u001cfU\"\u001a'\r\u001be\nx$\u0006,\u001f&kg$\u0007\tn$\u0019,\u001f\u0017II\u0019\bk4\u0001&8\u0017nf\tn$\u0019,\u001f\u0017II\u0019\tn$\u0019,\u001f\u0017LB\u0003";
      int var8 = "x$\u0018&\u001d\u0017II\u0019\tx$\u0018&\u001d\u0017LB\u0003\fy$\u0019%\"\u001cvo3\u0003(\u0007\tx$\u0018&\u001d\u0017II\u0019\nx$\u0006,\u001f&kg$\u0007\u000en(\u0014$\u0004\u001cfU\"\u001a'\r\u001be\fy$\u0019%\"\u001cvo3\u0003(\u0007\bk4\u0001&8\u0017nf\u000en(\u0014$\u0004\u001cfU\"\u001a'\r\u001be\nx$\u0006,\u001f&kg$\u0007\tn$\u0019,\u001f\u0017II\u0019\bk4\u0001&8\u0017nf\tn$\u0019,\u001f\u0017II\u0019\tn$\u0019,\u001f\u0017LB\u0003".length();
      char var5 = '\t';
      int var12 = -1;

      label55:
      while(true) {
         byte var10000 = 3;
         ++var12;
         String var10001 = var6.substring(var12, var12 + var5);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var30 = var10001.toCharArray();
               int var10004 = var30.length;
               int var10 = 0;
               byte var33 = var10000;
               var25 = var30;
               int var18 = var10004;
               char[] var42;
               int var10006;
               if (var10004 <= 1) {
                  var42 = var30;
                  var10004 = var10000;
                  var10006 = var10;
               } else {
                  var33 = var10000;
                  var18 = var10004;
                  if (var10004 <= var10) {
                     break label50;
                  }

                  var42 = var30;
                  var10004 = var10000;
                  var10006 = var10;
               }

               while(true) {
                  int var51 = var42[var10006];
                  switch (var10 % 7) {
                     case 0:
                        var51 = 9;
                        break;
                     case 1:
                        var51 = 66;
                        break;
                     case 2:
                        var51 = 118;
                        break;
                     case 3:
                        var51 = 74;
                        break;
                     case 4:
                        var51 = 104;
                        break;
                     case 5:
                        var51 = 113;
                        break;
                     default:
                        var51 = 1;
                  }

                  var42[var10006] = (char)(var51 ^ var10004 ^ var51);
                  ++var10;
                  if (var33 == 0) {
                     var10006 = var33;
                     var42 = var25;
                     var10004 = var33;
                  } else {
                     if (var18 <= var10) {
                        break;
                     }

                     var42 = var25;
                     var10004 = var33;
                     var10006 = var10;
                  }
               }
            }

            String var41 = new String(var25);
            switch (var10002) {
               case 0:
                  var9[var7++] = var41;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     long var2 = 4058625703493573132L;
                     long var28 = 7299967956199479814L ^ var2;
                     boolean var20 = true;
                     long var0 = var28;
                     e = (int)var0;
                     w = true;
                     W = true;
                     a = true;
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var41;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label55;
                  }

                  var6 = "r.\u0012,\u0017\u001dFH\t\td.\u0013&\u0015\u001dFH\t";
                  var8 = "r.\u0012,\u0017\u001dFH\t\td.\u0013&\u0015\u001dFH\t".length();
                  var5 = '\t';
                  var12 = -1;
            }

            var10000 = 9;
            ++var12;
            var10001 = var6.substring(var12, var12 + var5);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
