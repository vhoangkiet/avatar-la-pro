final class l4 implements hm {
   private static final String a;

   l4(mm var1) {
   }

   public final void l() {
      if (!vo.J.v.L().equals("")) {
         d9.P().T(a + vo.J.v.L().trim());
      }

   }

   static {
      char[] var10003 = "}~LC\u000fz.".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 39;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 39;
         var10006 = var0;
      } else {
         var6 = 39;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 39;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 34;
               break;
            case 1:
               var22 = 56;
               break;
            case 2:
               var22 = 15;
               break;
            case 3:
               var22 = 28;
               break;
            case 4:
               var22 = 69;
               break;
            case 5:
               var22 = 37;
               break;
            default:
               var22 = 41;
         }

         var10005[var10006] = (char)(var22 ^ var10004 ^ var22);
         ++var0;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10004 = var6;
         } else {
            if (var1 <= var0) {
               String var12 = new String(var10002);
               var1 = -1;
               a = var12;
               return;
            }

            var10005 = var10002;
            var10004 = var6;
            var10006 = var0;
         }
      }
   }
}
