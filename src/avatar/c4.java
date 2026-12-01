package avatar;

import java.util.Hashtable;

public final class c4 {
   private static final Hashtable R;
   private static String i;
   private static int D;
   private static boolean G;
   private static final long[] a;
   private static final Long[] b;

   public static void R(int var0) {
      String var1 = "";

      try {
         label35: {
            try {
               if (_t.o() == null || _t.o().HD == null) {
                  break label35;
               }
            } catch (Exception var3) {
               throw a(var3);
            }

            var1 = _t.o().HD.L();
         }
      } catch (Exception var4) {
      }

      if (var1 == null) {
         var1 = "";
      }

      try {
         i = var1;
         if (!R.containsKey(i)) {
            R.put(i, new Integer(0));
         }
      } catch (Exception var2) {
         throw a(var2);
      }

      D = var0;
      G = true;
   }

   public static void T(int var0) {
      if (!G) {
         D = var0;
         G = true;
      } else {
         int var1;
         if ((var1 = var0 - D) != 0) {
            D = var0;
            Integer var2;
            int var3 = (var2 = (Integer)R.get(i)) != null ? var2 : 0;
            R.put(i, new Integer(var3 + var1));
         }
      }
   }

   public static int T() {
      Integer var0;
      return (var0 = (Integer)R.get(i)) != null ? var0 : 0;
   }

   public static String V(int var0) {
      boolean var1 = _j.c();
      if (var0 == 0) {
         return "0";
      } else {
         boolean var2 = var0 < 0;
         long var3 = (long)var0;
         if (var2) {
            var3 = -var3;
         }

         String var8 = "";

         String var10000;
         while(true) {
            if (var3 > 0L) {
               long var6 = var3 % a(4935, 734240059309666735L);
               var3 /= a(18158, 2304742999908967431L);
               var10000 = String.valueOf(var6);
               if (!var1) {
                  break;
               }

               String var5 = var10000;
               if (var3 > 0L) {
                  String var10001;
                  StringBuffer var9;
                  while(true) {
                     if (var5.length() < 3) {
                        var9 = new StringBuffer();
                        var10001 = "0";
                        if (!var1) {
                           break;
                        }

                        var5 = var9.append("0").append(var5).toString();
                        if (var1) {
                           continue;
                        }
                     }

                     var9 = (new StringBuffer()).append(".").append(var5);
                     var10001 = var8;
                     break;
                  }

                  var8 = var9.append(var10001).toString();
                  if (var1) {
                     continue;
                  }
               }

               var8 = var5 + var8;
               if (var1) {
                  continue;
               }
            }

            if (var2) {
               return "-" + var8;
            }

            var10000 = "+" + var8;
            break;
         }

         return var10000;
      }
   }

   static {
      int var9 = 0;

      long var0 = 375507606114869138L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "\u000f\u0006\u0099\\;ì\u00adÕ\u001aÊ\u0005¡\u0080Ëx}";
      int var5 = "\u000f\u0006\u0099\\;ì\u00adÕ\u001aÊ\u0005¡\u0080Ëx}".length();
      int var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
         boolean var10003 = true;
         var6[var10001] = var10004;
      } while(var2 < var5);

      a = var6;
      b = new Long[2];
      R = new Hashtable();
      i = "";
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 8936) & 32767;
      if (b[var3] == null) {
         b[var3] = new Long(a[var3] ^ var1);
      }

      return b[var3];
   }
}
