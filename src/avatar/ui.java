package avatar;

import javax.microedition.lcdui.Graphics;

final class ui extends li {
   private final y o;
   private final int d;

   ui(String var1, int var2, int var3) {
      super(var1, 13, var2);
      this.d = var3;
      this.o = (y)_6._2.elementAt(var3);
   }

   public final void O(Graphics var1, int var2, int var3) {
      _6.i(this.o.B).Q(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2);
   }

   public final void Z() {
      boolean var1 = _j.R();
      if (_z.aI && this.d == _z.x - _6.c_vec().size()) {
         int var3;
         label16: {
            _z.f();
            _z.k(_6.i(this.o.B).w);
            e6 var2 = _6.i(this.o.B);
            var3 = this.o.c;
            if (var2.Y == 4) {
               var3 -= _6._E[1].size();
               if (!var1) {
                  break label16;
               }
            }

            if (var2.Y == 1) {
               var3 -= _6._E[0].size();
            }
         }

         _z.k(cx.J + var3);
      }

   }
}
