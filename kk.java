public final class kk extends ko {
   private m1 T;
   private static final String[] b;

   private kk(kz var1, m1 var2) {
      super.H = var1;
      this.T = var2;
      super.J = new byte[var1.v()];
      super.m = 0;
   }

   public kk(kz var1) {
      this(var1, new m1());
   }

   public final void V(boolean var1, vw var2) {
      super.z = var1;
      this.J();
      if (var2 instanceof dv) {
         var2 = var2;
         super.H.B(var1, (vw)null);
      } else {
         super.H.B(var1, var2);
      }
   }

   public final int K(int param1) {
      // $FF: Couldn't be decompiled
   }

   public final int j(int var1) {
      int var2;
      int var4;
      int var10000 = var2 = (var4 = var1 + super.m) % super.J.length;

      try {
         if (var10000 == 0) {
            return var4 - super.J.length;
         }
      } catch (IllegalArgumentException var3) {
         throw b(var3);
      }

      return var4 - var2;
   }

   public final int E(byte[] param1, int param2, int param3, byte[] param4, int param5) {
      // $FF: Couldn't be decompiled
   }

   public final int P(byte[] param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private static IllegalArgumentException b(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "#]+fS\u0013` _32\u001a\u001fo Q(~\u0016\u0005ioU62\u0017\u0014o=E(f\u001a\u001eb#\f]65\u0007Qd.J=2\u0012Qb*[9f\u001a\u0007ioU6b\u0006\u0005,#Y6u\u0007\u0019-";
      int var4 = "#]+fS\u0013` _32\u001a\u001fo Q(~\u0016\u0005ioU62\u0017\u0014o=E(f\u001a\u001eb#\f]65\u0007Qd.J=2\u0012Qb*[9f\u001a\u0007ioU6b\u0006\u0005,#Y6u\u0007\u0019-".length();
      char var1 = '#';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 14;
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
                        var45 = 65;
                        break;
                     case 1:
                        var45 = 50;
                        break;
                     case 2:
                        var45 = 86;
                        break;
                     case 3:
                        var45 = 28;
                        break;
                     case 4:
                        var45 = 125;
                        break;
                     case 5:
                        var45 = 127;
                        break;
                     default:
                        var45 = 2;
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
                     b = var5;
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

                  var2 = "0Y<r\u0016\u0015<=Y.d\u0006\u0013<+C'\"\u0010\ts-X\u00170Y<r\u0016\u0015<=Y.d\u0006\u0013<+C'\"\u0010\ts-X";
                  var4 = "0Y<r\u0016\u0015<=Y.d\u0006\u0013<+C'\"\u0010\ts-X\u00170Y<r\u0016\u0015<=Y.d\u0006\u0013<+C'\"\u0010\ts-X".length();
                  var1 = 23;
                  var8 = -1;
            }

            var10000 = 30;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
