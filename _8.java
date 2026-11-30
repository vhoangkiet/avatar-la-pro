import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _8 extends _j {
   public static _8 W;
   public int m = 0;
   public static Image c;
   private static final String a;

   public static _8 k() {
      return W == null ? (W = new _8()) : W;
   }

   public final void P() {
      vo.d.removeAllElements();
      vo.n.f();
      _l.l = true;

      try {
         c = Image.createImage(cx.s() + a);
      } catch (IOException var2) {
         var2.printStackTrace();
      }

      super.P();
   }

   public final void i() {
      label13: {
         boolean var1 = _j.c();
         if (this.m > 21) {
            m9.T = GameMidlet.a.H;
            m9.m = GameMidlet.a.G;
            _l.X().P();
            if (var1) {
               break label13;
            }
         }

         if (this.m == 0) {
            vo.GU.F();
         }
      }

      ++this.m;
   }

   public final void y(Graphics var1) {
      vo.GU.y(var1);
      if (this.m > 1) {
         var1.drawImage(c, vo.f, vo.T / 2, 3);
      }

      vo.M(var1);
   }

   static {
      a = "/on/logo.on";
                     return;
   }
}
