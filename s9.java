import java.io.IOException;
import java.util.Random;
import java.util.Vector;
import vn.lapro.GameMidlet;

public final class s9 extends el implements vz {
   private final qb X = new qb();
   private static s9 m;
   public tt h;
   public static final Vector I;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long e;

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
      GameMidlet.a = a(15617, 3300084221472068678L);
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

   public final void q(hj param1) {
      // $FF: Couldn't be decompiled
   }

   private static void w() {
      Vector var0 = new Vector();

      for(int var1 = 0; var1 < d9.I.size(); ++var1) {
         mh var2 = (mh)d9.I.elementAt(var1);
         if (!var0.contains(var2)) {
            var0.addElement(var2);
         }
      }

      I = var0;
   }

   private static String o() {
      try {
         String[] var0 = b;
         return to.i.Q(var0[28]);
      } catch (kd var1) {
         return b[11];
      }
   }

   public static Vector B(hj param0) {
      // $FF: Couldn't be decompiled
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
      } catch (IOException var9) {
         return null;
      }
   }

   public static void F(hj var0) {
      try {
         int var1 = var0.A.readInt();
         short var2 = var0.A.readShort();
         short var3 = var0.A.readShort();
         byte var4 = var0.A.readByte();
         short var5 = 0;
         if (var0.A.available() > 0) {
            var5 = var0.A.readShort();
         }

         d9.P();
         d9.s(var1, var2, var3, var4, var5);
      } catch (IOException var7) {
      }
   }

   public static void P(byte var0) {
      sa.r().W((byte)-17);

      try {
         sa.r().R.r.writeByte(GameMidlet.a);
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
      } catch (IOException var4) {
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
         d9.P();
         d9.y(var1, var4);
      } catch (IOException var3) {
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
         byte[] var9 = var6.substring(var30, var4).getBytes("ISO-8859-1");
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
                     return;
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
            var9 = var6.substring(var30, var4).getBytes("ISO-8859-1");
            var21 = var8;
            var30 = var5++;
            var41 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
            var50 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26950;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return d[var3];
   }
}
