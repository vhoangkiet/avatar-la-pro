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
      char[] var10003 = "&\u0010\u0016H,\u0010\u0002fQ\u0017\t".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 42;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 42;
         var10006 = var0;
      } else {
         var6 = 42;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 42;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 35;
               break;
            case 1:
               var22 = 85;
               break;
            case 2:
               var22 = 82;
               break;
            case 3:
               var22 = 77;
               break;
            case 4:
               var22 = 106;
               break;
            case 5:
               var22 = 85;
               break;
            default:
               var22 = 79;
         }

         var10005[var10006] = (char)(var22 ^ var10004 ^ var22);
         ++var0;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10004 = var6;
         } else {
            if (var1 <= var0) {
               String var12 = new String(var10002);
               var1 = -1;
               a = var12;
               return;
            }

            var10005 = var10002;
            var10004 = var6;
            var10006 = var0;
         }
      }
   }
}
