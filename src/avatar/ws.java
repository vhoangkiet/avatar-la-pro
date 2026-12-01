package avatar;

import javax.microedition.lcdui.Graphics;

public final class ws extends wg {
   int G;
   private int S;
   private int F;
   private int K;
   private String M;

   public ws(String var1, int var2, int var3, int var4, int var5, String var6) {
      super(var1);
      this.S = var2;
      this.F = var3;
      this.K = var4 > 0 ? var4 : 1;
      this.M = var6 == null ? "" : var6;
      this.Z(var5);
   }

   private void Z(int var1) {
      if (var1 < this.S) {
         var1 = this.S;
      }

      if (var1 > this.F) {
         var1 = this.F;
      }

      if (this.G != var1) {
         this.G = var1;
         this.F();
      }

   }

   private void Q(int var1) {
      if ((var1 = this.G + var1 * this.K) < this.S) {
         var1 = this.F;
      }

      if (var1 > this.F) {
         var1 = this.S;
      }

      this.Z(var1);
   }

   public final boolean k() {
      this.Q(-1);
      return true;
   }

   public final boolean L() {
      this.Q(1);
      return true;
   }

   public final boolean U() {
      this.Q(1);
      return true;
   }

   public final boolean o() {
      this.Q(1);
      return true;
   }

   public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
      boolean var6;
      byte var7;
      int var8;
      label33: {
         var6 = _j.c();
         var7 = var5 ? _9.C : _9.U;
         var3 += (this.j() - var7) / 2;
         var8 = wg.S();
         if (var5) {
            vo.GA.R(var1, this.d, var2 + var8, var3, 0);
            if (var6) {
               break label33;
            }
         }

         vo.S.R(var1, this.d, var2 + var8, var3, 0);
      }

      String var9 = this.G + this.M;
      var2 = var2 + var4 - var8;
      var4 = vo.S.Q(var9) + 10;
      var8 = 25 * _9.j;
      if (var4 < var8) {
         var4 = var8;
      }

      label27: {
         var2 -= var4 >> 1;
         if (var5) {
            vo.GA.R(var1, var9, var2, var3, 2);
            if (var6) {
               break label27;
            }
         }

         vo.S.R(var1, var9, var2, var3, 2);
      }

      if (var5 && w1.j != null) {
         var3 = var3 + var7 / 2 - w1.j.R / 2;
         w1.j.L(1, var2 - (var4 >> 1), var3, 0, var1);
         w1.j.L(1, var2 + (var4 >> 1) - w1.j.G, var3, 2, var1);
      }

   }

   public final void w(t6 var1) {
      if (this.w != null) {
         var1.t(this.w, (long)this.G);
      }

   }

   public final void j(t6 var1) {
      if (this.w != null && var1.hasKey(this.w)) {
         this.Z(var1.O(this.w));
      }

   }
}
