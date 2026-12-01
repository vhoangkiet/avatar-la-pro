package avatar;

final class ct implements Runnable {
   private int I;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] d;
   private static final Long[] e;

   public final void run() {
      boolean var1 = _j.R();
      switch (this.I) {
         case 1:
            int var8 = 0;

            while(true) {
               if (var8 < _6._h.size()) {
                  label141: {
                     mu var10;
                     (var10 = (mu)_6._h.elementAt(var8)).O = false;
                     if (var1) {
                        break;
                     }

                     label142: {
                        de.Y = true;
                        if (var10.j == 2) {
                           var10.f = (short)a(721, 9192284002747408687L);
                           if (!var1) {
                              break label142;
                           }
                        }

                        if (var10.j == 3) {
                           var10.f = (short)a(7030, 3688579777281194123L);
                           if (!var1) {
                              break label142;
                           }
                        }

                        var10.f = (short)a(6251, 1762054685755964308L);
                     }

                     var10.T = false;
                     m9.d[var10.W * m9.h + var10.x] = var10.f;
                     ep.u().U(_6._v, var8, 100);
                     String[] var12 = a;
                     vo.a(var12[0]);
                     long var16 = System.currentTimeMillis();

                     label77:
                     while(true) {
                        long var11 = var16;

                        while(true) {
                           if (!de.Y) {
                              break label77;
                           }

                           var16 = System.currentTimeMillis();
                           if (var1) {
                              break;
                           }

                           if (var16 - var11 > b(1603, 2959162766870995727L)) {
                              de.Y = false;
                              _6.H(1000);
                              var12 = a;
                              vo.I(var12[1]);
                              if (!var1) {
                                 break label141;
                              }
                           }

                           _6.H(50);
                           if (var1) {
                              break label77;
                           }
                        }
                     }

                     _6.H(550);
                     ++var8;
                     if (!var1) {
                        continue;
                     }
                  }
               }

               String[] var14 = a;
               vo.I(var14[4]);
               break;
            }

            return;
         case 2:
            int var2 = 0;

            int var10000;
            label136: {
               label135:
               while(var2 < _6._h.size()) {
                  mu var3;
                  (var3 = (mu)_6._h.elementAt(var2)).O = false;
                  var10000 = var3.V;
                  if (var1) {
                     break label136;
                  }

                  if (var10000 != -1 && var3.Z < 5) {
                     if (var3.A) {
                        de.Y = true;
                        _6.w().C(var2, 7);
                     }

                     if (var3.y) {
                        de.Y = true;
                        _6.w().C(var2, 3);
                     }

                     if (var3.C < 80) {
                        de.Y = true;
                        _6.w().C(var2, 2);
                     }

                     if (de.Y) {
                        long var15 = System.currentTimeMillis();

                        label123:
                        while(true) {
                           long var4 = var15;

                           while(true) {
                              if (!de.Y) {
                                 break label123;
                              }

                              var15 = System.currentTimeMillis();
                              if (var1) {
                                 break;
                              }

                              if (var15 - var4 > b(24862, 3144953125349885011L)) {
                                 de.Y = false;
                                 _6.H(1000);
                                 String[] var6 = a;
                                 vo.I(var6[2]);
                                 if (!var1) {
                                    break label135;
                                 }
                              }

                              _6.H(50);
                              if (var1) {
                                 break label123;
                              }
                           }
                        }

                        _6.H(550);
                     }
                  }

                  ++var2;
                  if (var1) {
                     break;
                  }
               }

               var10000 = 0;
            }

            var2 = var10000;

            while(var2 < _6._S.size()) {
               mq var9;
               if ((var9 = (mq)_6._S.elementAt(var2)).n[1]) {
                  _6.w().O((mq)var9, 120);
               }

               if (var9.n[0]) {
                  _6.w().O((mq)var9, 121);
               }

               if (var9.K <= 80) {
                  _6.w().O((mq)var9, 122);
                  if (var9.K <= 80) {
                     --var2;
                  }
               }

               ++var2;
               if (var1) {
                  break;
               }
            }

            vo.I(a[3]);
         default:
      }
   }

   ct(_6 var1, int var2) {
      this.I = var2;
   }

   static {
      String[] var21 = new String[]{
         "Đang tưới nước...", // [0]
         "Có lỗi xảy ra.", // [1]
         "Có lỗi xảy ra.", // [2]
         "Đã chăm sóc xong!", // [3]
         "Đã tưới nước xong!" // [4]
      };
      a = var21;
      long var8 = 752519123905645985L;
      long[] var14 = new long[3];
      int var11 = 0;
      String var12 = "T%æAX^v\u0010a§¾ôùVlõËýÛ_M\u009du«";
      int var13 = "T%æAX^v\u0010a§¾ôùVlõËýÛ_M\u009du«".length();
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
      c = new Integer[3];
      long var0 = 395032909228741928L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = ".Þnbê\u0097_[,j~\u008d*Ã8\u0007";
      int var5 = ".Þnbê\u0097_[,j~\u008d*Ã8\u0007".length();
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25599;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 25933) & 32767;
      if (e[var3] == null) {
         e[var3] = new Long(d[var3] ^ var1);
      }

      return e[var3];
   }
}
