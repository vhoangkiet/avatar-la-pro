package avatar;

import javax.microedition.lcdui.Image;

public final class qs {
   public Image g;
   public short p;
   public short s;
   public int T = -1;

   public qs() {
   }

   public qs(Image var1) {
      this.g = var1;
      this.T = 0;
      this.p = (short)var1.getWidth();
      this.s = (short)var1.getHeight();
   }

   public qs(byte[] var1) {
      if (var1 == null) {
         Object var10000 = null;
      } else {
         byte[] var3 = new byte[var1.length];
         System.arraycopy(var1, 0, var3, 0, var1.length);
      }

      this.g = tn.N(var1);
      this.T = 0;
      this.p = (short)this.g.getWidth();
      this.s = (short)this.g.getHeight();
   }
}
