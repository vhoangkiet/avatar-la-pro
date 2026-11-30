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
      // $FF: Couldn't be decompiled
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
      String[] var5 = new String[20];
      int var3 = 0;
      String var2 = "q\u000b.\b\u0006Q=\u0007q\u000b.\b\u0006Q=\u0003}\b%\u0006j\n2\u00020L\u0004~\u000e0\u0000\u000by\u001a6\u0002\u001d[?v\t+\n\u0003}\b%\u0004~\u000e0\u0000\u0006|\u001d#\n-V\u0004t\u00004\b\u000by\u001a6\u0002\u001d[?v\t+\n\u0004{\u0000+\u0003\u0007~\u00061\u0005+V7\u0006j\n2\u00020L\u0005|\n.\f;\u0006|\u001d#\n-V\u0004t\u00004\b\u0004{\u0000+\u0003";
      int var4 = "q\u000b.\b\u0006Q=\u0007q\u000b.\b\u0006Q=\u0003}\b%\u0006j\n2\u00020L\u0004~\u000e0\u0000\u000by\u001a6\u0002\u001d[?v\t+\n\u0003}\b%\u0004~\u000e0\u0000\u0006|\u001d#\n-V\u0004t\u00004\b\u000by\u001a6\u0002\u001d[?v\t+\n\u0004{\u0000+\u0003\u0007~\u00061\u0005+V7\u0006j\n2\u00020L\u0005|\n.\f;\u0006|\u001d#\n-V\u0004t\u00004\b\u0004{\u0000+\u0003".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 26;
         ++var8;
         String var10001 = var2.substring(var8, var8 + var1);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label50;
                  }

                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               }

               while(true) {
                  int var45 = var36[var10006];
                  switch (var6 % 7) {
                     case 0:
                        var45 = 2;
                        break;
                     case 1:
                        var45 = 117;
                        break;
                     case 2:
                        var45 = 88;
                        break;
                     case 3:
                        var45 = 119;
                        break;
                     case 4:
                        var45 = 88;
                        break;
                     case 5:
                        var45 = 34;
                        break;
                     default:
                        var45 = 74;
                  }

                  var36[var10006] = (char)(var45 ^ var10004 ^ var45);
                  ++var6;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var10004 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var10004 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var35 = new String(var20);
            switch (var10002) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     y = true;
                     n = true;
                     J = true;
                     X = true;
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label55;
                  }

                  var2 = "2D`Bu\u00070H\u007fKe\u0018y";
                  var4 = "2D`Bu\u00070H\u007fKe\u0018y".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = 84;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
