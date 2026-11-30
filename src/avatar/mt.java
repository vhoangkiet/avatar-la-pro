package avatar;

public final class mt extends mq {
   public static ta X;
   public static ta x;
   public static byte z = 0;
   public static short c = -1;

   public mt() {
   }

   public mt(int var1, byte var2) {
      super(0, 0, var1, var2);
      ++z;
   }

   public final void q() {
      this.f(_6._J.e + 48 + (tn.W((_6._K - 2) * 6) << 2), _6._J.X + 24 + (tn.W(12) << 2));
   }

   public final void U() {
      super.u = new ta();
      if (!super.T) {
         super.u = new ta(_6._J.e + 12 + (tn.W(_6._K * 6) << 2), _6._J.X + 12 + (tn.W(18) << 2));
      } else {
         super.u = X;
      }
   }

   public final void z() {
      if (super.R && !super.T && c != -1) {
         super.T = true;
      }

   }

   public final void P() {
      super.P();
      if (super.T && tn.h(X.e - super.H) < 20 && tn.h(X.X - super.G) < 15) {
         super.T = false;
         super.R = false;
         _6.w();
         _6.y(c, super.Y);
      }

      super.f = 100 + 50 * (super.A - 50);
   }
}
