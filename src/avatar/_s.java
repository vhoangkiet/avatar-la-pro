package avatar;

import vn.lapro.GameMidlet;

import javax.microedition.lcdui.Graphics;

public final class _s extends _j {
   private static boolean d;
   private static int oW;
   private static String ow;
   private static int oo;
   private static long s;
   private static long oe;
   private static boolean c;
   private static boolean Q;
   private static int oE;
   private static int G;
   private _j q;
   private int od = -1;
   private long Z;
   private String oc = "";
   private boolean a;
   private int w = -1;
   private boolean m;
   private boolean oa;
   private String oV = "";
   private String o = "";
   private String u = "";
   private int ox = b(11722, 1197744670195780357L);
   private boolean l;
   private int[] P;
   private String O = "";
   private String t = "";
   private String x = "";
   private long o1;
   private long L;
   private int b;
   private int oL;
   private int r;
   private int oj;
   private int W;
   private int A;
   private int f;
   private int e;
   private int S;
   private int oT;
   private int oi;
   private int I;
   private static final String[] cb;
   private static long[] db;
   private static Integer[] gb;
   private static long[] hb;
   private static Long[] ib;

   private _s(_j var1) {
      this.q = var1;
      String[] var2 = cb;
      super.X = new li(var2[43], 0);
      super.g = new li(d5.t ? var2[20] : cb[9], 2);
      super.J = new li(cx.dp, 1);
   }

   public static void j() {
      d5.H();
      _s var0 = new _s(vo.GB);
      long var1 = (long)vo.I();
      var0.o1 = var1;
      var0.L = var1;
      ks.p();
      ks.T();
      var0.T();
      var0.P();
   }

   public static void b() {
      ++oW;
   }

    public static boolean q(String text) {
      Object object = text;
        boolean bl;
        boolean bl2;
        String string;
        int n2;
        String[] stringArray;
        Object object2;
        block26: {
            block25: {
                block24: {
                    try {
                        try {
                            if (object != null && ((String)object).indexOf(cb[37]) != -1) break block24;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw _s.a(numberFormatException);
                        }
                        return false;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                }
                object2 = object;
                stringArray = cb;
                n2 = ((String)object2).indexOf(stringArray[5]);
                n2 = ((String)object2).indexOf(58, n2);
                try {
                    if (n2 != -1) break block25;
                    string = "";
                    break block26;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
            }
            int n3 = ((String)object2).indexOf(10, n2);
            if (n3 == -1) {
                n3 = ((String)object2).length();
            }
            string = ((String)object2).substring(n2 + 1, n3).trim();
        }
        ow = string;
        oo = _s.c((String)object);
        if (oo < 0) {
            int n4;
            block28: {
                block27: {
                    object2 = object;
                    try {
                        try {
                            if (object2 != null && ((String)object2).indexOf(cb[5]) >= 0) break block27;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw _s.a(numberFormatException);
                        }
                        n4 = -1;
                        break block28;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                }
                stringArray = cb;
                n2 = ((String)object2).indexOf(stringArray[32]);
                try {
                    n4 = n2 < 0 ? -1 : t8.T((String)object2, n2 + cb[14].length());
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
            }
            oo = n4;
        }
        long[] lArray = _s.i((String)object);
        object2 = lArray;
        try {
            bl2 = lArray != null;
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        c = bl2;
        int[] nArray = t8.o((String)object);
        object = nArray;
        try {
            bl = nArray != null;
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        try {
            Q = bl;
            if (bl) {
                oE = (int)((int[])object)[0];
                G = (int)((int[])object)[1];
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        try {
            if (c) {
                s = ((long[])object2)[0];
                oe = ((long[])object2)[1];
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        d = true;
        ++oW;
        return true;
    }

    private void T() {
        int n2;
        String string;
        block62: {
            boolean bl;
            block61: {
                String[] stringArray;
                block53: {
                    _s _s2;
                    block50: {
                        String string2;
                        int[] nArray;
                        Object object = null;
                        block55: {
                            StringBuffer stringBuffer;
                            block57: {
                                block54: {
                                    int n3;
                                    block52: {
                                        block51: {
                                            boolean bl2;
                                            block49: {
                                                block48: {
                                                    block47: {
                                                        boolean bl3;
                                                        _s _s3;
                                                        block46: {
                                                            boolean bl4;
                                                            this.od = oW;
                                                            this.Z = vo.I();
                                                            this.oc = ow;
                                                            bl = _j.R();
                                                            try {
                                                                _s _s4 = this;
                                                                bl4 = ow.toLowerCase().indexOf(cb[17]) != -1;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw _s.a(numberFormatException);
                                                            }
                                                            try {
                                                                try {
                                                                    this.a = bl4;
                                                                    this.w = oo;
                                                                    _s3 = this;
                                                                    if (!d || !c) break block46;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw _s.a(numberFormatException);
                                                                }
                                                                bl3 = true;
                                                                break block47;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw _s.a(numberFormatException);
                                                            }
                                                        }
                                                        bl3 = _s3.m = false;
                                                    }
                                                    if (this.m) {
                                                        int n4;
                                                        long l10 = s + oe;
                                                        try {
                                                            _s _s5 = this;
                                                            n4 = l10 > 0L ? (int)(s * _s.c(19872, 2818975002878509996L) / l10) : 50;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw _s.a(numberFormatException);
                                                        }
                                                        this.ox = n4;
                                                        stringArray = cb;
                                                        this.o = stringArray[28] + _s.d_str(s) + stringArray[13] + this.ox + stringArray[21];
                                                        this.u = stringArray[40] + _s.d_str(oe) + stringArray[11] + (100 - this.ox) + stringArray[34];
                                                    }
                                                    try {
                                                        this.oa = Q;
                                                        if (this.oa) {
                                                            this.oV = cb[45] + t8.f(oE) + " " + _s.d_str(G);
                                                        }
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw _s.a(numberFormatException);
                                                    }
                                                    object = ks.Z();
                                                    try {
                                                        try {
                                                            _s _s6 = this;
                                                            if (object == null || ((int[])object).length <= 0) break block48;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw _s.a(numberFormatException);
                                                        }
                                                        bl2 = true;
                                                        break block49;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw _s.a(numberFormatException);
                                                    }
                                                }
                                                bl2 = false;
                                            }
                                            try {
                                                try {
                                                    this.l = bl2;
                                                    if (!this.l) break block50;
                                                    if (((int[])object).length <= 10) break block51;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw _s.a(numberFormatException);
                                                }
                                                n3 = ((int[])object).length - 10;
                                                break block52;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw _s.a(numberFormatException);
                                            }
                                        }
                                        n3 = 0;
                                    }
                                    int n5 = n3;
                                    int n6 = ((int[])object).length - n5;
                                    this.P = new int[n6];
                                    for (int i2 = 0; i2 < n6; ++i2) {
                                        try {
                                            _s2 = this;
                                            if (!bl) {
                                                this.P[i2] = ((int[])object)[n5 + i2];
                                                if (!bl) continue;
                                                break;
                                            }
                                            break block53;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw _s.a(numberFormatException);
                                        }
                                    }
                                    nArray = t8.Y((int[])object, ((int[])object).length);
                                    object = nArray;
                                    try {
                                        if (nArray != null) break block54;
                                        string2 = "";
                                        break block55;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw _s.a(numberFormatException);
                                    }
                                }
                                stringBuffer = new StringBuffer();
                                try {
                                    block58: {
                                        try {
                                            try {
                                                block56: {
                                                    try {
                                                        if (((int[])object)[0] != 1) break block56;
                                                        stringBuffer.append(cb[8]).append(((int[])object)[3]);
                                                        if (!bl) break block57;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw _s.a(numberFormatException);
                                                    }
                                                }
                                                if (((int[])object)[0] == 2) break block58;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw _s.a(numberFormatException);
                                            }
                                            if (((int[])object)[0] != 3) break block57;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw _s.a(numberFormatException);
                                        }
                                    }
                                    stringBuffer.append(((int[])object)[1]).append('-').append(((int[])object)[2]);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw _s.a(numberFormatException);
                                }
                            }
                            string2 = stringBuffer.toString();
                        }
                        object = string2;
                        try {
                            block59: {
                                try {
                                    if (string2.length() != 0) break block59;
                                    this.O = cb[44];
                                    if (!bl) break block50;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw _s.a(numberFormatException);
                                }
                            }
                            this.O = cb[30] + (String)object + cb[11] + t8.f(nArray[4]) + ")";
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw _s.a(numberFormatException);
                        }
                    }
                    try {
                        block60: {
                            try {
                                if (GameMidlet.a_m6 == null) break block60;
                                this.t = cb[6] + vo.b(GameMidlet.a_m6.kQ[0]);
                                this.x = cb[35] + c4.V(c4.T());
                                if (!bl) break block61;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw _s.a(numberFormatException);
                            }
                        }
                        this.t = cb[19];
                        _s2 = this;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                }
                stringArray = cb;
                this.x = stringArray[16];
            }
            this.L();
            string = this.oc;
            while (string.length() > 3) {
                try {
                    n2 = vo.GO.Q(string + cb[41]);
                    if (bl) break block62;
                    if (n2 <= this.r - 20) break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
                string = string.substring(0, string.length() - 1);
                if (!bl) continue;
            }
            n2 = string.equals(this.oc) ? 1 : 0;
        }
        if (n2 == 0) {
            string = string + cb[22];
        }
        this.oc = string;
    }

    private void L() {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        block25: {
            block24: {
                n12 = _9.z + 3;
                try {
                    n11 = d ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
                try {
                    try {
                        if (!d || this.w < 0) break block24;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                    n10 = 1;
                    break block25;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
            }
            n10 = 0;
        }
        try {
            n9 = n11 + n10;
            n8 = this.m ? 2 : 0;
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        try {
            n7 = n9 + n8 + 5;
            n6 = this.oa ? 1 : 0;
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        try {
            n5 = n7 + n6;
            n4 = this.l ? 3 : 0;
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        int n13 = n5 + n4;
        this.oT = 10 * _9.j;
        this.r = vo.N - 20;
        this.b = _s.b(25537, 7208194807604626692L);
        int n14 = _9.U + 10;
        try {
            _s _s2 = this;
            n3 = 4 + n13 * n12 + 4;
            n2 = this.m ? this.oT + 4 : 0;
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        try {
            this.oj = n3 + n2;
            if (!d) {
                this.oj = 4 + n12 * 2 + 4;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        this.W = this.oL = n14 + 6;
        this.A = this.W + 4;
        this.f = this.b + 10;
        this.S = this.r - 20;
        this.e = this.A + n13 * n12 + 4;
        n12 = vo.m - vo.y;
        if (vo.l[0] != null) {
            n12 = vo.l[0].X;
        }
        try {
            this.I = this.oL + this.oj - n12 + 2;
            if (this.I < 0) {
                this.I = 0;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        try {
            if (this.oi > this.I) {
                this.oi = this.I;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
    }

    public final void i() {
        block23: {
            int n2;
            block22: {
                String string;
                try {
                    string = d5.t ? cb[20] : cb[9];
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
                String string2 = string;
                try {
                    try {
                        if (this.g != null && string2.equals(this.g.R)) break block22;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                    this.g = new li(string2, 2);
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
            }
            try {
                if (this.od != oW) {
                    this.T();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw _s.a(numberFormatException);
            }
            try {
                if (!d || this.w <= 0) break block23;
            }
            catch (NumberFormatException numberFormatException) {
                throw _s.a(numberFormatException);
            }
            int n3 = oo - (int)((long)vo.I() - this.Z);
            try {
                n2 = n3 < 0 ? 0 : n3;
            }
            catch (NumberFormatException numberFormatException) {
                throw _s.a(numberFormatException);
            }
            int n4 = n2;
            try {
                if (n2 != this.w) {
                    this.w = n4;
                    this.L();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw _s.a(numberFormatException);
            }
        }
        long l10 = vo.I();
        try {
            if (l10 - this.o1 >= _s.c(18428, 6661308272018459122L)) {
                this.o1 = l10;
                ks.p();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        try {
            if (l10 - this.L >= _s.c(30351, 6481223621648070784L)) {
                this.L = l10;
                ks.T();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
    }

    public final void l() {
        block12: {
            int n2;
            block11: {
                try {
                    super.l();
                    if (this.I <= 0) {
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
                n2 = _9.z + 3;
                try {
                    try {
                        if (!vo.g(2)) break block11;
                        this.oi -= n2;
                        if (this.oi >= 0) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                    this.oi = 0;
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
            }
            try {
                try {
                    if (!vo.g(8)) break block12;
                    this.oi += n2;
                    if (this.oi <= this.I) break block12;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
                this.oi = this.I;
            }
            catch (NumberFormatException numberFormatException) {
                throw _s.a(numberFormatException);
            }
        }
    }

    public final void K(int n2, int n3) {
        block17: {
            String string;
            String[] stringArray;
            String string2;
            li li2;
            li li3;
            block21: {
                block20: {
                    boolean bl;
                    block19: {
                        block18: {
                            try {
                                if (n2 == 0) {
                                    new me().l();
                                    return;
                                }
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw _s.a(numberFormatException);
                            }
                            try {
                                try {
                                    if (n2 != 2) break block17;
                                    if (d5.t) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw _s.a(numberFormatException);
                                }
                                bl = true;
                                break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw _s.a(numberFormatException);
                            }
                        }
                        bl = false;
                    }
                    try {
                        d5.t = bl;
                        if (bl) {
                            ks.F();
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                    try {
                        li li4 = null;
                        _s _s2 = this;
                        li3 = li4;
                        li2 = li4;
                        if (!d5.t) break block20;
                        string2 = cb[4];
                        break block21;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                }
                stringArray = cb;
                string2 = stringArray[31];
            }
            li2 = new li(string2, 2);
            this.g = li2;
            if (d5.t) {
                stringArray = cb;
                string = stringArray[18];
            } else {
                string = cb[23];
            }
            vo.I(string);
            return;
        }
        _s _s3 = this;
        try {
            if (_s3.q != null) {
                _s3.q.P();
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        d9.d9_P().P();
    }

   public final void v(Graphics param1) {
      // $FF: Couldn't be decompiled
   }

    private int W(Graphics graphics, int n2) {
        try {
            if (!this.l) {
                return n2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw _s.a(numberFormatException);
        }
        int n3 = _9.z + 3;
        graphics.setColor(0);
        vo.S.R(graphics, cb[0], vo.f, n2, 2);
        n2 += n3;
        int n4 = this.P.length;
        int n5 = 12 * _9.j;
        int n6 = 2 * _9.j;
        int n7 = this.r - 20;
        if (n4 * (n5 + n6) - n6 > n7 && (n5 = (n7 - (n4 - 1) * n6) / n4) < 2 * _9.j) {
            n5 = 2 * _9.j;
        }
        n7 = vo.f - (n4 * (n5 + n6) - n6) / 2;
        int n8 = 0;
        while (true) {
            int n9;
            int n10;
            int n11;
            int n12;
            int n13;
            block10: {
                block9: {
                    try {
                        try {
                            if (n8 >= n4) break;
                            n13 = n7;
                            n12 = n2;
                            n11 = n5;
                            n10 = n3 - 2;
                            if (this.P[n8] != 1) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw _s.a(numberFormatException);
                        }
                        n9 = _s.b(5719, 2026390998902911134L);
                        break block10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                }
                n9 = _s.b(19666, 2236189255377185306L);
            }
            w1.f(n13, n12, n11, n10, n9, graphics);
            n7 += n5 + n6;
            ++n8;
        }
        graphics.setColor(0);
        vo.S.R(graphics, this.O, vo.f, n2 += n3, 2);
        return n2 + n3;
    }

   public final void y(Graphics var1) {
      this.v(var1);
      super.y(var1);
   }

   private static int c(String var0) {
      String var1;
      String var10000 = var1 = var0.toLowerCase();
      String[] var5 = cb;
      int var2;
      if ((var2 = var10000.indexOf(var5[25])) == -1) {
         var2 = var1.indexOf(var5[36]);
      }

      try {
         if (var2 == -1) {
            return -1;
         }
      } catch (NumberFormatException var11) {
         throw a(var11);
      }

      StringBuffer var12 = new StringBuffer();
      boolean var3 = false;
      var2 = var2;

      while(var2 < var0.length()) {
         char var4;
         char var14 = var4 = var0.charAt(var2);

         label59: {
            label58: {
               try {
                  if (var14 >= '0' && var4 <= '9') {
                     break label58;
                  }
               } catch (NumberFormatException var10) {
                  throw a(var10);
               }

               try {
                  if (var3) {
                     break;
                  }
                  break label59;
               } catch (NumberFormatException var9) {
                  throw a(var9);
               }
            }

            var12.append(var4);
            var3 = true;
         }

         try {
            ++var2;
         } catch (NumberFormatException var8) {
            throw a(var8);
         }
      }

      try {
         if (var12.length() == 0) {
            return -1;
         }
      } catch (NumberFormatException var7) {
         throw a(var7);
      }

      try {
         return Integer.parseInt(var12.toString());
      } catch (NumberFormatException var6) {
         return -1;
      }
   }

    private static long[] i(String string) {
        StringBuffer stringBuffer;
        StringBuffer stringBuffer2;
        block25: {
            int n2;
            int n3 = string.lastIndexOf(47);
            try {
                if (n3 == -1) {
                    return null;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw _s.a(numberFormatException);
            }
            stringBuffer2 = new StringBuffer();
            for (int i2 = n3 - 1; i2 >= 0; --i2) {
                block23: {
                    n2 = string.charAt(i2);
                    if (n2 < 48) break block23;
                    try {
                        block26: {
                            if (n2 > 57) break block23;
                            break block26;
                        }
                        stringBuffer2.insert(0, (char)n2);
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                }
                try {
                    if (n2 != 32) break;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
            }
            stringBuffer = new StringBuffer();
            for (n2 = n3 + 1; n2 < string.length(); ++n2) {
                char c10;
                block24: {
                    c10 = string.charAt(n2);
                    if (c10 < '0') break block24;
                    try {
                        block27: {
                            if (c10 > '9') break block24;
                            break block27;
                        }
                        stringBuffer.append(c10);
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw _s.a(numberFormatException);
                    }
                }
                try {
                    if (c10 != ' ') break;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
            }
            if (stringBuffer2.length() == 0) return null;
            try {
                if (stringBuffer.length() != 0) break block25;
                return null;
            }
            catch (NumberFormatException numberFormatException) {
                throw _s.a(numberFormatException);
            }
        }
        try {
            long[] lArray = new long[2];
            long[] lArray2 = lArray;
            lArray[0] = Long.parseLong(stringBuffer2.toString());
            lArray2[1] = Long.parseLong(stringBuffer.toString());
            return lArray2;
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private static String d_str(long l10) {
        String string = String.valueOf(l10);
        StringBuffer stringBuffer = new StringBuffer();
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuffer.append(string.charAt(i2));
            int n3 = n2 - i2 - 1;
            try {
                try {
                    if (n3 <= 0 || n3 % 3 != 0) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw _s.a(numberFormatException);
                }
                stringBuffer.append('.');
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                throw _s.a(numberFormatException);
            }
        }
        return stringBuffer.toString();
    }

   static {
      int var15 = 0;

      String[] var21 = new String[]{
         "10 ván gần nhất", // [0]
         "Auto: ", // [1]
         "Đang tự tải, chờ giây lát...", // [2]
         " giây", // [3]
         "Dừng auto", // [4]
         "Trạng thái ván chơi", // [5]
         "Xu: ", // [6]
         "Bật", // [7]
         "bệt", // [8]
         "Bắt đầu auto", // [9]
         "Cửa: ", // [10]
         " (", // [11]
         "AUTO TÀI XỈU", // [12]
         " (", // [13]
         "Thời gian chờ", // [14]
         "Tiền: ", // [15]
         "Xu kiếm được: --", // [16]
         "đặt", // [17]
         "Đã bật auto Tài Xỉu.", // [18]
         "Xu: --", // [19]
         "Dừng auto", // [20]
         "%)", // [21]
         "...", // [22]
         "Đã dừng auto Tài Xỉu.", // [23]
         "Còn ", // [24]
         "còn lại", // [25]
         "Bật", // [26]
         "Tắt", // [27]
         "Tài: ", // [28]
         "Tắt", // [29]
         "Cầu ", // [30]
         "Bắt đầu auto", // [31]
         "Thời gian chờ", // [32]
         "Chưa có dữ liệu ván Tài Xỉu", // [33]
         "%)", // [34]
         "Xu kiếm được: ", // [35]
         "thời gian", // [36]
         "Trạng thái ván chơi", // [37]
         "Cửa: ", // [38]
         "Auto: ", // [39]
         "Xỉu: ", // [40]
         "...", // [41]
         "Tiền: ", // [42]
         "Cài đặt", // [43]
         "Cầu: chưa rõ", // [44]
         "Bạn đã đặt: " // [45]
      };
      cb = var21;
      long var8 = 3156227575345443386L;
      long[] var14 = new long[10];
      int var11 = 0;
      String var12 = "Aô\u0088,\u000bGI³wd\nNïA\u0081+a¹×UUa¬\u0097\b}Ðº\u009cbù\r\u0014\u0017ÎÂK¢\u001eáí\u0096óós°\u008d\u0099\u00860¾m\u0002Â]ÂÇ\u0094d¹k¸\u0086µ";
      int var13 = "Aô\u0088,\u000bGI³wd\nNïA\u0081+a¹×UUa¬\u0097\b}Ðº\u009cbù\r\u0014\u0017ÎÂK¢\u001eáí\u0096óós°\u008d\u0099\u00860¾m\u0002Â]ÂÇ\u0094d¹k¸\u0086µ".length();
      int var10 = 0;

      label53:
      while (var10 < var13 || _s.d) {
         int var34 = var10;
         var10 += 8;
         byte[] var15b = var12.substring(var34, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var27 = var14;
         var34 = var11++;
         long var46 = ((long)var15b[0] & 255L) << 56 | ((long)var15b[1] & 255L) << 48 | ((long)var15b[2] & 255L) << 40 | ((long)var15b[3] & 255L) << 32 | ((long)var15b[4] & 255L) << 24 | ((long)var15b[5] & 255L) << 16 | ((long)var15b[6] & 255L) << 8 | (long)var15b[7] & 255L;
         byte var54 = -1;

         while(true) {
            long var65 = var46 ^ var8;
            switch (var54) {
               case 0:
                  var27[var34] = var65;
                  if (var10 >= var13) {
                     db = var14;
                     gb = new Integer[10];
                     long var0 = 3566895525589985705L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "mñ\u0090\u0001\u009c° XhqÆ\u001eo\u008c\u0091=\u0016\u009f*ALÿ*a";
                     int var5 = "mñ\u0090\u0001\u009c° XhqÆ\u001eo\u008c\u0091=\u0016\u009f*ALÿ*a".length();
                     int var2 = 0;

                     do {
                        var34 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var34, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var34 = var3++;
                        var65 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        var54 = -1;
                        var6[var34] = var65;
                     } while(var2 < var5);

                     hb = var6;
                     ib = new Long[3];
                     ow = "";
                     oo = -1;
                     break label53;
                  }
                  break;
               default:
                  var27[var34] = var65;
                  if (var10 < var13) {
                     continue label53;
                  }

                  var12 = "B\u008fM\u0014\u001eÊ\b§Âõu\"A×74";
                  var13 = "B\u008fM\u0014\u001eÊ\b§Âõu\"A×74".length();
                  var10 = 0;
            }

            var34 = var10;
            var10 += 8;
            var15b = var12.substring(var34, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var27 = var14;
            var34 = var11++;
            var46 = ((long)var15b[0] & 255L) << 56 | ((long)var15b[1] & 255L) << 48 | ((long)var15b[2] & 255L) << 40 | ((long)var15b[3] & 255L) << 32 | ((long)var15b[4] & 255L) << 24 | ((long)var15b[5] & 255L) << 16 | ((long)var15b[6] & 255L) << 8 | (long)var15b[7] & 255L;
            var54 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9932;
      if (gb[var3] == null) {
         gb[var3] = new Integer((int)(db[var3] ^ var1));
      }

      return gb[var3];
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 19982) & 32767;
      if (ib[var3] == null) {
         ib[var3] = new Long(hb[var3] ^ var1);
      }

      return ib[var3];
   }
}
