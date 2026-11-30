import java.util.Vector;
import vn.lapro.GameMidlet;

public final class ks {
   private static final int[] p;
   private static final int[] J;
   private static boolean h;
   private static int D;
   private static int E;
   private static int s;
   private static int C;
   private static Vector l;
   private static int N;
   private static int A;
   private static int n;
   private static int d;
   private static int T;
   private static int M;
   private static int[] P;
   private static long e;
   private static long r;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] f;
   private static final Long[] g;

   private ks() {
   }

   public static void F() {
      h = false;
      D = 0;
      E = 0;
      s = 0;
      C = 0;
      l = null;
      N = 0;
      A = 0;
      n = 0;
      d = 0;
      T = c4.T();
      M = 0;
   }

   public static void p() {
      r = System.currentTimeMillis();
      sa.r().F(27, (byte)0, 1);
   }

   public static void T() {
      e = System.currentTimeMillis();
      sa.r().F(27, (byte)0, 3);
   }

   public static boolean b(String var0, String var1) {
      if (var1 == null) {
         return false;
      } else {
         boolean var10000;
         label37: {
            label36: {
               if (var0 != null) {
                  String[] var5 = a;
                  if (var0.equals(var5[23])) {
                     break label36;
                  }
               }

               if (var1.indexOf(a[20]) == -1) {
                  var10000 = false;
                  break label37;
               }
            }

            var10000 = true;
         }

         if (!var10000) {
            if (t8.x(var1)) {
               _s.q(var1);
               e(var1);
               long var6 = System.currentTimeMillis();
               if (r > 0L && var6 - r < b(27976, 3688858801265493723L)) {
                  r = 0L;
                  return true;
               }
            }

            return false;
         } else {
            R(var1);
            long var3 = System.currentTimeMillis();
            if (e > 0L && var3 - e < b(27976, 3688858801265493723L)) {
               e = 0L;
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public static void R(String var0) {
      int[] var1;
      if ((var1 = t8.t(var0)) != null && !t8.F(var0) && !t8.x(var0)) {
         if (P == null || var1.length >= P.length) {
            P = var1;
            _s.b();
         }

      }
   }

   public static boolean p(String var0) {
      long var1 = System.currentTimeMillis();
      if (t8.x(var0)) {
         if (r > 0L && var1 - r < b(5252, 8464676727821319966L)) {
            r = 0L;
            return true;
         } else {
            return false;
         }
      } else if (t8.t(var0) != null && e > 0L && var1 - e < b(27976, 3688858801265493723L)) {
         e = 0L;
         return true;
      } else {
         return false;
      }
   }

   public static int[] Z() {
      if (P == null) {
         return null;
      } else {
         int var0;
         int[] var1 = new int[var0 = P.length / 2];

         for(int var2 = 0; var2 < var0; ++var2) {
            var1[var2] = P[var2 << 1];
         }

         return var1;
      }
   }

   public static void e(String var0) {
      boolean var1 = _j.R();
      if (d5.t && var0 != null) {
         if (t8.x(var0)) {
            boolean var90;
            label434: {
               if (t8.x(var0)) {
                  String[] var80 = a;
                  if (var0.indexOf(var80[5]) >= 0 || var0.indexOf(var80[0]) >= 0) {
                     var90 = 1;
                     break label434;
                  }
               }

               var90 = 0;
            }

            if (!var90) {
               h = false;
            } else {
               if (var0 == null) {
                  var90 = -1;
               } else {
                  label424: {
                     String[] var81 = a;
                     String var42 = var81[11];
                     int var62;
                     if ((var62 = var0.indexOf(var42)) < 0) {
                        if (!t8.x(var0)) {
                           var90 = -1;
                           break label424;
                        }

                        var81 = a;
                        var42 = var81[1];
                        var62 = var0.indexOf(var42);
                     }

                     var90 = var62 < 0 ? -1 : t8.T(var0, var62 + var42.length());
                  }
               }

               int var29 = var90;
               if (var90 < 0 || var29 >= 2) {
                  int[] var43;
                  if ((var43 = t8.o(var0)) != null) {
                     h = true;
                     D = var43[0];
                     E = var43[1];
                  } else if (!h) {
                     long[] var30 = t8.P(var0);
                     int var44;
                     if ((var44 = d5.K) == 2) {
                        var90 = 1;
                     } else if (var44 == 3) {
                        var90 = 2;
                     } else {
                        label717: {
                           if (var44 != 0 && var44 != 1) {
                              label632: {
                                 int[] var64;
                                 if ((var64 = Z()) == null || var64.length == 0) {
                                    var90 = 0;
                                    break label717;
                                 }

                                 int var69 = var64[var64.length - 1];
                                 if (var44 == 7) {
                                    var90 = var69;
                                    break label717;
                                 }

                                 int var49 = 1;
                                 int var55 = var64.length - 2;

                                 int var99;
                                 while(true) {
                                    if (var55 >= 0) {
                                       var93 = var64;
                                       var99 = var55;
                                       if (var1) {
                                          break;
                                       }

                                       if (var64[var55] == var69) {
                                          ++var49;
                                          --var55;
                                          if (!var1) {
                                             continue;
                                          }
                                       }
                                    }

                                    if ((var55 = d5.G) < 2) {
                                       var55 = 2;
                                    }

                                    if (var44 == 4) {
                                       var90 = var49 >= var55 ? var69 : 0;
                                       break label717;
                                    }

                                    if (var44 == 5) {
                                       var90 = var49 >= var55 ? t8.K(var69) : 0;
                                       break label717;
                                    }

                                    if (var44 == 8) {
                                       var90 = var49 >= var55 ? 0 : var69;
                                       break label717;
                                    }

                                    if (var44 == 9) {
                                       var90 = t8.K(var69);
                                       break label717;
                                    }

                                    if (var64.length < 2) {
                                       break label632;
                                    }

                                    var93 = var64;
                                    var99 = var64.length - 2;
                                    break;
                                 }

                                 if (var93[var99] != var69) {
                                    var90 = t8.K(var69);
                                    break label717;
                                 }
                              }
                           } else if (var30 != null) {
                              boolean var63 = var30[0] >= var30[1];
                              var90 = var44 == 0 ? (var63 ? 1 : 2) : (var63 ? 2 : 1);
                              break label717;
                           }

                           var90 = 0;
                        }
                     }

                     int var22 = var90;
                     if (var90 != 0) {
                        int var31;
                        if ((var31 = d5.E) <= 0) {
                           var90 = 0;
                        } else {
                           long var65;
                           label370: {
                              long var95;
                              if ((var44 = d5.p) == 6) {
                                 if (l == null || l.size() == 0) {
                                    t();
                                 }

                                 int var57 = (Integer)l.elementAt(0);
                                 var95 = (long)(l.size() == 1 ? var57 : var57 + (Integer)l.elementAt(l.size() - 1)) * (long)var31;
                              } else {
                                 if (var44 == 7) {
                                    var65 = N > 0 ? (long)N : (long)var31;
                                    if (!var1) {
                                       break label370;
                                    }
                                 }

                                 if (var44 == 2) {
                                    int var50 = C < p.length ? C : p.length - 1;
                                    var95 = (long)var31 * (long)p[var50];
                                 } else {
                                    var95 = var44 == 3 ? (long)var31 * (long)(C + 1) : (E > 0 ? (long)E : (long)var31);
                                 }
                              }

                              var65 = var95;
                           }

                           if (var65 < b(24564, 4377054113545647206L)) {
                              var65 = (long)var31;
                           }

                           if (var65 > b(12193, 2549631681778910263L)) {
                              var65 = b(23300, 3011852420264390800L);
                           }

                           var90 = (int)var65;
                        }

                        var31 = var90;
                        if (var90 > 0) {
                           var44 = GameMidlet.a.kQ[0];
                           if (var31 <= var44) {
                              var31 = var31;
                              int var66 = var44 - a(5420, 85669245413817976L);
                              if (var31 > var66) {
                                 var31 = var66;
                              }

                              if (var31 > a(8363, 5629090527462542333L)) {
                                 var31 = a(11280, 928231743039817541L);
                              }

                              if ((var31 = var31 < 1000 ? 0 : var31) > 0) {
                                 sa.r().U(20, (byte)var22, String.valueOf(var31));
                                 h = true;
                                 D = var22;
                                 E = var31;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            boolean var10000;
            label623: {
               if (var0 != null) {
                  String[] var20 = a;
                  if (var0.startsWith(var20[24]) || var0.startsWith(var20[15])) {
                     var10000 = 1;
                     break label623;
                  }
               }

               var10000 = 0;
            }

            if (var10000) {
               label444: {
                  if (var0 != null) {
                     String[] var78 = a;
                     int var41;
                     if ((var41 = var0.indexOf(var78[17])) >= 0) {
                        String var61;
                        if ((var61 = var0.substring(var41 + 4)).startsWith(var78[18])) {
                           var10000 = (byte)1;
                           break label444;
                        }

                        var78 = a;
                        if (var61.startsWith(var78[8])) {
                           var10000 = (byte)2;
                           break label444;
                        }
                     }
                  }

                  var10000 = (byte)0;
               }

               byte var28 = var10000;
               if (var10000 != 0) {
                  D = var28;
               }

            } else {
               label614: {
                  if (var0 != null) {
                     String[] var70 = a;
                     if (var0.indexOf(var70[9]) >= 0 && var0.indexOf(var70[13]) >= 0) {
                        var10000 = (byte)1;
                        break label614;
                     }
                  }

                  var10000 = (byte)0;
               }

               if (var10000) {
                  h = false;
               } else {
                  if (t8.F(var0)) {
                     if (!h) {
                        return;
                     }

                     h = false;
                     String var2 = var0;
                     if (var0 == null) {
                        var10000 = (byte)0;
                     } else {
                        label719: {
                           String[] var71 = a;
                           int var3;
                           if ((var3 = var0.indexOf(var71[2])) >= 0) {
                              String var58;
                              if ((var58 = var0.substring(var3 + var71[4].length()).trim()).startsWith(var71[21])) {
                                 var10000 = (byte)1;
                                 break label719;
                              }

                              var71 = a;
                              if (!var58.startsWith(var71[6])) {
                                 var10000 = (byte)0;
                                 break label719;
                              }
                           } else {
                              var71 = a;
                              int var9;
                              if ((var9 = var0.indexOf(var71[3])) < 0) {
                                 var10000 = (byte)0;
                                 break label719;
                              }

                              var71 = a;
                              int var10 = var9 + var71[14].length();

                              while(true) {
                                 if (var10 < var2.length()) {
                                    var10000 = var2.charAt(var10);
                                    if (var1) {
                                       break;
                                    }

                                    if (var10000 == 32) {
                                       ++var10;
                                       if (!var1) {
                                          continue;
                                       }
                                    }
                                 }

                                 var10000 = 0;
                                 break;
                              }

                              int var4 = var10000;
                              int var5 = 0;

                              while(true) {
                                 if (var10 < var2.length()) {
                                    var10000 = var2.charAt(var10);
                                    if (var1) {
                                       break;
                                    }

                                    if (Character.isDigit((char)var10000) && var5 < 3) {
                                       var4 = var4 * 10 + (var2.charAt(var10) - 48);
                                       ++var10;
                                       ++var5;
                                       if (!var1) {
                                          continue;
                                       }
                                    }
                                 }

                                 var10000 = var5;
                                 break;
                              }

                              if (var10000 == 0 || var4 < 3 || var4 > 18) {
                                 var10000 = (byte)0;
                                 break label719;
                              }

                              if (var4 >= 11) {
                                 var10000 = (byte)1;
                                 break label719;
                              }
                           }

                           var10000 = (byte)2;
                        }
                     }

                     int var23 = var10000;
                     if (var10000 == 0) {
                        return;
                     }

                     int var35 = var23 == D;
                     d = var23;
                     int var67 = E;
                     int var59 = D;
                     int var98;
                     if (var23 == 0) {
                        var98 = 0;
                     } else {
                        boolean var47 = var23 == var59;
                        String var10002;
                        if (var47) {
                           String[] var75 = a;
                           var10002 = var75[7];
                        } else {
                           String[] var76 = a;
                           var10002 = var76[12];
                        }

                        int var51;
                        label552: {
                           String var24 = var10002;
                           var0 = var0;
                           if (var0 == null) {
                              var98 = -1;
                           } else {
                              label641: {
                                 var35 = -1;
                                 var51 = var0.indexOf(var24);

                                 while(true) {
                                    if (var51 >= 0) {
                                       var35 = var51;
                                       if (var1) {
                                          break;
                                       }

                                       var51 = var0.indexOf(var24, var51 + 1);
                                       if (!var1) {
                                          continue;
                                       }
                                    }

                                    if (var35 < 0) {
                                       var98 = -1;
                                       break label641;
                                    }
                                    break;
                                 }

                                 var35 += var24.length();

                                 while(var35 < var0.length()) {
                                    var98 = var0.charAt(var35);
                                    if (var1) {
                                       break label552;
                                    }

                                    if (var98 != 32) {
                                       break;
                                    }

                                    ++var35;
                                    if (var1) {
                                       break;
                                    }
                                 }

                                 long var18 = 0L;
                                 int var25 = 0;

                                 label527: {
                                    while(var35 < var0.length()) {
                                       var98 = var25;
                                       if (var1) {
                                          break label527;
                                       }

                                       if (var25 >= 13) {
                                          break;
                                       }

                                       if ((var51 = var0.charAt(var35)) == 46 && var25 > 0 && var35 + 1 < var0.length() && Character.isDigit(var0.charAt(var35 + 1))) {
                                          ++var35;
                                          if (!var1) {
                                             continue;
                                          }
                                       }

                                       if (!Character.isDigit((char)var51)) {
                                          break;
                                       }

                                       var18 = var18 * b(9720, 5800904573047606895L) + (long)(var51 - 48);
                                       ++var35;
                                       ++var25;
                                       if (var1) {
                                          break;
                                       }
                                    }

                                    var98 = var25;
                                 }

                                 var98 = var98 == 0 ? -1 : (var18 > b(13717, 4496628417283202564L) ? a(25451, 3783917394914805820L) : (int)var18);
                              }
                           }

                           var51 = var98;
                        }

                        if (var98 < 0) {
                           var51 = var47 ? (int)((long)var67 * b(19624, 2042958338118543165L) / b(12391, 221780206256135159L)) : var67;
                        }

                        var98 = var47 ? var51 : -var51;
                     }

                     var35 = var98;
                     var59 = d5.p;
                     var67 = d5.E;
                     if (var59 != 6 && var59 != 7) {
                        label645: {
                           if (var59 == 1) {
                              float var48;
                              if ((var48 = (float)d5.M / 100.0F) < 1.0F) {
                                 var48 = 2.0F;
                              }

                              int[] var54;
                              s = (var54 = t8.H(d, D, E, s, var48))[2];
                              E = var35 ? var67 : var54[1];
                              if (var35) {
                                 s = 0;
                              }

                              if (!var1) {
                                 break label645;
                              }
                           }

                           if (var35) {
                              label497: {
                                 label647: {
                                    s = 0;
                                    if (var59 == 4) {
                                       if (++n >= 3) {
                                          n = 0;
                                          if (!var1) {
                                             break label647;
                                          }
                                       }

                                       E = var67 * (1 << n);
                                       if (!var1) {
                                          break label645;
                                       }
                                    }

                                    if (var59 == 5) {
                                       if (++C >= J.length) {
                                          C = 0;
                                          if (!var1) {
                                             break label647;
                                          }
                                       }

                                       E = var67 * J[C];
                                       if (!var1) {
                                          break label645;
                                       }
                                    }

                                    if (var59 == 2) {
                                       if ((C -= 2) >= 0) {
                                          break label497;
                                       }

                                       C = 0;
                                       if (!var1) {
                                          break label645;
                                       }
                                    }

                                    if (var59 == 3) {
                                       if (C <= 0) {
                                          break label497;
                                       }

                                       --C;
                                       if (!var1) {
                                          break label645;
                                       }
                                    }
                                 }

                                 E = var67;
                              }

                              if (!var1) {
                                 break label645;
                              }
                           }

                           ++s;
                           n = 0;
                           if (var59 == 2) {
                              if (C >= p.length - 1) {
                                 break label645;
                              }

                              ++C;
                              if (!var1) {
                                 break label645;
                              }
                           }

                           if (var59 == 3) {
                              ++C;
                              if (!var1) {
                                 break label645;
                              }
                           }

                           E = var67;
                        }
                     } else if (var35) {
                        label648: {
                           s = 0;
                           if (var59 == 6) {
                              q(true);
                              if (!var1) {
                                 break label648;
                              }
                           }

                           var23 = d5.E;
                           if ((A += var35) >= var23) {
                              N = var23;
                              A = 0;
                              if (!var1) {
                                 break label648;
                              }
                           }

                           var35 = N > 0 ? N : var23;
                           int var53 = var23 - A;
                           if ((var35 = var35 + var23) > var53) {
                              var35 = var53;
                           }

                           if (var35 < var23) {
                              var35 = var23;
                           }

                           N = var35;
                        }
                     } else {
                        label670: {
                           ++s;
                           n = 0;
                           if (var59 == 6) {
                              q(false);
                              if (!var1) {
                                 break label670;
                              }
                           }

                           A += var35;
                           if (N <= 0) {
                              N = d5.E;
                           }
                        }
                     }

                     ++M;
                     V();
                     if (!d5.t) {
                        return;
                     }

                     if (d5.o > 0 && M >= d5.o) {
                        d5.t = false;
                        StringBuffer var88 = new StringBuffer();
                        String[] var77 = a;
                        vo.I(var88.append(var77[19]).append(M).append(var77[10]).toString());
                     }
                  }

               }
            }
         }
      }
   }

   private static void t() {
      (l = new Vector()).addElement(new Integer(1));
      l.addElement(new Integer(2));
      l.addElement(new Integer(3));
   }

   private static void q(boolean var0) {
      if (l == null || l.size() == 0) {
         t();
      }

      if (var0) {
         if (l.size() <= 2) {
            t();
         } else {
            l.removeElementAt(0);
            l.removeElementAt(l.size() - 1);
         }
      } else {
         int var10000 = (var0 = d5.E) > 0 ? E / var0 : 1;
         var0 = var10000;
         if (var10000 <= 0) {
            var0 = 1;
         }

         if (var0 > 99) {
            var0 = 99;
         }

         l.addElement(new Integer(var0));
      }
   }

   private static void V() {
      if (d5.t) {
         if (d5.Q > 0 && s >= d5.Q) {
            d5.t = false;
            StringBuffer var10000 = new StringBuffer();
            String[] var0 = a;
            vo.I(var10000.append(var0[25]).append(s).append(var0[22]).toString());
         } else {
            if (d5.w > 0 && c4.T() - T >= d5.w) {
               d5.t = false;
               vo.I(a[16]);
            }

         }
      }
   }

   static {
      String[] var21 = new String[26];
      int var19 = 0;
      String var18 = "Ũ\u007figa$ứX}Ʒợ\"\u0004P]õn\u000b,vẨn&iU\rệd:\u0005,ịig{\u000b,vẨn&iU\rệd:\fŨ\u007figa*^\u0017>Ėặ5\u0003 ỗr\u0010\u001bvnế/iB\u0010ằigaŘƆẛ}\u0003 ỗr\b\u0010qçna=Dớ\u000eXhænmiħ\u009b>cừ/.\u0018\u0011,vỚia._\u0019p'c³'\u0016\u0014ến\u0004\fvra\b\u001büi #ỸX\u001f\u0005,ịig{\u000f:ếi Őª\u0016ũẩs \"ǹổ\u001b(9ksoa\u001dÖ\u0011>_ỉ4s\u0016ũếs ,ẬUXjnê4iZ\u009bw+ Őª\u0016\u001cỵigo\u0003\u000eþh\u0003,þn\u00119ksoa\u001dÖ\u0011>_ỉ4s\u0016ũỹ'\f\u000eÿi &ỮXXpoấ5\u0003,þn\u0018Xhæna%_\u0092p't(ỶFT>Ėãa-ờ\u0016y)\u00074ổdha:ớ";
      int var20 = "Ũ\u007figa$ứX}Ʒợ\"\u0004P]õn\u000b,vẨn&iU\rệd:\u0005,ịig{\u000b,vẨn&iU\rệd:\fŨ\u007figa*^\u0017>Ėặ5\u0003 ỗr\u0010\u001bvnế/iB\u0010ằigaŘƆẛ}\u0003 ỗr\b\u0010qçna=Dớ\u000eXhænmiħ\u009b>cừ/.\u0018\u0011,vỚia._\u0019p'c³'\u0016\u0014ến\u0004\fvra\b\u001büi #ỸX\u001f\u0005,ịig{\u000f:ếi Őª\u0016ũẩs \"ǹổ\u001b(9ksoa\u001dÖ\u0011>_ỉ4s\u0016ũếs ,ẬUXjnê4iZ\u009bw+ Őª\u0016\u001cỵigo\u0003\u000eþh\u0003,þn\u00119ksoa\u001dÖ\u0011>_ỉ4s\u0016ũỹ'\f\u000eÿi &ỮXXpoấ5\u0003,þn\u0018Xhæna%_\u0092p't(ỶFT>Ėãa-ờ\u0016y)\u00074ổdha:ớ".length();
      char var17 = '\f';
      int var26 = -1;

      label91:
      while(true) {
         byte var10000 = 98;
         ++var26;
         String var10001 = var18.substring(var26, var26 + var17);
         byte var10002 = -1;

         while(true) {
            label86: {
               char[] var54 = var10001.toCharArray();
               int var10004 = var54.length;
               int var22 = 0;
               byte var57 = var10000;
               var46 = var54;
               int var34 = var10004;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var54;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var57 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label86;
                  }

                  var74 = var54;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var83 = var74[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var83 = 26;
                        break;
                     case 1:
                        var83 = 124;
                        break;
                     case 2:
                        var83 = 101;
                        break;
                     case 3:
                        var83 = 98;
                        break;
                     case 4:
                        var83 = 35;
                        break;
                     case 5:
                        var83 = 43;
                        break;
                     default:
                        var83 = 84;
                  }

                  var74[var10006] = (char)(var83 ^ var10004 ^ var83);
                  ++var22;
                  if (var57 == 0) {
                     var10006 = var57;
                     var74 = var46;
                     var10004 = var57;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var74 = var46;
                     var10004 = var57;
                     var10006 = var22;
                  }
               }
            }

            String var69 = new String(var46);
            switch (var10002) {
               case 0:
                  var21[var19++] = var69;
                  if ((var26 += var17) >= var20) {
                     a = var21;
                     long var8 = 884895908339378140L;
                     long[] var14 = new long[4];
                     int var11 = 0;
                     String var12 = "\u0099\u0090®l×+c\u0019\u0099ë)\bjÓÚô";
                     int var13 = "\u0099\u0090®l×+c\u0019\u0099ë)\bjÓÚô".length();
                     int var10 = 0;

                     label62:
                     while(true) {
                        int var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10).getBytes("ISO-8859-1");
                        long[] var28 = var14;
                        var36 = var11++;
                        long var49 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                        byte var59 = -1;

                        while(true) {
                           long var71 = var49 ^ var8;
                           switch (var59) {
                              case 0:
                                 var28[var36] = var71;
                                 if (var10 >= var13) {
                                    b = var14;
                                    c = new Integer[4];
                                    long var0 = 2311330842536748775L;
                                    long[] var6 = new long[9];
                                    int var3 = 0;
                                    String var4 = "\u001c\u00ad\u0014¡SBQi\u0013\"\n®ÏÎ\u0015\f#\u0000\u0094ËïÒ½t\u001etD\u009f\u0017&Ç\u001c\u0003qc¦N\u0084áPp\u0093\u008cÞG¿¨\u0082\tß@ö[Å\u0015÷";
                                    int var5 = "\u001c\u00ad\u0014¡SBQi\u0013\"\n®ÏÎ\u0015\f#\u0000\u0094ËïÒ½t\u001etD\u009f\u0017&Ç\u001c\u0003qc¦N\u0084áPp\u0093\u008cÞG¿¨\u0082\tß@ö[Å\u0015÷".length();
                                    int var2 = 0;

                                    label52:
                                    while(true) {
                                       var36 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                                       var28 = var6;
                                       var36 = var3++;
                                       var49 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                       var59 = -1;

                                       while(true) {
                                          var71 = var49 ^ var0;
                                          switch (var59) {
                                             case 0:
                                                var28[var36] = var71;
                                                if (var2 >= var5) {
                                                   f = var6;
                                                   g = new Long[9];
                                                   p = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144};
                                                   J = new int[]{1, 3, 2, 6};
                                                   return;
                                                }
                                                break;
                                             default:
                                                var28[var36] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "<Itï\u0011´Á\u0085Ukí\u0085\u001f\u0080ìÉ";
                                                var5 = "<Itï\u0011´Á\u0085Ukí\u0085\u001f\u0080ìÉ".length();
                                                var2 = 0;
                                          }

                                          var36 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                                          var28 = var6;
                                          var36 = var3++;
                                          var49 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                          var59 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var36] = var71;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var12 = "Å¨\u00845\u000fm\u0090\u001f\u0018¦¸\rWáï¡";
                                 var13 = "Å¨\u00845\u000fm\u0090\u001f\u0018¦¸\rWáï¡".length();
                                 var10 = 0;
                           }

                           var36 = var10;
                           var10 += 8;
                           var15 = var12.substring(var36, var10).getBytes("ISO-8859-1");
                           var28 = var14;
                           var36 = var11++;
                           var49 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var26);
                  break;
               default:
                  var21[var19++] = var69;
                  if ((var26 += var17) < var20) {
                     var17 = var18.charAt(var26);
                     continue label91;
                  }

                  var18 = "`-¦8:\u007fẆM\"|9ẻ|MĲ¦|ŊậfM@ǵế8\u0013b0(4:F\u008dJe\u0004Ẓo(MW-)::";
                  var20 = "`-¦8:\u007fẆM\"|9ẻ|MĲ¦|ŊậfM@ǵế8\u0013b0(4:F\u008dJe\u0004Ẓo(MW-)::".length();
                  var17 = 25;
                  var26 = -1;
            }

            var10000 = 57;
            ++var26;
            var10001 = var18.substring(var26, var26 + var17);
            var10002 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27477;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 11154) & 32767;
      if (g[var3] == null) {
         g[var3] = new Long(f[var3] ^ var1);
      }

      return g[var3];
   }
}
