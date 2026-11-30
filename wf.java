final class wf implements hm {
   private static final String a;

   wf(wp var1) {
   }

   public final void l() {
      d9.P().T(a);
   }

   static {
      char[] var10003 = "^E\u0002g\u0018)".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 14;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 14;
         var10006 = var0;
      } else {
         var6 = 14;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 14;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 32;
               break;
            case 1:
               var22 = 63;
               break;
            case 2:
               var22 = 123;
               break;
            case 3:
               var22 = 11;
               break;
            case 4:
               var22 = 119;
               break;
            case 5:
               var22 = 73;
               break;
            default:
               var22 = 108;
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
