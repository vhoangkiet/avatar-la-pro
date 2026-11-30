package avatar;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextField;
import vn.lapro.GameMidlet;

final class tg implements CommandListener {
   private final Command o;
   private final TextField F;

   tg(Command var1, TextField var2) {
      this.o = var1;
      this.F = var2;
   }

   public final void commandAction(Command var1, Displayable var2) {
      if (var1 == this.o) {
         if (this.F.getString().equals("")) {
            return;
         }

         sa.r().W((byte)2, this.F.getString());
      }

      vo.n.setFullScreenMode(true);
      Display.getDisplay(GameMidlet.a_midlet).setCurrent(vo.n);
   }
}
