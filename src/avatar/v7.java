package avatar;

final class v7 implements hm {
   private final int r;
   private final int D;
   private final e f;

   v7(int var1, int var2, e var3) {
      this.r = var1;
      this.D = var2;
      this.f = var3;
   }

   public final void l() {
      label19: {
         boolean var1 = _j.c();
         if (this.r == 2) {
            sa.r().c(1, this.D, this.f.X);
            if (var1) {
               break label19;
            }
         }

         if (this.r == 3) {
            sa.r().c(0, this.D, this.f.X);
            if (var1) {
               break label19;
            }
         }

         sa.r().U(this.f.X, (byte)this.r);
      }

      vo.e();
   }
}
