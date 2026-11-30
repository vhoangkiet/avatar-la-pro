package avatar;

public final class mk extends ms {
   public static int X = 0;
   public static ta s;

   public mk(int var1, byte var2) {
      super(var1, var2);
      super.g = 0;
      super.v = 0;
      ++X;
   }

   public final void q() {
      super.u = new ta();
      if (super.g == super.Y) {
         super.H = super.V = super.u.e = (_6._K + 3) * 24 + l();
         super.G = super.h = super.u.X = 72 + (tn.W(24) << 2);
      } else {
         this.U();
         if (!m9.R(super.H, super.G)) {
            super.u = new ta((_6._K + 3) * 24 + l(), 72 + (tn.W(24) << 2));
         }

         super.H = super.V = super.u.e;
         super.G = super.h = super.u.X;
      }
   }

   private static int l() {
      return tn.W((m9.h - _6.l - _6._K - 5) * 6) << 2;
   }

   public final void i(ta var1) {
      super.u = new ta(var1.e - 48 + l(), var1.X - 48 + (tn.W(24) << 2));
   }

   public final void t() {
      super.t();
   }
}
