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
               if (var10000.V(a[4])) {
                  E = var13.G(a[7]);
               }
            } catch (Exception var11) {
               throw a(var11);
            }

            try {
               if (var13.V(a[22])) {
                  k = var13.G(a[6]);
               }
            } catch (Exception var6) {
               throw a(var6);
            }

            try {
               if (var13.V(a[0])) {
                  M = var13.G(a[12]);
               }
            } catch (Exception var10) {
               throw a(var10);
            }

            try {
               if (var13.V(a[24])) {
                  j = var13.G(a[21]);
               }
            } catch (Exception var5) {
               throw a(var5);
            }

            try {
               if (var13.V(a[23])) {
                  G = var13.G(a[19]);
               }
            } catch (Exception var9) {
               throw a(var9);
            }

            try {
               if (var13.V(a[11])) {
                  g = var13.Q(a[9]);
               }
            } catch (Exception var4) {
               throw a(var4);
            }

            try {
               if (var13.V(a[25])) {
                  Q = var13.Q(a[1]);
               }
            } catch (Exception var8) {
               throw a(var8);
            }

            try {
               if (var13.V(a[13])) {
                  P = var13.Q(a[2]);
               }
            } catch (Exception var3) {
               throw a(var3);
            }

            try {
               if (var13.V(a[5])) {
                  b = var13.Q(a[20]);
               }
            } catch (Exception var7) {
               throw a(var7);
            }

            try {
               if (var13.V(a[3])) {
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
      String[] var9 = new String[26];
      int var7 = 0;
      String var6 = "?3`b3F>\n<(pI;Y\u001a45m\b;/jL\u0016\\%)\t).kA)]91\"\u0005-*xJ.\b>)vO\u0016\\%)\n?3`e4\\;<*j\u0005-*xJ.\r;'kI\u0005F3)2pJ=F\t-*xJ.y?.2\u001aiw#\u0016c\u0019bi|*\bi\u000fbqv#\u0010v\u0007lhj,\u001ei\t-*xJ.y?.2\u0007?3`b3F>\b;/jL\u0016\\%)\u0005hr#\u0015j\t).kA)]91\"\r;'kI\u0005F3)2pJ=F\u000bhv#\u0015j\u0019ck|(\u0014\u000eou#\u0011v\u0004bgs5\u0015j\u000fc\t.2vG1E?1#\b>)vO\u0016\\%)\u0004>)vO\n?3`e4\\;<*j\t.2vG1E?1#";
      int var8 = "?3`b3F>\n<(pI;Y\u001a45m\b;/jL\u0016\\%)\t).kA)]91\"\u0005-*xJ.\b>)vO\u0016\\%)\n?3`e4\\;<*j\u0005-*xJ.\r;'kI\u0005F3)2pJ=F\t-*xJ.y?.2\u001aiw#\u0016c\u0019bi|*\bi\u000fbqv#\u0010v\u0007lhj,\u001ei\t-*xJ.y?.2\u0007?3`b3F>\b;/jL\u0016\\%)\u0005hr#\u0015j\t).kA)]91\"\r;'kI\u0005F3)2pJ=F\u000bhv#\u0015j\u0019ck|(\u0014\u000eou#\u0011v\u0004bgs5\u0015j\u000fc\t.2vG1E?1#\b>)vO\u0016\\%)\u0004>)vO\n?3`e4\\;<*j\t.2vG1E?1#".length();
      char var5 = 7;
      int var12 = -1;

      label55:
      while(true) {
         byte var10000 = 96;
         ++var12;
         String var10001 = var6.substring(var12, var12 + var5);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var31 = var10001.toCharArray();
               int var10004 = var31.length;
               int var10 = 0;
               byte var34 = var10000;
               var26 = var31;
               int var19 = var10004;
               char[] var43;
               int var10006;
               if (var10004 <= 1) {
                  var43 = var31;
                  var10004 = var10000;
                  var10006 = var10;
               } else {
                  var34 = var10000;
                  var19 = var10004;
                  if (var10004 <= var10) {
                     break label50;
                  }

                  var43 = var31;
                  var10004 = var10000;
                  var10006 = var10;
               }

               while(true) {
                  int var52 = var43[var10006];
                  switch (var10 % 7) {
                     case 0:
                        var52 = 61;
                        break;
                     case 1:
                        var52 = 38;
                        break;
                     case 2:
                        var52 = 121;
                        break;
                     case 3:
                        var52 = 68;
                        break;
                     case 4:
                        var52 = 58;
                        break;
                     case 5:
                        var52 = 85;
                        break;
                     default:
                        var52 = 54;
                  }

                  var43[var10006] = (char)(var52 ^ var10004 ^ var52);
                  ++var10;
                  if (var34 == 0) {
                     var10006 = var34;
                     var43 = var26;
                     var10004 = var34;
                  } else {
                     if (var19 <= var10) {
                        break;
                     }

                     var43 = var26;
                     var10004 = var34;
                     var10006 = var10;
                  }
               }
            }

            String var42 = new String(var26);
            switch (var10002) {
               case 0:
                  var9[var7++] = var42;
                  if ((var12 += var5) >= var8) {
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
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var42;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label55;
                  }

                  var6 = "\\K\u0014-\n^J\u0012+Y;xVW\u000f";
                  var8 = "\\K\u0014-\n^J\u0012+Y;xVW\u000f".length();
                  var5 = 4;
                  var12 = -1;
            }

            var10000 = 2;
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
