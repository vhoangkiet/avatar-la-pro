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
      a = "ID ";
                     return;
   }
}
