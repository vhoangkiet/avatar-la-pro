package avatar;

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

    public static boolean F(String string) {
        block7: {
            try {
                if (string == null) {
                    return false;
                }
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
            try {
                try {
                    if (!string.startsWith(a[4]) && !string.startsWith(a[16])) break block7;
                }
                catch (NullPointerException nullPointerException) {
                    throw t8.a(nullPointerException);
                }
                return true;
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
        }
        return false;
    }

    public static boolean x(String string) {
        block13: {
            try {
                if (string == null) {
                    return false;
                }
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
            try {
                if (string.startsWith(a[15])) {
                    return true;
                }
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
            try {
                if (string.indexOf(a[10]) >= 0) {
                    return true;
                }
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
            try {
                try {
                    if (!string.startsWith(a[0]) || string.indexOf(a[5]) < 0) break block13;
                }
                catch (NullPointerException nullPointerException) {
                    throw t8.a(nullPointerException);
                }
                return true;
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
        }
        return false;
    }

    public static int T(String string, int n2) {
        int n3 = string.length();
        try {
            while (true) {
                try {
                    if (n2 >= n3 || string.charAt(n2) != ' ') break;
                }
                catch (NullPointerException nullPointerException) {
                    throw t8.a(nullPointerException);
                }
                ++n2;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw t8.a(nullPointerException);
        }
        int n4 = 0;
        int n5 = 0;
        while (true) {
            try {
                try {
                    if (n2 >= n3 || !Character.isDigit(string.charAt(n2))) break;
                }
                catch (NullPointerException nullPointerException) {
                    throw t8.a(nullPointerException);
                }
                if (n5 >= 3) break;
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
            n4 = n4 * 10 + (string.charAt(n2) - 48);
            ++n2;
            ++n5;
        }
        try {
            if (n5 == 0) {
                return -1;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw t8.a(nullPointerException);
        }
        return n4;
    }

    public static int[] t(String string) {
        try {
            if (string == null) {
                return null;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw t8.a(nullPointerException);
        }
        int[] nArray = new int[40];
        int n2 = 0;
        int n3 = 0;
        int n4 = string.length();
        while (true) {
            try {
                if (n3 >= n4 || n2 + 2 > nArray.length) break;
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
            int n5 = string.indexOf(10, n3);
            if (n5 < 0) {
                n5 = n4;
            }
            String string2 = string.substring(n3, n5);
            n3 = n5 + 1;
            String[] stringArray = a;
            if (string2.indexOf(stringArray[1]) < 0) continue;
            if (string2.indexOf(stringArray[11]) >= 0) {
                n5 = 1;
            } else {
                stringArray = a;
                if (string2.indexOf(stringArray[3]) < 0) continue;
                n5 = 2;
            }
            int n6 = -1;
            int n7 = string2.indexOf(a[12]);
            if (n7 > 0) {
                int n8 = n7;
                try {
                    while (true) {
                        try {
                            if (n8 <= 0 || !Character.isDigit(string2.charAt(n8 - 1))) break;
                        }
                        catch (NullPointerException nullPointerException) {
                            throw t8.a(nullPointerException);
                        }
                        --n8;
                    }
                }
                catch (NullPointerException nullPointerException) {
                    throw t8.a(nullPointerException);
                }
                if (n8 < n7) {
                    n6 = Integer.parseInt(string2.substring(n8, n7));
                }
            }
            nArray[n2++] = n5;
            nArray[n2++] = n6;
        }
        try {
            if (n2 == 0) {
                return null;
            }
        }
        catch (NullPointerException nullPointerException) {
            throw t8.a(nullPointerException);
        }
        int[] nArray2 = new int[n2];
        System.arraycopy(nArray, 0, nArray2, 0, n2);
        return nArray2;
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
         int var10;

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

    public static String G(String string) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c10 = string.charAt(i2);
            try {
                try {
                    if (c10 < '0' || c10 > '9') continue;
                }
                catch (NullPointerException nullPointerException) {
                    throw t8.a(nullPointerException);
                }
                stringBuffer.append(c10);
                continue;
            }
            catch (NullPointerException nullPointerException) {
                throw t8.a(nullPointerException);
            }
        }
        return stringBuffer.toString();
    }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   static {
      String[] var21 = new String[]{
         "Phiên #", // [0]
         "Ván", // [1]
         "Tài", // [2]
         "Xỉu", // [3]
         "Kết Quả", // [4]
         "Trạng thái", // [5]
         "Bạn đã đặt", // [6]
         ", ", // [7]
         "Tài:", // [8]
         "Xỉu:", // [9]
         "Trạng thái ván chơi", // [10]
         "Tài", // [11]
         " điểm", // [12]
         "cmd -24: ", // [13]
         "Xỉu", // [14]
         "Trạng thái ván chơi", // [15]
         "Kết quả" // [16]
      };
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
         byte[] var15 = var12.substring(var32, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
         byte[] var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var34 = var3++;
         long var59 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
         boolean var50 = true;
         var6[var34] = var59;
      } while(var2 < var5);

      d = var6;
      e = new Long[2];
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
