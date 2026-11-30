public final class e1 {
   private static final String[] n;
   private static final String[] K;
   private static final String[] L;
   private static final String[] T;
   public static int X;
   private static final String[] e;

   public static String i(String var0) {
      boolean var1 = _j.R();
      if (X != 1 && X != 2) {
         return var0;
      } else {
         var0.length();
         if (var0.length() < 2) {
            return var0;
         } else {
            String var2;
            int var4;
            String var28;
            int var10001;
            label160: {
               label153: {
                  label171: {
                     var2 = var0;
                     int var3 = X - 1;
                     var4 = var0.length();
                     char var5 = var0.charAt(var4 - 1);
                     if (var4 >= 3) {
                        char var6 = var0.charAt(var4 - 3);
                        char var7 = var0.charAt(var4 - 2);
                        var28 = K[var3];
                        String[] var9 = e;
                        char var8 = var28.charAt(var9[25].indexOf(117));
                        if ((var6 == 'u' || var6 == 'U') && (var5 == var8 || var3 == 0 && var5 == 'W') && (var7 == 'o' || var7 == 'O' || var7 == 417 || var7 == 416)) {
                           var2 = var0.substring(0, var4 - 3);
                           var3 = var6 == 'u' ? 432 : 431;
                           var4 = var7 != 'o' && var7 != 417 ? 416 : 417;
                           var28 = var2 + var3 + var4;
                           break label171;
                        }
                     }

                     int var16 = var4 - 2;

                     while(var16 >= 0) {
                        var28 = var2;
                        if (var1) {
                           break label153;
                        }

                        label122: {
                           char var18;
                           if (M(var18 = var2.charAt(var16))) {
                              String[] var23 = e;
                              if (var23[12].indexOf(var18) >= 0 || var23[19].indexOf(var18) >= 0 || var23[11].indexOf(var18) >= 0 || var23[16].indexOf(var18) >= 0) {
                                 var27 = false;
                                 break label122;
                              }

                              if (n[var3].indexOf(var18) < 0 && K[var3].indexOf(var18) < 0) {
                                 var27 = true;
                                 break label122;
                              }
                           }

                           var27 = false;
                        }

                        if (!var27) {
                           break;
                        }

                        --var16;
                        if (var1) {
                           break;
                        }
                     }

                     if (var16 >= 0) {
                        char var19 = var2.charAt(var16);
                        int var21 = 0;

                        do {
                           String[] var24 = e;
                           if (var21 >= var24[16].length()) {
                              break;
                           }

                           var28 = var24[16];
                           var10001 = var21;
                           if (var1) {
                              break label160;
                           }

                           if (var28.charAt(var21) == var19 && var5 == K[var3].charAt(var21)) {
                              if (y(var2, var16)) {
                                 var28 = var2.substring(0, var16) + var24[8].charAt(var21) + var2.substring(var16 + 1, var4 - 1);
                                 break label171;
                              }
                              break;
                           }

                           ++var21;
                        } while(!var1);
                     }

                     var28 = null;
                  }

                  var2 = var28;
               }

               if (var28 != null) {
                  return var2;
               }

               var2 = var0;
               int var13 = X - 1;
               var4 = var0.length();
               char var15 = var0.charAt(var4 - 1);
               var28 = n[var13];
               var10001 = Character.toLowerCase(var15);
            }

            int var17;
            if ((var17 = var28.indexOf(var10001)) < 0) {
               var28 = null;
            } else {
               int var20;
               if ((var20 = o(var2)) < 0) {
                  var28 = null;
               } else {
                  String[] var25 = e;
                  int var22;
                  var28 = (var22 = var25[0].indexOf(var2.charAt(var20))) < 0 ? null : (!y(var2, var20) ? null : var2.substring(0, var20) + e[19].charAt(var22 * 5 + var17) + var2.substring(var20 + 1, var4 - 1));
               }
            }

            var2 = var28;
            if (var28 != null) {
               return var2;
            } else {
               return !x(var0.charAt(var0.length() - 1)) ? x(var0) : var0;
            }
         }
      }
   }

   private static String x(String var0) {
      int var1;
      for(var1 = var0.length(); var1 > 0 && !x(var0.charAt(var1 - 1)); --var1) {
      }

      int var2;
      for(var2 = var1; var2 > 0 && x(var0.charAt(var2 - 1)); --var2) {
      }

      String var3;
      if ((var3 = var0.substring(var2, var1)).length() != 0) {
         String var4 = var3;
         int var5 = 0;

         boolean var10000;
         while(true) {
            if (var5 >= var4.length()) {
               var10000 = false;
               break;
            }

            String[] var9 = e;
            if (var9[10].indexOf(var4.charAt(var5)) >= 0) {
               var10000 = true;
               break;
            }

            ++var5;
         }

         if (var10000) {
            var4 = var3;
            if (var3.length() == 0) {
               var10000 = true;
            } else {
               for(var5 = var3.length(); var5 > 0 && !V(var4.charAt(var5 - 1)); --var5) {
               }

               if (var5 == 0) {
                  var10000 = false;
               } else {
                  int var6;
                  for(var6 = var5; var6 > 0 && V(var4.charAt(var6 - 1)); --var6) {
                  }

                  int var7;
                  for(var7 = var6; var7 > 0 && x(var4.charAt(var7 - 1)) && !V(var4.charAt(var7 - 1)); --var7) {
                     String[] var17 = e;
                     if (var17[19].indexOf(var4.charAt(var7 - 1)) >= 0) {
                        break;
                     }
                  }

                  String var8;
                  if ((var8 = var4.substring(var7, var6).toLowerCase()).equals("q") && var6 < var5 && (var4.charAt(var6) == 'u' || var4.charAt(var6) == 'U')) {
                     var8 = e[5];
                  }

                  var10000 = !z(var8) ? false : s(var4.substring(var5).toLowerCase());
               }
            }

            if (!var10000) {
               wd.z();
               if (wd.J != null && var3 != null && var3.length() != 0) {
                  String var13 = var3.toLowerCase();
                  int var14 = 0;
                  int var15 = wd.J.length - 1;

                  while(true) {
                     if (var14 > var15) {
                        var10000 = false;
                        break;
                     }

                     int var16 = var14 + var15 >>> 1;
                     int var11;
                     if ((var11 = wd.J[var16].compareTo(var13)) < 0) {
                        var14 = var16 + 1;
                     } else {
                        if (var11 <= 0) {
                           var10000 = true;
                           break;
                        }

                        var15 = var16 - 1;
                     }
                  }
               } else {
                  var10000 = false;
               }

               if (!var10000) {
                  return var0.substring(0, var2) + M(var3) + var0.substring(var1);
               }
            }
         }
      }

      return var0;
   }

   private static String M(String var0) {
      StringBuffer var1 = new StringBuffer(var0.length());

      for(int var2 = 0; var2 < var0.length(); ++var2) {
         char var3 = var0.charAt(var2);
         String[] var5 = e;
         int var4 = var5[19].indexOf(var3);
         var1.append(var4 >= 0 ? var5[0].charAt(var4 / 5) : var3);
      }

      return var1.toString();
   }

   private static boolean z(String var0) {
      for(int var1 = 0; var1 < L.length; ++var1) {
         if (L[var1].equals(var0)) {
            return true;
         }
      }

      return false;
   }

   private static boolean s(String var0) {
      for(int var1 = 0; var1 < T.length; ++var1) {
         if (T[var1].equals(var0)) {
            return true;
         }
      }

      return false;
   }

   private static int o(String var0) {
      int var1;
      int var2;
      for(var2 = var1 = var0.length() - 1; var2 > 0 && x(var0.charAt(var2 - 1)); --var2) {
      }

      int var4 = var1;
      int var5 = var1;
      int var8 = var1;
      int var7 = var2;
      String var3 = var0;
      int var9 = 0;

      for(int var10 = 0; var10 < L.length; ++var10) {
         String var11;
         if ((var11 = L[var10]).length() > var9 && var11.length() <= var8 - var7 && var3.substring(var7, var7 + var11.length()).toLowerCase().equals(var11)) {
            var9 = var11.length();
         }
      }

      for(int var6 = var9; var6 >= 0; --var6) {
         var9 = var6;
         var8 = var1;
         var7 = var2;
         var3 = var0;
         boolean var10000;
         if (var6 == 0) {
            var10000 = true;
         } else {
            int var26 = 0;

            while(true) {
               if (var26 >= L.length) {
                  var10000 = false;
                  break;
               }

               String var27;
               if ((var27 = L[var26]).length() == var9 && var9 <= var8 - var7 && var3.substring(var7, var7 + var9).toLowerCase().equals(var27)) {
                  var10000 = true;
                  break;
               }

               ++var26;
            }
         }

         if (var10000) {
            int var15 = var2 + var6;

            for(var4 = var1; var4 > var15 && !V(var0.charAt(var4 - 1)); --var4) {
            }

            for(var5 = var4; var5 > var15 && V(var0.charAt(var5 - 1)); --var5) {
            }

            if (var5 < var4) {
               break;
            }
         }
      }

      if (var5 >= var4) {
         return -1;
      } else {
         for(int var18 = var5; var18 < var4; ++var18) {
            char var16 = var0.charAt(var18);
            String[] var12 = e;
            boolean var31;
            if ((var7 = var12[8].indexOf(var16)) >= 0) {
               var31 = var7 == 2 || var7 == 4 || var7 == 9 || var7 == 11;
            } else {
               var12 = e;
               var31 = (var8 = var12[19].indexOf(var16)) >= 0 ? (var9 = var8 / 5 % 12) == 8 || var9 == 10 : false;
            }

            if (var31) {
               var12 = e;
               if (var12[0].indexOf(var0.charAt(var18)) >= 0) {
                  return var18;
               }
               break;
            }
         }

         int var19 = var4 - 1;
         char var17;
         if (var4 - var5 >= 2 && ((var17 = var0.charAt(var19)) == 'o' || var17 == 'u' || var17 == 'i' || var17 == 'y' || var17 == 'O' || var17 == 'U' || var17 == 'I' || var17 == 'Y')) {
            var1 = var19 - 1;
            String[] var30 = e;
            if (var30[0].indexOf(var0.charAt(var1)) >= 0) {
               return var1;
            }
         }

         return e[0].indexOf(var0.charAt(var19)) >= 0 ? var19 : -1;
      }
   }

   private static boolean y(String var0, int var1) {
      int var2 = var0.length();

      int var3;
      for(var3 = var1; var3 > 0 && V(var0.charAt(var3 - 1)); --var3) {
      }

      int var4;
      for(var4 = var1 + 1; var4 < var2 - 1 && V(var0.charAt(var4)); ++var4) {
      }

      int var5;
      for(var5 = var3; var5 > 0 && x(var0.charAt(var5 - 1)) && !V(var0.charAt(var5 - 1)); --var5) {
      }

      String var6;
      if ((var6 = var0.substring(var5, var3).toLowerCase()).equals("q") && var3 <= var1 && (var0.charAt(var3) == 'u' || var0.charAt(var3) == 'U')) {
         var6 = e[9];
      }

      return !z(var6) ? false : s(var0.substring(var4, var2 - 1).toLowerCase());
   }

   private static boolean V(char var0) {
      String[] var1 = e;
      return var1[0].indexOf(var0) >= 0 || var1[8].indexOf(var0) >= 0 || var1[19].indexOf(var0) >= 0;
   }

   private static boolean x(char var0) {
      return M(var0) || var0 >= 128;
   }

   private static boolean M(char var0) {
      return var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z';
   }

   static {
      String[] var5 = new String[27];
      int var3 = 0;
      String var2 = "D\frK7\u001bżÇ\u0083éƃǾ/:j DwŌ¬µñǉƲ\u0003K\u000eu\u0002U\u0001\u0005V\u000foZ$\u0002B\u0000\u0002T\u001c\u000e\u001d_+\u0014yYF\u001d_+\u0014yYF\u0002K\u0001\u000eĦ\u008b÷ÖǯǞŮħ«×öǮǁů\u0002T\u001cxÄ\u0089ẾÁữ\u0087\u0097ẞỔẤÑ¼ạ\u008aỨ\u0084ñừŧấ\u0082ỖẞỤỗ´\u0097ẘŌẌẲẓỽớỈẀỎẴẉợốẾỦẬỚỳẝẻẨỼẲỀỽắẍẖỎẄỲồ\u008f®ờæỉÔêỴỒệö»ồ÷Ẃ£³ửŁỗÿẼẘẇố³ÄỄĦẊốẕớẩẔỪỈỗẏễảỢẌẪẹỵẻỉỴẖẴảỻẉỿỊẤẂẑổ\u000eĦ\u008b÷ÖǯǞŮħ«×öǮǁů\u0018D\frK7\u001bżÇ\u0083éƃǾ/:j DwŌ¬µñǉƲ\u0002Q\u001b\u0002K\u000e\u0002B\u0001\u000eD\bxM!\u001b\u001bd(Xm\u0001;;\u000eR\bxM9\u0019\u001br(Xm\u00199;\u0002K\u000exÄ\u0089ẾÁữ\u0087\u0097ẞỔẤÑ¼ạ\u008aỨ\u0084ñừŧấ\u0082ỖẞỤỗ´\u0097ẘŌẌẲẓỽớỈẀỎẴẉợốẾỦẬỚỳẝẻẨỼẲỀỽắẍẖỎẄỲồ\u008f®ờæỉÔêỴỒệö»ồ÷Ẃ£³ửŁỗÿẼẘẇố³ÄỄĦẊốẕớẩẔỪỈỗẏễảỢẌẪẹỵẻỉỴẖẴảỻẉỿỊẤẂẑổ\u0002N\u0001\u0002F\u0001\u0005\u0014[.\u0016{\u0002F\u0001\u0002K\u0001";
      int var4 = "D\frK7\u001bżÇ\u0083éƃǾ/:j DwŌ¬µñǉƲ\u0003K\u000eu\u0002U\u0001\u0005V\u000foZ$\u0002B\u0000\u0002T\u001c\u000e\u001d_+\u0014yYF\u001d_+\u0014yYF\u0002K\u0001\u000eĦ\u008b÷ÖǯǞŮħ«×öǮǁů\u0002T\u001cxÄ\u0089ẾÁữ\u0087\u0097ẞỔẤÑ¼ạ\u008aỨ\u0084ñừŧấ\u0082ỖẞỤỗ´\u0097ẘŌẌẲẓỽớỈẀỎẴẉợốẾỦẬỚỳẝẻẨỼẲỀỽắẍẖỎẄỲồ\u008f®ờæỉÔêỴỒệö»ồ÷Ẃ£³ửŁỗÿẼẘẇố³ÄỄĦẊốẕớẩẔỪỈỗẏễảỢẌẪẹỵẻỉỴẖẴảỻẉỿỊẤẂẑổ\u000eĦ\u008b÷ÖǯǞŮħ«×öǮǁů\u0018D\frK7\u001bżÇ\u0083éƃǾ/:j DwŌ¬µñǉƲ\u0002Q\u001b\u0002K\u000e\u0002B\u0001\u000eD\bxM!\u001b\u001bd(Xm\u0001;;\u000eR\bxM9\u0019\u001br(Xm\u00199;\u0002K\u000exÄ\u0089ẾÁữ\u0087\u0097ẞỔẤÑ¼ạ\u008aỨ\u0084ñừŧấ\u0082ỖẞỤỗ´\u0097ẘŌẌẲẓỽớỈẀỎẴẉợốẾỦẬỚỳẝẻẨỼẲỀỽắẍẖỎẄỲồ\u008f®ờæỉÔêỴỒệö»ồ÷Ẃ£³ửŁỗÿẼẘẇố³ÄỄĦẊốẕớẩẔỪỈỗẏễảỢẌẪẹỵẻỉỴẖẴảỻẉỿỊẤẂẑổ\u0002N\u0001\u0002F\u0001\u0005\u0014[.\u0016{\u0002F\u0001\u0002K\u0001".length();
      char var1 = 24;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 119;
         ++var8;
         String var10001 = var2.substring(var8, var8 + var1);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var26 = var10001.toCharArray();
               int var10004 = var26.length;
               int var6 = 0;
               byte var29 = var10000;
               var22 = var26;
               int var16 = var10004;
               char[] var38;
               int var10006;
               if (var10004 <= 1) {
                  var38 = var26;
                  var10004 = var10000;
                  var10006 = var6;
               } else {
                  var29 = var10000;
                  var16 = var10004;
                  if (var10004 <= var6) {
                     break label50;
                  }

                  var38 = var26;
                  var10004 = var10000;
                  var10006 = var6;
               }

               while(true) {
                  int var47 = var38[var10006];
                  switch (var6 % 7) {
                     case 0:
                        var47 = 82;
                        break;
                     case 1:
                        var47 = 30;
                        break;
                     case 2:
                        var47 = 106;
                        break;
                     case 3:
                        var47 = 85;
                        break;
                     case 4:
                        var47 = 57;
                        break;
                     case 5:
                        var47 = 25;
                        break;
                     default:
                        var47 = 8;
                  }

                  var38[var10006] = (char)(var47 ^ var10004 ^ var47);
                  ++var6;
                  if (var29 == 0) {
                     var10006 = var29;
                     var38 = var22;
                     var10004 = var29;
                  } else {
                     if (var16 <= var6) {
                        break;
                     }

                     var38 = var22;
                     var10004 = var29;
                     var10006 = var6;
                  }
               }
            }

            String var37 = new String(var22);
            switch (var10002) {
               case 0:
                  var5[var3++] = var37;
                  if ((var8 += var1) >= var4) {
                     e = var5;
                     String[] var11 = new String[2];
                     String[] var9 = e;
                     var11[0] = var9[3];
                     var11[1] = var9[22];
                     n = var11;
                     K = new String[]{var9[17], var9[6]};
                     L = new String[]{"", "b", "c", var9[21], "d", "đ", "g", var9[15], var9[4], "h", "k", var9[20], "l", "m", "n", var9[18], var9[1], var9[7], "p", var9[2], var9[9], "r", "s", "t", var9[26], var9[13], "v", "x"};
                     T = new String[]{"", "c", var9[23], "m", "n", var9[14], var9[24], "p", "t"};
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var37;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label55;
                  }

                  var2 = "\u0004H8\ra[[$h\u0018-A{{\u0002\u0011A";
                  var4 = "\u0004H8\ra[[$h\u0018-A{{\u0002\u0011A".length();
                  var1 = 14;
                  var8 = -1;
            }

            var10000 = 55;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
