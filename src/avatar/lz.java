package avatar;

import javax.microedition.lcdui.Graphics;

final class lz extends li {
   lz(String var1, _9 var2) {
      super(var1, 2, var2);
   }

   public final void O(Graphics var1, int var2, int var3) {
      l var7;
      e6 var10 = _6.i((var7 = t1.C(_6.q)).T);
      t1.o(var1, var10.a, vo.G0.K / 2, _z.L / 2 - 30, 3);
      vo.GO.R(var1, var7.x, vo.G0.K / 2, _z.L / 2 - 30 + 5 + t1.m(var10.a).s / 2 + _9.N + 2, 2);
      String var8 = "";
      int var4 = _6._U / 3600;
      mr var5 = vo.a;
      if (var4 > 0) {
         var8 = var4 + ":";
      }

      int var6;
      if ((var6 = (_6._U - var4 * 3600) / 60) > 0 || var4 > 0) {
         var8 = var8 + var6 + ":";
      }

      var4 = _6._U - var4 * 3600 - var6 * 60;
      var8 = var8 + var4;
      if (_6._U == 0) {
         var8 = cx.JP;
         var5 = vo.GO;
      }

      var5.R(var1, var8, vo.G0.K / 2, _z.L / 2 - 30 + 5 + t1.m(var10.a).s / 2, 2);
   }
}
