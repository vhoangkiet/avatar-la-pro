final class w implements hm {
   private static final String a;

   public final void l() {
      boolean var1 = _j.R();
      String var2 = cx.d1;
      switch (_w.S().o) {
         case 0:
            sa.r().D(11);
            if (!var1) {
               break;
            }
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
            sa.r().D(9);
            if (!var1) {
               break;
            }
         case 7:
            sa.r().D(10);
      }

      vo.a(var2 + cx.K[_w.S().o] + a);
   }

   static {
      char[] var10003 = "\u000bNE".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 74;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 74;
         var10006 = var0;
      } else {
         var6 = 74;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 74;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 111;
               break;
            case 1:
               var22 = 42;
               break;
            case 2:
               var22 = 33;
               break;
            case 3:
               var22 = 78;
               break;
            case 4:
               var22 = 4;
               break;
            case 5:
               var22 = 53;
               break;
            default:
               var22 = 22;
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
