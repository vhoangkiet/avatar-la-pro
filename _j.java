import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public abstract class _j extends _9 {
   public static int y;
   public static Image p;
   public static Image k;
   public static Image H;
   public static Image n;
   public static Image R;
   public int K = 0;
   public static int D;
   public static int v;
   public static int E;
   public static int i;
   public static boolean T;
   private static boolean h;
   private static final String bb;
   private static final long[] eb;
   private static final Integer[] fb;

   public void Z(int var1, boolean var2) {
      this.K = var1;
   }

   public void o(boolean var1) {
      super.B = var1;
   }

   public void P() {
      vo.B();
      vo.GB = this;
      vo.n.setFullScreenMode(true);
   }

   public void y(Graphics var1) {
      boolean var2;
      label31: {
         var2 = R();
         if (vo.j == null && vo.Gs == null && vo.E == null && !dj.k) {
            super.y(var1);
            if (!var2) {
               break label31;
            }
         }

         vo.U(var1);
      }

      label34: {
         if (!w9.g().O()) {
            vo.a.R(var1, bb, vo.c.e, vo.c.X, vo.c.A);
            if (!var2) {
               break label34;
            }
         }

         if (vo.GB == _r.t || vo.GB == _w.wc) {
            vo.a.R(var1, w9.g().i, vo.c.e, vo.c.X, vo.c.A);
         }
      }

      vo.GU.h(var1);
      vo.M(var1);
      tr.e(var1);
   }

   public void v(Graphics var1) {
   }

   public abstract void i();

   public void A(int var1) {
   }

   public void h() {
   }

   public static void V() {
      boolean var0 = c();
      int var1 = vo.m + vo.y;
      if (k == null) {
         k = Image.createImage(vo.N, var1);
      }

      Graphics var2 = k.getGraphics();
      if (vo.GB == _d.sI) {
         _d.sI.B(var2);
      } else {
         if (vo.GB == _3.RL || vo.GB == _e.s7) {
            int var3;
            label27: {
               if (vo.N < var1) {
                  var3 = var1 / 10;
                  if (var0) {
                     break label27;
                  }
               }

               var3 = vo.N / 10;
            }

            int var4 = 0;

            while(var4 < var3) {
               var2.setColor(a(8829, 939884956222388596L));
               var2.drawRect(vo.f - var4 * var3 - 1, var1 / 2 - var4 * var3, var4 * var3 << 1, var4 * var3 << 1);
               var2.setColor(a(31465, 2828721210801037796L));
               var2.drawRect(vo.f - var4 * var3, var1 / 2 - var4 * var3 + 1, var4 * var3 << 1, var4 * var3 << 1);
               ++var4;
               if (!var0) {
                  break;
               }
            }
         }

      }
   }

   static {
      if (R()) {
         B(true);
      }

      char[] var10003 = "E\u0018^.O".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var38 = 115;
      char[] var10002 = var10003;
      int var23 = var10004;
      char[] var44;
      byte var54;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var44 = var10003;
         var10005 = var8;
         var54 = var10003[var8];
         var10007 = 115;
         var10006 = (char)var54;
         switch (var8 % 7) {
            case 0:
               var54 = 122;
               break;
            case 1:
               var54 = 42;
               break;
            case 2:
               var54 = 125;
               break;
            case 3:
               var54 = 15;
               break;
            case 4:
               var54 = 115;
               break;
            case 5:
               var54 = 10;
               break;
            default:
               var54 = 47;
         }
      } else {
         var38 = 115;
         var23 = var10004;
         if (var10004 <= var8) {
            String var50 = new String(var10003);
            var23 = -1;
            bb = var50;
            long var9 = 5076007818037449278L;
            long[] var14 = new long[8];
            int var11 = 0;
            String var12 = "ÔBE)\u0015óÆl»¢x®l*Rã¨\u0083M\"\u0097gI\u008eo÷\u0016Ü&\u0001\u0001NíY\u009fqU\u0004nRkß\u0004-\u009d/ì#";
            int var13 = "ÔBE)\u0015óÆl»¢x®l*Rã¨\u0083M\"\u0097gI\u008eo÷\u0016Ü&\u0001\u0001NíY\u009fqU\u0004nRkß\u0004-\u009d/ì#".length();
            int var10 = 0;

            label95:
            while(true) {
               var23 = var10;
               var10 += 8;
               byte[] var16 = var12.substring(var23, var10).getBytes("ISO-8859-1");
               long[] var20 = var14;
               var23 = var11++;
               long var36 = ((long)var16[0] & 255L) << 56 | ((long)var16[1] & 255L) << 48 | ((long)var16[2] & 255L) << 40 | ((long)var16[3] & 255L) << 32 | ((long)var16[4] & 255L) << 24 | ((long)var16[5] & 255L) << 16 | ((long)var16[6] & 255L) << 8 | (long)var16[7] & 255L;
               byte var42 = -1;

               while(true) {
                  long var52 = var36 ^ var9;
                  switch (var42) {
                     case 0:
                        var20[var23] = var52;
                        if (var10 >= var13) {
                           eb = var14;
                           fb = new Integer[8];
                           y = a(20332, 7590949114766234720L);
                           D = 0;
                           v = a(26486, 3322838171095284856L);
                           int[] var21 = new int[]{a(2545, 3856338782493364985L), a(19005, 4294508992559485234L)};
                           var21 = new int[]{a(30152, 6534783843337121474L), a(31648, 3556754223210274987L)};
                           T = true;
                           return;
                        }
                        break;
                     default:
                        var20[var23] = var52;
                        if (var10 < var13) {
                           continue label95;
                        }

                        var12 = "Eaµ\u001e\"\u008fFJT+Â\u0080M\u009e\u0085Õ";
                        var13 = "Eaµ\u001e\"\u008fFJT+Â\u0080M\u009e\u0085Õ".length();
                        var10 = 0;
                  }

                  var23 = var10;
                  var10 += 8;
                  var16 = var12.substring(var23, var10).getBytes("ISO-8859-1");
                  var20 = var14;
                  var23 = var11++;
                  var36 = ((long)var16[0] & 255L) << 56 | ((long)var16[1] & 255L) << 48 | ((long)var16[2] & 255L) << 40 | ((long)var16[3] & 255L) << 32 | ((long)var16[4] & 255L) << 24 | ((long)var16[5] & 255L) << 16 | ((long)var16[6] & 255L) << 8 | (long)var16[7] & 255L;
                  var42 = 0;
               }
            }
         }

         var44 = var10003;
         var10005 = var8;
         var54 = var10003[var8];
         var10007 = 115;
         var10006 = (char)var54;
         switch (var8 % 7) {
            case 0:
               var54 = 122;
               break;
            case 1:
               var54 = 42;
               break;
            case 2:
               var54 = 125;
               break;
            case 3:
               var54 = 15;
               break;
            case 4:
               var54 = 115;
               break;
            case 5:
               var54 = 10;
               break;
            default:
               var54 = 47;
         }
      }

      while(true) {
         var44[var10005] = (char)(var10006 ^ var10007 ^ var54);
         ++var8;
         if (var38 == 0) {
            var44 = var10002;
            var10005 = var38;
            var54 = var10002[var38];
            var10007 = var38;
            var10006 = (char)var54;
            switch (var8 % 7) {
               case 0:
                  var54 = 122;
                  break;
               case 1:
                  var54 = 42;
                  break;
               case 2:
                  var54 = 125;
                  break;
               case 3:
                  var54 = 15;
                  break;
               case 4:
                  var54 = 115;
                  break;
               case 5:
                  var54 = 10;
                  break;
               default:
                  var54 = 47;
            }
         } else {
            if (var23 <= var8) {
               String var47 = new String(var10002);
               var23 = -1;
               bb = var47;
               long var0 = 5076007818037449278L;
               long[] var6 = new long[8];
               int var3 = 0;
               String var4 = "ÔBE)\u0015óÆl»¢x®l*Rã¨\u0083M\"\u0097gI\u008eo÷\u0016Ü&\u0001\u0001NíY\u009fqU\u0004nRkß\u0004-\u009d/ì#";
               int var5 = "ÔBE)\u0015óÆl»¢x®l*Rã¨\u0083M\"\u0097gI\u008eo÷\u0016Ü&\u0001\u0001NíY\u009fqU\u0004nRkß\u0004-\u009d/ì#".length();
               int var2 = 0;

               label40:
               while(true) {
                  var23 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
                  long[] var10000 = var6;
                  var23 = var3++;
                  long var34 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                  byte var40 = -1;

                  while(true) {
                     long var49 = var34 ^ var0;
                     switch (var40) {
                        case 0:
                           var10000[var23] = var49;
                           if (var2 >= var5) {
                              eb = var6;
                              fb = new Integer[8];
                              y = a(20332, 7590949114766234720L);
                              D = 0;
                              v = a(26486, 3322838171095284856L);
                              int[] var18 = new int[]{a(2545, 3856338782493364985L), a(19005, 4294508992559485234L)};
                              var18 = new int[]{a(30152, 6534783843337121474L), a(31648, 3556754223210274987L)};
                              T = true;
                              return;
                           }
                           break;
                        default:
                           var10000[var23] = var49;
                           if (var2 < var5) {
                              continue label40;
                           }

                           var4 = "Eaµ\u001e\"\u008fFJT+Â\u0080M\u009e\u0085Õ";
                           var5 = "Eaµ\u001e\"\u008fFJT+Â\u0080M\u009e\u0085Õ".length();
                           var2 = 0;
                     }

                     var23 = var2;
                     var2 += 8;
                     var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
                     var10000 = var6;
                     var23 = var3++;
                     var34 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                     var40 = 0;
                  }
               }
            }

            var44 = var10002;
            var10005 = var8;
            var54 = var10002[var8];
            var10007 = var38;
            var10006 = (char)var54;
            switch (var8 % 7) {
               case 0:
                  var54 = 122;
                  break;
               case 1:
                  var54 = 42;
                  break;
               case 2:
                  var54 = 125;
                  break;
               case 3:
                  var54 = 15;
                  break;
               case 4:
                  var54 = 115;
                  break;
               case 5:
                  var54 = 10;
                  break;
               default:
                  var54 = 47;
            }
         }
      }
   }

   public static void B(boolean var0) {
      h = var0;
   }

   public static boolean c() {
      return h;
   }

   public static boolean R() {
      boolean var0 = c();
      return !var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23306;
      if (fb[var3] == null) {
         fb[var3] = new Integer((int)(eb[var3] ^ var1));
      }

      return fb[var3];
   }
}
