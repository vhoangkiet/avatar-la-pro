import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class _i extends _j {
   public static _i Z;
   public static t w;
   private Vector u;
   public static String t;
   private int A;
   private int f;
   private li b;
   private li l;
   private int m = 0;
   private static final String c;
   private static final long[] a;
   private static final Integer[] d;

   public static _i d() {
      if (Z == null) {
         Z = new _i();
      }

      return Z;
   }

   public final void P() {
      vo.GU.d();
      super.P();
      super.J = this.l;
      if (vo.O == 0) {
         super.g = new li(cx.dZ, 3);
      } else {
         super.g = new li(cx.G6, 1);
      }

      super.B = true;
      this.H();
      _l.z();
      this.A = this.m;
      vo.G0.G(this.A);
   }

   public _i() {
      this.H();
      this.F();
   }

   public final void j(int var1, int var2) {
      switch (var1) {
         case 1:
            vo.e();
            sx.D().Y();
            return;
         case 2:
            vo.e();
            sx.D().L();
            return;
         case 3:
            vo.e();
            sa.r().G(GameMidlet.a.Y);
         default:
      }
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            Vector var3;
            (var3 = new Vector()).addElement(new li(cx.G6, 1));
            var3.addElement(new li(cx.Bn, 2));
            if (vo.O == 0) {
               var3.addElement(d9.P().TV);
            }

            var3.addElement(new li(cx.GN, 3));
            __.G().b(var3, 0);
            return;
         case 1:
            this.z();
            return;
         case 2:
            sa.r().D(9);
            vo.e();
            return;
         case 3:
            this.z();
         default:
      }
   }

   public final void F() {
      this.b = new li(cx.Gi, 0);
      new li(cx.dZ, 1);
      this.l = new li(cx.dp, 2);
      super.X = this.b;
      super.J = this.l;
   }

   public static void C(int var0, _u var1) {
      if (!_l.l) {
         t = cx.G8[var0];
      } else {
         t = cx.BP[var0];
      }

      s7.m = var1;
   }

   public final void H() {
      boolean var1;
      label48: {
         var1 = _j.R();
         if (vo.O == 0) {
            this.f = b(22159, 1665661455058896527L);
            this.m = 1;
            if (!var1) {
               break label48;
            }
         }

         label40: {
            if (vo.O == 1) {
               this.f = b(31955, 8457382031368236242L);
               if (!var1) {
                  break label40;
               }
            }

            if (vo.O == 2) {
               this.f = b(18873, 8439933974458243514L);
            }
         }

         this.m = vo.N / this.f;
      }

      if (this.u != null && this.f != 0) {
         label32: {
            if (vo.O == 0) {
               vo.G0.C(0, vo.N < 200 ? this.f / 2 : 50, vo.N, this.f, vo.N, this.u.size() * this.f, vo.N, vo.m - (vo.N < 200 ? this.f / 2 : 50) - 4, this.u.size());
               if (!var1) {
                  break label32;
               }
            }

            vo.G0.C((vo.N - this.f * this.m) / 2, 50 * _9.j, this.f, this.f, vo.N, (this.u.size() / this.m + 2) * this.f, vo.N, vo.m - 50 * _9.j - 4, this.u.size());
         }

         vo.G0.G(this.A);
      }

   }

   private void z() {
      byte var1;
      if ((var1 = ((cu)this.u.elementAt(this.A)).M) != -1) {
         sx.D().A(var1);
         vo.e();
      }

   }

   public final void y(Graphics var1) {
      this.v(var1);
      _l.R(var1, super.X, super.g, super.J);
      vo.k(var1);
   }

   public final void v(Graphics var1) {
      vo.GU.y(var1);
      b(var1, c + t);
      vo.GU.y(var1, this.u, this.f, this.A);
   }

   public static void b(Graphics var0, String var1) {
      vo.GU.y(var0);
      if (vo.N > 200) {
         vo.GU.P(var0, vo.f - 100 * _9.j, 5 * _9.j - uc.I, 200 * _9.j, 44 * _9.j);
         mr var2 = vo.h;
         if (vo.O == 0) {
            var2 = vo.GA;
         }

         var2.R(var0, var1, vo.f, 5 * _9.j - uc.I + 22 * _9.j - var2.n() / 2, 2);
      }

   }

   public final void d(Vector var1) {
      for(int var2 = 0; var2 < var1.size(); ++var2) {
         cu var3 = (cu)var1.elementAt(var2);

         for(int var4 = var2; var4 < var1.size(); ++var4) {
            cu var5;
            if ((var5 = (cu)var1.elementAt(var4)).b < var3.b) {
               var1.setElementAt(var3, var4);
               var1.setElementAt(var5, var2);
               var3 = var5;
            }
         }
      }

      this.u = new Vector();
      byte var6 = -1;

      for(int var7 = 0; var7 < var1.size(); ++var7) {
         cu var8 = (cu)var1.elementAt(var7);
         if (var6 == -1 || var8.b != var6) {
            this.u.addElement(new cu((byte)-1, var8.b));
         }

         this.u.addElement(var8);
         var6 = var8.b;
      }

      if (vo.O != 0) {
         this.Q();
      }

      this.A = 1;
      this.H();
   }

   private boolean Q() {
      for(int var1 = 0; var1 < this.u.size(); ++var1) {
         cu var2;
         if ((var2 = (cu)this.u.elementAt(var1)).M == -1) {
            int var3;
            if ((var3 = this.m - var1 % this.m) != this.m) {
               for(int var4 = 0; var4 < var3; ++var4) {
                  this.u.insertElementAt(new cu((byte)-2, var2.b), var1);
               }

               var1 += var3;
            }

            for(int var5 = 0; var5 < this.m - 1; ++var5) {
               this.u.insertElementAt(new cu((byte)-2, var2.b), var1 + 1);
            }

            var1 += this.m;
         }
      }

      return false;
   }

   public final void Z(int var1, boolean var2) {
      if (var2 && this.A == var1) {
         this.z();
      }

      if (vo.O == 0) {
         if (this.A > 0 && this.A < this.u.size()) {
            cu var3;
            if ((var3 = (cu)this.u.elementAt(var1)).M != -1 && var3.M != -1) {
               if (var1 >= 0 && var1 < this.u.size()) {
                  this.A = var1;
               }
            } else if (var1 > this.A) {
               this.A = var1 + this.m;
            } else {
               this.A = var1 - this.m;
            }

            vo.G0.G(this.A);
            if (this.A <= 0) {
               this.A = this.u.size() - 1;
               vo.G0.G(this.A);
               return;
            }

            return;
         }
      } else {
         this.A = var1;
      }

   }

   public final void l() {
      if (vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }
   }

   public final void i() {
   }

   static {
      char[] var10003 = "c\u001f\u009e={A".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var25 = 70;
      char[] var10002 = var10003;
      int var16 = var10004;
      char[] var29;
      byte var37;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var29 = var10003;
         var10005 = var8;
         var37 = var10003[var8];
         var10007 = 70;
         var10006 = (char)var37;
         switch (var8 % 7) {
            case 0:
               var37 = 117;
               break;
            case 1:
               var37 = 49;
               break;
            case 2:
               var37 = 42;
               break;
            case 3:
               var37 = 21;
               break;
            case 4:
               var37 = 90;
               break;
            case 5:
               var37 = 39;
               break;
            default:
               var37 = 11;
         }
      } else {
         var25 = 70;
         var16 = var10004;
         if (var10004 <= var8) {
            String var34 = new String(var10003);
            var16 = -1;
            c = var34;
            long var9 = 7501318641820258194L;
            long[] var14 = new long[3];
            int var11 = 0;
            String var12 = "\u0019Ó\u0087O]Ïã\u0010Û'«/\u0010nÉ/Ùù\u0011\f\u000bãÖ¾";
            int var13 = "\u0019Ó\u0087O]Ïã\u0010Û'«/\u0010nÉ/Ùù\u0011\f\u000bãÖ¾".length();
            int var10 = 0;

            do {
               var16 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var16, var10).getBytes("ISO-8859-1");
               var16 = var11++;
               long var35 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var9;
               boolean var28 = true;
               var14[var16] = var35;
            } while(var10 < var13);

            a = var14;
            d = new Integer[3];
            return;
         }

         var29 = var10003;
         var10005 = var8;
         var37 = var10003[var8];
         var10007 = 70;
         var10006 = (char)var37;
         switch (var8 % 7) {
            case 0:
               var37 = 117;
               break;
            case 1:
               var37 = 49;
               break;
            case 2:
               var37 = 42;
               break;
            case 3:
               var37 = 21;
               break;
            case 4:
               var37 = 90;
               break;
            case 5:
               var37 = 39;
               break;
            default:
               var37 = 11;
         }
      }

      while(true) {
         var29[var10005] = (char)(var10006 ^ var10007 ^ var37);
         ++var8;
         if (var25 == 0) {
            var29 = var10002;
            var10005 = var25;
            var37 = var10002[var25];
            var10007 = var25;
            var10006 = (char)var37;
            switch (var8 % 7) {
               case 0:
                  var37 = 117;
                  break;
               case 1:
                  var37 = 49;
                  break;
               case 2:
                  var37 = 42;
                  break;
               case 3:
                  var37 = 21;
                  break;
               case 4:
                  var37 = 90;
                  break;
               case 5:
                  var37 = 39;
                  break;
               default:
                  var37 = 11;
            }
         } else {
            if (var16 <= var8) {
               String var32 = new String(var10002);
               var16 = -1;
               c = var32;
               long var0 = 7501318641820258194L;
               long[] var6 = new long[3];
               int var3 = 0;
               String var4 = "\u0019Ó\u0087O]Ïã\u0010Û'«/\u0010nÉ/Ùù\u0011\f\u000bãÖ¾";
               int var5 = "\u0019Ó\u0087O]Ïã\u0010Û'«/\u0010nÉ/Ùù\u0011\f\u000bãÖ¾".length();
               int var2 = 0;

               do {
                  var16 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
                  var16 = var3++;
                  long var33 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                  boolean var27 = true;
                  var6[var16] = var33;
               } while(var2 < var5);

               a = var6;
               d = new Integer[3];
               return;
            }

            var29 = var10002;
            var10005 = var8;
            var37 = var10002[var8];
            var10007 = var25;
            var10006 = (char)var37;
            switch (var8 % 7) {
               case 0:
                  var37 = 117;
                  break;
               case 1:
                  var37 = 49;
                  break;
               case 2:
                  var37 = 42;
                  break;
               case 3:
                  var37 = 21;
                  break;
               case 4:
                  var37 = 90;
                  break;
               case 5:
                  var37 = 39;
                  break;
               default:
                  var37 = 11;
            }
         }
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20481;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return d[var3];
   }
}
