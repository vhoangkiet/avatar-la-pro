package avatar;

import java.util.Vector;

final class h9 implements hm {
   private final l8 B;
   private final wn F;
   private final int E;
   private final Vector M;
   private final Vector y;
   private final e i;
   private final int J;

   h9(l8 var1, wn var2, int var3, Vector var4, Vector var5, e var6, int var7) {
      this.B = var1;
      this.F = var2;
      this.E = var3;
      this.M = var4;
      this.y = var5;
      this.i = var6;
      this.J = var7;
   }

   public final void l() {
      sa.r().f(this.F.n, this.E);
      boolean var10000 = _j.R();
      this.M.removeElementAt(_z.x);
      boolean var1 = var10000;
      this.y.removeElement(this.i);
      if (this.J == 0) {
         int var2 = _z.aw;
         int var3 = _z.x;
         if (_k.D().Q) {
            _k.D();
            _k.b();
            if (!var1) {
               return;
            }
         }

         this.B.V.O();
         _z.aw = var2;
         _z.C().a();
         if (var3 >= _z.C().l[var2].size()) {
            var3 = 0;
         }

         _z.x = var3;
         _z.C().R_void();
         vo.G0.G(_z.x);
      } else {
         _o.d().b();
      }
   }
}
