import javax.microedition.lcdui.Graphics;

final class uy extends li {
   private int O = 0;
   private final y g;
   private static final String a;

   public uy(String var1, hm var2, int var3, y var4) {
      super(var1, var2);
      this.O = var3;
      this.g = var4;
   }

   public final void O(Graphics var1, int var2, int var3) {
      if (this.g.B < 50) {
         t1.q(this.g.B).r(var1, 7, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
         vo.p.R(var1, String.valueOf(this.g.c), var2 + _z.aJ / 2, var3 + _z.aJ / 2 + 6, 2);
      } else {
         var2 += _z.aJ / 2;
         var3 += _z.aJ / 2;
         k9.J(var1, t1.L(this.g.B).O, var2, var3, 3);
         vo.p.R(var1, String.valueOf(this.g.c), var2, var3 + 6, 2);
      }
   }

   public final void Z() {
      if (this.O == _z.x) {
         _z.f();
         _z.k(a + this.g.B);
         _z.k(this.g.C);
         _z.k(cx.J + this.g.c);
         _z.k(cx.q + vo.b(this.g.f[0] * this.g.c) + cx.Jd);
         _z.k(d9.J());
      }

   }

   static {
      char[] var10003 = "rdx$".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 84;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 84;
         var10006 = var0;
      } else {
         var6 = 84;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 84;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 111;
               break;
            case 1:
               var22 = 116;
               break;
            case 2:
               var22 = 22;
               break;
            case 3:
               var22 = 80;
               break;
            case 4:
               var22 = 46;
               break;
            case 5:
               var22 = 96;
               break;
            default:
               var22 = 80;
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
