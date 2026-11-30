package avatar;

import java.util.Vector;

final class e8 implements hm {
   private final String Z;
   private static final String[] a;

   e8(d9 var1, String var2) {
      this.Z = var2;
   }

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      li var10001 = null;
      String var10003;
      if (!ss.W) {
         String[] var2 = a;
         var10003 = var2[2];
      } else {
         String[] var3 = a;
         var10003 = var3[0];
      }

      var10001 = new li(var10003, new qg(this));
      var10000.addElement(var10001);
      String[] var4 = a;
      if (this.Z.equals(var4[3])) {
         var1.addElement(new li(var4[1], new tu(this)));
      }

      __.G().b(var1, 0);
   }

   static {
      String[] var5 = new String[]{
         "Tắt nhập số lượng", // [0]
         "Mua tất cả vé số", // [1]
         "Bật nhập số lượng", // [2]
         "Vé Số" // [3]
      };
      a = var5;
   }
}
