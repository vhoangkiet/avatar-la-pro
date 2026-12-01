package avatar;

import javax.microedition.lcdui.Image;

import javax.microedition.lcdui.Graphics;

public final class m3 extends mf {
   private final String Q;
   private byte f;
   private static final long a;

   public m3(String var1, int var2, int var3) {
      super.b = (byte)((int)a);
      super.H = var2;
      super.G = var3;
      this.Q = var1;
      this.f = (byte)tn.W(8);
   }

   public final void S() {
      ++this.f;
      if (this.f >= 8) {
         this.f = 0;
      }

   }

   public final void V(Graphics var1) {
      if (_v.i_v().O[1] != 1 && vo.Gx == null && super.H * mb.P >= qq.W().u && super.H * mb.P <= qq.W().u + vo.N && super.G * mb.P >= qq.W().g && super.G * mb.P <= qq.W().g + vo.m + 10 && vo.GB != _k.D()) {
         var1.drawImage(m9.v, super.H * mb.P, super.G * mb.P, 3);
         if (_w.S().wt != null) {
            int var2 = super.H * mb.P;
            int var3 = (super.G - 10 + this.f / 2) * mb.P;
            _w.S().wt.H(0, var2, var3, 0, 33, var1);
         }

         vo.p.R(var1, this.Q, super.H * mb.P, (super.G - 32 + this.f / 2) * mb.P, 2);
      }

   }

   static {
      long var0 = 6032731861976387910L;
      long var10002 = -8868708943031398066L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
