package avatar;

import javax.microedition.lcdui.Image;

import javax.microedition.lcdui.Graphics;

final class um extends li {
   private final String c;
   private final m6 n;
   private final m6 Z;
   private final short C;
   private final byte t;
   private final byte K;
   private final String X;
   private static final String a;

   um(String var1, String var2, m6 var3, m6 var4, short var5, byte var6, byte var7, String var8) {
      super(var1, (hm)null);
      this.c = var2;
      this.n = var3;
      this.Z = var4;
      this.C = var5;
      this.t = var6;
      this.K = var7;
      this.X = var8;
   }

   public final void O(Graphics var1, int var2, int var3) {
      var2 = 15 * _9.j;
      vo.S.R(var1, this.c, _z.q / 2 - 7, var2, 2);
      var2 += this.n.p + vo.S.n() + 15 * _9.j;
      this.n.B(var1, _z.q / 4 - 7, var2, true);
      this.Z.B(var1, _z.q / 4 * 3 - 7, var2, true);
      qs var7;
      if ((var7 = k9.I(this.C)).T != -1) {
         var1.drawImage(var7.g, _z.q / 2 - 7, var2 - this.n.p / 2, 3);
         if (this.t > 0) {
            vo.GO.R(var1, a + this.t + "+" + this.K + "%", _z.q / 2 - 7, var2, 2);
            var2 += vo.GO.n();
            d9.U(var1, "", _z.q / 2 - 8, var2, this.K);
         }
      }

      var2 += vo.GO.n() << 1;
      vo.S.R(var1, this.X, _z.q / 2 - 7, var2 - 5, 2);
   }

   public final void Z() {
      this.Z.S();
   }

   static {
      a = "lv";
   }
}
