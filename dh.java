public final class dh {
   private final byte[] S;
   private final byte[] N;
   private static final String[] a;

   public dh(String var1) {
      this.S = var1.getBytes();
      this.N = new byte[16];
   }

   public final String G(String var1) {
      byte[] var4 = var1.getBytes(a[1]);
      e5 var2 = new e5();
      kk var6;
      (var6 = new kk(new z(var2))).V(true, new d3(new q6(this.S), this.N));
      byte[] var3 = new byte[var6.K(var4.length)];
      int var5 = var6.E(var4, 0, var4.length, var3, 0);
      var6.P(var3, var5);
      return new String(eh.V(var3));
   }

   public final String H(String var1) {
      byte[] var4 = eh.O(var1);
      e5 var2 = new e5();
      kk var7;
      (var7 = new kk(new z(var2))).V(false, new d3(new q6(this.S), this.N));
      byte[] var3 = new byte[var7.K(var4.length)];
      int var5;
      int var6;
      byte[] var8 = new byte[var6 = (var5 = var7.E(var4, 0, var4.length, var3, 0)) + var7.P(var3, var5)];
      System.arraycopy(var3, 0, var8, 0, var6);
      return new String(var8, a[0]);
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "\u0015Q\u0003)&\u0005\u0015Q\u0003)&";
      int var4 = "\u0015Q\u0003)&\u0005\u0015Q\u0003)&".length();
      char var1 = 5;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 17;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 17;
               var10006 = var6;
            } else {
               var13 = 17;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 17;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 81;
                     break;
                  case 1:
                     var28 = 20;
                     break;
                  case 2:
                     var28 = 84;
                     break;
                  case 3:
                     var28 = 21;
                     break;
                  case 4:
                     var28 = 15;
                     break;
                  case 5:
                     var28 = 120;
                     break;
                  default:
                     var28 = 5;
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
