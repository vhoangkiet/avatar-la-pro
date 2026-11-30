package avatar;

import java.util.Vector;

final class va implements hm {
   private final li R;

   va(li var1) {
      this.R = var1;
   }

   public final void l() {
      Vector var2;
      (var2 = new Vector()).addElement(this.R);
      boolean var10000 = _j.R();
      int var3 = 0;
      boolean var1 = var10000;

      while(true) {
         if (var3 < qu.V.length) {
            var2.addElement(new li(qu.V[var3], new vx(var3)));
            if (var1) {
               break;
            }

            ++var3;
            if (!var1) {
               continue;
            }
         }

         var2.addElement(new li(cx.d3, new m7()));
         __.G().b(var2, 0);
         break;
      }

   }
}
