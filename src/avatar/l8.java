package avatar;

import java.util.Vector;

final class l8 implements hm {
   final d9 V;
   private final Vector Q;
   private final int r;
   private final int R;

   l8(d9 var1, Vector var2, int var3, int var4) {
      this.V = var1;
      this.Q = var2;
      this.r = var3;
      this.R = var4;
   }

   public final void l() {
      Vector var2 = new Vector();
      boolean var10000 = _j.R();
      int var3 = 0;
      boolean var1 = var10000;

      int var10001;
      Vector var8;
      while(true) {
         if (var3 < this.Q.size()) {
            var8 = this.Q;
            var10001 = var3;
            if (var1) {
               break;
            }

            e var4;
            wn var5;
            if ((var5 = k9.J((var4 = (e)var8.elementAt(var3)).X)) != null && var5.A != 30 && var5.A != 40) {
               var2.addElement(var4);
            }

            ++var3;
            if (!var1) {
               continue;
            }
         }

         if (_z.x >= var2.size()) {
            return;
         }

         var8 = var2;
         var10001 = _z.x;
         break;
      }

      e var6;
      wn var7;
      if (!k9.Y((var7 = k9.J((var6 = (e)var8.elementAt(var10001)).X)).A) || this.r == 1) {
         vo.U(cx.dl, new h9(this, var7, this.r, var2, this.Q, var6, this.R));
      }

   }
}
