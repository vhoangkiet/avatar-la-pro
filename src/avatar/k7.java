package avatar;

import javax.microedition.lcdui.Graphics;

public final class k7 {
   public String H;
   public short V;
   public short[] y;
   public byte[] P;
   public short i;
   public short v = -1;
   public final short[] K = new short[2];
   public short L;
   public short E;
   public short N;
   public String z;
   public boolean A = false;
   public byte m = 1;

   public final void r(Graphics var1, int var2, int var3, int var4, int var5) {
      if (this.A) {
         t1.o(var1, this.y[var2], var3, var4, var5);
      } else {
         kt var6 = t1.m[this.y[var2]];
         var1.drawRegion(t1.N[var6.V], var6.w * _9.j, var6.Z * _9.j, var6.p * _9.j, var6.U * _9.j, 0, var3, var4, var5);
      }
   }
}
