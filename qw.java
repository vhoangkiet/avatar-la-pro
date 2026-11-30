final class qw implements q4 {
   private static final String[] a;

   qw(vr var1) {
   }

   public final void T(String var1) {
      StringBuffer var10000 = new StringBuffer();
      String[] var2 = a;
      var10000.append(var2[0]).append(var1).toString();

      try {
         vo.I((new t6(var1)).Q(var2[2]));
      } catch (kd var3) {
         var3.printStackTrace();
      }
   }

   public final void J() {
      vo.I(a[1]);
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "w\u007fp#nr\u000bv\u007fq%dnXa \"\u000eGé\"9Ời\u000b|ẹ{uya\n\u0007i\u007fq&jgN";
      int var4 = "w\u007fp#nr\u000bv\u007fq%dnXa \"\u000eGé\"9Ời\u000b|ẹ{uya\n\u0007i\u007fq&jgN".length();
      char var1 = 17;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 111;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 111;
               var10006 = var6;
            } else {
               var13 = 111;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 111;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 107;
                     break;
                  case 1:
                     var28 = 117;
                     break;
                  case 2:
                     var28 = 109;
                     break;
                  case 3:
                     var28 = 58;
                     break;
                  case 4:
                     var28 = 100;
                     break;
                  case 5:
                     var28 = 111;
                     break;
                  default:
                     var28 = 68;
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
