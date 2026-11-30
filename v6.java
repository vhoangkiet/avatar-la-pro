final class v6 implements hm {
   private final _b O;
   private static final String[] a;

   v6(v var1, _b var2) {
      this.O = var2;
   }

   public final void l() {
      String[] var2 = a;
      _h.mt = this.O.p(var2[0], 1);
      wg var1;
      if ((var1 = this.O.C(var2[1])) != null) {
         var1.s(_h.mt == 0);
      }

   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "i\u000bs\u0014:>%\u007f\ti\u000bs\u00146?&v\u001e";
      int var4 = "i\u000bs\u0014:>%\u007f\ti\u000bs\u00146?&v\u001e".length();
      char var1 = '\b';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 69;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 69;
               var10006 = var6;
            } else {
               var13 = 69;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 69;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 95;
                     break;
                  case 1:
                     var28 = 62;
                     break;
                  case 2:
                     var28 = 95;
                     break;
                  case 3:
                     var28 = 63;
                     break;
                  case 4:
                     var28 = 50;
                     break;
                  case 5:
                     var28 = 20;
                     break;
                  default:
                     var28 = 4;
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
