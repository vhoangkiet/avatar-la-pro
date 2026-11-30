final class sb implements hm {
   private static final String a;

   private sb(byte var1) {
   }

   public final void l() {
      vo.I(a);
   }

   sb() {
      this((byte)0);
   }

   static {
      char[] var10003 = "8*ặx\"\u0019A\u000e7ờ6&Ê\u000f\u001d7ỗ6&QỦ\u000774z§L\u000f\u0001Ǿz61LỜI2õoeZỈ\b\u007fvặ+\u0019Y\u0089\u007fgs7OJ\u001b\u007f`s$T@\u000b686+QN\u000774g0Ø\u000f\n¬4b-Ỻ\u000f\u000bẔ4{ỠM\u000f\u0002Ỡ`6+ỨFE\u007fzü+\u0019\\\f+4ỉeTỆ\n\u007f%&u\t".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 117;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 117;
         var10006 = var0;
      } else {
         var6 = 117;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 117;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 28;
               break;
            case 1:
               var22 = 42;
               break;
            case 2:
               var22 = 97;
               break;
            case 3:
               var22 = 99;
               break;
            case 4:
               var22 = 48;
               break;
            case 5:
               var22 = 76;
               break;
            default:
               var22 = 90;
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
