package avatar;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _p extends _j {
   private static _p d;
   private final li Q;
   private final li I;
   private final li e;
   public final Image l;
   public final t G;
   private lq r = new lq();
   private int x;
   private int Z;
   private Image[] W;
   private int t = 0;
   private byte[] z3;
   private long zH;
   private short w;
   private int P;
   private int L;
   private int s;
   public static int zD;
   public static int A;
   private static boolean O;
   public static int q;
   private static long c;
   private static String[] b;
   private static String[] f;
   static int S;
   private static int m;
   private static boolean u;
   static int[] o;
   private static String[] cb;
   private static long[] a;
   private static Integer[] db;
   private static long[] gb;
   private static Long[] hb;

   public static _p K() {
      return d == null ? (d = new _p()) : d;
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            if (GameMidlet.a_m6.w != 2 && GameMidlet.a_m6.w != 13) {
               d9.d9_P().P();
            }

            sr var5;
            (var5 = sr.S()).W((byte)82);
            var5.U();
            vo.e();
            super.g = null;
            return;
         case 1:
            sr.S().j();
            vo.e();
            return;
         case 2:
            this.e();
            sr.S().j();
            return;
         case 3:
            Vector var4;
            Vector var10000 = var4 = new Vector();
            StringBuffer var10003 = new StringBuffer();
            String[] var3 = cb;
            var10000.addElement(new li(var10003.append(var3[13]).append(qu.v(u)).toString(), 5));
            var4.addElement(new li(qu.U[6] + qu.v(!O), 4));
            var10003 = new StringBuffer();
            var3 = cb;
            var4.addElement(new li(var10003.append(var3[18]).append(b[m]).toString(), 6));
            var4.addElement(new li(var3[14] + f[S], 7));
            __.G().b(var4, 0);
            return;
         default:
      }
   }

   public final void j(int var1, int var2) {
      switch (var1) {
         case 4:
            O = !O;
            this.K(3, -1);
            __.G().E = 1;
            __.G().B = false;
            __.G().g();
            return;
         case 5:
            u = !u;
            this.K(3, -1);
            __.G().E = 0;
            __.G().B = false;
            __.G().g();
            return;
         case 6:
            m = ++m % b.length;
            this.K(3, -1);
            __.G().E = b(16263, 7411436688326510204L);
            __.G().B = false;
            __.G().g();
            return;
         case 7:
            if (u) {
               vo.I(cb[15]);
               return;
            }

            S = ++S % f.length;
            this.K(3, -1);
            __.G().E = b(5951, 6768964962835787465L);
            __.G().B = false;
            __.G().g();
            return;
         default:
      }
   }

   public _p() {
      this.Q = new li(cx.GK, 0);
      this.e = new li(cx.J8, 1);
      this.I = new li(cx.dp, 2);
      super.g = this.Q;
      String[] var1 = cb;
      cs.F(var1[12]);
      this.l = cs.r(var1[4]);
      this.G = avatar.t.j(var1[1], 14 * _9.j, 14 * _9.j);
      cs.V();
   }

   private void e() {
      GameMidlet.a_m6.B();
      if (GameMidlet.a_m6.r == 0) {
         m6 var10000 = GameMidlet.a_m6;
         var10000.H -= 18;
      } else {
         m6 var1 = GameMidlet.a_m6;
         var1.H += 18;
      }

      m6 var2 = GameMidlet.a_m6;
      var2.G -= 10;
      qq.G(vo.N / 10);
      d9.S.removeElement(this.r);
      d9.d9_P().P();
   }

   public final boolean i(int var1, int var2) {
      this.s = vo.m - vo.m / 4;
      if (this.s > vo.m - 70 * _9.j) {
         this.s = vo.m - 70 * _9.j;
      }

      this.L = b(30204, 5552559241805532164L);
      if (this.L < (vo.N - m9.h * 24) / 2 + 50 * _9.j) {
         this.L = (vo.N - m9.h * 24) / 2 + 50 * _9.j;
      }

      this.t = 0;
      int var3 = m9.d(var1, var2);
      if (m9.d[var3 + 1] != 100 && m9.d[var3 + 1] != 16 && m9.d[var3 + 1] != 13) {
         GameMidlet.a_m6.r = (byte)b(16263, 7411436688326510204L);
      } else {
         GameMidlet.a_m6.r = 0;
         this.L = vo.N - this.L;
      }

      GameMidlet.a_m6.o(var1, var2);
      sr var4;
      (var4 = sr.S()).W((byte)86);
      var4.U();
      vo.e();
      super.J = this.I;
      vo.l();
      return true;
   }

   public final void i() {
      d9.d9_P().i();
      if (this.r.K && !this.r.J) {
         if (this.t < this.z3.length) {
            System.currentTimeMillis();
         }

         if (GameMidlet.a_m6.w == 2) {
            --this.P;
            if (this.P < 0) {
               this.P = 0;
               this.r.M(1);
            }
         }
      }

   }

   public final void A(int var1) {
      if (this.r.K && !this.r.J) {
         switch (var1) {
            case 50:
            case 52:
            case 54:
            case 56:
               vo.Gw[var1 - 48] = true;
            case 51:
            case 53:
            case 55:
            default:
         }
      } else {
         d9.d9_P().A(var1);
      }
   }

   public final void l() {
      if (this.r.K && !this.r.J) {
         if (vo.g(2)) {
            this.t(2);
         } else if (vo.g(4)) {
            this.t(1);
         } else if (vo.g(6)) {
            this.t(3);
         } else if (vo.g(8)) {
            this.t(4);
         }
      }

      super.l();
   }

   private void t(int var1) {
      this.zH = System.currentTimeMillis();
      if (this.t < this.z3.length) {
         this.z3[this.t] = (byte)var1;
      }

      ++this.t;
      if (GameMidlet.a_m6.w != 2) {
         this.r.M(0);
         this.P = b(16263, 7411436688326510204L);
      }

      if (this.t >= this.z3.length) {
         this.r.M(0);
         this.r.J = true;
         sr.S().E(true, this.z3);
         vo.e();
      }

   }

   private static boolean Z(int var0, int var1) {
      if (var0 == var1) {
         return true;
      } else {
         int var10000 = Math.abs((var0 & b(6423, 1483536320677535977L)) - (var1 & b(19408, 7709688254840189474L)));
         int var10001 = GameMidlet.a_m6.B[0];
         String[] var2 = cb;
         return var10000 < (var10001 ^ avatar.r.I.O(var2[21])) && Math.abs((var0 & b(29004, 1363874705261529279L)) - (var1 & b(23642, 4877536550187935141L))) < (GameMidlet.a_m6.B[1] ^ avatar.r.I.O(var2[16])) && Math.abs((var0 & 255) - (var1 & 255)) < (GameMidlet.a_m6.B[2] ^ avatar.r.I.O(var2[16]));
      }
   }

   private int[] n(int[] var1, int var2, int var3) {
      int[] var4 = new int[2];
      if (var2 >= 10 && var3 >= 10 && var2 <= 64 && var3 <= 64) {
         int var5;
         if (((var5 = var1[var3 / 2 * var2 + var2 / 2]) & b(8291, 8343442849877842335L)) != 0 && !Z(var5, var1[0])) {
            boolean[] var6 = new boolean[var2 * var3];
            int[] var7 = new int[var3];
            int[] var8 = new int[var2];
            int[] var9 = new int[var2 * var3];
            int var10 = 0;
            ++var10;
            var9[0] = var3 / 2 * var2 + var2 / 2;
            var6[var3 / 2 * var2 + var2 / 2] = true;
            int[] var11 = new int[]{1, -1, 0, 0};
            int[] var12 = new int[]{0, 0, 1, -1};

            while(var10 > 0) {
               --var10;
               int var13;
               int var14 = (var13 = var9[var10]) % var2;
               var13 /= var2;
               int var10002 = var7[var13]++;
               var10002 = var8[var14]++;

               for(int var15 = 0; var15 < 4; ++var15) {
                  int var16 = var14 + var11[var15];
                  int var17 = var13 + var12[var15];
                  if (var16 >= 0 && var16 < var2 && var17 >= 0 && var17 < var3 && !var6[var17 * var2 + var16] && Z(var1[var17 * var2 + var16], var5)) {
                     var6[var17 * var2 + var16] = true;
                     var9[var10++] = var17 * var2 + var16;
                  }
               }
            }

            var4[0] = this.O(var7, true);
            var4[1] = this.O(var8, false);
            return var4;
         } else {
            return var4;
         }
      } else {
         return var4;
      }
   }

   private int O(int[] var1, boolean var2) {
      int var3 = var1.length;
      int var4 = -1;
      int var5 = 0;

      for(int var6 = 0; var6 < var3; ++var6) {
         if (var1[var6] > var5) {
            var5 = var1[var6];
            var4 = var6;
         }
      }

      if (var4 >= 0 && var5 >= 4) {
         int var10 = var4;

         for(var4 = var4; var10 - 1 >= 0 && var1[var10 - 1] << 1 > var5; --var10) {
         }

         while(var4 + 1 < var3 && var1[var4 + 1] << 1 > var5) {
            ++var4;
         }

         boolean var3b = x(var1, var4 + 1, 1, var5);
         boolean var7 = x(var1, var10 - 1, -1, var5);
         if (var3b == var7) {
            return 0;
         } else if (var2) {
            return var3b ? 2 : 4;
         } else {
            return var3b ? 1 : 3;
         }
      } else {
         return 0;
      }
   }

   private static boolean x(int[] var0, int var1, int var2, int var3) {
      int var4 = var0.length;
      int var5 = -1;
      int var6 = 0;
      int var7 = 0;
      int var8 = 0;

      int var9;
      for(int var10 = var1; var10 >= 0 && var10 < var4 && (var9 = var0[var10]) != 0 && var9 << 1 <= var3; var10 += var2) {
         if (var5 < 0 || var9 < var5) {
            var5 = var9;
         }

         if (var9 > var6) {
            var6 = var9;
         }

         var8 = var9;
         ++var7;
      }

      return var7 >= 2 && var6 - var5 <= 2 && var8 >= 3;
   }

    private void G(Image[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[FORLOOP], 9[FORLOOP], 11[FORLOOP], 12[FORLOOP]], but top level block is 18[DOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

   public final void y(Graphics var1) {
      d9.d9_P().v(var1);
      if (this.r.K && !this.r.J && this.w != -1) {
         vo.U(var1);
         var1.translate(-qq.W().u, -qq.W().g);
         var1.setColor(b(7141, 2390649374729363996L));
         if (this.W != null && this.t < this.W.length) {
            if (System.currentTimeMillis() - this.zH > c(13441, 6749946162781740265L)) {
               var1.setColor(b(23418, 3334360396786901642L));
            } else {
               var1.setColor(b(22696, 314063328639787349L));
            }

            var1.fillRoundRect(this.x - 1, this.Z * _9.j - 1, this.W[this.t].getWidth() + 2, this.W[this.t].getHeight() + 2, 5, 5);
            var1.drawImage(this.W[this.t], this.x, this.Z * _9.j, 0);
         }
      }

      super.y(var1);
   }

   public final void F(int var1) {
      m6 var3;
      if ((var3 = m9.E(var1)) != null) {
         lq var2;
         if ((var2 = E(var3.Y)) != null) {
            d9.S.removeElement(var2);
         }

         var2 = new lq();
         if (var3.Y == GameMidlet.a_m6.Y) {
            vo.p();
            this.r = var2;
         } else {
            var2 = new lq();
         }

         d9.S.addElement(var2);
         if (var3.w != 2) {
            if (var3.Y != GameMidlet.a_m6.Y) {
               var2.s = var3;
               var2.H = true;
            }

            return;
         }

         var2.A(var3);
      }

   }

   public final void E(int param1, int param2, short param3, byte[][] param4) {
      // $FF: Couldn't be decompiled
   }

   public final void R(int var1, int var2) {
      lq var3;
      if ((var3 = E(var1)) != null) {
         if (var3.s.w != 2 && var3.s.w != 13) {
            d9.S.removeElement(var3);
            return;
         }

         if (var2 < 0) {
            vo.V(cx.G7, var3.s.H, var3.s.G - 60, 1, -1);
         }

         if (var1 == GameMidlet.a_m6.Y && var2 > 0) {
            _1.Z().K(0, -1);
            if (u) {
               sa.r().F(9, (byte)0, 1);
            }
         }

         var3.A = var2;
         var3.J = true;
         var3.M(0);
         if (var3.s.Y == GameMidlet.a_m6.Y) {
            super.J = this.e;
            vo.p();
            this.K(1, -1);
         }
      }

   }

   public static lq E(int var0) {
      for(int var1 = 0; var1 < d9.S.size(); ++var1) {
         lq var2;
         if ((var2 = (lq)d9.S.elementAt(var1)).s.Y == var0) {
            return var2;
         }
      }

      return null;
   }

   public final void H(int var1) {
      lq var2 = E(var1);
      if (var1 == GameMidlet.a_m6.Y) {
         super.g = this.Q;
         super.J = this.I;
         vo.p();
         if (vo.GB == this) {
            this.K(0, -1);
         }
      }

      if (var2 != null) {
         w0 var3;
         if (var2.A > 0 && (var3 = (w0)k9.J((short)var2.A)) != null) {
            kt var4 = k9.E[var3.S];
            int var10002 = var2.s.G + var2.s.k0 - 50;
            int var10004 = var4.w * _9.j;
            int var10005 = var4.Z * _9.j;
            int var10006 = var4.p * _9.j;
            int var10007 = var4.U * _9.j;
            vo.y(1, var2.s.H, var10002, Image.createImage(k9.j(var4.V).Z, var10004, var10005, var10006, var10007, 0), -1);
         }

         d9.S.removeElement(var2);
      }

   }

   public final void v(boolean var1, String var2) {
      if (var1) {
         this.r.x();
         super.g = this.Q;
         this.P();
         qq.G(vo.N / 3);
         vo.p();
         this.K(0, -1);
      } else if (var2.indexOf(qu.U[4]) != -1 && System.currentTimeMillis() - c > c(1242, 6244652074790644915L)) {
         sa.r().f(dr.u().u, 1);
         c = System.currentTimeMillis();
         this.i(GameMidlet.a_m6.H, GameMidlet.a_m6.G);
      } else {
         vo.U(var2, 0, this);
         if (var2.indexOf(qu.U[1]) != -1) {
            wa.Y().X = true;
         }

         String[] var3 = cb;
         if (var2.indexOf(var3[9]) != -1) {
            wa.Y().w = true;
         }

         var3 = cb;
         if (var2.indexOf(var3[11]) != -1 && var2.indexOf(var3[19]) != -1) {
            wa.Y().U = true;
         }

      }
   }

   public final void d(int var1) {
      switch (var1) {
         case 0:
            this.e();
         default:
      }
   }

   public static void b(int var0, int var1) {
      m6 var3;
      if ((var3 = m9.E(var0)) != null && (var3.w == 2 || var3.w == 13)) {
         lq var2 = new lq();
         d9.S.addElement(var2);
         var2.A(var3);
         var2.e();
         var2.r[var2.t - 1].e = var3.H + 70 + (_9.j - 1) * 35 + tn.W(25);
         var2.r[var2.t - 1].X = var3.G;
         var2.q = 1;
         var2.B = -1;
         var2.M(1);
         if (var1 == 2) {
            var2.K = true;
            return;
         }

         if (var1 == 3) {
            var2.K = true;
            var2.J = true;
            var2.o = b(30420, 4081816272730918693L);
         }
      }

   }

   public final void j(int var1, byte var2, byte var3, int var4, short var5) {
      m6 var6;
      if ((var6 = m9.E(var1)) == null && _c.w != null) {
         for(int var7 = 0; var7 < _c.w.size(); ++var7) {
            m6 var8;
            if ((var8 = (m6)_c.w.elementAt(var7)).Y == var1) {
               var6 = var8;
            }
         }

         if (var6 != null) {
            Vector var9;
            (var9 = new Vector()).addElement(new uw(var6, var2, var3, var4, var5));
            _z.C().Q(new String[]{cx.J1}, new Vector[1], var9);
            _z.C().P();
         }

         vo.p();
      }

   }

   static {
      String[] var21 = new String[]{
         "trứng kiến", // [0]
         "ca", // [1]
         " pair=", // [2]
         "[fish] solver FAIL frame=", // [3]
         "cucphao", // [4]
         "[fish] solver OK ans=", // [5]
         " shape=", // [6]
         "cá chép vàng", // [7]
         "mồi cơm", // [8]
         "cần sử dụng cần câu để câu cá", // [9]
         "Bạn không thể dùng chức năng câu cá. Vui lòng thoát game rồi vào khu sinh thái trước.", // [10]
         "cần vé câu", // [11]
         "/effect.av", // [12]
         "Tự bán cá: ", // [13]
         "Lọc cá: ", // [14]
         "Để dùng chức năng này, bạn vui lòng tắt tự bán cá!", // [15]
         "nokia", // [16]
         "mồi trùng", // [17]
         "Mồi: ", // [18]
         "để câu cá khu vực này", // [19]
         "không", // [20]
         "nokia", // [21]
         "[fish] server MISS (hut) idFish=", // [22]
         "Không trúng cá!" // [23]
      };
      cb = var21;
      long var8 = 1028853782783118690L;
      long[] var14 = new long[13];
      int var11 = 0;
      String var12 = "|r ¨jõ\u0018Uº\u0011\u009c>òe\u000b\u001cEõ:¬J»AZ\u001dõ÷xÓXô\u0088\u000f±³p\u0015:-\u008b\u0082vÖ\u000b\u0014u\u0097Çbß¬\u001f~Øë\u0002\u0087M·\u0094\u008cù×\fæo\\\u0098Æ¥ÿ@\u0092G[G\u0005Û:Ý¸\u0097ÙÍ#\u0012WÛ";
      int var13 = "|r ¨jõ\u0018Uº\u0011\u009c>òe\u000b\u001cEõ:¬J»AZ\u001dõ÷xÓXô\u0088\u000f±³p\u0015:-\u008b\u0082vÖ\u000b\u0014u\u0097Çbß¬\u001f~Øë\u0002\u0087M·\u0094\u008cù×\fæo\\\u0098Æ¥ÿ@\u0092G[G\u0005Û:Ý¸\u0097ÙÍ#\u0012WÛ".length();
      int var10 = 0;

      label53:
      while (var10 < var13 || a == null) {
         int var36 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var28 = var14;
         var36 = var11++;
         long var48 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
         byte var56 = -1;

         while(true) {
            long var67 = var48 ^ var8;
            switch (var56) {
               case 0:
                  var28[var36] = var67;
                  if (var10 >= var13) {
                     a = var14;
                     db = new Integer[13];
                     long var0 = 2547866674159484712L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "uò¢ÄG\u0099\u0098#~÷wx\u0005É#ó";
                     int var5 = "uò¢ÄG\u0099\u0098#~÷wx\u0005É#ó".length();
                     int var2 = 0;

                     do {
                        var36 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var36, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var36 = var3++;
                        var67 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        var56 = -1;
                        var6[var36] = var67;
                     } while(var2 < var5);

                     gb = var6;
                     hb = new Long[2];
                     String[] var29 = new String[3];
                     String[] var26 = cb;
                     var29[0] = var26[8];
                     var29[1] = var26[17];
                     var29[2] = var26[0];
                     b = var29;
                     f = new String[]{var26[20], var26[7]};
                     S = 0;
                     m = b(16263, 7411436688326510204L);
                     u = true;
                     o = new int[]{444, 449};
                  }
                  break;
               default:
                  var28[var36] = var67;
                  if (var10 < var13) {
                     continue label53;
                  }

                  var12 = "ª£ù\u0088v\u0013ÂEÎ§ÜÀR~£¨";
                  var13 = "ª£ù\u0088v\u0013ÂEÎ§ÜÀR~£¨".length();
                  var10 = 0;
            }

            if (var10 >= var13) {
               break;
            }
            var36 = var10;
            var10 += 8;
            var15 = var12.substring(var36, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var28 = var14;
            var36 = var11++;
            var48 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
            var56 = 0;
         }
      }
   }

   private static kd a(kd var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31226;
      if (db[var3] == null) {
         db[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return db[var3];
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 26729) & 32767;
      if (hb[var3] == null) {
         hb[var3] = new Long(gb[var3] ^ var1);
      }

      return hb[var3];
   }
}
