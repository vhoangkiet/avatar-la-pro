package avatar;

import java.util.Hashtable;

final class k2 implements hm {
   private static final String[] a;

   k2(l_ var1) {
   }

   public final void l() {
      StringBuffer var1;
      StringBuffer var10000 = var1 = new StringBuffer();
      String[] var3 = a;
      var10000.append(var3[2]);
      var1.append(var3[1]);
      var1.append(var3[4]);
      var1.append(var3[0]);
      var1.append(var3[3]);
      String var5 = var3[5];
      String var2 = var1.toString();
      String var4 = var5;
      _1.G = null;
      _1.Z().G(new Hashtable(), var4, var2, (byte)-1);
      vo.E = _1.Z();
   }

   static {
      String[] var5 = new String[]{
         "3. Quay lại đây và bấm nút tạo ảnh\n", // [0]
         "1. Mở rương người, rương đồ, rương nhà, rương kho (nếu có). Thằng nào không mở rương thì thiếu items ráng chịu, đừng có kêu\n", // [1]
         "Làm lần lượt các bước sau", // [2]
         "4. Sau khi tạo ảnh thành công thì sẽ có link ảnh, các vào link rồi tải ảnh về là được ^^\n", // [3]
         "2. Vào nông trại\n", // [4]
         "Hướng dẫn" // [5]
      };
      a = var5;
   }
}
