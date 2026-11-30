import vn.lapro.GameMidlet;

public final class c1 extends Thread {
   public static int d;
   public static int S;
   private static final String a;

   public final void run() {
      boolean var1 = _j.R();
      if (GameMidlet.a.kQ[0] <= 3000) {
         vo.I(cx.JY + cx.Gu + a);
      } else {
         d = 0;
         sr.S().n(S, 0, 0);
         _6.H(1000);
         sr.S().B(34, -1);
         _6.H(200);
         sr.S().B(35, -1);
         _6.H(200);
         sr.S().B(36, -1);
         _6.H(200);
         sr.S().B(40, -1);
         _6.H(200);
         sr.S().B(41, -1);
         _6.H(200);
         sr.S().B(38, -1);
         _6.H(200);
         sr.S().B(43, -1);
         _6.H(200);
         sr.S().B(54, -1);
         _6.H(200);
         sr.S().B(47, -1);
         _6.H(200);
         sr.S().B(50, -1);
         _6.H(200);
         sr.S().B(44, -1);
         _6.H(200);
         int var2 = 0;

         while(var2 < 10) {
            if (d != 0) {
               sa.r().C(d);
               return;
            }

            _6.H(100);
            ++var2;
            if (var1) {
               break;
            }
         }

      }
   }

   static {
      char[] var10003 = "HŘẦ?\u0006j\u0003H?\u008c?\u001dÿ\rH(\f?\bẲ\u0012F".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 79;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 79;
         var10006 = var0;
      } else {
         var6 = 79;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 79;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 39;
               break;
            case 1:
               var22 = 6;
               break;
            case 2:
               var22 = 42;
               break;
            case 3:
               var22 = 80;
               break;
            case 4:
               var22 = 36;
               break;
            case 5:
               var22 = 80;
               break;
            default:
               var22 = 45;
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
