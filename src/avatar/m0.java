package avatar;

import javax.microedition.lcdui.Image;

import javax.microedition.lcdui.Graphics;

public final class m0 extends m8 {
   public short R;
   short n;
   public int f;
   public int E;
   public int z;
   byte A;
   private byte e;
   private byte Q;
   public byte C;
   byte K;
   private static long[] c;
   private static Integer[] g;

   public m0() {
      super.b = (byte)b(7332, 3322355004720669310L);
   }

   public m0(byte var1, short var2, int var3) {
      this.z = var3;
      super.b = (byte)b(22454, 7767536699769366895L);
      this.C = var1;
      this.R = var2;
      this.e = 0;
      wn var4;
      if ((var4 = k9.J(this.R)).S < k9.E.length) {
         super.p = k9.E[var4.S].U;
      }

      this.Q = (byte)tn.W(10);
   }

   public final void S() {
      switch (this.K) {
         case 0:
         case 1:
            super.H += (short)(this.f - super.H >> 2);
            super.G += (short)(this.E - super.G >> 2);
            if (this.A >= -6) {
               this.n = (short)(this.n + this.A);
               --this.A;
            }

            if ((tn.h(super.H - this.f) < 4 || tn.h(super.G - this.E) < 4) && this.n <= 1) {
               super.H = this.f;
               super.G = this.E;
               this.n = 0;
               this.A = 0;
               if (this.K == 1) {
                  m9.d(this);
               }

               this.K = (byte)b(23604, 6550912385170547436L);
               return;
            }
         case 2:
         default:
            return;
         case 3:
            this.n = (short)(this.n + 3);
            if (this.n > 50) {
               m9.d(this);
               return;
            }
            break;
         case 4:
            if (this.n > 0) {
               this.n = (short)(this.n - this.A);
               ++this.A;
               return;
            }

            this.n = 0;
            this.K = (byte)b(11107, 7516692646340122040L);
      }

   }

   public final void V(Graphics var1) {
      label15: {
         boolean var2 = _j.R();
         var1.drawImage(m9.v, super.H, super.G + 1, 33);
         if (this.C == 0) {
            k9.J(this.R).A(var1, super.H, super.G + this.Q / 10 - this.n, 33);
            if (!var2) {
               break label15;
            }
         }

         super.p = (short)(k9.I(this.R).s + 10);
         k9.J(var1, this.R, super.H, super.G + this.Q / 10 - this.n, 33);
      }

      byte var10001 = this.Q;
      this.getClass();
      this.Q = (byte)(var10001 + 1);
      if (tn.h(this.Q) >= 10) {
         this.e = (byte)(-this.e);
      }

   }

   static {
      long var0 = 5923089437235633854L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "ü\u0094¾ò%Q¼Å½39\u0094é¨\u008b\u0004";
      int var5 = "ü\u0094¾ò%Q¼Å½39\u0094é¨\u008b\u0004".length();
      int var2 = 0;

      label20:
      while(true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var10003 = -1;

         while(true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     c = var6;
                     g = new Integer[4];
                     break label20;
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "ÿ!u\u009b?\u0080|Pä\u0014«\u009a~ÜwÔ";
                  var5 = "ÿ!u\u009b?\u0080|Pä\u0014«\u009a~ÜwÔ".length();
                  var2 = 0;
            }

            var10001 = var2;
            var2 += 8;
            var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32474;
      if (g[var3] == null) {
         g[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return g[var3];
   }
}
