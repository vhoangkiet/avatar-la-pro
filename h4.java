public final class h4 {
   public final int g;
   public final int p;
   public int j;
   public int W;
   public final int D;
   public final int G;
   public final int B;
   public final int X;
   public final int C;
   public final int m;
   public final int L;
   public final int M;
   public final int Z;
   public final int N;
   public final String[] K;
   private final String[] J;
   public final String[] T;
   private final String[] U;
   public String[] d;
   public final byte[] Q;
   public int H;
   public boolean o;
   public boolean w;
   public long V;
   public final String[] q;
   public final byte[] R;
   private static final String[] h;
   private static final long[] a;
   private static final Integer[] b;
   private static final long c;

   public h4() {
      label45: {
         super();
         boolean var10000 = _j.R();
         this.H = -1;
         boolean var1 = var10000;
         this.o = false;
         this.w = false;
         String[] var10001 = new String[4];
         String[] var3 = h;
         var10001[0] = var3[7];
         var10001[1] = var3[14];
         var10001[2] = var3[21];
         var10001[3] = var3[25];
         this.q = var10001;
         this.R = new byte[]{4, 7, 0, 2};
         if (vo.m >= vo.N) {
            vo.U = false;
            this.W = vo.m / 6 << 1;
            m -= this.W;
            this.g = 0;
            this.p = vo.m + 4;
            this.W -= 4;
            this.j = vo.N;
            this.D = this.j / 4;
            this.G = this.W / 2;
            this.B = this.g;
            this.X = this.p;
            this.C = this.W / 3;
            this.m = this.j / 4;
            this.L = a(20588, 6408518025965516129L);
            this.M = a(32180, 9008483339755624635L);
            this.Z = a(1087, 1655277981072679223L);
            this.N = a(26183, 2775050442324640590L);
            this.K = new String[]{"-", var3[15], var3[13], "-", var3[1], var3[11], var3[27], var3[0]};
            this.J = new String[]{var3[4], var3[17], var3[18], cx.Ju, var3[28], var3[3], var3[6], cx.J8, var3[23], var3[20], var3[8], "0"};
            this.T = new String[12];
            int var2 = 0;

            String var10002;
            label39: {
               while(var2 < 12) {
                  var6 = this.T;
                  var8 = var2;
                  var10002 = this.J[var2];
                  if (var1) {
                     break label39;
                  }

                  var6[var2] = var10002.toUpperCase();
                  ++var2;
                  if (var1) {
                     break;
                  }
               }

               var6 = this.T;
               var8 = 3;
               var10002 = this.J[3];
            }

            var6[var8] = var10002;
            this.U = new String[]{"1", "2", "3", cx.Ju, "4", "5", "6", cx.J8, "7", "8", "9", "0"};
            this.Q = new byte[]{-6, -1, 0, -7, -3, -2, -4, -5};
            if (!var1) {
               break label45;
            }
         }

         vo.U = true;
         this.j = vo.N / 6 << 1;
         N -= this.j + 1;
         this.p = 1;
         this.W = vo.n.getHeight();
         this.g = vo.N + 4;
         this.j -= 4;
         this.D = this.j / 2;
         this.G = this.W / 4;
         this.B = this.g;
         this.X = this.p;
         this.C = this.W / 4;
         this.m = this.j / 3;
         this.L = a(13739, 8748218685229551783L);
         this.M = a(1087, 1655277981072679223L);
         this.Z = a(18630, 3081149504825470408L);
         this.N = a(1087, 1655277981072679223L);
         var10001 = new String[]{"-", null, null, null, null, null, null, null};
         var3 = h;
         var10001[1] = var3[16];
         var10001[2] = var3[12];
         var10001[3] = var3[15];
         var10001[4] = var3[1];
         var10001[5] = var3[27];
         var10001[6] = "-";
         var10001[7] = var3[11];
         this.K = var10001;
         this.J = new String[]{var3[5], var3[29], var3[22], var3[10], var3[19], var3[24], var3[2], var3[26], var3[9], cx.J8, "0", cx.Ju};
         this.T = new String[12];
         int var4 = 0;

         String var11;
         label26: {
            while(var4 < 11) {
               var7 = this.T;
               var10 = var4;
               var11 = this.J[var4];
               if (var1) {
                  break label26;
               }

               var7[var4] = var11.toUpperCase();
               ++var4;
               if (var1) {
                  break;
               }
            }

            var7 = this.T;
            var10 = 11;
            var11 = this.J[11];
         }

         var7[var10] = var11;
         this.U = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", cx.J8, "0", cx.Ju};
         this.Q = new byte[]{-7, -5, 0, -1, -3, -4, -6, -2};
      }

      this.V = c;
      this.X();
   }

   public static void N() {
      if (vo.O > 0) {
         q5.y.l();
      } else if (dj.k) {
         dj.n().J.r();
      } else {
         if (vo.GB.J != null && vo.GB.J.R.equals(cx.Ju)) {
            vo.GB.J.s.l();
         }

      }
   }

   public void X() {
      switch (q5.i) {
         case 0:
         case 1:
            this.d = this.J;
            return;
         case 2:
            this.d = this.T;
            return;
         case 3:
            this.d = this.U;
         default:
      }
   }

   static {
      String[] var15 = new String[30];
      int var13 = 0;
      String var12 = "#V\u0004 xv7\u0005\u001clb04\u0004\u0006v|v\u0005B1/b2\u0005B1/b2\u0004\u0001s\u007fu\u00038r`\u0005\u001bei9:\u0005\u001bei9:\u0004\u000buyw\u0004(rg-\u0003-_S\u0003-_S\u0004(rg-\u00038r`\u0002#V\u0004\r\u007fsq\u0004\bxvp\u0004\u0006v|v\u0004\u0018hf{\u0004 xv7\u0004\bxvp\u0005\u001clb04\u0004\u0001s\u007fu\u0005>tw+w\u0004\u0018hf{\u0005>tw+w";
      int var14 = "#V\u0004 xv7\u0005\u001clb04\u0004\u0006v|v\u0005B1/b2\u0005B1/b2\u0004\u0001s\u007fu\u00038r`\u0005\u001bei9:\u0005\u001bei9:\u0004\u000buyw\u0004(rg-\u0003-_S\u0003-_S\u0004(rg-\u00038r`\u0002#V\u0004\r\u007fsq\u0004\bxvp\u0004\u0006v|v\u0004\u0018hf{\u0004 xv7\u0004\bxvp\u0005\u001clb04\u0004\u0001s\u007fu\u0005>tw+w\u0004\u0018hf{\u0005>tw+w".length();
      char var11 = 2;
      int var19 = -1;

      label73:
      while(true) {
         byte var10000 = 106;
         ++var19;
         String var10001 = var12.substring(var19, var19 + var11);
         byte var10002 = -1;

         while(true) {
            label68: {
               char[] var43 = var10001.toCharArray();
               int var10004 = var43.length;
               int var16 = 0;
               byte var46 = var10000;
               var36 = var43;
               int var26 = var10004;
               char[] var59;
               int var10006;
               if (var10004 <= 1) {
                  var59 = var43;
                  var10004 = var10000;
                  var10006 = var16;
               } else {
                  var46 = var10000;
                  var26 = var10004;
                  if (var10004 <= var16) {
                     break label68;
                  }

                  var59 = var43;
                  var10004 = var10000;
                  var10006 = var16;
               }

               while(true) {
                  int var68 = var59[var10006];
                  switch (var16 % 7) {
                     case 0:
                        var68 = 6;
                        break;
                     case 1:
                        var68 = 119;
                        break;
                     case 2:
                        var68 = 122;
                        break;
                     case 3:
                        var68 = 41;
                        break;
                     case 4:
                        var68 = 105;
                        break;
                     case 5:
                        var68 = 7;
                        break;
                     default:
                        var68 = 65;
                  }

                  var59[var10006] = (char)(var68 ^ var10004 ^ var68);
                  ++var16;
                  if (var46 == 0) {
                     var10006 = var46;
                     var59 = var36;
                     var10004 = var46;
                  } else {
                     if (var26 <= var16) {
                        break;
                     }

                     var59 = var36;
                     var10004 = var46;
                     var10006 = var16;
                  }
               }
            }

            String var56 = new String(var36);
            switch (var10002) {
               case 0:
                  var15[var13++] = var56;
                  if ((var19 += var11) >= var14) {
                     h = var15;
                     long var2 = 7771239913753182672L;
                     long[] var8 = new long[6];
                     int var5 = 0;
                     String var6 = "\u0099Ó\u0080\u009dÁÄ4µ>¥\u0080çU\u0012Qu\u008bÿ<\u008cL°\u0019i\u0014IZB}f¬\u001b";
                     int var7 = "\u0099Ó\u0080\u009dÁÄ4µ>¥\u0080çU\u0012Qu\u008bÿ<\u008cL°\u0019i\u0014IZB}f¬\u001b".length();
                     int var4 = 0;

                     label44:
                     while(true) {
                        int var28 = var4;
                        var4 += 8;
                        byte[] var9 = var6.substring(var28, var4).getBytes("ISO-8859-1");
                        long[] var21 = var8;
                        var28 = var5++;
                        long var39 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
                        byte var48 = -1;

                        while(true) {
                           long var58 = var39 ^ var2;
                           switch (var48) {
                              case 0:
                                 var21[var28] = var58;
                                 if (var4 >= var7) {
                                    a = var8;
                                    b = new Integer[6];
                                    long var0 = 4834971246629250043L;
                                    var39 = -4834971246629250044L ^ var0;
                                    var28 = -1;
                                    c = var39;
                                    return;
                                 }
                                 break;
                              default:
                                 var21[var28] = var58;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "ÐÿY\u009f³\u0015\u0082\u009d¾ö¾\u009eÙÄ`ã";
                                 var7 = "ÐÿY\u009f³\u0015\u0082\u009d¾ö¾\u009eÙÄ`ã".length();
                                 var4 = 0;
                           }

                           var28 = var4;
                           var4 += 8;
                           var9 = var6.substring(var28, var4).getBytes("ISO-8859-1");
                           var21 = var8;
                           var28 = var5++;
                           var39 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
                           var48 = 0;
                        }
                     }
                  }

                  var11 = var12.charAt(var19);
                  break;
               default:
                  var15[var13++] = var56;
                  if ((var19 += var11) < var14) {
                     var11 = var12.charAt(var19);
                     continue label73;
                  }

                  var12 = "\u0003}q\u007f\u0004\u0005w{y";
                  var14 = "\u0003}q\u007f\u0004\u0005w{y".length();
                  var11 = 4;
                  var19 = -1;
            }

            var10000 = 98;
            ++var19;
            var10001 = var12.substring(var19, var19 + var11);
            var10002 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25869;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
