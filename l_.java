import java.util.Vector;

public final class l_ implements hm {
   public static Vector g;
   public static Vector l;
   public static Vector n;
   public static String L;
   private static final String[] a;

   public static void m() {
      g = l = n = new Vector();
      L = "";
   }

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      String[] var3 = a;
      var10000.addElement(new li(var3[5], new vr(this)));
      var1.addElement(new li(var3[0], new k2(this)));
      __.G().b(var1, 1);
   }

   static void Q(l_ var0, Vector var1, qk var2) {
      boolean var3 = _j.R();
      qk var8 = var2;
      Vector var7 = var1;
      if (var1 != null) {
         int var9 = 0;

         while(var9 < var7.size()) {
            wn var4;
            if ((var4 = k9.J(((e)var7.elementAt(var9)).X)).n != 2135 && var4.n != 2136) {
               label21: {
                  if (var4.n >= 2000) {
                     t6 var10001 = new t6();
                     String[] var6 = a;
                     var8.c(var10001.k(var6[10], var4.n).g(var6[12], var4.m).k(var6[2], var4.S).k(var6[6], var4.A));
                     if (!var3) {
                        break label21;
                     }
                  }

                  kt var5 = k9.E[var4.S];
                  t6 var11 = new t6();
                  String[] var10 = a;
                  var8.c(var11.k(var10[4], var4.n).g(var10[9], var4.m).k(var10[3], var4.A).g(var10[7], (new t6()).k(var10[11], var5.V).k("x", var5.w).k("y", var5.Z).k(var10[8], var5.p).k(var10[1], var5.U)));
               }
            }

            ++var9;
            if (var3) {
               break;
            }
         }
      }

   }

   static {
      String[] var5 = new String[13];
      int var3 = 0;
      String var2 = "3ǚẩ|K\u0007sỐ\u0004\u0006\u0013\u000f\u001buDS\u0005\u0012\u000e;\u007fK\u0004\u000f\u0013\u0002w\u0002\u0012\u000e\u0007/ị\u001d2ẏI\u007f\u0004\u000f\u0013\u0002w\u0006\b\u001a\u0000{XB\u0005\f\u0003\u0016fD\u0004\u0015\u000b\u001fw\u0002\u0012\u000e";
      int var4 = "3ǚẩ|K\u0007sỐ\u0004\u0006\u0013\u000f\u001buDS\u0005\u0012\u000e;\u007fK\u0004\u000f\u0013\u0002w\u0002\u0012\u000e\u0007/ị\u001d2ẏI\u007f\u0004\u000f\u0013\u0002w\u0006\b\u001a\u0000{XB\u0005\f\u0003\u0016fD\u0004\u0015\u000b\u001fw\u0002\u0012\u000e".length();
      char var1 = '\t';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 20;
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
                        var45 = 111;
                        break;
                     case 1:
                        var45 = 126;
                        break;
                     case 2:
                        var45 = 102;
                        break;
                     case 3:
                        var45 = 6;
                        break;
                     case 4:
                        var45 = 56;
                        break;
                     case 5:
                        var45 = 51;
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
                     g = new Vector();
                     l = new Vector();
                     n = new Vector();
                     L = "";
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

                  var2 = "\u000e\u001b\u000fiU\u0004\t\u0017\u0003k";
                  var4 = "\u000e\u001b\u000fiU\u0004\t\u0017\u0003k".length();
                  var1 = 5;
                  var8 = -1;
            }

            var10000 = 8;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
