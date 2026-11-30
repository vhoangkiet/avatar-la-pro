import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _c extends _j {
   public static _c b;
   public _j I;
   private int s = 0;
   public static Vector w;
   private li u;
   public static Vector x;
   private final int o;
   public static byte G;
   public static boolean L;
   public int q;
   public static final Hashtable d;
   private boolean l = false;
   private String f;
   private boolean W = false;
   private int c = b(23699, 2493125178504400871L);
   private li Q;
   private static final String[] a;
   private static final long[] e;
   private static final Integer[] m;

   public static _c R() {
      if (b == null) {
         b = new _c();
      }

      return b;
   }

   public final void P() {
      this.q = 0;
      this.u = new li(cx.dp, 1);
      super.J = this.u;
      this.I = null;
      if (vo.GB != _k.D() && vo.GB != _z.C() && vo.GB != R()) {
         this.I = vo.GB;
      }

      this.t();
      super.P();
      if (vo.O > 0) {
         this.W = true;
      }

   }

   public final void y() {
      vo.G0.C(20, w1.W().R + w1.o + _9.M, vo.N - 40, this.o, vo.N - 40, w.size() * this.o, vo.N - 40, w1.W().V - 5 - (w1.o + 2 * _9.M), w.size());
      if (w.size() > 0) {
         wh.C().N(w.size() * this.o, w1.W().V - 5 - (w1.o + 2 * _9.M));
      }

   }

   public final void t() {
      if (vo.O == 0) {
         w1.W().e(this.f, vo.N - 20, vo.T - vo.y - 20, 1);
      } else {
         w1.W().e(this.f, vo.N - 20 * _9.j, vo.m - vo.H - vo.y - 10 + (_l.l ? 7 * _9.j : 0), 1);
      }

      w1.W().R = 10 + vo.H;
      if (w != null) {
         this.y();
      }

   }

   public _c() {
      this.o = 40 * _9.j;
   }

   public final void Z(int var1, boolean var2) {
      if (var2 && var1 == this.q) {
         this.A(this.Q);
      }

      this.c = b(3778, 4183746307561659829L);
      if (var1 >= 0 && var1 < w.size()) {
         this.q = var1;
      }

   }

   public final void o(boolean var1) {
      this.W = var1;
   }

   public final void y(Graphics var1) {
      boolean var2;
      label100: {
         var2 = _j.R();
         var1.setClip(0, 0, vo.N, vo.m);
         if (this.I != null) {
            this.I.v(var1);
            if (!var2) {
               break label100;
            }
         }

         d9.P().v(var1);
      }

      w1.W().F(var1);
      var1.translate(0, w1.W().R + w1.o + _9.M);
      var1.setClip(0, 0, vo.N, vo.m);
      int var3;
      if ((var3 = uc.I / this.o) < 0) {
         var3 = 0;
      }

      int var4;
      if ((var4 = var3 + (vo.m - 40) / this.o + 1) > w.size()) {
         var4 = w.size();
      }

      _c var10000;
      label103: {
         if (this.s == 5) {
            var4 = var4;
            Graphics var5 = var1;
            _c var6 = this;
            int var7 = 0 + this.o * var3;
            int var8 = var3;

            while(var8 < var4) {
               var5.setClip(10 * _9.j + 4 + _9.j, 0, w1.W().e - 8 - (_9.j << 1), w1.W().V - 5 - (w1.o + 2 * _9.M));
               var5.translate(0, -uc.I);
               mh var14 = (mh)w.elementAt(var8);
               int var9 = 0;
               var10000 = var6;
               if (var2) {
                  break label103;
               }

               if (!var6.W && var8 == var6.q) {
                  vo.GU.u(var5, 10 * _9.j + 3 + 2 * _9.j, var7 + 2, vo.N - 20 * _9.j - 6 - 4 * _9.j, var6.o - 4);
                  if (var14.N > w1.W().e - 40) {
                     var6.c += 2;
                     if (var6.c > var14.N - (w1.W().e - 40)) {
                        var6.c = b(3778, 4183746307561659829L);
                     }
                  }

                  var9 = var6.c;
                  if (var6.c < 0) {
                     var9 = 0;
                  }
               }

               int var10 = k9.I((short)var14.t).s + 4;
               k9.J(var5, var14.t, 10 * _9.j + 10 + var10 / 2, var7 + var6.o / 2 - 12 * _9.j + _9.U / 2, 3);
               vo.S.R(var5, var14.i, 10 * _9.j + 10 + var10, var7 + var6.o / 2 - 12 * _9.j, 0);
               vo.GO.R(var5, var14.W, 10 * _9.j + 10 - var9, var7 + var6.o / 2 + 3 * _9.j, 0);
               var7 += var6.o;
               var5.translate(0, uc.I);
               ++var8;
               if (var2) {
                  break;
               }
            }
         } else if (this.s == 6 || this.s == 0) {
            var4 = var4;
            Graphics var18 = var1;
            _c var19 = this;
            int var20 = 0;
            int var21 = 0 + this.o * var3;
            var3 = var3;

            while(var3 < var4) {
               var18.setClip(10 * _9.j + 4, 0, w1.W().e - 8, w1.W().V - 5 - (w1.o + 2 * _9.M));
               var18.translate(0, -uc.I);
               m6 var22 = (m6)w.elementAt(var3);
               int var23 = 0;
               var10000 = var19;
               if (var2) {
                  break label103;
               }

               if (!var19.W && var3 == var19.q) {
                  vo.GU.u(var18, 10 * _9.j + 3 + 2 * _9.j, var21 + 2, vo.N - 20 * _9.j - 6 - 4 * _9.j, var19.o - 4);
                  int var11;
                  int var12 = var11 = vo.GO.Q(var22.kC);
                  int var13 = _9.j - 1;
                  if (var12 > w1.W().e - (57 + var13 * 30)) {
                     var19.c += 2;
                     var23 = _9.j - 1;
                     if (var19.c > var11 - (w1.W().e - (57 + var23 * 30))) {
                        var19.c = b(3778, 4183746307561659829L);
                     }
                  }

                  var23 = var19.c;
                  if (var19.c < 0) {
                     var23 = 0;
                  }
               }

               var22.B(var18, 10 * _9.j + 25 + (_9.j - 1) * 20, var21 + var19.o - 5 * _9.j, false);
               int var25 = 0;
               if (var22.s != -1) {
                  var25 = 6 * _9.j;
                  k9.J(var18, var22.s, 60 + (_9.j - 1) * 30 + var25, var21 + var19.o / 2 - 12 * _9.j + _9.U / 2, 3);
               }

               int var26 = 60 + (_9.j - 1) * 30;
               int var27 = _9.j - 1;
               var18.setClip(var26, uc.I, w1.W().e - (47 + var27 * 30), w1.W().V - 5 - (w1.o + 2 * _9.M));
               vo.S.R(var18, var22.S, 60 + (var25 << 1) + (_9.j - 1) * 30, var21 + var19.o / 2 - 12 * _9.j, 0);
               if (var22.k4 != -1) {
                  k9.J(var18, var22.k4, 60 + 6 * _9.j + (var25 << 1) + (_9.j - 1) * 30 + vo.S.Q(var22.S), var21 + var19.o / 2 - 12 * _9.j + _9.U / 2, 3);
               }

               if (var22.ku != -1) {
                  var20 = 12 * _9.j;
                  k9.J(var18, var22.ku, 60 - var23 + (_9.j - 1) * 30 + 6 * _9.j, var21 + var19.o / 2 + 3 * _9.j + _9.z / 2, 3);
               }

               vo.GO.R(var18, var22.kC, 60 - var23 + (_9.j - 1) * 30 + var20, var21 + var19.o / 2 + 3 * _9.j, 0);
               var21 += var19.o;
               var18.translate(0, uc.I);
               ++var3;
               if (var2) {
                  break;
               }
            }
         }

         wh.C().o(var1, vo.N - 10 * _9.j - 9 - _9.j);
         vo.U(var1);
         if (_l.l) {
            _l.R(var1, super.X, super.g, super.J);
            return;
         }

         var10000 = this;
      }

      var10000.y(var1);
   }

   public final void l() {
      if (_l.l && vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }
   }

   public final void i() {
      if (this.I != null) {
         this.I.i();
      }

      wh.C().r(uc.I, uc.G);
   }

   private void X(Vector var1, _j var2) {
      if (vo.GB != R()) {
         this.I = var2;
      }

      switch (this.s) {
         case 0:
            L = true;
            x = var1;
            if (G == 1) {
               d9.P();
               d9.G(d9.TM);
            } else if (G == 2) {
               L = false;
               vo.e();
               sj.V().w(1);
            } else if (vo.GB != this) {
               this.P();
            }

            G = 0;
         case 1:
         case 2:
         case 3:
         case 4:
      }

      w = null;
      w = var1;
      if (this.s != 5) {
         for(int var3 = 0; var3 < w.size(); ++var3) {
            m6 var4;
            (var4 = (m6)w.elementAt(var3)).p();
            var4.G();
         }
      }

      this.q = 0;
      super.J = this.u;
      this.y();
   }

   public final void A(boolean var1) {
      this.s = 0;
      if (x == null) {
         vo.e();
         sx.D().H();
      } else {
         this.I = vo.GB;
         this.Z(a[1]);
         if (vo.GB != this) {
            this.P();
         }
      }

      if (var1) {
         this.l = true;
         this.Q = new li(cx.dZ, 4);
         if (vo.O == 0) {
            super.g = this.Q;
         }
      }

   }

   public static m6 V(int var0) {
      int var1 = x.size();

      for(int var2 = 0; var2 < var1; ++var2) {
         m6 var3;
         if ((var3 = (m6)x.elementAt(var2)).Y == var0) {
            return var3;
         }
      }

      return null;
   }

   public final boolean Z(String var1) {
      byte[] var2 = (byte[])d.get(var1);
      vo.p();
      if (var2 == null) {
         return false;
      } else {
         this.J(var2, var1);
         return true;
      }
   }

   public final void J(byte[] param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            if (this.q >= 0 && this.q < w.size()) {
               m6 var4 = (m6)w.elementAt(this.q);
               _f.l().K(var4.Y, var4.H);
               _f.l().x(this.I);
               return;
            }
            break;
         case 1:
            super.g = null;
            super.J = null;
            super.X = null;
            w = null;
            vo.G0.k = false;
            if (this.I != null) {
               this.I.P();
               return;
            }

            d9.P().P();
            return;
         case 2:
            return;
         case 3:
            m6 var3 = (m6)w.elementAt(R().q);
            sj.V().y(var3.Y);
            vo.e();
            return;
         case 4:
            vo.e();
            _6.w().R(((m6)x.elementAt(this.q)).Y, true);
      }

   }

   public final void s() {
      this.Q = new li(cx.dZ, 3);
      if (vo.O == 0) {
         super.g = this.Q;
      }

   }

   public final void j(int var1, int var2) {
      switch (var1) {
         case 50:
            sx.D().H();
         default:
      }
   }

   public static void Y() {
      d.remove(a[0]);
      x = null;
   }

   static boolean G(_c var0) {
      return var0.l;
   }

   static {
      String[] var13 = new String[2];
      int var11 = 0;
      String var10 = "\u0018\b\\{;>#\u0017\tA\n\u0018\b\\{;>#\u0017\tA";
      int var12 = "\u0018\b\\{;>#\u0017\tA\n\u0018\b\\{;>#\u0017\tA".length();
      char var9 = '\n';
      int var8 = -1;

      while(true) {
         char[] var10002;
         label59: {
            ++var8;
            char[] var10003 = var10.substring(var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var27 = 49;
            var10002 = var10003;
            int var17 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 49;
               var10006 = var14;
            } else {
               var27 = 49;
               var17 = var10004;
               if (var10004 <= var14) {
                  break label59;
               }

               var10005 = var10003;
               var10004 = 49;
               var10006 = var14;
            }

            while(true) {
               int var46 = var10005[var10006];
               switch (var14 % 7) {
                  case 0:
                     var46 = 79;
                     break;
                  case 1:
                     var46 = 75;
                     break;
                  case 2:
                     var46 = 4;
                     break;
                  case 3:
                     var46 = 47;
                     break;
                  case 4:
                     var46 = 100;
                     break;
                  case 5:
                     var46 = 107;
                     break;
                  default:
                     var46 = 126;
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
            a = var13;
            long var0 = 1236146454960724657L;
            long[] var6 = new long[4];
            int var3 = 0;
            String var4 = "f\bþ\u0000\u0091%¸è³EÛ§\u0005ì7°";
            int var5 = "f\bþ\u0000\u0091%¸è³EÛ§\u0005ì7°".length();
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
                           e = var6;
                           m = new Integer[4];
                           w = new Vector();
                           G = 0;
                           L = false;
                           d = new Hashtable();
                           return;
                        }
                        break;
                     default:
                        var10000[var19] = var37;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var4 = "\u008f\u0011±Yâ\u0082j4èGV³8ãjº";
                        var5 = "\u008f\u0011±Yâ\u0082j4èGV³8ãjº".length();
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

   private static IOException a(IOException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4983;
      if (m[var3] == null) {
         m[var3] = new Integer((int)(e[var3] ^ var1));
      }

      return m[var3];
   }
}
