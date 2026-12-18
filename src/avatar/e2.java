package avatar;

import java.io.IOException;
import java.util.Vector;
import vn.lapro.GameMidlet;

public final class e2 extends el implements tt {
   public static e2 j;
   private static final String[] b;

   public final void C(hj param1) {
      // $FF: Couldn't be decompiled
   }

   private static boolean t() {
      return m9.r != 24 && m9.r != 53;
   }

   private static void B(mu var0, hj var1) throws IOException {
      short var2 = var1.A.readShort();
      _6.J(var0.B, var2, var0, (mq)null);
      var0.B = var2;
      var0.X = (long)(var0.B * 60);
      var2 = var1.A.readByte();
      _6.J(var0.C, var2, var0, (mq)null);
      var0.C = (byte)var2;
      var0.m = var1.A.readByte();
      var0.T = var1.A.readBoolean();
      boolean var5 = var1.A.readBoolean();
      int var3 = -1;
      if (!var5 && var0.A) {
         var3 = 0;
      }

      var0.A = var5;
      boolean var4;
      if (!(var4 = var1.A.readBoolean()) && var0.y) {
         var3 = 9 * _9.j;
      }

      var0.y = var4;
      if (var3 >= 0) {
         vo.y(0, var0.x * m9.z + 11, var0.W * m9.z, tn.M(0, var3, 13 * _9.j, 9 * _9.j, _6.r.D), -1);
      }

   }

   private static void p(mq var0, hj var1) throws IOException {
      var0.E = var1.A.readInt();
      byte var2 = var1.A.readByte();
      _6.J(var0.K, var2, (mu)null, var0);
      var0.K = var2;
      var1.A.readByte();
      var0.I = var1.A.readByte();
      var0.R = var1.A.readBoolean();
      boolean var5 = var1.A.readBoolean();
      boolean var4 = var1.A.readBoolean();
      int var3 = -1;
      if (!var5 && var0.n[0]) {
         var3 = 0;
      }

      if (!var4 && var0.n[1]) {
         var3 = 13 * _9.j;
      }

      if (var3 >= 0) {
         vo.y(0, var0.H, var0.G - var0.p, tn.M(0, var3, 9 * _9.j, 13 * _9.j, _6.G.D), -1);
      }

      var0.n[0] = var5;
      var0.n[1] = var4;
   }

   private static void K(hj var0) throws IOException {
      int var1 = var0.A.readInt();
      Vector var2 = new Vector();
      Vector var3 = new Vector();
      byte var4 = 0;
      if (var1 != -1) {
         var4 = var0.A.readByte();

         for(int var5 = 0; var5 < var4; ++var5) {
            mu var6;
            (var6 = new mu()).V = var0.A.readByte();
            if (var6.V == -1) {
               var2.addElement(var6);
            } else {
               B(var6, var0);
               var2.addElement(var6);
            }
         }

         byte var10 = var0.A.readByte();
         if (m9.r != 24 || GameMidlet.a_m6.Y != var1) {
            mt.z = 0;
            mw.g = 0;
            mk.X = 0;
            _6._S.removeAllElements();
         }

         for(int var12 = 0; var12 < var10; ++var12) {
            Object var7 = null;
            byte var8 = var0.A.readByte();
            int var9 = _6._S.size();
            if (m9.r == 24 && var9 != 0 && var9 == var10) {
               _6.o(var12);
               var7 = (mq)_6._S.elementAt(var12);
            } else {
               ul var17 = t1.L(var8);
               if (var8 != -1) {
                  switch (var17.Q) {
                     case 1:
                        var7 = new mk(var12, var8);
                        break;
                     case 2:
                        var7 = new mt(var12, var8);
                        break;
                     case 3:
                        var7 = new mw(var12, var8);
                        break;
                     case 4:
                        var7 = new mo(var12, var8);
                  }
               }
            }

            if (var8 != -1 && var7 != null) {
               ((mq)var7).A = var8;
               p((mq)var7, var0);
               var3.addElement(var7);
            }
         }
      }

      byte var11 = var0.A.readByte();
      byte var13 = var0.A.readByte();
      (_6.m = new md()).X = var0.A.readShort();
      _6.m.h = var0.A.readShort();
      _6.m.s = var0.A.readShort();
      _6.m.o = var0.A.readShort();
      var0.A.readShort();
      var0.A.readShort();
      _6.m.x = var0.A.readShort() * 60;
      _6.m.C = System.currentTimeMillis();

      for(int var14 = 0; var14 < var4; ++var14) {
         ((mu)var2.elementAt(var14)).j = var0.A.readByte();
      }

      short var15 = 0;
      int var16 = 0;
      if (var0.A.available() > 0) {
         var15 = var0.A.readShort();
         var16 = var0.A.readShort() * 60;
      }

      _6.w().K(var1, var2, var3, var11, var13, var15, var16);
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "UPDATE_FARM_FISH: ", // [0]
         "pppppppp: ", // [1]
         "    " // [2]
      };
      b = var5;
   }
}
