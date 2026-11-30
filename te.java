final class te implements hm {
   private static final String a;

   te(qp var1) {
   }

   public final void l() {
      vo.I(a);
   }

   static {
      char[] var10003 = "\"'\n?H\u0010É\fr\u001a1\u0006\u001a\b\u0000:ặp\u000b\u001aẉ\u001ar\u0015¸\u0005RI\u0016&\u0011p\u000e\u0013Z\u000e|^\u0011\u001d\u0006GC\u0019=p\u001e\u0092\b\"'\n?H4A\u0010:^;\u0000\u0086F\u0004r\u001d8ỉ\u000b\b\u0000«\u00107H\u001eÒ\u0000|".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 60;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 60;
         var10006 = var0;
      } else {
         var6 = 60;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 60;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 95;
               break;
            case 1:
               var22 = 110;
               break;
            case 2:
               var22 = 66;
               break;
            case 3:
               var22 = 108;
               break;
            case 4:
               var22 = 84;
               break;
            case 5:
               var22 = 78;
               break;
            default:
               var22 = 20;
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
