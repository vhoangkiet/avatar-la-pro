import javax.microedition.lcdui.Graphics;

final class uq extends li {
   private final wn C;
   private final byte K;
   private static final String a;

   uq(d9 var1, String var2, hm var3, wn var4, byte var5) {
      super(var2, var3);
      this.C = var4;
      this.K = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      this.C.A(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }

   public final void Z() {
      boolean var1 = _j.c();
      if (this.K == _z.x) {
         String var2;
         label29: {
            _z.f();
            d9.G(this.C);
            var2 = "";
            if (this.C.A == 20) {
               var2 = cx.Bs;
               if (var1) {
                  break label29;
               }
            }

            if (this.C.A == 10) {
               var2 = cx.dd;
               if (var1) {
                  break label29;
               }
            }

            if (this.C.A == 40) {
               var2 = cx.dw;
               if (var1) {
                  break label29;
               }
            }

            if (this.C.A == 50) {
               var2 = cx.Ja;
            }
         }

         _z.k(a + this.C.S);
         _z.k(var2 + k9.W(this.C));
         _z.k(vo.x(this.C.P[0], this.C.P[1], true));
         _z.k(cx.I + k9.h(this.C));
         _z.k(cx.Jf[0] + d9.e.kW);
      }

   }

   static {
      char[] var10003 = ")o{".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 13;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 13;
         var10006 = var0;
      } else {
         var6 = 13;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 13;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 109;
               break;
            case 1:
               var22 = 38;
               break;
            case 2:
               var22 = 86;
               break;
            case 3:
               var22 = 43;
               break;
            case 4:
               var22 = 22;
               break;
            case 5:
               var22 = 60;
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
