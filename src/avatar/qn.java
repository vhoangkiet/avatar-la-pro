package avatar;

final class qn implements Runnable {
   private final cr w;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;

   qn(cr var1) {
      this.w = var1;
   }

   public final void run() {
      try {
         switch (this.w.j) {
            case 1:
               this.w.E();
               sa.r().m((short)18);
               qz.J(56, b(30421, 9150766207713583549L));
               m9.T = a(3217, 2765896908066576196L);
               m9.m = a(20873, 7365264692669516377L);
               sr.S().B(56, 10);
               return;
            case 2:
               this.w.E();
               m9.T = a(28890, 6609579458027498245L);
               m9.m = a(30351, 8369975789803777367L);
               sa.r().m((short)19);
               qz.J(57, b(6468, 881257100905008683L));
               return;
            case 3:
               this.w.E();
               m9.T = a(32277, 4163222976858629580L);
               m9.m = a(8628, 835687426005498471L);
               sa.r().m((short)18);
               qz.J(56, b(6468, 881257100905008683L));
               return;
            case 4:
               cr var5 = this.w;
               cr.Z();
               sa.r().F(5, (byte)0, 0);
               qz.J(27, b(2784, 9004157107526851982L));
               Thread.sleep(b(8534, 7695811353573652029L));
               m9.T = a(16963, 3863715924627757458L);
               m9.m = a(25672, 8996095274544545683L);
               sa.r().m((short)20);
               return;
            case 5:
               cr var4 = this.w;
               m9.T = a(26624, 498754901178921946L);
               m9.m = a(20167, 4939435341598954769L);
               cr.A(2, -1);
               return;
            case 6:
               cr var3 = this.w;
               m9.T = a(5104, 4695357077228668974L);
               m9.m = a(12937, 1652579446853331291L);
               cr.A(3, 10);
               return;
            case 7:
               cr var10000 = this.w;
               cr.Z();
               sa.r().F(5, (byte)0, 0);
               qz.J(27, b(29950, 5632619796317447060L));
               Thread.sleep(b(4192, 8584024323751462665L));
               m9.T = a(1473, 911701393150303765L);
               m9.m = a(20419, 2224134040348333076L);
               sa.r().m((short)19);
               return;
            default:
         }
      } catch (InterruptedException var2) {
      }
   }

   static {
      long var8 = 3475775730708609566L;
      long[] var14 = new long[14];
      int var11 = 0;
      String var12 = "\u0017(Dÿß\u0002\u0093\u001bÖ\u0085döÙ\u009e\u0000®J¤\u0003ô\u0080\u0084pó\tÇ\u0082t3ºc*Q\u0094\r=LËoV%\f\u009a^¼\u001en§ÖÈ\nk¼<¤\u007fÃeä\u0091ñg¬\r\u0098DN\u00069\u000eI\u0088dü\u0015i·\u0003E×¶\u0015wb\u0012\u0010×\u009c»Z[}ó¨_\"";
      int var13 = "\u0017(Dÿß\u0002\u0093\u001bÖ\u0085döÙ\u009e\u0000®J¤\u0003ô\u0080\u0084pó\tÇ\u0082t3ºc*Q\u0094\r=LËoV%\f\u009a^¼\u001en§ÖÈ\nk¼<¤\u007fÃeä\u0091ñg¬\r\u0098DN\u00069\u000eI\u0088dü\u0015i·\u0003E×¶\u0015wb\u0012\u0010×\u009c»Z[}ó¨_\"".length();
      int var10 = 0;

      label38:
      while(true) {
         int var10001 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var10001, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var14;
         var10001 = var11++;
         long var10002 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
         byte var10003 = -1;

         while(true) {
            long var30 = var10002 ^ var8;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var30;
                  if (var10 >= var13) {
                     a = var14;
                     b = new Integer[14];
                     long var0 = 6989652499298045745L;
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "\u000bÍ8L°8:ä/+.6öAKµ\u0016 ¯N$\u0090\u000bÐ\u001fþ6\u0088E~}\u0004";
                     int var5 = "\u000bÍ8L°8:ä/+.6öAKµ\u0016 ¯N$\u0090\u000bÐ\u001fþ6\u0088E~}\u0004".length();
                     int var2 = 0;

                     label28:
                     while(true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var10000 = var6;
                        var10001 = var3++;
                        var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        var10003 = -1;

                        while(true) {
                           var30 = var10002 ^ var0;
                           switch (var10003) {
                              case 0:
                                 var10000[var10001] = var30;
                                 if (var2 >= var5) {
                                    c = var6;
                                    d = new Long[6];
                                 }
                                 break;
                              default:
                                 var10000[var10001] = var30;
                                 if (var2 < var5) {
                                    continue label28;
                                 }

                                 var4 = "m:á@S/\u0012\u0092\u001dõ\nÄ³æµ¯";
                                 var5 = "m:á@S/\u0012\u0092\u001dõ\nÄ³æµ¯".length();
                                 var2 = 0;
                           }

                           var10001 = var2;
                           var2 += 8;
                           var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var6;
                           var10001 = var3++;
                           var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var10003 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var10001] = var30;
                  if (var10 < var13) {
                     continue label38;
                  }

                  var12 = "°.§\u009bê\u001b²\u0000\u0085Û5,í½ÑÙ";
                  var13 = "°.§\u009bê\u001b²\u0000\u0085Û5,í½ÑÙ".length();
                  var10 = 0;
            }

            var10001 = var10;
            var10 += 8;
            var15 = var12.substring(var10001, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var14;
            var10001 = var11++;
            var10002 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23506;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 22379) & 32767;
      if (d[var3] == null) {
         d[var3] = new Long(c[var3] ^ var1);
      }

      return d[var3];
   }
}
