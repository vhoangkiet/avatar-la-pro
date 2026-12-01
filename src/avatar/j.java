package avatar;

final class j implements hm {
   final int V;
   final cm I;
   private static final String[] a;

   j(cm var1, int var2) {
      this.I = var1;
      this.V = var2;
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

         (new kl(this, var2)).start();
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
