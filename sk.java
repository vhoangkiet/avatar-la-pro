final class sk extends Thread {
   private final int V;
   private static final String[] a;
   private static final long b;

   sk(int var1) {
      this.V = var1;
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }

   static {
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "r8uè\\\u001b\u0004*u*IËr5\u007fčĉK^<<7ằz\u0005Uẽ;\u007fokP\u0019";
      int var6 = "r8uè\\\u001b\u0004*u*IËr5\u007fčĉK^<<7ằz\u0005Uẽ;\u007fokP\u0019".length();
      char var3 = 5;
      int var2 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var2;
            char[] var10003 = var4.substring(var2, var2 + var3).toCharArray();
            int var10004 = var10003.length;
            int var8 = 0;
            byte var17 = 27;
            var10002 = var10003;
            int var10 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 27;
               var10006 = var8;
            } else {
               var17 = 27;
               var10 = var10004;
               if (var10004 <= var8) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 27;
               var10006 = var8;
            }

            while(true) {
               int var32 = var10005[var10006];
               switch (var8 % 7) {
                  case 0:
                     var32 = 73;
                     break;
                  case 1:
                     var32 = 68;
                     break;
                  case 2:
                     var32 = 7;
                     break;
                  case 3:
                     var32 = 17;
                     break;
                  case 4:
                     var32 = 62;
                     break;
                  case 5:
                     var32 = 34;
                     break;
                  default:
                     var32 = 7;
               }

               var10005[var10006] = (char)(var32 ^ var10004 ^ var32);
               ++var8;
               if (var17 == 0) {
                  var10006 = var17;
                  var10005 = var10002;
                  var10004 = var17;
               } else {
                  if (var10 <= var8) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var17;
                  var10006 = var8;
               }
            }
         }

         String var23 = new String(var10002);
         boolean var12 = true;
         var7[var5++] = var23;
         if ((var2 += var3) >= var6) {
            a = var7;
            long var0 = 5758671855131558849L;
            long var16 = 5758671855131557929L ^ var0;
            var12 = true;
            b = var16;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }
}
