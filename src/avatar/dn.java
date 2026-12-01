package avatar;

final class dn implements hm {
   final _6 e;
   private static final String[] a;

   dn(_6 var1) {
      this.e = var1;
   }

   public final void l() {
      boolean var1 = _j.R();

      try {
         int var2;
         int var10000 = var2 = Integer.parseInt(vo.J.v.L());

         try {
            if (var10000 <= 0) {
               vo.I(a[0]);
               if (!var1) {
                  return;
               }
            }
         } catch (Exception var4) {
            throw a(var4);
         }

         String[] var3 = a;
         vo.J.c(var3[1], new dc(this, var2), 1);
         vo.J.v.F(true);
         vo.J.v.M(String.valueOf(_6._h.size()));
      } catch (Exception var5) {
         vo.I(a[2]);
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "Bạn phải nhập 1 số lớn hơn 0", // [0]
         "Đến ô:", // [1]
         "Bạn phải nhập vào một số" // [2]
      };
      a = var5;
   }
}
