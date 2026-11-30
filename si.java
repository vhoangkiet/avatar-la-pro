public final class si implements hm {
   private final _b I;
   private static final String[] a;

   public si(_b var1) {
      this.I = var1;
   }

   public final void l() {
      String[] var1 = a;
      o.E = this.I.c(var1[5], false);
      o.k = this.I.c(var1[7], false);
      o.M = this.I.c(var1[4], false);
      o.j = this.I.c(var1[6], false);
      o.G = this.I.c(var1[2], false);
      o.g = this.I.p(var1[0]);
      o.Q = this.I.p(var1[8]);
      o.P = this.I.p(var1[3]);
      o.b = this.I.p(var1[1]);
      o.F = this.I.p(var1[9], 32000);
      o.R();
   }

   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "^W\u0011FhpB]O\bMT\u001fCPUXZ\t]O\u001fKwLBB^\bHR\u0003@PUXZ\u0007LN\tnuOC\u0005^W\u0011Fh\u0004MT\u001fC\nLN\tirUFOW\u0003";
      int var4 = "^W\u0011FhpB]O\bMT\u001fCPUXZ\t]O\u001fKwLBB^\bHR\u0003@PUXZ\u0007LN\tnuOC\u0005^W\u0011Fh\u0004MT\u001fC\nLN\tirUFOW\u0003".length();
      char var1 = '\t';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 74;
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
                        var45 = 100;
                        break;
                     case 1:
                        var45 = 113;
                        break;
                     case 2:
                        var45 = 58;
                        break;
                     case 3:
                        var45 = 98;
                        break;
                     case 4:
                        var45 = 86;
                        break;
                     case 5:
                        var45 = 118;
                        break;
                     default:
                        var45 = 97;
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

                  var2 = ";!m1\t$\u00133<p\t.'v9\u001b 06+";
                  var4 = ";!m1\t$\u00133<p\t.'v9\u001b 06+".length();
                  var1 = '\n';
                  var8 = -1;
            }

            var10000 = 62;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
