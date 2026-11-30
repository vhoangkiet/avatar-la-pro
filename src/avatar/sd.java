package avatar;

import java.util.Vector;

final class sd implements hm {
   private final wx k;

   sd(wx var1) {
      this.k = var1;
   }

   public final void l() {
      Vector var2 = new Vector();
      boolean var10000 = _j.R();
      int var3 = 0;
      boolean var1 = var10000;

      while(wx.L != null && var3 < wx.L.length) {
         String[] var4 = qu.E(wx.L[var3], "-");
         String var10004 = var4[0];
         wx var10007 = this.k;
         var10007.getClass();
         var2.addElement(new li(var10004, new qc(var10007, Integer.parseInt(var4[1]))));
         ++var3;
         if (var1) {
            break;
         }
      }

      __.G().b(var2, 2);
   }
}
