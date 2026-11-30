package avatar;

final class wr implements hm {
   private final l t;

   wr(l var1) {
      this.t = var1;
   }

   public final void l() {
      boolean var1 = _j.c();
      int var2 = 0;

      while(true) {
         if (var2 < this.t.z.length) {
            String var3 = "";
            if (!var1) {
               break;
            }

            y var4;
            label41: {
               if (this.t.z[var2] < 100) {
                  var4 = _6.Z(this.t.z[var2]);
                  if (this.t.z[var2] < 50) {
                     var3 = t1.q(this.t.z[var2]).H;
                     if (var1) {
                        break label41;
                     }
                  }

                  if (t1.L(this.t.z[var2]).Q == 1) {
                     var3 = cx.d8 + " " + t1.L(this.t.z[var2]).V;
                     if (var1) {
                        break label41;
                     }
                  }

                  if (t1.L(this.t.z[var2]).Q != 2) {
                     break label41;
                  }

                  var3 = cx.o + " " + t1.L(this.t.z[var2]).V;
                  if (var1) {
                     break label41;
                  }
               }

               var4 = _6.x(this.t.z[var2]);
               var3 = _6.i(this.t.z[var2]).w;
            }

            if (var4 == null || var4.c < this.t.B[var2]) {
               vo.I(cx.JY + var3);
               return;
            }

            ++var2;
            if (var1) {
               continue;
            }
         }

         ep.u().G(this.t.X);
         _z.C().h();
         break;
      }

   }
}
