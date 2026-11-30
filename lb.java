public final class lb {
   private int K = 0;
   private final String E;
   private static final String[] a;

   public lb(String var1) {
      this.E = var1;
   }

   public final void L() {
      if (this.K > 0) {
         --this.K;
      }

   }

   public final char d() {
      if (this.K < this.E.length()) {
         char var1 = this.E.charAt(this.K);
         ++this.K;
         return var1;
      } else {
         return '\u0000';
      }
   }

   private String n(int var1) {
      int var2;
      int var3;
      if ((var3 = (var2 = this.K) + var1) >= this.E.length()) {
         throw this.v(a[7]);
      } else {
         this.K += var1;
         return this.E.substring(var2, var3);
      }
   }

   public final char R() {
      label50:
      while(true) {
         char var1;
         if ((var1 = this.d()) == '/') {
            switch (this.d()) {
               case '*':
                  while((var1 = this.d()) != 0) {
                     if (var1 == '*') {
                        if (this.d() == '/') {
                           continue label50;
                        }

                        this.L();
                     }
                  }

                  throw this.v(a[2]);
               case '/':
                  while((var1 = this.d()) != '\n' && var1 != '\r' && var1 != 0) {
                  }
                  break;
               default:
                  this.L();
                  return '/';
            }
         } else if (var1 == '#') {
            while((var1 = this.d()) != '\n' && var1 != '\r' && var1 != 0) {
            }
         } else if (var1 == 0 || var1 > ' ') {
            return var1;
         }
      }
   }

   public final Object Z() {
      // $FF: Couldn't be decompiled
   }

   public final kd v(String var1) {
      return new kd(var1 + this.toString());
   }

   public final String toString() {
      StringBuffer var10000 = new StringBuffer();
      String[] var1 = a;
      return var10000.append(var1[1]).append(this.K).append(var1[4]).append(this.E).toString();
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "\u0016\u0019\ft]8\u001c{\u0006\u001ekA3U\u000e{\u0011\u000b'W>\u001a)\u0011\u001csQ$[\u0011\u000e\u001e\u001ck[%\u001e?P\u001chY;\u001e5\u0004Q\fwJ\"z\u001b\nY\u0000\u000bD:\u0017\u0004{\u001f\u0019'\u0005=\u0011\u0013tQ\u00045\u0005\u0013k\u0016\b\u0005\u001dt@$\u00125\u0017_e[#\u0015?\u0003_bF$\u0014)";
      int var4 = "\u0016\u0019\ft]8\u001c{\u0006\u001ekA3U\u000e{\u0011\u000b'W>\u001a)\u0011\u001csQ$[\u0011\u000e\u001e\u001ck[%\u001e?P\u001chY;\u001e5\u0004Q\fwJ\"z\u001b\nY\u0000\u000bD:\u0017\u0004{\u001f\u0019'\u0005=\u0011\u0013tQ\u00045\u0005\u0013k\u0016\b\u0005\u001dt@$\u00125\u0017_e[#\u0015?\u0003_bF$\u0014)".length();
      char var1 = 14;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 99;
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
                        var45 = 56;
                        break;
                     case 1:
                        var45 = 19;
                        break;
                     case 2:
                        var45 = 28;
                        break;
                     case 3:
                        var45 = 100;
                        break;
                     case 4:
                        var45 = 87;
                        break;
                     case 5:
                        var45 = 53;
                        break;
                     default:
                        var45 = 24;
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

                  var2 = "cNF.\u0013BRG.\nw^y]G.\u001c:DcNZ%\u001f";
                  var4 = "cNF.\u0013BRG.\nw^y]G.\u001c:DcNZ%\u001f".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 47;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
