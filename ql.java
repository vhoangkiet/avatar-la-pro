final class ql implements hm {
   private final mh G;
   private static final String[] a;

   ql(_k var1, mh var2) {
      this.G = var2;
   }

   public final void l() {
      boolean var1 = _j.R();

      try {
         if (!vo.J.v.L().equals("")) {
            int var2;
            int var10000 = var2 = Math.abs(Integer.parseInt(vo.J.v.L()));

            try {
               if (var10000 > 100) {
                  vo.I(a[1]);
                  if (!var1) {
                     return;
                  }
               }
            } catch (Exception var7) {
               throw a(var7);
            }

            int var3 = 0;

            while(var3 < var2) {
               sa var4;
               int var5;
               int var6;
               label39: {
                  var4 = sa.r();
                  var5 = this.G.T;
                  if (d9.TM != null) {
                     var6 = d9.TM.Y;
                     if (!var1) {
                        break label39;
                     }
                  }

                  var6 = -1;
               }

               var4.R(var5, var6);
               ++var3;
               if (var1) {
                  break;
               }
            }
         }

      } catch (Exception var8) {
         vo.I(a[0]);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "\u0017\u007fú\u0014 +Ẏp}sÀ:>e8ỵk\u00148ẞd0\u0003ệ;XǤẺ+76yẕ:y+8ẻk\u0014%,¤pxs]ẕ,dp^øMt7-ỽf;Ù y-Ǳx;\u0005di";
      int var4 = "\u0017\u007fú\u0014 +Ẏp}sÀ:>e8ỵk\u00148ẞd0\u0003ệ;XǤẺ+76yẕ:y+8ẻk\u0014%,¤pxs]ẕ,dp^øMt7-ỽf;Ù y-Ǳx;\u0005di".length();
      char var1 = 21;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 107;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 107;
               var10006 = var6;
            } else {
               var13 = 107;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 107;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 59;
                     break;
                  case 1:
                     var28 = 125;
                     break;
                  case 2:
                     var28 = 112;
                     break;
                  case 3:
                     var28 = 95;
                     break;
                  case 4:
                     var28 = 63;
                     break;
                  case 5:
                     var28 = 50;
                     break;
                  default:
                     var28 = 46;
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
