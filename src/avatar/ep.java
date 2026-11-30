package avatar;

import java.io.IOException;

public final class ep extends el {
   private static ep g;
   private static final String[] b;

   public static ep u() {
      if (g == null) {
         g = new ep();
      }

      return g;
   }

   public final void l(short var1) {
      this.W((byte)54);
      this.R(var1);
      this.U();
      vo.a(cx.Jt);
   }

   public final void D() {
      this.W((byte)55);
      this.U();
      vo.a(cx.Jt);
   }

   public final void W() {
      this.W((byte)56);
      this.U();
      vo.a(cx.Jt);
   }

   public final void Y() {
      this.W((byte)60);
      this.U();
   }

   public final void U(int var1) {
      this.W((byte)61);
      this.z(var1);
      this.U();
   }

   public final void b(short var1, byte var2, int var3) {
      this.W((byte)62);

      try {
         super.R.r.writeShort(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeByte(var3);
      } catch (IOException var5) {
      }

      this.U();
      vo.p();
   }

   public final void w(short var1) {
      this.W((byte)63);
      this.R(var1);
      this.U();
   }

   public final void B(int var1, int var2, int var3) {
      this.W((byte)64);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeByte(var3);
      } catch (IOException var5) {
      }

      this.U();
   }

   public final void U(int var1, int var2, int var3) {
      StringBuffer var10000 = new StringBuffer();
      String[] var5 = b;
      var10000.append(var5[2]).append(var2).append(var5[1]).append(var3).toString();
      this.W((byte)65);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeShort(var3);
      } catch (IOException var6) {
      }

      this.U();
   }

   public final void n(int var1, int var2) {
      StringBuffer var10000 = new StringBuffer();
      String[] var4 = b;
      var10000.append(var4[3]).append(var1).append(var4[0]).append(var2).toString();
      this.W((byte)66);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
      } catch (IOException var5) {
      }

      this.U();
   }

   public final void B(int var1, int var2) {
      this.W((byte)70);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void L(int var1) {
      this.W((byte)69);
      this.z(var1);
      this.U();
   }

   public final void d(int var1, int var2) {
      this.W((byte)74);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void P(int var1, byte var2) {
      this.W((byte)73);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void X(ul var1, int var2) {
      vo.p();
      this.W((byte)71);

      try {
         super.R.r.writeByte(var1.p);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void W(int var1, int var2) {
      this.W((byte)72);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void X(int var1, int var2) {
      this.W((byte)75);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void T(int var1, int var2) {
      this.W((byte)80);
      this.P(var1);
      if (var1 == 1) {
         this.P(var2);
      }

      this.U();
   }

   public final void U(int var1, int var2) {
      this.W((byte)81);
      this.P(var1);
      if (var1 == 1) {
         this.P(var2);
      }

      this.U();
   }

   public final void v(short var1) {
      this.W((byte)82);
      this.R(var1);
      this.U();
   }

   public final void g() {
      this.W((byte)87);
      this.U();
   }

   public final void e(int var1) {
      this.W((byte)84);
      this.P(var1);
      this.U();
   }

   public final void I() {
      this.W((byte)85);
      this.U();
   }

   public final void v(int var1) {
      this.W((byte)86);
      this.P(var1);
      this.U();
   }

   public final void o(int var1, int var2) {
      this.W((byte)90);
      this.P(var1);
      if (var1 == 1) {
         this.P(var2);
      }

      this.U();
   }

   public final void Q(int var1, int var2) {
      this.W((byte)94);
      this.P(var1);
      if (var1 == 1) {
         this.P(var2);
      }

      this.U();
   }

   public final void G(short var1) {
      vo.e();
      this.W((byte)91);
      this.R(var1);
      this.U();
   }

   public final void n(int var1) {
      this.W((byte)93);
      this.P(var1);
      this.U();
   }

   public final void F(int var1) {
      this.W((byte)96);
      this.P(0);
      this.U();
   }

   static {
      String[] var5 = new String[]{
         "   ", // [0]
         "    ", // [1]
         "doUsingItem: ", // [2]
         "doHarvest: " // [3]
      };
      b = var5;
   }
}
