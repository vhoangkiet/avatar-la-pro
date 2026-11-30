final class qa implements hm {
   private static final String a;

   public final void l() {
      vo.I(a);
   }

   static {
      char[] var10003 = "\u000f!\u0019p\tứ\u0014d\t)¤\t1A&\u0083/pŶǦẂ'B5\"\b8\u0006dSqp\u0017>\u009b0B2ửG\"Ẑd\u0000Ẏ".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 37;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 37;
         var10006 = var0;
      } else {
         var6 = 37;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 37;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 97;
               break;
            case 1:
               var22 = 71;
               break;
            case 2:
               var22 = 100;
               break;
            case 3:
               var22 = 117;
               break;
            case 4:
               var22 = 66;
               break;
            case 5:
               var22 = 115;
               break;
            default:
               var22 = 68;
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
