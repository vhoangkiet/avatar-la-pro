import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _o extends _j implements wz {
   public static _o b;
   private int S;
   private int a;
   private int P6 = -1;
   private final li o;
   private final li PO;
   private final li q;
   private static short O;
   public static boolean r;
   private Vector PE;
   public byte P = -1;
   private int G = -1;
   public int A = -1;
   private int PM;
   public static boolean u;
   private vc[] f;
   private ta P2;
   private ta L;
   private vm Q;
   private final Image Pz;
   private int m = -1;
   private int I = -1;
   private final int[] e = new int[]{b(18410, 4787989966967941068L), b(27506, 1411416747226073941L)};
   public int w;
   public int d;
   private short[] x;
   private int PQ = 0;
   private Vector Pw;
   private Vector Z;
   private int l;
   private byte t;
   static boolean W;
   static boolean s;
   private static final String[] c;
   private static final long[] cb;
   private static final Integer[] db;

   public static _o d() {
      if (b == null) {
         b = new _o();
      }

      return b;
   }

   public final void P() {
      super.P();
      this.N();
   }

   public _o() {
      this.o = new li(cx.dX, 0);
      this.PO = new li(cx.J8, 1);
      this.q = new li(cx.Gi, 2);
      String[] var1 = c;
      cs.F(var1[0]);
      this.Pz = cs.r(var1[2]);
      cs.V();
   }

   private void N() {
      if (this.PM == GameMidlet.a.Y) {
         super.g = d9.P().d;
         super.g.R = cx.dZ;
         super.X = this.q;
      } else {
         super.X = this.q;
         if (vo.O == 0) {
            super.g = d9.P().d;
         }

      }
   }

   private void t() {
      m9.M(GameMidlet.a);
      GameMidlet.a.H = this.L.e;
      GameMidlet.a.G = this.L.X;
      GameMidlet.a.w = 0;
      qq.W().X(this.L.e * _9.j, this.L.X * _9.j);
   }

   public final void h() {
      d9.P().a();
   }

   private void x() {
      super.g = new li(cx.dZ, 3);
      super.J = new li(cx.J8, 4);
      super.X = null;
      u = true;
      this.S = GameMidlet.a.H / 24;
      this.a = GameMidlet.a.G / 24;
      m9.e(GameMidlet.a);
   }

   private void o() {
      ez.u();
      this.S = GameMidlet.a.H / 24;
      this.a = GameMidlet.a.G / 24;
      m9.e(GameMidlet.a);
   }

   private static void O() {
      Vector var0 = new Vector();

      for(int var1 = 0; var1 < m9.K.size(); ++var1) {
         m8 var2;
         if ((var2 = (m8)m9.K.elementAt(var1)).b == 0 && var2.Y != GameMidlet.a.Y) {
            var0.addElement(new li(var2.S, 16, var1));
         }
      }

      __.G().b(var0, 0);
   }

   private void R() {
      this.o();
      if (this.x == null) {
         this.x = new short[m9.d.length];

         for(int var1 = 0; var1 < m9.d.length; ++var1) {
            this.x[var1] = m9.d[var1];
         }
      }

      r = false;
      super.g = this.o;
      super.J = this.PO;
      super.X = new li(cx.dZ, 5);
      Vector var3 = new Vector();

      for(int var2 = 0; var2 < this.f.length; ++var2) {
         if (this.f[var2].T != -1 || this.f[var2].c != -1) {
            var3.addElement(new ur(this.f[var2].u + "(" + vo.x(this.f[var2].T, this.f[var2].c, true) + ")", var2, var2));
         }
      }

      if (var3.size() > 0) {
         __.G().p(var3, vo.f, 27 * _9.j, 27 * _9.j);
      }

   }

   private void r() {
      this.A = -1;
      this.P6 = -1;
      u = false;
      r = false;
      this.N();
      super.J = null;
      if (m9.E(GameMidlet.a.Y) == null) {
         this.t();
      }

   }

   private void K() {
      Vector var1 = new Vector();

      for(int var2 = 0; var2 < k9.z.size(); ++var2) {
         v4 var3;
         int var4;
         if ((var3 = (v4)k9.z.elementAt(var2)).o != 0 && (this.P != 4 && (var3.o == 1 || var3.o == 2) || this.P == 4) && (var4 = var3.E.indexOf(":")) != -1) {
            boolean var5 = false;
            String var6 = var3.E.substring(0, var4);

            for(int var7 = 0; var7 < var1.size(); ++var7) {
               if (((li)var1.elementAt(var7)).R.equals(var6)) {
                  var5 = true;
               }
            }

            if (!var5 || var1.size() == 0) {
               var1.addElement(new li(var6, 18, var2));
            }
         }
      }

      __.G().b(var1, 2);
   }

   private void w(String var1) {
      this.r();
      Vector var2 = new Vector();

      for(int var3 = 0; var3 < k9.z.size(); ++var3) {
         v4 var4;
         int var5 = (var4 = (v4)k9.z.elementAt(var3)).E.indexOf(var1);
         if (var4.o != 0 && var5 != -1 && (this.P != 4 && (var4.o == 1 || var4.o == 2) || this.P == 4)) {
            String var7 = var4.E.substring(var4.E.indexOf(":") + 1);
            String var6 = vo.x(var4.l, var4.Y, true);
            var2.addElement(new u4("", new up(this, var3, var1), var4, var6, var7));
         }
      }

      if (var2.size() > 0) {
         __.G().p(var2, vo.f, 90, 90);
         __.S = new d(this);
      }

   }

   private boolean L(v4 var1) {
      if (var1.o != 2 && var1.o != 4) {
         if (m9.A[this.a * m9.h + this.S] != 80) {
            vo.I(cx.GH);
            return true;
         }

         for(int var5 = 0; var5 < var1.f.size(); ++var5) {
            ta var7 = (ta)var1.f.elementAt(var5);
            if (m9.A[(this.a + var7.X) * m9.h + this.S + var7.e] != 80) {
               vo.I(cx.GH);
               return true;
            }
         }
      } else {
         String var2 = "";
         int var3 = 0;

         while(true) {
            if (var3 < this.PE.size()) {
               m5 var4 = (m5)this.PE.elementAt(var3);
               if (var3 == this.A || var4.f != var1.S || this.S != var4.H / 24 || this.a != var4.G / 24) {
                  ++var3;
                  continue;
               }

               var2 = cx.B0;
            }

            if (!var2.equals("")) {
               vo.I(var2);
               return true;
            }

            if (var1.o != 2 && var1.o != 4) {
               break;
            }

            var3 = (this.a - 1) * m9.h + this.S;
            if (m9.d[var3] < O || m9.d[this.a * m9.h + this.S] >= O) {
               vo.I(cx.J5);
               return true;
            }
            break;
         }
      }

      return false;
   }

   public final void r(m5 var1) {
      if (m(var1)) {
         ++var1.G;
      }

      this.PE.addElement(var1);
      m9.i.addElement(var1);
      this.k(var1);
      m9.c(m9.i);
   }

   public final void l() {
      super.l();
      if (!u) {
         vo.q.U();
         GameMidlet.a.g();
      } else {
         int var1 = 0;
         if (vo.g(2)) {
            if (!o(this.S, this.a - 1)) {
               --this.a;
            }

            if (this.a < 0) {
               this.a = 0;
            }

            var1 = 1;
         } else if (vo.g(4)) {
            if (!o(this.S - 1, this.a)) {
               --this.S;
            }

            if (this.S < 0) {
               this.S = 0;
            }

            var1 = 1;
            GameMidlet.a.r = (byte)b(15789, 7378344693563743624L);
         } else if (vo.g(6)) {
            if (!o(this.S + 1, this.a)) {
               ++this.S;
            }

            if (this.S >= m9.h) {
               this.S = m9.h - 1;
            }

            var1 = 1;
            GameMidlet.a.r = 0;
         } else if (vo.g(8)) {
            if (!o(this.S, this.a + 1)) {
               ++this.a;
            }

            if (this.a >= m9.Q) {
               this.a = m9.Q - 1;
            }

            var1 = 1;
         }

         if (vo.G8) {
            var1 = (qq.W().u + vo.u) / (m9.z * _9.j);
            int var2 = (qq.W().g + vo.D) / (m9.z * _9.j);
            if (var1 == this.S && var2 == this.a && super.g != null) {
               super.g.r();
            }

            this.S = var1;
            this.a = var2;
            var1 = 1;
            vo.G8 = false;
         }

         if (var1) {
            GameMidlet.a.H = this.S * 24 + 12;
            GameMidlet.a.G = this.a * 24 + 12;
            if (this.A != -1 && this.PE.size() > 0) {
               m5 var4;
               (var4 = (m5)this.PE.elementAt(this.A)).H = this.S * 24;
               var4.G = this.a * 24;
               m9.c(m9.i);
            }
         }

      }
   }

   private static boolean o(int var0, int var1) {
      return m9.d[var1 * m9.h + var0] == m9.C.b - 2 || m9.d[var1 * m9.h + var0] == -1;
   }

   public final void i() {
      d9.P().i();
      if (!u && !r && super.J == null && d9.P().J != null) {
         super.J = m9.b;
      }

   }

   public final void y(Graphics var1) {
      this.v(var1);
      super.y(var1);
      vo.M(var1);
   }

   public final void v(Graphics var1) {
      vo.q.U(var1);
      if (u && vo.j == null) {
         Graphics var2 = var1;
         _o var3 = this;
         if (!r && this.A == -1) {
            if (this.P6 != -1) {
               for(int var8 = 0; var8 < m9.A.length; ++var8) {
                  if (var3.G == 0 && m9.d[var8] >= O && m9.d[var8] < var3.f.length && (var3.f[m9.d[var8]].c != -1 || var3.f[m9.d[var8]].T != -1) || var3.G == 1 && m9.d[var8] < O) {
                     var3.A(var2, 2 + var8 % m9.h * 24, 2 + var8 / m9.h * 24, 0, 20);
                  }
               }

               m9.C.H(var3.P6, var3.S * 24 * _9.j, var3.a * 24 * _9.j, 0, 0, var2);
            }
         } else if (this.P6 != -1) {
            v4 var4;
            if ((var4 = (v4)k9.z.elementAt(this.P6)).o != 2 && var4.o != 4) {
               for(int var7 = 0; var7 < m9.A.length; ++var7) {
                  if (m9.A[var7] == 80 && (var7 % m9.h != var3.S || var7 / m9.h != var3.a)) {
                     var3.A(var2, 2 + var7 % m9.h * 24, 2 + var7 / m9.h * 24, 0, 20);
                  }
               }
            } else {
               for(int var6 = 0; var6 < m9.d.length; ++var6) {
                  if (var6 > 0 && m9.d[var6] < O && m9.d[var6 - m9.h] >= O) {
                     var3.A(var2, 2 + var6 % m9.h * 24, 2 + var6 / m9.h * 24, 0, 20);
                  }
               }
            }
         }

         var3.A(var2, var3.S * 24, var3.a * 24, 1, 24);
      }

      vo.q.m(var1);
      if (u) {
         if (r && this.P6 != -1) {
            v4 var5 = (v4)k9.z.elementAt(this.P6);
            k9.J(var1, var5.h, (this.S * 24 + var5.A) * _9.j, (this.a * 24 + var5.c) * _9.j, 0);
         }

         if (vo.j == null) {
            var1.drawImage(this.Pz, (this.S * 24 + 12) * _9.j, (this.a * 24 + this.PQ) * _9.j, 33);
         }

         if (this.G != -1) {
            vo.GA.R(var1, this.f[this.P6].u + "(" + vo.x(this.f[this.P6].T, this.f[this.P6].c, true) + ")", (this.S * 24 + 12) * _9.j, (this.a * 24 - 40) * _9.j, 2);
         }

         ++this.PQ;
         if (this.PQ > 5) {
            this.PQ = 0;
         }
      }

      vo.U(var1);
      m9.h(var1);
   }

   private void A(Graphics var1, int var2, int var3, int var4, int var5) {
      var1.setColor(this.e[var4]);
      var1.drawRect(var2 * _9.j, var3 * _9.j, (var5 - 1) * _9.j, (var5 - 1) * _9.j);
   }

   public final void g(byte var1, int var2, short[] var3, byte var4, Vector var5, Vector var6) {
      this.P = (byte)var1;
      this.PM = var2;
      this.PE = var5;
      m9.h = (short)var4;
      m9.Q = (short)(var3.length / var4);
      m9.d = var3;
      if (this.P == 4) {
         vo.q.X(111);
      } else {
         vo.q.X(68 + this.P);
      }

      m9.f = -1;
      var1 = -1;
      var2 = 0;

      for(int var13 = 0; var13 < var4; ++var13) {
         for(int var19 = 0; var19 < m9.Q; ++var19) {
            if (m9.d[var19 * var4 + var13] < O) {
               m9.A[var19 * var4 + var13] = 80;
            } else {
               m9.A[var19 * var4 + var13] = 88;
            }
         }

         if (m9.d[(m9.Q - 1) * var4 + var13] == this.Q.Z.getHeight() / (24 * _9.j) - 1) {
            m9.d[(m9.Q - 1) * var4 + var13] = m9.d[(m9.Q - 2) * var4 + var13];
            m9.A[(m9.Q - 1) * var4 + var13] = 21;
            ++var2;
            if (var1 == -1) {
               var1 = var13 * 24;
            }
         }
      }

      this.L = new ta(var1 + var2 * 24 / 2, m9.Q * 24 - 30);
      GameMidlet.a.H = this.L.e;
      GameMidlet.a.G = this.L.X;
      mi var14;
      if ((var14 = m9.k(GameMidlet.a.Y)) != null) {
         var14.f(GameMidlet.a.H, GameMidlet.a.G);
         var14.P();
      }

      qq.W().v(70 + this.P);
      m9.C = new t(this.Q.Z, 24 * _9.j, 24 * _9.j);

      for(int var20 = 0; var20 < var6.size(); ++var20) {
         m6 var10;
         m6 var10000 = var10 = (m6)var6.elementAt(var20);
         var10000.V = var10000.H;
         var10.h = var10.G;
         if (var10.Y != GameMidlet.a.Y) {
            m9.M(var10);
         }
      }

      int var21 = 0;
      var1 = 0;

      for(int var11 = 0; var11 < this.PE.size(); ++var11) {
         m5 var15;
         if ((var15 = (m5)this.PE.elementAt(var11)).H == 0 && var15.G == 0) {
            var4 = 0;

            for(int var22 = 0; var22 < m9.d.length; ++var22) {
               if (m9.A[var22] == 80) {
                  var15.H = var22 % m9.h * 24;
                  var15.G = var22 / m9.h * 24;
                  var21 = var15.H;
                  var1 = var15.G;
                  var4 = 1;
                  this.k(var15);
                  sj.V().N(var15.f, 0, 0, var15.H / 24, var15.G / 24, var15.t);
                  break;
               }
            }

            if (!var4) {
               var15.H = var21;
               var15.G = var1;
               sj.V().N(var15.f, 0, 0, var15.H / 24, var15.G / 24, var15.t);
            }
         }

         if (m(var15)) {
            ++var15.G;
         }
      }

      d9.P();
      d9.s();
      Vector var12 = this.PE;
      _o var16 = this;

      for(int var18 = 0; var18 < var12.size(); ++var18) {
         m5 var23 = (m5)var12.elementAt(var18);
         m9.i.addElement(var23);
         var16.k(var23);
      }

      m9.c(m9.i);
      this.P();
      vo.p();
   }

   private static boolean m(m5 var0) {
      if (k9.p(var0.f).o != 2 && k9.p(var0.f).o != 4) {
         int var1 = (var0.G / 24 - 1) * m9.h + var0.H / 24;
         if (m9.d[var1] >= O && m9.d[var0.G / 24 * m9.h + var0.H / 24] < O) {
            return true;
         }
      }

      return false;
   }

   private vm q() {
      DataInputStream var1;
      DataInputStream var10000 = var1 = k9.E(c[5]);

      try {
         if (var10000 == null) {
            return null;
         }
      } catch (Exception var5) {
         throw a(var5);
      }

      this.Q = new vm();

      try {
         this.Q.h = var1.readShort();
         O = var1.readShort();
         byte[] var2 = new byte[var1.available()];
         var1.read(var2);
         this.Q.Z = tn.N(var2);
         var1.close();
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      return this.Q;
   }

   public final void W(byte[] var1, int var2) {
      O = (short)var2;
      this.Q.Z = tn.N(var1);
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      DataOutputStream var4 = new DataOutputStream(var3);

      try {
         var4.writeShort(this.Q.h);
         var4.writeShort(var2);
         var4.write(var1);
         tn.v(c[3], var3.toByteArray());
         var4.close();
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      if (d9.a != -1) {
         sj.V().y(d9.a);
         d9.a = -1;
      } else {
         vo.p();
      }
   }

   static boolean K() {
      return m9.r == 70 || m9.r == 69 || m9.r == 68 || m9.r == 110;
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            if (this.P6 == -1) {
               return;
            } else {
               var2 = this.a * m9.h + this.S;
               if (this.f[m9.d[var2]].c == -1 && this.f[m9.d[var2]].T == -1) {
                  vo.I(cx.GH);
                  return;
               } else if (this.P6 < O && m9.d[var2] >= O || this.P6 >= O && m9.d[var2] < O) {
                  vo.I(cx.GH);
                  return;
               } else {
                  this.m = this.S;
                  this.I = this.a;
                  m9.d[this.a * m9.h + this.S] = (short)this.P6;
                  return;
               }
            }
         case 1:
            this.P6 = -1;
            this.G = -1;
            this.m = -1;
            this.I = -1;
            var1 = 0;

            for(int var10 = 0; var10 < this.x.length; ++var10) {
               if (this.x[var10] != m9.d[var10]) {
                  var1 = 1;
                  break;
               }
            }

            if (var1) {
               sj.V().e(m9.d, 0);
               vo.e();
            }

            this.t();
            u = false;
            this.N();
            super.J = null;
            return;
         case 2:
            Vector var9 = new Vector();
            if (this.PM == GameMidlet.a.Y) {
               var9.addElement(new li(cx.D, 1));
               var9.addElement(new li(cx.Jh, 2));
               StringBuffer var10003 = new StringBuffer();
               String[] var4 = c;
               var9.addElement(new li(var10003.append(var4[4]).append(qu.v(W)).toString(), 20));
               var9.addElement(new li(var4[1] + qu.v(s), 21));
               var1 = 0;

               for(int var13 = 0; var13 < m9.K.size(); ++var13) {
                  if (((mb)m9.K.elementAt(var13)).b == 0) {
                     ++var1;
                  }
               }

               if (var1 > 1) {
                  var9.addElement(new li(cx.B4, 3));
               }

               var9.addElement(new li(cx.JX, 4));
            }

            var9.addElement(new li(cx.JR, 5));
            __.G().b(var9, 0);
            return;
         case 3:
            Vector var3;
            (var3 = new Vector()).addElement(new li(cx.dc, 11));
            var3.addElement(new li(cx.r, 12));
            var3.addElement(new li(cx.d7, 13));
            __.G().b(var3, 2);
            __ var5 = __.G();
            var2 = this.S * 24 * _9.j - qq.W().u - __.G().P / 2 + 12;
            int var12 = this.a * 24 * _9.j - qq.W().g - __.G().T - 12;
            var5.d = var2;
            var5.u = var12;
            if (var5.d < 0) {
               var5.d = 0;
            }

            if (var5.u < 0) {
               var5.u = 0;
            }

            return;
         case 4:
            this.r();
            return;
         case 5:
            this.R();
            return;
         case 8:
            _a.S();
            vo.E = null;
            return;
         case 50:
            sj.V().e(m9.d, 1);
            vo.e();
            return;
         case 51:
            m9.d = this.x;
            this.x = null;
            s1.x();
            return;
         case 53:
            sa.r().g(0);
            vo.e();
            return;
         case 100:
            sj.V().L(vo.J.v.L(), 0, 0);
            vo.p();
            return;
         case 101:
            sa.r().C(vo.J.v.L());
         default:
      }
   }

   public final void z(short var1, String var2) {
      vo.p();
      if (var1 == 0) {
         Vector var3;
         (var3 = new Vector()).addElement(new li(cx.B7, 50));
         var3.addElement(new li(cx.dk, 51));
         vo.b(var2, var3);
      } else {
         vo.I(var2);
         if (var1 == 2) {
            m9.d = this.x;
         }

         this.x = null;
         s1.x();
         GameMidlet.a.H = this.L.e;
         GameMidlet.a.G = this.L.X;
         super.g = d9.P().d;
         qq.W().v(70 + this.P);
      }
   }

   public final void W(vc[] var1) {
      this.f = var1;
      this.R();
      vo.p();
   }

   private void m(m5 var1) {
      int var2 = 0;

      for(int var3 = 0; var3 < this.PE.size(); ++var3) {
         m5 var4;
         if ((var4 = (m5)this.PE.elementAt(var3)).H / 24 == var1.H / 24 && var4.G / 24 == var1.G / 24) {
            ++var2;
         }
      }

      if (var2 == 1) {
         v4 var6 = k9.p(var1.f);

         for(int var7 = 0; var7 < var6.f.size(); ++var7) {
            ta var5 = (ta)var6.f.elementAt(var7);
            m9.A[(var1.G / 24 + var5.X) * m9.h + var1.H / 24 + var5.e] = 80;
         }
      }

   }

   public final void C(m5 var1) {
      var1 = var1;
      _o var2 = this;
      int var3 = 0;

      while(true) {
         if (var3 >= var2.PE.size()) {
            var1 = null;
            break;
         }

         m5 var4;
         if ((var4 = (m5)var2.PE.elementAt(var3)).H / 24 == var1.H && var4.G / 24 == var1.G && var4.f == var1.f) {
            var1 = var4;
            break;
         }

         ++var3;
      }

      m9.i.removeElement(var1);
      this.PE.removeElement(var1);
      this.m(var1);
      s1.x();
      vo.p();
   }

   public final void k(m5 var1) {
      v4 var2 = k9.p(var1.f);
      byte var3 = 88;
      short var10000 = var2.S;
      this.getClass();
      if (var10000 == 68) {
         var3 = 112;
      } else {
         var10000 = var2.S;
         this.getClass();
         if (var10000 == 69) {
            var3 = 111;
         } else if (var2.b == 1) {
            var3 = 79;
         } else if (var2.b == 2) {
            var3 = 67;
         }
      }

      for(int var4 = 0; var4 < var2.f.size(); ++var4) {
         ta var5 = (ta)var2.f.elementAt(var4);
         m9.A[(var1.G / 24 + var5.X) * m9.h + var1.H / 24 + var5.e] = (short)var3;
      }

   }

   public final void C(int var1, int var2, short var3, Vector var4) {
      if (var1 != 0) {
         for(int var6 = 0; var6 < var4.size(); ++var6) {
            m6 var8;
            m6 var9 = _c.V((var8 = (m6)var4.elementAt(var6)).Y);
            if (var8 != null && var9 != null) {
               var9.kn = var8.kn;
            }
         }

         vo.p();
         this.Q();
      } else {
         label53: {
            GameMidlet.a.kn = (byte)var2;
            d9.P().P();
            if (this.Q == null) {
               this.q();
               if (this.Q == null || var3 != this.Q.h) {
                  if (this.Q == null) {
                     this.Q = new vm();
                     this.Q.h = var3;
                  }

                  sj var7;
                  (var7 = sj.V()).W((byte)-73);
                  var7.U();
                  var1 = 0;
                  break label53;
               }
            }

            var1 = 1;
         }

         if (var1) {
            if (d9.a != -1) {
               sj.V().y(d9.a);
               d9.a = -1;
            } else {
               vo.GL = 1;
               vo.p();
            }
         } else {
            vo.GL = 1;
         }
      }
   }

   public final void A(int var1) {
      dj.n().p(var1, this);
      super.A(var1);
   }

   public final void T(String var1) {
      if (!var1.trim().equals("")) {
         sr.S().d(var1);
      }

   }

   public final void Q() {
      if (_c.x == null) {
         vo.e();
         sx.D().H();
         _c.G = (byte)b(30277, 6733930974755231329L);
      } else if (_c.L) {
         _c.L = false;
         vo.e();
         sj.V().w(1);
      } else {
         Vector var1 = new Vector();

         for(int var2 = 0; var2 < _c.x.size(); ++var2) {
            m6 var3;
            if ((var3 = (m6)_c.x.elementAt(var2)).kn == this.P) {
               var1.addElement(var3);
            }
         }

         if (var1.size() == 0) {
            if (vo.GB == _c.R()) {
               _c.R().I.P();
            }

            vo.I(cx.JI);
         } else {
            _c.R().P();
            _c.w = var1;
            _c.R().y();
            _c.R().s();
         }
      }
   }

   public final void j(int var1, int var2) {
      int var4 = -1;
      short var10000 = _j.R();
      int var5 = 0;
      boolean var3 = (boolean)var10000;

      label345:
      while(true) {
         if (var5 < this.PE.size()) {
            if (var3) {
               v4 var16;
               if ((var16 = (v4)this).o != 0) {
                  if (this.P != 4) {
                     if (var16.o != 1) {
                        if (var16.o != 2) {
                           if (this.P == 4) {
                              if ((var5 = var16.E.indexOf(":")) != -1) {
                                 String var17 = var16.E.substring(0, var5);
                                 this.w(var17);
                              }

                              ++var1;
                              if (var3 || var1 >= k9.z.size()) {
                                 return;
                              }
                           } else {
                              ++var1;
                              if (var3 || var1 >= k9.z.size()) {
                                 return;
                              }
                           }
                        } else {
                           if ((var5 = var16.E.indexOf(":")) != -1) {
                              String var18 = var16.E.substring(0, var5);
                              this.w(var18);
                           }

                           ++var1;
                           if (var3 || var1 >= k9.z.size()) {
                              return;
                           }
                        }
                     } else {
                        if ((var5 = var16.E.indexOf(":")) != -1) {
                           String var19 = var16.E.substring(0, var5);
                           this.w(var19);
                        }

                        ++var1;
                        if (var3 || var1 >= k9.z.size()) {
                           return;
                        }
                     }
                  } else if (this.P == 4) {
                     if ((var5 = var16.E.indexOf(":")) != -1) {
                        String var20 = var16.E.substring(0, var5);
                        this.w(var20);
                     }

                     ++var1;
                     if (var3 || var1 >= k9.z.size()) {
                        return;
                     }
                  } else {
                     ++var1;
                     if (var3 || var1 >= k9.z.size()) {
                        return;
                     }
                  }
               } else {
                  ++var1;
                  if (var3 || var1 >= k9.z.size()) {
                     return;
                  }
               }
               break;
            }

            m5 var6;
            if ((var6 = (m5)this.PE.elementAt(var5)).H / 24 == this.S) {
               if (var6.G / 24 == this.a) {
                  var4 = var5;
                  if (var3) {
                     ++var5;
                     if (!var3) {
                        continue;
                     }
                  }
               } else {
                  ++var5;
                  if (!var3) {
                     continue;
                  }
               }
            } else {
               ++var5;
               if (!var3) {
                  continue;
               }
            }
         }

         m5 var26 = null;
         if (var4 != -1) {
            var26 = (m5)this.PE.elementAt(var4);
         }

         switch (var1) {
            case 1:
               sa var35;
               (var35 = sa.r()).W((byte)-87);
               var35.U();
               return;
            case 2:
               Vector var13;
               (var13 = new Vector()).addElement(new li(cx.BS, 6));
               var13.addElement(new li(cx.G5, 7));
               if (this.PE.size() > 0) {
                  var13.addElement(new li(cx.dr, 8));
               }

               __.G().b(var13, 2);
               return;
            case 3:
               O();
               return;
            case 4:
               vo.J.x(cx.Br + ":", 100, 2);
               return;
            case 5:
               d9.P().a();
               return;
            case 6:
               this.K();
               return;
            case 7:
               u = true;
               if (this.f == null) {
                  if (this.f == null) {
                     ez.u();
                     sj var12;
                     (var12 = sj.V()).W((byte)-43);
                     var12.U();
                     vo.e();
                  }

                  return;
               }

               this.R();
               return;
            case 8:
               this.x();
               return;
            case 11:
               if (var4 == -1) {
                  vo.I(cx.Bo);
                  return;
               }

               this.A = var4;
               var1 = 0;

               while(var1 < k9.z.size()) {
                  if (((v4)k9.z.elementAt(var1)).S == var26.f) {
                     this.P6 = var1;
                     if (!var3) {
                        break;
                     }
                  }

                  ++var1;
                  if (var3) {
                     break;
                  }
               }

               super.X = null;
               super.J = null;
               this.m(var26);
               this.P2 = new ta(this.S, this.a, var26.f);
               super.g = new li(cx.Jr, new tl(this, var26));
               return;
            case 12:
               if (var4 == -1) {
                  vo.I(cx.Bo);
                  return;
               }

               label133: {
                  if (var26.t == 0) {
                     var26.t = (byte)b(30277, 6733930974755231329L);
                     if (!var3) {
                        break label133;
                     }
                  }

                  var26.t = 0;
               }

               sj.V().N(var26.f, this.S, this.a, this.S, this.a, var26.t);
               return;
            case 13:
               if (var4 != -1) {
                  var10000 = var26.f;
                  this.getClass();
                  if (var10000 != 69) {
                     vo.U(cx.e, new em(var26));
                     return;
                  }
               }

               vo.I(cx.Bo);
               return;
            case 14:
               _z.C().h();
               vo.F(cx.Bb, 53);
               return;
            case 15:
               q5[] var10 = new q5[3];
               var2 = 0;

               int var10001;
               while(true) {
                  if (var2 < 3) {
                     var36 = var10;
                     var10001 = var2;
                     if (var3) {
                        break;
                     }

                     var10[var2] = new q5();
                     var10[var2].c(2);
                     ++var2;
                     if (!var3) {
                        continue;
                     }
                  }

                  var36 = var10;
                  var10001 = 0;
                  break;
               }

               var36[var10001].F(true);
               li var15 = new li(cx.J8, new c5(var10));
               _z.C().h();
               _a.S().t(var10, cx.dn, cx.f, var15);
               vo.E = _a.S();
               _a.S().X = new li(cx.dp, 8);
               return;
            case 16:
               if (var2 < m9.K.size()) {
                  m8 var9 = (m8)m9.K.elementAt(var2);
                  sj.V().A(var9.Y);
                  return;
               }
            case 9:
            case 10:
            case 19:
            default:
               return;
            case 17:
               var1 = 0;

               while(var1 < this.f.length) {
                  if (var1 == var2) {
                     label357: {
                        if (this.m != -1) {
                           this.S = this.m;
                           this.a = this.I;
                           GameMidlet.a.H = this.m * 24;
                           GameMidlet.a.G = this.I * 24;
                           qq.W().X(GameMidlet.a.H * _9.j, GameMidlet.a.G * _9.j);
                        }

                        this.P6 = var1;
                        if (this.P6 < O) {
                           this.G = 1;
                           if (!var3) {
                              break label357;
                           }
                        }

                        this.G = 0;
                     }
                  }

                  ++var1;
                  if (var3) {
                     break;
                  }
               }

               return;
            case 18:
               var1 = 0;
               if (var1 >= k9.z.size()) {
                  return;
               }
               break label345;
            case 20:
               s = false;
               W = !W;
               return;
            case 21:
               W = false;
               s = !s;
               return;
         }
      }

      while(true) {
         while(var1 != var2) {
            ++var1;
            if (var3 || var1 >= k9.z.size()) {
               return;
            }
         }

         v4 var21;
         if ((var21 = (v4)k9.z.elementAt(var1)).o != 0) {
            if (this.P != 4) {
               if (var21.o != 1) {
                  if (var21.o != 2) {
                     if (this.P == 4) {
                        if ((var5 = var21.E.indexOf(":")) != -1) {
                           String var22 = var21.E.substring(0, var5);
                           this.w(var22);
                        }

                        ++var1;
                        if (var3 || var1 >= k9.z.size()) {
                           break;
                        }
                     } else {
                        ++var1;
                        if (var3 || var1 >= k9.z.size()) {
                           break;
                        }
                     }
                  } else {
                     if ((var5 = var21.E.indexOf(":")) != -1) {
                        String var23 = var21.E.substring(0, var5);
                        this.w(var23);
                     }

                     ++var1;
                     if (var3 || var1 >= k9.z.size()) {
                        break;
                     }
                  }
               } else {
                  if ((var5 = var21.E.indexOf(":")) != -1) {
                     String var24 = var21.E.substring(0, var5);
                     this.w(var24);
                  }

                  ++var1;
                  if (var3 || var1 >= k9.z.size()) {
                     break;
                  }
               }
            } else if (this.P == 4) {
               if ((var5 = var21.E.indexOf(":")) != -1) {
                  String var25 = var21.E.substring(0, var5);
                  this.w(var25);
               }

               ++var1;
               if (var3 || var1 >= k9.z.size()) {
                  break;
               }
            } else {
               ++var1;
               if (var3 || var1 >= k9.z.size()) {
                  break;
               }
            }
         } else {
            ++var1;
            if (var3 || var1 >= k9.z.size()) {
               break;
            }
         }
      }

   }

   public final void J() {
      this.Pw = null;
      this.Z = null;
      sr.S().B(21, 0);
      m9.f = -1;
   }

   public final void R(Vector var1, Vector var2, int var3, byte var4) {
      this.Z = var1;
      this.Pw = var2;
      this.l = var3;
      this.t = var4;
      Vector var8 = d9.P().g(var1, GameMidlet.a.Y, 3);
      var2 = d9.P().g(var2, GameMidlet.a.Y, 2);
      if (vo.GB != _k.c) {
         d9.K(GameMidlet.a);
         _z.C().a7 = false;
         _z.C().Q(new String[]{cx.BA, cx.D}, new Vector[]{var8, var2}, (Vector)null);
         li var5 = d9.P().y(var1, 1, 1, false);
         li var7 = new li(cx.Gi, new tk());
         _z.C().U(var5, 0);
         _z.C().U(var7, 1);
         if (vo.GB != _z.C()) {
            _z.C().P();
         }
      }

   }

   public static void p() {
      vo.J.x(cx.Br, 101, 2);
   }

   public final void f(boolean var1, String var2) {
      if (!var1) {
         vo.I(var2);
      } else {
         var1 = _z.aw;
         int var6 = _z.x;
         if (var1 == 0) {
            e var4 = (e)this.Z.elementAt(var6);
            this.Pw.addElement(var4);
            this.Z.removeElement(var4);
         } else {
            e var5 = (e)this.Pw.elementAt(var6);
            this.Z.addElement(var5);
            this.Pw.removeElement(var5);
         }

         this.b();
         vo.p();
      }
   }

   public final void b() {
      int var1 = _z.aw;
      int var2 = _z.x;
      _z.C().h();
      this.R(this.Z, this.Pw, this.l, this.t);
      _z.aw = var1;
      _z.C().a();
      if (var2 >= _z.C().l[var1].size()) {
         var2 = 0;
      }

      _z.x = var2;
      _z.C().R();
      vo.G0.G(_z.x);
   }

   public final void x(byte var1, String var2, String[] var3, short[] var4, short[] var5, String[] var6, String[] var7, int[] var8, short[] var9) {
      d9.P();
      d9.K(GameMidlet.a);
      Vector var10 = new Vector();

      for(int var11 = 0; var11 < var3.length; ++var11) {
         var10.addElement(new ub(cx.dZ, new cj(var1, var5[var11], var7[var11]), var11, var3[var11], var4[var11], var6[var11], var8 == null ? -1 : var8[var11], var9[var11]));
      }

      if (var10.size() > 0) {
         _z.C().P();
         _z.aN = true;
         _z.C().Q(new String[]{var2}, new Vector[]{var10}, (Vector)null);
      }

   }

   static void x(_o var0) {
      var0.o();
   }

   static int Q(_o var0) {
      return var0.m;
   }

   static void e(_o var0, int var1) {
      var0.S = var1;
   }

   static int O(_o var0) {
      return var0.I;
   }

   static void f(_o var0, int var1) {
      var0.a = var1;
   }

   static void L(_o var0, int var1) {
      var0.P6 = var1;
   }

   static int U(_o var0) {
      return var0.S;
   }

   static void q(_o var0, int var1) {
      var0.m = var1;
   }

   static int p(_o var0) {
      return var0.a;
   }

   static void O(_o var0, int var1) {
      var0.I = var1;
   }

   static void S(_o var0, int var1, String var2) {
      v4 var3 = (v4)k9.z.elementAt(var1);
      if (!var0.L(var3)) {
         vo.B(var3.l, var3.Y, new uz(var0, var3, var2), new t7(var0, var3, var2), new u3(var0));
      }

   }

   static void S(_o var0) {
      var0.K();
   }

   static boolean i(_o var0, v4 var1) {
      return var0.L(var1);
   }

   static ta u(_o var0) {
      return var0.P2;
   }

   static boolean h(m5 var0) {
      return m(var0);
   }

   static void R(_o var0) {
      var0.x();
   }

   static void Q(_o var0, String var1) {
      var0.w(var1);
   }

   static void C(_o var0) {
      var0.r();
   }

   static {
      String[] var13 = new String[6];
      int var11 = 0;
      String var10 = "Ji\u0014}\u0004oCKm\u0004\u000b$y\u0006tAĝÖ\u000bdH;\u0004\rm\u001c\u007f\r\u0004z\u0013o\u0000~c\f`\u0017V\u0000|";
      int var12 = "Ji\u0014}\u0004oCKm\u0004\u000b$y\u0006tAĝÖ\u000bdH;\u0004\rm\u001c\u007f\r\u0004z\u0013o\u0000~c\f`\u0017V\u0000|".length();
      char var9 = '\n';
      int var17 = -1;

      label73:
      while(true) {
         byte var10000 = 69;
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
                        var64 = 32;
                        break;
                     case 1:
                        var64 = 73;
                        break;
                     case 2:
                        var64 = 55;
                        break;
                     case 3:
                        var64 = 94;
                        break;
                     case 4:
                        var64 = 36;
                        break;
                     case 5:
                        var64 = 73;
                        break;
                     default:
                        var64 = 114;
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
                     c = var13;
                     long var0 = 8822456273135459216L;
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "íªÕ%\u007fü8[E\u0011ðG\u00165ªÄ";
                     int var5 = "íªÕ%\u007fü8[E\u0011ðG\u00165ªÄ".length();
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
                                    cb = var6;
                                    db = new Integer[4];
                                    O = 0;
                                    r = false;
                                    u = false;
                                    return;
                                 }
                                 break;
                              default:
                                 var19[var26] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "B\u0004Y$\u0082îÍób×Õ?´æ\u0086\u001a";
                                 var5 = "B\u0004Y$\u0082îÍób×Õ?´æ\u0086\u001a".length();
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

                  var10 = "@\u001db\u0010%\u0000§oR6\r`\u001ew\u000bd\u001a\u0007h\u0004s2d\u0018";
                  var12 = "@\u001db\u0010%\u0000§oR6\r`\u001ew\u000bd\u001a\u0007h\u0004s2d\u0018".length();
                  var9 = '\n';
                  var17 = -1;
            }

            var10000 = 33;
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
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24614;
      if (db[var3] == null) {
         db[var3] = new Integer((int)(cb[var3] ^ var1));
      }

      return db[var3];
   }
}
