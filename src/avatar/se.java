package avatar;

import java.util.Vector;

final class se implements hm {
   private static final String[] a;

   se(wp var1) {
   }

   public final void l() {
      Vector var1 = new Vector();
      if (d9.TM != null) {
         StringBuffer var10003 = new StringBuffer();
         String[] var2 = a;
         var1.addElement(new li(var10003.append(var2[0]).append(d9.TM.S).toString(), new vd(this)));
      }

      var1.addElement(new li(a[1], new u2(this)));
      __.G().b(var1, 1);
   }

   static {
      String[] var5 = new String[]{
         "Khóa ", // [0]
         "Nhập tên" // [1]
      };
      a = var5;
   }
}
