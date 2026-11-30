package avatar;

import java.util.Vector;

public final class qh implements hm {
   private static final String[] a;

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      String[] var2 = a;
      var10000.addElement(new li(var2[2], new w7()));
      var1.addElement(new li(var2[3], new db()));
      var1.addElement(new li(var2[0], new tz(this)));
      var1.addElement(new li(var2[1], new l_()));
      __.G().b(var1, 0);
   }

   static {
      String[] var5 = new String[]{
         "Quick Npc", // [0]
         "Ghép ảnh rương đồ", // [1]
         "Đi bán đá", // [2]
         "Đi chăm farm" // [3]
      };
      a = var5;
   }
}
