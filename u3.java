import javax.microedition.lcdui.Image;

public class u3 implements hm {
   private final _o P;
   private static final String[] a;
   private static final long b;

   u3(_o var1) {
      this.P = var1;
   }

   public final void l() {
      _o.C(this.P);
      _o var1 = this.P;
      _o.O(this.P, -1);
      _o.q(var1, -1);
      vo.p();
   }

   public u3() {
   }

   public static boolean m(Image param0, hm param1) {
      // $FF: Couldn't be decompiled
   }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "ID\r\u0001My O\u0014.4]gzi\u0010&-fJEb[\"\u001fTWJQs)\u001etQ\u0011Vv\u0007\f\u000fLU\u0014\u001e\u0005/\fQQ\u0018\u001b\u0011nFP\t@D#\u000fOt@L@\u0004JT\f\u0002\u0015TS\u000f\u0018VdFV`\u000e\n|lJAO\u0014:FpF\u000bG@\u0010\u001a\\hBpD\u0018\u001a\u0015IH\u0003\u001cPeGMU\t\u0001Q.SH@\u0014\bPrN\u0015IH\u0003\u001cPeGMU\t\u0001Q.SH@\u0014\bPrN";
      int var6 = "ID\r\u0001My O\u0014.4]gzi\u0010&-fJEb[\"\u001fTWJQs)\u001etQ\u0011Vv\u0007\f\u000fLU\u0014\u001e\u0005/\fQQ\u0018\u001b\u0011nFP\t@D#\u000fOt@L@\u0004JT\f\u0002\u0015TS\u000f\u0018VdFV`\u000e\n|lJAO\u0014:FpF\u000bG@\u0010\u001a\\hBpD\u0018\u001a\u0015IH\u0003\u001cPeGMU\t\u0001Q.SH@\u0014\bPrN\u0015IH\u0003\u001cPeGMU\t\u0001Q.SH@\u0014\bPrN".length();
      char var3 = 6;
      int var10 = -1;

      label55:
      while(true) {
         byte var10000 = 1;
         ++var10;
         String var10001 = var4.substring(var10, var10 + var3);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var28 = var10001.toCharArray();
               int var10004 = var28.length;
               int var8 = 0;
               byte var31 = var10000;
               var23 = var28;
               int var16 = var10004;
               char[] var40;
               int var10006;
               if (var10004 <= 1) {
                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               } else {
                  var31 = var10000;
                  var16 = var10004;
                  if (var10004 <= var8) {
                     break label50;
                  }

                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               }

               while(true) {
                  int var49 = var40[var10006];
                  switch (var8 % 7) {
                     case 0:
                        var49 = 37;
                        break;
                     case 1:
                        var49 = 32;
                        break;
                     case 2:
                        var49 = 97;
                        break;
                     case 3:
                        var49 = 111;
                        break;
                     case 4:
                        var49 = 62;
                        break;
                     case 5:
                        var49 = 1;
                        break;
                     default:
                        var49 = 34;
                  }

                  var40[var10006] = (char)(var49 ^ var10004 ^ var49);
                  ++var8;
                  if (var31 == 0) {
                     var10006 = var31;
                     var40 = var23;
                     var10004 = var31;
                  } else {
                     if (var16 <= var8) {
                        break;
                     }

                     var40 = var23;
                     var10004 = var31;
                     var10006 = var8;
                  }
               }
            }

            String var39 = new String(var23);
            switch (var10002) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     long var0 = 2326726933580378027L;
                     long var26 = 2326726933580377003L ^ var0;
                     boolean var18 = true;
                     b = var26;
                     return;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label55;
                  }

                  var4 = "tw 9TDkd\bqh$?|Jtl";
                  var6 = "tw 9TDkd\bqh$?|Jtl".length();
                  var3 = '\b';
                  var10 = -1;
            }

            var10000 = 36;
            ++var10;
            var10001 = var4.substring(var10, var10 + var3);
            var10002 = 0;
         }
      }
   }
}
