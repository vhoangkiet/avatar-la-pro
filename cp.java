final class cp implements Runnable {
   private final int Q;
   private final int O;
   private final int d;
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   cp(int var1, int var2, int var3) {
      this.Q = var1;
      this.O = var2;
      this.d = var3;
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }

   static {
      String[] var13 = new String[2];
      int var11 = 0;
      String var10 = ",\u001fI+m'¯\u0003\r\u001d'Ứ9m\u001bệId=!Ụ\u0000JĬ%#.m\u000e\u0002ẜ=li\u000fỈ\u0007\u001d\u000b\u0006iŜẮJIừ9i,\u0018\u001eRN\u001eẘm\u0001ọSdŜªm\u0003\u0088S#wi5.\u0002Ç'm$Ầ\u0003\r\u001d&Ử'mż\u0089\u001d*¯'*M\tẘ4m=%\u008d\u0004Ud.½#\n`nẕm%Ừ\u0003JĬ§m'¯\u0003\r\u0007d";
      int var12 = ",\u001fI+m'¯\u0003\r\u001d'Ứ9m\u001bệId=!Ụ\u0000JĬ%#.m\u000e\u0002ẜ=li\u000fỈ\u0007\u001d\u000b\u0006iŜẮJIừ9i,\u0018\u001eRN\u001eẘm\u0001ọSdŜªm\u0003\u0088S#wi5.\u0002Ç'm$Ầ\u0003\r\u001d&Ử'mż\u0089\u001d*¯'*M\tẘ4m=%\u008d\u0004Ud.½#\n`nẕm%Ừ\u0003JĬ§m'¯\u0003\r\u0007d".length();
      char var9 = 'E';
      int var8 = -1;

      while(true) {
         char[] var10002;
         label50: {
            ++var8;
            char[] var10003 = var10.substring(var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var23 = 51;
            var10002 = var10003;
            int var16 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 51;
               var10006 = var14;
            } else {
               var23 = 51;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label50;
               }

               var10005 = var10003;
               var10004 = 51;
               var10006 = var14;
            }

            while(true) {
               int var40 = var10005[var10006];
               switch (var14 % 7) {
                  case 0:
                     var40 = 94;
                     break;
                  case 1:
                     var40 = 89;
                     break;
                  case 2:
                     var40 = 14;
                     break;
                  case 3:
                     var40 = 119;
                     break;
                  case 4:
                     var40 = 126;
                     break;
                  case 5:
                     var40 = 122;
                     break;
                  default:
                     var40 = 126;
               }

               var10005[var10006] = (char)(var40 ^ var10004 ^ var40);
               ++var14;
               if (var23 == 0) {
                  var10006 = var23;
                  var10005 = var10002;
                  var10004 = var23;
               } else {
                  if (var16 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var23;
                  var10006 = var14;
               }
            }
         }

         String var30 = new String(var10002);
         int var18 = -1;
         var13[var11++] = var30;
         if ((var8 += var9) >= var12) {
            a = var13;
            long var0 = 395561471002039336L;
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "e2ç\u001e§3OÍVJ\u0090»±W+ü";
            int var5 = "e2ç\u001e§3OÍVJ\u0090»±W+ü".length();
            int var2 = 0;

            do {
               var18 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var18, var2).getBytes("ISO-8859-1");
               var18 = var3++;
               long var31 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
               boolean var25 = true;
               var6[var18] = var31;
            } while(var2 < var5);

            b = var6;
            c = new Long[2];
            return;
         }

         var9 = var10.charAt(var8);
      }
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 2580) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
