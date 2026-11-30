public final class ku {
   private static qk F;
   private static final String[] a;

   private ku() {
   }

   public static boolean c(String param0) {
      // $FF: Couldn't be decompiled
   }

   public static void R(String var0) {
      if (var0 != null && var0.length() != 0 && !c(var0)) {
         F.c(var0);
         k();
      }
   }

   public static void b() {
      F = new qk();
      k();
   }

   private static qk Z() {
      String var0;
      if ((var0 = tn.R(a[0])) != null) {
         try {
            return new qk(var0);
         } catch (kd var1) {
            var1.printStackTrace();
         }
      }

      return new qk();
   }

   private static void k() {
      tn.b(a[1], F.toString());
   }

   static {
      String[] var5 = new String[]{
         "listBlock", // [0]
         "listBlock" // [1]
      };
      a = var5;
      F = Z();
      return;
   }

   private static kd a(kd var0) {
      return var0;
   }
}
