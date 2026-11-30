import java.io.DataOutputStream;
import java.io.IOException;
import vn.lapro.GameMidlet;

public final class sj extends el {
   private static sj K;
   private static final String b;

   public static sj V() {
      if (K == null) {
         K = new sj();
      }

      return K;
   }

   public final void G() {
      this.W((byte)-11);
      this.z(_t.w);
      this.U();
   }

   public final void q(short var1) {
      this.W((byte)-14);
      this.R(var1);
      this.U();
      vo.a(cx.M);
   }

   public final void F() {
      this.W((byte)-15);
      this.U();
      vo.a(cx.M);
   }

   public final void s() {
      this.W((byte)-16);
      this.U();
      vo.a(cx.M);
   }

   public final void p() {
      this.W((byte)-37);
      this.U();
      vo.a(cx.M);
   }

   public final void O() {
      this.W((byte)-40);
      this.U();
   }

   public final void Q() {
      this.W((byte)-41);
      this.U();
   }

   public final void N(int var1) {
      if (GameMidlet.a == 9 || GameMidlet.a == 11) {
         this.W((byte)57);
         this.P(var1);
         this.U();
      }

   }

   public final void i(int var1, int var2) {
      this.W((byte)-24);

      try {
         super.R.r.writeShort(var1);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void e(short[] var1, int var2) {
      boolean var3 = _j.R();
      this.W((byte)-46);

      try {
         super.R.r.writeShort(var2);
         super.R.r.writeShort(var1.length);
         var2 = 0;

         DataOutputStream var8;
         short var10001;
         label30: {
            while(var2 < var1.length) {
               hj var10000 = super.R;

               try {
                  var8 = var10000.r;
                  var10001 = var1[var2];
                  if (var3) {
                     break label30;
                  }

                  var8.writeByte(var10001);
                  ++var2;
                  if (var3) {
                     break;
                  }
               } catch (Exception var5) {
                  throw a(var5);
               }
            }

            var8 = super.R.r;
            var10001 = 0;
         }

         var8.writeShort(var10001);
      } catch (Exception var6) {
      }

      this.U();
   }

   public final void t(m5 var1) {
      (new StringBuffer()).append(b).append(var1.f).toString();
      this.W((byte)-74);

      try {
         super.R.r.writeShort(var1.f);
         super.R.r.writeByte(var1.H / 24);
         super.R.r.writeByte(var1.G / 24);
         super.R.r.writeByte(var1.u);
      } catch (IOException var3) {
      }

      this.U();
   }

   public final void y(int var1) {
      vo.e();
      this.W((byte)-65);
      this.z(var1);
      this.U();
   }

   public final void f(m5 var1) {
      this.W((byte)-66);

      try {
         super.R.r.writeShort(var1.f);
         super.R.r.writeByte(var1.H / 24);
         super.R.r.writeByte(var1.G / 24);
         super.R.r.writeByte(var1.t);
      } catch (Exception var3) {
      }

      this.U();
   }

   public final void w(int var1) {
      this.W((byte)-67);
      this.P(var1);
      this.U();
   }

   public final void A(int var1) {
      this.W((byte)-69);
      this.z(var1);
      this.U();
   }

   public final void I(int var1) {
      this.W((byte)-70);
      this.z(var1);
      this.U();
   }

   public final void N(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.W((byte)-71);

      try {
         super.R.r.writeShort(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeByte(var3);
         super.R.r.writeByte(var4);
         super.R.r.writeByte(var5);
         super.R.r.writeByte(var6);
      } catch (IOException var8) {
      }

      this.U();
   }

   public final void L(String var1, int var2, int var3) {
      this.W((byte)-75);

      try {
         super.R.r.writeByte(var3);
         super.R.r.writeUTF(var1);
         if (var3 == 1) {
            super.R.r.writeInt(var2);
         }
      } catch (IOException var5) {
      }

      this.U();
   }

   public final void O(short var1) {
      this.W((byte)-80);
      this.R(var1);
      this.U();
   }

   public final void B(short var1) {
      this.W((byte)-84);
      this.P(var1);
      this.U();
   }

   public final void c(int var1) {
      this.W((byte)-104);
      this.z(var1);
      this.U();
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      char[] var10003 = "+FD\u0013jQt*DN\tfket\t".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 62;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 62;
         var10006 = var0;
      } else {
         var6 = 62;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            b = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 62;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 113;
               break;
            case 1:
               var22 = 23;
               break;
            case 2:
               var22 = 56;
               break;
            case 3:
               var22 = 88;
               break;
            case 4:
               var22 = 45;
               break;
            case 5:
               var22 = 38;
               break;
            default:
               var22 = 62;
         }

         var10005[var10006] = (char)(var22 ^ var10004 ^ var22);
         ++var0;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10004 = var6;
         } else {
            if (var1 <= var0) {
               String var12 = new String(var10002);
               var1 = -1;
               b = var12;
               return;
            }

            var10005 = var10002;
            var10004 = var6;
            var10006 = var0;
         }
      }
   }
}
