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
                  GameMidlet.a.kK = true;
                  GameMidlet.a.B = new int[3];
                  int var4 = 0;

                  while(true) {
                     if (var4 < 3) {
                        try {
                           GameMidlet.a.B[var4] = (Integer)var3.V(a[1]).h(var4);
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
                  GameMidlet.a.kK = false;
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

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[6];
      int var3 = 0;
      String var2 = "$\u001d^\u0001Azn\u0013\u0013U\u0012\u0006\u0018\u0015W\u001au!\u000e8\u0089\u001b\u0019Ốz=\u0003ộBUur<\u0006\b\u000eZ\u0001r`";
      int var4 = "$\u001d^\u0001Azn\u0013\u0013U\u0012\u0006\u0018\u0015W\u001au!\u000e8\u0089\u001b\u0019Ốz=\u0003ộBUur<\u0006\b\u000eZ\u0001r`".length();
      char var1 = 11;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 30;
         ++var8;
         String var10001 = var2.substring(var8, var8 + var1);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label50;
                  }

                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               }

               while(true) {
                  int var45 = var36[var10006];
                  switch (var6 % 7) {
                     case 0:
                        var45 = 101;
                        break;
                     case 1:
                        var45 = 100;
                        break;
                     case 2:
                        var45 = 37;
                        break;
                     case 3:
                        var45 = 107;
                        break;
                     case 4:
                        var45 = 25;
                        break;
                     case 5:
                        var45 = 13;
                        break;
                     default:
                        var45 = 3;
                  }

                  var36[var10006] = (char)(var45 ^ var10004 ^ var45);
                  ++var6;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var10004 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var10004 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var35 = new String(var20);
            switch (var10002) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label55;
                  }

                  var2 = "kb5{\u001b\t\u0005*MẸ2(\u0014ế\t&s.ậ\u000eN\u0002ầnf`\u0099\u0017@mnẅeZ\u001a\u0012g'*ẩ\u0013N\ths#z\u0014\u000b\u0014";
                  var4 = "kb5{\u001b\t\u0005*MẸ2(\u0014ế\t&s.ậ\u000eN\u0002ầnf`\u0099\u0017@mnẅeZ\u001a\u0012g'*ẩ\u0013N\ths#z\u0014\u000b\u0014".length();
                  var1 = 7;
                  var8 = -1;
            }

            var10000 = 99;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
