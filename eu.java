public final class eu {
   private static final String[] c;
   private static final eu i;
   private boolean O;
   private boolean B;
   private int E;
   private int v;
   private int j;
   private int u;
   private int V;
   private int d;

   private eu() {
   }

   public static eu v() {
      return i;
   }

   public final boolean Y(String var1) {
      boolean var10001;
      label25: {
         boolean var2 = _j.R();
         if ((var1 = var1) != null) {
            int var3 = 0;

            while(var3 < c.length) {
               var10001 = c[var3].equalsIgnoreCase(var1);
               if (var2) {
                  break label25;
               }

               if (var10001) {
                  var10001 = true;
                  break label25;
               }

               ++var3;
               if (var2) {
                  break;
               }
            }
         }

         var10001 = false;
      }

      this.O = var10001;
      return this.O;
   }

   public final boolean K() {
      return this.O;
   }

   public final boolean Y() {
      this.B = !this.B;
      return this.B;
   }

   public final void w(int var1, int var2, int var3, int var4) {
      this.E = var1;
      this.v = var2;
      this.j = var3;
      this.u = var4;
   }

   public final int X() {
      return this.E;
   }

   public final int u() {
      return this.v;
   }

   public final int n() {
      return this.j;
   }

   public final int j() {
      return this.u;
   }

   public final void F(int var1) {
      this.V = var1;
   }

   public final int D() {
      return this.V;
   }

   public final void s(int var1) {
      this.d = var1;
   }

   public final int A() {
      return this.d;
   }

   static {
      String[] var0 = new String[3];
      int var4 = 0;
      String var3 = "\u0006;(\rM=H\u000f\n\u00021)\u0002C%\nD`t\b582,I\u0002[\u0006";
      int var5 = "\u0006;(\rM=H\u000f\n\u00021)\u0002C%\nD`t\b582,I\u0002[\u0006".length();
      char var2 = '\b';
      int var1 = -1;

      while(true) {
         char[] var10002;
         label42: {
            ++var1;
            char[] var10003 = var3.substring(var1, var1 + var2).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 106;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 106;
               var10006 = var6;
            } else {
               var13 = 106;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label42;
               }

               var10005 = var10003;
               var10004 = 106;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 28;
                     break;
                  case 1:
                     var28 = 58;
                     break;
                  case 2:
                     var28 = 45;
                     break;
                  case 3:
                     var28 = 4;
                     break;
                  case 4:
                     var28 = 70;
                     break;
                  case 5:
                     var28 = 37;
                     break;
                  default:
                     var28 = 80;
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
         var0[var4++] = var19;
         if ((var1 += var2) >= var5) {
            c = new String[]{var0[2], var0[0], var0[1]};
            i = new eu();
            return;
         }

         var2 = var3.charAt(var1);
      }
   }
}
