package avatar;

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
        block4: {
            try {
                try {
                    if (System.currentTimeMillis() - z <= (long)j * avatar.r.b(14543, 5123403234421984882L) || t4.l) break block4;
                }
                catch (RuntimeException runtimeException) {
                    throw runtimeException;
                }
                return true;
            }
            catch (RuntimeException runtimeException) {
                throw runtimeException;
            }
        }
        return false;
    }

    public final void run() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [63[DOLOOP]], but top level block is 64[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

   static {
      String[] var21 = new String[]{
         "nokia", // [0]
         "Vào đánh kim cương kiếm xu thôi!", // [1]
         "Đi thu tim thôi nào <3, ai không có người yêu khỏi đi!", // [2]
         "Đi câu cá về cho má nấu canh chua!", // [3]
         "Thoát phòng game..", // [4]
         "Đang vào phòng game.." // [5]
      };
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
         byte[] var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
                        byte[] var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
                                    break label62;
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
                           var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
            var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var28 = var14;
            var36 = var11++;
            var49 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
            var59 = 0;
         }
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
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
