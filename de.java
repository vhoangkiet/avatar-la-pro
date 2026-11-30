public final class de {
   public static boolean N;
   public static boolean O;
   public static boolean Q;
   public static int U;
   public static int c;
   public static boolean i;
   public static boolean T;
   public static boolean A;
   public static boolean Y;
   private static final String a;

   public static void z(int var0) {
      boolean var10000;
      switch (var0) {
         case -98:
         case -97:
         case -80:
         case 51:
         case 53:
         case 54:
         case 55:
         case 57:
            var10000 = false;
            break;
         default:
            var10000 = true;
      }

      if (var10000) {
         (new StringBuffer()).append(a).append(var0).toString();
      }

      switch (var0) {
         case 8:
            _d.s2 = false;
            return;
         case 62:
            N = false;
            return;
         case 64:
            Q = false;
            if (c > 0) {
               --c;
            }

            return;
         case 65:
            Y = false;
            return;
         case 66:
            O = false;
            if (U > 0) {
               --U;
            }

            return;
         case 71:
            T = false;
            return;
         case 73:
            i = false;
            return;
         default:
      }
   }

   static {
      char[] var10003 = "*>|f@T5".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 49;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 49;
         var10006 = var0;
      } else {
         var6 = 49;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 49;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 105;
               break;
            case 1:
               var22 = 106;
               break;
            case 2:
               var22 = 59;
               break;
            case 3:
               var22 = 52;
               break;
            case 4:
               var22 = 28;
               break;
            case 5:
               var22 = 1;
               break;
            default:
               var22 = 57;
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
