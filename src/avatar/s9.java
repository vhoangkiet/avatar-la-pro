package avatar;

import java.io.IOException;
import java.util.Random;
import java.util.Vector;
import vn.lapro.GameMidlet;

public final class s9 extends el implements vz {
   private final qb X = new qb();
   private static s9 m;
   public tt h;
   public static Vector I;
   private static final String[] b;
   private static long[] c;
   private static Integer[] d;
   private static long e;

   public static s9 j() {
      if (m == null) {
         m = new s9();
      }

      return m;
   }

   public final void W() {
      if (vo.GB != _t.A) {
         vo.s(cx.Bw, new wl(this));
      } else {
         vo.I(cx.Bw);
      }

      ti.Q();
   }

   public final void X() {
      vo.p();
      GameMidlet.a_int = a(15617, 3300084221472068678L);
      if (vo.GB != _t.A) {
         vo.s(cx.Bi, new e4());
      } else {
         vo.I(cx.Bi);
      }

      vo.j = null;
      _o.b = null;
      _f.S = null;
      kj.f.v();
      if (dj.n().X.s != null) {
         dj.n().X.s.l();
      }

      t1.T();
      ti.Q();
   }

    public final void q(hj var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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

   private static void w() {
      Vector var0 = new Vector();

      for(int var1 = 0; var1 < d9.I.size(); ++var1) {
         mh var2 = (mh)d9.I.elementAt(var1);
         if (!var0.contains(var2)) {
            var0.addElement(var2);
         }
      }

      d9.I = var0;
   }

   private static String o() {
      try {
         String[] var0 = b;
         return to.i.Q(var0[28]);
      } catch (kd var1) {
         return b[11];
      }
   }

    public static Vector B(hj hj2) throws java.io.IOException {
        Vector<Object> vector = new Vector<Object>();
        try {
            int n2;
            Object object;
            int n3;
            hj hj3 = hj2;
            int n4 = hj3.A.readByte();
            for (n3 = 0; n3 < n4; n3 = (byte)(n3 + 1)) {
                int n5;
                m6 m62;
                block27: {
                    block28: {
                        m62 = new m6();
                        hj3 = hj2;
                        new m6().Y = hj3.A.readInt();
                        hj3 = hj2;
                        object = hj3.A.readUTF();
                        m62.Z((String)object);
                        if (m62.Y <= s9.a(25088, 5199270508771412804L)) break block27;
                        try {
                            block29: {
                                ((String)object).equals(qu.Z[0]);
                                if (!((String)object).equals(qu.Z[1])) break block28;
                                break block29;
                            }
                            c1.S = m62.Y;
                        }
                        catch (RuntimeException iOException) {
                            throw s9.a(iOException);
                        }
                    }
                    try {
                        if (((String)object).equals(qu.Z[2])) {
                            c1.d = m62.Y;
                        }
                    }
                    catch (RuntimeException iOException) {
                        throw s9.a(iOException);
                    }
                    try {
                        if (((String)object).equals(qu.Z[3])) {
                            _d.s1 = m62.Y;
                        }
                    }
                    catch (RuntimeException iOException) {
                        throw s9.a(iOException);
                    }
                    n5 = 0;
                    while (true) {
                        try {
                            if (d9.T4.size() <= 0 || n5 >= d9.T4.size()) break;
                        }
                        catch (RuntimeException iOException) {
                            throw s9.a(iOException);
                        }
                        String[] stringArray = qu.E((String)d9.T4.elementAt(n5), mp.t[1]);
                        try {
                            if (stringArray[0].equalsIgnoreCase(((String)object).toLowerCase())) {
                                d9.T4.setElementAt((String)object + mp.t[1] + m62.Y, n5);
                                d9.B();
                            }
                        }
                        catch (RuntimeException iOException) {
                            throw s9.a(iOException);
                        }
                        ++n5;
                    }
                }
                hj3 = hj2;
                n5 = hj3.A.readByte();
                for (int n6 = 0; n6 < n5; n6 = (byte)(n6 + 1)) {
                    hj3 = hj2;
                    m62.Q(new e(hj3.A.readShort()));
                }
                hj3 = hj2;
                m62.H = hj3.A.readShort();
                hj3 = hj2;
                m62.G = hj3.A.readShort();
                hj3 = hj2;
                m62.kl = hj3.A.readByte();
                vector.addElement(m62);
            }
            for (n3 = 0; n3 < n4; n3 = (byte)(n3 + 1)) {
                hj3 = hj2;
                ((m6)vector.elementAt((int)n3)).r = hj3.A.readByte();
            }
            for (n3 = 0; n3 < n4; n3 = (byte)(n3 + 1)) {
                hj3 = hj2;
                ((m6)vector.elementAt((int)n3)).R = (byte)(100 - hj3.A.readByte());
            }
            for (n3 = 0; n3 < n4; n3 = (byte)(n3 + 1)) {
                hj3 = hj2;
                ((m6)vector.elementAt((int)n3)).s = hj3.A.readShort();
            }
            hj3 = hj2;
            n3 = hj3.A.readByte();
            for (n2 = 0; n2 < n3; n2 = (byte)(n2 + 1)) {
                object = new m0();
                hj3 = hj2;
                new m0().C = hj3.A.readByte();
                hj3 = hj2;
                ((m0)object).R = hj3.A.readShort();
                hj3 = hj2;
                ((m0)object).z = hj3.A.readInt();
                hj3 = hj2;
                ((m0)object).H = hj3.A.readShort();
                hj3 = hj2;
                ((m0)object).G = hj3.A.readShort();
                vector.addElement(object);
            }
            m9.x = null;
            n3 = 0;
            hj3 = hj2;
            if (hj3.A.available() > 0) {
                hj3 = hj2;
                n3 = hj3.A.readByte();
            }
            if (n3 > 0) {
                m9.x = new Vector();
                for (n2 = 0; n2 < n3; ++n2) {
                    object = new ta();
                    hj3 = hj2;
                    new ta().A = hj3.A.readShort();
                    hj3 = hj2;
                    ((ta)object).e = hj3.A.readShort();
                    hj3 = hj2;
                    ((ta)object).X = hj3.A.readShort();
                    hj3 = hj2;
                    ((ta)object).k = hj3.A.readByte();
                    m9.x.addElement(object);
                }
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        return vector;
    }

   private static Vector S(hj var0) {
      try {
         byte var1 = var0.A.readByte();
         (new StringBuffer()).append(b[40]).append(var1).toString();
         Vector var2 = new Vector();

         for(byte var3 = 0; var3 < var1; ++var3) {
            m5 var4;
            (var4 = new m5()).u = var0.A.readByte();
            var4.f = (short)var0.A.readByte();
            var4.H = var0.A.readByte();
            var4.G = var0.A.readByte();
            var4.h = true;
            var2.addElement(var4);
         }

         return var2;
      } catch (Exception var6) {
         return null;
      }
   }

   private static Vector F(hj var0) {
      try {
         byte var1 = var0.A.readByte();
         Vector var2 = new Vector();
         (new StringBuffer()).append(b[29]).append(var1).toString();

         for(byte var3 = 0; var3 < var1; ++var3) {
            v4 var4;
            (var4 = new v4()).S = (short)var0.A.readByte();
            var4.h = var0.A.readShort();
            var4.b = (short)var0.A.readByte();
            var4.A = var0.A.readShort();
            var4.c = var0.A.readShort();
            byte var5 = var0.A.readByte();
            var4.f = new Vector();

            for(byte var6 = 0; var6 < var5; ++var6) {
               ta var7;
               (var7 = new ta()).e = var0.A.readByte();
               var7.X = var0.A.readByte();
               var4.f.addElement(var7);
            }

            var2.addElement(var4);
         }

         return var2;
      } catch (Exception var9) {
         return null;
      }
   }

   public static void F_void(hj var0) {
      try {
         int var1 = var0.A.readInt();
         short var2 = var0.A.readShort();
         short var3 = var0.A.readShort();
         byte var4 = var0.A.readByte();
         short var5 = 0;
         if (var0.A.available() > 0) {
            var5 = var0.A.readShort();
         }

         d9.d9_P();
         d9.s(var1, var2, var3, var4, var5);
      } catch (Exception var7) {
      }
   }

   public static void P(byte var0) {
      sa.r().W((byte)-17);

      try {
         sa.r().R.r.writeByte(GameMidlet.a_byte);
         sa.r().R.r.writeInt((int)(Runtime.getRuntime().totalMemory() / e));
         String[] var3 = b;
         String var1;
         if ((var1 = System.getProperty(var3[41])) == null) {
            var1 = var3[25];
         }

         sa.r().R.r.writeUTF(var1);
         sa.r().R.r.writeInt(a(26849, 8926415455559516580L));
         sa.r().R.r.writeInt(vo.N);
         sa.r().R.r.writeInt(vo.m);
         sa.r().R.r.writeBoolean(vo.K);
         sa.r().R.r.writeByte(var0);
         sa.r().R.r.writeUTF(b[12]);
         sa.r().R.r.writeUTF(_z.Q);
         sa.r().R.r.writeUTF(_w.c);
         sa.r().R.r.writeUTF(d9.t);
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      sa.r().U();
   }

   public final void m(String var1, boolean var2) {
      boolean var3 = var2;
      String var5 = var1;
      qb var4 = this.X;
      if (var3) {
         vo.s(var5, new dy());
      } else {
         vo.I(var5);
      }
   }

   public static void W(hj var0) {
      try {
         int var1 = var0.A.readInt();
         String var4 = var0.A.readUTF();
         d9.d9_P();
         d9.y(var1, var4);
      } catch (Exception var3) {
      }
   }

   static {
      String[] var15 = new String[]{
         "%. ", // [0]
         ": ", // [1]
         "friendlist", // [2]
         "Đã câu được một em cá!", // [3]
         " vĩnh viễn", // [4]
         "money: ", // [5]
         "   ", // [6]
         "    ", // [7]
         ". ", // [8]
         "inGameNoti", // [9]
         "Cá", // [10]
         "Avatar 2X bản quyền thuộc về Teamobi, được mod lại bởi Trần Đức Huy và chia sẽ miễn phí tại http://lapro.vn.", // [11]
         "2.5.8", // [12]
         "cá mập", // [13]
         "CUSTOM_TAB111: ", // [14]
         "$. Level: ", // [15]
         "DROP_PART: ", // [16]
         "cmd: ", // [17]
         "admin", // [18]
         "   ", // [19]
         ": ", // [20]
         "nhập mã pin", // [21]
         "aaaaaa: ", // [22]
         "CUSTOM_TAB: ", // [23]
         "\ngửi 6020", // [24]
         "null", // [25]
         "Chúc mừng bạn đã quay trúng vật phẩm ", // [26]
         "You have activated the premium license", // [27]
         "inGameNoti", // [28]
         "size item: ", // [29]
         "OPEN_SHOP: ", // [30]
         "Tên khoản có thể đăng ký\nCú pháp đăng ký:\n", // [31]
         "Vật phẩm ẩn", // [32]
         ". ", // [33]
         "  ", // [34]
         "xeng", // [35]
         "home container ", // [36]
         "\nSố lần quay: ", // [37]
         "6020", // [38]
         "    ", // [39]
         "readMapItemaaaa: ", // [40]
         "microedition.platform" // [41]
      };
      b = var15;
      long var2 = 8241413514754715212L;
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "åe\u0084åeñP+\u001daXê'¸:\u0002";
      int var7 = "åe\u0084åeñP+\u001daXê'¸:\u0002".length();
      int var4 = 0;

      label44:
      while(true) {
         int var30 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var30, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var21 = var8;
         var30 = var5++;
         long var41 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
         byte var50 = -1;

         while(true) {
            long var60 = var41 ^ var2;
            switch (var50) {
               case 0:
                  var21[var30] = var60;
                  if (var4 >= var7) {
                     c = var8;
                     d = new Integer[4];
                     long var0 = 7687936915924195356L;
                     var41 = 7687936915924196380L ^ var0;
                     var30 = -1;
                     e = var41;
                     I = new Vector();
                     int[] var22 = new int[]{50, 60, 70, 80, 90};
                     var22 = new int[]{30, 35, 40, 45};
                     new Random();
                     break label44;
                  }
                  break;
               default:
                  var21[var30] = var60;
                  if (var4 < var7) {
                     continue label44;
                  }

                  var6 = "1dô\u001c#Gq\bø\u009dà´H#ñ'";
                  var7 = "1dô\u001c#Gq\bø\u009dà´H#ñ'".length();
                  var4 = 0;
            }

            var30 = var4;
            var4 += 8;
            var9 = var6.substring(var30, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var21 = var8;
            var30 = var5++;
            var41 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
            var50 = 0;
         }
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26950;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return d[var3];
   }
}