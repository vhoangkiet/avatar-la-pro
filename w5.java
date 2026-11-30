final class w5 implements Runnable {
   private final w9 d;
   private static final String a;
   private static final long b;

   w5(w9 var1) {
      this.d = var1;
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   private void l(hj var1) {
      byte var2 = var1.A.readByte();
      this.d.V = new byte[var2];

      for(int var3 = 0; var3 < var2; ++var3) {
         this.d.V[var3] = var1.A.readByte();
      }

      for(int var5 = 0; var5 < this.d.V.length - 1; ++var5) {
         this.d.V[var5 + 1] ^= this.d.V[var5];
      }

      this.d.W = true;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      char[] var10003 = "\r\u0005".toCharArray();
      int var10004 = var10003.length;
      int var2 = 0;
      byte var13 = 105;
      char[] var10002 = var10003;
      int var4 = var10004;
      char[] var15;
      byte var21;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var15 = var10003;
         var10005 = var2;
         var21 = var10003[var2];
         var10007 = 105;
         var10006 = (char)var21;
         switch (var2 % 7) {
            case 0:
               var21 = 47;
               break;
            case 1:
               var21 = 14;
               break;
            case 2:
               var21 = 103;
               break;
            case 3:
               var21 = 86;
               break;
            case 4:
               var21 = 89;
               break;
            case 5:
               var21 = 40;
               break;
            default:
               var21 = 116;
         }
      } else {
         var13 = 105;
         var4 = var10004;
         if (var10004 <= var2) {
            String var19 = new String(var10003);
            var4 = -1;
            a = var19;
            long var3 = 726086596978306867L;
            long var12 = 726086596978306759L ^ var3;
            var4 = -1;
            b = var12;
            return;
         }

         var15 = var10003;
         var10005 = var2;
         var21 = var10003[var2];
         var10007 = 105;
         var10006 = (char)var21;
         switch (var2 % 7) {
            case 0:
               var21 = 47;
               break;
            case 1:
               var21 = 14;
               break;
            case 2:
               var21 = 103;
               break;
            case 3:
               var21 = 86;
               break;
            case 4:
               var21 = 89;
               break;
            case 5:
               var21 = 40;
               break;
            default:
               var21 = 116;
         }
      }

      while(true) {
         var15[var10005] = (char)(var10006 ^ var10007 ^ var21);
         ++var2;
         if (var13 == 0) {
            var15 = var10002;
            var10005 = var13;
            var21 = var10002[var13];
            var10007 = var13;
            var10006 = (char)var21;
            switch (var2 % 7) {
               case 0:
                  var21 = 47;
                  break;
               case 1:
                  var21 = 14;
                  break;
               case 2:
                  var21 = 103;
                  break;
               case 3:
                  var21 = 86;
                  break;
               case 4:
                  var21 = 89;
                  break;
               case 5:
                  var21 = 40;
                  break;
               default:
                  var21 = 116;
            }
         } else {
            if (var4 <= var2) {
               String var18 = new String(var10002);
               var4 = -1;
               a = var18;
               long var0 = 726086596978306867L;
               long var11 = 726086596978306759L ^ var0;
               var4 = -1;
               b = var11;
               return;
            }

            var15 = var10002;
            var10005 = var2;
            var21 = var10002[var2];
            var10007 = var13;
            var10006 = (char)var21;
            switch (var2 % 7) {
               case 0:
                  var21 = 47;
                  break;
               case 1:
                  var21 = 14;
                  break;
               case 2:
                  var21 = 103;
                  break;
               case 3:
                  var21 = 86;
                  break;
               case 4:
                  var21 = 89;
                  break;
               case 5:
                  var21 = 40;
                  break;
               default:
                  var21 = 116;
            }
         }
      }
   }
}
