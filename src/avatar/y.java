package avatar;

import java.util.Vector;

public final class y {
   public short B;
   public short w;
   public byte M;
   public final int[] f = new int[2];
   public int c;
   public String C = "";

   public static y w(Vector var0, int var1) {
      int var3 = var0.size();
      boolean var10000 = _j.c();
      int var4 = 0;
      boolean var2 = var10000;

      while(var4 < var3) {
         y var5;
         if ((var5 = (y)var0.elementAt(var4)).B == var1) {
            return var5;
         }

         ++var4;
         if (!var2) {
            break;
         }
      }

      return null;
   }
}
