import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class _x extends _m {
   private final int H;
   private final int c;
   private final int I;
   private final int v;
   private final int L;
   private final int R;
   private final int G;
   private final int k;
   private final int d;
   private int h;
   public static t r;
   private Vector E = new Vector();
   private int Q = 0;
   private int s;
   private int T;
   private int n;
   private boolean q = false;
   private boolean K = false;
   private long t;
   private long a;
   private long y;
   private int x;
   private int l;
   private int e;
   private int m;
   private int D;
   private static final long[] b;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] o;

   public _x() {
      this.I = 200 * _9.j;
      this.v = 190 * _9.j;
      this.H = (vo.N - this.I) / 2;
      this.c = (vo.m - this.v) / 2;
      this.R = 70 * _9.j;
      this.G = 120 * _9.j;
      this.L = this.I - this.G - 12 * _9.j;
      this.d = 30 * _9.j;
      this.k = this.d * 3 + 20 * _9.j;
      super.g = new li(cx.dZ, 0, this);
      super.J = new li(cx.dp, 1, this);
   }

   public final void d(int var1) {
      switch (var1) {
         case 0:
            this.W();
            return;
         case 1:
            vo.j = null;
         default:
      }
   }

   public final void i() {
      if (this.T > 0) {
         --this.T;
         if (this.T == 0) {
            this.W();
         }
      }

      if (this.x != 0) {
         if (this.e < 0 || this.e > 0) {
            this.x -= this.x / 4;
            this.e += this.x / 20;
            if (this.x / 10 <= 1) {
               this.x = 0;
            }
         }

         if (this.e < 0) {
            if (this.e < -this.k / 2) {
               this.e = -this.k / 2;
               this.l = 0;
               this.x = 0;
            }
         } else if (this.e > 0) {
            if (this.e < 0 + this.k / 2) {
               this.e = 0 + this.k / 2;
               this.l = 0;
               this.x = 0;
            }
         } else {
            this.e += this.x / 10;
         }

         this.l = this.e;
         this.x -= this.x / 10;
         if (this.x / 10 == 0) {
            this.x = 0;
         }
      } else if (this.e < 0) {
         this.l = 0;
      } else if (this.e > 0) {
         this.l = 0;
      }

      if (this.e != this.l) {
         this.D = this.l - this.e << 2;
         this.m += this.D;
         this.e += this.m >> 4;
         this.m &= 15;
      }

   }

   public final void l() {
      super.l();
      ++this.a;
      boolean var1 = false;
      if (vo.g(2)) {
         --this.h;
         if (this.h < 0) {
            this.h = this.E.size() - 1;
         }

         var1 = true;
      } else if (vo.g(8)) {
         ++this.h;
         if (this.h >= this.E.size()) {
            this.h = 0;
         }

         var1 = true;
      }

      if (vo.r) {
         this.n = vo.GR;
         this.K = false;
         if (vo.g(this.H + this.L, this.c + this.R, this.G, this.k)) {
            if (this.x != 0) {
               this.K = true;
            }

            vo.r = false;
            this.Q = this.l;
            this.t = this.a;
            this.q = true;
         }
      }

      if (this.q) {
         int var2 = this.n - vo.D;
         this.n = vo.D;
         long var3 = this.a - this.t;
         if (vo.W) {
            if (this.a % b(25736, 4705523879957740485L) == 0L) {
               this.s = vo.D;
               this.y = this.a;
            }

            this.x = 0;
            if (Math.abs(var2) < 10 * _9.j) {
               int var5 = this.c + this.R + 10 * _9.j;
               int var6;
               if ((var6 = (this.l + vo.D - var5) / this.d) >= 0 && var6 < this.E.size()) {
                  this.h = var6;
               }
            }

            if (tn.h(vo.Z()) >= 10 * _9.j) {
               super.B = true;
            } else if (var3 > b(24807, 6891153427534528427L) && var3 < b(21006, 8462363057590537536L)) {
               int var7 = this.c + this.R + 10 * _9.j;
               int var9;
               if ((var9 = (this.l + vo.D - var7) / this.d) >= 0 && var9 < this.E.size() && !this.K) {
                  super.B = false;
               }
            }

            if (this.l < 0 || this.l > 0) {
               this.l = this.Q + var2 / 2;
               this.Q = this.l;
            }

            this.e = this.l;
         }

         if (vo.G8 && vo.g(this.H, this.c, this.I, this.v)) {
            this.K = false;
            int var8 = (int)(this.a - this.y);
            int var10;
            if (tn.h(var10 = this.s - vo.D) > 40 && var8 < 10 && this.l > 0 && this.l < 0) {
               this.x = var10 / var8 * 10;
            }

            this.y = b(7908, 3241840901816074670L);
            if (Math.abs(var2) < 10 * _9.j) {
               if (var3 <= b(8166, 940254808633688233L)) {
                  super.B = false;
                  this.T = a(1261, 2155430186889567729L);
               } else if (!super.B) {
                  this.W();
               }
            }

            this.q = false;
            vo.G8 = false;
         }
      } else if (vo.G8 && !vo.g(this.H, this.c, this.I, this.v)) {
         vo.G8 = false;
         vo.j = null;
      }

      if (var1) {
         this.l = this.h * this.d - this.k / 2 + this.d / 2;
         if (this.l > 0) {
            this.l = 0;
            return;
         }

         if (this.l < 0) {
            this.l = 0;
         }
      }

   }

   private void W() {
      if (!((Object[])null)[this.h]) {
         vo.j = null;
      } else {
         vo.e();
      }

      ((li)this.E.elementAt(this.h)).r();
   }

   public final void y(Graphics var1) {
      vo.U(var1);
      boolean var10000 = _j.R();
      vo.GU.b(var1, this.H, this.c, this.I, this.v, 0);
      boolean var2 = var10000;
      var1.translate(this.H, this.c);
      var1.setColor(a(16862, 379883321116137665L));
      var1.fillRect(12 * _9.j, 12 * _9.j, this.I - 24 * _9.j, 50 * _9.j);
      var1.setColor(a(26197, 1042598795139661643L));
      var1.fillRect(15 * _9.j, 15 * _9.j, this.I - 30 * _9.j, 44 * _9.j);
      int var3 = 0;

      while(var3 < ((Object[])null).length) {
         vo.GO.R(var1, (String)null, 20 * _9.j, 12 * _9.j + 25 * _9.j - ((Object[])null).length * _9.z / 2 + var3 * _9.z, 0);
         ++var3;
         if (var2) {
            break;
         }
      }

      m6 var9 = m9.E(0);
      vo.S.R(var1, (String)null, this.L / 2, this.R + this.k / 2 - _9.U - 20 * _9.j, 2);
      var9.B(var1, this.L / 2, this.R + this.k / 2 + var9.p, true);
      t var10 = r;
      int var4 = this.k;
      int var5 = this.G;
      int var6 = this.R;
      int var7 = this.L;
      var10.L(0, var7, var6, 0, var1);
      var10.L(2, var7 + var5 - var10.G, var6, 0, var1);
      var10.L(5, var7, var6 + var4 - var10.R, 0, var1);
      var10.L(7, var7 + var5 - var10.G, var6 + var4 - var10.R, 0, var1);
      int var8 = 0;

      byte var10001;
      int var10002;
      while(true) {
         if (var8 < (var5 - (var10.G << 1)) / var10.G) {
            var14 = var10;
            var10001 = 1;
            var10002 = var7 + (var8 + 1) * var10.G;
            if (var2) {
               break;
            }

            var10.L(1, var10002, var6, 0, var1);
            var10.L(6, var7 + (var8 + 1) * var10.G, var6 + var4 - var10.R, 0, var1);
            ++var8;
            if (!var2) {
               continue;
            }
         }

         var10.L(1, var7 + var5 - (var10.G << 1), var6, 0, var1);
         var14 = var10;
         var10001 = 6;
         var10002 = var7 + var5 - (var10.G << 1);
         break;
      }

      var14.L(var10001, var10002, var6 + var4 - var10.R, 0, var1);
      var8 = 0;

      int var10003;
      while(true) {
         if (var8 < (var4 - (var10.R << 1)) / var10.R) {
            var10.L(3, var7, var6 + (var8 + 1) * var10.R, 0, var1);
            var15 = var10;
            var10001 = 4;
            var10002 = var7 + var5 - var10.G;
            var10003 = var6 + (var8 + 1) * var10.R;
            if (var2) {
               break;
            }

            var10.L(4, var10002, var10003, 0, var1);
            ++var8;
            if (!var2) {
               continue;
            }
         }

         var10.L(3, var7, var6 + var4 - (var10.R << 1), 0, var1);
         var15 = var10;
         var10001 = 4;
         var10002 = var7 + var5 - var10.G;
         var10003 = var6 + var4 - (var10.R << 1);
         break;
      }

      var15.L(var10001, var10002, var10003, 0, var1);
      var1.setColor(a(3926, 1817645041833072204L));
      var1.fillRect(var7 + var10.G, var6 + var10.R, var5 - (var10.G << 1), var4 - (var10.R << 1));
      var1.translate(this.L, this.R);
      var1.setClip(0, 0, this.G, this.k);
      var1.translate(0, -this.e);
      var8 = 0;

      while(true) {
         if (var8 < this.E.size()) {
            var16 = this;
            if (var2) {
               break;
            }

            li var11 = (li)this.E.elementAt(var8);
            if (var8 == this.h && !super.B) {
               var1.setColor(a(22501, 1281370853297262328L));
               var1.fillRect(4 * _9.j, 10 * _9.j + var8 * this.d, this.G - 8 * _9.j, this.d);
            }

            vo.S.R(var1, var11.R, 10 * _9.j, 10 * _9.j + var8 * this.d + this.d / 2 - _9.U / 2, 0);
            ++var8;
            if (!var2) {
               continue;
            }
         }

         var16 = this;
         break;
      }

      var16.y(var1);
   }

   static {
      char[] var10003 = "q^'Xpd\u000b1\\3K:?\u00122Iv\u0015e%\u001c".toCharArray();
      int var10004 = var10003.length;
      int var17 = 0;
      byte var68 = 126;
      char[] var10002 = var10003;
      int var43 = var10004;
      char[] var78;
      byte var92;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var78 = var10003;
         var10005 = var17;
         var92 = var10003[var17];
         var10007 = 126;
         var10006 = (char)var92;
         switch (var17 % 7) {
            case 0:
               var92 = 32;
               break;
            case 1:
               var92 = 82;
               break;
            case 2:
               var92 = 56;
               break;
            case 3:
               var92 = 69;
               break;
            case 4:
               var92 = 107;
               break;
            case 5:
               var92 = 53;
               break;
            default:
               var92 = 5;
         }
      } else {
         var68 = 126;
         var43 = var10004;
         if (var10004 <= var17) {
            String var86 = new String(var10003);
            var43 = -1;
            String var39 = var86;
            long var30 = 5627312273283013475L;
            long[] var35 = new long[5];
            int var32 = 0;
            String var33 = "ÏOñ\u0016*v\u009bÐkKû\t\u008a\tX9:rWÿb\u008e\u0006\u0097";
            int var34 = "ÏOñ\u0016*v\u009bÐkKû\t\u008a\tX9:rWÿb\u008e\u0006\u0097".length();
            int var31 = 0;

            label116:
            while(true) {
               var43 = var31;
               var31 += 8;
               byte[] var37 = var33.substring(var43, var31).getBytes("ISO-8859-1");
               long[] var41 = var35;
               var43 = var32++;
               long var64 = ((long)var37[0] & 255L) << 56 | ((long)var37[1] & 255L) << 48 | ((long)var37[2] & 255L) << 40 | ((long)var37[3] & 255L) << 32 | ((long)var37[4] & 255L) << 24 | ((long)var37[5] & 255L) << 16 | ((long)var37[6] & 255L) << 8 | (long)var37[7] & 255L;
               byte var74 = -1;

               while(true) {
                  long var88 = var64 ^ var30;
                  switch (var74) {
                     case 0:
                        var41[var43] = var88;
                        if (var31 >= var34) {
                           b = var35;
                           f = new Integer[5];
                           long var21 = 4260986685579193390L;
                           long[] var26 = new long[5];
                           int var23 = 0;
                           String var24 = "NRJ\u008d\u0012\u008faf6.d\u0014Ðk,\u0083d\u0080[X\u0096tÓ\u0086";
                           int var25 = "NRJ\u008d\u0012\u008faf6.d\u0014Ðk,\u0083d\u0080[X\u0096tÓ\u0086".length();
                           int var22 = 0;

                           label134:
                           while(true) {
                              var43 = var22;
                              var22 += 8;
                              byte[] var28 = var24.substring(var43, var22).getBytes("ISO-8859-1");
                              var41 = var26;
                              var43 = var23++;
                              var64 = ((long)var28[0] & 255L) << 56 | ((long)var28[1] & 255L) << 48 | ((long)var28[2] & 255L) << 40 | ((long)var28[3] & 255L) << 32 | ((long)var28[4] & 255L) << 24 | ((long)var28[5] & 255L) << 16 | ((long)var28[6] & 255L) << 8 | (long)var28[7] & 255L;
                              var74 = -1;

                              while(true) {
                                 var88 = var64 ^ var21;
                                 switch (var74) {
                                    case 0:
                                       var41[var43] = var88;
                                       if (var22 >= var25) {
                                          i = var26;
                                          o = new Long[5];

                                          try {
                                             r = new t(Image.createImage(cx.s() + var39), 20 * _9.j, 20 * _9.j);
                                             return;
                                          } catch (IOException var20) {
                                             var20.printStackTrace();
                                             return;
                                          }
                                       }
                                       break;
                                    default:
                                       var41[var43] = var88;
                                       if (var22 < var25) {
                                          continue label134;
                                       }

                                       var24 = "zoqÙ(bWéè º0®vR\u007f";
                                       var25 = "zoqÙ(bWéè º0®vR\u007f".length();
                                       var22 = 0;
                                 }

                                 var43 = var22;
                                 var22 += 8;
                                 var28 = var24.substring(var43, var22).getBytes("ISO-8859-1");
                                 var41 = var26;
                                 var43 = var23++;
                                 var64 = ((long)var28[0] & 255L) << 56 | ((long)var28[1] & 255L) << 48 | ((long)var28[2] & 255L) << 40 | ((long)var28[3] & 255L) << 32 | ((long)var28[4] & 255L) << 24 | ((long)var28[5] & 255L) << 16 | ((long)var28[6] & 255L) << 8 | (long)var28[7] & 255L;
                                 var74 = 0;
                              }
                           }
                        }
                        break;
                     default:
                        var41[var43] = var88;
                        if (var31 < var34) {
                           continue label116;
                        }

                        var33 = "?ð\u008d¾)È·!ðRå\u0001§LÉì";
                        var34 = "?ð\u008d¾)È·!ðRå\u0001§LÉì".length();
                        var31 = 0;
                  }

                  var43 = var31;
                  var31 += 8;
                  var37 = var33.substring(var43, var31).getBytes("ISO-8859-1");
                  var41 = var35;
                  var43 = var32++;
                  var64 = ((long)var37[0] & 255L) << 56 | ((long)var37[1] & 255L) << 48 | ((long)var37[2] & 255L) << 40 | ((long)var37[3] & 255L) << 32 | ((long)var37[4] & 255L) << 24 | ((long)var37[5] & 255L) << 16 | ((long)var37[6] & 255L) << 8 | (long)var37[7] & 255L;
                  var74 = 0;
               }
            }
         }

         var78 = var10003;
         var10005 = var17;
         var92 = var10003[var17];
         var10007 = 126;
         var10006 = (char)var92;
         switch (var17 % 7) {
            case 0:
               var92 = 32;
               break;
            case 1:
               var92 = 82;
               break;
            case 2:
               var92 = 56;
               break;
            case 3:
               var92 = 69;
               break;
            case 4:
               var92 = 107;
               break;
            case 5:
               var92 = 53;
               break;
            default:
               var92 = 5;
         }
      }

      while(true) {
         var78[var10005] = (char)(var10006 ^ var10007 ^ var92);
         ++var17;
         if (var68 == 0) {
            var78 = var10002;
            var10005 = var68;
            var92 = var10002[var68];
            var10007 = var68;
            var10006 = (char)var92;
            switch (var17 % 7) {
               case 0:
                  var92 = 32;
                  break;
               case 1:
                  var92 = 82;
                  break;
               case 2:
                  var92 = 56;
                  break;
               case 3:
                  var92 = 69;
                  break;
               case 4:
                  var92 = 107;
                  break;
               case 5:
                  var92 = 53;
                  break;
               default:
                  var92 = 5;
            }
         } else {
            if (var43 <= var17) {
               String var81 = new String(var10002);
               var43 = -1;
               String var16 = var81;
               long var8 = 5627312273283013475L;
               long[] var14 = new long[5];
               int var11 = 0;
               String var12 = "ÏOñ\u0016*v\u009bÐkKû\t\u008a\tX9:rWÿb\u008e\u0006\u0097";
               int var13 = "ÏOñ\u0016*v\u009bÐkKû\t\u008a\tX9:rWÿb\u008e\u0006\u0097".length();
               int var10 = 0;

               label62:
               while(true) {
                  var43 = var10;
                  var10 += 8;
                  byte[] var15 = var12.substring(var43, var10).getBytes("ISO-8859-1");
                  long[] var10000 = var14;
                  var43 = var11++;
                  long var60 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                  byte var70 = -1;

                  while(true) {
                     long var83 = var60 ^ var8;
                     switch (var70) {
                        case 0:
                           var10000[var43] = var83;
                           if (var10 >= var13) {
                              b = var14;
                              f = new Integer[5];
                              long var0 = 4260986685579193390L;
                              long[] var6 = new long[5];
                              int var3 = 0;
                              String var4 = "NRJ\u008d\u0012\u008faf6.d\u0014Ðk,\u0083d\u0080[X\u0096tÓ\u0086";
                              int var5 = "NRJ\u008d\u0012\u008faf6.d\u0014Ðk,\u0083d\u0080[X\u0096tÓ\u0086".length();
                              int var2 = 0;

                              label52:
                              while(true) {
                                 var43 = var2;
                                 var2 += 8;
                                 byte[] var7 = var4.substring(var43, var2).getBytes("ISO-8859-1");
                                 var10000 = var6;
                                 var43 = var3++;
                                 var60 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                 var70 = -1;

                                 while(true) {
                                    var83 = var60 ^ var0;
                                    switch (var70) {
                                       case 0:
                                          var10000[var43] = var83;
                                          if (var2 >= var5) {
                                             i = var6;
                                             o = new Long[5];

                                             try {
                                                r = new t(Image.createImage(cx.s() + var16), 20 * _9.j, 20 * _9.j);
                                                return;
                                             } catch (IOException var19) {
                                                var19.printStackTrace();
                                                return;
                                             }
                                          }
                                          break;
                                       default:
                                          var10000[var43] = var83;
                                          if (var2 < var5) {
                                             continue label52;
                                          }

                                          var4 = "zoqÙ(bWéè º0®vR\u007f";
                                          var5 = "zoqÙ(bWéè º0®vR\u007f".length();
                                          var2 = 0;
                                    }

                                    var43 = var2;
                                    var2 += 8;
                                    var7 = var4.substring(var43, var2).getBytes("ISO-8859-1");
                                    var10000 = var6;
                                    var43 = var3++;
                                    var60 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                    var70 = 0;
                                 }
                              }
                           }
                           break;
                        default:
                           var10000[var43] = var83;
                           if (var10 < var13) {
                              continue label62;
                           }

                           var12 = "?ð\u008d¾)È·!ðRå\u0001§LÉì";
                           var13 = "?ð\u008d¾)È·!ðRå\u0001§LÉì".length();
                           var10 = 0;
                     }

                     var43 = var10;
                     var10 += 8;
                     var15 = var12.substring(var43, var10).getBytes("ISO-8859-1");
                     var10000 = var14;
                     var43 = var11++;
                     var60 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                     var70 = 0;
                  }
               }
            }

            var78 = var10002;
            var10005 = var17;
            var92 = var10002[var17];
            var10007 = var68;
            var10006 = (char)var92;
            switch (var17 % 7) {
               case 0:
                  var92 = 32;
                  break;
               case 1:
                  var92 = 82;
                  break;
               case 2:
                  var92 = 56;
                  break;
               case 3:
                  var92 = 69;
                  break;
               case 4:
                  var92 = 107;
                  break;
               case 5:
                  var92 = 53;
                  break;
               default:
                  var92 = 5;
            }
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22814;
      if (f[var3] == null) {
         f[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return f[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24398) & 32767;
      if (o[var3] == null) {
         o[var3] = new Long(i[var3] ^ var1);
      }

      return o[var3];
   }
}
