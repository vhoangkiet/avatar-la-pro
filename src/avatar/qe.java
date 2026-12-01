package avatar;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class qe {
   private int q;
   public int W;
   public int n;
   public int v;
   private int M;
   public String[] t;
   private static final t[] P;
   private static final Image[] b;
   private byte Y = 0;
   private static final long[] a;
   private static final Integer[] c;

   public qe() {
   }

   public qe(int var1, String var2, byte var3) {
      this.Y = var3;
      this.p(var1, var2);
   }

   public final void L(int var1, int var2) {
      this.W = var1;
      this.n = var2;
   }

   public final boolean k() {
      if (this.q > 0) {
         --this.q;
      }

      if (this.q == 0) {
         return true;
      } else {
         if (vo.GB == _u.G) {
            if (this.n - this.v < 0) {
               this.n = this.v + 10;
            }

            if (this.W - 30 < 0) {
               this.W = a(31451, 3511126754088173168L);
            }

            if (this.W + 30 > vo.N) {
               this.W = vo.N - 40;
            }
         }

         return false;
      }
   }

   public final void p(int var1, String var2) {
      this.M = 80 * _9.j;
      this.t = vo.GO.K(var2, this.M - 25);
      this.v = _9.z * this.t.length + 4 + 4;
      if (this.v < 16) {
         this.v = a(14696, 3464433131449253313L);
      }

      if (this.t.length == 1) {
         this.M = vo.GO.Q(this.t[0]) + 20;
      }

      if (this.M < 30 * _9.j) {
         this.M = 30 * _9.j;
      }

      this.q = var1;
   }

   public final void r(Graphics var1) {
      boolean var2 = _j.R();
      int var3 = _9.j;
      if (vo.GB == _u.G) {
         var3 = 1;
      }

      int var10001 = this.W * var3 - this.M / 2;
      int var10002 = this.n * var3 - this.v;
      int var10003 = this.M;
      int var10004 = this.v;
      int var10005 = this.Y == 1 ? a(12722, 9149863910553941272L) : a(18538, 4607176613547609287L);
      int var10006 = this.Y == 1 ? a(7536, 8877741703734024664L) : 1;
      byte var11 = this.Y;
      int var10 = var10006;
      int var9 = var10005;
      int var8 = var10004;
      int var7 = var10003;
      int var6 = var10002;
      int var5 = var10001;
      P[var11].L(0, var5, var6, 0, var1);
      P[var11].L(1, var5 + var7 - 8, var6, 0, var1);
      P[var11].L(3, var5, var6 + var8 - 8, 0, var1);
      P[var11].L(2, var5 + var7 - 8, var6 + var8 - 8, 0, var1);
      var1.setColor(var9);
      var1.fillRect(var5 + 8, var6, var7 - 16, 8);
      var1.fillRect(var5 + 8, var6 + var8 - 8, var7 - 16, 7);
      var1.fillRect(var5, var6 + 8, var7, var8 - 16);
      var1.setColor(var10);
      var1.fillRect(var5 + 8, var6, var7 - 16, 1);
      var1.fillRect(var5 + 8, var6 + var8 - 1, var7 - 16, 1);
      var1.fillRect(var5, var6 + 8, 1, var8 - 16);
      var1.fillRect(var5 + var7 - 1, var6 + 8, 1, var8 - 16);
      var1.drawImage(b[this.Y], this.W * var3, this.n * var3 - 1, 17);
      byte var4 = _9.z;
      var5 = 0;

      while(var5 < this.t.length) {
         vo.GO.R(var1, this.t[var5], this.W * var3 - this.M / 2 + this.M / 2, this.n * var3 - this.v / 2 + var5 * var4 - this.t.length * var4 / 2, 2);
         ++var5;
         if (var2) {
            break;
         }
      }

   }

   static {
      String[] var8 = new String[]{
         "cB", // [0]
         "ara", // [1]
         "ar", // [2]
         "/main.av" // [3]
      };
      long var0 = 6124223135654788387L;
      long[] var6 = new long[5];
      int var3 = 0;
      String var4 = "²Ç|kiÎÀòq¿\u0081á\u009f¶^ûB\u0088Þ\u009e\u0097%\u0003s";
      int var5 = "²Ç|kiÎÀòq¿\u0081á\u009f¶^ûB\u0088Þ\u009e\u0097%\u0003s".length();
      int var2 = 0;

      label44:
      while(true) {
         int var26 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var19 = var6;
         var26 = var3++;
         long var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var44 = -1;

         while(true) {
            long var54 = var36 ^ var0;
            switch (var44) {
               case 0:
                  var19[var26] = var54;
                  if (var2 >= var5) {
                     a = var6;
                     c = new Integer[5];
                     P = new t[2];
                     b = new Image[2];
                     cs.F(var8[3]);
                     P[0] = avatar.t.j("c", 8, 8);
                     P[1] = avatar.t.j(var8[0], 8, 8);
                     b[0] = cs.r(var8[2]);
                     b[1] = cs.r(var8[1]);
                     cs.V();
                     break label44;
                  }
                  break;
               default:
                  var19[var26] = var54;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "ä\u0098\u008d\u0087.ª¹÷ÃÔ»¢ÖïN\u001b";
                  var5 = "ä\u0098\u008d\u0087.ª¹÷ÃÔ»¢ÖïN\u001b".length();
                  var2 = 0;
            }

            var26 = var2;
            var2 += 8;
            var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var19 = var6;
            var26 = var3++;
            var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var44 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17577;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return c[var3];
   }
}
