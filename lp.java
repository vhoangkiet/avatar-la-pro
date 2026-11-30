import javax.microedition.lcdui.Graphics;

final class lp extends li {
   private final e m;
   private final int k;
   private final int a;
   private static final String[] b;
   private static final long c;

   lp(String var1, hm var2, e var3, int var4, int var5) {
      super(var1, var2);
      this.m = var3;
      this.k = var4;
      this.a = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      label11: {
         boolean var4 = _j.c();
         if (this.m.X >= 2000) {
            k9.J(this.m.X).K(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
            if (var4) {
               break label11;
            }
         }

         k9.J(this.m.X).A(var1, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
      }

      w1.f(var2 + 3, var3 + _z.aJ - 3 * _9.j, _z.aJ - 5, 2 * _9.j, 1, var1);
      w1.f(var2 + 3, var3 + _z.aJ - 3 * _9.j, _z.aJ - 5 - this.m.I * (_z.aJ - 5) / 100, 2 * _9.j, (int)c, var1);
   }

   public final void Z() {
      boolean var1 = _j.R();
      if (_z.aI && this.k == _z.x) {
         wn var2;
         String var3;
         label33: {
            var2 = k9.J(this.m.X);
            _z.f();
            StringBuffer var10000 = new StringBuffer();
            String[] var4 = b;
            _z.k(var10000.append(var4[1]).append(this.m.X).toString());
            _z.k(cx.GD + (100 - this.m.I) + "%");
            var3 = "";
            if (var2.A == 20) {
               var3 = cx.Bs;
               if (!var1) {
                  break label33;
               }
            }

            if (var2.A == 10) {
               var3 = cx.dd;
            }
         }

         _z.k(var3 + k9.W(var2));
         if (this.m.U != null && !this.m.U.equals("")) {
            _z.k(this.m.U);
         }

         if (this.a == 0) {
            StringBuffer var7 = (new StringBuffer()).append(cx.Jf[2]);
            String[] var6 = b;
            _z.k(var7.append(var6[2]).append(k9.h(var2)).toString());
            return;
         }

         if (var2.Y != -2) {
            byte var5;
            if (var2.Y >= 0) {
               var5 = ((wy)k9.J(var2.Y)).l;
            } else {
               var5 = ((wy)var2).l;
            }

            _z.k(cx.Jf[2] + b[0] + var5);
         }
      }

   }

   static {
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "q\u0010\u0004\u0002tUM\u0002q\u0010";
      int var6 = "q\u0010\u0004\u0002tUM\u0002q\u0010".length();
      char var3 = 2;
      int var2 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var2;
            char[] var10003 = var4.substring(var2, var2 + var3).toCharArray();
            int var10004 = var10003.length;
            int var8 = 0;
            byte var17 = 21;
            var10002 = var10003;
            int var10 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 21;
               var10006 = var8;
            } else {
               var17 = 21;
               var10 = var10004;
               if (var10004 <= var8) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 21;
               var10006 = var8;
            }

            while(true) {
               int var32 = var10005[var10006];
               switch (var8 % 7) {
                  case 0:
                     var32 = 94;
                     break;
                  case 1:
                     var32 = 37;
                     break;
                  case 2:
                     var32 = 122;
                     break;
                  case 3:
                     var32 = 120;
                     break;
                  case 4:
                     var32 = 74;
                     break;
                  case 5:
                     var32 = 44;
                     break;
                  default:
                     var32 = 51;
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
            b = var7;
            long var0 = 3500882629239360378L;
            long var16 = 6800404856836225911L ^ var0;
            var12 = true;
            c = var16;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }
}
