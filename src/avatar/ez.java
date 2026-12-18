package avatar;

import java.util.Vector;

public final class ez extends el implements tt {
   public static final ez Q = new ez();

   public static void u() {
      s9.j().h = Q;
   }

   public final void C(hj var1) {
      boolean var2 = _j.c();

      try {
         switch (var1.Q) {
            case -75:
               int var20 = var1.A.readInt();
               vo.J.c(cx.JX, new e0(var20), 0);
            default:
               return;
            case -73:
               short var19 = var1.A.readShort();
               byte[] var24 = new byte[var1.A.readInt()];
               var1.A.read(var24);
               _o.d().W(var24, var19);
               return;
            case -67:
               byte var18;
               byte var23;
               short var28;
               Vector var29;
               label121: {
                  var18 = var1.A.readByte();
                  var23 = -1;
                  var28 = 0;
                  var29 = null;
                  if (var18 == 0) {
                     var28 = var1.A.readShort();
                     var23 = var1.A.readByte();
                     if (var2) {
                        break label121;
                     }
                  }

                  var29 = new Vector();
                  short var30 = var1.A.readShort();
                  int var31 = 0;

                  while(var31 < var30) {
                     m6 var32;
                     (var32 = new m6()).Y = var1.A.readInt();
                     if (!var2) {
                        return;
                     }

                     var32.kn = var1.A.readByte();
                     var29.addElement(var32);
                     ++var31;
                     if (!var2) {
                        break;
                     }
                  }
               }

               _o.d().C(var18, var23, var28, var29);
               return;
            case -66:
               m5 var17;
               (var17 = new m5()).f = var1.A.readShort();
               var17.H = var1.A.readByte();
               var17.G = var1.A.readByte();
               _o.d().C(var17);
               return;
            case -65:
               byte var16 = var1.A.readByte();
               int var22 = var1.A.readInt();
               short var25;
               short[] var6 = new short[var25 = var1.A.readShort()];
               int var7 = 0;

               while(true) {
                  if (var7 < var25) {
                     short[] var10000 = var6;
                     int var10001 = var7;
                     hj var10002 = var1;

                     try {
                        var10000[var10001] = (short)var10002.A.readByte();
                        if (!var2) {
                           break;
                        }

                        ++var7;
                        if (var2) {
                           continue;
                        }
                     } catch (Exception var13) {
                        throw a(var13);
                     }
                  }

                  var7 = var1.A.readByte();
                  break;
               }

               Vector var8 = new Vector();
               short var9 = var1.A.readShort();
               var25 = 0;

               Vector var34;
               while(true) {
                  if (var25 < var9) {
                     m5 var10;
                     (var10 = new m5()).f = var1.A.readShort();
                     var10.H = var1.A.readByte() * 24;
                     var10.G = var1.A.readByte() * 24;
                     m5 var33 = var10;
                     hj var35 = var1;

                     try {
                        var33.t = var35.A.readByte();
                        var34 = var8;
                        if (!var2) {
                           break;
                        }

                        var8.addElement(var10);
                        ++var25;
                        if (var2) {
                           continue;
                        }
                     } catch (Exception var12) {
                        throw a(var12);
                     }
                  }

                  try {
                     var34 = s9.B(var1);
                  } catch (Exception var13) {
                     throw a(var13);
                  }
                  break;
               }

               Vector var27 = var34;
               s1.x();
               _o.d().g(var16, var22, var6, (byte)var7, var8, var27);
               return;
            case -46:
               short var15 = var1.A.readShort();
               String var21 = var1.A.readUTF();
               _o.d().z(var15, var21);
               return;
            case -43:
               short var3;
               vc[] var4 = new vc[var3 = var1.A.readShort()];
               int var5 = 0;

               while(true) {
                  if (var5 < var3) {
                     var4[var5] = new vc();
                     if (!var2) {
                        break;
                     }

                     var4[var5].u = var1.A.readUTF();
                     var4[var5].T = var1.A.readInt();
                     var4[var5].c = var1.A.readInt();
                     ++var5;
                     if (var2) {
                        continue;
                     }
                  }

                  _o.d().W(var4);
                  break;
               }

               return;
            case 51:
               d9.d9_P();
               try {
                  d9.z(s1.s(var1));
               } catch (Exception var13) {
                  throw a(var13);
               }
               return;
            case 76:
               s9.F_void(var1);
               return;
            case 77:
               s9.W(var1);
         }
      } catch (Exception var14) {
         var14.printStackTrace();
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
