public final class uf implements hm {
   private static final String[] a;

   public final void l() {
      long var1;
      t6 var3 = vu.Q(var1 = System.currentTimeMillis());

      try {
         String[] var4 = a;
         vu.k(var4[2], var4[0], var3, new g(this, var1));
      } catch (Exception var5) {
         vo.I(a[1]);
      }
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "w~2@\f5cyu!\u000eSèfjẲ/+hẸ?&\u0017'*\u000bO|#r#/xxr(a";
      int var4 = "w~2@\f5cyu!\u000eSèfjẲ/+hẸ?&\u0017'*\u000bO|#r#/xxr(a".length();
      char var1 = '\n';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 40;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 40;
               var10006 = var6;
            } else {
               var13 = 40;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 40;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 56;
                     break;
                  case 1:
                     var28 = 51;
                     break;
                  case 2:
                     var28 = 110;
                     break;
                  case 3:
                     var28 = 46;
                     break;
                  case 4:
                     var28 = 77;
                     break;
                  case 5:
                     var28 = 110;
                     break;
                  default:
                     var28 = 35;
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
