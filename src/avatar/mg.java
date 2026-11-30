package avatar;

import javax.microedition.lcdui.Graphics;

public final class mg extends mb {
   public t_ K;
   public int Y;
   public int I;
   public int n;
   public int v;
   public int f = 0;
   public int J;
   public int M;
   public byte o = 0;
   public short C;
   public boolean Z;
   public boolean j;
   public short X;
   public short q;
   public short u;

   public mg() {
   }

   public mg(int var1, int var2) {
      super.H = var1;
      super.G = var2;
   }

   public mg(int var1, int var2, int var3) {
      super.H = var1;
      super.G = var2;
      this.q = (short)var1;
      this.X = (short)var2;
      this.C = (short)var3;
   }

   public final void S() {
      this.K.Q();
   }

   public final void V(Graphics var1) {
      this.K.u(var1);
   }
}
