package avatar;

import vn.lapro.GameMidlet;

public class h_ implements hm {
   private final wy R;

   h_(wy var1) {
      this.R = var1;
   }

   public final void l() {
      sr.S().v(d9.TM.Y, this.R.n, 1);
   }

   public h_() {
   }

   public static void I(String var0) {
      GameMidlet.a_m6.q(100, var0, (byte)1);
   }

   public static int[] v(int[] var0, int var1) {
      boolean var2 = _j.c();
      if (var0 == null) {
         return new int[0];
      } else {
         int var3 = 0;
         int var4 = 0;

         int var10000;
         while(true) {
            if (var4 < var0.length) {
               var10000 = var4;
               if (!var2) {
                  break;
               }

               if (var4 >= var1 && (var0[var4] == 2 || var0[var4] == 1)) {
                  ++var3;
               }

               ++var4;
               if (var2) {
                  continue;
               }
            }

            var10000 = var3;
            break;
         }

         int[] var7 = new int[var10000];
         var3 = 0;
         int var5 = 0;

         while(true) {
            if (var5 < var0.length) {
               var10000 = var5;
               if (!var2) {
                  break;
               }

               if (var5 >= var1 && var0[var5] == 2) {
                  var7[var3++] = var5;
               }

               ++var5;
               if (var2) {
                  continue;
               }
            }

            var10000 = 0;
            break;
         }

         var5 = var10000;

         while(var5 < var0.length) {
            if (var5 >= var1 && var0[var5] == 1) {
               var7[var3++] = var5;
            }

            ++var5;
            if (!var2) {
               break;
            }
         }

         return var7;
      }
   }
}
