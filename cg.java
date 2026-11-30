final class cg implements Runnable {
   private final int S;
   private static final String[] a;

   cg(_6 var1, int var2) {
      this.S = var2;
   }

   public final void run() {
      byte var2 = 0;
      int var10000 = _j.c();
      int var3 = 0;
      boolean var1 = (boolean)var10000;

      while(true) {
         if (var3 < _6._h.size()) {
            mu var4;
            var10000 = (var4 = (mu)_6._h.elementAt(var3)).V;
            if (!var1) {
               break;
            }

            if (var10000 != -1 && var4.Z < 5) {
               de.Y = true;
               String[] var5 = a;
               vo.a(var5[0]);
               ep.u().U(_6._v, var3, this.S);
               var2 = 1;
               _6.H(600);
            }

            ++var3;
            if (var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      if (var10000 != 0) {
         vo.I(a[1]);
      }

   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "ą\u0019$e\u0019S\u009f{X:jÛ_Lv\u009a3\"MCế{\u001fd,\u0017\u0016ą\u009bj`Ê_Lv\u009a3\"MCế{\u001fjzV_\u000b4";
      int var4 = "ą\u0019$e\u0019S\u009f{X:jÛ_Lv\u009a3\"MCế{\u001fd,\u0017\u0016ą\u009bj`Ê_Lv\u009a3\"MCế{\u001fjzV_\u000b4".length();
      char var1 = 26;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 102;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 102;
               var10006 = var6;
            } else {
               var13 = 102;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 102;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 115;
                     break;
                  case 1:
                     var28 = 30;
                     break;
                  case 2:
                     var28 = 44;
                     break;
                  case 3:
                     var28 = 100;
                     break;
                  case 4:
                     var28 = 95;
                     break;
                  case 5:
                     var28 = 87;
                     break;
                  default:
                     var28 = 10;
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
