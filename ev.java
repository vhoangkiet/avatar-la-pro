import java.util.Vector;

final class ev implements hm {
   final _c R;
   private final String x;
   private final String[] J;
   private final int P;
   private final byte K;
   private final byte[] j;
   private static final String b;

   ev(_c var1, String var2, String[] var3, int var4, byte var5, byte[] var6) {
      this.R = var1;
      this.x = var2;
      this.J = var3;
      this.P = var4;
      this.K = var5;
      this.j = var6;
   }

   public final void l() {
      boolean var1 = _j.R();
      Vector var2 = new Vector();
      if (!_c.G(this.R) && this.x.equals(b)) {
         var2.addElement(new li(cx.Bn, 50));
      }

      int var3 = 0;

      while(true) {
         if (var3 < this.J.length) {
            var2.addElement(new li(this.J[var3], new kg(this, this.P, this.K, this.j, var3)));
            if (var1) {
               break;
            }

            ++var3;
            if (!var1) {
               continue;
            }
         }

         __.G().b(var2, 0);
         break;
      }

   }

   static {
      char[] var10003 = "kC\u000eP+uZdB\u0013".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 116;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 116;
         var10006 = var0;
      } else {
         var6 = 116;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            b = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 116;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 121;
               break;
            case 1:
               var22 = 69;
               break;
            case 2:
               var22 = 19;
               break;
            case 3:
               var22 = 65;
               break;
            case 4:
               var22 = 49;
               break;
            case 5:
               var22 = 101;
               break;
            default:
               var22 = 66;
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
