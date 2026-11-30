import javax.microedition.lcdui.Graphics;

final class u8 extends li {
   private final int k;
   private static final String[] a;

   u8(String var1, int var2, int var3) {
      super(var1, 7, var2);
      this.k = var3;
   }

   public final void O(Graphics var1, int var2, int var3) {
      t1.F[this.k].r(var1, 7, var2 + _z.aJ / 2, var3 + _z.aJ / 2, 3);
   }

   public final void Z() {
      if (this.k == _z.x && _z.aI) {
         _z.f();
         StringBuffer var10000 = new StringBuffer();
         String[] var2 = a;
         _z.k(var10000.append(var2[0]).append(t1.F[this.k].V).toString());
         _z.k(t1.F[this.k].z + "(" + t1.F[this.k].i + cx.d4 + ")");
         _z.k(cx.d + vo.x(t1.F[this.k].K[0], t1.F[this.k].K[1], false));
         _z.k(cx.Jf[2] + var2[2] + t1.F[this.k].m);
         if (t1.F[this.k].A) {
            e6 var1 = _6.i(t1.F[this.k].N);
            _z.k(cx.BQ + var2[1] + var1.w);
         }

         _z.k(cx.BL + a[1] + vo.b(t1.F[this.k].E));
         _z.k(d9.J());
      }

   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "\u0014\u0006t\u000f\u0002gb\u0002gb";
      int var4 = "\u0014\u0006t\u000f\u0002gb\u0002gb".length();
      char var1 = 4;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 36;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 36;
               var10006 = var6;
            } else {
               var13 = 36;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 36;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 121;
                     break;
                  case 1:
                     var28 = 102;
                     break;
                  case 2:
                     var28 = 106;
                     break;
                  case 3:
                     var28 = 11;
                     break;
                  case 4:
                     var28 = 46;
                     break;
                  case 5:
                     var28 = 61;
                     break;
                  default:
                     var28 = 47;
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
