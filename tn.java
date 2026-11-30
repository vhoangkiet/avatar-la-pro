import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;
import vn.lapro.GameMidlet;

public final class tn {
   public static final Random v;
   private static final short[] b;
   private static short[] g;
   private static int[] C;
   public static String S;
   private static final String[] a;
   private static final long[] c;
   private static final Integer[] d;

   public static void k() {
      g = new short[91];
      C = new int[91];

      for(int var0 = 0; var0 <= 90; ++var0) {
         g[var0] = b[90 - var0];
         if (g[var0] == 0) {
            C[var0] = a(23459, 620704994574588024L);
         } else {
            C[var0] = (b[var0] << 10) / g[var0];
         }
      }

   }

   public static int V(int var0) {
      if ((var0 = G(var0)) >= 0 && var0 < 90) {
         return b[var0];
      } else if (var0 >= 90 && var0 < 180) {
         return b[180 - var0];
      } else {
         return var0 >= 180 && var0 < 270 ? -b[var0 - 180] : -b[360 - var0];
      }
   }

   public static int L(int var0) {
      if ((var0 = G(var0)) >= 0 && var0 < 90) {
         return g[var0];
      } else if (var0 >= 90 && var0 < 180) {
         return -g[180 - var0];
      } else {
         return var0 >= 180 && var0 < 270 ? -g[var0 - 180] : g[360 - var0];
      }
   }

   public static int q(int var0, int var1) {
      boolean var2 = _j.c();
      int var3;
      if (var0 == 0) {
         var3 = var1 > 0 ? 90 : 270;
         if (var2) {
            return var3;
         }
      }

      int var4 = Math.abs((var1 << 10) / var0);
      var3 = 0;

      while(true) {
         int var10000;
         label55: {
            if (var3 > 90) {
               var10000 = 0;
               if (!var2) {
                  break label55;
               }

               var3 = 0;
               if (var2) {
                  break;
               }
            }

            var10000 = C[var3];
         }

         if (var10000 < var4) {
            ++var3;
            if (var2) {
               continue;
            }
         }

         var3 = var3;
         break;
      }

      var4 = var3;
      if (var1 >= 0 && var0 < 0) {
         var4 = 180 - var3;
      }

      if (var1 < 0 && var0 < 0) {
         var4 += 180;
      }

      if (var1 >= 0 || var0 < 0) {
         return var4;
      } else {
         var3 = 360 - var4;
         return var3;
      }
   }

   public static int G(int var0) {
      if (var0 >= 360) {
         var0 -= 360;
      }

      if (var0 < 0) {
         var0 += 360;
      }

      return var0;
   }

   public static int e() {
      return v.nextInt() % 2;
   }

   public static int W(int var0) {
      return v.nextInt(var0);
   }

   public static int p(int var0, int var1) {
      return v.nextInt(2) == 0 ? var0 : var1;
   }

   public static int h(int var0) {
      return var0 >= 0 ? var0 : -var0;
   }

   public static void A() {
      GameMidlet.c = R(w1.U);
      _z.Q = R(GameMidlet.b);
      d9.t = R(S);
   }

   public static int W(int var0, int var1, int var2, int var3) {
      if ((var0 = (var0 - var2) * (var0 - var2) + (var1 - var3) * (var1 - var3)) <= 0) {
         return 0;
      } else {
         var1 = (var0 + 1) / 2;

         do {
            var2 = var1;
            var1 = var1 / 2 + var0 / (var1 << 1);
         } while(Math.abs(var2 - var1) > 1);

         return var1;
      }
   }

   private static byte[] i(byte[] var0) {
      if (var0 != null) {
         for(int var1 = 0; var1 < var0.length; ++var1) {
            var0[var1] = (byte)(~var0[var1]);
         }
      }

      return var0;
   }

   public static void v(String var0, byte[] var1) {
      try {
         var1 = i(var1);
         RecordStore var4;
         RecordStore var10000 = var4 = RecordStore.openRecordStore(a[3] + var0, true);

         label20: {
            try {
               if (var10000.getNumRecords() > 0) {
                  var4.setRecord(1, var1, 0, var1.length);
                  break label20;
               }
            } catch (Exception var2) {
               throw a(var2);
            }

            var4.addRecord(var1, 0, var1.length);
         }

         var4.closeRecordStore();
      } catch (Exception var3) {
         var3.getMessage();
      }
   }

   public static byte[] X(String var0) {
      try {
         RecordStore var1;
         var3 = (var1 = RecordStore.openRecordStore(a[1] + var0, false)).getRecord(1);
         var1.closeRecordStore();
      } catch (Exception var2) {
         return null;
      }

      return i(var3);
   }

   public static void b(String var0, String var1) {
      try {
         v(var0, var1.getBytes(a[0]));
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public static String R(String var0) {
      byte[] var3;
      byte[] var10000 = var3 = X(var0);

      try {
         if (var10000 == null) {
            return null;
         }
      } catch (Exception var2) {
         throw a(var2);
      }

      try {
         return new String(var3, a[2]);
      } catch (Exception var1) {
         return new String(var3);
      }
   }

   public static Image M(int var0, int var1, int var2, int var3, Image var4) {
      int[] var5 = new int[var2 * var3];
      var4.getRGB(var5, 0, var2, var0, var1, var2, var3);
      return Image.createRGBImage(var5, var2, var3, true);
   }

   public static Image N(byte[] var0) {
      return Image.createImage(var0, 0, var0.length);
   }

   public static void h() {
      _t.w = 1;

      for(int var0 = 0; var0 < _6.w()._Y.size(); ++var0) {
         li var1 = (li)_6.w()._Y.elementAt(var0);
         _t.w += var1.R.hashCode();
      }

      _t.o().O();
   }

   public static InputStream J(String var0) {
      return "".getClass().getResourceAsStream(var0);
   }

   public static Image D(Image var0, int var1) {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();
      int[] var4 = new int[var2 * var3];
      var0.getRGB(var4, 0, var2, 0, 0, var2, var3);

      for(int var5 = 0; var5 < var4.length; ++var5) {
         if (var4[var5] == var1) {
            var4[var5] = a(20008, 4215647685967924722L);
         }
      }

      return Image.createRGBImage(var4, var2, var3, true);
   }

   static {
      String[] var13 = new String[4];
      int var11 = 0;
      String var10 = "\u007fd@l2\u0005fqV\u0013E";
      int var12 = "\u007fd@l2\u0005fqV\u0013E".length();
      char var9 = 5;
      int var16 = -1;

      label64:
      while(true) {
         byte var10000 = 85;
         ++var16;
         String var10001 = var10.substring(var16, var16 + var9);
         byte var10002 = -1;

         while(true) {
            label59: {
               char[] var34 = var10001.toCharArray();
               int var10004 = var34.length;
               int var14 = 0;
               byte var37 = var10000;
               var30 = var34;
               int var22 = var10004;
               char[] var48;
               int var10006;
               if (var10004 <= 1) {
                  var48 = var34;
                  var10004 = var10000;
                  var10006 = var14;
               } else {
                  var37 = var10000;
                  var22 = var10004;
                  if (var10004 <= var14) {
                     break label59;
                  }

                  var48 = var34;
                  var10004 = var10000;
                  var10006 = var14;
               }

               while(true) {
                  int var57 = var48[var10006];
                  switch (var14 % 7) {
                     case 0:
                        var57 = 127;
                        break;
                     case 1:
                        var57 = 101;
                        break;
                     case 2:
                        var57 = 83;
                        break;
                     case 3:
                        var57 = 20;
                        break;
                     case 4:
                        var57 = 95;
                        break;
                     case 5:
                        var57 = 79;
                        break;
                     default:
                        var57 = 53;
                  }

                  var48[var10006] = (char)(var57 ^ var10004 ^ var57);
                  ++var14;
                  if (var37 == 0) {
                     var10006 = var37;
                     var48 = var30;
                     var10004 = var37;
                  } else {
                     if (var22 <= var14) {
                        break;
                     }

                     var48 = var30;
                     var10004 = var37;
                     var10006 = var14;
                  }
               }
            }

            String var46 = new String(var30);
            switch (var10002) {
               case 0:
                  var13[var11++] = var46;
                  if ((var16 += var9) >= var12) {
                     a = var13;
                     long var0 = 1541653140457363275L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "aÃ5íãÁ°Ì\u0081ä~¯ß|¥F";
                     int var5 = "aÃ5íãÁ°Ì\u0081ä~¯ß|¥F".length();
                     int var2 = 0;

                     do {
                        int var24 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var24, var2).getBytes("ISO-8859-1");
                        var24 = var3++;
                        long var47 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        boolean var39 = true;
                        var6[var24] = var47;
                     } while(var2 < var5);

                     c = var6;
                     d = new Integer[2];
                     v = new Random();
                     b = new short[]{0, 18, 36, 54, 71, 89, 107, 125, 143, 160, 178, 195, 213, 230, 248, 265, 282, 299, 316, 333, 350, 367, 384, 400, 416, 433, 449, 465, 481, 496, 512, 527, 543, 558, 573, 587, 602, 616, 630, 644, 658, 672, 685, 698, 711, 724, 737, 749, 761, 773, 784, 796, 807, 818, 828, 839, 849, 859, 868, 878, 887, 896, 904, 912, 920, 928, 935, 943, 949, 956, 962, 968, 974, 979, 984, 989, 994, 998, 1002, 1005, 1008, 1011, 1014, 1016, 1018, 1020, 1022, 1023, 1023, 1024, 1024};
                     return;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var46;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label64;
                  }

                  var10 = "\b\u00137\u001bE\u0005\u0011\u0006!d2";
                  var12 = "\b\u00137\u001bE\u0005\u0011\u0006!d2".length();
                  var9 = 5;
                  var16 = -1;
            }

            var10000 = 34;
            ++var16;
            var10001 = var10.substring(var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 987;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return d[var3];
   }
}
