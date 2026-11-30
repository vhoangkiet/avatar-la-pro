import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

final class ub extends li {
   private int e = 0;
   private final String Q;
   private final String Y;
   private final short d;
   private final short o;
   private final int x;
   private static final String a;

   public ub(String var1, hm var2, int var3, String var4, short var5, String var6, int var7, short var8) {
      super(var1, var2);
      this.e = var3;
      this.Q = var4;
      this.d = var5;
      this.Y = var6;
      this.x = var7;
      this.o = var8;
   }

   public final void Z() {
      boolean var1 = _j.c();
      if (_z.aI && this.e == _z.x) {
         wn var2;
         label31: {
            _z.f();
            if (GameMidlet.a.n == 1) {
               var2 = k9.J(this.d);
               if (var1) {
                  break label31;
               }
            }

            var2 = k9.J(this.o);
         }

         if (var2.n != -1) {
            label38: {
               if (GameMidlet.a.n == 1) {
                  d9.P();
                  d9.G(var2);
                  if (var1) {
                     break label38;
                  }
               }

               d9.P();
               d9.G(var2);
            }
         }

         _z.k(this.Q);
         if (this.Y != null) {
            _z.k(this.Y);
         }

         if (this.x >= 0) {
            _z.k(cx.d + vo.b(this.x) + a);
         }
      }

   }

   public final void O(Graphics var1, int var2, int var3) {
      wn var5;
      label11: {
         boolean var4 = _j.R();
         if (GameMidlet.a.n == 1) {
            var5 = k9.J(this.d);
            if (!var4) {
               break label11;
            }
         }

         var5 = k9.J(this.o);
      }

      var5.A(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }

   static {
      char[] var10003 = "/t\u001c-".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 107;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 107;
         var10006 = var0;
      } else {
         var6 = 107;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 107;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 100;
               break;
            case 1:
               var22 = 75;
               break;
            case 2:
               var22 = 30;
               break;
            case 3:
               var22 = 43;
               break;
            case 4:
               var22 = 100;
               break;
            case 5:
               var22 = 64;
               break;
            default:
               var22 = 35;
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
