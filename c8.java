final class c8 implements hm {
   private static final String a;

   c8(wp var1) {
   }

   public final void l() {
      boolean var1;
      m9.y = (var1 = eu.v().Y()) ? 999 : 3;
      vo.I(a + qu.v(var1));
   }

   static {
      char[] var10003 = "\u0013tx\u001as@86bû\u001a'\r!3!1".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 87;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 87;
         var10006 = var0;
      } else {
         var6 = 87;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 87;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 20;
               break;
            case 1:
               var22 = 76;
               break;
            case 2:
               var22 = 70;
               break;
            case 3:
               var22 = 35;
               break;
            case 4:
               var22 = 80;
               break;
            case 5:
               var22 = 55;
               break;
            default:
               var22 = 23;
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
