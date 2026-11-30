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
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "Nn\f\u0010?!LAl\tNn\f\u0010?!LAl";
      int var4 = "Nn\f\u0010?!LAl\tNn\f\u0010?!LAl".length();
      char var1 = '\t';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 62;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 62;
               var10006 = var6;
            } else {
               var13 = 62;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 62;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 28;
                     break;
                  case 1:
                     var28 = 57;
                     break;
                  case 2:
                     var28 = 65;
                     break;
                  case 3:
                     var28 = 90;
                     break;
                  case 4:
                     var28 = 67;
                     break;
                  case 5:
                     var28 = 115;
                     break;
                  default:
                     var28 = 29;
               }

               var10005[var10006] = (char)(var28 ^ var10004 ^ var28);
               ++var6;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var10004 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var13;
                  var10006 = var6;
               }
            }
         }

         String var19 = new String(var10002);
         boolean var10 = true;
         var5[var3++] = var19;
         if ((var0 += var1) >= var4) {
            a = var5;
            F = Z();
            return;
         }

         var1 = var2.charAt(var0);
      }
   }

   private static kd a(kd var0) {
      return var0;
   }
}
