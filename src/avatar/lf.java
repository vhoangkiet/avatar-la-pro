package avatar;

import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

final class lf extends li {
   private final m6 V;
   private final mi Q;
   private final mh Z;
   private static final String[] a;

   lf(m6 var1, mi var2, mh var3) {
      super((String)null, (hm)null);
      this.V = var1;
      this.Q = var2;
      this.Z = var3;
   }

   public final void O(Graphics var1, int var2, int var3) {
      this.V.B(var1, _z.q / 2, 37 * _9.j, true);
      if (this.Q != null) {
         this.Q.N(var1, _z.q / 2 + 15 * _9.j, 37 * _9.j, this.V.R);
      }

      label50: {
         int var8 = 40 * _9.j;
         var3 = 15 * _9.j;
         vo.GO.R(var1, cx.BU + this.V.S, 0, var8, 0);
         mr var10000 = vo.GO;
         StringBuffer var10002 = new StringBuffer();
         String[] var7 = a;
         var10000.R(var1, var10002.append(var7[2]).append(this.V.Y).toString(), 0, var2 = var8 + var3, 0);
         mr var4;
         StringBuffer var5;
         String var16;
         if (this.V.Y == GameMidlet.a_m6.Y) {
            if (GameMidlet.a_cv.z <= 0 && GameMidlet.a_cv.O <= 0) {
               break label50;
            }

            var4 = vo.GO;
            StringBuffer var15 = (new StringBuffer(String.valueOf(cx.Jf[0]))).append(GameMidlet.a_cv.z);
            var7 = a;
            var5 = var15.append(var7[1]).append(GameMidlet.a_cv.O);
            var16 = "%";
         } else {
            if (this.V.kW <= 0 && this.V.Q <= 0) {
               break label50;
            }

            var4 = vo.GO;
            StringBuffer var17 = (new StringBuffer(String.valueOf(cx.Jf[0]))).append(this.V.kW);
            var7 = a;
            var5 = var17.append(var7[0]);
            var16 = this.V.Q > 0 ? this.V.Q + "%" : "";
         }

         String var6 = var16;
         var4.R(var1, var5.append(var6).toString(), 0, var2 += var3, 0);
      }

      if (this.V.k3 > 0 || this.V.o > 0) {
         vo.GO.R(var1, cx.Jf[1] + this.V.k3 + a[0] + (this.V.o > 0 ? this.V.o + "%" : ""), 0, var2 += var3, 0);
      }

      int var11 = 0;
      if (this.Z.N > 125 * _9.j) {
         this.Z.R(100 * _9.j);
         if (this.Z.t >= 0) {
            var11 = this.Z.t;
         }
      }

      int var12;
      vo.GO.R(var1, this.Z.i, 0 - var11, var12 = var2 + var3, 0);
      if (d9.x) {
         vo.GO.R(var1, cx.J2 + this.V.kQ[3] + cx.J(), 0, var12 + var3, 0);
      }

   }

   static {
      String[] var5 = new String[]{
         " + ", // [0]
         " + ", // [1]
         "ID: " // [2]
      };
      a = var5;
   }
}
