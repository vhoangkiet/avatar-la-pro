package avatar;

import javax.microedition.lcdui.Graphics;

final class lp extends li {
   private final e m;
   private final int k;
   private final int a;
   private static final String[] b;
   private static final long c;

   lp(String var1, hm var2, e var3, int var4, int var5) {
      super(var1, var2);
      this.m = var3;
      this.k = var4;
      this.a = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      label11: {
         boolean var4 = _j.c();
         if (this.m.X >= 2000) {
            k9.J(this.m.X).K(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
            if (var4) {
               break label11;
            }
         }

         k9.J(this.m.X).A(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
      }

      w1.f(var2 + 3, var3 + _z.aJ - 3 * _9.j, _z.aJ - 5, 2 * _9.j, 1, var1);
      w1.f(var2 + 3, var3 + _z.aJ - 3 * _9.j, _z.aJ - 5 - this.m.I * (_z.aJ - 5) / 100, 2 * _9.j, (int)c, var1);
   }

   public final void Z() {
      boolean var1 = _j.R();
      if (_z.aI && this.k == _z.x) {
         wn var2;
         String var3;
         label33: {
            var2 = k9.J(this.m.X);
            _z.f();
            StringBuffer var10000 = new StringBuffer();
            String[] var4 = b;
            _z.k(var10000.append(var4[1]).append(this.m.X).toString());
            _z.k(cx.GD + (100 - this.m.I) + "%");
            var3 = "";
            if (var2.A == 20) {
               var3 = cx.Bs;
               if (!var1) {
                  break label33;
               }
            }

            if (var2.A == 10) {
               var3 = cx.dd;
            }
         }

         _z.k(var3 + k9.W(var2));
         if (this.m.U != null && !this.m.U.equals("")) {
            _z.k(this.m.U);
         }

         if (this.a == 0) {
            StringBuffer var7 = (new StringBuffer()).append(cx.Jf[2]);
            String[] var6 = b;
            _z.k(var7.append(var6[2]).append(k9.h(var2)).toString());
            return;
         }

         if (var2.Y != -2) {
            byte var5;
            if (var2.Y >= 0) {
               var5 = ((wy)k9.J(var2.Y)).l;
            } else {
               var5 = ((wy)var2).l;
            }

            _z.k(cx.Jf[2] + b[0] + var5);
         }
      }

   }

   static {
      int var12 = 0;

      String[] var7 = new String[]{
         ": ", // [0]
         "ID: ", // [1]
         ": " // [2]
      };
      b = var7;
      long var0 = 3500882629239360378L;
      long var16 = 6800404856836225911L ^ var0;
      var12 = true;
      c = var16;
   }
}
