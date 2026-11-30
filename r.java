public final class r implements Runnable {
   private static r g;
   public static boolean V;
   public static long z;
   public static short j;
   public static t6 I;
   private Thread K;
   private final kb r = new kb();
   private final e3 R = new e3();
   private final ww E = new ww(this);
   private final wc U = new wc();
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] d;
   private static final Long[] e;

   public static r c() {
      try {
         if (g == null) {
            ed.U();
            e7.N();
            e_.w = ed.K;
            g = new r();
         }
      } catch (RuntimeException var0) {
         throw a(var0);
      }

      return g;
   }

   public final e3 r() {
      return this.R;
   }

   public final void A(boolean var1) {
      V = var1;
      if (var1) {
         hg.Z = false;

         try {
            if (hg.R != null) {
               hg.R.interrupt();
            }
         } catch (RuntimeException var2) {
         }

         hg.R = null;
         z = 0L;
         this.K = new Thread(this);
         this.K.start();
      } else {
         this.n();

         try {
            ti.f.interrupt();
         } catch (Exception var3) {
         }
      }
   }

   public final void n() {
      try {
         this.K.interrupt();
      } catch (RuntimeException var1) {
      }
   }

   public static boolean K() {
      // $FF: Couldn't be decompiled
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var21 = new String[6];
      int var19 = 0;
      String var18 = "LA\u0012 m tÎ\u0016iĝ\u0085 J\u000e\u0012 aD-ƒƏ\u0017.,\u000f'ẝCY1yD:JÚ\u0010h6ĲGY=d\u0011nVG\u0014ix\fºK\u000e\u0017©cDr\u0011\u0002Y(eD%JÚ\u0017.,\u0007½\u0002@\u001eǹố\rn[Ä\fig\fẁK\u000eŨ -\"ĲGY*î\u0011nAÏY?ọD-JAY$íD ẇ[Y*m\n&\u0002M\u0011<mE";
      int var20 = "LA\u0012 m tÎ\u0016iĝ\u0085 J\u000e\u0012 aD-ƒƏ\u0017.,\u000f'ẝCY1yD:JÚ\u0010h6ĲGY=d\u0011nVG\u0014ix\fºK\u000e\u0017©cDr\u0011\u0002Y(eD%JÚ\u0017.,\u0007½\u0002@\u001eǹố\rn[Ä\fig\fẁK\u000eŨ -\"ĲGY*î\u0011nAÏY?ọD-JAY$íD ẇ[Y*m\n&\u0002M\u0011<mE".length();
      char var17 = 5;
      int var26 = -1;

      label91:
      while(true) {
         byte var10000 = 20;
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
                        var83 = 54;
                        break;
                     case 1:
                        var83 = 58;
                        break;
                     case 2:
                        var83 = 109;
                        break;
                     case 3:
                        var83 = 93;
                        break;
                     case 4:
                        var83 = 24;
                        break;
                     case 5:
                        var83 = 112;
                        break;
                     default:
                        var83 = 90;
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
                     long var8 = 7311660080222961271L;
                     long[] var14 = new long[5];
                     int var11 = 0;
                     String var12 = "\bÆ#\u0080ÿù)¥Y\u0006\ne\u0011ï;pLÖ`\u008açXv>";
                     int var13 = "\bÆ#\u0080ÿù)¥Y\u0006\ne\u0011ï;pLÖ`\u008açXv>".length();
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
                                    c = new Integer[5];
                                    long var0 = 5116427896644547173L;
                                    long[] var6 = new long[18];
                                    int var3 = 0;
                                    String var4 = "\u001euZ\u0089ì²\u0095\u001f|E\u0001\u000bTá#Í\u0003\t\u0080¹í¨%Èq{\u0018\u0011±¶{t7]B$\u0010ÑTnY\f~c\u000f\u000f\\ö\u0004K\u000b=É\u0000mS^\u009e\\Z¼ªê5\u001eúùá\u008f«=Hm\u0095%>Ö\u007f£á`\u0087\u001eÔ\u009cºÉ«Fa¦q\u0010\u008eoËbt\u0085@_\u008av£U \n-U\u008c?23ç]³±§ùß\u0000\u0018È\b¦ª\u0016w";
                                    int var5 = "\u001euZ\u0089ì²\u0095\u001f|E\u0001\u000bTá#Í\u0003\t\u0080¹í¨%Èq{\u0018\u0011±¶{t7]B$\u0010ÑTnY\f~c\u000f\u000f\\ö\u0004K\u000b=É\u0000mS^\u009e\\Z¼ªê5\u001eúùá\u008f«=Hm\u0095%>Ö\u007f£á`\u0087\u001eÔ\u009cºÉ«Fa¦q\u0010\u008eoËbt\u0085@_\u008av£U \n-U\u008c?23ç]³±§ùß\u0000\u0018È\b¦ª\u0016w".length();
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
                                                   d = var6;
                                                   e = new Long[18];
                                                   j = (short)a(18338, 8197413610551349252L);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var28[var36] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "hP[Z}\u0097aÉQY\u001e&îÒÑ\u000f";
                                                var5 = "hP[Z}\u0097aÉQY\u001e&îÒÑ\u000f".length();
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

                                 var12 = "\u0007QfÔ\u0095ÊnmJ\u0099\r\u0014,\u0097\u001d8";
                                 var13 = "\u0007QfÔ\u0095ÊnmJ\u0099\r\u0014,\u0097\u001d8".length();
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

                  var18 = "Eu%\u009bKw\ryï$\u001d\u001f0\u001c|xdT\u0015ā|$\u001d\u001f!\u009d~=:\u0012Í9\u001a1z+\u0017ZyS";
                  var20 = "Eu%\u009bKw\ryï$\u001d\u001f0\u001c|xdT\u0015ā|$\u001d\u001f!\u009d~=:\u0012Í9\u001a1z+\u0017ZyS".length();
                  var17 = 18;
                  var26 = -1;
            }

            var10000 = 39;
            ++var26;
            var10001 = var18.substring(var26, var26 + var17);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22437;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30386) & 32767;
      if (e[var3] == null) {
         e[var3] = new Long(d[var3] ^ var1);
      }

      return e[var3];
   }
}
