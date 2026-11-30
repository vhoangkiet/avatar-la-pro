import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _1 extends _4 {
   public static _1 G;
   private int x;
   private int S;
   private int P;
   private int q;
   private int d;
   private final Vector r = new Vector();
   private final Vector h = new Vector();
   private Hashtable u;
   private String E = "";
   private String f = "";
   private int y = a(8673, 6701802162064980404L);
   private int p = a(21471, 2809014741683604365L);
   private int v = a(18317, 6262110494651621341L);
   private byte W;
   private static int s;
   private static int k;
   private static int H;
   private static int w;
   private static int n;
   private static int A;
   private static int b;
   private long O;
   private int L = 0;
   private int R = 0;
   private boolean Q = false;
   private int o;
   private int D;
   private int l;
   private int a;
   private static final String c;
   private static final long[] e;
   private static final Integer[] i;
   private static final long m;

   public static _1 Z() {
      return G == null ? (G = new _1()) : G;
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            this.r.removeAllElements();
            this.h.removeAllElements();
            this.u.clear();
            vo.E = null;
            vo.p();
            G = null;
            return;
         case 1:
            sa.r().m(this.W);
         default:
      }
   }

   public _1() {
      this.S();
      super.J = new li(cx.dp, 0);
      b = _9.z;
   }

   private void S() {
      this.q = vo.N - 20;
      this.d = vo.m - vo.y - 20;
   }

   public final void K() {
      this.S();
      this.G(this.u, this.E, this.f, this.W);
   }

   private void R(String var1) {
      int var2;
      if ((var2 = var1.indexOf("Ę")) != -1) {
         String var3 = var1.substring(0, var2);
         this.F(var3, "");
         if ((var2 = (var1 = var1.substring(var2 + 1)).indexOf("\n")) == -1) {
            this.F(var1, "Ę");
            return;
         }

         var3 = var1.substring(0, var2);
         this.F(var3, "Ę");
         var1 = var1.substring(var2 + 1);
         this.R(var1);
      } else {
         this.F(var1, "");
      }

   }

   private void F(String var1, String var2) {
      if (!var1.equals("")) {
         int var3;
         if ((var3 = var1.indexOf("ę")) != -1) {
            String var4;
            if (!(var4 = var1.substring(0, var3)).equals("")) {
               this.N(var4, var2, 0);
            }

            int var7 = Integer.parseInt(var1.substring(var3 + 1, var3 + 2));
            if ((var3 = (var1 = var1.substring(var3 + 2, var1.length())).indexOf("\n")) == -1) {
               this.N(var1, var2, var7);
               return;
            }

            this.N(var1.substring(0, var3), var2, var7);
            this.F(var1.substring(var3 + 1), var2);
         } else {
            this.N(var1, var2, 0);
         }
      }

   }

   private void N(String var1, String var2, int var3) {
      boolean var4 = false;
      if (((String)var1).indexOf(c) != -1) {
         var4 = true;
         var1 = vo.GO.K(var1, this.q - 30 - 8 * _9.j);
      } else {
         var1 = vo.S.K(var1, this.q - 30 - 8 * _9.j);
      }

      for(int var5 = 0; var5 < var1.length; ++var5) {
         int var6;
         if (var4) {
            var6 = vo.GO.Q(var1[var5]);
         } else {
            var6 = vo.S.Q(var1[var5]);
         }

         if (var6 > this.L) {
            this.L = var6;
         }

         mh var8;
         (var8 = new mh(this.y, this.p += b, var2 + var1[var5])).T = var3;
         this.r.addElement(var8);
      }

   }

   public final void G(Hashtable param1, String param2, String param3, byte param4) {
      // $FF: Couldn't be decompiled
   }

   public final void l() {
      if (System.currentTimeMillis() - this.O >= m) {
         this.O = System.currentTimeMillis();
      }

      ++this.D;
      boolean var1 = false;
      if (A != 0) {
         A += -A >> 1;
      }

      if (A == -1) {
         A = 0;
      }

      if (vo.r && vo.S(this.x, this.P, this.q, this.d) && !this.Q) {
         this.R = k;
         this.Q = true;
         this.o = 0;
      }

      if (this.Q) {
         int var2 = vo.Z();
         if (vo.W) {
            if (vo.v % 3 == 0) {
               this.a = vo.D;
               this.l = this.D;
            }

            s = this.R + var2;
            this.o = 0;
            if (s < 0 || s > n) {
               s = this.R + var2 / 2;
            }

            k = s;
         }

         if (vo.G8) {
            this.Q = false;
            int var3 = this.D - this.l;
            int var4;
            if (tn.h(var4 = this.a - vo.D) > 40 && var3 < 10 && s > 0 && s < n) {
               this.o = var4 / var3 * 10;
            }

            this.l = -1;
            if (Math.abs(var2) < 10) {
               s = this.R + var2;
            }
         }
      }

      if (vo.GS[2]) {
         s -= 14;
         var1 = true;
      } else if (vo.GS[8]) {
         var1 = true;
         s += 14;
      }

      if (var1) {
         if (s < 0) {
            s = 0;
         }

         if (s > n) {
            s = n;
         }
      }

      if (this.o != 0) {
         if (k < 0 || k > n) {
            this.o -= this.o / 4;
            k += this.o / 20;
            if (this.o / 10 <= 1) {
               this.o = 0;
            }
         }

         if (k < 0) {
            if (k < -this.d / 2) {
               k = -this.d / 2;
               s = 0;
               this.o = 0;
            }
         } else if (k > n) {
            if (k < n + this.d / 2) {
               k = n + this.d / 2;
               s = n;
               this.o = 0;
            }
         } else {
            k += this.o / 10;
         }

         s = k;
         this.o -= this.o / 10;
         if (this.o / 10 == 0) {
            this.o = 0;
         }
      } else if (k < 0) {
         s = 0;
      } else if (k > n) {
         s = n;
      }

      if (k != s) {
         w = s - k << 2;
         H += w;
         k += H >> 4;
         H &= 15;
      }

      super.l();
   }

   public final void y(Graphics var1) {
      vo.U(var1);
      vo.GU.q(var1, this.x, this.P, this.d, this.q, 0, 0, w1.W().G, this.v, w1.o, 1, 1, w1.W().A, w1.W().z, this.E);
      var1.setClip(this.x + 4, this.P + w1.o + 4 * _9.j, this.q - 8, this.d - w1.o - 8 * _9.j);
      var1.translate(this.x + this.S, this.P + w1.o);
      var1.translate(0, -k);
      var1.setColor(0);

      for(int var2 = 0; var2 < this.r.size(); ++var2) {
         mh var3;
         if ((var3 = (mh)this.r.elementAt(var2)).G > k - 10 && var3.G < k + this.d) {
            if (var3.i.length() > 2 && var3.i.substring(0, 1).equals("¶")) {
               int var8 = Integer.parseInt(var3.i.substring(1, var3.i.length()), 16);
               w1.f(var3.H, var3.G, vo.N - (var3.H << 1), 1, var8, var1);
            } else {
               int var4 = var3.H;
               if (var3.T == 2) {
                  var4 += (this.q - 30) / 2 + 4;
               } else if (var3.T == 1) {
                  var4 += this.q - 30 + 10;
               }

               if (var3.i.length() > 2 && var3.i.substring(0, 1).equals("Ę")) {
                  vo.GO.R(var1, var3.i.substring(1, var3.i.length()), var4, var3.G, var3.T);
               } else if (var3.i.length() > 1 && var3.i.substring(0, 1).equals("0")) {
                  var1.setColor(a(1077, 3313908952797011041L));
                  int var5 = vo.a.Q(var3.i.substring(1) + "") + 20;
                  var1.fillRect(var4 - var5 / 2, var3.G + _9.U / 2 - _9.N / 2 - 1, var5, vo.a.n());
                  vo.a.R(var1, var3.i.substring(1) + "", var4, var3.G + _9.U / 2 - _9.z / 2, var3.T);
               } else {
                  vo.S.R(var1, var3.i, var4, var3.G, var3.T);
               }
            }
         }
      }

      for(int var6 = 0; var6 < this.h.size(); ++var6) {
         dg var7;
         if ((var7 = (dg)this.h.elementAt(var6)).I + var7.B > k && var7.I < k + this.d) {
            var1.drawImage((Image)this.u.get(String.valueOf(var7.F)), var7.Y * ((this.q - (this.S << 1)) / 2), var7.I, var7.n);
         }
      }

      super.y(var1);
   }

   static {
      char[] var10003 = "\u0005,>".toCharArray();
      int var10004 = var10003.length;
      int var10 = 0;
      byte var41 = 109;
      char[] var10002 = var10003;
      int var22 = var10004;
      char[] var47;
      byte var57;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var47 = var10003;
         var10005 = var10;
         var57 = var10003[var10];
         var10007 = 109;
         var10006 = (char)var57;
         switch (var10 % 7) {
            case 0:
               var57 = 28;
               break;
            case 1:
               var57 = 36;
               break;
            case 2:
               var57 = 62;
               break;
            case 3:
               var57 = 21;
               break;
            case 4:
               var57 = 67;
               break;
            case 5:
               var57 = 9;
               break;
            default:
               var57 = 13;
         }
      } else {
         var41 = 109;
         var22 = var10004;
         if (var10004 <= var10) {
            String var53 = new String(var10003);
            var22 = -1;
            c = var53;
            long var12 = 2934670028191265327L;
            long[] var17 = new long[6];
            int var14 = 0;
            String var15 = "CÞªÂD\u009eõ,àiVÙ\u008a§íì\u0015/ÞZÇL=\u0080»\u0005ñ\u0012Å°y§";
            int var16 = "CÞªÂD\u009eõ,àiVÙ\u008a§íì\u0015/ÞZÇL=\u0080»\u0005ñ\u0012Å°y§".length();
            int var13 = 0;

            label91:
            while(true) {
               var22 = var13;
               var13 += 8;
               byte[] var19 = var15.substring(var22, var13).getBytes("ISO-8859-1");
               long[] var21 = var17;
               var22 = var14++;
               long var38 = ((long)var19[0] & 255L) << 56 | ((long)var19[1] & 255L) << 48 | ((long)var19[2] & 255L) << 40 | ((long)var19[3] & 255L) << 32 | ((long)var19[4] & 255L) << 24 | ((long)var19[5] & 255L) << 16 | ((long)var19[6] & 255L) << 8 | (long)var19[7] & 255L;
               byte var45 = -1;

               while(true) {
                  long var55 = var38 ^ var12;
                  switch (var45) {
                     case 0:
                        var21[var22] = var55;
                        if (var13 >= var16) {
                           e = var17;
                           i = new Integer[6];
                           long var11 = 2513310857316975344L;
                           var38 = 2513310857316974872L ^ var11;
                           var22 = -1;
                           m = var38;
                           b = a(6130, 6133998226847518625L);
                           return;
                        }
                        break;
                     default:
                        var21[var22] = var55;
                        if (var13 < var16) {
                           continue label91;
                        }

                        var15 = "¶<ÏÓ\u009b\u0080\u008b\u009e&¸8\u0012î¤¾I";
                        var16 = "¶<ÏÓ\u009b\u0080\u008b\u009e&¸8\u0012î¤¾I".length();
                        var13 = 0;
                  }

                  var22 = var13;
                  var13 += 8;
                  var19 = var15.substring(var22, var13).getBytes("ISO-8859-1");
                  var21 = var17;
                  var22 = var14++;
                  var38 = ((long)var19[0] & 255L) << 56 | ((long)var19[1] & 255L) << 48 | ((long)var19[2] & 255L) << 40 | ((long)var19[3] & 255L) << 32 | ((long)var19[4] & 255L) << 24 | ((long)var19[5] & 255L) << 16 | ((long)var19[6] & 255L) << 8 | (long)var19[7] & 255L;
                  var45 = 0;
               }
            }
         }

         var47 = var10003;
         var10005 = var10;
         var57 = var10003[var10];
         var10007 = 109;
         var10006 = (char)var57;
         switch (var10 % 7) {
            case 0:
               var57 = 28;
               break;
            case 1:
               var57 = 36;
               break;
            case 2:
               var57 = 62;
               break;
            case 3:
               var57 = 21;
               break;
            case 4:
               var57 = 67;
               break;
            case 5:
               var57 = 9;
               break;
            default:
               var57 = 13;
         }
      }

      while(true) {
         var47[var10005] = (char)(var10006 ^ var10007 ^ var57);
         ++var10;
         if (var41 == 0) {
            var47 = var10002;
            var10005 = var41;
            var57 = var10002[var41];
            var10007 = var41;
            var10006 = (char)var57;
            switch (var10 % 7) {
               case 0:
                  var57 = 28;
                  break;
               case 1:
                  var57 = 36;
                  break;
               case 2:
                  var57 = 62;
                  break;
               case 3:
                  var57 = 21;
                  break;
               case 4:
                  var57 = 67;
                  break;
               case 5:
                  var57 = 9;
                  break;
               default:
                  var57 = 13;
            }
         } else {
            if (var22 <= var10) {
               String var50 = new String(var10002);
               var22 = -1;
               c = var50;
               long var2 = 2934670028191265327L;
               long[] var8 = new long[6];
               int var5 = 0;
               String var6 = "CÞªÂD\u009eõ,àiVÙ\u008a§íì\u0015/ÞZÇL=\u0080»\u0005ñ\u0012Å°y§";
               int var7 = "CÞªÂD\u009eõ,àiVÙ\u008a§íì\u0015/ÞZÇL=\u0080»\u0005ñ\u0012Å°y§".length();
               int var4 = 0;

               label37:
               while(true) {
                  var22 = var4;
                  var4 += 8;
                  byte[] var9 = var6.substring(var22, var4).getBytes("ISO-8859-1");
                  long[] var10000 = var8;
                  var22 = var5++;
                  long var35 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
                  byte var43 = -1;

                  while(true) {
                     long var52 = var35 ^ var2;
                     switch (var43) {
                        case 0:
                           var10000[var22] = var52;
                           if (var4 >= var7) {
                              e = var8;
                              i = new Integer[6];
                              long var0 = 2513310857316975344L;
                              var35 = 2513310857316974872L ^ var0;
                              var22 = -1;
                              m = var35;
                              b = a(6130, 6133998226847518625L);
                              return;
                           }
                           break;
                        default:
                           var10000[var22] = var52;
                           if (var4 < var7) {
                              continue label37;
                           }

                           var6 = "¶<ÏÓ\u009b\u0080\u008b\u009e&¸8\u0012î¤¾I";
                           var7 = "¶<ÏÓ\u009b\u0080\u008b\u009e&¸8\u0012î¤¾I".length();
                           var4 = 0;
                     }

                     var22 = var4;
                     var4 += 8;
                     var9 = var6.substring(var22, var4).getBytes("ISO-8859-1");
                     var10000 = var8;
                     var22 = var5++;
                     var35 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
                     var43 = 0;
                  }
               }
            }

            var47 = var10002;
            var10005 = var10;
            var57 = var10002[var10];
            var10007 = var41;
            var10006 = (char)var57;
            switch (var10 % 7) {
               case 0:
                  var57 = 28;
                  break;
               case 1:
                  var57 = 36;
                  break;
               case 2:
                  var57 = 62;
                  break;
               case 3:
                  var57 = 21;
                  break;
               case 4:
                  var57 = 67;
                  break;
               case 5:
                  var57 = 9;
                  break;
               default:
                  var57 = 13;
            }
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22609;
      if (i[var3] == null) {
         i[var3] = new Integer((int)(e[var3] ^ var1));
      }

      return i[var3];
   }
}
