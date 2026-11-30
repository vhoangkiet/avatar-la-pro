public final class tq {
   public final int f;
   public final int H;
   private static final String[] a;

   public tq(int var1, int var2) {
      this.f = var1;
      this.H = var2;
   }

   public final String toString() {
      StringBuffer var10000 = (new StringBuffer()).append(this.getClass().getName());
      String[] var1 = a;
      return var10000.append(var1[2]).append(this.f).append(var1[0]).append(this.H).append(var1[1]).toString();
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "zw6\u0013*\u000b,P\u0002z\u0003\t\u000btO\f6!NJ^";
      int var4 = "zw6\u0013*\u000b,P\u0002z\u0003\t\u000btO\f6!NJ^".length();
      char var1 = '\b';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 101;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 101;
               var10006 = var6;
            } else {
               var13 = 101;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 101;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 21;
                     break;
                  case 1:
                     var28 = 27;
                     break;
                  case 2:
                     var28 = 35;
                     break;
                  case 3:
                     var28 = 25;
                     break;
                  case 4:
                     var28 = 60;
                     break;
                  case 5:
                     var28 = 55;
                     break;
                  default:
                     var28 = 115;
               }

               var10005[var10006] = (char)(var28 ^ var10004 ^ var28);
               ++var6;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var10004 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var13;
                  var10006 = var6;
               }
            }
         }

         String var19 = new String(var10002);
         boolean var10 = true;
         var5[var3++] = var19;
         if ((var0 += var1) >= var4) {
            a = var5;
            return;
         }

         var1 = var2.charAt(var0);
      }
   }
}
