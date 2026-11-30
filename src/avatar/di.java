package avatar;

import javax.microedition.lcdui.Graphics;

public final class di {
   public byte q;
   public final byte D;
   public int Y;
   public int k;
   public int a;
   public boolean l;
   public boolean Q;
   public int[] n;
   public final int p;
   public final int V;
   public final int M;
   public int J;
   public int N;

   public di(byte var1, boolean var2) {
      this(var1);
      if (var2) {
         this.n = new int[]{11, 12, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
      }

   }

   public di(byte var1) {
      this.D = var1;
      this.q = 0;
      this.p = this.D % 4;
      this.V = this.D / 4;
      this.M = this.p < 2 ? 0 : 1;
      this.n = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
   }

   public final void c(Graphics var1) {
      vo.GU.J(var1, this);
   }

   public final void u(Graphics var1) {
      vo.GU.A(var1, this);
   }

   public final void C(Graphics var1) {
      vo.GU.W(var1, this);
   }

   public final void J(Graphics var1, boolean var2) {
      vo.GU.v(var1, this, var2);
   }

   public final int Y() {
      if (this.Y == this.N && this.k == this.J) {
         return -1;
      } else if (Math.abs((this.N - this.Y) / 2) <= 1 && Math.abs((this.J - this.k) / 2) <= 1) {
         this.Y = this.N;
         this.k = this.J;
         return 0;
      } else {
         if (this.Y != this.N) {
            this.Y += (this.N - this.Y) / 2;
         }

         if (this.k != this.J) {
            this.k += (this.J - this.k) / 2;
         }

         return tn.W(this.Y, this.k, this.N, this.J) <= this.a / 5 ? 2 : 1;
      }
   }
}
