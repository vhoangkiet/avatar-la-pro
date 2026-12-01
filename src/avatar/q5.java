package avatar;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

public final class q5 {
   public int R;
   public int t;
   public int D;
   public final int A;
   private boolean p;
   public boolean E = true;
   private static final int[] w;
   public static int M;
   private static final String[] s;
   private static final String[] T;
   private static final String[] f;
   private String v = "";
   private String g = "";
   public String I = "";
   public int n = 0;
   public int K = 0;
   private int Q = a(26549, 6822025054248970458L);
   public int C = 0;
   private static int a;
   public int u = 0;
   private int m = 0;
   public int h = a(21470, 3629940451368410296L);
   private int L = 0;
   public static boolean W;
   public static int i;
   public static int d;
   public static final String[] o;
   private static int S;
   private static int U;
   private final li X;
   public String F = "";
   public static t x;
   private static Canvas P;
   public static hm y;
   private int O = -1;
   private int H = 0;
   private int b = 0;
   private long J = 0L;
   private boolean G = false;
   private static final int[][] z;
   private static final String[] e;
   private static final long[] c;
   private static final Integer[] j;
   private static final long[] k;
   private static final Long[] l;

   public static void L(int var0) {
      if (var0 == 1) {
         s[0] = "0";
         String[] var2 = e;
         s[10] = var2[33];
         s[11] = "#";
         S = a(28258, 5737423286401638663L);
         U = a(22889, 6306641422297863687L);
      } else if (var0 == 0) {
         String[] var1 = e;
         s[0] = var1[0];
         s[10] = "*";
         s[11] = "#";
         S = a(21533, 1965950947597491068L);
         U = a(3837, 5170786147350790549L);
      } else {
         if (var0 == 2) {
            s[0] = "0";
            s[10] = "*";
            s[11] = e[1];
            S = a(3837, 5170786147350790549L);
            U = a(21533, 1965950947597491068L);
         }

      }
   }

   public final void F(boolean var1) {
      if (this.p != var1) {
         i = 0;
      }

      a = a(5999, 5444180842891139076L);
      d = vo.I();
      this.p = var1;
   }

   public final li c() {
      y = this.X.s;
      return vo.O == 0 ? this.X : null;
   }

   public static void h(boolean var0) {
      W = var0;
      vo.a.Q(e[41]);
   }

   public q5() {
      this.v = "";
      M = _9.z + 1;
      this.X = new li(cx.Ju, new td(this));
      if (P == null) {
         P = vo.n;
      }

      this.F(false);
      this.A = x.R;
   }

   public final void U() {
      if (this.n > 0 && this.v.length() > 0) {
         this.v = this.v.substring(0, this.n - 1) + this.v.substring(this.n, this.v.length());
         --this.n;
         this.O(0);
         this.F();
      }

   }

   private void O(int var1) {
      if (this.L == 2) {
         this.I = this.g;
      } else {
         this.I = this.v;
      }

      int var2 = vo.a.Q(this.I.substring(0, this.n));
      if (var1 == -1) {
         if (var2 + this.C < 15 && this.n > 0 && this.n < this.I.length()) {
            this.C += vo.a.Q(this.I.substring(this.n, this.n + 1));
         }
      } else if (var1 == 1) {
         if (var2 + this.C > this.D - 25 && this.n < this.I.length() && this.n > 0) {
            this.C -= vo.a.Q(this.I.substring(this.n - 1, this.n));
         }
      } else {
         this.C = -(var2 - (this.D - 12));
      }

      if (this.C > 0) {
         this.C = 0;
      } else {
         if (this.C < 0) {
            var1 = vo.a.Q(this.I) - (this.D - 12);
            if (this.C < -var1) {
               this.C = -var1;
            }
         }

      }
   }

   private void k(int var1) {
      if ((this.L != 2 && this.L != 3 || var1 >= 48 && var1 <= 57 || var1 >= 65 && var1 <= 90 || var1 >= 97 && var1 <= 122) && this.v.length() < this.Q) {
         String var2 = this.v.substring(0, this.n) + (char)var1;
         if (this.n < this.v.length()) {
            var2 = var2 + this.v.substring(this.n, this.v.length());
         }

         this.v = var2;
         ++this.n;
         this.F();
         this.O(0);
      }

   }

   public static void X() {
      if (++i > 3) {
         i = 0;
      }

      a = S;
      d = vo.I();
   }

   private void Z(int var1) {
      boolean var2 = _j.R();
      if (this.L != 0 && this.L != 2 && this.L != 3) {
         if (this.L == 1) {
            this.k(var1);
            this.u = 1;
            return;
         }
      } else {
         int var3;
         String[] var4;
         label145: {
            var3 = var1;
            if (vo.F) {
               var4 = f;
               if (!var2) {
                  break label145;
               }
            }

            if (this.L != 2 && this.L != 3) {
               var4 = s;
               if (!var2) {
                  break label145;
               }
            }

            var4 = T;
         }

         if (vo.F) {
            int var5 = 0;

            label125:
            do {
               int var10000 = var5;

               label122:
               while(true) {
                  label111: {
                     if (var10000 >= z.length) {
                        var10000 = -1;
                        if (var2) {
                           break label111;
                        }

                        var1 = -1;
                        if (!var2) {
                           break label125;
                        }
                     }

                     var10000 = 0;
                  }

                  var3 = var10000;

                  while(true) {
                     if (var3 >= z[var5].length) {
                        break label122;
                     }

                     var10000 = z[var5][var3];
                     if (var2) {
                        break;
                     }

                     if (var10000 == var1) {
                        var1 = var5 + 48;
                        if (!var2) {
                           break label125;
                        }
                     }

                     ++var3;
                     if (var2) {
                        break label122;
                     }
                  }
               }

               ++var5;
            } while(!var2);

            var3 = var1;
            if (var1 == -1) {
               return;
            }
         }

         if (var3 == a) {
            char var10;
            label152: {
               this.m = (this.m + 1) % var4[var3 - 48].length();
               var10 = var4[var3 - 48].charAt(this.m);
               if (i == 0) {
                  var10 = Character.toLowerCase(var10);
                  if (!var2) {
                     break label152;
                  }
               }

               if (i == 1) {
                  var10 = Character.toUpperCase(var10);
                  if (!var2) {
                     break label152;
                  }
               }

               if (i == 2) {
                  var10 = Character.toUpperCase(var10);
                  if (!var2) {
                     break label152;
                  }
               }

               var10 = var4[var3 - 48].charAt(var4[var3 - 48].length() - 1);
            }

            String var7 = this.v.substring(0, this.n - 1) + var10;
            if (this.n < this.v.length()) {
               var7 = var7 + this.v.substring(this.n, this.v.length());
            }

            this.v = var7;
            this.u = w[1];
            this.F();
         } else if (this.v.length() < this.Q) {
            if (i == 1 && a != -1984) {
               i = 0;
            }

            char var9;
            label153: {
               this.m = 0;
               var9 = var4[var3 - 48].charAt(this.m);
               if (i == 0) {
                  var9 = Character.toLowerCase(var9);
                  if (!var2) {
                     break label153;
                  }
               }

               if (i == 1) {
                  var9 = Character.toUpperCase(var9);
                  if (!var2) {
                     break label153;
                  }
               }

               if (i == 2) {
                  var9 = Character.toUpperCase(var9);
                  if (!var2) {
                     break label153;
                  }
               }

               var9 = var4[var3 - 48].charAt(var4[var3 - 48].length() - 1);
            }

            String var6 = this.v.substring(0, this.n) + var9;
            if (this.n < this.v.length()) {
               var6 = var6 + this.v.substring(this.n, this.v.length());
            }

            this.v = var6;
            this.u = w[1];
            ++this.n;
            this.F();
            this.O(0);
         }

         a = var3;
      }

   }

   public final boolean f(int var1) {
      if (vo.F) {
         if (var1 == 8 || var1 == 127) {
            this.U();
         }
      } else if (var1 == 8 || var1 == -8 || var1 == 204) {
         this.U();
         return true;
      }

      if (!vo.F && var1 >= 65 && var1 <= 122) {
         W = true;
      }

      if (W && !vo.F) {
         if (var1 == 45) {
            if (var1 == a && this.u < w[1]) {
               this.v = this.v.substring(0, this.n - 1) + '_';
               this.I = this.v;
               this.F();
               this.O(0);
               a = a(22897, 6727090381145478685L);
               return false;
            }

            a = a(18200, 8390711804575811698L);
         }

         if (var1 >= 32) {
            this.k(var1);
            return false;
         }
      }

      if (!W && var1 == S) {
         X();
         this.u = 1;
         a = var1;
         return false;
      } else if (var1 == U && this.L == 0) {
         this.i();
         return false;
      } else {
         if (var1 == 42) {
            var1 = 58;
         }

         if (var1 == 35) {
            var1 = 59;
         }

         if (vo.F && var1 >= 48) {
            if (W) {
               this.k(var1);
               this.u = 1;
            } else {
               this.Z(var1);
            }
         } else if (var1 >= 48 && var1 <= 59) {
            this.Z(var1);
         } else {
            this.m = 0;
            a = a(5999, 5444180842891139076L);
            if (var1 == 14) {
               if (this.n > 0) {
                  --this.n;
                  this.O(0);
                  this.h = a(18784, 7417660812206016009L);
                  return false;
               }
            } else if (var1 == 15) {
               if (this.n < this.v.length()) {
                  ++this.n;
                  this.O(0);
                  this.h = a(21470, 3629940451368410296L);
                  return false;
               }
            } else {
               if (var1 == 19) {
                  this.U();
                  return false;
               }

               a = var1;
            }
         }

         return true;
      }
   }

   private void i() {
      this.J = System.currentTimeMillis() / b(7742, 1748696169539561137L);
      if (this.O != -1) {
         ++this.b;
         if (this.b >= 6) {
            this.b = 0;
         }

         String var6 = this.v.substring(0, this.O);
         String var7 = this.v.substring(this.O + 1);
         String[] var9 = e;
         String var8 = var9[40].substring(this.H + this.b, this.H + this.b + 1);
         this.v = var6 + var8 + var7;
      } else {
         for(int var1 = this.n; var1 > 0; --var1) {
            char var2 = this.v.charAt(var1 - 1);
            int var3 = 0;

            while(true) {
               String[] var5 = e;
               if (var3 >= var5[27].length()) {
                  break;
               }

               char var4 = var5[27].charAt(var3);
               if (var2 == var4) {
                  this.H = var3;
                  this.b = 0;
                  this.O = var1 - 1;
                  return;
               }

               ++var3;
            }
         }

         this.O = -1;
      }
   }

   public final void f(Graphics var1) {
      boolean var2 = this.p;
      if (this.L == 2) {
         this.I = this.g;
      } else {
         this.I = this.v;
      }

      int var3 = var1.getClipX();
      int var4 = var1.getClipY();
      int var5 = var3 + var1.getClipWidth();
      int var6 = var4 + var1.getClipHeight();
      int var7 = vo.N + 20;
      if (var5 > var7) {
         var5 = var7;
      }

      if (var6 > vo.m) {
         var6 = vo.m;
      }

      var5 -= var3 < 0 ? 0 : var3;
      var6 -= var4 < 0 ? 0 : var4;
      var1.setClip(var3 < 0 ? 0 : var3, var4 < 0 ? 0 : var4, var5, var6);
      var1.setColor(a(3241, 7263731933310698445L));
      vo.GU.Z(var1, this.R, this.t, this.D, this.A, this, var2);
   }

   public final boolean m() {
      return this.p;
   }

   private void F() {
      if (this.L == 2) {
         this.g = "";

         for(int var1 = 0; var1 < this.v.length(); ++var1) {
            this.g = this.g + "*";
         }

         if (this.u > 0 && this.n > 0) {
            this.g = this.g.substring(0, this.n - 1) + this.v.charAt(this.n - 1) + this.g.substring(this.n, this.g.length());
         }
      }

   }

   public final void j() {
      ++this.K;
      if (this.u > 0) {
         --this.u;
         if (this.u == 0 || i > 2) {
            this.m = 0;
            if (this.p && i == 1 && a != S) {
               i = 0;
            }

            a = a(5999, 5444180842891139076L);
            this.F();
         }
      }

      if (this.h > 0) {
         --this.h;
      }

      if (vo.r && vo.j == null && vo.r && vo.S(0, 0, vo.N, vo.m - vo.y / 2)) {
         if (vo.S(this.R, this.t - 6, this.D, this.A + 12)) {
            if (!this.p) {
               this.p = true;
            } else {
               if (!_v.P) {
                  this.G = true;
                  _v.P = true;
                  vo.n.f();
               }

               vo.g.o = true;
            }
         } else {
            if (this.G) {
               _v.P = false;
               vo.n.f();
               this.G = false;
            }

            if (this.E) {
               this.p = false;
            }
         }
      }

      if (this.O != -1 && System.currentTimeMillis() / b(23601, 8036808770190353599L) - this.J > b(14099, 2434694299610042270L)) {
         this.O = -1;
      }

      if (this.p && vo.Gs == null) {
         if (vo.Gw[4]) {
            if (this.L != 2) {
               --this.n;
               if (this.n < 0) {
                  this.n = 0;
               }

               this.O(-1);
            }

            vo.Gw[4] = false;
            return;
         }

         if (vo.Gw[6]) {
            if (this.L != 2) {
               ++this.n;
               if (this.n > this.v.length()) {
                  this.n = this.v.length();
               }

               this.O(1);
            }

            vo.Gw[6] = false;
         }
      }

   }

   public final String L() {
      return this.v;
   }

   public final void M(String var1) {
      if (var1 != null) {
         a = a(5999, 5444180842891139076L);
         this.u = 0;
         this.m = 0;
         this.v = var1;
         this.I = var1;
         this.F();
         this.n = var1.length();
         this.O(0);
      }

   }

   public final void z() {
      this.Q = a(4020, 5545975179202543833L);
   }

   public final void c(int var1) {
      this.L = var1;
   }

   static boolean J(q5 var0) {
      return var0.p;
   }

   static {
      String[] var21 = new String[]{
         " 0", // [0]
         " #", // [1]
         "Abc", // [2]
         "abc2âă", // [3]
         "wxyz9", // [4]
         "pqrs7", // [5]
         "cv7", // [6]
         "zx", // [7]
         "ui3", // [8]
         "mno6", // [9]
         "ty2", // [10]
         "tuv8", // [11]
         "ghi4", // [12]
         "m9", // [13]
         "gh5", // [14]
         "er1", // [15]
         ".,@?!_1\"/$-():*+<=>;%&~#%^&*{}[];'/1", // [16]
         "abc", // [17]
         "123", // [18]
         "jk6", // [19]
         "def3đê", // [20]
         "bn8", // [21]
         "df4", // [22]
         "mno6ôơ", // [23]
         "jkl5", // [24]
         " 0", // [25]
         "ghi4", // [26]
         "aáàảãạâấầẩẫậăắằẳẵặeéèẻẽẹêếềểễệiíìỉĩịoóòỏõọôốồổỗộơớờởỡợuúùủũụưứừửữựyýỳỷỹỵ", // [27]
         "op.", // [28]
         "abc2", // [29]
         "as?", // [30]
         "jkl5", // [31]
         "tuv8ư", // [32]
         " *", // [33]
         "pqrs7", // [34]
         "l,", // [35]
         "wxyz9", // [36]
         "qw!", // [37]
         "def3", // [38]
         "ABC", // [39]
         "aáàảãạâấầẩẫậăắằẳẵặeéèẻẽẹêếềểễệiíìỉĩịoóòỏõọôốồổỗộơớờởỡợuúùủũụưứừửữựyýỳỷỹỵ", // [40]
         "ABC" // [41]
      };
      e = var21;
      long var8 = 7898166471663699388L;
      long[] var14 = new long[13];
      int var11 = 0;
      String var12 = "lYÝÓáê\u0005M?Í´dë\u008a+á\u0011\u0016»ê/9l\u0092\u0099#¦Rí¾S\u00918È\u001d\u001a\u0007\u008aC¿çËêÍª0\u0084\u0003¯S/Ùf\u0016åø-\u0003ß\u008cd\u0001MãðRå+øld\u0098²,~\u0087\u0014¸q\u0006¿\u0014Ú\u000b \u0002\u009eµ";
      int var13 = "lYÝÓáê\u0005M?Í´dë\u008a+á\u0011\u0016»ê/9l\u0092\u0099#¦Rí¾S\u00918È\u001d\u001a\u0007\u008aC¿çËêÍª0\u0084\u0003¯S/Ùf\u0016åø-\u0003ß\u008cd\u0001MãðRå+øld\u0098²,~\u0087\u0014¸q\u0006¿\u0014Ú\u000b \u0002\u009eµ".length();
      int var10 = 0;

      label53:
      while(true) {
         int var35 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var35, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var28 = var14;
         var35 = var11++;
         long var47 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
         byte var56 = -1;

         while(true) {
            long var67 = var47 ^ var8;
            switch (var56) {
               case 0:
                  var28[var35] = var67;
                  if (var10 >= var13) {
                     c = var14;
                     j = new Integer[13];
                     long var0 = 3996309783970417507L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "/1#u\u0088\u0084m¶XýÄmß\t/¸\u0016¼{\u0003Ý\u0015Dø";
                     int var5 = "/1#u\u0088\u0084m¶XýÄmß\t/¸\u0016¼{\u0003Ý\u0015Dø".length();
                     int var2 = 0;

                     do {
                        var35 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var35, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var35 = var3++;
                        var67 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        var56 = -1;
                        var6[var35] = var67;
                     } while(var2 < var5);

                     k = var6;
                     l = new Long[3];
                     w = new int[]{18, 14, 11, 9, 6, 4, 2};
                     M = 0;
                     String[] var49 = new String[12];
                     String[] var26 = e;
                     var49[0] = var26[25];
                     var49[1] = var26[16];
                     var49[2] = var26[3];
                     var49[3] = var26[20];
                     var49[4] = var26[12];
                     var49[5] = var26[31];
                     var49[6] = var26[23];
                     var49[7] = var26[5];
                     var49[8] = var26[32];
                     var49[9] = var26[4];
                     var49[10] = "*";
                     var49[11] = "#";
                     s = var49;
                     T = new String[]{"0", "1", var26[29], var26[38], var26[26], var26[24], var26[9], var26[34], var26[11], var26[36], "0", "0"};
                     f = new String[]{var26[0], var26[15], var26[10], var26[8], var26[22], var26[14], var26[19], var26[6], var26[21], var26[13], "0", "0", var26[37], var26[30], var26[7], var26[28], var26[35]};
                     a = a(5999, 5444180842891139076L);
                     i = 0;
                     o = new String[]{var26[17], var26[2], var26[39], var26[18]};
                     S = a(5221, 6693607471294503682L);
                     z = new int[][]{{32, 48}, {49, 69}, {50, 84}, {51, 85}, {52, 68}, {53, 71}, {54, 74}, {55, 67}, {56, 66}, {57, 77}, {42, 128}, {35, 137}, {33, 113}, {63, 97}, {64, 121, 122}, {46, 111}, {44, 108}};
                     break label53;
                  }
                  break;
               default:
                  var28[var35] = var67;
                  if (var10 < var13) {
                     continue label53;
                  }

                  var12 = "\u008fò¢\u0016ÿÈÙ\u000ezÔ\u0085\\Í\u000e^ã";
                  var13 = "\u008fò¢\u0016ÿÈÙ\u000ezÔ\u0085\\Í\u000e^ã".length();
                  var10 = 0;
            }

            var35 = var10;
            var10 += 8;
            var15 = var12.substring(var35, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var28 = var14;
            var35 = var11++;
            var47 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
            var56 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20333;
      if (j[var3] == null) {
         j[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return j[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30863) & 32767;
      if (l[var3] == null) {
         l[var3] = new Long(k[var3] ^ var1);
      }

      return l[var3];
   }
}
