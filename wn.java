import javax.microedition.lcdui.Graphics;

public abstract class wn {
   public short Y;
   public short n;
   public short S;
   public final int[] P = new int[2];
   public byte A;
   public byte H;
   public String m;
   private static final String[] a;

   public String toString() {
      StringBuffer var2;
      label36: {
         String[] var4 = a;
         (var2 = new StringBuffer(var4[2])).append(var4[7]).append(this.Y);
         var2.append(var4[5]).append(this.n);
         boolean var10000 = _j.c();
         var2.append(var4[9]).append(this.S);
         var2.append(var4[3]);
         boolean var1 = var10000;
         if (this.P == null) {
            var2.append(var4[1]);
            if (var1) {
               break label36;
            }
         }

         var2.append('[');
         int var3 = 0;

         while(var3 < this.P.length) {
            if (!var1) {
               break label36;
            }

            String var10001;
            if (var3 == 0) {
               var10001 = "";
            } else {
               var4 = a;
               var10001 = var4[6];
            }

            var2.append(var10001).append(this.P[var3]);
            ++var3;
            if (!var1) {
               break;
            }
         }

         var2.append(']');
      }

      String[] var6 = a;
      var2.append(var6[8]).append(this.A);
      var2.append(var6[0]).append(this.H);
      var2.append(var6[4]).append(this.m).append('\'');
      var2.append('}');
      return var2.toString();
   }

   public final void K(Graphics var1, int var2, int var3, int var4) {
      if (this.n != -1) {
         if (this.n >= 2000) {
            qs var5;
            if ((var5 = k9.m(this.S)).T != -1 || this.n == -1) {
               var1.drawRegion(var5.g, 0, 0, var5.p, var5.s, 0, var2, var3, var4);
            }

            return;
         }

         k9.E[this.S].M(var1, var2, var3, var4);
      }

   }

   public void A(Graphics var1, int var2, int var3, int var4) {
      this.K(var1, var2, var3, var4);
   }

   public void s(Graphics var1, int var2, int var3, int var4, int var5) {
   }

   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "\u001dUOr:B'\u0004_\u0000P{\u0005e\u001cPr-\b\u001dULe?M\u007f\f\b\u001dURv;K'\u0016\t\u001dUuS\u0006OhEH\u0002\u001dU\u0007W\u001aP{9Y'";
      int var4 = "\u001dUOr:B'\u0004_\u0000P{\u0005e\u001cPr-\b\u001dULe?M\u007f\f\b\u001dURv;K'\u0016\t\u001dUuS\u0006OhEH\u0002\u001dU\u0007W\u001aP{9Y'".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 8;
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
                        var45 = 57;
                        break;
                     case 1:
                        var45 = 125;
                        break;
                     case 2:
                        var45 = 52;
                        break;
                     case 3:
                        var45 = 31;
                        break;
                     case 4:
                        var45 = 94;
                        break;
                     case 5:
                        var45 = 38;
                        break;
                     default:
                        var45 = 18;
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

                  var2 = "%m~`\u001crG{p\t%mmK'uMgp";
                  var4 = "%m~`\u001crG{p\t%mmK'uMgp".length();
                  var1 = '\t';
                  var8 = -1;
            }

            var10000 = 48;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
