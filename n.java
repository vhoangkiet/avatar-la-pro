import java.util.Vector;

final class n implements hm {
   private final wn q;
   private final short v;
   final int I;
   final String D;
   final int p;
   final int O;
   private final d9 k;
   private static final String[] a;

   public n(d9 var1, wn var2, short var3, int var4, String var5, int var6, int var7) {
      this.k = var1;
      this.q = var2;
      this.v = var3;
      this.p = var4;
      this.D = var5;
      this.I = var6;
      this.O = var7;
   }

   public final void l() {
      if (this.p == 100) {
         vo.U(cx.JW, new qz(this.v));
      } else if (this.p == 26) {
         vo.p();
         d9.P().N(this.v);
         _z.C().h();
      } else {
         wn var1 = this.q;
         if (this.q.n == -1) {
            var1 = k9.J(this.v);
         }

         if (this.I != -1 && this.p != 17 && this.p != 18) {
            String[] var2 = a;
            m6 var3;
            if (this.D.startsWith(var2[2]) && (var3 = m9.E(this.I)) != null && var3.S.equalsIgnoreCase(var2[4])) {
               Vector var4;
               (var4 = new Vector()).addElement(new li(var2[3], new t9(this)));
               var4.addElement(new li(var2[1], new we(this.I, this.p, this.O)));
               var4.addElement(new li(var2[0], new t3()));
               __.G().b(var4, 2);
            } else {
               vo.U(this.D, new ss(this.D, this.I, this.p, this.O));
            }
         } else {
            d9.D(var1);
         }
      }
   }

   static {
      String[] var5 = new String[5];
      int var3 = 0;
      String var2 = "NµZ!ħỶ -4FuY\fC·]f\u00165ấ-ńỪoQ\u0011OỴ]!U²t` Ợo\u0016&<ä%\u0013";
      int var4 = "NµZ!ħỶ -4FuY\fC·]f\u00165ấ-ńỪoQ\u0011OỴ]!U²t` Ợo\u0016&<ä%\u0013".length();
      char var1 = '\f';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 94;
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
                        var45 = 83;
                        break;
                     case 1:
                        var45 = 11;
                        break;
                     case 2:
                        var45 = 109;
                        break;
                     case 3:
                        var45 = 95;
                        break;
                     case 4:
                        var45 = 104;
                        break;
                     case 5:
                        var45 = 31;
                        break;
                     default:
                        var45 = 10;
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

                  var2 = "\u007f\u0001ẪM*LHR\u0088f\u001d~\u0015\u009cX\fE\u0001`\u0013a\u0014\u0005\u001f\u0001`\\d";
                  var4 = "\u007f\u0001ẪM*LHR\u0088f\u001d~\u0015\u009cX\fE\u0001`\u0013a\u0014\u0005\u001f\u0001`\\d".length();
                  var1 = 15;
                  var8 = -1;
            }

            var10000 = 98;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
