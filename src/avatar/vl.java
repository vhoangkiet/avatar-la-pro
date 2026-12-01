package avatar;

import java.util.Hashtable;

final class vl implements q4 {
   private final long D;
   private static final String[] a;

   vl(long var1) {
      this.D = var1;
   }

   public final void T(String var1) {
      boolean var2 = _j.R();

      try {
         String[] var6 = a;
         t6 var9;
         if ((var9 = new t6((new dh(tv.j(var6[10]))).H(var1))).f(var6[2]) != this.D) {
            vo.I(var6[6]);
         } else {
            var6 = a;
            qk var3 = var9.V(var6[11]);
            int var4 = 0;

            while(var4 < var3.Q.size()) {
               Hashtable var10000 = eg.w;
               t6 var10003 = var3.V(var4);
               var6 = a;
               var10000.put(new String(eh.O(var10003.Q(var6[8])), var6[3]), var3.V(var4).Q(var6[1]));
               ++var4;
               if (var2) {
                  break;
               }
            }

            var6 = a;
            qk var11 = var9.V(var6[9]);
            int var10 = 0;

            while(true) {
               if (var10 < var11.Q.size()) {
                  try {
                     eg.K.put(new String(eh.O(var11.V(var10).Q(a[5])), a[7]), new String(eh.O(var11.V(var10).Q(a[0])), a[7]));
                     if (var2) {
                        break;
                     }

                     ++var10;
                     if (!var2) {
                        continue;
                     }
                  } catch (Exception var7) {
                     throw a(var7);
                  }
               }

               eg.c = true;
               vo.I(a[12]);
               break;
            }

         }
      } catch (Exception var8) {
         var8.printStackTrace();
      }
   }

   public final void J() {
      vo.I(a[4]);
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "answer", // [0]
         "answer", // [1]
         "time", // [2]
         "UTF-8", // [3]
         "Kết nối thất bại hãy kiểm tra lại internet", // [4]
         "question", // [5]
         "Có lỗi xảy ra!", // [6]
         "UTF-8", // [7]
         "question", // [8]
         "vietnam", // [9]
         "_getAvData", // [10]
         "english", // [11]
         "Đã lấy xong dữ liệu cô giáo" // [12]
      };
      a = var5;
   }
}
