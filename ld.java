import javax.microedition.lcdui.Graphics;

final class ld extends li {
   private final ul H;
   private final int L;
   private static final String a;

   ld(String var1, int var2, ul var3, int var4) {
      super(var1, 8, var2);
      this.H = var3;
      this.L = var4;
   }

   public final void O(Graphics var1, int var2, int var3) {
      k9.J(var1, this.H.h, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }

   public final void Z() {
      if (this.L == _z.x - t1.F.length && _z.aI) {
         _z.f();
         _z.k(a + this.H.p);
         _z.k(this.H.V + "(" + this.H.Y + cx.d4 + ")");
         _z.k(cx.d + vo.x(this.H.D[0], this.H.D[1], false));
         _z.k(this.H.Z);
         _z.k(d9.J());
      }

   }

   static {
      char[] var10003 = "g\u0004\u001at".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 1;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 1;
         var10006 = var0;
      } else {
         var6 = 1;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 1;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 47;
               break;
            case 1:
               var22 = 65;
               break;
            case 2:
               var22 = 33;
               break;
            case 3:
               var22 = 85;
               break;
            case 4:
               var22 = 27;
               break;
            case 5:
               var22 = 2;
               break;
            default:
               var22 = 63;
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
