import java.util.Vector;

final class cz implements hm {
   private static final String[] a;

   cz(k_ var1) {
   }

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      String[] var2 = a;
      var10000.addElement(new li(var2[1], new s6()));
      var1.addElement(new li(var2[0], new uf()));
      __.G().b(var1, 0);
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "Y2ẸY\tyỷcz\u0004E]~vn¸\u0010\u0010Jð\u0015Y2ẸY\tyỷcz\u0002YẊxvn;\u0015DJy7";
      int var4 = "Y2ẸY\tyỷcz\u0004E]~vn¸\u0010\u0010Jð\u0015Y2ẸY\tyỷcz\u0002YẊxvn;\u0015DJy7".length();
      char var1 = 20;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 93;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 93;
               var10006 = var6;
            } else {
               var13 = 93;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 93;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 80;
                     break;
                  case 1:
                     var28 = 7;
                     break;
                  case 2:
                     var28 = 56;
                     break;
                  case 3:
                     var28 = 109;
                     break;
                  case 4:
                     var28 = 116;
                     break;
                  case 5:
                     var28 = 76;
                     break;
                  default:
                     var28 = 11;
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
