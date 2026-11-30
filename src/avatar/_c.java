package avatar;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class _c extends _j {
   public static _c b;
   public _j I;
   private int s = 0;
   public static Vector w;
   private li u;
   public static Vector x;
   private final int o;
   public static byte G;
   public static boolean L;
   public int q;
   public static final Hashtable d;
   private boolean l = false;
   private String f;
   private boolean W = false;
   private int c = b(23699, 2493125178504400871L);
   private li Q;
   private static final String[] a;
   private static final long[] e;
   private static final Integer[] m;

   public static _c R() {
      if (b == null) {
         b = new _c();
      }

      return b;
   }

   public final void P() {
      this.q = 0;
      this.u = new li(cx.dp, 1);
      super.J = this.u;
      this.I = null;
      if (vo.GB != _k.D() && vo.GB != _z.C() && vo.GB != R()) {
         this.I = vo.GB;
      }

      this.t();
      super.P();
      if (vo.O > 0) {
         this.W = true;
      }

   }

   public final void y() {
      vo.G0.C(20, w1.W().R + w1.o + _9.M, vo.N - 40, this.o, vo.N - 40, w.size() * this.o, vo.N - 40, w1.W().V - 5 - (w1.o + 2 * _9.M), w.size());
      if (w.size() > 0) {
         wh.C().N(w.size() * this.o, w1.W().V - 5 - (w1.o + 2 * _9.M));
      }

   }

   public final void t() {
      if (vo.O == 0) {
         w1.W().e(this.f, vo.N - 20, vo.T - vo.y - 20, 1);
      } else {
         w1.W().e(this.f, vo.N - 20 * _9.j, vo.m - vo.H - vo.y - 10 + (_l.l ? 7 * _9.j : 0), 1);
      }

      w1.W().R = 10 + vo.H;
      if (w != null) {
         this.y();
      }

   }

   public _c() {
      this.o = 40 * _9.j;
   }

   public final void Z(int var1, boolean var2) {
      if (var2 && var1 == this.q) {
         this.A(this.Q);
      }

      this.c = b(3778, 4183746307561659829L);
      if (var1 >= 0 && var1 < w.size()) {
         this.q = var1;
      }

   }

   public final void o(boolean var1) {
      this.W = var1;
   }

   public final void y(Graphics var1) {
      boolean var2;
      label100: {
         var2 = _j.R();
         var1.setClip(0, 0, vo.N, vo.m);
         if (this.I != null) {
            this.I.v(var1);
            if (!var2) {
               break label100;
            }
         }

         d9.d9_P().v(var1);
      }

      w1.W().F(var1);
      var1.translate(0, w1.W().R + w1.o + _9.M);
      var1.setClip(0, 0, vo.N, vo.m);
      int var3;
      if ((var3 = uc.I / this.o) < 0) {
         var3 = 0;
      }

      int var4;
      if ((var4 = var3 + (vo.m - 40) / this.o + 1) > w.size()) {
         var4 = w.size();
      }

      _c var10000;
      label103: {
         if (this.s == 5) {
            var4 = var4;
            Graphics var5 = var1;
            _c var6 = this;
            int var7 = 0 + this.o * var3;
            int var8 = var3;

            while(var8 < var4) {
               var5.setClip(10 * _9.j + 4 + _9.j, 0, w1.W().e - 8 - (_9.j << 1), w1.W().V - 5 - (w1.o + 2 * _9.M));
               var5.translate(0, -uc.I);
               mh var14 = (mh)w.elementAt(var8);
               int var9 = 0;
               var10000 = var6;
               if (var2) {
                  break label103;
               }

               if (!var6.W && var8 == var6.q) {
                  vo.GU.u(var5, 10 * _9.j + 3 + 2 * _9.j, var7 + 2, vo.N - 20 * _9.j - 6 - 4 * _9.j, var6.o - 4);
                  if (var14.N > w1.W().e - 40) {
                     var6.c += 2;
                     if (var6.c > var14.N - (w1.W().e - 40)) {
                        var6.c = b(3778, 4183746307561659829L);
                     }
                  }

                  var9 = var6.c;
                  if (var6.c < 0) {
                     var9 = 0;
                  }
               }

               int var10 = k9.I((short)var14.t).s + 4;
               k9.J(var5, var14.t, 10 * _9.j + 10 + var10 / 2, var7 + var6.o / 2 - 12 * _9.j + _9.U / 2, 3);
               vo.S.R(var5, var14.i, 10 * _9.j + 10 + var10, var7 + var6.o / 2 - 12 * _9.j, 0);
               vo.GO.R(var5, var14.W, 10 * _9.j + 10 - var9, var7 + var6.o / 2 + 3 * _9.j, 0);
               var7 += var6.o;
               var5.translate(0, uc.I);
               ++var8;
               if (var2) {
                  break;
               }
            }
         } else if (this.s == 6 || this.s == 0) {
            var4 = var4;
            Graphics var18 = var1;
            _c var19 = this;
            int var20 = 0;
            int var21 = 0 + this.o * var3;
            var3 = var3;

            while(var3 < var4) {
               var18.setClip(10 * _9.j + 4, 0, w1.W().e - 8, w1.W().V - 5 - (w1.o + 2 * _9.M));
               var18.translate(0, -uc.I);
               m6 var22 = (m6)w.elementAt(var3);
               int var23 = 0;
               var10000 = var19;
               if (var2) {
                  break label103;
               }

               if (!var19.W && var3 == var19.q) {
                  vo.GU.u(var18, 10 * _9.j + 3 + 2 * _9.j, var21 + 2, vo.N - 20 * _9.j - 6 - 4 * _9.j, var19.o - 4);
                  int var11;
                  int var12 = var11 = vo.GO.Q(var22.kC);
                  int var13 = _9.j - 1;
                  if (var12 > w1.W().e - (57 + var13 * 30)) {
                     var19.c += 2;
                     var23 = _9.j - 1;
                     if (var19.c > var11 - (w1.W().e - (57 + var23 * 30))) {
                        var19.c = b(3778, 4183746307561659829L);
                     }
                  }

                  var23 = var19.c;
                  if (var19.c < 0) {
                     var23 = 0;
                  }
               }

               var22.B(var18, 10 * _9.j + 25 + (_9.j - 1) * 20, var21 + var19.o - 5 * _9.j, false);
               int var25 = 0;
               if (var22.s != -1) {
                  var25 = 6 * _9.j;
                  k9.J(var18, var22.s, 60 + (_9.j - 1) * 30 + var25, var21 + var19.o / 2 - 12 * _9.j + _9.U / 2, 3);
               }

               int var26 = 60 + (_9.j - 1) * 30;
               int var27 = _9.j - 1;
               var18.setClip(var26, uc.I, w1.W().e - (47 + var27 * 30), w1.W().V - 5 - (w1.o + 2 * _9.M));
               vo.S.R(var18, var22.S, 60 + (var25 << 1) + (_9.j - 1) * 30, var21 + var19.o / 2 - 12 * _9.j, 0);
               if (var22.k4 != -1) {
                  k9.J(var18, var22.k4, 60 + 6 * _9.j + (var25 << 1) + (_9.j - 1) * 30 + vo.S.Q(var22.S), var21 + var19.o / 2 - 12 * _9.j + _9.U / 2, 3);
               }

               if (var22.ku != -1) {
                  var20 = 12 * _9.j;
                  k9.J(var18, var22.ku, 60 - var23 + (_9.j - 1) * 30 + 6 * _9.j, var21 + var19.o / 2 + 3 * _9.j + _9.z / 2, 3);
               }

               vo.GO.R(var18, var22.kC, 60 - var23 + (_9.j - 1) * 30 + var20, var21 + var19.o / 2 + 3 * _9.j, 0);
               var21 += var19.o;
               var18.translate(0, uc.I);
               ++var3;
               if (var2) {
                  break;
               }
            }
         }

         wh.C().o(var1, vo.N - 10 * _9.j - 9 - _9.j);
         vo.U(var1);
         if (_l.l) {
            _l.R(var1, super.X, super.g, super.J);
            return;
         }

         var10000 = this;
      }

      var10000.y(var1);
   }

   public final void l() {
      if (_l.l && vo.O != 0) {
         vo.GU.A(super.X, super.g, super.J);
      } else {
         super.l();
      }
   }

   public final void i() {
      if (this.I != null) {
         this.I.i();
      }

      wh.C().r(uc.I, uc.G);
   }

   private void X(Vector var1, _j var2) {
      if (vo.GB != R()) {
         this.I = var2;
      }

      switch (this.s) {
         case 0:
            L = true;
            x = var1;
            if (G == 1) {
               d9.d9_P();
               d9.G(d9.TM);
            } else if (G == 2) {
               L = false;
               vo.e();
               sj.V().w(1);
            } else if (vo.GB != this) {
               this.P();
            }

            G = 0;
         case 1:
         case 2:
         case 3:
         case 4:
      }

      w = null;
      w = var1;
      if (this.s != 5) {
         for(int var3 = 0; var3 < w.size(); ++var3) {
            m6 var4;
            (var4 = (m6)w.elementAt(var3)).p();
            var4.G();
         }
      }

      this.q = 0;
      super.J = this.u;
      this.y();
   }

   public final void A(boolean var1) {
      this.s = 0;
      if (x == null) {
         vo.e();
         sx.D().H();
      } else {
         this.I = vo.GB;
         this.Z(a[1]);
         if (vo.GB != this) {
            this.P();
         }
      }

      if (var1) {
         this.l = true;
         this.Q = new li(cx.dZ, 4);
         if (vo.O == 0) {
            super.g = this.Q;
         }
      }

   }

   public static m6 V(int var0) {
      int var1 = x.size();

      for(int var2 = 0; var2 < var1; ++var2) {
         m6 var3;
         if ((var3 = (m6)x.elementAt(var2)).Y == var0) {
            return var3;
         }
      }

      return null;
   }

   public final boolean Z(String var1) {
      byte[] var2 = (byte[])d.get(var1);
      vo.p();
      if (var2 == null) {
         return false;
      } else {
         this.J(var2, var1);
         return true;
      }
   }

    public final void J(byte[] object, String string) {
        String[] stringArray = null;
        byte[] byArray = null;
        object = new ByteArrayInputStream((byte[])object);
        object = new DataInputStream((InputStream)object);
        try {
            block35: {
                byte by;
                int n2;
                block36: {
                    block37: {
                        int n3;
                        String string2 = ((DataInputStream)object).readUTF();
                        n2 = ((DataInputStream)object).readInt();
                        byte by2 = ((DataInputStream)object).readByte();
                        by = ((DataInputStream)object).readByte();
                        int n4 = ((DataInputStream)object).readShort();
                        Vector<mb> vector = new Vector<mb>();
                        if (by2 == 0) {
                            this.s = _c.b(32370, 532146262345444612L);
                            for (n3 = 0; n3 < n4; ++n3) {
                                mh mh2 = new mh();
                                new mh().t = ((DataInputStream)object).readShort();
                                mh2.i = ((DataInputStream)object).readUTF();
                                mh2.W = ((DataInputStream)object).readUTF();
                                mh2.N = vo.GO.Q(mh2.W);
                                vector.addElement(mh2);
                            }
                        } else {
                            this.s = _c.b(9206, 4091741646105391235L);
                            for (n3 = 0; n3 < n4; ++n3) {
                                m6 m62 = new m6();
                                new m6().r = 0;
                                int n5 = ((DataInputStream)object).readByte();
                                m62.kS = new Vector();
                                try {
                                    for (int i2 = 0; i2 < n5; ++i2) {
                                        m62.Q(new e(((DataInputStream)object).readShort()));
                                    }
                                }
                                catch (IOException iOException) {
                                    throw _c.a(iOException);
                                }
                                try {
                                    m62.Y = ((DataInputStream)object).readInt();
                                    m62.s = ((DataInputStream)object).readShort();
                                    if (string.equals(a[1])) {
                                        m62.k4 = ((DataInputStream)object).readShort();
                                        m62.ku = ((DataInputStream)object).readShort();
                                    }
                                }
                                catch (IOException iOException) {
                                    throw _c.a(iOException);
                                }
                                m62.S = ((DataInputStream)object).readUTF();
                                m62.kC = ((DataInputStream)object).readUTF();
                                vector.addElement(m62);
                            }
                        }
                        if ((by2 = ((DataInputStream)object).readByte()) > 0) {
                            stringArray = new String[by2];
                            byArray = new byte[by2];
                            try {
                                for (n3 = 0; n3 < by2; ++n3) {
                                    byArray[n3] = ((DataInputStream)object).readByte();
                                    stringArray[n3] = ((DataInputStream)object).readUTF();
                                }
                            }
                            catch (IOException iOException) {
                                throw _c.a(iOException);
                            }
                        }
                        try {
                            if (string.equals(a[1])) {
                                this.s = 0;
                            }
                        }
                        catch (IOException iOException) {
                            throw _c.a(iOException);
                        }
                        try {
                            _c._c_R().X(vector, vo.GB);
                            this.f = string2;
                            this.t();
                            if (vo.GB != this) {
                                this.P();
                            }
                        }
                        catch (IOException iOException) {
                            throw _c.a(iOException);
                        }
                        try {
                            this.X = null;
                            if (by2 > 0) {
                                this.X = new li(cx.Gi, new ev(this, string, stringArray, n2, by, byArray));
                            }
                        }
                        catch (IOException iOException) {
                            throw _c.a(iOException);
                        }
                        if (this.l) break block35;
                        if (!string.equals(a[1])) break block36;
                        break block37;
                    }
                    try {
                        block38: {
                            this.Q = new li(cx.B_, 0);
                            if (vo.O != 0) break block35;
                            break block38;
                        }
                        this.g = this.Q;
                        break block35;
                    }
                    catch (IOException iOException) {
                        throw _c.a(iOException);
                    }
                }
                if (this.l) break block35;
                try {
                    block39: {
                        this.Q = new li(cx.dZ, new s2(this, n2, by));
                        if (vo.O != 0) break block35;
                        break block39;
                    }
                    this.g = this.Q;
                }
                catch (IOException iOException) {
                    throw _c.a(iOException);
                }
            }
            this.l = false;
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            if (this.q >= 0 && this.q < w.size()) {
               m6 var4 = (m6)w.elementAt(this.q);
               _f.l().K(var4.Y, var4.H);
               _f.l().x(this.I);
               return;
            }
            break;
         case 1:
            super.g = null;
            super.J = null;
            super.X = null;
            w = null;
            vo.G0.k = false;
            if (this.I != null) {
               this.I.P();
               return;
            }

            d9.d9_P().P();
            return;
         case 2:
            return;
         case 3:
            m6 var3 = (m6)w.elementAt(R().q);
            sj.V().y(var3.Y);
            vo.e();
            return;
         case 4:
            vo.e();
            _6.w().R(((m6)x.elementAt(this.q)).Y, true);
      }

   }

   public final void s() {
      this.Q = new li(cx.dZ, 3);
      if (vo.O == 0) {
         super.g = this.Q;
      }

   }

   public final void j(int var1, int var2) {
      switch (var1) {
         case 50:
            sx.D().H();
         default:
      }
   }

   public static void Y() {
      d.remove(a[0]);
      x = null;
   }

   static boolean G(_c var0) {
      return var0.l;
   }

   static {
      int var19 = 0;

      String[] var13 = new String[]{
         "friendlist", // [0]
         "friendlist" // [1]
      };
      a = var13;
      long var0 = 1236146454960724657L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "f\bþ\u0000\u0091%¸è³EÛ§\u0005ì7°";
      int var5 = "f\bþ\u0000\u0091%¸è³EÛ§\u0005ì7°".length();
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
                     e = var6;
                     m = new Integer[4];
                     w = new Vector();
                     G = 0;
                     L = false;
                     d = new Hashtable();
                  }
                  break;
               default:
                  var10000[var19] = var37;
                  if (var2 < var5) {
                     continue label40;
                  }

                  var4 = "\u008f\u0011±Yâ\u0082j4èGV³8ãjº";
                  var5 = "\u008f\u0011±Yâ\u0082j4èGV³8ãjº".length();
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

   private static IOException a(IOException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4983;
      if (m[var3] == null) {
         m[var3] = new Integer((int)(e[var3] ^ var1));
      }

      return m[var3];
   }
}
