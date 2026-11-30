final class sh {
   private static final String a;

   private sh(byte var1) {
   }

   public final boolean equals(Object var1) {
      return var1 == null || var1 == this;
   }

   public final String toString() {
      return a;
   }

   sh() {
      this((byte)0);
   }

   static {
      char[] var10003 = "\tw\u0015o".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 110;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 110;
         var10006 = var0;
      } else {
         var6 = 110;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 110;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 9;
               break;
            case 1:
               var22 = 108;
               break;
            case 2:
               var22 = 23;
               break;
            case 3:
               var22 = 109;
               break;
            case 4:
               var22 = 18;
               break;
            case 5:
               var22 = 32;
               break;
            default:
               var22 = 27;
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
