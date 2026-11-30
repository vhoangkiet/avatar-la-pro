import java.util.Vector;

public final class uu {
   private static final Vector Q;
   private static final String[] a;

   private uu() {
   }

   public static int J() {
      return Q.size();
   }

   public static ki m(int var0) {
      return (ki)Q.elementAt(var0);
   }

   public static ki D(String var0) {
      if (var0 == null) {
         return null;
      } else {
         for(int var1 = 0; var1 < Q.size(); ++var1) {
            ki var2;
            if ((var2 = (ki)Q.elementAt(var1)).C(var0)) {
               return var2;
            }
         }

         return null;
      }
   }

   public static void q(ki var0) {
      Q.addElement(var0);
      t();
   }

   public static void s(ki var0) {
      Q.removeElement(var0);
      t();
   }

   public static void D() {
      b();
   }

   public static void t() {
      qk var0 = new qk();

      try {
         for(int var1 = 0; var1 < Q.size(); ++var1) {
            ki var2 = (ki)Q.elementAt(var1);
            t6 var3;
            t6 var10001 = var3 = new t6();
            String[] var4 = a;
            var10001.g(var4[2], var2.b);
            var3.g(var4[4], var2.j);
            var3.t(var4[5], var2.r);
            var0.c(var3);
         }
      } catch (kd var5) {
         var5.printStackTrace();
         return;
      }

      tn.b(a[3], var0.toString());
   }

   private static void b() {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "Q\u001dd\\\u000eBH\bQ\u0015d\\:RNY\u0004H\u0007rZ\u0007Q\u001dd\\\u000eBH\u0004M\u0015d[\bQ\u0015d\\:RNY";
      int var4 = "Q\u001dd\\\u000eBH\bQ\u0015d\\:RNY\u0004H\u0007rZ\u0007Q\u001dd\\\u000eBH\u0004M\u0015d[\bQ\u0015d\\:RNY".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 114;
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
                        var45 = 79;
                        break;
                     case 1:
                        var45 = 6;
                        break;
                     case 2:
                        var45 = 101;
                        break;
                     case 3:
                        var45 = 90;
                        break;
                     case 4:
                        var45 = 29;
                        break;
                     case 5:
                        var45 = 83;
                        break;
                     default:
                        var45 = 89;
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
                     Q = new Vector();
                     b();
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

                  var2 = "_\u0010eM\u0004Z\u0002sL";
                  var4 = "_\u0010eM\u0004Z\u0002sL".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 101;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static kd a(kd var0) {
      return var0;
   }
}
