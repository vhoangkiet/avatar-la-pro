final class cm implements hm {
   final int X;
   private static final String[] a;

   cm(_6 var1, int var2) {
      this.X = var2;
   }

   public final void l() {
      boolean var1 = _j.R();

      try {
         int var2;
         int var10000 = var2 = Integer.parseInt(vo.J.v.L());

         try {
            if (var10000 <= 0) {
               vo.I(a[1]);
               if (!var1) {
                  return;
               }
            }
         } catch (Exception var4) {
            throw a(var4);
         }

         String[] var3 = a;
         vo.J.c(var3[0], new j(this, var2), 1);
         vo.J.v.F(true);
         vo.J.v.M(String.valueOf(_6._h.size()));
      } catch (Exception var5) {
         vo.I(a[2]);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "ŎỚ=LåH\u001c\u001cỄ=La\u001aỡ7E=\u0004Ẽ\u0002boE ẽ1\u001eẙ0E;Ǎ\u007fRr\u0018\u001cỄ=La\u001aỡ7E=\u0004Ẽ\u0002b(\u0085<L|ẫ6~\u0016Ẃ";
      int var4 = "ŎỚ=LåH\u001c\u001cỄ=La\u001aỡ7E=\u0004Ẽ\u0002boE ẽ1\u001eẙ0E;Ǎ\u007fRr\u0018\u001cỄ=La\u001aỡ7E=\u0004Ẽ\u0002b(\u0085<L|ẫ6~\u0016Ẃ".length();
      char var1 = 6;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 117;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 117;
               var10006 = var6;
            } else {
               var13 = 117;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 117;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 43;
                     break;
                  case 1:
                     var28 = 16;
                     break;
                  case 2:
                     var28 = 38;
                     break;
                  case 3:
                     var28 = 25;
                     break;
                  case 4:
                     var28 = 100;
                     break;
                  case 5:
                     var28 = 7;
                     break;
                  default:
                     var28 = 55;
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
