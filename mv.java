import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class mv extends mf {
   private final Image N;
   private static final String[] a;

   public mv(int var1, int var2, int var3) {
      super(var1, var2, var3, 0);
      cs.F(a[1]);
      this.N = cs.r("" + var1);
      if (this.N != null) {
         this.N.getWidth();
      }

      cs.V();
   }

   public final void S() {
   }

   public final void V(Graphics var1) {
      label37: {
         boolean var2 = _j.R();
         if (this.N == null) {
            super.E = k9.I((short)super.u).p;
            k9.J(var1, super.u, super.H * mb.P, super.G * mb.P, 33);
            if (!var2) {
               break label37;
            }
         }

         var1.drawImage(this.N, super.H * mb.P, super.G * mb.P, 33);
      }

      if (super.u == 846) {
         vo.GO.R(var1, String.valueOf(d9.G), super.H * mb.P, super.G * mb.P - 30 * mb.P, 2);
      } else {
         if (super.u == 1029 && _6.q != 0) {
            e6 var3 = _6.i(t1.C(_6.q).T);
            String var4 = "";
            int var5;
            if ((var5 = _6._U / 3600) > 0) {
               var4 = var5 + ":";
            }

            int var6;
            if ((var6 = (_6._U - var5 * 3600) / 60) > 0 || var5 > 0) {
               var4 = var4 + var6 + ":";
            }

            var5 = _6._U - var5 * 3600 - var6 * 60;
            var4 = var4 + var5;
            if (_6._U == 0) {
               var4 = a[0];
            }

            _6._I = super.H - vo.p.Q(var4) / 2 / mb.P;
            _6._5 = super.G - k9.I((short)super.u).s / mb.P - 10;
            t1.o(var1, var3.a, super.H * mb.P - vo.p.Q(var4) / 2, super.G * mb.P - k9.I((short)super.u).s - 10 * mb.P, 3);
            vo.p.R(var1, var4, super.H * mb.P - vo.p.Q(var4) / 2 + 10 * mb.P, super.G * mb.P - k9.I((short)super.u).s - 10 * mb.P - _9.N / 2 + 2, 0);
         }

      }
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "&?\u001fbJ\u001f\u0012/>\u0016\ba8\u0011a\u000fE\u001b8";
      int var4 = "&?\u001fbJ\u001f\u0012/>\u0016\ba8\u0011a\u000fE\u001b8".length();
      char var1 = '\n';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 74;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 74;
               var10006 = var6;
            } else {
               var13 = 74;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 74;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 4;
                     break;
                  case 1:
                     var28 = 26;
                     break;
                  case 2:
                     var28 = 52;
                     break;
                  case 3:
                     var28 = 70;
                     break;
                  case 4:
                     var28 = 32;
                     break;
                  case 5:
                     var28 = 33;
                     break;
                  default:
                     var28 = 48;
               }

               var10005[var10006] = (char)(var28 ^ var10004 ^ var28);
               ++var6;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var10004 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var13;
                  var10006 = var6;
               }
            }
         }

         String var19 = new String(var10002);
         boolean var10 = true;
         var5[var3++] = var19;
         if ((var0 += var1) >= var4) {
            a = var5;
            return;
         }

         var1 = var2.charAt(var0);
      }
   }
}
