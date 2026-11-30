package avatar;

import javax.microedition.lcdui.Graphics;

public final class m5 extends mf {
   public short X;
   public short f;
   public byte t;
   public boolean h = false;

   public m5() {
   }

   public m5(int var1, int var2, int var3, int var4, short var5) {
      super.u = (byte)var1;
      super.H = var2;
      super.G = var3;
      this.X = (short)var4;
      this.f = var5;
   }

   public final void V(Graphics var1) {
      v4 var3;
      label45: {
         boolean var2 = _j.c();
         if (this.h) {
            var3 = m9.F(this.f);
            if (var2) {
               break label45;
            }
         }

         var3 = k9.p(this.f);
      }

      if (!this.h && m9.r != 68 && m9.r != 69 && m9.r != 70 && m9.r != 110) {
         kt var12 = k9.E[var3.h];
         if ((super.H + var3.A + var12.p) * mb.P >= qq.W().u && (super.H + var3.A - var12.p) * mb.P <= qq.W().u + vo.N && (super.G + var12.U) * mb.P >= qq.W().g && (super.G + var3.c - var12.U) * mb.P <= qq.W().g + vo.m) {
            int var13 = (super.H + var3.A) * mb.P;
            int var11 = (super.G + var3.c) * mb.P;
            int var6 = var12.w * _9.j;
            int var7 = var12.Z * _9.j;
            int var8 = var12.p * _9.j;
            int var9 = var12.U * _9.j;
            var1.drawRegion(k9.j(var12.V).Z, var6, var7, var8, var9, this.t, var13, var11, 0);
         }

      } else {
         int var4 = (super.H + var3.A) * mb.P;
         int var5 = (super.G + var3.c) * mb.P;
         qs var10 = k9.I(var3.h);
         if (var4 + var10.p >= qq.W().u && var4 <= qq.W().u + vo.N && var5 + var10.s >= qq.W().g && var5 <= qq.W().g + vo.m && var10.T != -1) {
            var1.drawRegion(var10.g, 0, 0, var10.p, var10.s, this.p, var4, var5, 0);
         }

      }
   }

   public final void S() {
   }
}
