package avatar;

import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import vn.lapro.GameMidlet;

final class q3 implements CommandListener {
   private final ChoiceGroup w;
   private static final long a;

   q3(_6 var1, ChoiceGroup var2) {
      this.w = var2;
   }

   public final void commandAction(Command var1, Displayable var2) {
      if (var1.getCommandType() == 4) {
         e7.w = this.w.isSelected(0);
         _d.s8 = this.w.isSelected(1);
         _d.sn = this.w.isSelected(2);
      }

      Display.getDisplay(GameMidlet.a_midlet).setCurrent(vo.n);
      _6.w().j(30, -1);
      __.G().E = (int)a;
      __.G().B = false;
      __.G().g();
   }

   static {
      long var0 = 5588421199693974288L;
      long var10002 = -5403722836143142124L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
