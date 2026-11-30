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

   private static void B(mu var0, hj var1) {
      short var2 = var1.A.readShort();
      _6.J(var0.B, var2, var0, (mq)null);
      var0.B = var2;
      var0.X = (long)(var0.B * 60);
      var2 = var1.A.readByte();
      _6.J(var0.C, var2, var0, (mq)null);
      var0.C = (byte)var2;
      var0.m = var1.A.readByte();
      var0.T = var1.A.readBoolean();
      var2 = var1.A.readBoolean();
      int var3 = -1;
      if (!var2 && var0.A) {
         var3 = 0;
      }

      var0.A = (boolean)var2;
      boolean var4;
      if (!(var4 = var1.A.readBoolean()) && var0.y) {
         var3 = 9 * _9.j;
      }

      var0.y = var4;
      if (var3 >= 0) {
         vo.y(0, var0.x * m9.z + 11, var0.W * m9.z, tn.M(0, var3, 13 * _9.j, 9 * _9.j, _6.r.D), -1);
      }

   }

   private static void p(mq var0, hj var1) {
      var0.E = var1.A.readInt();
      byte var2 = var1.A.readByte();
      _6.J(var0.K, var2, (mu)null, var0);
      var0.K = var2;
      var1.A.readByte();
      var0.I = var1.A.readByte();
      var0.R = var1.A.readBoolean();
      var2 = var1.A.readBoolean();
      boolean var4 = var1.A.readBoolean();
      int var3 = -1;
      if (!var2 && var0.n[0]) {
         var3 = 0;
      }

      if (!var4 && var0.n[1]) {
         var3 = 13 * _9.j;
      }

      if (var3 >= 0) {
         vo.y(0, var0.H, var0.G - var0.p, tn.M(0, var3, 9 * _9.j, 13 * _9.j, _6.G.D), -1);
      }

      var0.n[0] = (boolean)var2;
      var0.n[1] = var4;
   }

   private static void K(hj var0) {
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
         if (m9.r != 24 || GameMidlet.a.Y != var1) {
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

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "X@\u0004sb'dKQ\u0012\u007fi$r^Xz\u0012\n}`0BF\u0012K}*`\u0004-0`\u0012";
      int var4 = "X@\u0004sb'dKQ\u0012\u007fi$r^Xz\u0012\n}`0BF\u0012K}*`\u0004-0`\u0012".length();
      char var1 = 18;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 14;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 14;
               var10006 = var6;
            } else {
               var13 = 14;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 14;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 3;
                     break;
                  case 1:
                     var28 = 30;
                     break;
                  case 2:
                     var28 = 78;
                     break;
                  case 3:
                     var28 = 60;
                     break;
                  case 4:
                     var28 = 56;
                     break;
                  case 5:
                     var28 = 108;
                     break;
                  default:
                     var28 = 53;
               }

               var10005[var10006] = (char)(var28 ^ var10004 ^ var28);
               ++var6;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var10004 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var13;
                  var10006 = var6;
               }
            }
         }

         String var19 = new String(var10002);
         boolean var10 = true;
         var5[var3++] = var19;
         if ((var0 += var1) >= var4) {
            b = var5;
            return;
         }

         var1 = var2.charAt(var0);
      }
   }
}
