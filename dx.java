import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class dx extends d1 {
   private Vector u;
   public String y = "";
   private Vector m = new Vector();
   private int Z = 0;
   private int q;
   private int i;
   private int t;
   private int P;
   public boolean r = false;
   private int D = 0;
   private int b = 0;
   private final int T;
   private int O;
   private int e = 0;
   private int o = 0;
   private int I;
   public static t v;
   private long k = b(27308, 2266979130510141481L);
   public long h;
   private long S;
   private int Q = 0;
   private static long K;
   private static final String[] a;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] f;
   private static final Long[] l;

   public dx() {
      this.T = _9.z;
   }

   public final void k(String var1, li var2, Vector var3) {
      if (dj.k) {
         dj.n().V();
      }

      String[] var5 = a;
      if (var1.indexOf(var5[3]) != -1) {
         s9.j().X();
      }

      if (!var1.equals(cx.Bw) || System.currentTimeMillis() - K >= b(24437, 7531799909686435313L)) {
         var5 = a;
         if (var1.indexOf(var5[4]) != -1) {
            K = System.currentTimeMillis();
         }

         var5 = a;
         if (var1.indexOf(var5[5]) != -1) {
            for(int var4 = 0; var4 < 40; ++var4) {
               StringBuffer var10001 = new StringBuffer();
               var5 = a;
               if (var1.indexOf(var10001.append(var5[1]).append(var4).toString()) != -1) {
                  eu.v().F(var4);
               }
            }
         }

         var5 = a;
         if (var1.indexOf(var5[2]) != -1) {
            for(int var8 = 1; var8 < 40; var8 += 5) {
               if (var1.indexOf(a[0] + var8) != -1) {
                  eu.v().s(var8);
               }
            }
         }

         this.I = _j.i;
         this.r = false;
         this.y = var1;
         super.g = var2;
         this.Z = 0;
         this.m = var3;
         if (var3 != null) {
            li var9 = (li)var3.elementAt(this.Z);
            super.g = var9;
            if (var9 != null) {
               super.g.s = var9.s;
               super.g.I = var9.I;
               super.g.j = var9.j;
            }

            this.Q = 0;

            for(int var6 = 0; var6 < var3.size(); ++var6) {
               var2 = (li)var3.elementAt(var6);
               if (vo.S.Q(var2.R) > this.Q) {
                  this.Q = vo.S.Q(var2.R) + (vo.K ? this.q / 3 : 0);
               }
            }
         } else {
            this.S = System.currentTimeMillis() / b(29634, 6775063252241903941L);
         }

         this.b = 0;
         if (this.m != null) {
            this.b = this.m.size();
         }

         this.D = 0;
         this.k = b(4329, 9099863169748472426L);
         this.P();
         vo.Gs = vo.Gv;
      }

   }

   public final void P() {
      this.q = vo.N - 80;
      if (vo.N < 200) {
         this.q = vo.N - 40;
         if (vo.N <= 128) {
            this.q = vo.N - 10;
         }
      }

      if (this.y.equals(cx.p)) {
         this.q = vo.f;
      }

      this.u = vo.a.z(this.y, this.q - 16);
      this.i = this.u.size() * this.T + 20;
      this.O = 0;
      if (super.g != null) {
         this.i = this.i + this.I + 15 * _9.j;
         this.O = this.O + this.I + 15 * _9.j;
      }

      if (this.i < this.I * 3 + (_9.j - 1) * 15) {
         this.i = this.I * 3 + (_9.j - 1) * 15;
      }

      this.t = vo.f - this.q / 2;
      this.P = vo.T - vo.y - this.i - 10;
   }

   public final void i(boolean var1) {
      this.r = var1;
      this.U();
      this.h = (long)vo.I();
   }

   public void U() {
      this.i = this.u.size() * this.T + 20;
      this.O = 0;
      if (super.g != null) {
         this.i = this.i + this.I + 15 * _9.j;
         this.O = this.O + this.I + 15 * _9.j;
      }

      if (this.r) {
         this.i = this.i + 25 * _9.j + 4;
         this.O = this.O + 25 * _9.j + 4;
      }

      int var1 = this.I * 3 + (_9.j - 1) * 15;
      if (this.i < var1) {
         this.i = var1;
      }

      this.P = vo.T - vo.y - this.i - 10;
   }

   public final void y(Graphics var1) {
      boolean var2 = _j.R();
      vo.U(var1);
      if (System.currentTimeMillis() / b(17831, 8087807669632911142L) - this.S >= b(11535, 5307500357624901513L)) {
         vo.GU.M(var1, this.t, this.P, this.q, this.i, w1.H[0], w1.H[1], 0);
         if (super.g != null) {
            w1.f(this.t + 1, this.P + this.i - (this.I + 15 * _9.j - 4), this.q - 2, this.I, a(5522, 4729880057032195545L), var1);
         }

         if (this.r) {
            v.H(this.D, this.t + this.q / 2, this.P + 4 + (this.i - this.O) / 2 + this.u.size() * _9.z / 2 + (this.i - (4 + (this.i - this.O) / 2 + this.u.size() * _9.z / 2)) / 2, 0, 3, var1);
         }

         label47: {
            if (this.b > 0) {
               li var3 = (li)this.m.elementAt(this.Z);
               vo.S.R(var1, var3.R, vo.f, this.P + this.i - (this.I + 15 * _9.j - 4) + this.I / 2 - _9.U / 2, 2);
               if (this.b > 1) {
                  vo.GU.i(var1, vo.f - this.Q / 2 - 11, (vo.O != 2 ? _9.U / 2 : 0) + this.P + this.i - (this.I + 15 * _9.j - 4) + _j.i / 2 + 1 + (vo.O == 1 ? -7 : 0) + (vo.O == 0 ? -3 : 0), 17 + this.Q, this.e / 3, this.o / 3);
               }

               if (!var2) {
                  break label47;
               }
            }

            if (super.g != null) {
               vo.S.R(var1, super.g.R, vo.f, this.P + this.i - (this.I + 15 * _9.j - 4) + this.I / 2 - _9.U / 2, 2);
            }
         }

         int var4 = 0;

         while(var4 < this.u.size()) {
            vo.a.R(var1, (String)this.u.elementAt(var4), vo.f, this.P + 4 + (this.i - this.O) / 2 - this.u.size() * _9.z / 2 + var4 * _9.z, 2);
            ++var4;
            if (var2) {
               break;
            }
         }
      }

   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case -2:
            d9.P().W();
            return;
         case -1:
            this.r = false;
            vo.Gs = null;
            return;
         default:
            vo.GB.K(var1, var2);
      }
   }

   private void Y(int var1) {
      if (this.b > 0) {
         this.Z += var1;
         if (this.Z < 0) {
            this.Z = this.b - 1;
         }

         if (this.Z >= this.b) {
            this.Z = 0;
         }

         li var2 = (li)this.m.elementAt(this.Z);
         super.g = var2;
      }

   }

   public final void l() {
      boolean var1 = _j.R();
      if (this.r) {
         ++this.D;
         if (this.D >= 8) {
            this.D = 0;
         }

         if ((long)vo.I() - this.h > b(13132, 8158943971811406286L)) {
            String var2 = "";
            int var3 = 0;

            String var10000;
            label86: {
               while(var3 < this.u.size()) {
                  var10000 = var2 + (String)this.u.elementAt(var3) + " ";
                  if (var1) {
                     break label86;
                  }

                  var2 = var10000;
                  ++var3;
                  if (var1) {
                     break;
                  }
               }

               var10000 = var2;
            }

            vo.U(var10000, -2, (_9)null);
         }
      }

      if (this.k != b(27308, 2266979130510141481L) && System.currentTimeMillis() / b(17831, 8087807669632911142L) - this.k > 0L) {
         vo.Gw[5] = true;
      }

      if (this.e > 0) {
         --this.e;
      }

      if (this.o > 0) {
         --this.o;
      }

      label72: {
         if (vo.g(4)) {
            this.Y(-1);
            this.e = a(21938, 2307304344536186363L);
            if (!var1) {
               break label72;
            }
         }

         if (vo.g(6)) {
            this.Y(1);
            this.o = a(16064, 322978257336702600L);
         }
      }

      if (vo.G8) {
         label96: {
            int var4;
            label65: {
               var4 = 0;
               if (this.m != null && this.m.size() > 0) {
                  li var6 = (li)this.m.elementAt(this.Z);
                  var4 = vo.S.Q(var6.R) + 20;
                  if (!var1) {
                     break label65;
                  }
               }

               if (super.g != null) {
                  var4 = vo.S.Q(super.g.R) + 20;
               }
            }

            label97: {
               var4 *= _9.j;
               if (super.g != null && vo.S(vo.f - var4 / 2, this.P + this.i - (this.I + 18 * _9.j - 4), var4, this.I)) {
                  vo.p();
                  this.A(super.g);
                  if (!var1) {
                     break label97;
                  }
               }

               if (!vo.S(this.t + 1, this.P + this.i - (this.I + 18 * _9.j - 4), this.q - 2, this.I)) {
                  break label96;
               }

               int var7;
               if ((var7 = vo.f - vo.u) > var4 / 2) {
                  this.Y(-1);
                  this.e = a(16064, 322978257336702600L);
                  if (!var1) {
                     break label97;
                  }
               }

               if (var7 < -var4 / 2) {
                  this.Y(1);
                  this.o = a(16064, 322978257336702600L);
               }
            }

            vo.G8 = false;
         }
      }

      super.l();
   }

   static {
      String[] var21 = new String[6];
      int var19 = 0;
      String var18 = "5Ẻ*\u0016ẅR\u0019\u0004\"ỴzU!\u0003ỰdUCÑ\u0019,$ớ\u001b\u0000LÛ/6*\u0016ẅR\u00193ǡƫ\u001bG\u0002W)±*\u0001ị\u000eẖ8*ŤửA\u0019%Ế*\u0019IụL";
      int var20 = "5Ẻ*\u0016ẅR\u0019\u0004\"ỴzU!\u0003ỰdUCÑ\u0019,$ớ\u001b\u0000LÛ/6*\u0016ẅR\u00193ǡƫ\u001bG\u0002W)±*\u0001ị\u000eẖ8*ŤửA\u0019%Ế*\u0019IụL".length();
      char var17 = 7;
      int var25 = -1;

      label83:
      while(true) {
         byte var10000 = 47;
         ++var25;
         String var10001 = var18.substring(var25, var25 + var17);
         byte var10002 = -1;

         while(true) {
            label78: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               byte var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label78;
                  }

                  var67 = var49;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var76 = var67[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var76 = 110;
                        break;
                     case 1:
                        var76 = 126;
                        break;
                     case 2:
                        var76 = 37;
                        break;
                     case 3:
                        var76 = 90;
                        break;
                     case 4:
                        var76 = 15;
                        break;
                     case 5:
                        var76 = 13;
                        break;
                     default:
                        var76 = 22;
                  }

                  var67[var10006] = (char)(var76 ^ var10004 ^ var76);
                  ++var22;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var10004 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var10004 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var63 = new String(var43);
            switch (var10002) {
               case 0:
                  var21[var19++] = var63;
                  if ((var25 += var17) >= var20) {
                     a = var21;
                     long var8 = 7525816835017061520L;
                     long[] var14 = new long[3];
                     int var11 = 0;
                     String var12 = "CéÜì\u0013\u0013Énö\u0093þ3=b\"\u001d\fz4\b¢¯ò ";
                     int var13 = "CéÜì\u0013\u0013Énö\u0093þ3=b\"\u001d\fz4\b¢¯ò ".length();
                     int var10 = 0;

                     do {
                        int var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10).getBytes("ISO-8859-1");
                        var34 = var11++;
                        long var64 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var8;
                        boolean var54 = true;
                        var14[var34] = var64;
                     } while(var10 < var13);

                     c = var14;
                     d = new Integer[3];
                     long var0 = 1099967268491714156L;
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "QF\u0002FÏ¯/MFëÙ\u0013j|ñàïÉÌ\u001aû¹IºgÅ\u008a{Ç,\u0088%\u008eõ\u0014Î\u0019z3ù";
                     int var5 = "QF\u0002FÏ¯/MFëÙ\u0013j|ñàïÉÌ\u001aû¹IºgÅ\u008a{Ç,\u0088%\u008eõ\u0014Î\u0019z3ù".length();
                     int var2 = 0;

                     label49:
                     while(true) {
                        int var36 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                        long[] var27 = var6;
                        var36 = var3++;
                        long var46 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while(true) {
                           long var66 = var46 ^ var0;
                           switch (var55) {
                              case 0:
                                 var27[var36] = var66;
                                 if (var2 >= var5) {
                                    f = var6;
                                    l = new Long[7];
                                    return;
                                 }
                                 break;
                              default:
                                 var27[var36] = var66;
                                 if (var2 < var5) {
                                    continue label49;
                                 }

                                 var4 = "~yº7a#o¼\u007f~t^g'\u0019.";
                                 var5 = "~yº7a#o¼\u007f~t^g'\u0019.".length();
                                 var2 = 0;
                           }

                           var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var27 = var6;
                           var36 = var3++;
                           var46 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var63;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label83;
                  }

                  var18 = "Nẝ\t8ŜŌ:K\u001c\tpỠ?tZÜ\b89'´BTGh%ẞ\u0019ļỿGv¯!3\f_Ểhm#¾B\u001c\u0015ƨǬ!3\f_Ểh";
                  var20 = "Nẝ\t8ŜŌ:K\u001c\tpỠ?tZÜ\b89'´BTGh%ẞ\u0019ļỿGv¯!3\f_Ểhm#¾B\u001c\u0015ƨǬ!3\f_Ểh".length();
                  var17 = 27;
                  var25 = -1;
            }

            var10000 = 66;
            ++var25;
            var10001 = var18.substring(var25, var25 + var17);
            var10002 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10313;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return d[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 647) & 32767;
      if (l[var3] == null) {
         l[var3] = new Long(f[var3] ^ var1);
      }

      return l[var3];
   }
}
