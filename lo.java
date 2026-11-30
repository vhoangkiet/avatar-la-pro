import javax.microedition.lcdui.Graphics;

final class lo extends li {
   private final l o;
   private final int w;
   private static final String[] a;

   lo(String var1, hm var2, l var3, int var4) {
      super(var1, var2);
      this.o = var3;
      this.w = var4;
   }

   public final void O(Graphics var1, int var2, int var3) {
      e6 var5 = _6.i(this.o.T);
      t1.o(var1, var5.a, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
      boolean var10000 = _j.R();
      var1.translate(0, uc.I);
      boolean var4 = var10000;
      var1.setClip(0, 0, _z.e * _z.aJ, _z.L);
      if (this.w == _z.x) {
         var2 = 0;

         while(var2 < this.o.z.length) {
            label45: {
               if (this.o.z[var2] < 50) {
                  var7 = _6.Z(this.o.z[var2]);
                  t1.q(this.o.z[var2]).r(var1, 7, _z.q / 2 - this.o.z.length * 30 * _9.j / 2 + var2 * 30 * _9.j + 15 * (_9.j - 1), (_z.aJ << 1) + 25 * _9.j + (_9.z - 5 << 2) + 10 * (_9.j - 1), 3);
                  if (!var4) {
                     break label45;
                  }
               }

               if (this.o.z[var2] < 100) {
                  var7 = _6.Z(this.o.z[var2]);
                  ul var8 = t1.L(this.o.z[var2]);
                  k9.J(var1, var8.O, _z.q / 2 - this.o.z.length * 30 * _9.j / 2 + var2 * 30 * _9.j + 15 * (_9.j - 1), (_z.aJ << 1) + 25 * _9.j + (_9.z - 5 << 2) + 10 * (_9.j - 1), 3);
                  if (!var4) {
                     break label45;
                  }
               }

               var7 = _6.x(this.o.z[var2]);
               var5 = _6.i(this.o.z[var2]);
               t1.o(var1, var5.a, _z.q / 2 - this.o.z.length * 30 * _9.j / 2 + var2 * 30 * _9.j + 15 * (_9.j - 1), (_z.aJ << 1) + 25 * _9.j + (_9.z - 5 << 2) + 10 * (_9.j - 1), 3);
            }

            mr var10 = vo.GO;
            if (var7 == null || var7.c < this.o.B[var2]) {
               var10 = vo.a;
            }

            var10.R(var1, String.valueOf(this.o.B[var2]), _z.q / 2 - this.o.z.length * 30 * _9.j / 2 + var2 * 30 * _9.j - 1 + 15 * (_9.j - 1), (_z.aJ << 1) + 25 * _9.j + (_9.z - 5 << 2) + 8 * _9.j + 10 * (_9.j - 1), 2);
            if (var2 != this.o.z.length - 1) {
               vo.GO.R(var1, "+", _z.q / 2 - this.o.z.length * 30 * _9.j / 2 + var2 * 30 * _9.j + 15 * _9.j + 15 * (_9.j - 1), (_z.aJ << 1) + 25 * _9.j + (_9.z - 5 << 2) + 10 * (_9.j - 1), 2);
            }

            ++var2;
            if (var4) {
               break;
            }
         }
      }

      var1.setClip(0, 0, _z.e * _z.aJ, _z.aY * _z.aJ - _z.a0);
      var1.translate(0, -uc.I);
   }

   public final void Z() {
      if (this.w == _z.x) {
         _z.f();
         StringBuffer var10000 = new StringBuffer();
         String[] var2 = a;
         _z.k(var10000.append(var2[1]).append(this.o.X).append(var2[0]).append(this.o.x).toString());
         _z.k(cx.JM + this.o.w + "p");
         e6 var1;
         if ((var1 = _6.i(this.o.T)).j > 0) {
            _z.k(cx.Jy + vo.b(var1.j) + cx.Jd);
         } else if (var1.o > 0) {
            _z.k(cx.Jy + vo.b(var1.o) + cx.Jd);
         }

         _z.k(cx.X);
      }

   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "\u001dUT\u0004t<N\u000e";
      int var4 = "\u001dUT\u0004t<N\u000e".length();
      char var1 = 3;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 76;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 76;
               var10006 = var6;
            } else {
               var13 = 76;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 76;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 113;
                     break;
                  case 1:
                     var28 = 52;
                     break;
                  case 2:
                     var28 = 56;
                     break;
                  case 3:
                     var28 = 98;
                     break;
                  case 4:
                     var28 = 109;
                     break;
                  case 5:
                     var28 = 121;
                     break;
                  default:
                     var28 = 34;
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
