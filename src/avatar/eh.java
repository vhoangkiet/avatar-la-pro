package avatar;

public final class eh {
   private static final char[] E;
   private static final byte[] g;
   private static final String[] a;

   public static char[] V(byte[] var0) {
      int var1 = var0.length;
      var0 = var0;
      int var2 = ((var1 << 2) + 2) / 3;
      char[] var3 = new char[(var1 + 2) / 3 << 2];
      int var4 = 0;

      for(int var5 = 0; var4 < var1; ++var5) {
         int var6 = var0[var4++] & 255;

         int var10000;
         label63: {
            try {
               if (var4 < var1) {
                  var10000 = var0[var4++] & 255;
                  break label63;
               }
            } catch (IllegalArgumentException var13) {
               throw a(var13);
            }

            var10000 = 0;
         }

         int var7 = var10000;

         label55: {
            try {
               if (var4 < var1) {
                  var10000 = var0[var4++] & 255;
                  break label55;
               }
            } catch (IllegalArgumentException var12) {
               throw a(var12);
            }

            var10000 = 0;
         }

         int var8 = var10000;
         int var9 = var6 >>> 2;
         var6 = (var6 & 3) << 4 | var7 >>> 4;
         var7 = (var7 & 15) << 2 | var8 >>> 6;
         var8 &= 63;

         int var28;
         char var10002;
         label47: {
            try {
               var3[var5++] = E[var9];
               var3[var5++] = E[var6];
               var22 = var3;
               var28 = var5;
               if (var5 < var2) {
                  var10002 = E[var7];
                  break label47;
               }
            } catch (IllegalArgumentException var11) {
               throw a(var11);
            }

            var10002 = '=';
         }

         label40: {
            try {
               var22[var28] = var10002;
               var23 = var3;
               ++var5;
               var28 = var5;
               if (var5 < var2) {
                  var10002 = E[var8];
                  break label40;
               }
            } catch (IllegalArgumentException var10) {
               throw a(var10);
            }

            var10002 = '=';
         }

         var23[var28] = var10002;
      }

      return var3;
   }

    public static byte[] O(String object) {
        Object object2;
        int n2;
        boolean bl;
        block29: {
            bl = _j.c();
            object = ((String)object).toCharArray();
            try {
                if (n2 % 4 != 0) {
                    throw new IllegalArgumentException(a[1]);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw eh.a(illegalArgumentException);
            }
            for (n2 = (v277574).length; n2 > 0; --n2) {
                try {
                    try {
                        object2 = object[n2 - 1];
                        if (bl) {
                            if (object2 != 61) break;
                            continue;
                        }
                        break block29;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw eh.a(illegalArgumentException);
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw eh.a(illegalArgumentException);
                }
            }
            object2 = n2 * 3 / 4;
        }
        int n3 = object2;
        byte[] byArray = new byte[object2];
        int n4 = 0;
        int n5 = 0;
        while (n4 < n2) {
            block30: {
                block31: {
                    Object object3;
                    Object object4;
                    Object object5 = object[n4++];
                    Object object6 = object[n4++];
                    try {
                        object4 = n4 < n2 ? (Object)object[n4++] : 65;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw eh.a(illegalArgumentException);
                    }
                    int n6 = object4;
                    try {
                        object3 = n4 < n2 ? (Object)object[n4++] : 65;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw eh.a(illegalArgumentException);
                    }
                    int n7 = object3;
                    try {
                        try {
                            try {
                                if (object5 > 127 || object6 > 127) break block30;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw eh.a(illegalArgumentException);
                            }
                            if (n6 > 127) break block30;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw eh.a(illegalArgumentException);
                        }
                        if (n7 > 127) break block30;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw eh.a(illegalArgumentException);
                    }
                    object5 = g[object5];
                    object6 = g[object6];
                    n6 = g[n6];
                    n7 = g[n7];
                    try {
                        try {
                            try {
                                if (object5 < 0 || object6 < 0) break block31;
                            }
                            catch (IllegalArgumentException illegalArgumentException) {
                                throw eh.a(illegalArgumentException);
                            }
                            if (n6 < 0) break block31;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw eh.a(illegalArgumentException);
                        }
                        if (n7 < 0) break block31;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw eh.a(illegalArgumentException);
                    }
                    object5 = object5 << 2 | object6 >>> 4;
                    object6 = (object6 & 0xF) << 4 | n6 >>> 2;
                    n6 = (n6 & 3) << 6 | n7;
                    try {
                        byArray[n5++] = (byte)object5;
                        if (n5 < n3) {
                            byArray[n5++] = (byte)object6;
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw eh.a(illegalArgumentException);
                    }
                    if (n5 >= n3) continue;
                    byArray[n5++] = (byte)n6;
                    if (bl) continue;
                }
                String[] stringArray = a;
                throw new IllegalArgumentException(stringArray[2]);
            }
            throw new IllegalArgumentException(a[0]);
        }
        return byArray;
    }

   private eh() {
   }

   static {
      int var22 = 0;
      int var23 = 0;

      String[] var5 = new String[]{
         "Illegal character in Base64 encoded data.", // [0]
         "Length of Base64 encoded input string is not a multiple of 4.", // [1]
         "Illegal character in Base64 encoded data." // [2]
      };
      a = var5;
      E = new char[64];
      int var7 = 0;

      for(char var8 = 'A'; var8 <= 'Z'; E[var7++] = var8++) {
      }

      for(char var15 = 'a'; var15 <= 'z'; E[var7++] = var15++) {
      }

      for(char var16 = '0'; var16 <= '9'; E[var7++] = var16++) {
      }

      E[var7++] = '+';
      E[var7] = '/';
      g = new byte[128];
      var7 = 0;

      try {
         while(var7 < g.length) {
            g[var7] = -1;
            ++var7;
         }
      } catch (IllegalArgumentException var10) {
         throw a(var10);
      }

      var7 = 0;

      try {
         while(var7 < 64) {
            g[E[var7]] = (byte)var7;
            ++var7;
         }

      } catch (IllegalArgumentException var9) {
         throw a(var9);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }
}
