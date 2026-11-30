final class vv implements Runnable {
   private final vr B;
   private static final String[] a;
   private static final long b;

   vv(vr var1) {
      this.B = var1;
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      String[] var7 = new String[15];
      int var5 = 0;
      String var4 = "l\u0001p8JẌ\u0001=Y1\u0015\r+I>\tPVU)e=\rER\u0007.M<\rLTD\u00024Y\u0005 I&\tN\u0007*M\"\u0001KYF\rl\u0001pżÃ\u0017O+Ņp\u001fẍT\nl\u0001p8JẌ\u0001*M>\u0005 Y?\u0002E\b\"I'%VRL?#$X$\u001cQ\r\u000ecE=\u000b\fR[;M)BOXC%\u00031\u001cK\u0018F)B5\u001eCCD\u0004\"M=\t\t Y?\u0002E|I#M";
      int var6 = "l\u0001p8JẌ\u0001=Y1\u0015\r+I>\tPVU)e=\rER\u0007.M<\rLTD\u00024Y\u0005 I&\tN\u0007*M\"\u0001KYF\rl\u0001pżÃ\u0017O+Ņp\u001fẍT\nl\u0001p8JẌ\u0001*M>\u0005 Y?\u0002E\b\"I'%VRL?#$X$\u001cQ\r\u000ecE=\u000b\fR[;M)BOXC%\u00031\u001cK\u0018F)B5\u001eCCD\u0004\"M=\t\t Y?\u0002E|I#M".length();
      char var3 = 11;
      int var10 = -1;

      label55:
      while(true) {
         byte var10000 = 90;
         ++var10;
         String var10001 = var4.substring(var10, var10 + var3);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var28 = var10001.toCharArray();
               int var10004 = var28.length;
               int var8 = 0;
               byte var31 = var10000;
               var23 = var28;
               int var16 = var10004;
               char[] var40;
               int var10006;
               if (var10004 <= 1) {
                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               } else {
                  var31 = var10000;
                  var16 = var10004;
                  if (var10004 <= var8) {
                     break label50;
                  }

                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               }

               while(true) {
                  int var49 = var40[var10006];
                  switch (var8 % 7) {
                     case 0:
                        var49 = 22;
                        break;
                     case 1:
                        var49 = 118;
                        break;
                     case 2:
                        var49 = 10;
                        break;
                     case 3:
                        var49 = 54;
                        break;
                     case 4:
                        var49 = 120;
                        break;
                     case 5:
                        var49 = 109;
                        break;
                     default:
                        var49 = 123;
                  }

                  var40[var10006] = (char)(var49 ^ var10004 ^ var49);
                  ++var8;
                  if (var31 == 0) {
                     var10006 = var31;
                     var40 = var23;
                     var10004 = var31;
                  } else {
                     if (var16 <= var8) {
                        break;
                     }

                     var40 = var23;
                     var10004 = var31;
                     var10006 = var8;
                  }
               }
            }

            String var39 = new String(var23);
            switch (var10002) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     long var0 = 8629994603067283104L;
                     long var26 = 8629994603067282760L ^ var0;
                     boolean var18 = true;
                     b = var26;
                     return;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label55;
                  }

                  var4 = "W6[r4$-\tP<Ag<!0V!";
                  var6 = "W6[r4$-\tP<Ag<!0V!".length();
                  var3 = 7;
                  var10 = -1;
            }

            var10000 = 37;
            ++var10;
            var10001 = var4.substring(var10, var10 + var3);
            var10002 = 0;
         }
      }
   }
}
