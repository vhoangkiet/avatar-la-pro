public final class eh {
   private static final char[] E;
   private static final byte[] g;
   private static final String[] a;

   public static char[] V(byte[] var0) {
      int var1 = var0.length;
      var0 = var0;
      int var2 = ((var1 << 2) + 2) / 3;
      char[] var3 = new char[(var1 + 2) / 3 << 2];
      int var4 = 0;

      for(int var5 = 0; var4 < var1; ++var5) {
         int var6 = var0[var4++] & 255;

         int var10000;
         label63: {
            try {
               if (var4 < var1) {
                  var10000 = var0[var4++] & 255;
                  break label63;
               }
            } catch (IllegalArgumentException var13) {
               throw a(var13);
            }

            var10000 = 0;
         }

         int var7 = var10000;

         label55: {
            try {
               if (var4 < var1) {
                  var10000 = var0[var4++] & 255;
                  break label55;
               }
            } catch (IllegalArgumentException var12) {
               throw a(var12);
            }

            var10000 = 0;
         }

         int var8 = var10000;
         int var9 = var6 >>> 2;
         var6 = (var6 & 3) << 4 | var7 >>> 4;
         var7 = (var7 & 15) << 2 | var8 >>> 6;
         var8 &= 63;

         int var28;
         char var10002;
         label47: {
            try {
               var3[var5++] = E[var9];
               var3[var5++] = E[var6];
               var22 = var3;
               var28 = var5;
               if (var5 < var2) {
                  var10002 = E[var7];
                  break label47;
               }
            } catch (IllegalArgumentException var11) {
               throw a(var11);
            }

            var10002 = '=';
         }

         label40: {
            try {
               var22[var28] = var10002;
               var23 = var3;
               ++var5;
               var28 = var5;
               if (var5 < var2) {
                  var10002 = E[var8];
                  break label40;
               }
            } catch (IllegalArgumentException var10) {
               throw a(var10);
            }

            var10002 = '=';
         }

         var23[var28] = var10002;
      }

      return var3;
   }

   public static byte[] O(String param0) {
      // $FF: Couldn't be decompiled
   }

   private eh() {
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "+\u001b,slV\bB\u0014(wyV\u0007\u0016\u001226bYD \u00163s=\u0003D\u0007\u0019#yoR\u0000B\u0013!bj\u0019=.\u0012.q\u007f_D\r\u0011`TjD\u0001TC`seT\u000b\u0006\u0012$6bY\u0014\u0017\u0003`e\u007fE\r\f\u0010`\u007fx\u0017\n\r\u0003`w+Z\u0011\u000e\u0003)fgRD\r\u0011`\"%)+\u001b,slV\bB\u0014(wyV\u0007\u0016\u001226bYD \u00163s=\u0003D\u0007\u0019#yoR\u0000B\u0013!bj\u0019";
      int var4 = "+\u001b,slV\bB\u0014(wyV\u0007\u0016\u001226bYD \u00163s=\u0003D\u0007\u0019#yoR\u0000B\u0013!bj\u0019=.\u0012.q\u007f_D\r\u0011`TjD\u0001TC`seT\u000b\u0006\u0012$6bY\u0014\u0017\u0003`e\u007fE\r\f\u0010`\u007fx\u0017\n\r\u0003`w+Z\u0011\u000e\u0003)fgRD\r\u0011`\"%)+\u001b,slV\bB\u0014(wyV\u0007\u0016\u001226bYD \u00163s=\u0003D\u0007\u0019#yoR\u0000B\u0013!bj\u0019".length();
      char var1 = ')';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label94: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var29 = 110;
            var10002 = var10003;
            int var17 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 110;
               var10006 = var6;
            } else {
               var29 = 110;
               var17 = var10004;
               if (var10004 <= var6) {
                  break label94;
               }

               var10005 = var10003;
               var10004 = 110;
               var10006 = var6;
            }

            while(true) {
               int var44 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var44 = 12;
                     break;
                  case 1:
                     var44 = 25;
                     break;
                  case 2:
                     var44 = 46;
                     break;
                  case 3:
                     var44 = 120;
                     break;
                  case 4:
                     var44 = 101;
                     break;
                  case 5:
                     var44 = 89;
                     break;
                  default:
                     var44 = 10;
               }

               var10005[var10006] = (char)(var44 ^ var10004 ^ var44);
               ++var6;
               if (var29 == 0) {
                  var10006 = var29;
                  var10005 = var10002;
                  var10004 = var29;
               } else {
                  if (var17 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var29;
                  var10006 = var6;
               }
            }
         }

         String var35 = new String(var10002);
         boolean var19 = true;
         var5[var3++] = var35;
         if ((var0 += var1) >= var4) {
            a = var5;
            E = new char[64];
            int var7 = 0;

            for(char var8 = 'A'; var8 <= 'Z'; E[var7++] = var8++) {
            }

            for(char var15 = 'a'; var15 <= 'z'; E[var7++] = var15++) {
            }

            for(char var16 = '0'; var16 <= '9'; E[var7++] = var16++) {
            }

            E[var7++] = '+';
            E[var7] = '/';
            g = new byte[128];
            var7 = 0;

            try {
               while(var7 < g.length) {
                  g[var7] = -1;
                  ++var7;
               }
            } catch (IllegalArgumentException var10) {
               throw a(var10);
            }

            var7 = 0;

            try {
               while(var7 < 64) {
                  g[E[var7]] = (byte)var7;
                  ++var7;
               }

               return;
            } catch (IllegalArgumentException var9) {
               throw a(var9);
            }
         }

         var1 = var2.charAt(var0);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }
}
