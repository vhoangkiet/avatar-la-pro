public class ko {
   public byte[] J;
   public int m;
   public boolean z;
   public kz H;
   private boolean S;
   private boolean t;
   private static final String[] a;

   public void V(boolean var1, vw var2) {
      this.z = var1;
      this.J();
      this.H.B(var1, var2);
   }

   public final int L() {
      return this.H.v();
   }

   public int j(int var1) {
      boolean var2 = _j.R();
      var1 += this.m;
      int var3;
      if (this.t) {
         var3 = var1 % this.J.length - (this.H.v() + 2);
         if (!var2) {
            return var1 - var3;
         }
      }

      var3 = var1 % this.J.length;
      return var1 - var3;
   }

   public int K(int var1) {
      return var1 + this.m;
   }

   public int E(byte[] param1, int param2, int param3, byte[] param4, int param5) {
      // $FF: Couldn't be decompiled
   }

   public int P(byte[] param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public final void J() {
      int var1 = 0;

      try {
         while(var1 < this.J.length) {
            this.J[var1] = 0;
            ++var1;
         }
      } catch (IllegalArgumentException var2) {
         throw a(var2);
      }

      this.m = 0;
      this.H.W();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "XL\u000bZ#~7UL\u0019L3x7CV\u0010\n%bxEM\u001bSX\u000bKvdxC\u0019\u001dF9i|\u0017J\u0016P3*v[P\u0018D3n";
      int var4 = "XL\u000bZ#~7UL\u0019L3x7CV\u0010\n%bxEM\u001bSX\u000bKvdxC\u0019\u001dF9i|\u0017J\u0016P3*v[P\u0018D3n".length();
      char var1 = 23;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 112;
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
                        var45 = 71;
                        break;
                     case 1:
                        var45 = 73;
                        break;
                     case 2:
                        var45 = 15;
                        break;
                     case 3:
                        var45 = 90;
                        break;
                     case 4:
                        var45 = 38;
                        break;
                     case 5:
                        var45 = 122;
                        break;
                     default:
                        var45 = 103;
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

                  var2 = "XL\u000bZ#~7UL\u0019L3x7CV\u0010\n%bxEM_L9x7SV9C8k{\u001f\u0010#tX\u0011\r\"*\u007fVO\u001a\n7*yR^\u001e^?|r\u0017P\u0011Z#~7[\\\u0011M\"b6";
                  var4 = "XL\u000bZ#~7UL\u0019L3x7CV\u0010\n%bxEM_L9x7SV9C8k{\u001f\u0010#tX\u0011\r\"*\u007fVO\u001a\n7*yR^\u001e^?|r\u0017P\u0011Z#~7[\\\u0011M\"b6".length();
                  var1 = '%';
                  var8 = -1;
            }

            var10000 = 112;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
