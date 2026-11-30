package avatar;

import javax.microedition.lcdui.Image;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public class mf extends mb {
   public int u;
   public short E;

   public mf() {
      super.b = 1;
   }

   public mf(int var1, int var2, int var3, int var4) {
      super.b = 1;
      this.u = var1;
      super.H = var2;
      super.G = var3;
      this.E = (short)var4;
   }

   public void V(Graphics var1) {
      if (this.u >= 0 || super.H * mb.P + this.E / 2 >= qq.W().u && super.H * mb.P - this.E / 2 <= qq.W().u + vo.N) {
         int var2 = super.H * mb.P;
         int var3 = super.G * mb.P;
         switch (this.u) {
            case -10:
            case -3:
               var1.drawImage(_6.t, var2, var3, 40);
               return;
            case -9:
               if (vo.Gx != null) {
                  var1.drawImage(m9.v, var2, var3, 3);
                  k9.J(var1, 900, var2, var3 - 10, 33);
               }
            case -4:
            case -1:
            default:
               return;
            case -8:
               D(var1, var2, var3, _6.W);
               return;
            case -7:
               D(var1, var2, var3, _6._r);
               return;
            case -6:
               _6._d.H(0, var2, var3, 0, 3, var1);
               if (mw.C != -1) {
                  _6._d.H(1, var2, var3, 0, 3, var1);
               }

               return;
            case -5:
               _6._c.H(0, var2, var3, 0, 3, var1);
               if (mt.c != -1) {
                  _6._c.H(2, var2, var3, 0, 3, var1);
               }

               return;
            case -2:
               if (_6.Q != -1) {
                  _6._b.H(_6.I, var2, var3, GameMidlet.a_m6.r == 2 ? 2 : 0, 3, var1);
               }

               return;
            case 0:
               k9.J(var1, 243, var2, var3, 33);
         }
      }

   }

   private static void D(Graphics var0, int var1, int var2, Vector var3) {
      boolean var4 = _j.R();
      int var5 = 0;

      while(var5 < var3.size()) {
         Object var10000 = var3.elementAt(var5);

         ta var6;
         label41:
         while((var6 = (ta)var10000).e * mb.P == var1 && var6.X * mb.P == var2) {
            ul var7;
            if ((var7 = t1.L(var6.A)).k != -1) {
               k9.J(var0, var7.k, var1, var2, 3);
            }

            int var8 = 0;

            while(var8 < _6._S.size()) {
               var10000 = _6._S.elementAt(var8);
               if (var4) {
                  continue label41;
               }

               mq var9;
               if ((var9 = (mq)var10000).A == var6.A && var9.I > 0) {
                  k9.J(var0, var7.O, var1, var2, 3);
                  return;
               }

               ++var8;
               if (var4) {
                  break label41;
               }
            }
            break;
         }

         ++var5;
         if (var4) {
            break;
         }
      }

   }
}
