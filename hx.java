import java.util.Random;

public final class hx extends Thread {
   private int S = 0;
   private qk x;
   public static int[] d;
   private static Random N;
   public static int I;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] e;
   private static final Long[] f;

   private int A() {
      int var1 = N.nextInt(this.x.Q.size());
      t6 var3;
      t6 var10000 = var3 = this.x.V(var1);
      String[] var2 = a;
      I = var10000.O(var2[3]);
      return var3.O(var2[1]);
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var21 = new String[4];
      int var19 = 0;
      String var18 = "{,\u0014\n$\u0016X\u0003r,\u0010";
      int var20 = "{,\u0014\n$\u0016X\u0003r,\u0010".length();
      char var17 = 7;
      int var25 = -1;

      label83:
      while(true) {
         byte var10000 = 26;
         ++var25;
         String var10001 = var18.substring(var25, var25 + var17);
         byte var10002 = -1;

         while(true) {
            label78: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               byte var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label78;
                  }

                  var67 = var49;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var76 = var67[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var76 = 5;
                        break;
                     case 1:
                        var76 = 87;
                        break;
                     case 2:
                        var76 = 122;
                        break;
                     case 3:
                        var76 = 113;
                        break;
                     case 4:
                        var76 = 115;
                        break;
                     case 5:
                        var76 = 109;
                        break;
                     default:
                        var76 = 50;
                  }

                  var67[var10006] = (char)(var76 ^ var10004 ^ var76);
                  ++var22;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var10004 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var10004 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var63 = new String(var43);
            switch (var10002) {
               case 0:
                  var21[var19++] = var63;
                  if ((var25 += var17) >= var20) {
                     a = var21;
                     long var8 = 961637666615633699L;
                     long[] var14 = new long[3];
                     int var11 = 0;
                     String var12 = "\u0081,V±\u0017¶\u009aåÀ\u0006=G¡\u008b\u0005¶áJp°B®\u00137";
                     int var13 = "\u0081,V±\u0017¶\u009aåÀ\u0006=G¡\u008b\u0005¶áJp°B®\u00137".length();
                     int var10 = 0;

                     do {
                        int var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10).getBytes("ISO-8859-1");
                        var34 = var11++;
                        long var64 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var8;
                        boolean var54 = true;
                        var14[var34] = var64;
                     } while(var10 < var13);

                     b = var14;
                     c = new Integer[3];
                     long var0 = 5363095233578889336L;
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "J¶C&Cèª\u0084\u000eù\u0006Y\u009f#\u008c\u007fHf¬\\>\u0084üß";
                     int var5 = "J¶C&Cèª\u0084\u000eù\u0006Y\u009f#\u008c\u007fHf¬\\>\u0084üß".length();
                     int var2 = 0;

                     label49:
                     while(true) {
                        int var36 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                        long[] var27 = var6;
                        var36 = var3++;
                        long var46 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while(true) {
                           long var66 = var46 ^ var0;
                           switch (var55) {
                              case 0:
                                 var27[var36] = var66;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Long[5];
                                    N = new Random();
                                    return;
                                 }
                                 break;
                              default:
                                 var27[var36] = var66;
                                 if (var2 < var5) {
                                    continue label49;
                                 }

                                 var4 = "\nX Ü\"ÙïI\u001a*NJ+Ê\n ";
                                 var5 = "\nX Ü\"ÙïI\u001a*NJ+Ê\n ".length();
                                 var2 = 0;
                           }

                           var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var27 = var6;
                           var36 = var3++;
                           var46 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var63;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label83;
                  }

                  var18 = "P\u001c\"JŹ\u0017GylẾJ\u001c\u0004Fp+A\u0001\u0000\u0003\thẽ\u0002J\u0000\u001fỮpl\u0015ị\u0001\u0007s-\u0019+\u001a\u0013H";
                  var20 = "P\u001c\"JŹ\u0017GylẾJ\u001c\u0004Fp+A\u0001\u0000\u0003\thẽ\u0002J\u0000\u001fỮpl\u0015ị\u0001\u0007s-\u0019+\u001a\u0013H".length();
                  var17 = '!';
                  var25 = -1;
            }

            var10000 = 27;
            ++var25;
            var10001 = var18.substring(var25, var25 + var17);
            var10002 = 0;
         }
      }
   }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9384;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30624) & 32767;
      if (f[var3] == null) {
         f[var3] = new Long(e[var3] ^ var1);
      }

      return f[var3];
   }
}
