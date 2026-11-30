import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.lcdui.Graphics;

public final class _v extends _j {
   public static _v G;
   private int S = 0;
   private int t = 0;
   public int[] O;
   public int r = 0;
   private int I;
   private int L;
   private _j Z;
   public static boolean P;
   public static boolean c;
   private final boolean[] u;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] d;

   public _v() {
      this.getClass();
      this.u = new boolean[5];
   }

   public static _v i() {
      if (G == null) {
         G = new _v();
      }

      return G;
   }

   public final void P() {
      this.L();
      this.Z = vo.GB;
      super.P();
      this.e();
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            this.E(this.r);
            this.Z.P();
         default:
      }
   }

   public final void L() {
      super.X = new li(cx.JS, 0);
      this.L = _j.i;
      this.I = vo.m;
      int var1 = w1.o + (_9.M << 1);
      if (this.u != null) {
         for(int var2 = 0; var2 < this.u.length; ++var2) {
            if (this.u[var2]) {
               var1 += this.L;
            }
         }

         int var4 = 176;
         if (vo.N < 176) {
            var4 = vo.N;
         }

         w1.W().e(cx.GB, var4 * _9.j, var1, 1);
         if (vo.GB != this) {
            for(int var3 = 0; var3 < 3; ++var3) {
               this.u[var3] = true;
            }

            if (vo.F) {
               this.u[3] = true;
            }

            this.getClass();
            this.O = new int[5];
         }
      }

   }

   public final void E(int var1) {
      this.r = var1;
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      DataOutputStream var3 = new DataOutputStream(var2);

      try {
         var3.writeByte(var1);
         int var4 = 0;

         try {
            while(true) {
               this.getClass();
               if (var4 >= 5) {
                  break;
               }

               var3.writeByte(this.O[var4]);
               ++var4;
            }
         } catch (IOException var6) {
            throw a(var6);
         }
      } catch (IOException var7) {
         var7.printStackTrace();
      }

      try {
         tn.v(a[0], var2.toByteArray());
         var3.close();
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      this.H();
      kj.f.U(var1 / 10);
   }

   public final void e() {
      // $FF: Couldn't be decompiled
   }

   private void H() {
      if (vo.F) {
         c = this.O[3] == 1;
      }

      vo.v();
   }

   public final void l() {
      boolean var1;
      label70: {
         var1 = _j.c();
         super.l();
         if (vo.g(2)) {
            this.Z(-1);
            if (var1) {
               break label70;
            }
         }

         if (vo.g(8)) {
            this.Z(1);
            if (var1) {
               break label70;
            }
         }

         if (vo.g(4)) {
            this.O(-1);
            if (var1) {
               break label70;
            }
         }

         if (vo.g(6)) {
            this.O(1);
         }
      }

      if (vo.r && vo.S(w1.W().T, w1.W().R, w1.W().e, w1.W().V)) {
         vo.r = false;
         if (vo.S(w1.W().T, w1.W().R, w1.W().e, w1.W().V)) {
            int var2;
            int var3 = var2 = (vo.D - (w1.W().R + w1.o + _9.M)) / this.L;

            _v var10000;
            label72: {
               while(var3 >= 0) {
                  var10000 = this;
                  if (!var1) {
                     break label72;
                  }

                  if (!this.u[var3]) {
                     ++var2;
                  }

                  --var3;
                  if (!var1) {
                     break;
                  }
               }

               if (var2 == this.t) {
                  label40: {
                     if (this.O[this.t] == 1) {
                        this.O(-1);
                        if (var1) {
                           break label40;
                        }
                     }

                     this.O(1);
                  }
               }

               this.getClass();
               if (var2 >= 5) {
                  this.getClass();
                  var2 = 4;
               }

               var10000 = this;
            }

            var10000.t = var2;
         }
      }

   }

   private void Z(int var1) {
      while(true) {
         this.t += var1;
         if (this.t < 0) {
            this.getClass();
            this.t = b(14730, 7181205723190162970L);
         }

         int var10000 = this.t;
         this.getClass();
         if (var10000 >= 5) {
            this.t = 0;
         }

         if (this.u[this.t]) {
            return;
         }

         var1 /= tn.h(var1);
      }
   }

   private void O(int var1) {
      if (this.t == 2) {
         this.r += var1 * 10;
         if (this.r < 0) {
            this.r = b(24639, 5866265572321472430L);
         }

         if (this.r > 100) {
            this.r = 0;
            return;
         }
      } else {
         if (this.O[this.t] == 0) {
            this.O[this.t] = 1;
            return;
         }

         this.O[this.t] = 0;
      }

   }

   public final void i() {
      this.Z.i();
      if (this.I != 0) {
         this.I += -this.I >> 1;
         if (this.I < 0) {
            this.I = 0;
         }
      }

   }

   public final void y(Graphics var1) {
      this.Z.v(var1);
      this.v(var1);
      super.y(var1);
   }

   public final void v(Graphics var1) {
      var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
      boolean var10000 = _j.R();
      var1.translate(0, this.I);
      w1.W().F(var1);
      var1.translate(vo.f - 65, w1.W().R + w1.o + _9.M);
      boolean var2 = var10000;
      if (this.S >= 4) {
         this.S = 0;
      }

      int var3 = -_9.U / 2 + this.L / 2;
      int var4 = 0;
      int var5 = 0;

      while(true) {
         this.getClass();
         if (var5 < 5) {
            var9 = this;
            if (var2) {
               break;
            }

            if (this.u[var5]) {
               vo.S.R(var1, cx.E[var5][2], -50 * (_9.j - 1), var4 + var3, 0);
               vo.S.R(var1, cx.E[var5][this.O[var5]], 52 + 50 * _9.j, var4 + var3 - 1, 2);
               byte var6 = 0;
               int var7;
               if ((var7 = vo.S.Q(cx.E[var5][this.O[var5]]) + 10 + 15 * (vo.O + 1) + w1.j.G) < 25 * _9.j) {
                  var7 = 25 * _9.j;
               }

               if (var5 == this.t) {
                  var6 = 1;
               }

               int var8 = var4 + var3 + _9.U / 2 - w1.j.R / 2;
               w1.j.L(var6, 52 + 50 * _9.j - var7 / 2, var8, 0, var1);
               w1.j.L(var6, 52 + 50 * _9.j + var7 / 2 - w1.j.G, var8, 2, var1);
               var4 += this.L;
            }

            ++var5;
            if (!var2) {
               continue;
            }
         }

         vo.S.R(var1, String.valueOf(this.r), 52 + 50 * _9.j, 2 * this.L + var3, 2);
         var9 = this;
         break;
      }

      ++var9.S;
   }

   static {
      String[] var13 = new String[2];
      int var11 = 0;
      String var10 = "ND/Ms\u0017\u0018G]9ws\b.\u000eND/Ms\u0017\u0018G]9ws\b.";
      int var12 = "ND/Ms\u0017\u0018G]9ws\b.\u000eND/Ms\u0017\u0018G]9ws\b.".length();
      char var9 = 14;
      int var8 = -1;

      while(true) {
         char[] var10002;
         label50: {
            ++var8;
            char[] var10003 = var10.substring(var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var23 = 58;
            var10002 = var10003;
            int var16 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 58;
               var10006 = var14;
            } else {
               var23 = 58;
               var16 = var10004;
               if (var10004 <= var14) {
                  break label50;
               }

               var10005 = var10003;
               var10004 = 58;
               var10006 = var14;
            }

            while(true) {
               int var40 = var10005[var10006];
               switch (var14 % 7) {
                  case 0:
                     var40 = 21;
                     break;
                  case 1:
                     var40 = 8;
                     break;
                  case 2:
                     var40 = 116;
                     break;
                  case 3:
                     var40 = 3;
                     break;
                  case 4:
                     var40 = 40;
                     break;
                  case 5:
                     var40 = 95;
                     break;
                  default:
                     var40 = 113;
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
            a = var13;
            long var0 = 5319004080956809437L;
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "@4GmÈ\u001b\u008f\u0017Ú[\u0086\u008ay\u0088ÖÃ";
            int var5 = "@4GmÈ\u001b\u008f\u0017Ú[\u0086\u008ay\u0088ÖÃ".length();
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

            b = var6;
            d = new Integer[2];
            P = false;
            c = false;
            return;
         }

         var9 = var10.charAt(var8);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20369;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return d[var3];
   }
}
