import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.RecordStore;
import vn.lapro.GameMidlet;

public final class k9 {
   private static int M;
   private static int t;
   private static int I;
   public static kt[] E;
   public static wn[] K;
   public static Vector B;
   private static Vector g;
   private static final Hashtable u;
   private static Hashtable X;
   public static int U;
   public static Vector z;
   private static int p;
   private static int o;
   public static Vector Q;
   public static Vector q;
   public static Hashtable L;
   public static Hashtable J;
   public static final Hashtable T;
   public static final Vector k;
   public static String h;
   private static String R;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] d;
   private static final Long[] e;

   public static void T() {
      try {
         String[] var0;
         if ((var0 = RecordStore.listRecordStores()) != null) {
            int var1 = 0;

            try {
               while(var1 < var0.length) {
                  RecordStore.deleteRecordStore(var0[var1]);
                  ++var1;
               }

            } catch (Exception var2) {
               throw a(var2);
            }
         }
      } catch (Exception var3) {
      }
   }

   public static void k(Vector param0, int param1, int param2, int param3, int param4, int param5) {
      // $FF: Couldn't be decompiled
   }

   public static void P(vm var0) {
      --U;
      int var1 = g.size();

      for(int var2 = 0; var2 < var1; ++var2) {
         vm var3;
         if ((var3 = (vm)g.elementAt(var2)).o == var0.o) {
            var3.A = var0.A;
            var3.h = var0.h;
            var3.x = var0.x;
            break;
         }
      }

      H();
   }

   private static void K() {
      ByteArrayOutputStream var0 = new ByteArrayOutputStream();
      DataOutputStream var1 = new DataOutputStream(var0);

      try {
         var1.writeShort(g.size());

         for(int var2 = 0; var2 < g.size(); ++var2) {
            vm var3 = (vm)g.elementAt(var2);
            var1.writeShort(var3.o);
            var1.writeShort(var3.x);
            var1.writeInt(var3.A.length);
            var1.write(var3.A);
            var1.writeShort(var3.h);
         }

         String[] var4 = a;
         tn.v(var4[10], var0.toByteArray());
         var1.close();
         tn.b(var4[0], h);
      } catch (Exception var5) {
      }
   }

   private static boolean c() {
      String[] var5 = a;
      DataInputStream var0 = E(var5[20]);
      String var1;
      String var2 = String.valueOf((var1 = String.valueOf((int)(System.currentTimeMillis() / b(3696, 6662177039982403350L) - b(27886, 3872407584656719242L)))).length());
      R = var2 + System.currentTimeMillis() + var1;
      if (var0 == null) {
         return false;
      } else {
         try {
            short var7 = var0.readShort();
            g = new Vector();

            for(int var8 = 0; var8 < var7; ++var8) {
               vm var3;
               (var3 = new vm()).o = var0.readShort();
               var3.x = var0.readShort();
               int var4 = var0.readInt();
               var3.A = new byte[var4];
               var0.read(var3.A);
               var3.h = var0.readShort();
               g.addElement(var3);
            }

            var0.close();
         } catch (Exception var6) {
            t(a[10]);
         }

         return true;
      }
   }

   private static wn[] H(Vector var0) {
      short var1 = 0;

      for(int var2 = 0; var2 < var0.size(); ++var2) {
         wn var3;
         if ((var3 = (wn)var0.elementAt(var2)).n > var1) {
            var1 = var3.n;
         }
      }

      wn[] var5 = new wn[var1 + 1];

      for(int var6 = 0; var6 < var0.size(); ++var6) {
         wn var4 = (wn)var0.elementAt(var6);
         var5[var4.n] = var4;
      }

      return var5;
   }

   public static Vector y(byte[] var0, boolean var1) {
      ByteArrayInputStream var11 = new ByteArrayInputStream(var0);
      DataInputStream var12 = new DataInputStream(var11);
      Vector var2 = new Vector();
      short var3 = 1;

      try {
         if (!var1) {
            var3 = var12.readShort();
         }

         for(int var13 = 0; var13 < var3; ++var13) {
            int var4 = var12.readShort();
            int var5 = var12.readInt();
            short var6 = var12.readShort();
            short var7;
            Object var8;
            if ((var7 = var12.readShort()) == -2) {
               ((w0)(var8 = new w0())).n = (short)var4;
               ((w0)var8).P[0] = var5;
               ((w0)var8).P[1] = var6;
               ((w0)var8).Y = var7;
               ((w0)var8).m = var12.readUTF();
               ((w0)var8).H = var12.readByte();
               ((w0)var8).S = var12.readShort();
            } else if (var7 != -1) {
               ((w6)(var8 = new w6())).n = (short)var4;
               ((w6)var8).P[0] = var5;
               ((w6)var8).P[1] = var6;
               ((w6)var8).Y = var7;
               ((w6)var8).K = var12.readShort();
            } else {
               ((wy)(var8 = new wy())).n = (short)var4;
               ((wy)var8).P[0] = var5;
               ((wy)var8).P[1] = var6;
               ((wy)var8).Y = var7;
               ((wy)var8).m = var12.readUTF();
               ((wy)var8).H = var12.readByte();
               ((wy)var8).A = var12.readByte();
               ((wy)var8).L = var12.readByte();
               ((wy)var8).l = var12.readByte();
               ((wy)var8).S = var12.readShort();
               ((wy)var8).d = new short[15];
               ((wy)var8).t = new byte[15];
               ((wy)var8).y = new byte[15];
               var4 = 0;

               try {
                  while(var4 < 15) {
                     ((wy)var8).d[var4] = var12.readShort();
                     ((wy)var8).t[var4] = var12.readByte();
                     ((wy)var8).y[var4] = var12.readByte();
                     ++var4;
                  }
               } catch (Exception var9) {
                  throw a(var9);
               }
            }

            var2.addElement(var8);
         }
      } catch (Exception var10) {
         var10.getMessage();
      }

      return var2;
   }

   public static void b(byte[] var0) {
      --U;
      K = H(y(var0, false));
      tn.v(a[7], var0);
      w();
      H();
   }

   private static boolean K() {
      byte[] var0 = tn.X(a[16]);
      if (h == null) {
         char[] var1 = R.toCharArray();
         int var2 = 0;

         for(int var3 = 1; var3 < var1.length - 1; var3 += 2) {
            int var4 = Integer.parseInt(String.valueOf(var1[var3]));
            var2 += var4;
         }

         String var5 = String.valueOf(var2);
         h = var5.length() + R.substring(0, 5) + var2 + R.substring(5, R.length());
      }

      if (var0 == null) {
         return false;
      } else {
         K = H(y(var0, false));
         return true;
      }
   }

   private static void w() {
      for(int var0 = 0; var0 < K.length; ++var0) {
         if (K[var0].Y >= 0) {
            wn var1 = K[K[var0].Y];
            wn var2;
            (var2 = K[var0]).m = var1.m;
            var2.H = var1.H;
            var2.A = var1.A;
            var2.S = var1.S;
         }
      }

   }

   private static void V(byte[] var0) {
      ByteArrayInputStream var5 = new ByteArrayInputStream(var0);

      try {
         DataInputStream var6;
         short var1 = (var6 = new DataInputStream(var5)).readShort();
         B = new Vector();

         for(int var2 = 0; var2 < var1; ++var2) {
            y var3;
            (var3 = new y()).B = var6.readShort();
            var3.C = var6.readUTF();
            var6.readUTF();
            var3.f[0] = var6.readInt();
            var3.M = var6.readByte();
            var3.w = var6.readShort();
            B.addElement(var3);
         }

      } catch (Exception var4) {
         var4.getMessage();
      }
   }

   public static void a(byte[] var0) {
      --U;
      V(var0);
      tn.v(a[9], var0);
      H();
   }

   private static kt[] K(byte[] var0) {
      ByteArrayInputStream var8 = new ByteArrayInputStream(var0);
      kt[] var1 = null;

      try {
         DataInputStream var9;
         short var2 = (var9 = new DataInputStream(var8)).readShort();
         Vector var3 = new Vector();
         short var4 = 0;

         for(int var5 = 0; var5 < var2; ++var5) {
            kt var6;
            (var6 = new kt()).n = var9.readShort();
            if (var6.n > var4) {
               var4 = var6.n;
            }

            var6.V = var9.readShort();
            var6.w = (short)var9.readUnsignedByte();
            var6.Z = (short)var9.readUnsignedByte();
            var6.p = (short)var9.readByte();
            var6.U = (short)var9.readByte();
            var3.addElement(var6);
         }

         var1 = new kt[var4 + 1];

         for(int var10 = 0; var10 < var3.size(); ++var10) {
            kt var11 = (kt)var3.elementAt(var10);
            var1[var11.n] = var11;
         }
      } catch (IOException var7) {
         var7.getMessage();
      }

      return var1;
   }

   public static void A() {
      tn.b(w1.U, GameMidlet.c + _6._4);
      tn.b(GameMidlet.b, tn.S + d9.t);
      tn.b(tn.S, GameMidlet.b + _w.c);
   }

   public static void Q(byte[] var0) {
      --U;
      E = K(var0);
      tn.v(a[14], var0);
      H();
   }

   private static Vector u(byte[] var0) {
      try {
         ByteArrayInputStream var11 = new ByteArrayInputStream(var0);
         DataInputStream var12;
         short var1 = (var12 = new DataInputStream(var11)).readShort();
         Vector var2 = new Vector();

         for(byte var3 = 0; var3 < var1; ++var3) {
            v4 var4;
            v4 var10000 = var4 = new v4();

            try {
               var10000.S = var12.readShort();
               var4.E = var12.readUTF();
               var12.readUTF();
               var4.h = var12.readShort();
               var4.b = var12.readShort();
               var4.A = (short)var12.readByte();
               var4.c = (short)var12.readByte();
               var4.l = var12.readShort();
               if (var4.l == 32767) {
                  var4.l = -1;
               }
            } catch (IOException var8) {
               throw a((Exception)var8);
            }

            try {
               if (var4.l >= 0) {
                  var4.l *= 1000;
               }
            } catch (IOException var9) {
               throw a((Exception)var9);
            }

            var4.Y = var12.readShort();
            var4.o = var12.readByte();
            var4.f = new Vector();
            byte var5 = var12.readByte();

            for(byte var6 = 0; var6 < var5; ++var6) {
               ta var7;
               (var7 = new ta()).e = var12.readByte();
               var7.X = var12.readByte();
               var4.f.addElement(var7);
            }

            var2.addElement(var4);
         }

         return var2;
      } catch (IOException var10) {
         return new Vector();
      }
   }

   public static void k(byte[] var0) {
      --U;
      z.removeAllElements();
      z = u(var0);
      tn.v(a[4], var0);
      H();
   }

   private static void M(byte[] var0) {
      try {
         ByteArrayInputStream var5 = new ByteArrayInputStream(var0);
         DataInputStream var6 = new DataInputStream(var5);
         Q = new Vector();
         short var1 = var6.readShort();
         (new StringBuffer()).append(a[5]).append(var1).toString();

         for(byte var2 = 0; var2 < var1; ++var2) {
            m5 var3;
            (var3 = new m5()).X = var6.readShort();
            var3.f = var6.readShort();
            var3.u = var6.readByte();
            var3.H = var6.readByte();
            var3.G = var6.readByte();
            Q.addElement(var3);
         }

      } catch (IOException var4) {
         var4.printStackTrace();
      }
   }

   public static void h(byte[] var0) {
      --U;
      Q.removeAllElements();
      M(var0);
      tn.v(a[18], var0);
      H();
   }

   private static void H() {
      // $FF: Couldn't be decompiled
   }

   private static void v(vm var0) {
      Image var1;
      Graphics var2;
      (var2 = (var1 = Image.createImage(var0.Z.getWidth(), var0.Z.getHeight())).getGraphics()).setColor(a(8229, 3018220684845222333L));
      var2.fillRect(0, 0, var1.getWidth(), var1.getHeight());

      for(int var3 = 0; var3 < E.length; ++var3) {
         if (var0.o == E[var3].V) {
            var2.drawRegion(var0.Z, E[var3].w * _9.j, E[var3].Z * _9.j, E[var3].p * _9.j, E[var3].U * _9.j, 2, E[var3].w, E[var3].Z, 0);
         }
      }

      for(int var12 = 0; var12 < K.length; ++var12) {
         if (K[var12] != null && K[var12].Y >= 0 && K[var12].n < 2000) {
            wy var4 = (wy)J(K[var12].Y);

            for(int var5 = 0; var5 < var4.d.length; ++var5) {
               kt var6 = E[var4.d[var5]];
               if (((w6)K[var12]).K == var0.o) {
                  int var7 = var6.w * _9.j;
                  int var8 = var6.Z * _9.j;
                  int var9 = var6.p * _9.j;
                  int var10 = var6.U * _9.j;
                  var2.drawRegion(j(var0.o).Z, var7, var8, var9, var10, 2, var6.w, var6.Z, 0);
               }
            }
         }
      }

      var1 = tn.D(var1, a(25372, 444276745788902021L));
      vm var13;
      (var13 = new vm()).x = var0.x;
      var13.o = var0.o;
      var13.Z = var1;
      var13.h = var0.h;
      X.put("" + var13.o, var13);
   }

   public static void p(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (var8 != 0 && (vo.F || vo.C)) {
         var2 *= _9.j;
         var3 *= _9.j;
         var0.drawRegion(((vm)X.get("" + var1)).Z, var2, var3, var4 * _9.j, var5 * _9.j, 0, var6, var7, 0);
      } else {
         var2 *= _9.j;
         var3 *= _9.j;
         var4 *= _9.j;
         var5 *= _9.j;
         var0.drawRegion(j(var1).Z, var2, var3, var4, var5, var8, var6, var7, 0);
      }
   }

   public static DataInputStream E(String var0) {
      byte[] var1;
      if ((var1 = tn.X(var0)) == null) {
         return null;
      } else {
         ByteArrayInputStream var2 = new ByteArrayInputStream(var1);
         return new DataInputStream(var2);
      }
   }

   public static void U() {
      ByteArrayOutputStream var0 = new ByteArrayOutputStream();
      DataOutputStream var1 = new DataOutputStream(var0);

      try {
         var1.writeByte(GameMidlet.a);
         var1.writeUTF(GameMidlet.a);
         tn.v(a[1], var0.toByteArray());
         var1.close();
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public static void o() {
      DataInputStream var0;
      if ((var0 = E(a[1])) != null) {
         try {
            GameMidlet.a = var0.readByte();
            GameMidlet.a = var0.readUTF();
            var0.close();
            return;
         } catch (Exception var1) {
            var1.printStackTrace();
         }
      }

   }

   public static void c() {
      ByteArrayOutputStream var0 = new ByteArrayOutputStream();
      DataOutputStream var1 = new DataOutputStream(var0);

      try {
         var1.writeByte(_v.i().O[4]);
         var1.writeByte(GameMidlet.b[_v.i().O[4]].length);

         for(int var2 = 0; var2 < GameMidlet.b[_v.i().O[4]].length; ++var2) {
            var1.writeByte(GameMidlet.b[_v.i().O[4]][var2].length);
            var1.writeUTF(GameMidlet.a[_v.i().O[4]][var2][0]);
            int var3 = 0;

            try {
               while(var3 < GameMidlet.b[_v.i().O[4]][var2].length) {
                  var1.writeUTF(GameMidlet.a[_v.i().O[4]][var2][var3 + 1]);
                  var1.writeUTF(GameMidlet.b[_v.i().O[4]][var2][var3]);
                  var1.writeInt(GameMidlet.a[_v.i().O[4]][var2][var3]);
                  ++var3;
               }
            } catch (Exception var4) {
               throw a(var4);
            }
         }

         tn.v(a[1], var0.toByteArray());
         var1.close();
      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }

   public static void J() {
      String[] var5 = a;
      DataInputStream var0;
      if ((var0 = E(var5[13])) != null) {
         try {
            if (var0.readByte() == _v.i().O[4]) {
               byte var1;
               byte var10000 = var1 = var0.readByte();

               try {
                  if (var10000 == 0) {
                     t(var5[1]);
                     return;
                  }
               } catch (IOException var7) {
                  throw a((Exception)var7);
               }

               GameMidlet.a = new String[2][var1][];
               GameMidlet.b = new String[2][var1][];
               GameMidlet.a = new int[2][var1][];

               for(int var2 = 0; var2 < var1; ++var2) {
                  byte var3 = var0.readByte();
                  GameMidlet.a[_v.i().O[4]][var2] = new String[var3 + 1];
                  GameMidlet.a[_v.i().O[4]][var2][0] = var0.readUTF();
                  GameMidlet.b[_v.i().O[4]][var2] = new String[var3];
                  GameMidlet.a[_v.i().O[4]][var2] = new int[var3];
                  int var4 = 0;

                  try {
                     while(var4 < var3) {
                        GameMidlet.a[_v.i().O[4]][var2][var4 + 1] = var0.readUTF();
                        GameMidlet.b[_v.i().O[4]][var2][var4] = var0.readUTF();
                        GameMidlet.a[_v.i().O[4]][var2][var4] = var0.readInt();
                        ++var4;
                     }
                  } catch (IOException var6) {
                     throw a((Exception)var6);
                  }
               }

               var0.close();
            }

            return;
         } catch (IOException var8) {
            var8.printStackTrace();
            t(a[1]);
         }
      }

   }

   private static vm o(int var0) {
      int var1 = g.size();

      for(int var2 = 0; var2 < var1; ++var2) {
         vm var3;
         if ((var3 = (vm)g.elementAt(var2)).o == var0) {
            return var3;
         }
      }

      return null;
   }

   public static vm j(int var0) {
      return (vm)u.get("" + var0);
   }

   public static v4 p(int var0) {
      int var1 = z.size();

      for(int var2 = 0; var2 < var1; ++var2) {
         if (((v4)z.elementAt(var2)).S == var0) {
            return (v4)z.elementAt(var2);
         }
      }

      return null;
   }

   public static void f(Vector var0) {
      q = var0;
   }

   public static boolean Y(int var0) {
      return var0 == 10 || var0 == 20 || var0 == 30 || var0 == 40 || var0 == 50;
   }

   public static wy I(Vector var0, int var1) {
      if (var0 != null) {
         for(int var2 = 0; var2 < var0.size(); ++var2) {
            e var3;
            wn var4 = J((var3 = (e)var0.elementAt(var2)).X);
            if (var3 != null && var4 instanceof wy && ((wy)var4).A == var1) {
               return (wy)var4;
            }
         }
      }

      return null;
   }

   public static e e(Vector var0, int var1) {
      int var2 = var0.size();

      for(int var3 = 0; var3 < var2; ++var3) {
         e var4;
         if ((var4 = (e)var0.elementAt(var3)).X == var1) {
            return var4;
         }
      }

      return null;
   }

   public static e g(int var0, Vector var1) {
      int var2 = var1.size();

      for(int var3 = 0; var3 < var2; ++var3) {
         e var4;
         if (J((var4 = (e)var1.elementAt(var3)).X).A == var0) {
            return var4;
         }
      }

      return null;
   }

   public static wn J(short var0) {
      if (var0 >= 2000) {
         Object var1;
         if ((var1 = (wn)T.get("" + var0)) == null) {
            ((wn)(var1 = new wy())).n = -1;
            T.put("" + var0, var1);
            sa.r().v(var0);
         }

         return (wn)var1;
      } else {
         return K[var0];
      }
   }

   public static String W(wn var0) {
      return var0.Y >= 0 ? J(var0.Y).m : var0.m;
   }

   public static void J(Graphics var0, int var1, int var2, int var3, int var4) {
      if (I((short)var1).T != -1) {
         var0.drawImage(I((short)var1).g, var2, var3, var4);
      }

   }

   public static qs m(short var0) {
      qs var1;
      if ((var1 = (qs)J.get("" + var0)) == null) {
         var1 = new qs();
         J.put("" + var0, var1);
         sa.r().h(var0);
      } else if (var1.T >= 0) {
         var1.T = (int)(System.currentTimeMillis() / b(15146, 8221253015229475407L));
      }

      return var1;
   }

   public static qs I(short var0) {
      qs var1;
      if ((var1 = (qs)L.get("" + var0)) == null) {
         var1 = new qs();
         L.put("" + var0, var1);
         sj.V().O(var0);
      } else if (var1.T >= 0) {
         var1.T = (int)(System.currentTimeMillis() / b(18975, 3088320979868277624L));
      }

      return var1;
   }

   public static void Z() {
      if (L.size() > 50) {
         Enumeration var0 = L.keys();

         while(var0.hasMoreElements()) {
            String var1 = (String)var0.nextElement();
            qs var2;
            if ((var2 = (qs)L.get(var1)).T != -1 && System.currentTimeMillis() / b(18975, 3088320979868277624L) - (long)var2.T > (long)vo.i) {
               L.remove(var1);
            }
         }
      }

      if (J.size() > 50) {
         Enumeration var3 = J.keys();

         while(var3.hasMoreElements()) {
            String var4 = (String)var3.nextElement();
            qs var5;
            if ((var5 = (qs)J.get(var4)).T != -1 && System.currentTimeMillis() / b(18975, 3088320979868277624L) - (long)var5.T > (long)vo.i) {
               J.remove(var4);
            }
         }
      }

   }

   public static int h(wn var0) {
      byte var1;
      if (var0.Y >= 0) {
         var1 = ((wy)J(var0.Y)).l;
      } else {
         var1 = ((wy)var0).l;
      }

      return var1;
   }

   public static ea t(short var0) {
      for(int var1 = 0; var1 < k.size(); ++var1) {
         ea var2;
         if ((var2 = (ea)k.elementAt(var1)).R == var0) {
            return var2;
         }
      }

      return null;
   }

   public static void t(String var0) {
      try {
         RecordStore.deleteRecordStore(a[19] + var0);
      } catch (Exception var1) {
      }
   }

   static {
      String[] var21 = new String[22];
      int var19 = 0;
      String var18 = "t}\u00005\u0004g\u000ecy<.?g\u000eh\bej\u00135,x<R\bej\u00135,x9w\rej\u00135,x\"el&8=o\u0011ej\u00135,x\"el;5(g;}l\u0017\rvy\u0013%\u0000k\u001fMh\u0017,w*\rej\u00135,x&i{6 9k\nej\u00135,x?en\u0006\u0011ej\u00135,x\"el;5(g;}l\u0017\u000eej\u00135,x&py\u001f\b#l\u0000\fej\u00135,x&i{0(*\u0005H]\"\u0013\u0002\bej\u00135,x9w\bej\u00135,x<R\rej\u00135,x&i{6 9k\u000eej\u00135,x&py\u001f\b#l\u0000\nej\u00135,x?en\u0006\u0006ej\u00135,x\rej\u00135,x\"el&8=o\u0005H]\"\u0013\u0002";
      int var20 = "t}\u00005\u0004g\u000ecy<.?g\u000eh\bej\u00135,x<R\bej\u00135,x9w\rej\u00135,x\"el&8=o\u0011ej\u00135,x\"el;5(g;}l\u0017\rvy\u0013%\u0000k\u001fMh\u0017,w*\rej\u00135,x&i{6 9k\nej\u00135,x?en\u0006\u0011ej\u00135,x\"el;5(g;}l\u0017\u000eej\u00135,x&py\u001f\b#l\u0000\fej\u00135,x&i{0(*\u0005H]\"\u0013\u0002\bej\u00135,x9w\bej\u00135,x<R\rej\u00135,x&i{6 9k\u000eej\u00135,x&py\u001f\b#l\u0000\nej\u00135,x?en\u0006\u0006ej\u00135,x\rej\u00135,x\"el&8=o\u0005H]\"\u0013\u0002".length();
      char var17 = 15;
      int var25 = -1;

      label83:
      while(true) {
         byte var10000 = 90;
         ++var25;
         String var10001 = var18.substring(var25, var25 + var17);
         byte var10002 = -1;

         while(true) {
            label78: {
               char[] var49 = var10001.toCharArray();
               int var10004 = var49.length;
               int var22 = 0;
               byte var52 = var10000;
               var43 = var49;
               int var32 = var10004;
               char[] var67;
               int var10006;
               if (var10004 <= 1) {
                  var67 = var49;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var52 = var10000;
                  var32 = var10004;
                  if (var10004 <= var22) {
                     break label78;
                  }

                  var67 = var49;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var76 = var67[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var76 = 94;
                        break;
                     case 1:
                        var76 = 70;
                        break;
                     case 2:
                        var76 = 40;
                        break;
                     case 3:
                        var76 = 27;
                        break;
                     case 4:
                        var76 = 23;
                        break;
                     case 5:
                        var76 = 80;
                        break;
                     default:
                        var76 = 53;
                  }

                  var67[var10006] = (char)(var76 ^ var10004 ^ var76);
                  ++var22;
                  if (var52 == 0) {
                     var10006 = var52;
                     var67 = var43;
                     var10004 = var52;
                  } else {
                     if (var32 <= var22) {
                        break;
                     }

                     var67 = var43;
                     var10004 = var52;
                     var10006 = var22;
                  }
               }
            }

            String var63 = new String(var43);
            switch (var10002) {
               case 0:
                  var21[var19++] = var63;
                  if ((var25 += var17) >= var20) {
                     a = var21;
                     long var8 = 5918580012177877368L;
                     long[] var14 = new long[2];
                     int var11 = 0;
                     String var12 = "cÍÖ\u0011\u0091ß#\u0002\u008fæÌÔ}\u0086`:";
                     int var13 = "cÍÖ\u0011\u0091ß#\u0002\u008fæÌÔ}\u0086`:".length();
                     int var10 = 0;

                     do {
                        int var34 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var34, var10).getBytes("ISO-8859-1");
                        var34 = var11++;
                        long var64 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var8;
                        boolean var54 = true;
                        var14[var34] = var64;
                     } while(var10 < var13);

                     b = var14;
                     c = new Integer[2];
                     long var0 = 7992791630091121245L;
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\u001cûÛ¬þ\u0017[ú[Q\u0097\u008d¿¶4;";
                     int var5 = "\u001cûÛ¬þ\u0017[ú[Q\u0097\u008d¿¶4;".length();
                     int var2 = 0;

                     label49:
                     while(true) {
                        int var36 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                        long[] var27 = var6;
                        var36 = var3++;
                        long var46 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var55 = -1;

                        while(true) {
                           long var66 = var46 ^ var0;
                           switch (var55) {
                              case 0:
                                 var27[var36] = var66;
                                 if (var2 >= var5) {
                                    d = var6;
                                    e = new Long[4];
                                    g = new Vector();
                                    u = new Hashtable();
                                    U = -1;
                                    z = new Vector();
                                    Q = new Vector();
                                    L = new Hashtable();
                                    J = new Hashtable();
                                    T = new Hashtable();
                                    k = new Vector();
                                    return;
                                 }
                                 break;
                              default:
                                 var27[var36] = var66;
                                 if (var2 < var5) {
                                    continue label49;
                                 }

                                 var4 = "D7ò2^$ªÍ2\u0098×\u001b\u008c\u0087±K";
                                 var5 = "D7ò2^$ªÍ2\u0098×\u001b\u008c\u0087±K".length();
                                 var2 = 0;
                           }

                           var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var27 = var6;
                           var36 = var3++;
                           var46 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var55 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var25);
                  break;
               default:
                  var21[var19++] = var63;
                  if ((var25 += var17) < var20) {
                     var17 = var18.charAt(var25);
                     continue label83;
                  }

                  var18 = ";4Mkr&x7%nvt\u000f*#^kZ9P='bpa9P6";
                  var20 = ";4Mkr&x7%nvt\u000f*#^kZ9P='bpa9P6".length();
                  var17 = '\f';
                  var25 = -1;
            }

            var10000 = 4;
            ++var25;
            var10001 = var18.substring(var25, var25 + var17);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10649;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 4453) & 32767;
      if (e[var3] == null) {
         e[var3] = new Long(d[var3] ^ var1);
      }

      return e[var3];
   }
}
