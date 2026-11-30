import javax.microedition.lcdui.Graphics;

public final class mo extends ms {
   private final ta C;
   private byte s = 0;
   private static final String[] c;
   private static final long[] x;
   private static final Integer[] z;

   public mo(int var1, byte var2) {
      super(var1, var2);
      super.g = 0;
      super.v = 1;
      super.b = (byte)d(28751, 8202430154875159498L);
      this.C = new ta(-10, 0, tn.W(8));
   }

   public final void S() {
      boolean var1 = _j.c();
      if (this.C.A == 6 || this.C.e == -10) {
         this.C.e = super.H + (super.M == 2 && super.r == 0 ? 3 : -3);
         this.C.X = super.G + 2;
      }

      ++this.C.A;
      if (this.C.A > 17 * (3 - super.M) || this.s > 0) {
         this.C.A = 0;
      }

      ul var2 = t1.L(super.A);
      super.U = var2.K[super.w][super.a];
      if (tn.W(100) == 2 && this.s <= 0 && super.w == 0) {
         this.s = (byte)d(21996, 4557095645169870440L);
      }

      label32: {
         if (this.s > 0) {
            super.U = (byte)(2 - this.s / 3 + 2);
            --this.s;
            super.L = this.s;
            if (super.L >= 4) {
               super.L = (byte)(4 - this.s % 4);
            }

            super.L = (byte)(super.L + 5);
            super.L = (byte)(-super.L);
            if (var1) {
               break label32;
            }
         }

         super.L = 0;
      }

      super.S();
   }

   public final void V(Graphics var1) {
      super.V(var1);
      if (this.C.A < 16) {
         var1.setColor(lq.Q[m9.s]);
         var1.drawRoundRect((this.C.e - this.C.A / 2) * mb.P, (this.C.X - this.C.A / 4) * mb.P, this.C.A * mb.P, this.C.A / 2 * mb.P, this.C.A * mb.P, this.C.A * mb.P);
      }

   }

   public final void q() {
      super.u = new ta();
      super.H = super.V = super.u.e = _6._A.e + tn.W(_6.l - 1) * 24;
      super.G = super.h = super.u.X = _6._A.X + 12 + tn.W(2) * 24;
      String[] var1 = c;
      (new StringBuffer(var1[1])).append(super.H).append(var1[0]).append(super.G).toString();
   }

   public final void t() {
      super.u = new ta(_6._A.e + 30 + tn.W(_6.l - 2) * 24, _6._A.X + 12 + tn.W(2) * 24);
   }

   public final void i(ta var1) {
      super.u = new ta(var1.e - 10 + tn.W(20), var1.X - 10 + tn.W(20));
   }

   static {
      String[] var13 = new String[2];
      int var11 = 0;
      String var10 = "S]x\u0017DJo\u0006\u0011A(DJo\u0006\u0011A(DJo\u0006\u0011A(I]";
      int var12 = "S]x\u0017DJo\u0006\u0011A(DJo\u0006\u0011A(DJo\u0006\u0011A(I]".length();
      char var9 = 3;
      int var8 = -1;

      while(true) {
         char[] var10002;
         label50: {
            ++var8;
            char[] var10003 = var10.substring(var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var23 = 26;
            var10002 = var10003;
            int var16 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 26;
               var10006 = var14;
            } else {
               var23 = 26;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label50;
               }

               var10005 = var10003;
               var10004 = 26;
               var10006 = var14;
            }

            while(true) {
               int var40 = var10005[var10006];
               switch (var14 % 7) {
                  case 0:
                     var40 = 105;
                     break;
                  case 1:
                     var40 = 103;
                     break;
                  case 2:
                     var40 = 66;
                     break;
                  case 3:
                     var40 = 43;
                     break;
                  case 4:
                     var40 = 60;
                     break;
                  case 5:
                     var40 = 108;
                     break;
                  default:
                     var40 = 5;
               }

               var10005[var10006] = (char)(var40 ^ var10004 ^ var40);
               ++var14;
               if (var23 == 0) {
                  var10006 = var23;
                  var10005 = var10002;
                  var10004 = var23;
               } else {
                  if (var16 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var23;
                  var10006 = var14;
               }
            }
         }

         String var30 = new String(var10002);
         int var18 = -1;
         var13[var11++] = var30;
         if ((var8 += var9) >= var12) {
            c = var13;
            long var0 = 9166476376823894502L;
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "af72\u009bMw\u0086³Cm´¦ÐR+";
            int var5 = "af72\u009bMw\u0086³Cm´¦ÐR+".length();
            int var2 = 0;

            do {
               var18 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var18, var2).getBytes("ISO-8859-1");
               var18 = var3++;
               long var31 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
               boolean var25 = true;
               var6[var18] = var31;
            } while(var2 < var5);

            x = var6;
            z = new Integer[2];
            return;
         }

         var9 = var10.charAt(var8);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 13188;
      if (z[var3] == null) {
         z[var3] = new Integer((int)(x[var3] ^ var1));
      }

      return z[var3];
   }
}
