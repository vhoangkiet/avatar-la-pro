final class dp implements hm {
   final ul O;
   private static final String a;

   dp(_6 var1, ul var2) {
      this.O = var2;
   }

   public final void l() {
      vo.J.c(a, new t0(this), 1);
      vo.J.v.F(true);
      vo.J.v.M(String.valueOf(1));
   }

   static {
      char[] var10003 = "dởw5ǦẾ\u0011P4w".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 109;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 109;
         var10006 = var0;
      } else {
         var6 = 109;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 109;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 90;
               break;
            case 1:
               var22 = 99;
               break;
            case 2:
               var22 = 58;
               break;
            case 3:
               var22 = 52;
               break;
            case 4:
               var22 = 59;
               break;
            case 5:
               var22 = 48;
               break;
            default:
               var22 = 18;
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
