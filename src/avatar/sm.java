package avatar;

import java.util.Vector;

public final class sm extends el implements tt {
   private static final sm L;
   private static final String b;
   private static final long c;

   public static void y() {
      _u.q = (int)c;
      _g.P = 1;
      _i.C(0, _3.f_static());
      s7.g.C = L;
   }

   public final void C(hj var1) {
      boolean var2 = _j.R();

      try {
         int var3 = var1.A.readByte();
         int var4 = var1.A.readByte();
         if (_u.W((byte)var3, (byte)var4)) {
            (new StringBuffer()).append(b).append(var1.Q).toString();
            switch (var1.Q) {
               case 20:
                  var3 = var1.A.readByte();
                  Vector var27 = new Vector();
                  int var32 = 0;

                  while(true) {
                     if (var32 < 13) {
                        var27.addElement(new di(var1.A.readByte()));
                        if (var2) {
                           break;
                        }

                        ++var32;
                        if (!var2) {
                           continue;
                        }
                     }

                     var32 = var1.A.readInt();
                     vo.p();
                     _u.a();
                     _3.f_static().p(var32, (byte)var3, var27);
                     break;
                  }

                  sx var37 = sx.D();

                  try {
                     var37.s((byte)53);
                  } catch (Exception var8) {
                  }

                  var37.U();
                  return;
               case 21:
                  var3 = var1.A.readInt();
                  byte[] var31 = new byte[var4 = var1.A.readByte()];
                  int var35 = 0;

                  while(true) {
                     if (var35 < var4) {
                        byte[] var39 = var31;
                        int var41 = var35;
                        hj var43 = var1;

                        try {
                           var39[var41] = var43.A.readByte();
                           if (var2) {
                              break;
                           }

                           ++var35;
                           if (!var2) {
                              continue;
                           }
                        } catch (Exception var13) {
                           throw a(var13);
                        }
                     }

                     var35 = var1.A.readInt();
                     _u.Q3 = true;
                     _3.f_static().Y(var3, var31, var35);
                     _3.f_static().O();
                     break;
                  }

                  return;
               case 49:
                  var3 = var1.A.readInt();
                  var4 = var1.A.readInt();
                  boolean var30 = var1.A.readBoolean();
                  _3.f_static().D(var3, var4, var30);
                  return;
               case 50:
                  _3.f_static().Rp = false;
                  _3.f_static();
                  _3.y();
                  if (var1.A.available() <= 0) {
                     return;
                  } else {
                     var3 = var1.A.readInt();
                     byte[] var29 = new byte[var4 = var1.A.readByte()];
                     int var34 = 0;

                     while(true) {
                        if (var34 < var4) {
                           byte[] var38 = var29;
                           int var40 = var34;
                           hj var42 = var1;

                           try {
                              var38[var40] = var42.A.readByte();
                              if (var2) {
                                 break;
                              }

                              ++var34;
                              if (!var2) {
                                 continue;
                              }
                           } catch (Exception var12) {
                              throw a(var12);
                           }
                        }

                        _3.f_static().p(var3, var29);
                        break;
                     }

                     return;
                  }
               case 51:
                  var3 = var1.A.readInt();
                  var4 = var1.A.readByte();
                  int var28 = var1.A.readInt();
                  int var6 = var1.A.readInt();
                  _3.f_static();
                  _3.w(var3, (byte)var4, var28, var6);
                  return;
               case 53:
                  var3 = var1.A.readInt();
                  byte[] var22 = new byte[13];

                  label101: {
                     try {
                        int var5 = 0;

                        while(var5 < 13) {
                           byte[] var10000 = var22;
                           int var10001 = var5;
                           hj var10002 = var1;

                           try {
                              var10000[var10001] = var10002.A.readByte();
                              if (var2) {
                                 break label101;
                              }

                              ++var5;
                              if (var2) {
                                 break;
                              }
                           } catch (Exception var10) {
                              throw a(var10);
                           }
                        }
                     } catch (Exception var11) {
                        var22 = null;
                     }

                     vo.p();
                     _3.f_static();
                     _3.y();
                  }

                  try {
                     if (var22 != null) {
                        _3.f_static().p(var3, var22);
                     }
                  } catch (Exception var9) {
                     throw a(var9);
                  }

                  _u.p(var3, cx.Jx);
                  return;
               case 54:
                  String var15 = var1.A.readUTF();
                  _3.f_static().c(var15);
               default:
            }
         }
      } catch (Exception var14) {
         var14.printStackTrace();
      }
   }

   static {
      int var4 = 0;

      b = "tienlen: ";
                     long var0 = 4665412079110829711L;
                     long var11 = 6430236943018604171L ^ var0;
                     var4 = -1;
                     c = var11;
                     L = new sm();
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
