package avatar;

import java.util.Vector;
import vn.lapro.GameMidlet;

public class vu implements hm {
   final e V;
   private final int Z;
   final int W;
   final int g;
   private static final String[] a;
   private static final long b;

   vu(e var1, int var2, int var3, int var4) {
      this.V = var1;
      this.Z = var2;
      this.W = var3;
      this.g = var4;
   }

   public final void l() {
      wn var1 = k9.J(this.V.X);
      if (this.Z == GameMidlet.a_m6.Y && (!k9.Y(var1.A) || this.W != 0)) {
         if (this.W == 1) {
            Vector var3;
            Vector var10000 = var3 = new Vector();
            String[] var2 = a;
            var10000.addElement(new li(var2[11], new vg(this)));
            var3.addElement(new li(var2[5], new cb(this)));
            var3.addElement(vo.Gp);
            vo.b(var2[7], var3);
            return;
         }

         vo.U(cx.O[this.W], new v7(this.W, this.g, this.V));
      }

   }

   private vu() {
      this.V = null;
      this.Z = 0;
      this.W = 0;
      this.g = 0;
   }

   public static t6 Q(long var0) {
      t6 var2 = new t6();

      try {
         Runtime var3 = Runtime.getRuntime();
         String[] var4 = a;
         var2.t(var4[1], var0);
         var2.g(var4[3], _t.o().HD.L().trim());
         var2.t(var4[6], var3.totalMemory() / b);
         var2.g(var4[8], _z.Q + ":" + _w.c);
         String var7 = System.getProperty(var4[9]);

         t6 var10000;
         String var10001;
         String var10002;
         label22: {
            try {
               var10000 = var2;
               var10001 = var4[4];
               if (var7 == null) {
                  var10002 = var4[2];
                  break label22;
               }
            } catch (kd var5) {
               throw a(var5);
            }

            var10002 = var7;
         }

         var10000.g(var10001, var10002);
      } catch (kd var6) {
         var6.printStackTrace();
      }

      return var2;
   }

   public static t6 d(String var0, String var1) {
      return new t6((new dh(tv.j(var0))).H(var1));
   }

   public static boolean b(t6 var0, long var1) {
      return var0.f(a[10]) == var1;
   }

   public static void k(String var0, String var1, t6 var2, q4 var3) {
      var0 = (new dh(tv.j(var0))).G(var2.toString());
      (new Thread(new ka(var0, a[0], var1, var3))).start();
   }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      String[] var7 = new String[]{
         "http://captcha.kietvh.io.vn", // [0]
         "time", // [1]
         "null", // [2]
         "userName", // [3]
         "platform", // [4]
         "Nhập số lần", // [5]
         "memory", // [6]
         "Bạn muốn sử dụng vật phẩm này?\n Có thể lựa chọn dùng 1 lần hoặc nhiều lần.", // [7]
         "providerAndClientType", // [8]
         "microedition.platform", // [9]
         "time", // [10]
         "Dùng 1 lần" // [11]
      };
      a = var7;
      long var0 = 5473284239318713004L;
      long var26 = 5473284239318714028L ^ var0;
      boolean var18 = true;
      b = var26;
   }
}
