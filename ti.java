public final class ti implements Runnable {
   public static boolean I;
   private static boolean[] j;
   public static Thread f;
   public static hx w;
   private static final String a;
   private static final long[] b;
   private static final Long[] c;

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   public static void Q() {
      // $FF: Couldn't be decompiled
   }

   static {
      char[] var10003 = "?Ẫ\u0014İỼ\u000b,KŊķOBE%\u0003ỶD\u0001IỄ\"K(UT\u0005T}K<]Ã\\".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var34 = 95;
      char[] var10002 = var10003;
      int var19 = var10004;
      char[] var40;
      byte var50;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var40 = var10003;
         var10005 = var8;
         var50 = var10003[var8];
         var10007 = 95;
         var10006 = (char)var50;
         switch (var8 % 7) {
            case 0:
               var50 = 52;
               break;
            case 1:
               var50 = 4;
               break;
            case 2:
               var50 = 107;
               break;
            case 3:
               var50 = 126;
               break;
            case 4:
               var50 = 122;
               break;
            case 5:
               var50 = 58;
               break;
            default:
               var50 = 20;
         }
      } else {
         var34 = 95;
         var19 = var10004;
         if (var10004 <= var8) {
            String var46 = new String(var10003);
            var19 = -1;
            a = var46;
            long var9 = 3166928287178803947L;
            long[] var14 = new long[4];
            int var11 = 0;
            String var12 = "\t\u0080\u0098\u001c±\u0088ÄÀzO\u0007\tÍ\u0011è@";
            int var13 = "\t\u0080\u0098\u001c±\u0088ÄÀzO\u0007\tÍ\u0011è@".length();
            int var10 = 0;

            label91:
            while(true) {
               var19 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var19, var10).getBytes("ISO-8859-1");
               long[] var18 = var14;
               var19 = var11++;
               long var32 = ((long)var16[0] & 255L) << 56 | ((long)var16[1] & 255L) << 48 | ((long)var16[2] & 255L) << 40 | ((long)var16[3] & 255L) << 32 | ((long)var16[4] & 255L) << 24 | ((long)var16[5] & 255L) << 16 | ((long)var16[6] & 255L) << 8 | (long)var16[7] & 255L;
               byte var38 = -1;

               while(true) {
                  long var48 = var32 ^ var9;
                  switch (var38) {
                     case 0:
                        var18[var19] = var48;
                        if (var10 >= var13) {
                           b = var14;
                           c = new Long[4];
                           j = new boolean[2];
                           return;
                        }
                        break;
                     default:
                        var18[var19] = var48;
                        if (var10 < var13) {
                           continue label91;
                        }

                        var12 = "+\u0094\u0099\u0094\u001cHe \u007fÚÛ S\u009a ~";
                        var13 = "+\u0094\u0099\u0094\u001cHe \u007fÚÛ S\u009a ~".length();
                        var10 = 0;
                  }

                  var19 = var10;
                  var10 += 8;
                  var16 = var12.substring(var19, var10).getBytes("ISO-8859-1");
                  var18 = var14;
                  var19 = var11++;
                  var32 = ((long)var16[0] & 255L) << 56 | ((long)var16[1] & 255L) << 48 | ((long)var16[2] & 255L) << 40 | ((long)var16[3] & 255L) << 32 | ((long)var16[4] & 255L) << 24 | ((long)var16[5] & 255L) << 16 | ((long)var16[6] & 255L) << 8 | (long)var16[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var40 = var10003;
         var10005 = var8;
         var50 = var10003[var8];
         var10007 = 95;
         var10006 = (char)var50;
         switch (var8 % 7) {
            case 0:
               var50 = 52;
               break;
            case 1:
               var50 = 4;
               break;
            case 2:
               var50 = 107;
               break;
            case 3:
               var50 = 126;
               break;
            case 4:
               var50 = 122;
               break;
            case 5:
               var50 = 58;
               break;
            default:
               var50 = 20;
         }
      }

      while(true) {
         var40[var10005] = (char)(var10006 ^ var10007 ^ var50);
         ++var8;
         if (var34 == 0) {
            var40 = var10002;
            var10005 = var34;
            var50 = var10002[var34];
            var10007 = var34;
            var10006 = (char)var50;
            switch (var8 % 7) {
               case 0:
                  var50 = 52;
                  break;
               case 1:
                  var50 = 4;
                  break;
               case 2:
                  var50 = 107;
                  break;
               case 3:
                  var50 = 126;
                  break;
               case 4:
                  var50 = 122;
                  break;
               case 5:
                  var50 = 58;
                  break;
               default:
                  var50 = 20;
            }
         } else {
            if (var19 <= var8) {
               String var43 = new String(var10002);
               var19 = -1;
               a = var43;
               long var0 = 3166928287178803947L;
               long[] var6 = new long[4];
               int var3 = 0;
               String var4 = "\t\u0080\u0098\u001c±\u0088ÄÀzO\u0007\tÍ\u0011è@";
               int var5 = "\t\u0080\u0098\u001c±\u0088ÄÀzO\u0007\tÍ\u0011è@".length();
               int var2 = 0;

               label37:
               while(true) {
                  var19 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
                  long[] var10000 = var6;
                  var19 = var3++;
                  long var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                  byte var36 = -1;

                  while(true) {
                     long var45 = var30 ^ var0;
                     switch (var36) {
                        case 0:
                           var10000[var19] = var45;
                           if (var2 >= var5) {
                              b = var6;
                              c = new Long[4];
                              j = new boolean[2];
                              return;
                           }
                           break;
                        default:
                           var10000[var19] = var45;
                           if (var2 < var5) {
                              continue label37;
                           }

                           var4 = "+\u0094\u0099\u0094\u001cHe \u007fÚÛ S\u009a ~";
                           var5 = "+\u0094\u0099\u0094\u001cHe \u007fÚÛ S\u009a ~".length();
                           var2 = 0;
                     }

                     var19 = var2;
                     var2 += 8;
                     var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
                     var10000 = var6;
                     var19 = var3++;
                     var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                     var36 = 0;
                  }
               }
            }

            var40 = var10002;
            var10005 = var8;
            var50 = var10002[var8];
            var10007 = var34;
            var10006 = (char)var50;
            switch (var8 % 7) {
               case 0:
                  var50 = 52;
                  break;
               case 1:
                  var50 = 4;
                  break;
               case 2:
                  var50 = 107;
                  break;
               case 3:
                  var50 = 126;
                  break;
               case 4:
                  var50 = 122;
                  break;
               case 5:
                  var50 = 58;
                  break;
               default:
                  var50 = 20;
            }
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 21086) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
