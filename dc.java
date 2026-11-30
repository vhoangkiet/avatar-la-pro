final class dc implements hm {
   final int i;
   final dn G;
   private static final String[] a;

   dc(dn var1, int var2) {
      this.G = var1;
      this.i = var2;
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

         (new dk(this, var2)).start();
      } catch (Exception var4) {
         vo.I(a[1]);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "eỲOt\\\u007fẚNsO<ẁg\u0019I;ỮtDƶW\u0007 ỰtØ7ĨẂ'\u0001<EỐW\u0007ł@:K7ZÔ\u0018eỲOt\\\u007fẚNsO<ẁg\u0019Q³NtAỎM\u0007 Ự";
      int var4 = "eỲOt\\\u007fẚNsO<ẁg\u0019I;ỮtDƶW\u0007 ỰtØ7ĨẂ'\u0001<EỐW\u0007ł@:K7ZÔ\u0018eỲOt\\\u007fẚNsO<ẁg\u0019Q³NtAỎM\u0007 Ự".length();
      char var1 = '+';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 58;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 58;
               var10006 = var6;
            } else {
               var13 = 58;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 58;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 29;
                     break;
                  case 1:
                     var28 = 105;
                     break;
                  case 2:
                     var28 = 27;
                     break;
                  case 3:
                     var28 = 110;
                     break;
                  case 4:
                     var28 = 22;
                     break;
                  case 5:
                     var28 = 45;
                     break;
                  default:
                     var28 = 3;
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
            return;
         }

         var1 = var2.charAt(var0);
      }
   }
}
