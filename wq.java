import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.TextField;
import vn.lapro.GameMidlet;

public final class wq extends wg implements CommandListener {
   q5 P;
   private boolean G;
   boolean S;
   private Form H;
   private TextField J;
   private int X = -1;
   private final Command T;
   private final Command u;
   private static final String[] a;
   private static final long b;

   public wq(String var1, String var2, boolean var3) {
      super(var1);
      String[] var4 = a;
      this.T = new Command(var4[0], 4, 0);
      this.u = new Command(var4[1], 3, 1);
      this.G = var3;
      this.P = new q5();
      if (var3) {
         this.P.c(2);
      }

      if (var2 != null) {
         this.P.M(var2);
      }

   }

   private void c(String var1) {
      this.P.M(var1);
   }

   public final int j() {
      return _9.U + 2 + this.P.A + 2;
   }

   public final boolean k() {
      return false;
   }

   public final boolean L() {
      return false;
   }

   public final void q() {
      this.H = new Form(this.d);
      int var1 = this.G ? (int)b : (this.S ? 2 : 0);
      this.J = new TextField((String)null, this.P.L(), 1024, var1);
      this.H.append(this.J);
      this.H.addCommand(this.T);
      this.H.addCommand(this.u);
      this.H.setCommandListener(this);
      Display.getDisplay(GameMidlet.a).setCurrent(this.H);
   }

   public final void commandAction(Command var1, Displayable var2) {
      if (var1 == this.T && this.J != null) {
         this.c(this.J.getString());
      }

      this.H = null;
      this.J = null;
      Display.getDisplay(GameMidlet.a).setCurrent(vo.n);
   }

   public final void t(Graphics var1, int var2, int var3, int var4, boolean var5) {
      int var7;
      label15: {
         boolean var6 = _j.c();
         var7 = wg.S();
         if (var5) {
            vo.GA.R(var1, this.d, var2 + var7, var3 + 1, 0);
            if (var6) {
               break label15;
            }
         }

         vo.S.R(var1, this.d, var2 + var7, var3 + 1, 0);
      }

      this.P.R = var2 + var7;
      this.P.t = var3 + _9.U + 3;
      this.P.D = var4 - (var7 << 1);
      if (this.P.D != this.X) {
         this.X = this.P.D;
         this.P.M(this.P.L());
      }

      this.P.f(var1);
   }

   public final void w(t6 var1) {
      if (this.w != null) {
         var1.g(this.w, this.P.L());
      }

   }

   public final void j(t6 var1) {
      if (this.w != null && var1.V(this.w)) {
         this.c(var1.Q(this.w));
      }

   }

   static {
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "lƘ\u0005\u0003hỏ\t";
      int var6 = "lƘ\u0005\u0003hỏ\t".length();
      char var3 = 3;
      int var2 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var2;
            char[] var10003 = var4.substring(var2, var2 + var3).toCharArray();
            int var10004 = var10003.length;
            int var8 = 0;
            byte var17 = 111;
            var10002 = var10003;
            int var10 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 111;
               var10006 = var8;
            } else {
               var17 = 111;
               var10 = var10004;
               if (var10004 <= var8) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 111;
               var10006 = var8;
            }

            while(true) {
               int var32 = var10005[var10006];
               switch (var8 % 7) {
                  case 0:
                     var32 = 79;
                     break;
                  case 1:
                     var32 = 71;
                     break;
                  case 2:
                     var32 = 31;
                     break;
                  case 3:
                     var32 = 57;
                     break;
                  case 4:
                     var32 = 46;
                     break;
                  case 5:
                     var32 = 62;
                     break;
                  default:
                     var32 = 105;
               }

               var10005[var10006] = (char)(var32 ^ var10004 ^ var32);
               ++var8;
               if (var17 == 0) {
                  var10006 = var17;
                  var10005 = var10002;
                  var10004 = var17;
               } else {
                  if (var10 <= var8) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var17;
                  var10006 = var8;
               }
            }
         }

         String var23 = new String(var10002);
         boolean var12 = true;
         var7[var5++] = var23;
         if ((var2 += var3) >= var6) {
            a = var7;
            long var0 = 4280883021921054537L;
            long var16 = -668574149675061431L ^ var0;
            var12 = true;
            b = var16;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }
}
