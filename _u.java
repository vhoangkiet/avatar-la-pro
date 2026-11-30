import java.io.IOException;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public abstract class _u extends _j implements wz {
   public static _u G;
   public static boolean a;
   public static boolean Q3;
   public static boolean Qh;
   public static Vector QS;
   public int f;
   public int S;
   public static byte u;
   public static byte Z;
   public static int Qp;
   private static int Q;
   public static byte s;
   public static long W;
   public static long r;
   public static int QL;
   public static int Qq;
   public static int[] I;
   public int t = b(10067, 1291043520576790475L);
   public static int QH;
   public static int w;
   public int d = -1;
   private static li L;
   private static li e;
   public static li O;
   public static li QP;
   private static li QK;
   public static li x;
   private static Image[] A;
   public static ta[] l;
   private static final Vector m;
   public static Image P;
   public static int q;
   public static final Vector b;
   public static final Vector c;
   private static qe o;
   private static final String[] cb;
   private static final long[] gb;
   private static final Integer[] hb;

   public final void h() {
      this.g();
   }

   public void P() {
      vo.B();
      super.P();
      G = this;
   }

   public _u() {
      this.K();
      L = new li(cx.Gi, 0);
      new li(cx.Jr, 1);
      e = new li(cx.dF, 2);
      O = new li(cx.BM, 3);
      QP = new li(cx.dL, 4);
      QK = new li(cx.dV, 5);
      x = new li(cx.p, 6);
   }

   public void K() {
      label23: {
         boolean var1 = _j.c();
         l = new ta[]{new ta(vo.f, 30 + 23 * _9.j, 2), new ta(13 * _9.j, vo.V - 20, 0), new ta(vo.f, vo.m - 28, 2), new ta(vo.N - 13 * _9.j, vo.V - 20, 1)};
         if (vo.N < 200) {
            QH = b(8437, 8712031270203136104L);
            w = b(6252, 3730584153870803189L);
            l = new ta[]{new ta(vo.f, 30 + 23 * _9.j, 2), new ta(13 * _9.j, vo.V - 20, 0), new ta(vo.f, vo.T - vo.y - 5, 2), new ta(vo.N - 13 * _9.j, vo.V - 20, 1)};
            if (var1) {
               break label23;
            }
         }

         QH = b(25167, 5908401074780199635L);
         w = b(21747, 7489223956888382569L);
      }

      if (_9.j == 2) {
         QH = b(27762, 2967873832097567980L);
         w = b(4316, 4188599594206341193L);
      }

      if (a || Q3) {
         this.O();
      }

      _j.k = null;
   }

   private static void J() {
      m.removeAllElements();
      I();
      dm.m().x();
   }

   public final void Q(String var1) {
      super.X = null;
      super.g = null;
      if (!e_.w) {
         vo.U(var1, 50, (_9)null);
      } else {
         this.K(50, -1);
      }
   }

   public void w() {
      if (j(GameMidlet.a.Y).w != 1) {
         if (d9.x && Q > GameMidlet.a.kQ[3]) {
            _g.c().w();
            return;
         }

         boolean var1;
         if (var1 = !((m6)QS.elementAt(s)).g) {
            Qq = b(3760, 3552282840725206564L);
         }

         b();
         vo.e();
         sx.D().Y(var1);
      }

   }

   public static void b() {
      G.g = x;
      G.J = null;
   }

   protected void U() {
   }

   private static void R() {
      // $FF: Couldn't be decompiled
   }

   public void j(int var1, int var2) {
      switch (var1) {
         case 1:
            Vector var7 = new Vector();
            li var8 = new li(cx.B6, 10);
            li var3 = new li(cx.G2, 11);
            li var4 = new li(cx.JX, 12);
            var7.addElement(var8);
            if (m9.r == 61) {
               var7.addElement(var3);
            }

            var7.addElement(var4);
            __.G().b(var7, 0);
            return;
         case 2:
            S();
            return;
         case 3:
            Y();
            return;
         case 4:
            _f.l().x(G);
            return;
         case 5:
            this.g();
            return;
         case 6:
         case 7:
         case 8:
         case 9:
         default:
            return;
         case 10:
            vo.J.x(cx.GX, 100, 1);
            return;
         case 11:
            j();
            return;
         case 12:
            vo.J.x(cx.JX, 101, 3);
            return;
         case 13:
            if (var2 < QS.size()) {
               m6 var6 = (m6)QS.elementAt(var2);
               super.J.r();
               d9.G(var6);
               return;
            }
            break;
         case 14:
            if (var2 >= 0 && var2 < QS.size()) {
               m6 var5 = (m6)QS.elementAt(var2);
               sx.D().k(var5.Y);
               return;
            }
            break;
         case 15:
            sx.D().S(var2 + 2);
      }

   }

   protected void E() {
      r = 0L;
      W = 0L;
      a = false;
      Q3 = false;
      Qh = false;
   }

   private static void I() {
      qq.W().g = qq.W().c = (m9.Q * m9.z * _9.j - vo.m) / 2;
      qq.W().u = qq.W().j = (m9.h * m9.z * _9.j - vo.N) / 2;
   }

   public final void x() {
      this.O();
   }

   public final void L(int var1, m6 var2) {
      QS.setElementAt(var2, var1);
      this.p();
      this.O();
   }

   public void L() {
      I();
      _j.V();
   }

   public void l() {
      if (vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }
   }

   public void i() {
      if (Qq > 0) {
         --Qq;
      }

      if (!a) {
         super.X = L;
         qq.W().H();
      }

      for(int var1 = 0; var1 < q; ++var1) {
         m6 var2;
         if ((var2 = (m6)QS.elementAt(var1)).Y != -1) {
            var2.J();
         }
      }

      if (o != null && o.k()) {
         o = null;
      }

   }

   public final void f() {
      if (Qp == GameMidlet.a.Y) {
         if (super.g != x) {
            super.g = e;
            e.R = cx.dF;
         }

         boolean var4 = true;

         for(int var5 = 0; var5 < q; ++var5) {
            m6 var3;
            if ((var3 = (m6)QS.elementAt(var5)).Y == -1) {
               var4 = false;
            } else if (var3.Y != GameMidlet.a.Y && !var3.g) {
               var4 = false;
            }
         }

         if (var4 && vo.v % 10 > 7) {
            e.R = "";
         }

         if (var4 && e_.w) {
            R();
         }

      } else {
         if (!Q3) {
            super.g = QK;
            QK.R = cx.dV;

            for(int var1 = 0; var1 < q; ++var1) {
               m6 var2;
               if ((var2 = (m6)QS.elementAt(var1)).Y == GameMidlet.a.Y) {
                  if (!var2.g) {
                     if (vo.v % 10 > 7) {
                        QK.R = "";
                     }

                     if (e_.w) {
                        e_.n();
                     }
                  } else {
                     QK.R = cx.B9;
                     if (Qq == 0) {
                        super.g = QK;
                     } else {
                        super.g = null;
                     }
                  }
               }
            }
         }

      }
   }

   public final void A(int var1) {
      dj.n().p(var1, this);
      super.A(var1);
   }

   public void y(Graphics var1) {
      if (o != null) {
         o.r(var1);
      }

      if (_l.l) {
         _l.R(var1, super.X, super.g, super.J);
      } else {
         super.y(var1);
      }

      m9.h(var1);
      vo.k(var1);
   }

   public void R(Graphics var1) {
      vo.U(var1);

      for(int var2 = 0; var2 < q; ++var2) {
         m6 var3;
         if ((var3 = (m6)QS.elementAt(var2)).Y != -1) {
            var3.d(var1, var3.H, var3.G);
            F(var1, var3.H, var3.G - 50 - (!a && m9.P == -1 ? 10 * _9.j : 0), var3);
            var3.B(var1, var3.H, var3.G, false);
         }
      }

   }

   public static void f(Graphics var0) {
      for(int var1 = 0; var1 < QS.size(); ++var1) {
         m6 var2;
         if ((var2 = (m6)QS.elementAt(var1)).Y != -1 && var2.m != null) {
            var2.m.r(var0);
         }
      }

   }

   public void v(Graphics var1) {
      vo.U(var1);
      var1.setClip(0, 0, vo.N, vo.m + vo.y);
      if (!a && !Q3) {
         vo.U(var1);
         if (!_l.l) {
            var1.setClip(0, 0, vo.N, vo.m + vo.y);
            var1.setColor(0);
            var1.fillRect(0, 0, vo.N, vo.m + vo.y);
            var1.translate(-qq.W().u, -qq.W().g);
            vo.q.Y(var1);
            if (vo.N > 150) {
               vo.GA.R(var1, _i.t, qq.W().u + vo.f, qq.W().g + vo.V - _9.z - _9.z / 2 - 5, 2);
               mr var10000 = vo.GA;
               StringBuffer var10002 = new StringBuffer();
               String[] var2 = cb;
               var10000.R(var1, var10002.append(var2[3]).append(u).append(var2[2]).append(Z).toString(), qq.W().u + vo.f, qq.W().g + vo.V - _9.z / 2 - 5, 2);
               vo.p.R(var1, Q + cx.C(), qq.W().u + vo.f, qq.W().g + vo.V - 5 + _9.z / 2, 2);
               f(var1);
               return;
            }

            return;
         }
      }

      u(var1);
   }

   private static void u(Graphics var0) {
      vo.GU.y(var0);
      if (!a) {
         mr var10000 = vo.GA;
         StringBuffer var10002 = new StringBuffer();
         String[] var1 = cb;
         var10000.R(var0, var10002.append(var1[5]).append(u).append(var1[4]).append(Z).toString(), vo.f, vo.m / 2 - 10 * _9.j, 2);
         vo.p.R(var0, Q + cx.C(), vo.f, vo.m / 2 + 10 * _9.j, 2);
      } else {
         if (vo.GB == _d.sI) {
            _d.sI.B(var0);
         }

      }
   }

   public static void F(Graphics var0, int var1, int var2, m6 var3) {
      if (!a) {
         if (var3.Y == Qp) {
            var0.drawImage(A[1], var1, var2, 3);
            return;
         }

         if (var3.g) {
            var0.drawImage(A[0], var1, var2, 3);
         }
      }

   }

   private void g() {
      if (a && !Q3 && !Qh) {
         vo.h(cx.GZ, 0, this);
      } else {
         this.d(0);
      }
   }

   public final void d(int var1) {
      switch (var1) {
         case 0:
            vo.GL = 0;
            this.E();
            sx var4 = sx.D();

            try {
               var4.s((byte)15);
            } catch (IOException var2) {
            }

            try {
               var4.U();
               sx.D().A(u);
               if (q == 2) {
                  this.Q("");
               }
            } catch (IOException var3) {
               throw a(var3);
            }

            I();
            vo.e();
         default:
      }
   }

   public void K(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private static void j() {
      Vector var0 = new Vector();

      for(int var1 = 0; var1 < 3; ++var1) {
         var0.addElement(new li(cx.h[var1], 15, var1));
      }

      __.G().b(var0, 0);
   }

   private static void S() {
      Vector var0 = new Vector();

      for(int var1 = 0; var1 < q; ++var1) {
         m6 var2;
         if ((var2 = (m6)QS.elementAt(var1)).Y != GameMidlet.a.Y && var2.Y != -1) {
            var0.addElement(new li(var2.e, 14, var1));
         }
      }

      __.G().b(var0, 0);
   }

   private static void Y() {
      Vector var0 = new Vector();

      for(int var1 = 0; var1 < q; ++var1) {
         m6 var2;
         if ((var2 = (m6)QS.elementAt(var1)).Y != GameMidlet.a.Y && var2.Y != -1) {
            var0.addElement(new li(var2.S, 13, var1));
         }
      }

      if (var0.size() == 1) {
         ((li)var0.elementAt(0)).r();
      }

      __.G().b(var0, 0);
   }

   public final void Z(int var1) {
      m6 var2;
      if ((var2 = j(var1)) != null) {
         s(var2.S + cx.Gb, 30, var2.Y);
         var2.Y = -1;
         var2.Z("");
         var2.G(0);
         var2.g = false;
      }

      this.p();
      if (a || Q3) {
         this.O();
      }

   }

   public static void S(int var0) {
      Qp = var0;
      m6 var1;
      if ((var1 = j(var0)) != null) {
         var1.g = true;
      }

   }

   public void Q(byte var1, byte var2, int var3, int var4, Vector var5) {
      if (A == null) {
         A = new Image[2];

         try {
            Image[] var10000 = A;
            StringBuffer var10002 = (new StringBuffer()).append(cx.s());
            String[] var7 = cb;
            var10000[0] = Image.createImage(var10002.append(var7[1]).toString());
            A[1] = Image.createImage(cx.s() + var7[0]);
         } catch (IOException var9) {
            var9.printStackTrace();
         }
      }

      try {
         u = var1;
         Z = var2;
         Q = var4;
         if (QS != null) {
            QS.removeAllElements();
         }
      } catch (IOException var11) {
         throw a(var11);
      }

      QS = var5;
      S(var3);

      for(int var6 = 0; var6 < q; ++var6) {
         m6 var12;
         m6 var13 = var12 = (m6)QS.elementAt(var6);

         try {
            var13.r = 0;
            var12.B((byte)2);
            var12.H(var12.w);
            if (var12.Y == GameMidlet.a.Y) {
               s = (byte)var6;
               break;
            }
         } catch (IOException var10) {
            throw a(var10);
         }
      }

      try {
         this.p();
         if (q > 2) {
            vo.GU.V();
         }

      } catch (IOException var8) {
         throw a(var8);
      }
   }

   public static void a() {
      for(int var0 = 0; var0 < q; ++var0) {
         ((m6)QS.elementAt(var0)).g = false;
      }

   }

   public static void H(int var0) {
      Q = var0;
      a();
   }

   public static void v(int var0, boolean var1) {
      m6 var2;
      if ((var2 = j(var0)) != null) {
         var2.g = var1;
      }

   }

   public final void T(String var1) {
      if (!var1.trim().equals("")) {
         sx.D().Z(var1);
         p(GameMidlet.a.Y, var1);
      }

   }

   public static void p(int var0, String var1) {
      m6 var3 = j(var0);
      m6 var2 = new m6();
      if (var3 != null) {
         var2.H = var3.H;
         var2.G = var3.G;
         var2.Y = var3.Y;
         if (var2.Y != -1) {
            if (a && _g.P == 0) {
               var2.H = vo.f;
               if (var2.Y != GameMidlet.a.Y) {
                  var2.G = b(16897, 5471986403507698330L);
               } else {
                  var2.G = vo.m - 40;
               }
            }

            s(var1, 50, var2.Y);
         }
      }

   }

   public static void G(int var0, int var1) {
      if (var1 != 0) {
         if (!a) {
            var0 = Q(var0);
            vo.j(var1, l[I[var0]].e, l[I[var0]].X, -1);
            return;
         }

         m6 var2 = j(var0);
         vo.j(var1, var2.H, var2.G, -1);
      }

   }

   public static boolean W(byte var0, byte var1) {
      return u == var0 && Z == var1;
   }

   public final void C() {
      this.p();
   }

   public static void s(String var0, int var1, int var2) {
      if (var2 == -1) {
         if (o == null) {
            (o = new qe(var1, var0, (byte)0)).L(vo.f, vo.V - 20);
         } else {
            o.p(var1, var0);
         }
      } else {
         for(int var3 = 0; var3 < QS.size(); ++var3) {
            m8 var4;
            if ((var4 = (m8)QS.elementAt(var3)).Y == var2) {
               if (var4.m == null) {
                  var4.m = new qe(var1, var0, (byte)0);
                  var4.m.L(var4.H, var4.G - 45);
               } else {
                  var4.m.p(var1, var0);
               }
            }
         }

      }
   }

   public void p() {
      int var1 = 0;
      int var2 = 0;

      for(int var3 = 0; var3 < q; ++var3) {
         m6 var4;
         (var4 = (m6)QS.elementAt(var3)).B((byte)0);
         if (var4.Y != -1) {
            ++var1;
            if (var4.Y != GameMidlet.a.Y) {
               var2 = var3;
            }
         }
      }

      int[] var7 = new int[q];
      int var8 = 2;
      if (var1 == 2) {
         var7[s] = 2;
         var7[var2] = 0;
      } else {
         for(int var5 = s; var5 < s + q; ++var5) {
            var2 = var5;
            if (var5 > q - 1) {
               var2 = var5 - q;
            }

            var7[var2] = var8++;
            if (var8 >= q) {
               var8 = 0;
            }
         }
      }

      I = var7;
   }

   public static m6 j(int var0) {
      for(int var1 = 0; var1 < q; ++var1) {
         m6 var2;
         if ((var2 = (m6)QS.elementAt(var1)) != null && var2.Y == var0) {
            return var2;
         }
      }

      return null;
   }

   public static int Q(int var0) {
      for(int var1 = 0; var1 < q; ++var1) {
         if (((m6)QS.elementAt(var1)).Y == var0) {
            return var1;
         }
      }

      return -1;
   }

   public void O() {
      qq.W().f();

      for(int var1 = 0; var1 < q; ++var1) {
         m6 var2;
         if ((var2 = (m6)QS.elementAt(var1)).Y != -1) {
            var2.k0 = 0;
            var2.B((byte)0);
            var2.H(var2.w);
            var2.V = var2.H = l[I[var1]].e;
            var2.h = var2.G = l[I[var1]].X;
            if (I[var1] != 2 && I[var1] != 3) {
               var2.r = var2.T = 0;
            } else {
               var2.r = var2.T = 2;
            }
         }
      }

   }

   static {
      String[] var13 = new String[6];
      int var11 = 0;
      String var10 = "2F\u001a\u0013]\u0007\nx[ZS\\\f2F\u001a\u0013@\u0015\u0005yPZS\\\u0006=\u0004T~\bP\u0003M\u0013T";
      int var12 = "2F\u001a\u0013]\u0007\nx[ZS\\\f2F\u001a\u0013@\u0015\u0005yPZS\\\u0006=\u0004T~\bP\u0003M\u0013T".length();
      char var9 = '\f';
      int var17 = -1;

      label73:
      while(true) {
         byte var10000 = 96;
         ++var17;
         String var10001 = var10.substring(var17, var17 + var9);
         byte var10002 = -1;

         while(true) {
            label68: {
               char[] var39 = var10001.toCharArray();
               int var10004 = var39.length;
               int var14 = 0;
               byte var42 = var10000;
               var33 = var39;
               int var24 = var10004;
               char[] var55;
               int var10006;
               if (var10004 <= 1) {
                  var55 = var39;
                  var10004 = var10000;
                  var10006 = var14;
               } else {
                  var42 = var10000;
                  var24 = var10004;
                  if (var10004 <= var14) {
                     break label68;
                  }

                  var55 = var39;
                  var10004 = var10000;
                  var10006 = var14;
               }

               while(true) {
                  int var64 = var55[var10006];
                  switch (var14 % 7) {
                     case 0:
                        var64 = 125;
                        break;
                     case 1:
                        var64 = 73;
                        break;
                     case 2:
                        var64 = 20;
                        break;
                     case 3:
                        var64 = 92;
                        break;
                     case 4:
                        var64 = 82;
                        break;
                     case 5:
                        var64 = 16;
                        break;
                     default:
                        var64 = 4;
                  }

                  var55[var10006] = (char)(var64 ^ var10004 ^ var64);
                  ++var14;
                  if (var42 == 0) {
                     var10006 = var42;
                     var55 = var33;
                     var10004 = var42;
                  } else {
                     if (var24 <= var14) {
                        break;
                     }

                     var55 = var33;
                     var10004 = var42;
                     var10006 = var14;
                  }
               }
            }

            String var52 = new String(var33);
            switch (var10002) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     cb = var13;
                     long var0 = 2826977326716678423L;
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "³\u001f¡.¿\u008aieãöëÉ§È«ò¯ClD \u00adå¸<øä?\u000f]¥k pÕ\u001fS,QÂÂ\u008b¾\u0086r\u008bnÖ\u0007ð\u008cH÷Ð\u000b\u0093Rª\u001d\u001eÊª\u009d6";
                     int var5 = "³\u001f¡.¿\u008aieãöëÉ§È«ò¯ClD \u00adå¸<øä?\u000f]¥k pÕ\u001fS,QÂÂ\u008b¾\u0086r\u008bnÖ\u0007ð\u008cH÷Ð\u000b\u0093Rª\u001d\u001eÊª\u009d6".length();
                     int var2 = 0;

                     label44:
                     while(true) {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                        long[] var19 = var6;
                        var26 = var3++;
                        long var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while(true) {
                           long var54 = var36 ^ var0;
                           switch (var44) {
                              case 0:
                                 var19[var26] = var54;
                                 if (var2 >= var5) {
                                    gb = var6;
                                    hb = new Integer[10];
                                    I = new int[4];
                                    m = new Vector();
                                    q = b(11316, 1039074313437320363L);
                                    b = new Vector();
                                    c = new Vector();
                                    return;
                                 }
                                 break;
                              default:
                                 var19[var26] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "pßYÃ\u0014\u0004Y\u009c#\u009aà\u0018¬#ÇW";
                                 var5 = "pßYÃ\u0014\u0004Y\u009c#\u009aà\u0018¬#ÇW".length();
                                 var2 = 0;
                           }

                           var26 = var2;
                           var2 += 8;
                           var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                           var19 = var6;
                           var26 = var3++;
                           var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var52;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label73;
                  }

                  var10 = "\u0003:j@6n\u0003s-j";
                  var12 = "\u0003:j@6n\u0003s-j".length();
                  var9 = 6;
                  var17 = -1;
            }

            var10000 = 94;
            ++var17;
            var10001 = var10.substring(var17, var17 + var9);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14493;
      if (hb[var3] == null) {
         hb[var3] = new Integer((int)(gb[var3] ^ var1));
      }

      return hb[var3];
   }
}
