import javax.microedition.lcdui.Graphics;

public class mq extends m8 {
   public int N;
   public int Q;
   public int q;
   public int M = 0;
   public int f;
   public boolean T = false;
   public int E;
   public int K;
   public boolean R;
   public final boolean[] n = new boolean[2];
   public byte A;
   public byte L;
   public byte U;
   public ta u;
   public int I = 0;
   public boolean o = false;
   public int B = 0;
   private static final String[] y;
   private static final long[] ab;
   private static final Integer[] db;

   public mq() {
      super.b = (byte)b(5669, 3590715838261471562L);
   }

   public void q() {
   }

   public mq(int var1, int var2, int var3, byte var4) {
      ul var5 = t1.L(var4);
      super.S = var5.V;
      super.b = (byte)b(31370, 6735750929810998756L);
      this.f(0, 0);
      super.r = 0;
      super.w = 0;
      super.Y = var3;
      this.M = 0;
      super.d = (byte)b(6737, 3247073057910170940L);
      super.J = super.d;
      super.O = 1;
      this.A = var4;
      super.a = tn.W(12);
   }

   public void V(Graphics var1) {
      ul var2;
      qs var3;
      if (super.H * mb.P + 30 >= qq.W().u && super.H * mb.P - 30 <= qq.W().u + vo.N && vo.GB != _k.D() && (var3 = k9.I((var2 = t1.L(this.A)).A[this.M])).T != -1) {
         if (super.p == 0) {
            super.p = (short)(var3.s / var2.X);
         }

         if (super.b != 7) {
            this.U = var2.K[super.w][super.a];
         }

         var1.drawRegion(var3.g, 0, this.U * super.p, var3.p, super.p, super.r, super.H * mb.P, super.G * mb.P + this.L - (var2.Q == 4 ? super.p / 3 << 1 : 0), var2.Q != 4 ? 33 : 17);
         super.V(var1);
         this.F(var1, super.p + 2, super.H * mb.P, super.G * mb.P);
      }

   }

   public final void B(Graphics var1, int var2, int var3, boolean var4) {
      ul var5;
      qs var6;
      if ((var6 = k9.I((var5 = t1.L(this.A)).A[this.M])).T != -1) {
         if (super.p == 0) {
            super.p = (short)(var6.s / var5.X);
         }

         if (super.b != 7) {
            this.U = var5.K[super.w][super.a];
         }

         var1.drawRegion(var6.g, 0, this.U * super.p, var6.p, super.p, super.r, var2, var3 + this.L, var5.Q != 4 ? 33 : 17);
         this.F(var1, super.p + 2, var2, var3);
      }

   }

   private void F(Graphics var1, int var2, int var3, int var4) {
      int var5 = t1.L(this.A).Y * 60 - this.E;
      int var6 = this.M * 5;
      if (this.E > t1.L(this.A).Y * 60) {
         w1.f(var3 - (var6 + 22) * mb.P / 2, var4 - (18 + this.L) * mb.P - var2, (var6 + 22) * mb.P, 4 * mb.P, 1, var1);
         w1.f(var3 - (var6 + 20) * mb.P / 2, var4 - (17 + this.L) * mb.P - var2, this.K * (var6 + 20) / 100 * mb.P, 2 * mb.P, b(4364, 8281769998033038944L), var1);

         try {
            _6.w();
            String var12;
            if ((var5 = _6.Q(this.A) * 24 * 60 - this.E) > 1440) {
               StringBuffer var10000 = new StringBuffer();
               String[] var7 = y;
               var12 = var10000.append(var7[1]).append(var5 / 1440 + 1).append(var7[0]).toString();
            } else {
               var12 = var5 / 60 + ":" + var5 % 60;
            }

            vo.GA.R(var1, var12, var3, var4 - (13 + this.L) * mb.P - var2, 2);
         } catch (Exception var9) {
            var9.printStackTrace();
         }
      } else {
         w1.f(var3 - (var6 + 22) * mb.P / 2, var4 - (18 + this.L) * mb.P - var2, (var6 + 22) * mb.P, 4 * mb.P, 1, var1);
         w1.f(var3 - (var6 + 20) * mb.P / 2, var4 - (17 + this.L) * mb.P - var2, this.K * (var6 + 20) / 100 * mb.P, 2 * mb.P, b(15588, 2403007416747918220L), var1);
         vo.GA.R(var1, var5 / 60 + ":" + var5 % 60, var3, var4 - (13 + this.L) * mb.P - var2, 2);
      }

      if (super.b == 7) {
         var2 = 10;
      }

      try {
         if (this.n[0]) {
            _6.G.H(0, var3 - 10 * mb.P, var4 - (22 + this.L) * mb.P - var2, 0, 3, var1);
         }
      } catch (Exception var10) {
         throw a(var10);
      }

      try {
         if (this.n[1]) {
            _6.G.H(1, var3 + 10 * mb.P, var4 - (22 + this.L) * mb.P - var2, 0, 3, var1);
         }

      } catch (Exception var8) {
         throw a(var8);
      }
   }

   public void S() {
      boolean var1 = _j.c();
      if (this.o) {
         if (vo.I() - this.B > 10) {
            this.o = false;
            return;
         }
      } else {
         ++super.a;
         if (super.a >= 12) {
            super.a = 0;
         }

         label42: {
            this.z();
            if (super.w != 1) {
               if (super.a == 0) {
                  label50: {
                     super.w = (byte)tn.W(5 + (this.A - 50) * 5);
                     if (super.w != 2) {
                        super.w = 0;
                        if (var1) {
                           break label50;
                        }
                     }

                     super.r = (byte)tn.p(0, 2);
                  }
               }

               if (this.f > 0) {
                  --this.f;
                  return;
               }

               label31: {
                  this.U();
                  if (this.u.e > super.H) {
                     super.r = 0;
                     if (var1) {
                        break label31;
                     }
                  }

                  super.r = (byte)b(31370, 6735750929810998756L);
               }

               this.h();
               super.w = 1;
               if (var1) {
                  break label42;
               }
            }

            this.H();
         }

         super.S();
      }

   }

   public void U() {
   }

   public void z() {
   }

   public void H() {
      int var1 = super.O * (this.N * tn.L(tn.G(this.Q)) >> 10);
      int var2 = -super.O * this.N * tn.V(tn.G(this.Q)) >> 10;
      if (this.U(var1, var2)) {
         if (this.T(var1, var2)) {
            super.H += super.l;
            super.G += super.J;
         }

         this.P();
      } else {
         super.H = super.V + var1;
         super.G = super.h + var2;
         var1 = tn.W(super.V, super.h, super.H, super.G);
         ++this.N;
         if (var1 > this.q) {
            this.P();
         }

      }
   }

   public void h() {
      this.q = tn.W(super.H, super.G, this.u.e, this.u.X);
      this.Q = tn.q(this.u.e - super.H, -(this.u.X - super.G));
   }

   public void t() {
      int var1 = tn.W(m9.h * 6) << 2;
      ta var2 = new ta(var1, tn.W(m9.Q * 6) << 2);
      this.u = var2;
   }

   public void P() {
      super.w = 0;
      super.V = super.H;
      super.h = super.G;
      super.l = 0;
      super.J = 0;
      this.N = 0;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var13 = new String[2];
      int var11 = 0;
      String var10 = "!n\u0013ÊH\u0004bò\u001a\n";
      int var12 = "!n\u0013ÊH\u0004bò\u001a\n".length();
      char var9 = 5;
      int var8 = -1;

      while(true) {
         char[] var10002;
         label59: {
            ++var8;
            char[] var10003 = var10.substring(var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var27 = 84;
            var10002 = var10003;
            int var17 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 84;
               var10006 = var14;
            } else {
               var27 = 84;
               var17 = var10004;
               if (var10004 <= var14) {
                  break label59;
               }

               var10005 = var10003;
               var10004 = 84;
               var10006 = var14;
            }

            while(true) {
               int var46 = var10005[var10006];
               switch (var14 % 7) {
                  case 0:
                     var46 = 85;
                     break;
                  case 1:
                     var46 = 84;
                     break;
                  case 2:
                     var46 = 32;
                     break;
                  case 3:
                     var46 = 126;
                     break;
                  case 4:
                     var46 = 101;
                     break;
                  case 5:
                     var46 = 22;
                     break;
                  default:
                     var46 = 43;
               }

               var10005[var10006] = (char)(var46 ^ var10004 ^ var46);
               ++var14;
               if (var27 == 0) {
                  var10006 = var27;
                  var10005 = var10002;
                  var10004 = var27;
               } else {
                  if (var17 <= var14) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var27;
                  var10006 = var14;
               }
            }
         }

         String var35 = new String(var10002);
         int var19 = -1;
         var13[var11++] = var35;
         if ((var8 += var9) >= var12) {
            y = var13;
            long var0 = 6971138769765650514L;
            long[] var6 = new long[5];
            int var3 = 0;
            String var4 = "´\u001cüvÿê\u00012°\u001d\u001açÓ¯õj\"\u001b²5¹1\u0095´";
            int var5 = "´\u001cüvÿê\u00012°\u001d\u001açÓ¯õj\"\u001b²5¹1\u0095´".length();
            int var2 = 0;

            label40:
            while(true) {
               var19 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
               long[] var10000 = var6;
               var19 = var3++;
               long var25 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
               byte var29 = -1;

               while(true) {
                  long var37 = var25 ^ var0;
                  switch (var29) {
                     case 0:
                        var10000[var19] = var37;
                        if (var2 >= var5) {
                           ab = var6;
                           db = new Integer[5];
                           return;
                        }
                        break;
                     default:
                        var10000[var19] = var37;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var4 = "Èk÷i\u000f$y\u001a\u009euªµH6¬Þ";
                        var5 = "Èk÷i\u000f$y\u001a\u009euªµH6¬Þ".length();
                        var2 = 0;
                  }

                  var19 = var2;
                  var2 += 8;
                  var7 = var4.substring(var19, var2).getBytes("ISO-8859-1");
                  var10000 = var6;
                  var19 = var3++;
                  var25 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                  var29 = 0;
               }
            }
         }

         var9 = var10.charAt(var8);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16236;
      if (db[var3] == null) {
         db[var3] = new Integer((int)(ab[var3] ^ var1));
      }

      return db[var3];
   }
}
