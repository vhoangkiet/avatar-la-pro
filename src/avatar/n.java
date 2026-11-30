package avatar;

import java.util.Vector;

final class n implements hm {
   private final wn q;
   private final short v;
   final int I;
   final String D;
   final int p;
   final int O;
   private final d9 k;
   private static final String[] a;

   public n(d9 var1, wn var2, short var3, int var4, String var5, int var6, int var7) {
      this.k = var1;
      this.q = var2;
      this.v = var3;
      this.p = var4;
      this.D = var5;
      this.I = var6;
      this.O = var7;
   }

   public final void l() {
      if (this.p == 100) {
         vo.U(cx.JW, new qz(this.v));
      } else if (this.p == 26) {
         vo.p();
         d9.d9_P().N(this.v);
         _z.C().h();
      } else {
         wn var1 = this.q;
         if (this.q.n == -1) {
            var1 = k9.J(this.v);
         }

         if (this.I != -1 && this.p != 17 && this.p != 18) {
            String[] var2 = a;
            m6 var3;
            if (this.D.startsWith(var2[2]) && (var3 = m9.E(this.I)) != null && var3.S.equalsIgnoreCase(var2[4])) {
               Vector var4;
               (var4 = new Vector()).addElement(new li(var2[3], new t9(this)));
               var4.addElement(new li(var2[1], new we(this.I, this.p, this.O)));
               var4.addElement(new li(var2[0], new t3()));
               __.G().b(var4, 2);
            } else {
               vo.U(this.D, new ss(this.D, this.I, this.p, this.O));
            }
         } else {
            d9.D(var1);
         }
      }
   }

   static {
      String[] var5 = new String[]{
         "Cài đặt auto", // [0]
         "Nâng tự động", // [1]
         "Bạn có muốn ghép ", // [2]
         "Nhấp 1 cái thôi", // [3]
         "tho.kim.hoan" // [4]
      };
      a = var5;
   }
}
