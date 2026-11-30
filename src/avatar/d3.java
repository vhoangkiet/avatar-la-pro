package avatar;

public final class d3 implements vw {
   public final byte[] W;
   public final vw o;

   public d3(vw var1, byte[] var2) {
      this(var1, var2, 0, var2.length);
   }

   private d3(vw var1, byte[] var2, int var3, int var4) {
      this.W = new byte[var4];
      this.o = var1;
      System.arraycopy(var2, 0, this.W, 0, var4);
   }
}
