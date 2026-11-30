package avatar;

import javax.microedition.lcdui.Graphics;

final class uw extends li {
   private final m6 b;
   private final byte t;
   private final byte N;
   private final int u;
   private final short F;
   private static final String[] a;

   uw(m6 var1, byte var2, byte var3, int var4, short var5) {
      super((String)null, 0);
      this.b = var1;
      this.t = var2;
      this.N = var3;
      this.u = var4;
      this.F = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      vo.U(var1);
      var2 = w1.o + (_9.M << 1) + 10 * _9.j + 30 * (_9.j - 1) + _z.aH;
      var3 = _9.U;
      this.b.B(var1, vo.N / 2, var2, false);
      vo.S.R(var1, cx.BU + this.b.S, vo.N / 2, var2 + var3, 2);
      mr var10000 = vo.S;
      StringBuffer var10002 = (new StringBuffer()).append(cx.Jf[3]).append(this.t);
      String[] var4 = a;
      var10000.R(var1, var10002.append(var4[2]).append(this.N).append(var4[0]).toString(), vo.N / 2, var2 + (var3 << 1), 2);
      vo.S.R(var1, cx.dT + this.u, vo.N / 2, var2 + var3 * 3, 2);
      vo.S.R(var1, cx.N + var4[1], vo.N / 2, var2 + (var3 << 2), 2);
      if (this.F != -1) {
         ((w0)k9.J(this.F)).K(var1, vo.N / 2, var2 + var3 * 6, 3);
      }

   }

   static {
      String[] var5 = new String[]{
         "%)", // [0]
         ": ", // [1]
         " (" // [2]
      };
      a = var5;
   }
}
