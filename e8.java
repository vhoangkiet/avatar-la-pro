import java.util.Vector;

final class e8 implements hm {
   private final String Z;
   private static final String[] a;

   e8(d9 var1, String var2) {
      this.Z = var2;
   }

   public final void l() {
      Vector var1;
      Vector var10000 = var1 = new Vector();
      li var10001 = new li;
      String var10003;
      if (!ss.W) {
         String[] var2 = a;
         var10003 = var2[2];
      } else {
         String[] var3 = a;
         var10003 = var3[0];
      }

      var10001.<init>(var10003, new qg(this));
      var10000.addElement(var10001);
      String[] var4 = a;
      if (this.Z.equals(var4[3])) {
         var1.addElement(new li(var4[1], new tu(this)));
      }

      __.G().b(var1, 0);
   }

   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "\u0014ẁ9t=\u0013ợ0\u000e>ẅs\u0017Ǿả@*\u0010\r[,t'Ở:`MỮt%\u0092n3ỿ";
      int var4 = "\u0014ẁ9t=\u0013ợ0\u000e>ẅs\u0017Ǿả@*\u0010\r[,t'Ở:`MỮt%\u0092n3ỿ".length();
      char var1 = 17;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 85;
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
                        var45 = 21;
                        break;
                     case 1:
                        var45 = 123;
                        break;
                     case 2:
                        var45 = 24;
                        break;
                     case 3:
                        var45 = 1;
                        break;
                     case 4:
                        var45 = 6;
                        break;
                     case 5:
                        var45 = 46;
                        break;
                     default:
                        var45 = 27;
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

                  var2 = "CỂx5|RẢqO\u007fỄ2VƿỢ\u0001k\u0005W\u0086,Fể";
                  var4 = "CỂx5|RẢqO\u007fỄ2VƿỢ\u0001k\u0005W\u0086,Fể".length();
                  var1 = 17;
                  var8 = -1;
            }

            var10000 = 20;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
