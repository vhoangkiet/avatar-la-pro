package avatar;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class ea {
   public byte[] N;
   public kt[] t;
   public Image b;
   public hr[] u;
   public short R;

   public final void G(Graphics var1, int var2, int var3, int var4) {
      hr var9 = this.u[this.N[var4]];
      int var10000 = _j.c();
      int var6 = 0;
      boolean var5 = (boolean)var10000;

      do {
         var10000 = var6;

         kt var10;
         label32:
         while(true) {
            if (var10000 >= var9.W.length) {
               return;
            }

            byte var7 = var9.Q[var6];
            int var8 = 0;

            while(var8 < this.t.length) {
               var10000 = this.t[var8].n;
               if (!var5) {
                  continue label32;
               }

               if (var10000 == var7) {
                  var10 = this.t[var8];
                  break label32;
               }

               ++var8;
               if (!var5) {
                  break;
               }
            }

            var10 = null;
            break;
         }

         var1.drawRegion(this.b, var10.w * _9.j, var10.Z * _9.j, var10.p * _9.j, var10.U * _9.j, 0, var2 * _9.j + var9.W[var6] * _9.j, var3 * _9.j + var9.t[var6] * _9.j, 0);
         ++var6;
      } while(var5);

   }
}
