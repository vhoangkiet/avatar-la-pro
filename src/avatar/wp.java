package avatar;

import java.util.Vector;

final class wp implements hm {
   private static final String[] a;

   wp(d9 var1) {
   }

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      String[] var2 = a;
      var10000.addElement(new li(var2[4], new vt(this)));
      var1.addElement(new li(var2[0], new wf(this)));
      var1.addElement(new li(var2[5], new dz(this)));
      var1.addElement(new li(var2[3], new se(this)));
      var1.addElement(new li(var2[6], new ce(this)));
      var1.addElement(new li(var2[2], new dd(this)));
      var1.addElement(new li(var2[1], new c8(this)));
      __.G().b(var1, 0);
   }

   static {
      String[] var5 = new String[]{
         "Khóa 120p", // [0]
         "Point full map", // [1]
         "Chơi đồ", // [2]
         "Khóa 600p", // [3]
         "Khóa 30p", // [4]
         "Khóa 5p", // [5]
         "Khóa 60p" // [6]
      };
      a = var5;
   }
}
