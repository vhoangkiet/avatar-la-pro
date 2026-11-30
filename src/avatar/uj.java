package avatar;

import javax.microedition.lcdui.Graphics;

final class uj extends li {
   private final int W;

   uj(String var1, int var2, int var3) {
      super(var1, var2);
      this.W = var3;
   }

   public final void O(Graphics var1, int var2, int var3) {
      __.t.E(this.W / __.t.b, this.W % __.t.b, var2, var3, 3, var1);
   }
}
