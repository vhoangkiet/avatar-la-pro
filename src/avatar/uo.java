package avatar;

import javax.microedition.lcdui.Graphics;

final class uo extends li {
   private final cv h;

   uo(cv var1) {
      super((String)null, (hm)null);
      this.h = var1;
   }

   public final void O(Graphics var1, int var2, int var3) {
      var2 = _z.q / 2 + 7;
      int var4 = (var3 = (_z.L - _j.v - (_9.M << 1)) / 7) / 2 - d9.o.getHeight() / 2;
      d9.U(var1, cx.Y[0] + this.h.z, var2, var4, this.h.O);
      int var7;
      d9.U(var1, cx.Y[1], var2, var7 = var4 + var3, this.h.V);
      d9.U(var1, cx.Y[2], var2, var4 = var7 + var3, this.h.i);
      int var9;
      d9.U(var1, cx.Y[3], var2, var9 = var4 + var3, this.h.C);
      d9.U(var1, cx.Y[4], var2, var4 = var9 + var3, this.h.v);
      d9.U(var1, cx.Y[5], var2, var4 + var3, this.h.r);
   }
}
