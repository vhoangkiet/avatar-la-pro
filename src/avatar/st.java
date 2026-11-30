package avatar;

public final class st {
   final int x;
   final int R;
   final int[] S;
   final int[] P;
   final byte[] y;
   final byte[] B;
   final byte[] g;

   public st(int var1, int var2) {
      this.x = var1;
      this.R = var2;
      boolean var10000 = _j.c();
      this.S = new int[3];
      this.P = new int[3];
      boolean var3 = var10000;
      this.y = new byte[3];
      this.B = new byte[3];
      this.g = new byte[3];
      var1 = 0;

      while(var1 < 3) {
         this.y[var1] = (byte)tn.W(8);
         this.P[var1] = -var1 * 20;
         this.B[var1] = (byte)(tn.W(2) == 0 ? 1 : -1);
         this.g[var1] = 6;
         ++var1;
         if (!var3) {
            break;
         }
      }

   }
}
