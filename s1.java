import vn.lapro.GameMidlet;

public final class s1 extends el implements tt {
   public static s1 v;
   private static final String b;

   public static void x() {
      if (v == null) {
         v = new s1();
      }

      s9.j().h = v;
   }

   public final void C(hj var1) {
      boolean var2 = _j.R();

      try {
         switch (var1.Q) {
            case -69:
               vo.s(cx.l, new dq());
               return;
            case -68:
               byte var26 = var1.A.readByte();
               int var36 = var1.A.readInt();
               d9.P().G(var26, var36);
               return;
            case 51:
               d9.P();
               d9.z(s(var1));
               return;
            case 53:
               int var25 = var1.A.readInt();
               d9.P();
               d9.S(var25);
               return;
            case 54:
               s9.F(var1);
               return;
            case 55:
               s9.W(var1);
               return;
            case 57:
               int var24 = var1.A.readInt();
               byte var35 = var1.A.readByte();
               d9.P();
               d9.p(var24, var35);
               return;
            case 58:
               int var23 = var1.A.readInt();
               int var34 = var1.A.readInt();
               short var40 = var1.A.readShort();
               String var43 = "";
               if (var40 == -1) {
                  var43 = var1.A.readUTF();
               }

               int var46 = var1.A.readInt();
               var1.A.readByte();
               (new StringBuffer()).append(b).append(var1.A.available()).toString();
               int var47 = var1.A.readInt();
               int var48 = var1.A.readInt();
               int var13 = var1.A.readInt();
               d9.P().K(var23, var34, var40, var43, var46, var47, var48, var13);
               return;
            case 59:
               int var22;
               int var33;
               short var39;
               String var42;
               short var45;
               label120: {
                  var22 = var1.A.readInt();
                  var33 = var1.A.readInt();
                  var39 = var1.A.readShort();
                  var42 = "";
                  var45 = 0;
                  if (var39 == -1) {
                     var42 = var1.A.readUTF();
                     if (!var2) {
                        break label120;
                     }
                  }

                  var45 = var1.A.readShort();
               }

               d9.P().Z(var22, var33, var39, var42, var45);
               return;
            case 60:
               byte var21;
               int[] var32 = new int[var21 = var1.A.readByte()];
               int var38 = 0;

               while(true) {
                  if (var38 < var21) {
                     int[] var10000 = var32;
                     int var10001 = var38;
                     hj var10002 = var1;

                     try {
                        var10000[var10001] = var10002.A.readByte();
                        if (var2) {
                           break;
                        }

                        ++var38;
                        if (!var2) {
                           continue;
                        }
                     } catch (Exception var11) {
                        throw a(var11);
                     }
                  }

                  d9.P().g(var32);
                  vo.p();
                  break;
               }

               return;
            case 78:
               return;
            case 82:
               int var20 = var1.A.readInt();
               _p.K().F(var20);
               return;
            case 84:
               int var19 = var1.A.readInt();
               short var31 = var1.A.readShort();
               _p.K().R(var19, var31);
               return;
            case 85:
               int var18 = var1.A.readInt();
               _p.K().H(var18);
               return;
            case 86:
               boolean var17 = var1.A.readBoolean();
               String var30 = "";
               if (!var17) {
                  var30 = var1.A.readUTF();
               }

               _p.K().v(var17, var30);
               return;
            case 87:
               int var16 = var1.A.readInt();
               byte var29 = var1.A.readByte();
               _p.K();
               _p.b(var16, var29);
               return;
            case 88:
               int var15 = var1.A.readInt();
               byte var28 = var1.A.readByte();
               byte var37 = var1.A.readByte();
               int var41 = var1.A.readInt();
               short var44 = var1.A.readShort();
               _p.K().j(var15, var28, var37, var41, var44);
               return;
            case 91:
               int var14 = var1.A.readInt();
               short var27 = var1.A.readShort();
               short var5 = var1.A.readShort();
               byte var6;
               byte[][] var7 = new byte[var6 = var1.A.readByte()][];
               int var8 = 0;

               while(true) {
                  if (var8 < var6) {
                     short var9 = var1.A.readShort();
                     if (var2) {
                        break;
                     }

                     var7[var8] = new byte[var9];
                     var1.A.read(var7[var8]);
                     ++var8;
                     if (!var2) {
                        continue;
                     }
                  }

                  _p.K().E(var14, var27, var5, var7);
                  break;
               }

               return;
            case 92:
               if (d9.m = var1.A.readBoolean()) {
                  GameMidlet.a.kV = var1.A.readShort();
                  return;
               }

               return;
            case 93:
               int var3 = var1.A.readInt();
               int var4 = var1.A.readInt();
               d9.P().s(var3, var4);
               return;
            default:
         }
      } catch (Exception var12) {
         var12.printStackTrace();
      }
   }

   public static m6 s(hj var0) {
      m6 var1;
      (var1 = new m6()).Y = var0.A.readInt();
      var1.Z(var0.A.readUTF());
      byte var2 = var0.A.readByte();

      for(int var3 = 0; var3 < var2; ++var3) {
         var1.Q(new e(var0.A.readShort()));
      }

      var1.H = var1.V = var0.A.readShort();
      var1.G = var1.h = var0.A.readShort();
      var1.kl = var0.A.readByte();
      var1.R = (byte)(100 - var0.A.readByte());
      var1.s = var0.A.readShort();
      var1.k4 = var0.A.readShort();
      return var1;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      char[] var10003 = "2aHb;,l4~Ob%9z%~Gq@^".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 84;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 84;
         var10006 = var0;
      } else {
         var6 = 84;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            b = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 84;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 39;
               break;
            case 1:
               var22 = 99;
               break;
            case 2:
               var22 = 93;
               break;
            case 3:
               var22 = 98;
               break;
            case 4:
               var22 = 46;
               break;
            case 5:
               var22 = 42;
               break;
            default:
               var22 = 103;
         }

         var10005[var10006] = (char)(var22 ^ var10004 ^ var22);
         ++var0;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10004 = var6;
         } else {
            if (var1 <= var0) {
               String var12 = new String(var10002);
               var1 = -1;
               b = var12;
               return;
            }

            var10005 = var10002;
            var10004 = var6;
            var10006 = var0;
         }
      }
   }
}
