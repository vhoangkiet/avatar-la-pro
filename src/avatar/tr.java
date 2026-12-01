package avatar;

import vn.lapro.GameMidlet;

import javax.microedition.lcdui.Graphics;
import java.util.Vector;

public final class tr {
   public static boolean E;
   private static mr Q;
   private static int B;
   private static final mh[] J;
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   public static void e(Graphics var0) {
      if (vo.Z_bool() && !(vo.GB instanceof _s) || vo.GB == _u.G || vo.GB == _h.W()) {
         G(var0);
      }

   }

   public static void S(Graphics var0) {
      G(var0);
   }

   public static boolean d() {
      return ed.X && System.currentTimeMillis() - vo.GC > a(31166, 3356970609418184699L);
   }

    public static void G(Graphics graphics) {
        block57: {
            Object object;
            block53: {
                String string;
                StringBuffer stringBuffer;
                block55: {
                    long l10;
                    block56: {
                        long l11;
                        block54: {
                            Object object2;
                            int n2;
                            Vector<String> vector;
                            Graphics graphics2;
                            boolean bl;
                            block49: {
                                block48: {
                                    block47: {
                                        int n3;
                                        bl = _j.c();
                                        try {
                                            n3 = _j.n != null ? 34 : 15;
                                        }
                                        catch (kd kd2) {
                                            throw tr.a(kd2);
                                        }
                                        B = n3;
                                        Q = vo.GA;
                                        if (!_j.T) break block57;
                                        vo.M(graphics);
                                        graphics2 = graphics;
                                        vector = new Vector<String>();
                                        vector.addElement(a[15]);
                                        vector.addElement(a[17] + _t.o().HD.L() + a[3] + GameMidlet.a_cv.z + a[12] + GameMidlet.a_cv.O + "%");
                                        vector.addElement(a[14] + vo.b(GameMidlet.a_m6.kQ[0]) + a[4] + vo.b(GameMidlet.a_m6.kQ[2]) + a[6] + vo.b(GameMidlet.a_m6.k5) + a[7]);
                                        vector.addElement(a[8] + c4.V(c4.T()));
                                        if (!(vo.GB instanceof _p)) break block47;
                                        try {
                                            block58: {
                                                vector.addElement(a[21] + vo.b(_p.zD) + a[1] + vo.b(_p.q));
                                                if (dr.u().J != 16) break block47;
                                                break block58;
                                            }
                                            vector.addElement(a[18] + vo.b(_p.A));
                                        }
                                        catch (kd kd4) {
                                            throw tr.a(kd4);
                                        }
                                    }
                                    if (GameMidlet.a_int != 10) break block48;
                                    try {
                                        block59: {
                                            if (GameMidlet.a_m6 == null) break block48;
                                            break block59;
                                        }
                                        vector.addElement(a[5] + _6.S() + "/" + eu.v().u());
                                        vector.addElement(a[2] + _6.t_int() + "/" + eu.v().n());
                                    }
                                    catch (kd kd6) {
                                        throw tr.a(kd6);
                                    }
                                }
                                try {
                                    if (E) {
                                        vector.addElement(GameMidlet.a_m6.H + ":" + GameMidlet.a_m6.G);
                                    }
                                }
                                catch (kd kd7) {
                                    throw tr.a(kd7);
                                }
                                if (wx.i) {
                                    n2 = 0;
                                    do {
                                        object = to.e;
                                        if (n2 >= ((qk)object).Q.size()) break;
                                        try {
                                            if (!bl) break block49;
                                            object2 = to.e.V(n2);
                                            try {
                                                if (((t6)object2).O(a[19]) > 0) {
                                                    vector.addElement(((t6)object2).Q(a[0]) + a[10] + ((t6)object2).Q(a[13]));
                                                }
                                            }
                                            catch (kd kd8) {
                                                throw tr.a(kd8);
                                            }
                                        }
                                        catch (kd kd9) {}
                                        ++n2;
                                    } while (bl);
                                }
                                graphics2.setClip(2, B, 120, 200);
                            }
                            try {
                                for (n2 = 0; n2 < vector.size(); ++n2) {
                                    int n4;
                                    block51: {
                                        try {
                                            if (J[n2] == null) {
                                                tr.J[n2] = new mh((String)vector.elementAt(n2), vo.GA.Q((String)vector.elementAt(n2)));
                                            }
                                        }
                                        catch (kd kd10) {
                                            throw tr.a(kd10);
                                        }
                                        object2 = J[n2];
                                        J[n2].i = (String)vector.elementAt(n2);
                                        ((mh)object2).N = vo.GA.Q((String)vector.elementAt(n2));
                                        n4 = 0;
                                        try {
                                            if (((mh)object2).N <= 120) break block51;
                                            ((mh)object2).R(70);
                                            if (((mh)object2).t < 0) break block51;
                                        }
                                        catch (kd kd11) {
                                            throw tr.a(kd11);
                                        }
                                        n4 = ((mh)object2).t;
                                    }
                                    Q.R(graphics2, ((mh)object2).i, 2 - n4, B, 0);
                                    B += 12;
                                    if (bl) continue;
                                    break;
                                }
                            }
                            catch (Exception exception) {
                                Exception exception2 = exception;
                                exception.printStackTrace();
                            }
                            try {
                                try {
                                    B -= 12;
                                    graphics.setClip(0, 0, vo.N, vo.m);
                                    if (!r.V || System.currentTimeMillis() - r.z >= (long)(r.j * 60 * 1000)) break block53;
                                }
                                catch (kd kd12) {
                                    throw tr.a(kd12);
                                }
                                if (m9.r == 6) break block53;
                            }
                            catch (kd kd13) {
                                throw tr.a(kd13);
                            }
                            String[] stringArray = a;
                            stringBuffer = new StringBuffer().append(stringArray[11]);
                            long l12 = (long)(r.j * 60 * 1000) - (System.currentTimeMillis() - r.z);
                            l10 = l12 / tr.a(29901, 4790540544942615179L);
                            l11 = l10 / tr.a(10087, 2454863878437140768L);
                            long l13 = l11 / tr.a(9062, 4868364708339088674L);
                            l10 %= tr.a(9062, 4868364708339088674L);
                            l11 %= tr.a(9062, 4868364708339088674L);
                            l13 %= tr.a(9062, 4868364708339088674L);
                            try {
                                if (l13 <= 0L) break block54;
                                string = l13 + ":" + l11 + ":" + l10;
                                break block55;
                            }
                            catch (kd kd14) {
                                throw tr.a(kd14);
                            }
                        }
                        try {
                            if (l11 <= 0L) break block56;
                            string = l11 + ":" + l10;
                            break block55;
                        }
                        catch (kd kd15) {
                            throw tr.a(kd15);
                        }
                    }
                    try {
                        string = l10 > 0L ? String.valueOf(l10) : "";
                    }
                    catch (kd kd16) {
                        throw tr.a(kd16);
                    }
                }
                Q.R(graphics, stringBuffer.append(string).toString(), vo.c.e, vo.c.X + 12, vo.c.A);
                return;
            }
            if (m9.r == 6) {
                String string;
                Object object3;
                Graphics graphics3;
                mr mr2;
                String[] stringArray = a;
                object = new StringBuffer(stringArray[9]);
                try {
                    mr2 = Q;
                    graphics3 = graphics;
                    object3 = object;
                    string = d9.G % 2 == 0 ? String.valueOf(eg.L) : String.valueOf(eg.n);
                }
                catch (kd kd17) {
                    throw tr.a(kd17);
                }
                mr2.R(graphics3, ((StringBuffer)object3).append(string).toString(), vo.c.e, vo.c.X + 12, vo.c.A);
                return;
            }
            try {
                if (m9.r == 58) {
                    Q.R(graphics, a[20] + f.O, vo.c.e, vo.c.X + 12, vo.c.A);
                    return;
                }
            }
            catch (kd kd18) {
                throw tr.a(kd18);
            }
            try {
                if (vo.GB == _h.W()) {
                    vo.GA.R(graphics, a[16] + vo.b(_h.w), vo.f, 14, 2);
                }
            }
            catch (kd kd19) {
                throw tr.a(kd19);
            }
        }
    }

   static {
      String[] var13 = new String[]{
         "label", // [0]
         " - KCX: ", // [1]
         "Hồ cá: ", // [2]
         " - LV: ", // [3]
         "xu - ", // [4]
         "Chuồng trại: ", // [5]
         "L - ", // [6]
         "LK", // [7]
         "Xu kiếm được: ", // [8]
         "Số câu đúng: ", // [9]
         ": ", // [10]
         "Farming: ", // [11]
         " + ", // [12]
         "counter", // [13]
         "Số dư : ", // [14]
         "Avatar MOD - LAPRO Community", // [15]
         "Số lần quay: ", // [16]
         "Tài khoản: ", // [17]
         "Cá mập: ", // [18]
         "number", // [19]
         "Số câu đúng: ", // [20]
         "Số cá: " // [21]
      };
      a = var13;
      long var0 = 5415312707223030755L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "\t\\e\t²Ù\"\u0080i6c\u0087Ó\u009eòÿ";
      int var5 = "\t\\e\t²Ù\"\u0080i6c\u0087Ó\u009eòÿ".length();
      int var2 = 0;

      label44:
      while(true) {
         int var26 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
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
                     b = var6;
                     c = new Long[4];
                     E = false;
                     J = new mh[15];
                  }
                  break;
               default:
                  var19[var26] = var54;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\b¨éß )výe±TÌ\u0082}øØ";
                  var5 = "\b¨éß )výe±TÌ\u0082}øØ".length();
                  var2 = 0;
            }

            var26 = var2;
            var2 += 8;
            var7 = var4.substring(var26, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var19 = var6;
            var26 = var3++;
            var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var44 = 0;
         }
      }
   }

   private static kd a(kd var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 24134) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
