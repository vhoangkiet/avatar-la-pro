import javax.microedition.lcdui.Graphics;

final class un extends li {
   private final e6 k;
   private final int X;
   private final y S;
   private static final String a;

   un(String var1, int var2, e6 var3, int var4, y var5) {
      super(var1, 11, var2);
      this.k = var3;
      this.X = var4;
      this.S = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      this.k.Q(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2);
      vo.p.R(var1, String.valueOf(this.S.c), var2 + _z.aJ / 2, var3 + _z.aJ / 2 + 6, 2);
   }

   public final void Z() {
      boolean var1 = _j.R();
      if (_z.aI && this.X == _z.x - _6._z.size()) {
         label16: {
            _z.f();
            _z.k(a + this.k.J);
            _z.k(this.k.w);
            _z.k(cx.J + this.S.c);
            if (this.k.o > 0) {
               _z.k(cx.q + vo.b(this.S.c * this.k.o) + cx.Jd);
               if (!var1) {
                  break label16;
               }
            }

            if (this.k.j > 0) {
               _z.k(cx.q + vo.b(this.S.c * this.k.j) + cx.Jd);
            }
         }

         _z.k(d9.J());
      }

   }

   static {
      char[] var10003 = "U7W\u0019".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 72;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 72;
         var10006 = var0;
      } else {
         var6 = 72;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 72;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 84;
               break;
            case 1:
               var22 = 59;
               break;
            case 2:
               var22 = 37;
               break;
            case 3:
               var22 = 113;
               break;
            case 4:
               var22 = 107;
               break;
            case 5:
               var22 = 13;
               break;
            default:
               var22 = 115;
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
