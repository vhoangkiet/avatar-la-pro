package avatar;

import javax.microedition.lcdui.Graphics;

final class u8 extends li {
   private final int k;
   private static final String[] a;

   u8(String var1, int var2, int var3) {
      super(var1, 7, var2);
      this.k = var3;
   }

   public final void O(Graphics var1, int var2, int var3) {
      t1.F[this.k].r(var1, 7, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }

   public final void Z() {
      if (this.k == _z.x && _z.aI) {
         _z.f();
         StringBuffer var10000 = new StringBuffer();
         String[] var2 = a;
         _z.k(var10000.append(var2[0]).append(t1.F[this.k].V).toString());
         _z.k(t1.F[this.k].z + "(" + t1.F[this.k].i + cx.d4 + ")");
         _z.k(cx.d + vo.x(t1.F[this.k].K[0], t1.F[this.k].K[1], false));
         _z.k(cx.Jf[2] + var2[2] + t1.F[this.k].m);
         if (t1.F[this.k].A) {
            e6 var1 = _6.i(t1.F[this.k].N);
            _z.k(cx.BQ + var2[1] + var1.w);
         }

         _z.k(cx.BL + a[1] + vo.b(t1.F[this.k].E));
         _z.k(d9.J_str());
      }

   }

   static {
      String[] var5 = new String[]{
         "ID: ", // [0]
         ": ", // [1]
         ": " // [2]
      };
      a = var5;
   }
}
