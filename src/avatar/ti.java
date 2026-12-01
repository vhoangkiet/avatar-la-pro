package avatar;

public final class ti implements Runnable {
   public static boolean I;
   private static boolean[] j;
   public static Thread f;
   public static hx w;
   private static final String a;
   private static final long[] b;
   private static final Long[] c;

   public final void run() {
      // $FF: Couldn't be decompiled
   }

    public static void Q() {
        block11: {
            try {
                f.interrupt();
            }
            catch (Exception exception) {}
            try {
                w.interrupt();
            }
            catch (Exception exception) {}
            try {
                I = false;
                if (r.V) {
                    r.c().n();
                    ti.j[0] = true;
                    f = new Thread(new ti());
                    f.start();
                    return;
                }
            }
            catch (Exception exception) {
                throw ti.a(exception);
            }
            try {
                try {
                    if (!wx.I || !wx.D) break block11;
                }
                catch (Exception exception) {
                    throw ti.a(exception);
                }
                ti.j[1] = true;
                wx.D = false;
                f = new Thread(new ti());
                f.start();
            }
            catch (Exception exception) {
                throw ti.a(exception);
            }
        }
    }

   static {
      int var19 = 0;

      a = "Tự động đăng nhập lại sau 16 giây";
                     long var0 = 3166928287178803947L;
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\t\u0080\u0098\u001c±\u0088ÄÀzO\u0007\tÍ\u0011è@";
                     int var5 = "\t\u0080\u0098\u001c±\u0088ÄÀzO\u0007\tÍ\u0011è@".length();
                     int var2 = 0;

                     label37:
                     while(true) {
                        var19 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var19, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        long[] var10000 = var6;
                        var19 = var3++;
                        long var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var36 = -1;

                        while(true) {
                           long var45 = var30 ^ var0;
                           switch (var36) {
                              case 0:
                                 var10000[var19] = var45;
                                 if (var2 >= var5) {
                                    b = var6;
                                    c = new Long[4];
                                    j = new boolean[2];
                                 }
                                 break;
                              default:
                                 var10000[var19] = var45;
                                 if (var2 < var5) {
                                    continue label37;
                                 }

                                 var4 = "+\u0094\u0099\u0094\u001cHe \u007fÚÛ S\u009a ~";
                                 var5 = "+\u0094\u0099\u0094\u001cHe \u007fÚÛ S\u009a ~".length();
                                 var2 = 0;
                           }

                           var19 = var2;
                           var2 += 8;
                           var7 = var4.substring(var19, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var6;
                           var19 = var3++;
                           var30 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var36 = 0;
                        }
                     }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 21086) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
