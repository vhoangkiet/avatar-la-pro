import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _r extends _j {
   public static _r t;
   public int e;
   private final Image Z;
   private boolean O = false;
   private static int L;
   private static int a;
   private static int Q;
   private static int b;
   private static int l;
   private static int I;
   private static int u;
   private static int S;
   private int q = 0;
   private long G;
   private int o;
   private boolean c;
   private int x;
   private long m;
   private long d;
   private int w;
   private static final String[] f;
   private static final long[] r;
   private static final Long[] s;

   public static _r E() {
      return t == null ? (t = new _r()) : t;
   }

   public final void P() {
      super.P();
      this.G();
      this.q = 0;
      if (super.g == null) {
         this.F();
      }

      this.w();
   }

   public _r() {
      String[] var1 = f;
      cs.F(var1[1]);
      this.Z = cs.r(var1[0]);
      cs.V();
      this.F();
      tn.A();
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            if (this.O && super.K > 0) {
               vo.k(cx.dN);
               _t.o().Hu = System.currentTimeMillis();
               _t.o().N();
               return;
            } else {
               if (!this.O) {
                  this.O = true;
                  this.G();
                  super.K = 1 + tn.W(GameMidlet.a[_v.i().O[4]][this.e].length - 1);
                  this.w();
                  return;
               }

               this.O = false;
               return;
            }
         case 1:
            _r var7 = this;

            while(true) {
               vo.k(cx.p);
               if (var7.q >= GameMidlet.a[_v.i().O[4]].length) {
                  vo.I(cx.Gh);
                  var7.q = 0;
                  return;
               }

               String var8;
               if ((var8 = GameMidlet.a(GameMidlet.a[_v.i().O[4]][var7.q])) != null) {
                  var8 = vo.S.d(var8, "*");
                  GameMidlet.a[_v.i().O[4]] = new int[var8.length - 1][];
                  GameMidlet.b[_v.i().O[4]] = new String[var8.length - 1][];
                  GameMidlet.a[_v.i().O[4]] = new String[var8.length - 1][];

                  for(int var3 = 1; var3 < var8.length; ++var3) {
                     String[] var4 = vo.S.d(var8[var3], "\n");
                     GameMidlet.a[_v.i().O[4]][var3 - 1] = new String[var4.length - 1];
                     GameMidlet.b[_v.i().O[4]][var3 - 1] = new String[var4.length - 2];
                     GameMidlet.a[_v.i().O[4]][var3 - 1] = new int[var4.length - 2];
                     GameMidlet.a[_v.i().O[4]][var3 - 1][0] = var4[0];

                     for(int var5 = 1; var5 < var4.length - 1; ++var5) {
                        String[] var6 = vo.S.d(var4[var5], ":");
                        GameMidlet.a[_v.i().O[4]][var3 - 1][var5] = var6[0];
                        GameMidlet.b[_v.i().O[4]][var3 - 1][var5 - 1] = var6[1];
                        var6[2] = var6[2].substring(0, var6[2].length() - 1);
                        GameMidlet.a[_v.i().O[4]][var3 - 1][var5 - 1] = Integer.parseInt(var6[2]);
                     }
                  }

                  k9.c();
                  vo.p();
                  var7.G();
                  return;
               }

               ++var7.q;
            }
         case 2:
            this.O = false;
            this.e = 0;
            super.K = 0;
            _t.o().P();
         default:
      }
   }

   public final void F() {
      if (cx.dZ != null) {
         if (vo.O == 0) {
            super.g = new li(cx.dZ, 0);
         }

         if (GameMidlet.a == 0) {
            super.X = new li(cx.Bn, 1);
         }

         super.J = new li(cx.dx, 2);
      }

   }

   public final void G() {
      if (vo.O > 0) {
         super.B = true;
      }

      int var1 = 176;
      if (176 > vo.N) {
         var1 = vo.N;
      }

      w1.W().e(cx.GS, var1 * _9.j, _j.i * 6, 1);
      u = w1.W().T + 4;
      S = w1.W().R + w1.o + _9.M;
      I = w1.W().V - (w1.o + (_9.M << 1));
      l = GameMidlet.a[_v.i().O[4]].length * _j.i + (this.O ? GameMidlet.a[_v.i().O[4]][this.e].length * _j.i : 0) - I;
      L = 0;
      a = 0;
      if (l < 0) {
         l = 0;
      }

   }

   public final void i() {
      if (this.o != 0) {
         if (a < 0 || a > l) {
            this.o -= this.o / 4;
            a += this.o / 20;
            if (this.o / 10 <= 1) {
               this.o = 0;
            }
         }

         if (a < 0) {
            if (a < -I / 2) {
               a = -I / 2;
               L = 0;
               this.o = 0;
            }
         } else if (a > l) {
            if (a < l + I / 2) {
               a = l + I / 2;
               L = l;
               this.o = 0;
            }
         } else {
            a += this.o / 10;
         }

         L = a;
         this.o -= this.o / 10;
         if (this.o / 10 == 0) {
            this.o = 0;
         }
      } else if (a < 0) {
         L = 0;
      } else if (a > l) {
         L = l;
      }

      if (a != L) {
         b = L - a << 2;
         Q += b;
         a += Q >> 4;
         Q &= 15;
      }

      vo.q.r();
   }

   private void v(int var1) {
      this.e = var1;
      if (this.e >= GameMidlet.a[_v.i().O[4]].length) {
         this.e = 0;
      }

      if (this.e < 0) {
         this.e = GameMidlet.a[_v.i().O[4]].length - 1;
      }

   }

   public final void Z(int var1, boolean var2) {
      super.K = var1;
      if (super.K >= GameMidlet.a[_v.i().O[4]][this.e].length || super.K <= 0) {
         super.K = 0;
         if (var2) {
            this.O = false;
            this.G();
         }
      }

   }

   public final void l() {
      boolean var1;
      boolean var2;
      label133: {
         ++this.m;
         boolean var10000 = _j.R();
         var2 = false;
         var1 = var10000;
         if (vo.g(8)) {
            var2 = true;
            if (!this.O) {
               this.v(this.e + 1);
               if (!var1) {
                  break label133;
               }
            }

            this.Z(super.K + 1, true);
            if (!var1) {
               break label133;
            }
         }

         if (vo.g(2)) {
            label125: {
               var2 = true;
               if (!this.O) {
                  this.v(this.e - 1);
                  if (!var1) {
                     break label125;
                  }
               }

               this.Z(super.K - 1, true);
            }
         }
      }

      if (vo.r && vo.g(u, S, w1.W().e, I)) {
         vo.r = false;
         this.x = a;
         this.c = true;
         this.G = System.currentTimeMillis() / b(23618, 5042704875506079544L);
      }

      if (this.c) {
         long var3 = System.currentTimeMillis() / b(23689, 788181730599507954L) - this.G;
         int var5 = vo.Z();
         if (vo.W) {
            if (vo.v % 3 == 0) {
               this.w = vo.D;
               this.d = this.m;
            }

            label115: {
               this.o = 0;
               int var6 = (L + vo.D - S) / _j.i;
               if (this.O) {
                  super.K = var6 - this.e;
                  if (!var1) {
                     break label115;
                  }
               }

               if (var6 >= 0 && var6 < GameMidlet.a[_v.i().O[4]].length) {
                  this.e = var6;
               }
            }

            label110: {
               if (tn.h(var5) >= 20 * _9.j) {
                  super.B = true;
                  if (!var1) {
                     break label110;
                  }
               }

               if (var3 > b(23689, 788181730599507954L) && var3 < b(17061, 8443812564909951452L)) {
                  super.B = false;
               }
            }

            if ((L = this.x + var5) < 0 || L > l) {
               L = this.x + var5 / 2;
            }

            a = L;
         }

         if (vo.G8 && vo.g(u, S, w1.W().e, I)) {
            int var9 = (int)(this.m - this.d);
            int var7;
            if (tn.h(var7 = this.w - vo.D) > 40 && var9 < 10 && L > 0 && L < l) {
               this.o = var7 / var9 * 10;
            }

            this.d = b(5696, 8849171926738689336L);
            if (Math.abs(var5) < 20 * _9.j) {
               if (var3 <= b(23689, 788181730599507954L)) {
                  super.B = false;
               }

               if (!super.B) {
                  label92: {
                     int var8 = (L + vo.D - S) / _j.i;
                     if (this.O) {
                        if (var8 - this.e > 0 && var8 - this.e < GameMidlet.a[_v.i().O[4]][this.e].length) {
                           super.K = var8 - this.e;
                           this.K(0, -1);
                           if (!var1) {
                              break label92;
                           }
                        }

                        if (var8 - this.e <= 0) {
                           this.O = false;
                           super.K = 0;
                           this.e = var8;
                           var2 = true;
                        }

                        if (var8 < GameMidlet.a[_v.i().O[4]][this.e].length - this.e || var8 >= GameMidlet.a[_v.i().O[4]][this.e].length - 1 + GameMidlet.a[_v.i().O[4]].length) {
                           break label92;
                        }

                        this.O = false;
                        super.K = 0;
                        this.e = var8 - GameMidlet.a[_v.i().O[4]][this.e].length + 1;
                        var2 = true;
                        if (!var1) {
                           break label92;
                        }
                     }

                     if (var8 >= 0 && var8 < GameMidlet.a[_v.i().O[4]].length) {
                        this.e = var8;
                        this.K(0, -1);
                     }
                  }
               }
            }
         }
      }

      if (vo.G8) {
         this.c = false;
      }

      if (var2) {
         this.w();
      }

      super.l();
   }

   private void w() {
      if ((L = (this.e + (this.O ? super.K : 0)) * _j.i - I / 2 + _j.i / 2) < 0) {
         L = 0;
      }

      if (L > l) {
         L = l;
      }

   }

   public final void y(Graphics var1) {
      vo.q.U(var1);
      vo.q.m(var1);
      vo.U(var1);
      w1.W().F(var1);
      if (GameMidlet.a != null && !GameMidlet.a.S.equals("")) {
         vo.GA.R(var1, cx.GJ + f[2] + GameMidlet.a.H, w1.W().T + w1.W().e / 2, w1.W().R - _9.C, 2);
      }

      var1.translate(u, S);
      var1.setClip(0, 0, w1.W().e - 9, w1.W().V - (w1.o + (_9.M << 1)));
      var1.translate(0, -a);
      if (!super.B) {
         vo.GU.u(var1, 2 * _9.j, this.e * _j.i + (this.O ? super.K * _j.i : 0), w1.W().e - 8 - 4 * _9.j, _j.i);
      }

      int var2 = (_j.i - _9.U) / 2;

      for(int var3 = 0; var3 < GameMidlet.a[_v.i().O[4]].length; ++var3) {
         vo.S.R(var1, GameMidlet.a[_v.i().O[4]][var3][0], 24 * _9.j, var2, 0);
         var2 += _j.i;
         if (this.O && this.e == var3) {
            for(int var4 = 1; var4 < GameMidlet.a[_v.i().O[4]][var3].length; ++var4) {
               vo.S.R(var1, GameMidlet.a[_v.i().O[4]][var3][var4], 36 * _9.j, var2, 0);
               var1.drawImage(this.Z, 24 * _9.j, var2 + _9.U / 2, 3);
               var2 += _j.i;
            }
         }
      }

      super.y(var1);
      vo.M(var1);
   }

   static {
      String[] var13 = new String[3];
      int var11 = 0;
      String var10 = "OV\n\u0014Ci\u0002^\u0017C\u0015Gy\u0002\u0017\u0006";
      int var12 = "OV\n\u0014Ci\u0002^\u0017C\u0015Gy\u0002\u0017\u0006".length();
      char var9 = 2;
      int var8 = -1;

      while(true) {
         char[] var10002;
         label59: {
            ++var8;
            char[] var10003 = var10.substring(var8, var8 + var9).toCharArray();
            int var10004 = var10003.length;
            int var14 = 0;
            byte var27 = 74;
            var10002 = var10003;
            int var17 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 74;
               var10006 = var14;
            } else {
               var27 = 74;
               var17 = var10004;
               if (var10004 <= var14) {
                  break label59;
               }

               var10005 = var10003;
               var10004 = 74;
               var10006 = var14;
            }

            while(true) {
               int var46 = var10005[var10006];
               switch (var14 % 7) {
                  case 0:
                     var46 = 113;
                     break;
                  case 1:
                     var46 = 108;
                     break;
                  case 2:
                     var46 = 69;
                     break;
                  case 3:
                     var46 = 46;
                     break;
                  case 4:
                     var46 = 113;
                     break;
                  case 5:
                     var46 = 62;
                     break;
                  default:
                     var46 = 125;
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
            f = var13;
            long var0 = 8137848443870656893L;
            long[] var6 = new long[4];
            int var3 = 0;
            String var4 = "5\u0014;VÏK®Oz\u001f]\u0010\u00826.\u0085";
            int var5 = "5\u0014;VÏK®Oz\u001f]\u0010\u00826.\u0085".length();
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
                           r = var6;
                           s = new Long[4];
                           return;
                        }
                        break;
                     default:
                        var10000[var19] = var37;
                        if (var2 < var5) {
                           continue label40;
                        }

                        var4 = "õÞ\u001f\u000fZ\u0081\u009bº\u0005Á\u0000ÁE\u00900µ";
                        var5 = "õÞ\u001f\u000fZ\u0081\u009bº\u0005Á\u0000ÁE\u00900µ".length();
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

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 19322) & 32767;
      if (s[var3] == null) {
         s[var3] = new Long(r[var3] ^ var1);
      }

      return s[var3];
   }
}
