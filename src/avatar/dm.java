package avatar;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class dm extends d1 {
   public Vector L;
   private static dm D;
   public int c = 0;
   public int d;
   public int p;
   public int k;
   public int S;
   public String A = "";

   public static dm m() {
      if (D == null) {
         D = new dm();
      }

      return D;
   }

   public final void d(int var1) {
      switch (var1) {
         case 0:
            vo.p();
            D = null;
         default:
      }
   }

   public dm() {
      super.g = new li(cx.Jr, 0);
   }

   public final void i() {
   }

   public final void x() {
      if (this.L != null && this.L.size() > 0) {
         vo.Gs = this;
      }

   }

   public final void y(Graphics var1) {
      vo.GU.b(var1, this.p, this.c, this.k, this.d, 0);
      boolean var10000 = _j.c();
      int var3 = this.c + w1.o + (5 + _9.M - _9.U / 2);
      boolean var2 = var10000;
      int var4 = 0;

      while(true) {
         if (var4 < this.L.size()) {
            var6 = this;
            if (!var2) {
               break;
            }

            label19: {
               String var5;
               if ((var5 = (String)this.L.elementAt(var4)).substring(0, 1).equals("0")) {
                  vo.p.R(var1, var5.substring(1), this.p + this.k / 2, var3 + 3 + _9.U / 2 - _9.N / 2, 2);
                  if (var2) {
                     break label19;
                  }
               }

               vo.S.R(var1, var5, this.p + 15, var3 + 3, 0);
            }

            var3 += _9.U;
            ++var4;
            if (var2) {
               continue;
            }
         }

         var6 = this;
         break;
      }

      var6.y(var1);
   }
}
