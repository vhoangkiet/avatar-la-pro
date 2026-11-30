import java.util.Vector;

public final class qu {
   public static final String[] X;
   public static final String[] A;
   public static final String[] Q;
   public static final String[] m;
   public static final String[] Y;
   public static final String[] O;
   public static final String[] x;
   public static final String[] W;
   public static final String[] b;
   public static final String[] Z;
   public static final String[] D;
   public static final String[] L;
   public static final String[] U;
   public static final String[] V;
   public static final String[] F;
   public static final String[] S;
   public static final String[] k;
   public static final String[] c;
   public static final String[] G;
   private static final String[] t;

   public static String[] E(String var0, String var1) {
      Vector var2 = new Vector();
      String var3 = var1;
      if (!var0.endsWith(var1)) {
         var0 = var0 + var1;
      }

      int var4 = 0;

      for(int var5 = var0.indexOf(var1); var5 != -1; var5 = var0.indexOf(var3, var4)) {
         var2.addElement(var0.substring(var4, var5));
         var4 = var5 + var3.length();
      }

      var1 = new String[var2.size()];
      var2.copyInto(var1);
      return var1;
   }

   public static String Z(String var0, String var1, String var2) {
      int var4 = 0;
      boolean var10000 = _j.R();
      StringBuffer var6 = new StringBuffer();
      boolean var3 = var10000;

      while(true) {
         int var5;
         if ((var5 = var0.indexOf(var1, var4)) != -1) {
            var6.append(var0.substring(var4, var5));
            var7 = var6;
            if (var3) {
               break;
            }

            var6.append(var2);
            var4 = var5 + var1.length();
            if (!var3) {
               continue;
            }
         }

         var6.append(var0.substring(var4));
         var7 = var6;
         break;
      }

      return var7.toString();
   }

   public static String v(boolean var0) {
      if (var0) {
         String[] var1 = t;
         return var1[79];
      } else {
         return t[64];
      }
   }

   public static String R(String var0) {
      StringBuffer var2 = new StringBuffer();
      boolean var10000 = _j.c();
      int var3 = 0;
      boolean var1 = var10000;

      while(true) {
         if (var3 < var0.length()) {
            var4 = var0;
            if (!var1) {
               break;
            }

            if (var0.charAt(var3) >= '0' && var0.charAt(var3) <= '9') {
               var2.append(var0.charAt(var3));
            }

            ++var3;
            if (var1) {
               continue;
            }
         }

         var4 = var2.toString();
         break;
      }

      return var4;
   }

   public static void I() {
      new qu();
   }

   static {
      String[] var5 = new String[93];
      int var3 = 0;
      String var2 = "ŕÖ\u000fŏỷ\\\u0001dWẎ0pNE°[H~$MỮdXZ?pQE®X\u000b\u000f]Z~=PLdXỼ7\u0014\u0006Ô@~4DC,\u0015Gữ>B\r*RÏ'j\u0005\n\u0006Ỻ\u000f6ữQ\r\n}m\u000b\u000f]Z~=PLdFẀ3\n\u000f]Z~3Ä\r)ẘ_\t\u0005@[1pFE%A\u0010\u0017Ụ\u000f=±\u0005N¦@\u000fŏǠỆN~\u0015\u001c\u0006ẔA~3ẂCdAGụpTX%L\u000f-ẁ\u0005@-ỰA~ MÀ\u0014\u0007]ẘ0pHỰ-\u0015@ử>\u0005Y½\u0015W²j\u0005\u0013\u0000TA6pVÌ']\u000f2ẗKEdVG?$\u0011\u0010]Ỳ7pBD%[\u000f(ẑ\u0005K%GB\f\u0007ÕF~ŁẒYdTZ*?\u000b\u0002\\\\69KJdg@:M\u0012Ù\u000f2\u00ad\u0005I+\u0015A¾?\u0005ļ·\u0015B¾pNE°[H~$MỮdVG+)ỦCd^G+pĴƝầV%\u001d£\u0005Y,Ỷ\u000f:?\u0005J%XJ~<DJd]@ứ3\u0005F,@\u000fŏỷ\\\f\u00074]N,1JE\u0010\u0006ẊA~(@\r'ÁA9pSD®[\u0007\u0006ÔA~8ẚY\b*@\u00016?DC#\f\u000f]Z~=ẒYdA]ẃ9\u0010\u0006Ỻ\u000f6ữQ\r&Ử[~=DJ-V0ŔỶ\u000f:©KJdTZ*?\u0005E°[\u0003~2ẄCdVẈ0pFEẍ\u0015Y¾?\u0005C#ƅỲ7pĴÞdA]ǮẋF\u0016']Ệ=pKĮ*R\u000f08ẈCdĤỼ~>BÍ=\b\u0012ẘ[~>PÙ-\f\u000f]Z~7LẎ-\u0015[,½'°\u0015[,ẁKJdA]1>B\r6ƅƎ07\u0005ļẇ\u0015[7ữK\r,ÕA6pFÏ1\u0015L¿\u0015\u000f]Z~2ÏCdEGỽ9\u0005@ỳA\u000f*\"ỸD\f\u0006ÔA~&ẈYd[Zª9\u000e\u0007]Ĭ3pVÞ'\u0015\\31WY\u0007\n]Ï~2ẚ]\u0003\u0006ẘ[\r\u000f]Z~#LC,\u0015[6±L\b\u0011[F55\\\u0017d\t\u0007×V~$WỾ*R\u001b*]Ẃ0pĴƝầV\u000f3ẉQ\r*RỢ=pMX=ỴA~2È\u001d'ẒA~#Ỉ\r ỐA9pHỾ-\u0015L¼%\u0005ļẇ\u0015L¼%\u0005N¥\r\u0001CJ0$\u0005~1E_1\"Q\u0007\u0006ÔA~\"ÜL\u0006\u0010]Ɵẃ>B\u0005\u0010PC;(\f\u000f]Z~$M×d[Zª9\u0007\u0007ÕF~ŁẒY\b(TFp2PB*\b\u000f]Z~3IL*\u000f\u000f]Z~œK\r<\\A~$WÌ-\b\u0016ƅƎ07\u0005ļẗ\n\u0006Ỻ\u000f6ữQ\r\u000fvw\t\u000f]Z~3Ä\r6Á\u0013ŔÆA9pGĮ*R\u000f3ĹL\r0ßAdp\b\u0006ÔA~$WÏ1\t\u0007ÁA9pSD®[\u0007\u0006ÔA~8@B\u0003\u0012{f\u000e\u0017Ụ\u000f59H\r'ƅƎ07\u001f\r\u0011\u0010]Z~$L@d[G¾pĴÙ-\u000f\u000f\b\u0005@[1pMÙ*\u000b\u0010Ễ\u000f<ẟ\u0005f\u0007m\u0015~\u0016\u0007]ẘ0pQE°[H~2ÄBdA]ự>B\u0017d\u0015\u0003\\Ề~3ẂCdVÍ+psd\u0014\u001a|ự$\u001f\r\b\u0007ỘN~8ÅC#\r\u0010]Z~>ÑC#\u0015_6ỹH\u0006\u0006ÔA~ŁÄ\f0]@p;L@j]@?>\u0015w\u0015Û~$WỼ*R\u000f*\"JC#\u0015]ǮǱKJ\u0003\u0010ẚ[\n\u0006Ỻ\u000f6ữQ\r)ỦF\u000b\u000f]Z~>BBụ\\\u000fª\u0011\u0010Ễ\u000f<ẟ\u0005F-X\u000f=ǠƄC#\u000f\u000f\u001c*]Ẃ0pĴƝầV\u000f3ẉQ\r/\\B~3ƕƌ*R\u000f&1KE\u000b\u000f]Z~3Ñ\r#\\Î1\u0006\u0006ÔA~2×\u0016)ỨF~2ẄCdVGǿ9\u0005Bỷ[\u000f*©\u0005U¨\u000b\u000f]Z~#DD0TB?\u0006\u0006ÔA~3Ä\u0007\u0006ÔA~&ỮY\r\u000f]Z~$LỪ'\u0015LǮẋL\u000e'ỒN~2ẄCdĤÌ~ŁẂT\u0006\u0006ÔA~7Å\u000b\u0010Ễ\u000f<ẟ\u0005c\fw\u0015~\u0003\u0006ẘ[\u000f\u000f]Z~œK\r<\\A~ MẎ-\u0015\u0010Ễ\u000fŏẉKJdM@¿pĴỾd[H¾)\u001f\r\n\u0017XN,$\u0005L1A@\u0003\u0010ẚ[\u000fŔÖ\u000f*ỿQ\r%@[1pMÙ*|\bỲA6pFE1LỬ0pNE1\u000f%5p\u000e\r7Ụ\u000f58P\r\u0012q\u0015~;\u0014\u0001/\u0007\u00035c/'NyỨ08\u0005N,@Vẝ>\u0005@%E\u0015T=\u0005\u0006dFỾ~=D]dckdpH\u001chX\u001dr=\u0016'N?}1$DY!\u0015l1=HL*Q\u0015~ZW\ro\u0015B½pWB0T[;psi~\u0015]le\u0018\u0010]Ỳ7pBD%[\u000f(ẑ\u0005K%GB~xUE¾A\u0006\u000fŔÖ\u000f<ỽQ\r%@[1pMÙ*\n\u000f]Z~3Ä\r(ÆL\u0007\u0006ÔA~3ỎX\u000b\u000f]Z~8Ỷ\r*ƅỴ=";
      int var4 = "ŕÖ\u000fŏỷ\\\u0001dWẎ0pNE°[H~$MỮdXZ?pQE®X\u000b\u000f]Z~=PLdXỼ7\u0014\u0006Ô@~4DC,\u0015Gữ>B\r*RÏ'j\u0005\n\u0006Ỻ\u000f6ữQ\r\n}m\u000b\u000f]Z~=PLdFẀ3\n\u000f]Z~3Ä\r)ẘ_\t\u0005@[1pFE%A\u0010\u0017Ụ\u000f=±\u0005N¦@\u000fŏǠỆN~\u0015\u001c\u0006ẔA~3ẂCdAGụpTX%L\u000f-ẁ\u0005@-ỰA~ MÀ\u0014\u0007]ẘ0pHỰ-\u0015@ử>\u0005Y½\u0015W²j\u0005\u0013\u0000TA6pVÌ']\u000f2ẗKEdVG?$\u0011\u0010]Ỳ7pBD%[\u000f(ẑ\u0005K%GB\f\u0007ÕF~ŁẒYdTZ*?\u000b\u0002\\\\69KJdg@:M\u0012Ù\u000f2\u00ad\u0005I+\u0015A¾?\u0005ļ·\u0015B¾pNE°[H~$MỮdVG+)ỦCd^G+pĴƝầV%\u001d£\u0005Y,Ỷ\u000f:?\u0005J%XJ~<DJd]@ứ3\u0005F,@\u000fŏỷ\\\f\u00074]N,1JE\u0010\u0006ẊA~(@\r'ÁA9pSD®[\u0007\u0006ÔA~8ẚY\b*@\u00016?DC#\f\u000f]Z~=ẒYdA]ẃ9\u0010\u0006Ỻ\u000f6ữQ\r&Ử[~=DJ-V0ŔỶ\u000f:©KJdTZ*?\u0005E°[\u0003~2ẄCdVẈ0pFEẍ\u0015Y¾?\u0005C#ƅỲ7pĴÞdA]ǮẋF\u0016']Ệ=pKĮ*R\u000f08ẈCdĤỼ~>BÍ=\b\u0012ẘ[~>PÙ-\f\u000f]Z~7LẎ-\u0015[,½'°\u0015[,ẁKJdA]1>B\r6ƅƎ07\u0005ļẇ\u0015[7ữK\r,ÕA6pFÏ1\u0015L¿\u0015\u000f]Z~2ÏCdEGỽ9\u0005@ỳA\u000f*\"ỸD\f\u0006ÔA~&ẈYd[Zª9\u000e\u0007]Ĭ3pVÞ'\u0015\\31WY\u0007\n]Ï~2ẚ]\u0003\u0006ẘ[\r\u000f]Z~#LC,\u0015[6±L\b\u0011[F55\\\u0017d\t\u0007×V~$WỾ*R\u001b*]Ẃ0pĴƝầV\u000f3ẉQ\r*RỢ=pMX=ỴA~2È\u001d'ẒA~#Ỉ\r ỐA9pHỾ-\u0015L¼%\u0005ļẇ\u0015L¼%\u0005N¥\r\u0001CJ0$\u0005~1E_1\"Q\u0007\u0006ÔA~\"ÜL\u0006\u0010]Ɵẃ>B\u0005\u0010PC;(\f\u000f]Z~$M×d[Zª9\u0007\u0007ÕF~ŁẒY\b(TFp2PB*\b\u000f]Z~3IL*\u000f\u000f]Z~œK\r<\\A~$WÌ-\b\u0016ƅƎ07\u0005ļẗ\n\u0006Ỻ\u000f6ữQ\r\u000fvw\t\u000f]Z~3Ä\r6Á\u0013ŔÆA9pGĮ*R\u000f3ĹL\r0ßAdp\b\u0006ÔA~$WÏ1\t\u0007ÁA9pSD®[\u0007\u0006ÔA~8@B\u0003\u0012{f\u000e\u0017Ụ\u000f59H\r'ƅƎ07\u001f\r\u0011\u0010]Z~$L@d[G¾pĴÙ-\u000f\u000f\b\u0005@[1pMÙ*\u000b\u0010Ễ\u000f<ẟ\u0005f\u0007m\u0015~\u0016\u0007]ẘ0pQE°[H~2ÄBdA]ự>B\u0017d\u0015\u0003\\Ề~3ẂCdVÍ+psd\u0014\u001a|ự$\u001f\r\b\u0007ỘN~8ÅC#\r\u0010]Z~>ÑC#\u0015_6ỹH\u0006\u0006ÔA~ŁÄ\f0]@p;L@j]@?>\u0015w\u0015Û~$WỼ*R\u000f*\"JC#\u0015]ǮǱKJ\u0003\u0010ẚ[\n\u0006Ỻ\u000f6ữQ\r)ỦF\u000b\u000f]Z~>BBụ\\\u000fª\u0011\u0010Ễ\u000f<ẟ\u0005F-X\u000f=ǠƄC#\u000f\u000f\u001c*]Ẃ0pĴƝầV\u000f3ẉQ\r/\\B~3ƕƌ*R\u000f&1KE\u000b\u000f]Z~3Ñ\r#\\Î1\u0006\u0006ÔA~2×\u0016)ỨF~2ẄCdVGǿ9\u0005Bỷ[\u000f*©\u0005U¨\u000b\u000f]Z~#DD0TB?\u0006\u0006ÔA~3Ä\u0007\u0006ÔA~&ỮY\r\u000f]Z~$LỪ'\u0015LǮẋL\u000e'ỒN~2ẄCdĤÌ~ŁẂT\u0006\u0006ÔA~7Å\u000b\u0010Ễ\u000f<ẟ\u0005c\fw\u0015~\u0003\u0006ẘ[\u000f\u000f]Z~œK\r<\\A~ MẎ-\u0015\u0010Ễ\u000fŏẉKJdM@¿pĴỾd[H¾)\u001f\r\n\u0017XN,$\u0005L1A@\u0003\u0010ẚ[\u000fŔÖ\u000f*ỿQ\r%@[1pMÙ*|\bỲA6pFE1LỬ0pNE1\u000f%5p\u000e\r7Ụ\u000f58P\r\u0012q\u0015~;\u0014\u0001/\u0007\u00035c/'NyỨ08\u0005N,@Vẝ>\u0005@%E\u0015T=\u0005\u0006dFỾ~=D]dckdpH\u001chX\u001dr=\u0016'N?}1$DY!\u0015l1=HL*Q\u0015~ZW\ro\u0015B½pWB0T[;psi~\u0015]le\u0018\u0010]Ỳ7pBD%[\u000f(ẑ\u0005K%GB~xUE¾A\u0006\u000fŔÖ\u000f<ỽQ\r%@[1pMÙ*\n\u000f]Z~3Ä\r(ÆL\u0007\u0006ÔA~3ỎX\u000b\u000f]Z~8Ỷ\r*ƅỴ=".length();
      char var1 = 30;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 106;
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
                        var47 = 46;
                        break;
                     case 1:
                        var47 = 95;
                        break;
                     case 2:
                        var47 = 69;
                        break;
                     case 3:
                        var47 = 52;
                        break;
                     case 4:
                        var47 = 58;
                        break;
                     case 5:
                        var47 = 79;
                        break;
                     default:
                        var47 = 71;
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
                     t = var5;
                     String[] var11 = new String[5];
                     String[] var9 = t;
                     var11[0] = var9[28];
                     var11[1] = var9[33];
                     var11[2] = var9[23];
                     var11[3] = var9[59];
                     var11[4] = var9[29];
                     X = var11;
                     A = new String[]{var9[82], var9[30], var9[83], var9[41], var9[11], var9[2], var9[54], var9[86]};
                     Q = new String[]{var9[16], var9[19], var9[40], var9[75], var9[43], var9[69], var9[90], var9[44], var9[80], var9[72], var9[26]};
                     m = new String[]{var9[50], var9[31], var9[4], var9[24], var9[66]};
                     Y = new String[]{var9[1], var9[47], var9[88], var9[5]};
                     O = new String[]{var9[55], var9[21], var9[87], var9[84]};
                     x = new String[]{var9[73], var9[77], var9[74], var9[70], var9[51], var9[89], var9[49], var9[17], var9[37]};
                     W = new String[]{var9[27], var9[60]};
                     b = new String[]{var9[32], var9[38], var9[39], var9[52]};
                     Z = new String[]{var9[42], var9[15], var9[18], var9[62]};
                     D = new String[]{var9[71], var9[9], var9[57]};
                     L = new String[]{var9[10], var9[85]};
                     U = new String[]{var9[7], var9[35], var9[0], var9[14], var9[25], var9[53], var9[67], var9[48]};
                     V = new String[]{var9[46], var9[3], var9[65], var9[20]};
                     F = new String[]{var9[91], var9[61], var9[45], var9[6], var9[12]};
                     S = new String[]{var9[56], var9[78]};
                     k = new String[]{var9[76], var9[68], var9[34]};
                     c = new String[]{var9[63], var9[92], var9[8], var9[22], var9[81], var9[58], var9[13]};
                     G = new String[]{var9[36]};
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

                  var2 = "w2)C\u000247Ɨ.g\f\u0011tỦ3\fI?«X }Ľễw+_Ẇ3";
                  var4 = "w2)C\u000247Ɨ.g\f\u0011tỦ3\fI?«X }Ľễw+_Ẇ3".length();
                  var1 = 11;
                  var8 = -1;
            }

            var10000 = 24;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
