import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _7 extends _4 {
   public String R;
   public byte e;
   private final int E;
   public int v;
   public int h;
   public int y;
   public int L;
   private static final String[] a;

   public _7() {
      this.E = _9.U * 11;
      super.X = _q.x().Q;
   }

   public final void y(Graphics var1) {
      mx var10000 = vo.GU;
      int var10002 = vo.N;
      this.getClass();
      var10002 = (var10002 - 200) / 2;
      int var10003 = (vo.m - this.E) / 2;
      this.getClass();
      var10000.M(var1, var10002, var10003, 200, this.E, w1.H[2], w1.H[3], 1);
      boolean var17 = _j.R();
      var10002 = vo.N;
      this.getClass();
      var1.translate((var10002 - 200) / 2, (vo.m - this.E) / 2);
      boolean var2 = var17;
      mr var18 = vo.S;
      String var28 = String.valueOf(_q.x().Iq);
      this.getClass();
      int var3;
      var18.R(var1, var28, 100, (var3 = 0 + _9.U) - _9.U / 2 - 2 * _9.j, 2);
      var18 = vo.S;
      String[] var7 = a;
      var28 = var7[3];
      this.getClass();
      int var8;
      var18.R(var1, var28, 100, var8 = var3 + _9.U / 2 + 2 * _9.j, 2);
      var18 = vo.GA;
      var28 = this.R;
      this.getClass();
      var18.R(var1, var28, 100, var3 = var8 + _9.U + 6 * _9.j, 2);
      var3 += _9.U << 1;
      int var4 = 0;

      while(true) {
         if (var4 < 6) {
            var21 = this.e;
            if (var2) {
               break;
            }

            qs var5;
            if (var21 == _q.x().P[var4].Y && (var5 = k9.I(_q.x().P[var4].j)).T != -1) {
               int var6 = var5.s / 5;
               Image var10001 = var5.g;
               var10003 = _q.r[0][0] * var6;
               short var10004 = var5.p;
               this.getClass();
               var1.drawRegion(var10001, 0, var10003, var10004, var6, 0, 100, var3 + _9.U / 2, 3);
            }

            ++var4;
            if (!var2) {
               continue;
            }
         }

         var21 = var3 + _9.U / 2;
         break;
      }

      var3 = var21;
      var7 = a;
      int var12;
      vo.S.R(var1, var7[2], 10, var12 = var3 + _9.U, 0);
      var18 = vo.p;
      var28 = "" + this.v;
      this.getClass();
      var18.R(var1, var28, 180, var12 + _9.U / 2 - _9.N / 2, 1);
      vo.S.R(var1, var7[4], 10, var3 = var12 + _9.U, 0);
      var18 = vo.p;
      var28 = "" + this.h;
      this.getClass();
      var18.R(var1, var28, 180, var3 + _9.U / 2 - _9.N / 2, 1);
      int var14;
      vo.S.R(var1, var7[0], 10, var14 = var3 + _9.U, 0);
      var18 = vo.p;
      var28 = "" + this.y;
      this.getClass();
      var18.R(var1, var28, 180, var14 + _9.U / 2 - _9.N / 2, 1);
      vo.S.R(var1, var7[1], 10, var3 = var14 + _9.U, 0);
      var18 = vo.p;
      var28 = "" + this.L;
      this.getClass();
      var18.R(var1, var28, 180, var3 + _9.U / 2 - _9.N / 2, 1);
      super.y(var1);
   }

   static {
      String[] var5 = new String[5];
      int var3 = 0;
      String var2 = "8Jụ\u0003^nq\u0019ẜ\u001eM\u00108Jụ\u0003^tqềM\u0004żǎỹzV\u0003\u000b8Jụ\u0003^yƩẏ@\u001eM";
      int var4 = "8Jụ\u0003^nq\u0019ẜ\u001eM\u00108Jụ\u0003^tqềM\u0004żǎỹzV\u0003\u000b8Jụ\u0003^yƩẏ@\u001eM".length();
      char var1 = 11;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 96;
         ++var8;
         String var10001 = var2.substring(var8, var8 + var1);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label50;
                  }

                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               }

               while(true) {
                  int var45 = var36[var10006];
                  switch (var6 % 7) {
                     case 0:
                        var45 = 12;
                        break;
                     case 1:
                        var45 = 67;
                        break;
                     case 2:
                        var45 = 68;
                        break;
                     case 3:
                        var45 = 13;
                        break;
                     case 4:
                        var45 = 30;
                        break;
                     case 5:
                        var45 = 122;
                        break;
                     default:
                        var45 = 121;
                  }

                  var36[var10006] = (char)(var45 ^ var10004 ^ var45);
                  ++var6;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var10004 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var10004 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var35 = new String(var20);
            switch (var10002) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label55;
                  }

                  var2 = "*YÌ_Ž}j^R^\u0016ồf+\nYẙ\u0011\u000b\t*Xỷ\u0011LċeD\u0011";
                  var4 = "*YÌ_Ž}j^R^\u0016ồf+\nYẙ\u0011\u000b\t*Xỷ\u0011LċeD\u0011".length();
                  var1 = 19;
                  var8 = -1;
            }

            var10000 = 114;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
