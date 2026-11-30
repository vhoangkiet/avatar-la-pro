package avatar;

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
      String[] var5 = new String[]{
         "Hướng dẫn", // [0]
         "height", // [1]
         "idImg", // [2]
         "type", // [3]
         "id", // [4]
         "Tạo ảnh", // [5]
         "type", // [6]
         "sprite", // [7]
         "width", // [8]
         "name", // [9]
         "id", // [10]
         "image", // [11]
         "name" // [12]
      };
      a = var5;
      g = new Vector();
      l = new Vector();
      n = new Vector();
      L = "";
   }
}
