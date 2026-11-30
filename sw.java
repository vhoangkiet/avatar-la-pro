final class sw implements hm {
   private final _b Z;
   private static final String[] a;

   sw(_b var1) {
      this.Z = var1;
   }

   public final void l() {
      String[] var1 = a;
      we.A(this.Z.p(var1[0], 500));
      we.u(this.Z.c(var1[1], false));
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "|?\u0015GB\b{2\u0018H\\\u0006)-";
      int var4 = "|?\u0015GB\b{2\u0018H\\\u0006)-".length();
      char var1 = 5;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 9;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 9;
               var10006 = var6;
            } else {
               var13 = 9;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 9;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 17;
                     break;
                  case 1:
                     var28 = 83;
                     break;
                  case 2:
                     var28 = 112;
                     break;
                  case 3:
                     var28 = 47;
                     break;
                  case 4:
                     var28 = 50;
                     break;
                  case 5:
                     var28 = 106;
                     break;
                  default:
                     var28 = 120;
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
