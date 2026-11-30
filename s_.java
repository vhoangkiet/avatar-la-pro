public final class s_ extends el implements tt {
   private static final s_ w;
   private static final String[] b;
   private static final long c;

   public static void k() {
      _u.q = (int)c;
      _g.P = 0;
      _i.C(2, _d.D());
      s7.g.C = w;
   }

   public final void C(hj param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "5w\u0002/w";
      int var6 = "5w\u0002/w".length();
      char var3 = 2;
      int var10 = -1;

      label55:
      while(true) {
         byte var10000 = 103;
         ++var10;
         String var10001 = var4.substring(var10, var10 + var3);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var28 = var10001.toCharArray();
               int var10004 = var28.length;
               int var8 = 0;
               byte var31 = var10000;
               var23 = var28;
               int var16 = var10004;
               char[] var40;
               int var10006;
               if (var10004 <= 1) {
                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               } else {
                  var31 = var10000;
                  var16 = var10004;
                  if (var10004 <= var8) {
                     break label50;
                  }

                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               }

               while(true) {
                  int var49 = var40[var10006];
                  switch (var8 % 7) {
                     case 0:
                        var49 = 114;
                        break;
                     case 1:
                        var49 = 48;
                        break;
                     case 2:
                        var49 = 39;
                        break;
                     case 3:
                        var49 = 125;
                        break;
                     case 4:
                        var49 = 24;
                        break;
                     case 5:
                        var49 = 58;
                        break;
                     default:
                        var49 = 67;
                  }

                  var40[var10006] = (char)(var49 ^ var10004 ^ var49);
                  ++var8;
                  if (var31 == 0) {
                     var10006 = var31;
                     var40 = var23;
                     var10004 = var31;
                  } else {
                     if (var16 <= var8) {
                        break;
                     }

                     var40 = var23;
                     var10004 = var31;
                     var10006 = var8;
                  }
               }
            }

            String var39 = new String(var23);
            switch (var10002) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     b = var7;
                     long var0 = 7480804471962311209L;
                     long var26 = 5897472912959969835L ^ var0;
                     boolean var18 = true;
                     c = var26;
                     w = new s_();
                     return;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label55;
                  }

                  var4 = "i+<m\u0002i+";
                  var6 = "i+<m\u0002i+".length();
                  var3 = 4;
                  var10 = -1;
            }

            var10000 = 59;
            ++var10;
            var10001 = var4.substring(var10, var10 + var3);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
