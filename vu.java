import java.util.Vector;
import vn.lapro.GameMidlet;

public class vu implements hm {
   final e V;
   private final int Z;
   final int W;
   final int g;
   private static final String[] a;
   private static final long b;

   vu(e var1, int var2, int var3, int var4) {
      this.V = var1;
      this.Z = var2;
      this.W = var3;
      this.g = var4;
   }

   public final void l() {
      wn var1 = k9.J(this.V.X);
      if (this.Z == GameMidlet.a.Y && (!k9.Y(var1.A) || this.W != 0)) {
         if (this.W == 1) {
            Vector var3;
            Vector var10000 = var3 = new Vector();
            String[] var2 = a;
            var10000.addElement(new li(var2[11], new vg(this)));
            var3.addElement(new li(var2[5], new cb(this)));
            var3.addElement(vo.Gp);
            vo.b(var2[7], var3);
            return;
         }

         vo.U(cx.O[this.W], new v7(this.W, this.g, this.V));
      }

   }

   private vu() {
   }

   public static t6 Q(long var0) {
      t6 var2 = new t6();

      try {
         Runtime var3 = Runtime.getRuntime();
         String[] var4 = a;
         var2.t(var4[1], var0);
         var2.g(var4[3], _t.o().HD.L().trim());
         var2.t(var4[6], var3.totalMemory() / b);
         var2.g(var4[8], _z.Q + ":" + _w.c);
         String var7 = System.getProperty(var4[9]);

         t6 var10000;
         String var10001;
         String var10002;
         label22: {
            try {
               var10000 = var2;
               var10001 = var4[4];
               if (var7 == null) {
                  var10002 = var4[2];
                  break label22;
               }
            } catch (kd var5) {
               throw a(var5);
            }

            var10002 = var7;
         }

         var10000.g(var10001, var10002);
      } catch (kd var6) {
         var6.printStackTrace();
      }

      return var2;
   }

   public static t6 d(String var0, String var1) {
      return new t6((new dh(tv.j(var0))).H(var1));
   }

   public static boolean b(t6 var0, long var1) {
      return var0.f(a[10]) == var1;
   }

   public static void k(String var0, String var1, t6 var2, q4 var3) {
      var0 = (new dh(tv.j(var0))).G(var2.toString());
      (new Thread(new ka(var0, a[0], var1, var3))).start();
   }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      String[] var7 = new String[12];
      int var5 = 0;
      String var4 = "^\u0006\u001f\u000f\u0016jkC\u0002\u0013\n\u0002+!B\u0004B\u001b\u0006\u001a\u0004X\u0007\u0007\u0013\bC\u0001\u000e\rb$)S\bF\u001e\n\u000bJ*6[\u000bx\u001aỆ\u000f\f6ẕ\u0016\u001eỌ\u0011\u0006[\u0017\u0006\u0010^<Jtồ\u0005_A0ẕXR\u0018Ẓ\f!ạX\u0015K\tẁ1dF\u001aỂ\u0012\f+¤OMa_o¶dB\u001aẨ_@Ẵ%\u0016\u0011\u0003ẲBe Ï\u001c\f_\u001de(ẑ\u001cK\u0017CỲ'\u0016\u001c\u0003\u0016ử0dZổ\u0005Q\u0015F\u0000\u0004\tE!!D3\u0005\u001bo)-S\u001c\u001f+U5!\u0015[\u001b\b\rC  _\u0006\u0002\u0010Bk4Z\u0013\u001f\u0019C7)";
      int var6 = "^\u0006\u001f\u000f\u0016jkC\u0002\u0013\n\u0002+!B\u0004B\u001b\u0006\u001a\u0004X\u0007\u0007\u0013\bC\u0001\u000e\rb$)S\bF\u001e\n\u000bJ*6[\u000bx\u001aỆ\u000f\f6ẕ\u0016\u001eỌ\u0011\u0006[\u0017\u0006\u0010^<Jtồ\u0005_A0ẕXR\u0018Ẓ\f!ạX\u0015K\tẁ1dF\u001aỂ\u0012\f+¤OMa_o¶dB\u001aẨ_@Ẵ%\u0016\u0011\u0003ẲBe Ï\u001c\f_\u001de(ẑ\u001cK\u0017CỲ'\u0016\u001c\u0003\u0016ử0dZổ\u0005Q\u0015F\u0000\u0004\tE!!D3\u0005\u001bo)-S\u001c\u001f+U5!\u0015[\u001b\b\rC  _\u0006\u0002\u0010Bk4Z\u0013\u001f\u0019C7)".length();
      char var3 = 15;
      int var10 = -1;

      label55:
      while(true) {
         byte var10000 = 6;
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
                        var49 = 48;
                        break;
                     case 1:
                        var49 = 116;
                        break;
                     case 2:
                        var49 = 109;
                        break;
                     case 3:
                        var49 = 121;
                        break;
                     case 4:
                        var49 = 42;
                        break;
                     case 5:
                        var49 = 67;
                        break;
                     default:
                        var49 = 66;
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
                     long var0 = 5473284239318713004L;
                     long var26 = 5473284239318714028L ^ var0;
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

                  var4 = "l5(4\n\\¥+6\"ZJtỻ+";
                  var6 = "l5(4\n\\¥+6\"ZJtỻ+".length();
                  var3 = 4;
                  var10 = -1;
            }

            var10000 = 40;
            ++var10;
            var10001 = var4.substring(var10, var10 + var3);
            var10002 = 0;
         }
      }
   }
}
