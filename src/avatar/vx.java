package avatar;

import java.util.Vector;
import vn.lapro.GameMidlet;

public final class vx implements hm {
   private static final int[] B = new int[]{443, 447, 448};
   private int O;

   public vx(int var1) {
      this.O = var1;
   }

   public final void l() {
      boolean var1 = _j.R();
      switch (this.O) {
         case 0:
            this.j(2135);
            if (!var1) {
               break;
            }
         case 1:
            this.j(2136);
            if (!var1) {
               break;
            }
         case 2:
            int[] var2 = B;
            Vector var3 = GameMidlet.a_vec;
            int var4 = 0;

            label47:
            do {
               int var10000 = var4;

               label44:
               while(true) {
                  if (var10000 >= var3.size()) {
                     break label47;
                  }

                  e var5 = (e)var3.elementAt(var4);
                  if (var1) {
                     return;
                  }

                  int var6 = 0;

                  while(true) {
                     if (var6 >= var2.length) {
                        break label44;
                     }

                     var10000 = var5.X;
                     if (var1) {
                        break;
                     }

                     if (var10000 == var2[var6]) {
                        sa.r().f(var2[var6], 1);
                     }

                     ++var6;
                     if (var1) {
                        break label44;
                     }
                  }
               }

               ++var4;
            } while(!var1);

            if (!var1) {
               break;
            }
         default:
            this.j(2396);
      }

      _k.D().j(6, -1);
   }

   private void j(int var1) {
      Vector var2 = GameMidlet.a_vec;

      for(int var3 = 0; var3 < var2.size(); ++var3) {
         if (((e)var2.elementAt(var3)).X == var1) {
            sa.r().f(var1, 1);
            if (var1 == 2135) {
               if (_d.sE > 0) {
                  --_d.sE;
               } else if (_p.q > 0) {
                  --_p.q;
               }
            } else if (var1 == 2136 && _d.s4 > 0) {
               --_d.s4;
            }
         }
      }

   }
}
