public final class s6 implements hm {
   private static final String[] a;

   public final void l() {
      long var1;
      t6 var3 = vu.Q(var1 = System.currentTimeMillis());

      try {
         String[] var4 = a;
         vu.k(var4[0], var4[1], var3, new qo(this, var1));
      } catch (Exception var5) {
         vo.I(a[2]);
      }
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "'j;9bs\u0006\u0011b:\u000eSf\u0000\u001be?\u0010\u001fh*\u001dWd\u001d\u0017i\u001d,Bb\u0017\u0010l\u000e;þ~!ụ\u007fT\u0000Ắ'm@wU";
      int var4 = "'j;9bs\u0006\u0011b:\u000eSf\u0000\u001be?\u0010\u001fh*\u001dWd\u001d\u0017i\u001d,Bb\u0017\u0010l\u000e;þ~!ụ\u007fT\u0000Ắ'm@wU".length();
      char var1 = 17;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 59;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 59;
               var10006 = var6;
            } else {
               var13 = 59;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 59;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 67;
                     break;
                  case 1:
                     var28 = 54;
                     break;
                  case 2:
                     var28 = 101;
                     break;
                  case 3:
                     var28 = 118;
                     break;
                  case 4:
                     var28 = 9;
                     break;
                  case 5:
                     var28 = 45;
                     break;
                  default:
                     var28 = 79;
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
