package avatar;

import javax.microedition.lcdui.Graphics;

public final class wy extends wn {
   public byte l;
   public byte L;
   public short[] d;
   public byte[] t;
   public byte[] y;

   public final void s(Graphics var1, int var2, int var3, int var4, int var5) {
      if (super.n != -1) {
         if (super.n >= 2000) {
            qs var7;
            if ((var7 = k9.m(this.d[var2])).T != -1) {
               var1.drawRegion(var7.g, 0, 0, var7.p, var7.s, var5, var3 + this.t[var2] * _9.j - (var5 == 2 ? (this.t[var2] * _9.j << 1) + var7.p : 0), var4 + this.y[var2] * _9.j, 0);
               return;
            }

            return;
         }

         kt var6 = k9.E[this.d[var2]];
         k9.p(var1, var6.V, var6.w, var6.Z, var6.p, var6.U, var3 + this.t[var2] * _9.j - (var5 == 2 ? (this.t[var2] * _9.j << 1) + var6.p * _9.j : 0), var4 + this.y[var2] * _9.j, var5);
      }

   }
}
