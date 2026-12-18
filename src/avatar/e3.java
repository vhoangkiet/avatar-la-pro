package avatar;

import vn.lapro.GameMidlet;

import java.util.Vector;

public final class e3 {
   private static final String[] a;
   private static final long b;
   private static long[] c;
   private static Long[] d;

    public final void L(t6 var1_1) { }

   public final void X(t6 var1) {
      v(var1);
      this.c();
      a();
      _6.w();
      _6.W();
      Vector var4 = new Vector();
      this.d(var4);
      sleep(a(28827, 461252902615004067L));
      _6.w().M();
      qz.D(25, a(4007, 6914711584319622302L));
      sleep(a(22662, 4418486938804100022L));

      for(int var2 = 0; var2 < var4.size(); ++var2) {
         s(((mq)var4.elementAt(var2)).A);
         sleep(a(3105, 7708531112431996698L));
      }

      vo.I(a[4]);
   }

   public void d(Vector param1) {
      // Thu hoạch/bán vật nuôi đã gần hết vòng đời.
      // Dựng lại từ bytecode gốc (Avatar_LAPRO.jar): trước đây hàm này rỗng
      // do CFR không decompile được, nên "chăm farm" chỉ care mà không bán.
      for (int var2 = 0; var2 < _6._S.size(); ++var2) {
         mq var3 = (mq)_6._S.elementAt(var2);
         ul var4 = t1.L(var3.A);
         if (var3.E > var4.Y * 60) {
            if (var4.H != 0) {
               int var5 = 1;
               while (var5 < 60) {
                  if (var4.Z.indexOf(a[1] + var5 + a[9]) != -1) {
                     if (var5 * 24 * 60 - var3.E < 120) {
                        param1.addElement(var3);
                     }
                     break;
                  }
                  ++var5;
               }
               if (var5 >= 60) {
                  param1.addElement(var3);
               }
            } else {
               param1.addElement(var3);
            }
         }
      }
      for (int var6 = 0; var6 < param1.size(); ++var6) {
         w((mq)param1.elementAt(var6));
         sleep(a(3105, 7708531112431996698L));
      }
   }

   public static void v(t6 var0) {
      String[] var2 = a;
      // farmCodeData có thể rỗng hoặc thiếu quick-buy-products/quick-care
      // (nhất là khi dùng backend giả lập). Thiếu thì bỏ qua, KHÔNG làm chết
      // luồng chăm farm; các bước care/harvest bên dưới vẫn phải chạy.
      try {
         qk var1 = var0.V(var2[3]);
         sa.r().F(Integer.parseInt(var1.P(0)), (byte)Integer.parseInt(var1.P(1)), Integer.parseInt(var1.P(2)));
      } catch (Exception var4) {
         var4.printStackTrace();
      }
      try {
         qk var3 = var0.V(var2[7]);
         sr.S().C(Integer.parseInt(var3.P(0)), Integer.parseInt(var3.P(1)), Integer.parseInt(var3.P(2)));
      } catch (Exception var5) {
         var5.printStackTrace();
      }
      ep.u().U(_6._v, 0, 100);
      _6.w().j(12, -1);
      sleep(a(23483, 4790496244120131727L));
   }

   public static void s(int var0) {
      de.T = true;
      StringBuffer var10000 = new StringBuffer();
      String[] var3 = a;
      vo.a(var10000.append(var3[6]).append(t1.L(var0).V).append(var3[0]).toString());
      _6.w();
      _6.r(var0);
      long var1 = System.currentTimeMillis();

      while(true) {
         try {
            do {
               if (!de.T) {
                  return;
               }

               sleep(a(26427, 7260813240012022798L));
            } while(System.currentTimeMillis() - var1 <= a(9699, 3554397180275877598L));
         } catch (NumberFormatException var4) {
            throw a(var4);
         }

         de.T = false;
         qz.N();
      }
   }

    public void c() {
        int n2;
        int n3 = _6._h.size();
        int[] nArray = new int[n3];
        int n4 = 0;
        for (n2 = 0; n2 < n3; ++n2) {
            mu mu2;
            block15: {
                mu2 = (mu)_6._h.elementAt(n2);
                try {
                    try {
                        ((mu)_6._h.elementAt(n2)).O = false;
                        if (mu2.Z == 5 && mu2.V != -1) break block15;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw e3.a(numberFormatException);
                    }
                    nArray[n2] = -1;
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw e3.a(numberFormatException);
                }
            }
            nArray[n2] = mu2.V;
            ++n4;
            de.O = true;
            ++de.U;
            ep.u().n(_6._v, n2);
            _6.w().I(mu2, 1);
            mu2.Z = 0;
            m9.d[mu2.W * m9.h + mu2.x] = mu2.f;
            mu2.V = -1;
        }
        try {
            if (n4 == 0) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw e3.a(numberFormatException);
        }
        e3.r(0);
        n2 = 0;
        while (true) {
            block16: {
                try {
                    try {
                        try {
                            if (n2 >= n3) break;
                            if (nArray[n2] == -1) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw e3.a(numberFormatException);
                        }
                        ep.u().B(_6._v, n2, -1);
                        _6.w();
                        if (!_6.F((short)nArray[n2], n3)) break block16;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw e3.a(numberFormatException);
                    }
                    de.Q = true;
                    ++de.c;
                    ep.u().B(_6._v, n2, (short)nArray[n2]);
                }
                catch (NumberFormatException numberFormatException) {
                    throw e3.a(numberFormatException);
                }
            }
            ++n2;
        }
        e3.r(1);
    }

   private static void r(int param0) {
      // Chờ packet chăm sóc được xử lý (de.U/de.c) rồi mới đi tiếp.
      long var1 = System.currentTimeMillis();
      while (true) {
         if (param0 == 0) {
            if (de.U <= 0) {
               return;
            }
         } else if (de.c <= 0) {
            return;
         }
         sleep(a(26427, 7260813240012022798L));
         if (System.currentTimeMillis() - var1 > a(9699, 3554397180275877598L)) {
            if (param0 == 0) {
               de.U = 0;
            } else {
               de.c = 0;
            }
            qz.N();
         }
      }
   }

   public static void e(int param0) {
      // Chờ packet thu hoạch/bán (de.O/de.Q).
      long var1 = System.currentTimeMillis();
      while (true) {
         if (param0 == 0) {
            if (!de.O) {
               return;
            }
         } else if (!de.Q) {
            return;
         }
         sleep(a(13635, 8774081506367403634L));
         if (System.currentTimeMillis() - var1 > a(31418, 1513300734221662604L)) {
            if (param0 == 0) {
               de.O = false;
            } else {
               de.Q = false;
            }
            qz.N();
         }
      }
   }

    public static void a() {
        try {
            if (_6.q == 0) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw e3.a(numberFormatException);
        }
        _6.w().G();
        short s10 = _6.q;
        if (_6._U == 0) {
            _6.w().d(2);
            sleep(e3.a(28827, 461252902615004067L));
            l l10 = t1.C(s10);
            int n2 = 0;
            while (true) {
                block15: {
                    y y2;
                    block14: {
                        block13: {
                            try {
                                try {
                                    if (n2 >= l10.z.length) break;
                                    if (l10.z[n2] >= 100) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw e3.a(numberFormatException);
                                }
                                y2 = _6.Z(l10.z[n2]);
                                break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw e3.a(numberFormatException);
                            }
                        }
                        y2 = _6.x(l10.z[n2]);
                    }
                    y y3 = y2;
                    try {
                        try {
                            if (y2 != null && y3.c >= l10.B[n2]) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw e3.a(numberFormatException);
                        }
                        return;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw e3.a(numberFormatException);
                    }
                }
                ++n2;
            }
            ep.u().G(s10);
        }
        _z.C().h();
    }

    public static void h() {
        block17: {
            block15: {
                block13: {
                    if (m9.r == -1) break block13;
                    try {
                        block16: {
                            if (m9.r == 24) break block13;
                            break block16;
                        }
                        sa.r().D(8);
                        qz.D(-1, e3.a(16165, 2151080270122613785L));
                        sleep(e3.a(13531, 7190923763054508008L));
                    }
                    catch (Exception exception) {
                        throw e3.a(exception);
                    }
                }
                try {
                    if (m9.r == -1) {
                        _w.S().o = (int)b;
                        sa.r().D(10);
                        vo.a(a[10]);
                        qz.D(25, e3.a(4007, 6914711584319622302L));
                        sleep(e3.a(18119, 5979063544728651253L));
                    }
                }
                catch (Exception exception) {
                    throw e3.a(exception);
                }
                if (m9.r != 25) break block17;
                try {
                    block14: {
                        if (_6._h == null) break block14;
                        try {
                            block18: {
                                if (_6._v != GameMidlet.a_m6.Y) break block14;
                                break block18;
                            }
                            _6.w().K(_6._v, _6._h, _6._S, _6._x, _6.S, _6.q, _6._U);
                            break block15;
                        }
                        catch (Exception exception) {
                            throw e3.a(exception);
                        }
                    }
                    vo.e();
                    _6.w().R(GameMidlet.a_m6.Y, true);
                }
                catch (Exception exception) {}
            }
            qz.D(24, e3.a(4007, 6914711584319622302L));
            sleep(e3.a(13127, 1984806923401490553L));
        }
    }

   private static void w(mq var0) {
      vo.a(a[8]);
      de.i = true;
      ep.u().P(_6._v, (byte)var0.Y);
      long var1 = System.currentTimeMillis();

      while(true) {
         try {
            do {
               if (!de.i) {
                  return;
               }

               sleep(a(26427, 7260813240012022798L));
            } while(System.currentTimeMillis() - var1 <= a(9699, 3554397180275877598L));
         } catch (NumberFormatException var3) {
            throw a(var3);
         }

         de.i = false;
         qz.N();
      }
   }

    public static int[][] J(String string) {
        int n2;
        Vector<Integer> vector;
        Vector<Integer> vector2;
        block17: {
            vector2 = new Vector<Integer>();
            vector = new Vector<Integer>();
            if (string == null) break block17;
            int n3 = 0;
            n2 = string.length();
            while (n3 < n2) {
                int n4;
                String string2;
                int n5 = string.indexOf(44, n3);
                if (n5 == -1) {
                    string2 = string.substring(n3);
                    n3 = n2;
                } else {
                    string2 = string.substring(n3, n5);
                    n3 = n5 + 1;
                }
                string2 = string2.trim();
                n5 = string2.indexOf(58);
                if (n5 <= 0) {
                    try {
                        n4 = Integer.parseInt(string2);
                        try {
                            if (n4 < 0) continue;
                            vector2.addElement(new Integer(n4));
                            vector.addElement(new Integer(-1));
                            continue;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw e3.a(numberFormatException);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        continue;
                    }
                }
                try {
                    n4 = Integer.parseInt(string2.substring(0, n5).trim());
                    n5 = Integer.parseInt(string2.substring(n5 + 1).trim());
                    if (n4 < 0) continue;
                    try {
                        block18: {
                            if (n5 <= 0) continue;
                            break block18;
                        }
                        vector2.addElement(new Integer(n4));
                        vector.addElement(new Integer(n5));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw e3.a(numberFormatException);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                }
            }
        }
        int[][] nArray = new int[vector2.size()][2];
        try {
            for (n2 = 0; n2 < vector2.size(); ++n2) {
                nArray[n2][0] = (Integer)vector2.elementAt(n2);
                nArray[n2][1] = (Integer)vector.elementAt(n2);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw e3.a(numberFormatException);
        }
        return nArray;
    }

    private static int X(int n2, boolean bl) {
        int n3 = 0;
        for (int i2 = 0; i2 < _6._S.size(); ++i2) {
            mq mq2 = (mq)_6._S.elementAt(i2);
            boolean bl2 = mq2 instanceof mo;
            try {
                try {
                    if (bl2 != bl || mq2.A != n2) continue;
                }
                catch (NumberFormatException numberFormatException) {
                    throw e3.a(numberFormatException);
                }
                ++n3;
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                throw e3.a(numberFormatException);
            }
        }
        return n3;
    }

   private void u(int[][] var1, boolean var2) {
      for(int var3 = _6._S.size() - 1; var3 >= 0; --var3) {
         mq var4;
         if ((var4 = (mq)_6._S.elementAt(var3)) instanceof mo == var2) {
            boolean var5 = false;
            int var6 = 0;

            label38: {
               while(true) {
                  try {
                     if (var6 >= var1.length) {
                        break label38;
                     }

                     if (var1[var6][0] == var4.A) {
                        break;
                     }
                  } catch (NumberFormatException var8) {
                     throw a(var8);
                  }

                  ++var6;
               }

               var5 = true;
            }

            try {
               if (!var5) {
                  w(var4);
                  sleep(a(5233, 8710926466050709323L));
               }
            } catch (NumberFormatException var7) {
               throw a(var7);
            }
         }
      }

   }

    public void u() {
        int[][] nArray = e3.J(o.Q);
        this.u(nArray, false);
        block8: for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n2;
            _6.w();
            int n3 = _6.R(nArray[i2][0]);
            if (n3 <= 0) continue;
            int n4 = 10 + _6._x;
            int n5 = 0;
            int n6 = 0;
            try {
                n2 = o.F > 0 ? o.F : nArray[i2][1];
            }
            catch (NumberFormatException numberFormatException) {
                throw e3.a(numberFormatException);
            }
            int n7 = n2;
            try {
                while (true) {
                    try {
                        try {
                            if (n6 >= 30 || e3.X(nArray[i2][0], false) + n5 >= n7) continue block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw e3.a(numberFormatException);
                        }
                        if (n4 - _6.S() - n5 * n3 < n3) continue block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw e3.a(numberFormatException);
                    }
                    e3.s(nArray[i2][0]);
                    sleep(e3.a(3105, 7708531112431996698L));
                    ++n5;
                    ++n6;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw e3.a(numberFormatException);
            }
        }
    }

    public void J() {
        int[][] nArray = e3.J(o.P);
        this.u(nArray, true);
        block8: for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n2;
            _6.w();
            int n3 = _6.h(nArray[i2][0]);
            if (n3 <= 0) continue;
            int n4 = 2 + _6.S;
            int n5 = 0;
            int n6 = 0;
            try {
                n2 = o.F > 0 ? o.F : nArray[i2][1];
            }
            catch (NumberFormatException numberFormatException) {
                throw e3.a(numberFormatException);
            }
            int n7 = n2;
            try {
                while (true) {
                    try {
                        try {
                            if (n6 >= 30 || e3.X(nArray[i2][0], true) + n5 >= n7) continue block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw e3.a(numberFormatException);
                        }
                        if (n4 - _6.t_int() - n5 * n3 < n3) continue block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw e3.a(numberFormatException);
                    }
                    e3.s(nArray[i2][0]);
                    sleep(e3.a(3105, 7708531112431996698L));
                    ++n5;
                    ++n6;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw e3.a(numberFormatException);
            }
        }
    }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var15 = new String[]{
         "...", // [0]
         "Thời gian sống: ", // [1]
         "Chăm farm nè!", // [2]
         "quick-buy-products", // [3]
         "Mình chăm farm xong rồi nè", // [4]
         "daily-report", // [5]
         "Đang mua ", // [6]
         "quick-care", // [7]
         "Đang bán vật nuôi..", // [8]
         " ngày", // [9]
         "Đang vào nông trại.." // [10]
      };
      a = var15;
      long var8 = 8060521389731403824L;
      long var39 = 2545818918226810935L ^ var8;
      int var28 = -1;
      b = var39;
      long var0 = 3509089633667769096L;
      long[] var6 = new long[16];
      int var3 = 0;
      String var4 = "HQ§\u0019âEµoZHþZ\u0083K\u00ad>6Ôy|89ÓCoG7âÐcEö+9¹\u000f\u008aÑ\u0018É\u0018^iµÆ\u0087oH-hæuÓÇuq\u0001á\u000b\tC;ËöbK,ó\u009aÏíESy\u0081~<\u0002\u00930\rãT\u001bûÚùJIq\u0006Ê\u0092\u009f\u0095\u001e%²\u0098\u0091ö[\u0014¤N\u001aY\u0016+\u008dC%";
      int var5 = "HQ§\u0019âEµoZHþZ\u0083K\u00ad>6Ôy|89ÓCoG7âÐcEö+9¹\u000f\u008aÑ\u0018É\u0018^iµÆ\u0087oH-hæuÓÇuq\u0001á\u000b\tC;ËöbK,ó\u009aÏíESy\u0081~<\u0002\u00930\rãT\u001bûÚùJIq\u0006Ê\u0092\u009f\u0095\u001e%²\u0098\u0091ö[\u0014¤N\u001aY\u0016+\u008dC%".length();
      int var2 = 0;

      label47:
      while(true) {
         var28 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var21 = var6;
         var28 = var3++;
         var39 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var48 = -1;

         while(true) {
            long var58 = var39 ^ var0;
            switch (var48) {
               case 0:
                  var21[var28] = var58;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Long[16];
                     break label47;
                  }
                  break;
               default:
                  var21[var28] = var58;
                  if (var2 < var5) {
                     continue label47;
                  }

                  var4 = "rÉ\u0088\u009dûZxoTq]B\u0014\u009bGb";
                  var5 = "rÉ\u0088\u009dûZxoTq]B\u0014\u009bGb".length();
                  var2 = 0;
            }

            var28 = var2;
            var2 += 8;
            var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var21 = var6;
            var28 = var3++;
            var39 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var48 = 0;
         }
      }
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 17210) & 32767;
      if (d[var3] == null) {
         d[var3] = new Long(c[var3] ^ var1);
      }

      return d[var3];
   }

   private static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var2) {
      }
   }


}
