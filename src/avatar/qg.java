package avatar;

final class qg implements hm {
   private static final String[] a;

   qg(e8 var1) {
   }

   public final void l() {
      ss.W = !ss.W;
      StringBuffer var10000 = new StringBuffer();
      String[] var1 = a;
      var10000 = var10000.append(var1[0]);
      String var10001;
      if (ss.W) {
         var10001 = var1[2];
      } else {
         var1 = a;
         var10001 = var1[3];
      }

      vo.I(var10000.append(var10001).append(a[1]).toString());
   }

   static {
      String[] var5 = new String[]{
         "Đã ", // [0]
         " hành động trao đổi với số lượng.", // [1]
         "Bật", // [2]
         "Tắt" // [3]
      };
      a = var5;
   }
}
