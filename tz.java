import java.util.Vector;

final class tz implements hm {
   private static final String[] a;

   tz(qh var1) {
   }

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      String[] var2 = a;
      var10000.addElement(new li(var2[5], new cr(1)));
      var1.addElement(new li(var2[0], new cr(4)));
      var1.addElement(new li(var2[6], new cr(7)));
      var1.addElement(new li(var2[3], new cr(5)));
      var1.addElement(new li(var2[1], new cr(6)));
      var1.addElement(new li(var2[4], new cr(2)));
      var1.addElement(new li(var2[2], new cr(3)));
      __.G().b(var1, 2);
   }

   static {
      String[] var5 = new String[7];
      int var3 = 0;
      String var2 = "\u0016F:9gf[\u000e\u0016G*.gqULN)6=dH\u0011\u0012G*y=mO\u001b\u0001=8'b\u0014\u0016@6\u0007\u0011N6#(h[\f\u0012]:#=|\u0014\u0015F+4!";
      int var4 = "\u0016F:9gf[\u000e\u0016G*.gqULN)6=dH\u0011\u0012G*y=mO\u001b\u0001=8'b\u0014\u0016@6\u0007\u0011N6#(h[\f\u0012]:#=|\u0014\u0015F+4!".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 25;
         ++var8;
         String var10001 = var2.substring(var8, var8 + var1);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label50;
                  }

                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               }

               while(true) {
                  int var45 = var36[var10006];
                  switch (var6 % 7) {
                     case 0:
                        var45 = 123;
                        break;
                     case 1:
                        var45 = 54;
                        break;
                     case 2:
                        var45 = 70;
                        break;
                     case 3:
                        var45 = 78;
                        break;
                     case 4:
                        var45 = 80;
                        break;
                     case 5:
                        var45 = 28;
                        break;
                     default:
                        var45 = 35;
                  }

                  var36[var10006] = (char)(var45 ^ var10004 ^ var45);
                  ++var6;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var10004 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var10004 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var35 = new String(var20);
            switch (var10002) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label55;
                  }

                  var2 = ">k\u0006U\u0011Ac7-\u001d\u001c\u0010Ps -\u0007\u0014\r&l\u0012U\tFx)-\u0007\u0013\u0004G";
                  var4 = ">k\u0006U\u0011Ac7-\u001d\u001c\u0010Ps -\u0007\u0014\r&l\u0012U\tFx)-\u0007\u0013\u0004G".length();
                  var1 = 18;
                  var8 = -1;
            }

            var10000 = 53;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
