package avatar;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class mv extends mf {
   private final Image N;
   private static final String[] a;

   public mv(int var1, int var2, int var3) {
      super(var1, var2, var3, 0);
      cs.F(a[1]);
      this.N = cs.r("" + var1);
      if (this.N != null) {
         this.N.getWidth();
      }

      cs.V();
   }

   public final void S() {
   }

   public final void V(Graphics var1) {
      label37: {
         boolean var2 = _j.R();
         if (this.N == null) {
            super.E = k9.I((short)super.u).p;
            k9.J(var1, super.u, super.H * mb.P, super.G * mb.P, 33);
            if (!var2) {
               break label37;
            }
         }

         var1.drawImage(this.N, super.H * mb.P, super.G * mb.P, 33);
      }

      if (super.u == 846) {
         vo.GO.R(var1, String.valueOf(d9.G), super.H * mb.P, super.G * mb.P - 30 * mb.P, 2);
      } else {
         if (super.u == 1029 && _6.q != 0) {
            e6 var3 = _6.i(t1.C(_6.q).T);
            String var4 = "";
            int var5;
            if ((var5 = _6._U / 3600) > 0) {
               var4 = var5 + ":";
            }

            int var6;
            if ((var6 = (_6._U - var5 * 3600) / 60) > 0 || var5 > 0) {
               var4 = var4 + var6 + ":";
            }

            var5 = _6._U - var5 * 3600 - var6 * 60;
            var4 = var4 + var5;
            if (_6._U == 0) {
               var4 = a[0];
            }

            _6._I = super.H - vo.p.Q(var4) / 2 / mb.P;
            _6._5 = super.G - k9.I((short)super.u).s / mb.P - 10;
            t1.o(var1, var3.a, super.H * mb.P - vo.p.Q(var4) / 2, super.G * mb.P - k9.I((short)super.u).s - 10 * mb.P, 3);
            vo.p.R(var1, var4, super.H * mb.P - vo.p.Q(var4) / 2 + 10 * mb.P, super.G * mb.P - k9.I((short)super.u).s - 10 * mb.P - _9.N / 2 + 2, 0);
         }

      }
   }

   static {
      String[] var5 = new String[]{
         "hoan thanh", // [0]
         "/home.av" // [1]
      };
      a = var5;
   }
}
