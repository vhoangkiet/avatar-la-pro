import java.util.Vector;

final class se implements hm {
   private static final String[] a;

   se(wp var1) {
   }

   public final void l() {
      Vector var1 = new Vector();
      if (d9.TM != null) {
         StringBuffer var10003 = new StringBuffer();
         String[] var2 = a;
         var1.addElement(new li(var10003.append(var2[0]).append(d9.TM.S).toString(), new vd(this)));
      }

      var1.addElement(new li(a[1], new u2(this)));
      __.G().b(var1, 1);
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "2. +3\b7.Ỿ:3mÚ\u0017";
      int var4 = "2. +3\b7.Ỿ:3mÚ\u0017".length();
      char var1 = 5;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 36;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 36;
               var10006 = var6;
            } else {
               var13 = 36;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 36;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 93;
                     break;
                  case 1:
                     var28 = 98;
                     break;
                  case 2:
                     var28 = 119;
                     break;
                  case 3:
                     var28 = 110;
                     break;
                  case 4:
                     var28 = 55;
                     break;
                  case 5:
                     var28 = 61;
                     break;
                  default:
                     var28 = 20;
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
