package avatar;

import java.util.Vector;

final class k_ implements hm {
   private static final String[] a;

   k_(_w var1) {
   }

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      StringBuffer var10003 = (new StringBuffer()).append(qu.v(!r.V));
      String[] var2 = a;
      var10000.addElement(new li(var10003.append(var2[2]).toString(), new m_(this)));
      var1.addElement(new li(var2[1], new cz(this)));
      var1.addElement(new li(var2[0], new qp()));
      __.G().b(var1, 0);
   }

   static {
      String[] var5 = new String[]{
         "Cài đặt", // [0]
         "Dịch vụ", // [1]
         " Auto" // [2]
      };
      a = var5;
   }
}
