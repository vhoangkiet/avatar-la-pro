public class v_ implements hm {
   private static final String[] a;

   v_(kn var1) {
   }

   public final void l() {
      vo.I(mp.Z[5]);
   }

   private v_() {
   }

   public static void U(s9 param0, hj param1) {
      // $FF: Couldn't be decompiled
   }

   public static void X(String var0) {
      boolean var1 = _j.R();
      int var2 = 0;

      while(var2 < to.e.Q.size()) {
         t6 var3;
         t6 var10000 = var3 = to.e.V(var2);
         String[] var8 = a;
         qk var4 = var10000.V(var8[0]);
         boolean var5 = true;
         int var6 = 0;

         label33: {
            while(true) {
               if (var6 < var4.Q.size()) {
                  String var11 = var0.toLowerCase();
                  if (var1) {
                     break;
                  }

                  if (var11.indexOf(var4.P(var6).toLowerCase()) == -1) {
                     var5 = false;
                  }

                  ++var6;
                  if (!var1) {
                     continue;
                  }
               }

               if (!var5) {
                  break label33;
               }

               StringBuffer var12 = new StringBuffer();
               var8 = a;
               var12.append(var8[17]).append(var0).toString();
               break;
            }

            var8 = a;
            var3.k(var8[6], var3.O(var8[13]) + 1);
            var3.g(var8[18], b(var0));
         }

         ++var2;
         if (var1) {
            break;
         }
      }

   }

   public static String b(String var0) {
      char[] var4 = var0.toCharArray();
      StringBuffer var1 = new StringBuffer();
      boolean var2 = false;

      for(int var3 = 0; var3 < var4.length; ++var3) {
         if (var4[var3] == ' ') {
            if (var2) {
               break;
            }

            var1.delete(0, var1.length());
         } else {
            if (var4[var3] >= '0' && var4[var3] <= '9' || var4[var3] == '/') {
               var1.append(var4[var3]);
            }

            if (var4[var3] == '/') {
               var2 = true;
            }
         }
      }

      return var1.toString();
   }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      String[] var5 = new String[]{
         "pattern", // [0]
         "đúng", // [1]
         "thành công", // [2]
         "đã biến hình thành Kirby", // [3]
         "mừng bạn đã bán được", // [4]
         "Bạn có muốn biến hình tiếp nữa không?", // [5]
         "number", // [6]
         "phải có vé câu cá mập để được câu cá", // [7]
         "ServerNoticeHandler.handle ", // [8]
         "sai", // [9]
         "pin không chính xác", // [10]
         "Quay từ từ", // [11]
         "nhập mã pin", // [12]
         "number", // [13]
         "hết", // [14]
         "mua được một viên kim cương xanh", // [15]
         "pin chính xác", // [16]
         "Handled event notice: ", // [17]
         "counter" // [18]
      };
      a = var5;
      return;
   }
}
