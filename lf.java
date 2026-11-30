import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

final class lf extends li {
   private final m6 V;
   private final mi Q;
   private final mh Z;
   private static final String[] a;

   lf(m6 var1, mi var2, mh var3) {
      super((String)null, (hm)null);
      this.V = var1;
      this.Q = var2;
      this.Z = var3;
   }

   public final void O(Graphics var1, int var2, int var3) {
      this.V.B(var1, _z.q / 2, 37 * _9.j, true);
      if (this.Q != null) {
         this.Q.N(var1, _z.q / 2 + 15 * _9.j, 37 * _9.j, this.V.R);
      }

      label50: {
         int var8 = 40 * _9.j;
         var3 = 15 * _9.j;
         vo.GO.R(var1, cx.BU + this.V.S, 0, var8, 0);
         mr var10000 = vo.GO;
         StringBuffer var10002 = new StringBuffer();
         String[] var7 = a;
         var10000.R(var1, var10002.append(var7[2]).append(this.V.Y).toString(), 0, var2 = var8 + var3, 0);
         mr var4;
         StringBuffer var5;
         String var16;
         if (this.V.Y == GameMidlet.a.Y) {
            if (GameMidlet.a.z <= 0 && GameMidlet.a.O <= 0) {
               break label50;
            }

            var4 = vo.GO;
            StringBuffer var15 = (new StringBuffer(String.valueOf(cx.Jf[0]))).append(GameMidlet.a.z);
            var7 = a;
            var5 = var15.append(var7[1]).append(GameMidlet.a.O);
            var16 = "%";
         } else {
            if (this.V.kW <= 0 && this.V.Q <= 0) {
               break label50;
            }

            var4 = vo.GO;
            StringBuffer var17 = (new StringBuffer(String.valueOf(cx.Jf[0]))).append(this.V.kW);
            var7 = a;
            var5 = var17.append(var7[0]);
            var16 = this.V.Q > 0 ? this.V.Q + "%" : "";
         }

         String var6 = var16;
         var4.R(var1, var5.append(var6).toString(), 0, var2 += var3, 0);
      }

      if (this.V.k3 > 0 || this.V.o > 0) {
         vo.GO.R(var1, cx.Jf[1] + this.V.k3 + a[0] + (this.V.o > 0 ? this.V.o + "%" : ""), 0, var2 += var3, 0);
      }

      int var11 = 0;
      if (this.Z.N > 125 * _9.j) {
         this.Z.R(100 * _9.j);
         if (this.Z.t >= 0) {
            var11 = this.Z.t;
         }
      }

      int var12;
      vo.GO.R(var1, this.Z.i, 0 - var11, var12 = var2 + var3, 0);
      if (d9.x) {
         vo.GO.R(var1, cx.J2 + this.V.kQ[3] + cx.J(), 0, var12 + var3, 0);
      }

   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "5\u0010#\u00035\u0010#\u0004\\\u007f9>";
      int var4 = "5\u0010#\u00035\u0010#\u0004\\\u007f9>".length();
      char var1 = 3;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 46;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 46;
               var10006 = var6;
            } else {
               var13 = 46;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 46;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 59;
                     break;
                  case 1:
                     var28 = 21;
                     break;
                  case 2:
                     var28 = 45;
                     break;
                  case 3:
                     var28 = 48;
                     break;
                  case 4:
                     var28 = 18;
                     break;
                  case 5:
                     var28 = 48;
                     break;
                  default:
                     var28 = 46;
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
