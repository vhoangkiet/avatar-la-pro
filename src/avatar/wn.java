package avatar;

import javax.microedition.lcdui.Graphics;

public abstract class wn {
   public short Y;
   public short n;
   public short S;
   public final int[] P = new int[2];
   public byte A;
   public byte H;
   public String m;
   private static final String[] a;

   public String toString() {
      StringBuffer var2;
      label36: {
         String[] var4 = a;
         (var2 = new StringBuffer(var4[2])).append(var4[7]).append(this.Y);
         var2.append(var4[5]).append(this.n);
         boolean var10000 = _j.c();
         var2.append(var4[9]).append(this.S);
         var2.append(var4[3]);
         boolean var1 = var10000;
         if (this.P == null) {
            var2.append(var4[1]);
            if (var1) {
               break label36;
            }
         }

         var2.append('[');
         int var3 = 0;

         while(var3 < this.P.length) {
            if (!var1) {
               break label36;
            }

            String var10001;
            if (var3 == 0) {
               var10001 = "";
            } else {
               var4 = a;
               var10001 = var4[6];
            }

            var2.append(var10001).append(this.P[var3]);
            ++var3;
            if (!var1) {
               break;
            }
         }

         var2.append(']');
      }

      String[] var6 = a;
      var2.append(var6[8]).append(this.A);
      var2.append(var6[0]).append(this.H);
      var2.append(var6[4]).append(this.m).append('\'');
      var2.append('}');
      return var2.toString();
   }

   public final void K(Graphics var1, int var2, int var3, int var4) {
      if (this.n != -1) {
         if (this.n >= 2000) {
            qs var5;
            if ((var5 = k9.m(this.S)).T != -1 || this.n == -1) {
               var1.drawRegion(var5.g, 0, 0, var5.p, var5.s, 0, var2, var3, var4);
            }

            return;
         }

         k9.E[this.S].M(var1, var2, var3, var4);
      }

   }

   public void A(Graphics var1, int var2, int var3, int var4) {
      this.K(var1, var2, var3, var4);
   }

   public void s(Graphics var1, int var2, int var3, int var4, int var5) {
   }

   static {
      String[] var5 = new String[]{
         ", sell=", // [0]
         "null", // [1]
         "Tile{", // [2]
         ", price=", // [3]
         ", name='", // [4]
         ", IDPart=", // [5]
         ", ", // [6]
         "follow=", // [7]
         ", zOrder=", // [8]
         ", idIcon=" // [9]
      };
      a = var5;
   }
}
