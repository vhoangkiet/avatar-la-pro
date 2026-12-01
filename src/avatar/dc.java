package avatar;

final class dc implements hm {
   final int i;
   final dn G;
   private static final String[] a;

   dc(dn var1, int var2) {
      this.G = var1;
      this.i = var2;
   }

   public final void l() {
      boolean var1 = _j.R();

      try {
         int var2;
         int var10000 = var2 = Integer.parseInt(vo.J.v.L());

         try {
            if (var10000 > _6._h.size()) {
               vo.I(a[0]);
               if (!var1) {
                  return;
               }
            }
         } catch (Exception var3) {
            throw a(var3);
         }

         (new dk(this, var2)).start();
      } catch (Exception var4) {
         vo.I(a[1]);
      }
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "Bạn phải nhập nhỏ hơn số ô đất hiện đang có", // [0]
         "Bạn phải nhập vào một số" // [1]
      };
      a = var5;
   }
}
