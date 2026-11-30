package avatar;

import javax.microedition.lcdui.Graphics;

final class lv extends li {
   private final mh w;

   lv(String var1, hm var2, mh var3) {
      super(var1, var2);
      this.w = var3;
   }

   public final void O(Graphics var1, int var2, int var3) {
      k9.J(var1, this.w.t, var2, var3, 3);
   }
}
