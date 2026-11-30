public class m1 {
   private static final String[] a;

   public int L(byte[] var1, int var2) {
      boolean var3 = _j.R();
      byte var4 = (byte)(var1.length - var2);

      while(var2 < var1.length) {
         var1[var2] = var4;
         ++var2;
         if (var3) {
            break;
         }
      }

      return var4;
   }

   public int j(byte[] var1) {
      boolean var2 = _j.R();
      int var3;
      if ((var3 = var1[var1.length - 1] & 255) <= var1.length && var3 != 0) {
         int var4 = 1;

         int var10000;
         while(true) {
            if (var4 <= var3) {
               var10000 = var1[var1.length - var4];
               if (var2) {
                  break;
               }

               if (var10000 != var3) {
                  String[] var5 = a;
                  throw new sf(var5[1]);
               }

               ++var4;
               if (!var2) {
                  continue;
               }
            }

            var10000 = var3;
            break;
         }

         return var10000;
      } else {
         throw new sf(a[0]);
      }
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "Y@ah\u0016b\u0017JJ%+\u001b|\n\\Qq-\u0010\u0013Y@ah\u0016b\u0017JJ%+\u001b|\n\\Qq-\u0010";
      int var4 = "Y@ah\u0016b\u0017JJ%+\u001b|\n\\Qq-\u0010\u0013Y@ah\u0016b\u0017JJ%+\u001b|\n\\Qq-\u0010".length();
      char var1 = 19;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 103;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 103;
               var10006 = var6;
            } else {
               var13 = 103;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 103;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 78;
                     break;
                  case 1:
                     var28 = 70;
                     break;
                  case 2:
                     var28 = 98;
                     break;
                  case 3:
                     var28 = 47;
                     break;
                  case 4:
                     var28 = 19;
                     break;
                  case 5:
                     var28 = 105;
                     break;
                  default:
                     var28 = 31;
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
