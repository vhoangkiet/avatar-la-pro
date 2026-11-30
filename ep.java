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
      String[] var5 = new String[4];
      int var3 = 0;
      String var2 = "\b<S\u0004\b<S\u0002";
      int var4 = "\b<S\u0004\b<S\u0002".length();
      char var1 = 3;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 106;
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
                        var45 = 66;
                        break;
                     case 1:
                        var45 = 118;
                        break;
                     case 2:
                        var45 = 25;
                        break;
                     case 3:
                        var45 = 72;
                        break;
                     case 4:
                        var45 = 36;
                        break;
                     case 5:
                        var45 = 56;
                        break;
                     default:
                        var45 = 82;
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

                  var2 = "(\u0017B5CX;\u0005\fr+\u0010\u0016\u000b(\u0017_'X@9?\f-f";
                  var4 = "(\u0017B5CX;\u0005\fr+\u0010\u0016\u000b(\u0017_'X@9?\f-f".length();
                  var1 = '\r';
                  var8 = -1;
            }

            var10000 = 14;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
