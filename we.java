public final class we implements hm {
   private final int V;
   private final int n;
   private final int j;
   public static int K;
   public static boolean Q;
   public static boolean A;
   private static int C;
   private static boolean z;
   private static final String[] a;

   public we(int var1, int var2, int var3) {
      this.V = var1;
      this.n = var2;
      this.j = var3;
   }

   public final void l() {
      if (Q) {
         StringBuffer var10000 = new StringBuffer();
         String[] var1 = a;
         vo.s(var10000.append(var1[0]).append(K).append(var1[2]).toString(), new d0());
      } else {
         Q = true;
         A = false;
         K = 0;
         vo.s(a[1], new d0());
         (new Thread(new cp(this.V, this.n, this.j))).start();
      }
   }

   static int d() {
      return C;
   }

   static boolean H() {
      return z;
   }

   static int A(int var0) {
      C = var0;
      return var0;
   }

   static boolean u(boolean var0) {
      z = var0;
      return var0;
   }

   static {
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "\u0019\u0002Ffyű)6\u0010\u0012j1ề1x_ģêy\u000eª6\u0010\u00120\u0019\u0002Ffy\u000eª6\u0010\u0012jỼ\u0010h1\u0003Wdyű)6\u0010\u0012j1ề1yWpẬ4@\u0007\u0013WģỊy\u0014ủ,WS|-\u000f\u0015x\u001bẕgpNh\u001aỒ_)\u0016+hŉẴ\u0012}Ỷ\u0014f";
      int var8 = "\u0019\u0002Ffyű)6\u0010\u0012j1ề1x_ģêy\u000eª6\u0010\u00120\u0019\u0002Ffy\u000eª6\u0010\u0012jỼ\u0010h1\u0003Wdyű)6\u0010\u0012j1ề1yWpẬ4@\u0007\u0013WģỊy\u0014ủ,WS|-\u000f\u0015x\u001bẕgpNh\u001aỒ_)\u0016+hŉẴ\u0012}Ỷ\u0014f".length();
      char var5 = 24;
      int var4 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var4;
            char[] var10003 = var6.substring(var4, var4 + var5).toCharArray();
            int var10004 = var10003.length;
            int var10 = 0;
            byte var19 = 41;
            var10002 = var10003;
            int var12 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 41;
               var10006 = var10;
            } else {
               var19 = 41;
               var12 = var10004;
               if (var10004 <= var10) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 41;
               var10006 = var10;
            }

            while(true) {
               int var34 = var10005[var10006];
               switch (var10 % 7) {
                  case 0:
                     var34 = 113;
                     break;
                  case 1:
                     var34 = 94;
                     break;
                  case 2:
                     var34 = 27;
                     break;
                  case 3:
                     var34 = 32;
                     break;
                  case 4:
                     var34 = 112;
                     break;
                  case 5:
                     var34 = 73;
                     break;
                  default:
                     var34 = 97;
               }

               var10005[var10006] = (char)(var34 ^ var10004 ^ var34);
               ++var10;
               if (var19 == 0) {
                  var10006 = var19;
                  var10005 = var10002;
                  var10004 = var19;
               } else {
                  if (var12 <= var10) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var19;
                  var10006 = var10;
               }
            }
         }

         String var25 = new String(var10002);
         boolean var14 = true;
         var9[var7++] = var25;
         if ((var4 += var5) >= var8) {
            a = var9;
            long var2 = 7493295241675098732L;
            long var18 = 2430770466146438040L ^ var2;
            var14 = true;
            long var0 = var18;
            K = 0;
            Q = false;
            A = false;
            C = (int)var0;
            z = false;
            return;
         }

         var5 = var6.charAt(var4);
      }
   }
}
