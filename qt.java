final class qt implements hm {
   private final _b G;
   private static final String[] a;

   qt(qp var1, _b var2) {
      this.G = var2;
   }

   public final void l() {
      String[] var4 = a;
      ed.y = this.G.c(var4[0], true);
      ed.J = this.G.c(var4[5], true);
      ed.n = this.G.c(var4[9], true);
      ed.P = this.G.c(var4[6], true);
      ed.b = this.G.c(var4[4], true);
      ed.X = this.G.c(var4[3], true);
      int var1;
      ed.K = (var1 = this.G.p(var4[8], 0)) == 1;
      ed.C = var1 == 2;
      var4 = a;
      r.j = (short)this.G.p(var4[1], r.j);
      e_.w = var1 == 1;
      ed.D();
      _b var10000 = this.G;
      String var10001;
      if (ed.y) {
         var4 = a;
         var10001 = var4[2];
      } else {
         var10001 = a[7];
      }

      String var3 = var10001;
      var10000.c = var3;
      if (var1 == 1 || var1 == 2) {
         var10000 = this.G;
         cy var2 = new cy(this, var1);
         var10000.u = var2;
      }

   }

   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "1a&\n\u00053e8\u0006K\u000eŇãt\u000bƂRW4à=GģẐ\u0003\u0007>d8\u0002vN\u001a\u00063r5\u0000]I\u0004;o\"\u0002\u00032g3H\u0015ạ:G\\Í\u0019wbỹ\u0013\u0012F\u0002#ot\u0001SU\u001awđẗGģẄ\u001awbỷ\b\u0012D\u0084wt<Ấ\u0012Tẚwdằ\tU\u0007Ŧǧợ7GQÆ\u0014wc<ẎQ\u0007\u0019Ŕn3GYO\u00964!";
      int var4 = "1a&\n\u00053e8\u0006K\u000eŇãt\u000bƂRW4à=GģẐ\u0003\u0007>d8\u0002vN\u001a\u00063r5\u0000]I\u0004;o\"\u0002\u00032g3H\u0015ạ:G\\Í\u0019wbỹ\u0013\u0012F\u0002#ot\u0001SU\u001awđẗGģẄ\u001awbỷ\b\u0012D\u0084wt<Ấ\u0012Tẚwdằ\tU\u0007Ŧǧợ7GQÆ\u0014wc<ẎQ\u0007\u0019Ŕn3GYO\u00964!".length();
      char var1 = 4;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 20;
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
                        var45 = 67;
                        break;
                     case 1:
                        var45 = 20;
                        break;
                     case 2:
                        var45 = 64;
                        break;
                     case 3:
                        var45 = 115;
                        break;
                     case 4:
                        var45 = 38;
                        break;
                     case 5:
                        var45 = 51;
                        break;
                     default:
                        var45 = 99;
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

                  var2 = "o:eW\u0006p0q]\u0015\u0006";
                  var4 = "o:eW\u0006p0q]\u0015\u0006".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 65;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
