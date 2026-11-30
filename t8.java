public class t8 implements hm {
   private final wn w;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] d;
   private static final Long[] e;

   t8(wn var1) {
      this.w = var1;
   }

   public final void l() {
      StringBuffer var10000 = new StringBuffer();
      String[] var1 = a;
      var10000.append(var1[13]).append(this.w.n).append(var1[7]).append(1).toString();
      sj.V().i(this.w.n, 1);
   }

   private t8() {
   }

   public static boolean F(String param0) {
      // $FF: Couldn't be decompiled
   }

   public static boolean x(String param0) {
      // $FF: Couldn't be decompiled
   }

   public static int T(String param0, int param1) {
      // $FF: Couldn't be decompiled
   }

   public static int[] t(String param0) {
      // $FF: Couldn't be decompiled
   }

   public static String f(int var0) {
      try {
         if (var0 == 1) {
            return a[2];
         }
      } catch (NullPointerException var2) {
         throw a(var2);
      }

      try {
         return var0 == 2 ? a[14] : "?";
      } catch (NullPointerException var1) {
         throw a(var1);
      }
   }

   public static int[] H(int var0, int var1, int var2, int var3, float var4) {
      label42: {
         try {
            if (var1 != 0 && var1 == var0) {
               break label42;
            }
         } catch (NullPointerException var8) {
            throw a(var8);
         }

         ++var3;
         double var5;
         double var10000 = var5 = Math.ceil((double)var2 * (double)var4);

         label24: {
            try {
               if (var10000 > (double)3.0E7F) {
                  var10 = a(171, 2442331293693564206L);
                  break label24;
               }
            } catch (NullPointerException var7) {
               throw a(var7);
            }

            var10 = (int)var5;
         }

         var2 = var10;
         return new int[]{var0, var2, var3};
      }

      var3 = 0;
      return new int[]{var0, var2, var3};
   }

   public static int[] Y(int[] param0, int param1) {
      // $FF: Couldn't be decompiled
   }

   public static int K(int var0) {
      try {
         if (var0 == 1) {
            return 2;
         }
      } catch (NullPointerException var2) {
         throw a(var2);
      }

      try {
         return var0 == 2 ? 1 : 0;
      } catch (NullPointerException var1) {
         throw a(var1);
      }
   }

   public static int[] o(String param0) {
      // $FF: Couldn't be decompiled
   }

   public static long[] P(String var0) {
      try {
         if (var0 == null) {
            return null;
         }
      } catch (NumberFormatException var7) {
         throw a(var7);
      }

      int var1;
      int var10000 = var1 = var0.lastIndexOf(58);

      try {
         if (var10000 < 0) {
            return null;
         }
      } catch (NumberFormatException var6) {
         throw a(var6);
      }

      String var8;
      int var9;
      var10000 = var9 = (var8 = var0.substring(var1 + 1)).indexOf(47);

      try {
         if (var10000 < 0) {
            return null;
         }
      } catch (NumberFormatException var5) {
         throw a(var5);
      }

      try {
         long[] var2;
         (var2 = new long[2])[0] = Long.parseLong(G(var8.substring(0, var9)));
         var2[1] = Long.parseLong(G(var8.substring(var9 + 1)));
         return var2;
      } catch (NumberFormatException var3) {
         return null;
      } catch (NullPointerException var4) {
         return null;
      }
   }

   public static String G(String param0) {
      // $FF: Couldn't be decompiled
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   static {
      String[] var21 = new String[17];
      int var19 = 0;
      String var18 = "NS\u0005áS\u0016k\u0003HÚ\u0002\u0003JÛ\u0005\u0003FỲ\u0019\u0007UẄ\u0018+lCừ\nJIọeZ\u0016<vÚ\u0005\n\\ẚ\u0002+ĬÕhďẌ\u0018\u00022\u001b\u0004JÛ\u00051\u0004FỲ\u00191\u0013JIọeZ\u0016<vÚ\u0005+K×&>X\u0004ƪT\u0003JÛ\u0005\u0005>Ī\u0005ỈP\t}V\b+\u0010\u0004|$\u001b\u0003FỲ\u0019";
      int var20 = "NS\u0005áS\u0016k\u0003HÚ\u0002\u0003JÛ\u0005\u0003FỲ\u0019\u0007UẄ\u0018+lCừ\nJIọeZ\u0016<vÚ\u0005\n\\ẚ\u0002+ĬÕhďẌ\u0018\u00022\u001b\u0004JÛ\u00051\u0004FỲ\u00191\u0013JIọeZ\u0016<vÚ\u0005+K×&>X\u0004ƪT\u0003JÛ\u0005\u0005>Ī\u0005ỈP\t}V\b+\u0010\u0004|$\u001b\u0003FỲ\u0019".length();
      char var17 = 7;
      int var24 = -1;

      label74:
      while(true) {
         byte var10000 = 47;
         ++var24;
         String var10001 = var18.substring(var24, var24 + var17);
         byte var10002 = -1;

         while(true) {
            label69: {
               char[] var44 = var10001.toCharArray();
               int var10004 = var44.length;
               int var22 = 0;
               byte var47 = var10000;
               var40 = var44;
               int var30 = var10004;
               char[] var60;
               int var10006;
               if (var10004 <= 1) {
                  var60 = var44;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var47 = var10000;
                  var30 = var10004;
                  if (var10004 <= var22) {
                     break label69;
                  }

                  var60 = var44;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var69 = var60[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var69 = 49;
                        break;
                     case 1:
                        var69 = 20;
                        break;
                     case 2:
                        var69 = 67;
                        break;
                     case 3:
                        var69 = 36;
                        break;
                     case 4:
                        var69 = 18;
                        break;
                     case 5:
                        var69 = 25;
                        break;
                     default:
                        var69 = 103;
                  }

                  var60[var10006] = (char)(var69 ^ var10004 ^ var69);
                  ++var22;
                  if (var47 == 0) {
                     var10006 = var47;
                     var60 = var40;
                     var10004 = var47;
                  } else {
                     if (var30 <= var22) {
                        break;
                     }

                     var60 = var40;
                     var10004 = var47;
                     var10006 = var22;
                  }
               }
            }

            String var57 = new String(var40);
            switch (var10002) {
               case 0:
                  var21[var19++] = var57;
                  if ((var24 += var17) >= var20) {
                     a = var21;
                     long var8 = 7563832628030057721L;
                     long[] var14 = new long[2];
                     int var11 = 0;
                     String var12 = "\u0091²®ng\u0098ºWð~_¯\u0086¡Äï";
                     int var13 = "\u0091²®ng\u0098ºWð~_¯\u0086¡Äï".length();
                     int var10 = 0;

                     do {
                        int var32 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var32, var10).getBytes("ISO-8859-1");
                        var32 = var11++;
                        long var58 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var8;
                        boolean var49 = true;
                        var14[var32] = var58;
                     } while(var10 < var13);

                     b = var14;
                     c = new Integer[2];
                     long var0 = 6359654038689498276L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "F\u0018Ï\u0000&\u0015 ÝFÇE$kù5\u009a";
                     int var5 = "F\u0018Ï\u0000&\u0015 ÝFÇE$kù5\u009a".length();
                     int var2 = 0;

                     do {
                        int var34 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                        var34 = var3++;
                        long var59 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        boolean var50 = true;
                        var6[var34] = var59;
                     } while(var2 < var5);

                     d = var6;
                     e = new Long[2];
                     return;
                  }

                  var17 = var18.charAt(var24);
                  break;
               default:
                  var21[var19++] = var57;
                  if ((var24 += var17) < var20) {
                     var17 = var18.charAt(var24);
                     continue label74;
                  }

                  var18 = "MNỊb]\u0011;qÝ\u0002,LÐ!9_\u0003ƭS\u0007Rẃ\u001f,KDỬ";
                  var20 = "MNỊb]\u0011;qÝ\u0002,LÐ!9_\u0003ƭS\u0007Rẃ\u001f,KDỬ".length();
                  var17 = 19;
                  var24 = -1;
            }

            var10000 = 40;
            ++var24;
            var10001 = var18.substring(var24, var24 + var17);
            var10002 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21893;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 8436) & 32767;
      if (e[var3] == null) {
         e[var3] = new Long(d[var3] ^ var1);
      }

      return e[var3];
   }
}
