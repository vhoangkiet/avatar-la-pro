package avatar;

import javax.microedition.lcdui.Image;

public final class v1 {
   public String S = "";
   public final int c;
   public int v;
   public int j;
   public int m;
   public boolean J = false;
   public Image O;
   public final byte X;
   public byte Q = -1;
   public short e = -1;
   public short l = -1;

   public v1(int var1, int var2, int var3, int var4, Image var5, int var6, int var7, int var8) {
      this.m = var6;
      this.X = -1;
      this.c = var1;
      this.v = var2;
      if (var3 > 0) {
         this.S = "+";
      }

      this.S = this.S + var3;
      if (var3 == 0) {
         this.S = "";
      }

      this.O = var5;
      this.J = false;
      this.Q = -1;
      this.e = (short)var7;
      this.l = -1;
   }

   public v1(int var1, int var2, String var3, int var4, int var5, int var6) {
      this.m = var6;
      this.X = -1;
      this.c = var1;
      this.v = var2;
      this.S = var3;
      this.j = 0;
      this.J = true;
      this.Q = (byte)var5;
      this.e = -1;
      this.l = -1;
   }
}
