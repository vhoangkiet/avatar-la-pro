package avatar;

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
            if (GameMidlet.a_m6.n == 1) {
               var2 = k9.J(this.d);
               if (var1) {
                  break label31;
               }
            }

            var2 = k9.J(this.o);
         }

         if (var2.n != -1) {
            label38: {
               if (GameMidlet.a_m6.n == 1) {
                  d9.d9_P();
                  d9.G(var2);
                  if (var1) {
                     break label38;
                  }
               }

               d9.d9_P();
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
         if (GameMidlet.a_m6.n == 1) {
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
      a = " Tim";
   }
}
