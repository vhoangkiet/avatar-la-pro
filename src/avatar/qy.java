package avatar;

import java.util.Hashtable;
import java.util.Vector;
import vn.lapro.GameMidlet;

final class qy implements hm {
   private int w;
   private final qb W;

   qy(qb var1, int var2) {
      this.W = var1;
      this.w = var2;
   }

   private static void G(int var0) {
      __.G().E = var0;
      __.G().B = false;
      __.G().g();
   }

   public final void l() {
      switch (this.w) {
         case 1:
            Vector var1;
            Vector var10000 = var1 = new Vector();
            String var10003 = qu.L[0];
            qb var10006 = this.W;
            var10006.getClass();
            var10000.addElement(new li(var10003, new qy(var10006, 4)));
            __.G().b(var1, 2);
            return;
         case 2:
            GameMidlet.a_m6.C = !GameMidlet.a_m6.C;
            this.w = 1;
            this.l();
            G(0);
            return;
         case 3:
         default:
            return;
         case 4:
            _1.G = null;
            _1.Z().G(new Hashtable(), qu.L[0], qu.L[1], (byte)-1);
            vo.E = _1.Z();
            return;
         case 5:
            _j.T = !_j.T;
            this.w = 1;
            this.l();
            G(1);
            return;
         case 6:
            return;
         case 7:
            _h.mh = !_h.mh;
      }
   }
}
