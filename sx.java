import java.io.IOException;
import java.util.Vector;

public final class sx extends el {
   private static sx Y;
   private static final String b;

   public static sx D() {
      if (Y == null) {
         Y = new sx();
      }

      return Y;
   }

   public final void L() {
      this.W((byte)6);
      this.U();
   }

   public final void A(byte var1) {
      (new StringBuffer()).append(b).append(var1).toString();
      this.W((byte)7);
      this.P(var1);
      this.U();
   }

   public final void S(int var1) {
      try {
         this.s((byte)56);
         super.R.r.writeByte(var1);
      } catch (Exception var3) {
      }

      this.U();
   }

   public final void J(byte var1, byte var2, String var3) {
      this.W((byte)8);

      try {
         super.R.r.writeByte(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeUTF(var3);
      } catch (IOException var5) {
      }

      this.U();
   }

   public final void Y() {
      this.W((byte)28);
      this.U();
   }

   public final void H() {
      this.W((byte)-18);
      this.U();
   }

   public final void U(byte[] var1) {
      try {
         this.s((byte)21);
         super.R.r.writeByte(var1.length);

         for(int var2 = 0; var2 < var1.length; ++var2) {
            super.R.r.write(var1[var2]);
         }
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void c() {
      try {
         this.s((byte)49);
      } catch (Exception var1) {
      }

      this.U();
   }

   public final void s(byte var1) {
      super.W(var1);
      super.R.r.writeByte(_u.u);
      super.R.r.writeByte(_u.Z);
   }

   public final void c(byte var1) {
      try {
         this.s((byte)21);
         super.R.r.writeByte(var1);
      } catch (Exception var3) {
      }

      this.U();
   }

   public final void a() {
      try {
         this.s((byte)63);
      } catch (Exception var1) {
      }

      this.U();
   }

   public final void V(int[] var1, byte var2) {
      try {
         this.s((byte)64);

         for(int var3 = 0; var3 < var1.length; ++var3) {
            super.R.r.writeByte(var1[var3]);
         }

         super.R.r.writeByte(var2);
      } catch (Exception var5) {
      }

      this.U();
   }

   public final void Q(di[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void P(int[] var1) {
      try {
         this.s((byte)67);
         int var2 = 0;

         while(true) {
            label23: {
               try {
                  if (var2 >= var1.length) {
                     break;
                  }

                  if (var1[var2] == -1) {
                     break label23;
                  }
               } catch (Exception var4) {
                  throw a(var4);
               }

               super.R.r.writeByte(var1[var2]);
            }

            ++var2;
         }
      } catch (Exception var5) {
      }

      this.U();
   }

   public final void M(int[] var1, int var2) {
      try {
         this.s((byte)68);
         super.R.r.writeByte(var2);
         var2 = 0;

         while(true) {
            try {
               if (var2 >= 5 || var1[var2] == -1) {
                  break;
               }
            } catch (Exception var4) {
               throw a(var4);
            }

            super.R.r.writeByte(var1[var2]);
            ++var2;
         }
      } catch (Exception var5) {
      }

      this.U();
   }

   public final void Z(String var1) {
      try {
         this.s((byte)9);
         super.R.r.writeUTF(var1);
      } catch (IOException var3) {
      }

      this.U();
   }

   public final void Y(boolean var1) {
      try {
         this.s((byte)16);
         super.R.r.writeBoolean(var1);
      } catch (IOException var3) {
      }

      this.U();
   }

   public final void o(int var1) {
      try {
         this.s((byte)19);
         super.R.r.writeInt(var1);
      } catch (IOException var3) {
      }

      this.U();
   }

   public final void A(String var1) {
      try {
         this.s((byte)18);
         super.R.r.writeUTF(var1);
      } catch (IOException var3) {
      }

      this.U();
   }

   public final void k(int var1) {
      try {
         this.s((byte)11);
         super.R.r.writeInt(var1);
      } catch (IOException var3) {
      }

      this.U();
   }

   public final void r(mg[][] var1) {
      boolean var2 = _j.c();

      try {
         this.s((byte)64);
         int var3 = 0;

         label38:
         do {
            int var10000 = var3;

            label35:
            while(true) {
               if (var10000 >= 8) {
                  break label38;
               }

               int var4 = 0;

               while(true) {
                  if (var4 >= 8) {
                     break label35;
                  }

                  var10000 = var1[var3][var4].j;
                  if (!var2) {
                     break;
                  }

                  if (var10000 != 0) {
                     var1[var3][var4].j = false;
                     super.R.r.writeByte((var3 << 3) + var4);
                  }

                  ++var4;
                  if (!var2) {
                     break label35;
                  }
               }
            }

            ++var3;
         } while(var2);
      } catch (Exception var6) {
         var6.printStackTrace();
      }

      this.U();
   }

   public final void m(int var1, int var2) {
      try {
         this.s((byte)21);
         super.R.r.writeByte(var1);
         super.R.r.writeByte(var2);
      } catch (IOException var4) {
         var4.printStackTrace();
      }

      this.U();
   }

   public final void E() {
      try {
         this.s((byte)24);
      } catch (IOException var2) {
         var2.printStackTrace();
      }

      this.U();
   }

   public final void k(Vector var1) {
      try {
         this.s((byte)21);
         if (var1.size() > 0) {
            for(int var2 = 0; var2 < var1.size(); ++var2) {
               vj var3 = (vj)var1.elementAt(var2);
               super.R.r.writeByte(var3.i);
               var3.i = 0;
            }
         }
      } catch (Exception var5) {
      }

      this.U();
   }

   public final void n(byte var1, byte var2) {
      try {
         this.s((byte)65);
         super.R.r.writeByte(var1);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      char[] var10003 = "\u001d%!\u0019\u0018Is;6$\u0019\u0015C\u000e,!#\u0005\u0013UT\u001c+3\u0002\u0012jI-0r\u0002\u0019IM\u0017 rMV".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 70;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 70;
         var10006 = var0;
      } else {
         var6 = 70;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            b = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 70;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 24;
               break;
            case 1:
               var22 = 2;
               break;
            case 2:
               var22 = 20;
               break;
            case 3:
               var22 = 54;
               break;
            case 4:
               var22 = 48;
               break;
            case 5:
               var22 = 96;
               break;
            default:
               var22 = 102;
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
