import java.util.Vector;

public final class wx implements hm {
   public static boolean i;
   private int O;
   public static boolean D;
   public static String[] L;
   public static String Z;
   public static boolean A;
   public static int K;
   public static String T;
   public static boolean I;
   public static final Vector h;
   public static boolean n;
   public static boolean X;
   public static String x;
   public static int d;
   private static final String[] b;
   private static final long[] a;
   private static final Integer[] c;

   public wx(int var1) {
      this.O = var1;
   }

   public final void l() {
      // $FF: Couldn't be decompiled
   }

   private void K() {
      boolean var1 = _j.c();
      String[] var8 = b;
      _b var2 = _b.v(var8[22]);
      String[] var10000;
      if (Z == null) {
         var10000 = new String[0];
      } else {
         c2.X();
         String var4 = ";";
         String var3 = Z;
         Vector var5 = new Vector();
         if (!var3.endsWith(var4)) {
            var3 = var3 + var4;
         }

         int var6 = 0;
         int var7 = var3.indexOf(var4);

         label70: {
            while(var7 != -1) {
               var17 = var5;
               if (!var1) {
                  break label70;
               }

               var5.addElement(var3.substring(var6, var7));
               var6 = var7 + var4.length();
               var7 = var3.indexOf(var4, var6);
               if (!var1) {
                  break;
               }
            }

            var17 = var5;
         }

         String[] var13 = new String[var17.size()];
         var5.copyInto(var13);
         var10000 = var13;
      }

      String[] var9 = var10000;
      boolean var10 = false;
      int var12 = 0;

      label59: {
         while(true) {
            if (var12 < var9.length) {
               var10000 = var9;
               if (!var1) {
                  break;
               }

               if (var9[var12].length() > 0) {
                  var10 = true;
                  if (!var1) {
                     ++var12;
                     if (var1) {
                        continue;
                     }
                  }
               } else {
                  ++var12;
                  if (var1) {
                     continue;
                  }
               }
            }

            if (!var10) {
               break label59;
            }

            var8 = b;
            var2.A(var8[20]);
            var12 = 0;
            if (var12 >= var9.length) {
               break label59;
            }

            var10000 = var9;
            break;
         }

         while(true) {
            if (var10000[var12].length() > 0) {
               String var10001 = var9[var12];
               StringBuffer var10002 = new StringBuffer();
               var8 = b;
               var2.v(var10001, var10002.append(var8[2]).append(var12).toString(), h.contains(var9[var12]));
            }

            ++var12;
            if (!var1 || var12 >= var9.length) {
               break;
            }

            var10000 = var9;
         }
      }

      var8 = b;
      var2.A(var8[14]);
      var2.v(var8[5], var8[16], n);
      var2.v(x, var8[4], X);
      var2.v(var8[10], var8[15], I);
      var2.A(var8[3]);
      var2.f(var8[24], var8[23], 2500, 6000, 500, K, var8[11]);
      q1 var11 = new q1(this, var2, var9);
      var2.l = var11;
      var2.y();
   }

   private static void D(String var0) {
      StringBuffer var10000 = new StringBuffer();
      String[] var1 = b;
      String var2;
      vo.B(var2 = var10000.append(var1[18]).append(var0).append(var1[21]).toString());
      vo.I(var2);
   }

   static void y(wx var0, _b var1, String[] var2) {
      String[] var5 = var2;
      _b var4 = var1;
      String[] var3 = b;
      n = var1.c(var3[6], n);
      X = var1.c(var3[8], X);
      I = var1.c(var3[12], I);

      for(int var6 = 0; var6 < var5.length; ++var6) {
         if (var5[var6].length() != 0) {
            StringBuffer var10001 = new StringBuffer();
            var3 = b;
            if (var4.c(var10001.append(var3[1]).append(var6).toString(), true)) {
               if (!h.contains(var5[var6])) {
                  h.addElement(var5[var6]);
               }
            } else {
               h.removeElement(var5[var6]);
            }
         }
      }

      K = var4.p(b[25], K);
   }

   static {
      String[] var13 = new String[27];
      int var11 = 0;
      String var10 = "\u001b5tC\u0012ĎÚ\u0014( N]lH\u0003\u00140c\u0003\u00140c\b.(ôBU?Hẫ\u0006\b/tMFz\u000e;5tC\u0012ĎÚ\u0014( N]lH\u0004\u0018/s_\f4\u0010C\fawT\b4cYF\u0006\b/tMFz\u0014\u001b5tC\u0012jH\u001f`rCF~O\u001f`cCVz\u000e.ằ Gẍk\u001b\u0014ẑi\f^ẾR\u0002\u00173\t\u001b5tC~p\\\u0013.\r, o\fYwNZ4rỽ\\x\u0004;5tC\t\u001b5tC~p\\\u0013.\u0004\u0018/s_\u00108¡o\fV~U\u0012`sờ\u0012tRẽ.\u001b8ỡn\fģü\u001b\u0011(ởE\u0012ĎỢ\u0014' OZỶXZ.ăBU?B8ỡn\f\\õUZ4ắX\u0012~N\u000e/ XÞr\u001b\u00140c\fFmƋạ# GZv\u001b\u000e(ựO\u0012wRẽ. OÓ|\u001b\u000e(aC\u0012kÚ\u0019`kDÓ|\u001b\u0014(é\f.¬m\f|OxZ.àC\r\u008dT`AYFp\u001b\u0014 y\fAẢ\u001b\u0019(ặB\u0012wẄ\u000e`tẉF?Xộ`tDÆq\\Z\"áC\u0012|S\u0015`đẓ\\?P\u0012) Nẓq\u001b\u000eữt\fSjO\u0015`tÀ_?U\n#!\u0002\u0012]ẚ\u0014`nÆ\\?Oổ4 MGkTZ4ìA\u0012qK\u0019`t^ƂỄXZ+hE\u0012kSẋ# D[ỘUZ#áO\u0012kS\u001b/ XÓ|\u001b\u0011(áO\u0012qS\u0093\r9 i\fģẨOZ%vI\\k\u0004\b/aA\u0010>%lMK?X\u00125yữ\\?P\u00125";
      int var12 = "\u001b5tC\u0012ĎÚ\u0014( N]lH\u0003\u00140c\u0003\u00140c\b.(ôBU?Hẫ\u0006\b/tMFz\u000e;5tC\u0012ĎÚ\u0014( N]lH\u0004\u0018/s_\f4\u0010C\fawT\b4cYF\u0006\b/tMFz\u0014\u001b5tC\u0012jH\u001f`rCF~O\u001f`cCVz\u000e.ằ Gẍk\u001b\u0014ẑi\f^ẾR\u0002\u00173\t\u001b5tC~p\\\u0013.\r, o\fYwNZ4rỽ\\x\u0004;5tC\t\u001b5tC~p\\\u0013.\u0004\u0018/s_\u00108¡o\fV~U\u0012`sờ\u0012tRẽ.\u001b8ỡn\fģü\u001b\u0011(ởE\u0012ĎỢ\u0014' OZỶXZ.ăBU?B8ỡn\f\\õUZ4ắX\u0012~N\u000e/ XÞr\u001b\u00140c\fFmƋạ# GZv\u001b\u000e(ựO\u0012wRẽ. OÓ|\u001b\u000e(aC\u0012kÚ\u0019`kDÓ|\u001b\u0014(é\f.¬m\f|OxZ.àC\r\u008dT`AYFp\u001b\u0014 y\fAẢ\u001b\u0019(ặB\u0012wẄ\u000e`tẉF?Xộ`tDÆq\\Z\"áC\u0012|S\u0015`đẓ\\?P\u0012) Nẓq\u001b\u000eữt\fSjO\u0015`tÀ_?U\n#!\u0002\u0012]ẚ\u0014`nÆ\\?Oổ4 MGkTZ4ìA\u0012qK\u0019`t^ƂỄXZ+hE\u0012kSẋ# D[ỘUZ#áO\u0012kS\u001b/ XÓ|\u001b\u0011(áO\u0012qS\u0093\r9 i\fģẨOZ%vI\\k\u0004\b/aA\u0010>%lMK?X\u00125yữ\\?P\u00125".length();
      char var9 = 14;
      int var17 = -1;

      label73:
      while(true) {
         byte var10000 = 66;
         ++var17;
         String var10001 = var10.substring(var17, var17 + var9);
         byte var10002 = -1;

         while(true) {
            label68: {
               char[] var39 = var10001.toCharArray();
               int var10004 = var39.length;
               int var14 = 0;
               byte var42 = var10000;
               var33 = var39;
               int var24 = var10004;
               char[] var55;
               int var10006;
               if (var10004 <= 1) {
                  var55 = var39;
                  var10004 = var10000;
                  var10006 = var14;
               } else {
                  var42 = var10000;
                  var24 = var10004;
                  if (var10004 <= var14) {
                     break label68;
                  }

                  var55 = var39;
                  var10004 = var10000;
                  var10006 = var14;
               }

               while(true) {
                  int var64 = var55[var10006];
                  switch (var14 % 7) {
                     case 0:
                        var64 = 56;
                        break;
                     case 1:
                        var64 = 2;
                        break;
                     case 2:
                        var64 = 66;
                        break;
                     case 3:
                        var64 = 110;
                        break;
                     case 4:
                        var64 = 112;
                        break;
                     case 5:
                        var64 = 93;
                        break;
                     default:
                        var64 = 121;
                  }

                  var55[var10006] = (char)(var64 ^ var10004 ^ var64);
                  ++var14;
                  if (var42 == 0) {
                     var10006 = var42;
                     var55 = var33;
                     var10004 = var42;
                  } else {
                     if (var24 <= var14) {
                        break;
                     }

                     var55 = var33;
                     var10004 = var42;
                     var10006 = var14;
                  }
               }
            }

            String var52 = new String(var33);
            switch (var10002) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     b = var13;
                     long var0 = 5045424608479513222L;
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "vÙ52`È\u007f\u0015mú\u0083$gBØ\u0004";
                     int var5 = "vÙ52`È\u007f\u0015mú\u0083$gBØ\u0004".length();
                     int var2 = 0;

                     label44:
                     while(true) {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                        long[] var19 = var6;
                        var26 = var3++;
                        long var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while(true) {
                           long var54 = var36 ^ var0;
                           switch (var44) {
                              case 0:
                                 var19[var26] = var54;
                                 if (var2 >= var5) {
                                    a = var6;
                                    c = new Integer[4];
                                    h = new Vector();
                                    n = false;
                                    X = false;
                                    x = "";
                                    d = 0;
                                    return;
                                 }
                                 break;
                              default:
                                 var19[var26] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u008cîÖ\u008b\u0085Á\u0017ïË} yÚu|!";
                                 var5 = "\u008cîÖ\u008b\u0085Á\u0017ïË} yÚu|!".length();
                                 var2 = 0;
                           }

                           var26 = var2;
                           var2 += 8;
                           var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                           var19 = var6;
                           var26 = var3++;
                           var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var52;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label73;
                  }

                  var10 = "\u0004#mM\f79xO\u001egÛ\u001blbP]";
                  var12 = "\u0004#mM\f79xO\u001egÛ\u001blbP]".length();
                  var9 = 4;
                  var17 = -1;
            }

            var10000 = 78;
            ++var17;
            var10001 = var10.substring(var17, var17 + var9);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28819;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return c[var3];
   }
}
