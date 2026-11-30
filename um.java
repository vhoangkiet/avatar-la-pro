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
      char[] var10003 = "\u0013Z".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 108;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 108;
         var10006 = var0;
      } else {
         var6 = 108;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 108;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 19;
               break;
            case 1:
               var22 = 64;
               break;
            case 2:
               var22 = 49;
               break;
            case 3:
               var22 = 42;
               break;
            case 4:
               var22 = 122;
               break;
            case 5:
               var22 = 22;
               break;
            default:
               var22 = 50;
         }

         var10005[var10006] = (char)(var22 ^ var10004 ^ var22);
         ++var0;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10004 = var6;
         } else {
            if (var1 <= var0) {
               String var12 = new String(var10002);
               var1 = -1;
               a = var12;
               return;
            }

            var10005 = var10002;
            var10004 = var6;
            var10006 = var0;
         }
      }
   }
}
