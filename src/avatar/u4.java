package avatar;

import javax.microedition.lcdui.Graphics;

final class u4 extends li {
   private final v4 k;
   private final int A;
   private final String x;
   private final String C;
   private static final long a;

   u4(String var1, hm var2, v4 var3, String var4, String var5) {
      super(var1, var2);
      this.k = var3;
      this.A = (int)a;
      this.x = var4;
      this.C = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      k9.J(var1, this.k.h, var2, var3 + this.A / 2 - _9.z - _9.U - 5, 33);
      vo.GO.R(var1, this.x, var2, var3 + this.A / 2 - _9.z, 2);
      vo.S.R(var1, this.C, var2, var3 + this.A / 2 - _9.z - _9.U, 2);
   }

   static {
      long var0 = 7125477972517458929L;
      long var10002 = 3056353457239102379L ^ var0;
      boolean var10001 = true;
      a = var10002;
   }
}
