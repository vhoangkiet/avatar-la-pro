package avatar;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _7 extends _4 {
   public String R;
   public byte e;
   private final int E;
   public int v;
   public int h;
   public int y;
   public int L;
   private static final String[] a;

   public _7() {
      this.E = _9.U * 11;
      super.X = _q.x().Q;
   }

   public final void y(Graphics var1) {
      mx var10000 = vo.GU;
      int var10002 = vo.N;
      this.getClass();
      var10002 = (var10002 - 200) / 2;
      int var10003 = (vo.m - this.E) / 2;
      this.getClass();
      var10000.M(var1, var10002, var10003, 200, this.E, w1.H[2], w1.H[3], 1);
      boolean var17 = _j.R();
      var10002 = vo.N;
      this.getClass();
      var1.translate((var10002 - 200) / 2, (vo.m - this.E) / 2);
      boolean var2 = var17;
      mr var18 = vo.S;
      String var28 = String.valueOf(_q.x().Iq);
      this.getClass();
      int var3;
      var18.R(var1, var28, 100, (var3 = 0 + _9.U) - _9.U / 2 - 2 * _9.j, 2);
      var18 = vo.S;
      String[] var7 = a;
      var28 = var7[3];
      this.getClass();
      int var8;
      var18.R(var1, var28, 100, var8 = var3 + _9.U / 2 + 2 * _9.j, 2);
      var18 = vo.GA;
      var28 = this.R;
      this.getClass();
      var18.R(var1, var28, 100, var3 = var8 + _9.U + 6 * _9.j, 2);
      var3 += _9.U << 1;
      int var4 = 0;
      int var21;

      while(true) {
         if (var4 < 6) {
            var21 = this.e;
            if (var2) {
               break;
            }

            qs var5;
            if (var21 == _q.x().P[var4].Y && (var5 = k9.I(_q.x().P[var4].j)).T != -1) {
               int var6 = var5.s / 5;
               Image var10001 = var5.g;
               var10003 = _q.r[0][0] * var6;
               short var10004 = var5.p;
               this.getClass();
               var1.drawRegion(var10001, 0, var10003, var10004, var6, 0, 100, var3 + _9.U / 2, 3);
            }

            ++var4;
            if (!var2) {
               continue;
            }
         }

         var21 = var3 + _9.U / 2;
         break;
      }

      var3 = var21;
      var7 = a;
      int var12;
      vo.S.R(var1, var7[2], 10, var12 = var3 + _9.U, 0);
      var18 = vo.p;
      var28 = "" + this.v;
      this.getClass();
      var18.R(var1, var28, 180, var12 + _9.U / 2 - _9.N / 2, 1);
      vo.S.R(var1, var7[4], 10, var3 = var12 + _9.U, 0);
      var18 = vo.p;
      var28 = "" + this.h;
      this.getClass();
      var18.R(var1, var28, 180, var3 + _9.U / 2 - _9.N / 2, 1);
      int var14;
      vo.S.R(var1, var7[0], 10, var14 = var3 + _9.U, 0);
      var18 = vo.p;
      var28 = "" + this.y;
      this.getClass();
      var18.R(var1, var28, 180, var14 + _9.U / 2 - _9.N / 2, 1);
      vo.S.R(var1, var7[1], 10, var3 = var14 + _9.U, 0);
      var18 = vo.p;
      var28 = "" + this.L;
      this.getClass();
      var18.R(var1, var28, 180, var3 + _9.U / 2 - _9.N / 2, 1);
      super.y(var1);
   }

   static {
      int var21 = 0;

      String[] var5 = new String[]{
         "Tiền thuế: ", // [0]
         "Tiền nhận được: ", // [1]
         "Tiền cược: ", // [2]
         "Thú đua chiến thắng", // [3]
         "Tiền ăn: " // [4]
      };
      a = var5;
   }
}
