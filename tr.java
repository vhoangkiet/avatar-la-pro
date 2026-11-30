import javax.microedition.lcdui.Graphics;

public final class tr {
   public static boolean E;
   private static mr Q;
   private static int B;
   private static final mh[] J;
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   public static void e(Graphics var0) {
      if (vo.Z() && !(vo.GB instanceof _s) || vo.GB == _u.G || vo.GB == _h.W()) {
         G(var0);
      }

   }

   public static void S(Graphics var0) {
      G(var0);
   }

   public static boolean d() {
      return ed.X && System.currentTimeMillis() - vo.GC > a(31166, 3356970609418184699L);
   }

   public static void G(Graphics param0) {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var13 = new String[22];
      int var11 = 0;
      String var10 = "o!,\u0002E\b#mn,j\u0014\u0003#\u0007Kẓn\u0004Èv\u0019\u0007#mn+\u007fv\u0019\u0005{5nJ\t\r@(;ẴG+\u0019w2ữ\u000e\u0013l\u0004O`cG\u0002O\u000b\u000e[5n\f@ỳT#őǾẄJv\u0019\rPẑn\u0004Ë9\u0019Ēº \u0000\u0013l\u00029`\tE!<\n@\"^9`\u0003#kn\u0007`/;\t])K\bPẑn\u0003ƙl\u0003#\u001cB6/\u0013H>\u0019N\u000f\nG\u0004luB\u0010\u001c(\t\u000fVn-;\t@8@\rPẑn\u000bẎ\"\u0019r5/\u001e\u0013l\u000bW 'GB$VẠ.tG\b@¡n\nẄ<\u0003#\u0006m5#\u0005L>";
      int var12 = "o!,\u0002E\b#mn,j\u0014\u0003#\u0007Kẓn\u0004Èv\u0019\u0007#mn+\u007fv\u0019\u0005{5nJ\t\r@(;ẴG+\u0019w2ữ\u000e\u0013l\u0004O`cG\u0002O\u000b\u000e[5n\f@ỳT#őǾẄJv\u0019\rPẑn\u0004Ë9\u0019Ēº \u0000\u0013l\u00029`\tE!<\n@\"^9`\u0003#kn\u0007`/;\t])K\bPẑn\u0003ƙl\u0003#\u001cB6/\u0013H>\u0019N\u000f\nG\u0004luB\u0010\u001c(\t\u000fVn-;\t@8@\rPẑn\u000bẎ\"\u0019r5/\u001e\u0013l\u000bW 'GB$VẠ.tG\b@¡n\nẄ<\u0003#\u0006m5#\u0005L>".length();
      char var9 = 5;
      int var17 = -1;

      label73:
      while(true) {
         byte var10000 = 75;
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
                        var64 = 72;
                        break;
                     case 1:
                        var64 = 11;
                        break;
                     case 2:
                        var64 = 5;
                        break;
                     case 3:
                        var64 = 44;
                        break;
                     case 4:
                        var64 = 98;
                        break;
                     case 5:
                        var64 = 7;
                        break;
                     default:
                        var64 = 114;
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
                     a = var13;
                     long var0 = 5415312707223030755L;
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\t\\e\t²Ù\"\u0080i6c\u0087Ó\u009eòÿ";
                     int var5 = "\t\\e\t²Ù\"\u0080i6c\u0087Ó\u009eòÿ".length();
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
                                    b = var6;
                                    c = new Long[4];
                                    E = false;
                                    J = new mh[15];
                                    return;
                                 }
                                 break;
                              default:
                                 var19[var26] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\b¨éß )výe±TÌ\u0082}øØ";
                                 var5 = "\b¨éß )výe±TÌ\u0082}øØ".length();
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

                  var10 = "(ứ\u0016|³AaŪÂXxk\u0014\u0007(ứ\u0016|°\u000ea";
                  var12 = "(ứ\u0016|³AaŪÂXxk\u0014\u0007(ứ\u0016|°\u000ea".length();
                  var9 = '\r';
                  var17 = -1;
            }

            var10000 = 51;
            ++var17;
            var10001 = var10.substring(var17, var17 + var9);
            var10002 = 0;
         }
      }
   }

   private static kd a(kd var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24134) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
