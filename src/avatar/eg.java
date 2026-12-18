package avatar;

import java.util.Hashtable;

public final class eg {
   private static String l;
   public static int L;
   public static int n;
   public static final Hashtable w;
   public static final Hashtable K;
   public static boolean d;
   public static boolean c;
   private static boolean B;
   private static final String[] a;
   private static final long b;

   public static void N(String param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   private static void x(String var0, String var1, String var2) {
      t6 var3 = new t6();
      long var4 = System.currentTimeMillis();

      try {
         String[] var6 = a;
         var3.t(var6[21], var4);
         var3.g(var6[36], var0);
         var3.g(var6[22], var1);
         var3.g(var6[18], var2);
      } catch (kd var8) {
         var8.printStackTrace();
      }

      try {
         String[] var9 = a;
         (new Thread(new ka((new dh(tv.j(var9[9]))).G(var3.toString()), var9[5], var9[35], new l7()))).start();
      } catch (Exception var7) {
      }
   }

   public static void b() {
      B = false;
      if (!c) {
         String[] var4 = a;
         vo.a(var4[30]);
         t6 var0 = new t6();
         long var1 = System.currentTimeMillis();

         try {
            Runtime var3 = Runtime.getRuntime();

            t6 var10000;
            String var10001;
            String var10002;
            label28: {
               try {
                  var0.t(var4[32], var1);
                  var0.t(var4[19], var3.totalMemory() / b);
                  var0.g(var4[4], _z.Q + ":" + _w.c);
                  var10000 = var0;
                  var10001 = var4[0];
                  if (System.getProperty(var4[26]) == null) {
                     var10002 = var4[31];
                     break label28;
                  }
               } catch (kd var5) {
                  throw a(var5);
               }

               var4 = a;
               var10002 = System.getProperty(var4[25]);
            }

            var10000.g(var10001, var10002);
         } catch (kd var6) {
            var6.printStackTrace();
         }

         try {
            var4 = a;
            (new Thread(new ka((new dh(tv.j(var4[2]))).G(var0.toString()), var4[8], var4[24], new vl(var1)))).start();
            return;
         } catch (Exception var7) {
            vo.I(a[23]);
         }
      }

   }

   static {
      String[] var7 = new String[]{
         "platform", // [0]
         ") vào từ điển tiếng ", // [1]
         "_getAvData", // [2]
         "vietnam", // [3]
         "providerAndClientType", // [4]
         "http://captcha.kietvh.io.vn", // [5]
         "avatarAV", // [6]
         "english", // [7]
         "http://captcha.kietvh.io.vn", // [8]
         "_saveAvData", // [9]
         "Anh", // [10]
         ") vào từ điển tiếng ", // [11]
         "Anh", // [12]
         "Đã thêm (", // [13]
         "vietnam", // [14]
         "co.giao", // [15]
         "...", // [16]
         "Đáp án", // [17]
         "type", // [18]
         "memory", // [19]
         "Việt", // [20]
         "time", // [21]
         "answer", // [22]
         "Có lỗi xảy ra!", // [23]
         "getAvData", // [24]
         "microedition.platform", // [25]
         "microedition.platform", // [26]
         "tieng.anh", // [27]
         "english", // [28]
         "Đã cập nhật (", // [29]
         "Đang lấy dữ liệu từ điển..", // [30]
         "null", // [31]
         "time", // [32]
         "tieng.viet", // [33]
         "Việt", // [34]
         "saveAvData", // [35]
         "question" // [36]
      };
      a = var7;
      long var0 = 7464896547888194380L;
      long var26 = 7464896547888195404L ^ var0;
      boolean var18 = true;
      b = var26;
      l = a[6];
      w = new Hashtable();
      K = new Hashtable();
      d = true;
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
