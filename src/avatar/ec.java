package avatar;

import java.util.Vector;

public final class ec extends el implements tt {
   private static final ec Z = new ec();

   public static void D() {
      s9.j().h = Z;
   }

   public final void C(hj var1) {
      boolean var2 = _j.R();

      try {
         switch (var1.Q) {
            case -41:
               byte[] var22 = new byte[var1.A.available()];
               var1.A.read(var22);
               k9.h(var22);
               return;
            case -40:
               byte[] var21 = new byte[var1.A.available()];
               var1.A.read(var21);
               k9.k(var21);
               return;
            case -37:
               byte[] var20 = new byte[var1.A.available()];
               var1.A.read(var20);
               k9.a(var20);
               return;
            case -16:
               byte[] var19 = new byte[var1.A.available()];
               var1.A.read(var19);
               k9.b(var19);
               return;
            case -15:
               byte[] var18 = new byte[var1.A.available()];
               var1.A.read(var18);
               k9.Q(var18);
               return;
            case -14:
               vm var17;
               (var17 = new vm()).o = var1.A.readShort();
               var17.h = var1.A.readShort();
               int var23 = var1.A.readUnsignedShort();
               var17.A = new byte[var23];
               int var24 = 0;

               vm var28;
               while(true) {
                  if (var24 < var23) {
                     var28 = var17;
                     if (var2) {
                        break;
                     }

                     var17.A[var24] = var1.A.readByte();
                     ++var24;
                     if (!var2) {
                        continue;
                     }
                  }

                  var28 = var17;
                  break;
               }

               var28.x = -1;
               if (var1.A.available() >= 2) {
                  var17.x = var1.A.readShort();
               }

               k9.P(var17);
               return;
            case -11:
               Vector var5 = new Vector();
               short var3 = (short)var1.A.readByte();
               int var4 = 0;

               while(true) {
                  if (var4 < var3) {
                     vm var6;
                     (var6 = new vm()).o = var1.A.readShort();
                     boolean var10000 = var2;
                     vm var10001 = var6;
                     hj var10002 = var1;

                     try {
                        var10001.h = var10002.A.readShort();
                        var5.addElement(var6);
                        if (var10000) {
                           break;
                        }

                        ++var4;
                        if (!var2) {
                           continue;
                        }
                     } catch (Exception var14) {
                        throw a(var14);
                     }
                  }

                  var4 = var1.A.readShort();
                  break;
               }

               short var25 = var1.A.readShort();
               var3 = var1.A.readShort();
               short var7 = var1.A.readShort();
               short var8 = var1.A.readShort();
               byte var9 = var1.A.readByte();
               int var10 = 0;

               Vector var27;
               while(true) {
                  if (var10 < var9) {
                     vm var11;
                     (var11 = new vm()).o = var1.A.readShort();
                     vm var26 = var11;
                     hj var29 = var1;

                     try {
                        var26.h = var29.A.readShort();
                        var27 = var5;
                        if (var2) {
                           break;
                        }

                        var5.addElement(var11);
                        ++var10;
                        if (!var2) {
                           continue;
                        }
                     } catch (Exception var13) {
                        throw a(var13);
                     }
                  }

                  var1.A.readInt();
                  var27 = var5;
                  break;
               }

               k9.k(var27, var4, var25, var3, var7, var8);
               return;
            default:
         }
      } catch (Exception var15) {
         var15.printStackTrace();
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
