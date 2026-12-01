package avatar;

import javax.microedition.lcdui.Graphics;

public final class w8 extends wg {
   private String[] u;
   int i;

   public w8(String var1, String[] var2, int var3) {
      super(var1);
      this.u = var2;
      this.w(var3);
   }

   private void w(int var1) {
      int var2;
      if ((var2 = this.u.length) > 0) {
         if (var1 < 0) {
            var1 = 0;
         }

         if (var1 >= var2) {
            var1 = var2 - 1;
         }

         if (this.i != var1) {
            this.i = var1;
            this.F();
         }

      }
   }

   private void h(int var1) {
      int var2;
      if ((var2 = this.u.length) > 0) {
         this.w((this.i + var1 + var2) % var2);
      }
   }

   public final boolean k() {
      this.h(-1);
      return true;
   }

   public final boolean L() {
      this.h(1);
      return true;
   }

   public final boolean U() {
      this.h(1);
      return true;
   }

   public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
      boolean var6;
      byte var7;
      int var8;
      label46: {
         var6 = _j.c();
         var7 = var5 ? _9.C : _9.U;
         var3 += (this.j() - var7) / 2;
         var8 = wg.S();
         if (var5) {
            vo.GA.R(var1, this.d, var2 + var8, var3, 0);
            if (var6) {
               break label46;
            }
         }

         vo.S.R(var1, this.d, var2 + var8, var3, 0);
      }

      if (this.u.length > 0) {
         String var9 = this.u[this.i];
         var2 = var2 + var4 - var8;
         var8 = w1.j != null ? w1.j.G : 0;
         int var10;
         if ((var10 = 6 * _9.j) < 4) {
            var10 = 4;
         }

         var4 = vo.S.Q(var9) + (var8 + var10 << 1);
         var8 = 25 * _9.j;
         if (var4 < var8) {
            var4 = var8;
         }

         label35: {
            var2 -= var4 >> 1;
            if (var5) {
               vo.GA.R(var1, var9, var2, var3, 2);
               if (var6) {
                  break label35;
               }
            }

            vo.S.R(var1, var9, var2, var3, 2);
         }

         if (var5 && w1.j != null) {
            var3 = var3 + var7 / 2 - w1.j.R / 2;
            w1.j.L(1, var2 - (var4 >> 1), var3 + 3, 0, var1);
            w1.j.L(1, var2 + (var4 >> 1) - w1.j.G, var3 + 3, 2, var1);
         }

      }
   }

   public final void w(t6 var1) {
      if (this.w != null) {
         var1.t(this.w, (long)this.i);
      }

   }

   public final void j(t6 var1) {
      if (this.w != null && var1.hasKey(this.w)) {
         this.w(var1.O(this.w));
      }

   }
}
