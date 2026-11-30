import javax.microedition.lcdui.Graphics;

public final class mu extends mf {
   public int x;
   public int W;
   public int V;
   public short B;
   public short k = -1;
   public long X;
   public boolean T;
   public boolean A;
   public boolean y;
   public boolean O = false;
   public byte m;
   public byte C;
   public short f;
   public byte j;
   public int Z;
   public int I;
   private static final String a;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] g;

   public final void V(Graphics var1) {
      if (super.H * mb.P >= qq.W().u - 10 && this.x * mb.P <= qq.W().u + vo.N + 10) {
         if (this.O) {
            var1.drawImage(_6.d, (super.H - 13) * mb.P, (super.G - 18) * mb.P, 0);
         }

         int var2 = _6._L.e;
         int var3 = _6._L.X;
         if (this.x == var2 && this.W == var3) {
            vo.p.R(var1, a + this.j, super.H * mb.P, (super.G - 44) * mb.P, 2);
         }

         if (this.V != -1) {
            k7 var4;
            (var4 = t1.q(this.V)).r(var1, this.Z, super.H * mb.P, super.G * mb.P, 33);
            int var5 = var4.i * 60 + var4.v * 60;
            if ((this.B <= var5 || var4.v == -1) && this.m != 100 && this.B >= 0) {
               if (this.y) {
                  var1.drawImage(_6._N[1], (super.H + 5) * mb.P, (super.G - 12) * mb.P, 3);
               }

               if (this.A) {
                  var1.drawImage(_6._N[0], (super.H - 7) * mb.P, super.G * mb.P, 3);
               }

               if (this.x == var2 && this.W == var3 || this.k != -1 && this.k == _6.__) {
                  var2 = var2 * 24 * mb.P;
                  var3 = var3 * 24 * mb.P;
                  if (this.k != -1 && this.k == _6.__) {
                     var2 = this.x * 24 * mb.P;
                     var3 = this.W * 24 * mb.P;
                  }

                  var4.r(var1, 7, var2 - 3, var3 - 40 * mb.P, 33);
                  var1.setColor(1);
                  var1.fillRect(var2 - 4 * mb.P, var3 - 38 * mb.P, 31 * mb.P, 5 * mb.P);
                  var1.setColor(a(27408, 3161335807963987571L));
                  var1.fillRect(var2 - 3 * mb.P, var3 - 37 * mb.P, this.C * 30 / 100 * mb.P, 3 * mb.P);
                  var1.setColor(a(27167, 1913544857966346109L));
                  var1.drawRect(var2 - 4 * mb.P, var3 - 38 * mb.P, 31 * mb.P, 4 * mb.P);
                  long var9 = (long)(var4.i * 60 * 60) - this.X;
                  long var11 = (long)(var4.i * 60 - this.B);
                  String var23 = "";
                  if (var9 < 0L) {
                     var9 = 0L;
                  }

                  long var14 = var9 / b(17175, 8744887252334743194L) / b(3549, 4973712077005963345L);
                  long var16 = var9 / b(3549, 4973712077005963345L) % b(3549, 4973712077005963345L);
                  long var18 = var9 % b(3549, 4973712077005963345L);
                  var23 = var23 + var14 + ":" + var16 + ":" + var18;
                  if (var11 <= 0L || var9 <= 0L) {
                     var23 = cx.Jg;
                  }

                  vo.p.R(var1, var23, var2 + 5 * mb.P, var3 - 49 * mb.P, 0);
                  int var25;
                  if ((var25 = this.B * 100 / (var4.i * 60) * 30 / 100) == 0) {
                     var25 = 1;
                  }

                  if (var25 >= 30) {
                     var25 = 29;
                  }

                  if (var4.i * 60 - this.B < 0) {
                     var25 = 30;
                  }

                  var1.setColor(1);
                  var1.fillRect(var2 - 4 * mb.P, var3 - 32 * mb.P, 31 * mb.P, 5 * mb.P);
                  var1.setColor(255, 255, 0);
                  var1.fillRect(var2 - 3 * mb.P, var3 - 31 * mb.P, var25 * mb.P, 3 * mb.P);
                  var1.setColor(a(32617, 1500839315757754888L));
                  var1.drawRect(var2 - 4 * mb.P, var3 - 32 * mb.P, 31 * mb.P, 4 * mb.P);
                  byte var22 = 0;
                  if (this.y) {
                     var22 = 1;
                     _6.r.L(1, var2 + (5 + (this.A ? 6 : 0)) * mb.P, var3 - 22 * mb.P, 0, var1);
                  }

                  if (this.A) {
                     _6.r.L(0, var2 + (4 - var22 * 6) * mb.P, var3 - 22 * mb.P, 0, var1);
                  }
               }
            }
         }

         if (!eu.v().K()) {
            vo.Ga.R(var1, "" + (this.I + 1), super.H * mb.P, (super.G - 15) * mb.P, 2);
         }
      }

   }

   static {
      char[] var10003 = "o]".toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var44 = 61;
      char[] var10002 = var10003;
      int var31 = var10004;
      char[] var50;
      byte var60;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var50 = var10003;
         var10005 = var16;
         var60 = var10003[var16];
         var10007 = 61;
         var10006 = (char)var60;
         switch (var16 % 7) {
            case 0:
               var60 = 62;
               break;
            case 1:
               var60 = 22;
               break;
            case 2:
               var60 = 13;
               break;
            case 3:
               var60 = 54;
               break;
            case 4:
               var60 = 127;
               break;
            case 5:
               var60 = 50;
               break;
            default:
               var60 = 67;
         }
      } else {
         var44 = 61;
         var31 = var10004;
         if (var10004 <= var16) {
            String var56 = new String(var10003);
            var31 = -1;
            a = var56;
            long var24 = 5031563435811258375L;
            long[] var29 = new long[3];
            int var26 = 0;
            String var27 = "KEDê¡5AtËhJ\u008e¨¢gP\"2\u000fJ°×ò%";
            int var28 = "KEDê¡5AtËhJ\u008e¨¢gP\"2\u000fJ°×ò%".length();
            int var25 = 0;

            do {
               var31 = var25;
               var25 += 8;
               byte[] var30 = var27.substring(var31, var25).getBytes("ISO-8859-1");
               var31 = var26++;
               long var57 = (((long)var30[0] & 255L) << 56 | ((long)var30[1] & 255L) << 48 | ((long)var30[2] & 255L) << 40 | ((long)var30[3] & 255L) << 32 | ((long)var30[4] & 255L) << 24 | ((long)var30[5] & 255L) << 16 | ((long)var30[6] & 255L) << 8 | (long)var30[7] & 255L) ^ var24;
               boolean var48 = true;
               var29[var31] = var57;
            } while(var25 < var28);

            c = var29;
            d = new Integer[3];
            long var17 = 5553460067313150020L;
            long[] var22 = new long[2];
            int var19 = 0;
            String var20 = "4MÎ\u001e^Åfâ\b\u0017öIÇ\u0086¨)";
            int var21 = "4MÎ\u001e^Åfâ\b\u0017öIÇ\u0086¨)".length();
            int var18 = 0;

            do {
               var31 = var18;
               var18 += 8;
               byte[] var23 = var20.substring(var31, var18).getBytes("ISO-8859-1");
               var31 = var19++;
               long var58 = (((long)var23[0] & 255L) << 56 | ((long)var23[1] & 255L) << 48 | ((long)var23[2] & 255L) << 40 | ((long)var23[3] & 255L) << 32 | ((long)var23[4] & 255L) << 24 | ((long)var23[5] & 255L) << 16 | ((long)var23[6] & 255L) << 8 | (long)var23[7] & 255L) ^ var17;
               boolean var49 = true;
               var22[var31] = var58;
            } while(var18 < var21);

            e = var22;
            g = new Long[2];
            return;
         }

         var50 = var10003;
         var10005 = var16;
         var60 = var10003[var16];
         var10007 = 61;
         var10006 = (char)var60;
         switch (var16 % 7) {
            case 0:
               var60 = 62;
               break;
            case 1:
               var60 = 22;
               break;
            case 2:
               var60 = 13;
               break;
            case 3:
               var60 = 54;
               break;
            case 4:
               var60 = 127;
               break;
            case 5:
               var60 = 50;
               break;
            default:
               var60 = 67;
         }
      }

      while(true) {
         var50[var10005] = (char)(var10006 ^ var10007 ^ var60);
         ++var16;
         if (var44 == 0) {
            var50 = var10002;
            var10005 = var44;
            var60 = var10002[var44];
            var10007 = var44;
            var10006 = (char)var60;
            switch (var16 % 7) {
               case 0:
                  var60 = 62;
                  break;
               case 1:
                  var60 = 22;
                  break;
               case 2:
                  var60 = 13;
                  break;
               case 3:
                  var60 = 54;
                  break;
               case 4:
                  var60 = 127;
                  break;
               case 5:
                  var60 = 50;
                  break;
               default:
                  var60 = 67;
            }
         } else {
            if (var31 <= var16) {
               String var53 = new String(var10002);
               var31 = -1;
               a = var53;
               long var8 = 5031563435811258375L;
               long[] var14 = new long[3];
               int var11 = 0;
               String var12 = "KEDê¡5AtËhJ\u008e¨¢gP\"2\u000fJ°×ò%";
               int var13 = "KEDê¡5AtËhJ\u008e¨¢gP\"2\u000fJ°×ò%".length();
               int var10 = 0;

               do {
                  var31 = var10;
                  var10 += 8;
                  byte[] var15 = var12.substring(var31, var10).getBytes("ISO-8859-1");
                  var31 = var11++;
                  long var54 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var8;
                  boolean var46 = true;
                  var14[var31] = var54;
               } while(var10 < var13);

               c = var14;
               d = new Integer[3];
               long var0 = 5553460067313150020L;
               long[] var6 = new long[2];
               int var3 = 0;
               String var4 = "4MÎ\u001e^Åfâ\b\u0017öIÇ\u0086¨)";
               int var5 = "4MÎ\u001e^Åfâ\b\u0017öIÇ\u0086¨)".length();
               int var2 = 0;

               do {
                  var31 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var31 = var3++;
                  long var55 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                  boolean var47 = true;
                  var6[var31] = var55;
               } while(var2 < var5);

               e = var6;
               g = new Long[2];
               return;
            }

            var50 = var10002;
            var10005 = var16;
            var60 = var10002[var16];
            var10007 = var44;
            var10006 = (char)var60;
            switch (var16 % 7) {
               case 0:
                  var60 = 62;
                  break;
               case 1:
                  var60 = 22;
                  break;
               case 2:
                  var60 = 13;
                  break;
               case 3:
                  var60 = 54;
                  break;
               case 4:
                  var60 = 127;
                  break;
               case 5:
                  var60 = 50;
                  break;
               default:
                  var60 = 67;
            }
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5475;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return d[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 19853) & 32767;
      if (g[var3] == null) {
         g[var3] = new Long(e[var3] ^ var1);
      }

      return g[var3];
   }
}
