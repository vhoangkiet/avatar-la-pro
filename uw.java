import javax.microedition.lcdui.Graphics;

final class uw extends li {
   private final m6 b;
   private final byte t;
   private final byte N;
   private final int u;
   private final short F;
   private static final String[] a;

   uw(m6 var1, byte var2, byte var3, int var4, short var5) {
      super((String)null, 0);
      this.b = var1;
      this.t = var2;
      this.N = var3;
      this.u = var4;
      this.F = var5;
   }

   public final void O(Graphics var1, int var2, int var3) {
      vo.U(var1);
      var2 = w1.o + (_9.M << 1) + 10 * _9.j + 30 * (_9.j - 1) + _z.aH;
      var3 = _9.U;
      this.b.B(var1, vo.N / 2, var2, false);
      vo.S.R(var1, cx.BU + this.b.S, vo.N / 2, var2 + var3, 2);
      mr var10000 = vo.S;
      StringBuffer var10002 = (new StringBuffer()).append(cx.Jf[3]).append(this.t);
      String[] var4 = a;
      var10000.R(var1, var10002.append(var4[2]).append(this.N).append(var4[0]).toString(), vo.N / 2, var2 + (var3 << 1), 2);
      vo.S.R(var1, cx.dT + this.u, vo.N / 2, var2 + var3 * 3, 2);
      vo.S.R(var1, cx.N + var4[1], vo.N / 2, var2 + (var3 << 2), 2);
      if (this.F != -1) {
         ((w0)k9.J(this.F)).K(var1, vo.N / 2, var2 + var3 * 6, 3);
      }

   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "\"-\u0002=$\u0002',";
      int var4 = "\"-\u0002=$\u0002',".length();
      char var1 = 2;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 22;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 22;
               var10006 = var6;
            } else {
               var13 = 22;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 22;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 17;
                     break;
                  case 1:
                     var28 = 18;
                     break;
                  case 2:
                     var28 = 91;
                     break;
                  case 3:
                     var28 = 104;
                     break;
                  case 4:
                     var28 = 3;
                     break;
                  case 5:
                     var28 = 67;
                     break;
                  default:
                     var28 = 77;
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
