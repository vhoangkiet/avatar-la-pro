package avatar;

final class ql implements hm {
   private final mh G;
   private static final String[] a;

   ql(_k var1, mh var2) {
      this.G = var2;
   }

   public final void l() {
      boolean var1 = _j.R();

      try {
         if (!vo.J.v.L().equals("")) {
            int var2;
            int var10000 = var2 = Math.abs(Integer.parseInt(vo.J.v.L()));

            try {
               if (var10000 > 100) {
                  vo.I(a[1]);
                  if (!var1) {
                     return;
                  }
               }
            } catch (Exception var7) {
               throw a(var7);
            }

            int var3 = 0;

            while(var3 < var2) {
               sa var4;
               int var5;
               int var6;
               label39: {
                  var4 = sa.r();
                  var5 = this.G.T;
                  if (d9.TM != null) {
                     var6 = d9.TM.Y;
                     if (!var1) {
                        break label39;
                     }
                  }

                  var6 = -1;
               }

               var4.R(var5, var6);
               ++var3;
               if (var1) {
                  break;
               }
            }
         }

      } catch (Exception var8) {
         vo.I(a[0]);
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "Giá trị không hợp lệ!", // [0]
         "Số lượng bạn nhập quá nhiều! Hãy nhập ít hơn 100" // [1]
      };
      a = var5;
   }
}
