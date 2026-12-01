package avatar;

import java.util.Vector;
import vn.lapro.GameMidlet;

public class g implements q4 {
   private final long R;
   private static final String[] a;

   g(uf var1, long var2) {
      this.R = var2;
   }

   public final void T(String var1) {
      boolean var2 = _j.c();
      t6 var11;

      Exception var10000;
      label60: {
         try {
            String[] var5 = a;
            (var11 = vu.d(var5[0], var1)).toString();
            if (!vu.b(var11, this.R)) {
               vo.I(var5[2]);
               return;
            }
         } catch (Exception var10) {
            var10000 = var10;
            boolean var10001 = false;
            break label60;
         }

         try {
            label73: {
               t6 var3 = var11;
               String[] var12 = a;
               if (var11.O(var12[3]) == 1) {
                  GameMidlet.a_m6.kK = true;
                  GameMidlet.a_m6.B = new int[3];
                  int var4 = 0;

                  while(true) {
                     if (var4 < 3) {
                        try {
                           GameMidlet.a_m6.B[var4] = (Integer)var3.V(a[1]).h(var4);
                           if (!var2) {
                              return;
                           }

                           ++var4;
                           if (var2) {
                              continue;
                           }
                        } catch (Exception var8) {
                           throw a(var8);
                        }
                     }

                     try {
                        if (var2) {
                           break label73;
                        }
                        break;
                     } catch (Exception var7) {
                        var10000 = var7;
                        boolean var15 = false;
                        throw a(var10000);
                     }
                  }
               }

               try {
                  GameMidlet.a_m6.kK = false;
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var16 = false;
                  throw a(var10000);
               }
            }

            vo.I(var11.Q(a[4]));
            return;
         } catch (Exception var9) {
            var10000 = var9;
            boolean var14 = false;
         }
      }

      var10000.printStackTrace();
   }

   public final void J() {
      vo.I(a[5]);
   }

   private g() {
   }

   public static boolean d(tq var0, int var1, Vector var2) {
      for(int var3 = 0; var3 < var2.size(); ++var3) {
         mb var4;
         if (((m8)(var4 = (mb)var2.elementAt(var3))).Y != var1 && Math.abs(var4.H - var0.f) <= 2 && Math.abs(var4.G - var0.H) <= 2) {
            return true;
         }
      }

      return false;
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      int var11 = 0;

      String[] var5 = new String[]{
         "_getFishing", // [0]
         "color2", // [1]
         "Có lỗi xảy ra!", // [2]
         "status", // [3]
         "message", // [4]
         "Kết nối thất bại hãy kiểm tra lại internet" // [5]
      };
      a = var5;
   }
}
