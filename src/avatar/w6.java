package avatar;

import javax.microedition.lcdui.Graphics;

public final class w6 extends wn {
   public short K;

   public final void A(Graphics var1, int var2, int var3, int var4) {
      wy var5 = (wy)k9.J(super.Y);
      if (super.S == var5.d[0]) {
         kt var9;
         int var6 = (var9 = k9.E[var5.d[0]]).w * _9.j;
         int var7 = var9.Z * _9.j;
         int var8 = var9.p * _9.j;
         int var10 = var9.U * _9.j;
         var1.drawRegion(k9.j(this.K).Z, var6, var7, var8, var10, 0, var2, var3, var4);
      } else {
         var5.K(var1, var2, var3, var4);
      }
   }

   public final void s(Graphics var1, int var2, int var3, int var4, int var5) {
      wy var6 = (wy)k9.J(super.Y);
      kt var7 = k9.E[var6.d[var2]];
      k9.p(var1, this.K, var7.w, var7.Z, var7.p, var7.U, var3 + var6.t[var2] * _9.j - (var5 == 2 ? (var6.t[var2] * _9.j << 1) + var7.p * _9.j : 0), var4 + var6.y[var2] * _9.j, var5);
   }
}
