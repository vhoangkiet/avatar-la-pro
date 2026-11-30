public final class ss implements hm {
   private final int S;
   private final int C;
   private final int G;
   public static boolean W;
   private static final String[] a;

   public ss(String var1, int var2, int var3, int var4) {
      this.S = var2;
      this.C = var3;
      this.G = var4;
   }

   public final void l() {
      m6 var1;
      if ((var1 = m9.E(this.S)) != null) {
         String[] var2 = a;
         if (var1.S.equalsIgnoreCase(var2[1]) && this.C == 0) {
            if (this.G == 11) {
               (new kr(this.S)).S();
               return;
            }

            if (this.G == 12) {
               kr var3;
               (var3 = new kr(this.S)).S();
               var3.S();
               var3.S();
               sr.S().n(var3.R, 0, 5);
               return;
            }

            if (this.G == 7 || this.G == 8) {
               (new Thread(new t4(this.G, this.S))).start();
               return;
            }
         }
      }

      if (W) {
         vo.J.c(a[0], new s5(this), 1);
         vo.J.v.F(true);
         vo.J.v.M(String.valueOf("1"));
      } else {
         (new StringBuffer()).append(this.S).append("-").append(this.C).append("-").append(this.G).toString();
         sr.S().n(this.S, this.C, this.G);
      }
   }

   static int z(ss var0) {
      return var0.S;
   }

   static int Y(ss var0) {
      return var0.C;
   }

   static int e(ss var0) {
      return var0.G;
   }

   static {
      String[] var5 = new String[2];
      int var3 = 0;
      String var2 = "0ẖ\u000bjƾử+\u0004}\u000b\f\u0017/D(eg(M/Dg`";
      int var4 = "0ẖ\u000bjƾử+\u0004}\u000b\f\u0017/D(eg(M/Dg`".length();
      char var1 = '\n';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 79;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 79;
               var10006 = var6;
            } else {
               var13 = 79;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 79;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 44;
                     break;
                  case 1:
                     var28 = 8;
                     break;
                  case 2:
                     var28 = 100;
                     break;
                  case 3:
                     var28 = 73;
                     break;
                  case 4:
                     var28 = 65;
                     break;
                  case 5:
                     var28 = 65;
                     break;
                  default:
                     var28 = 10;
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
            W = false;
            return;
         }

         var1 = var2.charAt(var0);
      }
   }
}
