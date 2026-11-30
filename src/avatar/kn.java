package avatar;

import java.util.Vector;

public final class kn implements hm {
   public static boolean P;
   public static String D;
   public static long k;
   public static int t;
   public static int v;
   private final int z;
   private static final String[] a;
   private static final long b;

   public kn(int var1) {
      this.z = var1;
   }

   public final void l() {
      switch (this.z) {
         case 1:
            _b var2;
            _b var7 = var2 = _b.v(mp.Z[0]);
            String var8 = mp.Z[2];
            String[] var6 = a;
            var7.y(var8, var6[6], 5, 60, 2, v, mp.Z[3], (hm)null);
            var2.e(mp.Z[1], var6[7], qu.Z(D, var6[5], "\n"), false, (hm)null);
            var2.i(mp.Z[4], new v_(this));
            tc var3 = new tc(this, var2);
            var2.l = var3;
            var2.y();
         case 3:
         default:
            return;
         case 2:
            Vector var1;
            (var1 = new Vector()).addElement(new li(qu.v(!P), new kn(4)));
            String[] var5 = a;
            var1.addElement(new li(var5[2], new kn(1)));
            __.G().b(var1, 2);
            return;
         case 4:
            if (P = !P) {
               k = System.currentTimeMillis() - (long)(v * 1000) + b;
               t = 0;
            }

            d9 var10000 = d9.d9_P();
            StringBuffer var10001 = new StringBuffer();
            String[] var4 = a;
            var10000.y(var10001.append(var4[4]).append(qu.v(P)).append(var4[3]).toString());
      }
   }

   static {
      String[] var11 = new String[]{
         "Avatar/nTeamobi", // [0]
         "autochat", // [1]
         "Cài đặt", // [2]
         " auto chat!", // [3]
         "Đã ", // [4]
         "/n", // [5]
         "delay", // [6]
         "text" // [7]
      };
      a = var11;
      long var4 = 3128227876426117899L;
      long var33 = -689069825680837874L ^ var4;
      boolean var24 = true;
      long var2 = var33;
      long var0 = 8606099290457328304L;
      var33 = 8606099290457327960L ^ var0;
      var24 = true;
      b = var33;
      String[] var16 = a;
      D = var16[0];
      v = (int)var2;
      String var13;
      if ((var13 = tn.R(var16[1])) != null) {
         D = var13;
      }

   }
}
