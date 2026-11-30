import vn.lapro.GameMidlet;

public class mj implements hm {
   private final String V;
   private static final String b;

   mj(String var1) {
      this.V = var1;
   }

   public final void l() {
      GameMidlet.a(this.V);
   }

   private mj() {
   }

   public static boolean O(String param0) {
      // $FF: Couldn't be decompiled
   }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      char[] var10003 = ")Z!T|MO\u000eD3".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 104;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 104;
         var10006 = var0;
      } else {
         var6 = 104;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            b = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 104;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 3;
               break;
            case 1:
               var22 = 94;
               break;
            case 2:
               var22 = 40;
               break;
            case 3:
               var22 = 95;
               break;
            case 4:
               var22 = 127;
               break;
            case 5:
               var22 = 112;
               break;
            default:
               var22 = 84;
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
               b = var12;
               return;
            }

            var10005 = var10002;
            var10004 = var6;
            var10006 = var0;
         }
      }
   }
}
