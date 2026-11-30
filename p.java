final class p implements hm {
   private final q5[] A;
   private static final String[] a;

   p(q5[] var1) {
      this.A = var1;
   }

   public final void l() {
      if (this.A[0].L().equals("")) {
         String[] var2 = a;
         vo.I(var2[1]);
      } else if (!this.A[1].L().equals("") && !this.A[2].L().equals("")) {
         if (!this.A[1].L().equals(this.A[2].L())) {
            vo.I(a[0]);
         } else {
            vo.E = null;
            sa.r().M(this.A[0].L().toLowerCase(), this.A[1].L().toLowerCase(), this.A[3].L());
         }
      } else {
         String[] var1 = a;
         vo.I(var1[2]);
      }
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "\u0016\t\r`nỸ{~\u0003\fứvud6\u009c\n'#2fẏ\u0006\u0003`m=n+\u0011\u001cỉ\n``=ƿ?H\n(Ắ%/*\u0082\n\u0016\u001cỉ\n``=ƿ?H\n(Ắ%/3ễ\u0010`h=Ầ+";
      int var4 = "\u0016\t\r`nỸ{~\u0003\fứvud6\u009c\n'#2fẏ\u0006\u0003`m=n+\u0011\u001cỉ\n``=ƿ?H\n(Ắ%/*\u0082\n\u0016\u001cỉ\n``=ƿ?H\n(Ắ%/3ễ\u0010`h=Ầ+".length();
      char var1 = 29;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 118;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 118;
               var10006 = var6;
            } else {
               var13 = 118;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 118;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 40;
                     break;
                  case 1:
                     var28 = 30;
                     break;
                  case 2:
                     var28 = 18;
                     break;
                  case 3:
                     var28 = 54;
                     break;
                  case 4:
                     var28 = 117;
                     break;
                  case 5:
                     var28 = 35;
                     break;
                  default:
                     var28 = 121;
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
