public final class u5 extends Thread {
   private static final String a;

   public final void run() {
      _6.H(4000);
      vo.I(a);
   }

   static {
      char[] var10003 = "Ļì9\u0003ộQ\u0005\u000b~l\u0086\u0012K\u0010ÇaqGSJ\u0016D/{\u0086\\\u001fųÊ/}\b\u0012O\nÊ{9\u000f[Ỹ\f\u000bcỎ\u000e\u0012\\ẅJ/r\u000e_\u001f\u0001ƛƮw\u0000\u0012G\u0003Eg8".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 90;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 90;
         var10006 = var0;
      } else {
         var6 = 90;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 90;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 113;
               break;
            case 1:
               var22 = 85;
               break;
            case 2:
               var22 = 67;
               break;
            case 3:
               var22 = 61;
               break;
            case 4:
               var22 = 104;
               break;
            case 5:
               var22 = 101;
               break;
            default:
               var22 = 56;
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
