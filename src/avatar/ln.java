package avatar;

import javax.microedition.lcdui.Graphics;

final class ln extends li {
   private final e6 p;

   ln(String var1, hm var2, e6 var3) {
      super(var1, var2);
      this.p = var3;
   }

   public final void O(Graphics var1, int var2, int var3) {
      this.p.Q(var1, var2, var3);
   }
}
