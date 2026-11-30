import java.util.Vector;

final class ev implements hm {
   final _c R;
   private final String x;
   private final String[] J;
   private final int P;
   private final byte K;
   private final byte[] j;
   private static final String b;

   ev(_c var1, String var2, String[] var3, int var4, byte var5, byte[] var6) {
      this.R = var1;
      this.x = var2;
      this.J = var3;
      this.P = var4;
      this.K = var5;
      this.j = var6;
   }

   public final void l() {
      boolean var1 = _j.R();
      Vector var2 = new Vector();
      if (!_c.G(this.R) && this.x.equals(b)) {
         var2.addElement(new li(cx.Bn, 50));
      }

      int var3 = 0;

      while(true) {
         if (var3 < this.J.length) {
            var2.addElement(new li(this.J[var3], new kg(this, this.P, this.K, this.j, var3)));
            if (var1) {
               break;
            }

            ++var3;
            if (!var1) {
               continue;
            }
         }

         __.G().b(var2, 0);
         break;
      }

   }

   static {
      b = "friendlist";
                     return;
   }
}
