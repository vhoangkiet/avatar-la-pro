package avatar;

final class v9 implements hm {
   private final kj C;
   private final byte N;

   v9(kj var1, byte var2) {
      this.C = var1;
      this.N = var2;
   }

   public final void l() {
      label11: {
         boolean var1 = _j.R();
         int var2;
         if ((var2 = kj.f.Q("" + this.N)) == -1) {
            sa.r().x(this.N);
            if (!var1) {
               break label11;
            }
         }

         kj.f.e((byte[])kj.P(this.C).elementAt(var2));
      }

      this.C.q = 1;
   }
}
