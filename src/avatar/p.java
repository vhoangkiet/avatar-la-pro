package avatar;

final class p implements hm {
   private final q5[] A;
   private static final String[] a;

   p(q5[] var1) {
      this.A = var1;
   }

   public final void l() {
      if (this.A[0].L().equals("")) {
         String[] var2 = a;
         vo.I(var2[1]);
      } else if (!this.A[1].L().equals("") && !this.A[2].L().equals("")) {
         if (!this.A[1].L().equals(this.A[2].L())) {
            vo.I(a[0]);
         } else {
            vo.E = null;
            sa.r().M(this.A[0].L().toLowerCase(), this.A[1].L().toLowerCase(), this.A[3].L());
         }
      } else {
         String[] var1 = a;
         vo.I(var1[2]);
      }
   }

   static {
      String[] var5 = new String[]{
         "Hai mật khẩu không giống nhau", // [0]
         "Bạn chưa nhập tên", // [1]
         "Bạn chưa nhập mật khẩu" // [2]
      };
      a = var5;
   }
}
