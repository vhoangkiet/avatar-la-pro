import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class ky extends k6 {
   private static t l;
   private static t K;
   private byte x = 0;
   private int A = 0;
   public int z;
   private final int i;
   private static int y;
   private static int f;
   private static final int L;
   private final Vector s = new Vector();
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] d;
   private static final Long[] e;

   public final void C() {
      super.C();
   }

   public ky(int var1, int var2) {
      this.x = (byte)var1;
      this.A = var2 * 10;
      if (_9.j == 1) {
         this.A = var2 * 5;
      }

      this.i = (int)(System.currentTimeMillis() / b(31852, 6210792757538131449L));
      switch (var1) {
         case 0:
            this.A = vo.N * vo.m / 1000 + 50;
            break;
         case 1:
            this.A = a(20007, 3285967567446568789L);
            if (l == null) {
               String[] var10 = a;
               cs.F(var10[0]);
               l = t.j(var10[2], 16 * _9.j, 10 * _9.j);
               cs.V();
            }
         case 2:
         default:
            break;
         case 3:
            this.A = vo.N * vo.m / 1000;
            String[] var5 = a;
            cs.F(var5[3]);
            t.j(var5[1], 5 * _9.j, 5 * _9.j);
            cs.V();
            K = l;
      }

      for(int var7 = 0; var7 < this.A; ++var7) {
         mg var3;
         (var3 = new mg(0, (qq.W().g - (vo.m << 1) + tn.W(vo.m << 1)) * 10)).H = (-vo.N / 2 + tn.W(m9.h * m9.z + vo.N)) * 10;
         if (var1 != 3 && this.x != 2) {
            var3.v = tn.W(4);
         } else {
            var3.v = tn.W(3);
         }

         var3.J = 16 + (tn.W(3) << 2);
         var3.I = tn.p(-1, 1);
         var3.f = tn.W(var3.J);
         var3.o = (byte)tn.W(20);
         this.s.addElement(var3);
      }

      if (var1 == 2) {
         for(int var8 = 0; var8 < this.s.size() - 1; ++var8) {
            mg var9 = (mg)this.s.elementAt(var8);

            for(int var6 = var8 + 1; var6 < this.s.size(); ++var6) {
               mg var4 = (mg)this.s.elementAt(var6);
               if (var9.v > var4.v) {
                  this.s.setElementAt(var9, var6);
                  this.s.setElementAt(var4, var8);
                  var9 = var4;
               }
            }
         }
      }

   }

   public final void V(Graphics var1) {
      vo.U(var1);
      var1.translate(-qq.W().u, -qq.W().g);
      switch (this.x) {
         case 0:
            var1.setColor(a(23076, 6528654128721656660L));

            for(int var7 = 0; var7 < this.A; ++var7) {
               mg var10 = (mg)this.s.elementAt(var7);
               int var11 = 2 - var10.v;
               var11 = qq.W().u * var11 * 20 / 120;
               var1.fillRect(var11 + var10.H / 10, var10.G / 10, 1, var10.v + 1);
            }

            return;
         case 1:
            for(int var6 = 0; var6 < this.A; ++var6) {
               mg var9;
               if ((var9 = (mg)this.s.elementAt(var6)).H * _9.j / 10 > qq.W().u && var9.H * _9.j / 10 < qq.W().u + vo.N && var9.G * _9.j / 10 > qq.W().g) {
                  l.H(var9.f / (var9.J / 4), var9.H * _9.j / 10, var9.G * _9.j / 10, 0, 3, var1);
               }
            }

            return;
         case 2:
            if (super.p == -1) {
               return;
            } else {
               ea var5 = k9.t(super.p);

               for(int var8 = 0; var8 < this.A; ++var8) {
                  mg var4;
                  ++(var4 = (mg)this.s.elementAt(var8)).M;
                  if (var4.H * _9.j / 10 > qq.W().u && var4.H * _9.j / 10 < qq.W().u + vo.N && var4.G * _9.j / 10 > qq.W().g && var4.G * _9.j / 10 < qq.W().g + vo.T) {
                     if (var5 != null) {
                        if (var4.M >= var5.N.length) {
                           var4.M = 0;
                        }

                        var5.G(var1, var4.H / 10, var4.G / 10, var4.M);
                     }

                     ++var4.o;
                     if (var4.o >= 20) {
                        var4.o = 0;
                     }
                  }
               }

               return;
            }
         case 3:
            for(int var2 = 0; var2 < this.A; ++var2) {
               mg var3;
               if ((var3 = (mg)this.s.elementAt(var2)).H * _9.j / 10 > qq.W().u && var3.H * _9.j / 10 < qq.W().u + vo.N && var3.G * _9.j / 10 > qq.W().g) {
                  K.L(2 - var3.v, var3.H * _9.j / 10, var3.G * _9.j / 10, 0, var1);
               }
            }
         default:
      }
   }

   public final void r() {
      boolean var1 = _j.c();
      int var2 = 1;
      if (vo.v % 6 == 3) {
         var2 = tn.W(15);
      }

      if (var2 == 0 && y == 5) {
         y = 5 + tn.W(20);
         f = 50 + tn.W(100);
      }

      if (f > 0) {
         --f;
      }

      if (f == 0 && y > 5 && vo.v % 4 == 2) {
         --y;
      }

      switch (this.x) {
         case 0:
            var2 = 0;

            while(var2 < this.A) {
               mg var11;
               (var11 = (mg)this.s.elementAt(var2)).G = var11.G + (var11.v + 1) * 15 + (3 - var11.v) * 3;
               ++var11.Y;
               var11.H += var11.v + 1 << 2;
               if (var11.G / 10 > qq.W().g + vo.m - (4 - var11.v) * 50) {
                  this.A(var11);
               }

               int var4 = 2 - var11.v;
               var4 = qq.W().u * var4 * 20 / 120;
               if (var11.H / 10 + var4 < qq.W().u - 10) {
                  var11.H += (vo.N + 20) * 10;
               }

               if (var11.H / 10 + var4 > qq.W().u + vo.N + 10) {
                  var11.H -= (vo.N + 20) * 10;
               }

               ++var2;
               if (!var1) {
                  break;
               }
            }

            return;
         case 1:
            var2 = 0;

            while(var2 < this.A) {
               mg var10;
               mg var13 = var10 = (mg)this.s.elementAt(var2);
               var13.G += 10;
               var10.H = var10.H + var10.I * 10 + y * L;
               ++var10.f;
               if (var10.f >= var10.J) {
                  var10.f = 0;
               }

               if (var10.G / 10 > m9.Q * m9.z - (4 - var10.v) * 20) {
                  this.A(var10);
               }

               ++var2;
               if (!var1) {
                  break;
               }
            }

            return;
         case 2:
            Object var10000;
            label140: {
               if (System.currentTimeMillis() / b(13037, 416656592308880249L) - (long)this.i > (long)this.z) {
                  ++this.z;
                  var2 = 0;

                  while(var2 < 5) {
                     this.s.removeElementAt(0);
                     var10000 = this;
                     if (!var1) {
                        break label140;
                     }

                     this.A = this.s.size();
                     if (this.A == 0) {
                        super.C();
                        return;
                     }

                     ++var2;
                     if (!var1) {
                        var2 = 0;
                        if (var2 >= this.A) {
                           return;
                        }

                        var10000 = this.s.elementAt(var2);
                        break label140;
                     }
                  }

                  var2 = 0;
               } else {
                  var2 = 0;
               }

               if (var2 >= this.A) {
                  return;
               }

               var10000 = this.s.elementAt(var2);
            }

            while(true) {
               mg var9;
               (var9 = (mg)var10000).G = var9.G + (var9.v + 2) * 5;
               var9.H = var9.H + (var9.v + 1 << 1) + y * L;
               if (var9.G / 10 > m9.Q * m9.z - (4 - var9.v) * 20) {
                  this.A(var9);
               }

               ++var2;
               if (!var1 || var2 >= this.A) {
                  return;
               }

               var10000 = this.s.elementAt(var2);
            }
         case 3:
            var2 = 0;

            while(var2 < this.A) {
               mg var3;
               (var3 = (mg)this.s.elementAt(var2)).G = var3.G + (var3.v + 4) * 3;
               var3.H = var3.H + (var3.v + 1 << 1) + y * L;
               if (var3.G / 10 > m9.Q * m9.z - (4 - var3.v) * 20) {
                  this.A(var3);
               }

               ++var2;
               if (!var1) {
                  break;
               }
            }
         default:
      }
   }

   private void A(mg var1) {
      if (super.H) {
         this.s.removeElement(var1);
         this.A = this.s.size();
         if (this.s.size() == 0) {
            super.C();
            return;
         }
      } else {
         var1.G = (qq.W().g - vo.V + tn.W(vo.m << 1)) * 10;
         var1.H = (-vo.N / 2 + tn.W(m9.h * m9.z + vo.N)) * 10;
      }

   }

   static {
      String[] var21 = new String[4];
      int var19 = 0;
      String var18 = "\"\u0013\u000b4I\u001c\u001d#\u0017\u001b\u0005y\u0003\u00147X";
      int var20 = "\"\u0013\u000b4I\u001c\u001d#\u0017\u001b\u0005y\u0003\u00147X".length();
      char var17 = '\n';
      int var24 = -1;

      label74:
      while(true) {
         byte var10000 = 119;
         ++var24;
         String var10001 = var18.substring(var24, var24 + var17);
         byte var10002 = -1;

         while(true) {
            label69: {
               char[] var44 = var10001.toCharArray();
               int var10004 = var44.length;
               int var22 = 0;
               byte var47 = var10000;
               var40 = var44;
               int var30 = var10004;
               char[] var60;
               int var10006;
               if (var10004 <= 1) {
                  var60 = var44;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var47 = var10000;
                  var30 = var10004;
                  if (var10004 <= var22) {
                     break label69;
                  }

                  var60 = var44;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var69 = var60[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var69 = 122;
                        break;
                     case 1:
                        var69 = 1;
                        break;
                     case 2:
                        var69 = 26;
                        break;
                     case 3:
                        var69 = 37;
                        break;
                     case 4:
                        var69 = 91;
                        break;
                     case 5:
                        var69 = 8;
                        break;
                     default:
                        var69 = 30;
                  }

                  var60[var10006] = (char)(var69 ^ var10004 ^ var69);
                  ++var22;
                  if (var47 == 0) {
                     var10006 = var47;
                     var60 = var40;
                     var10004 = var47;
                  } else {
                     if (var30 <= var22) {
                        break;
                     }

                     var60 = var40;
                     var10004 = var47;
                     var10006 = var22;
                  }
               }
            }

            String var57 = new String(var40);
            switch (var10002) {
               case 0:
                  var21[var19++] = var57;
                  if ((var24 += var17) >= var20) {
                     a = var21;
                     long var8 = 7067390599560664005L;
                     long[] var14 = new long[3];
                     int var11 = 0;
                     String var12 = "oKÎ\u0004Äµ5Lÿ¶á%\u0090³\u0011JìòõÓþ¤ü\u008e";
                     int var13 = "oKÎ\u0004Äµ5Lÿ¶á%\u0090³\u0011JìòõÓþ¤ü\u008e".length();
                     int var10 = 0;

                     do {
                        int var32 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var32, var10).getBytes("ISO-8859-1");
                        var32 = var11++;
                        long var58 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var8;
                        boolean var49 = true;
                        var14[var32] = var58;
                     } while(var10 < var13);

                     b = var14;
                     c = new Integer[3];
                     long var0 = 6128568529526740113L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u0003<'\u0080>µZ\u0080PÅNmùñ\u0014\u0000";
                     int var5 = "\u0003<'\u0080>µZ\u0080PÅNmùñ\u0014\u0000".length();
                     int var2 = 0;

                     do {
                        int var34 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                        var34 = var3++;
                        long var59 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        boolean var50 = true;
                        var6[var34] = var59;
                     } while(var2 < var5);

                     d = var6;
                     e = new Long[2];
                     y = a(9211, 4448601556174799498L);
                     L = tn.p(1, -1);
                     return;
                  }

                  var17 = var18.charAt(var24);
                  break;
               default:
                  var21[var19++] = var57;
                  if ((var24 += var17) < var20) {
                     var17 = var18.charAt(var24);
                     continue label74;
                  }

                  var18 = "*]Kw\u0011\nfWOp\rXYgS_";
                  var20 = "*]Kw\u0011\nfWOp\rXYgS_".length();
                  var17 = 5;
                  var24 = -1;
            }

            var10000 = 51;
            ++var24;
            var10001 = var18.substring(var24, var24 + var17);
            var10002 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8560;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 29077) & 32767;
      if (e[var3] == null) {
         e[var3] = new Long(d[var3] ^ var1);
      }

      return e[var3];
   }
}
