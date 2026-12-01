package avatar;

public class m1 {
   private static final String[] a;

   public int L(byte[] var1, int var2) {
      boolean var3 = _j.R();
      byte var4 = (byte)(var1.length - var2);

      while(var2 < var1.length) {
         var1[var2] = var4;
         ++var2;
         if (var3) {
            break;
         }
      }

      return var4;
   }

   public int j(byte[] var1) {
      boolean var2 = _j.R();
      int var3;
      if ((var3 = var1[var1.length - 1] & 255) <= var1.length && var3 != 0) {
         int var4 = 1;

         int var10000;
         while(true) {
            if (var4 <= var3) {
               var10000 = var1[var1.length - var4];
               if (var2) {
                  break;
               }

               if (var10000 != var3) {
                  String[] var5 = a;
                  throw new RuntimeException(new sf(var5[1]));
               }

               ++var4;
               if (!var2) {
                  continue;
               }
            }

            var10000 = var3;
            break;
         }

         return var10000;
      } else {
         throw new RuntimeException(new sf(a[0]));
      }
   }

   static {
      String[] var5 = new String[]{
         "pad block corrupted", // [0]
         "pad block corrupted" // [1]
      };
      a = var5;
   }
}
