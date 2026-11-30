package avatar;

import javax.microedition.lcdui.Graphics;

public final class wh {
   private static wh z;
   private int I;
   private int H;
   private int X;
   private int t;
   private int r;
   private int S;
   private boolean q = false;
   private static final long a;

   public static wh C() {
      return z == null ? (z = new wh()) : z;
   }

   public final void N(int var1, int var2) {
      if (var1 < var2) {
         this.q = true;
      } else {
         this.q = false;
         this.H = var1;
         this.I = var2;
         this.X = var2 * var2 / var1;
         if (this.X <= 0) {
            this.X = 1;
         }

      }
   }

   public final void r(int var1, int var2) {
      this.r = var1;
      this.S = var2;
      if (!this.q && (tn.h(var2 - var1) > 5 || vo.G0.p != 0 || vo.G0.x)) {
         var2 = this.H * 100 / 100;
         var1 = var1 * 100 / var2;
         var2 = this.I * 100 / 100;
         this.t = var1 * var2;
      }

   }

   public final void o(Graphics var1, int var2) {
      if (!this.q && (tn.h(this.S - this.r) > 5 || vo.G0.p != 0 || vo.G0.x)) {
         var1.setColor((int)a);
         var1.setClip(var2 - 1, -1, 6, this.I + 2);
         var1.fillRect(var2, 0 + this.t / 100, 4, this.X);
      }

   }

   static {
      long var0 = 7329728639197901351L;
      long var10002 = -5147474934226005316L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
