package avatar;

import java.io.IOException;
import vn.lapro.GameMidlet;

public final class sr extends el {
   private static sr Z;
   private static final String[] b;

   public static sr S() {
      if (Z == null) {
         Z = new sr();
      }

      return Z;
   }

   public final void B(int var1, int var2) {
      StringBuffer var10000 = new StringBuffer();
      String[] var4 = b;
      var10000.append(var4[3]).append(var1).append(var4[0]).append(var2).toString();
      if (_l.Z == 0) {
         vo.e();
      }

      this.W((byte)50);

      try {
         super.R.r.writeByte(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeShort(m9.T);
         super.R.r.writeShort(m9.m);
      } catch (IOException var5) {
         var5.printStackTrace();
      }

      this.U();
   }

   public final void m(int var1, int var2, int var3, int var4) {
      this.W((byte)54);

      try {
         super.R.r.writeShort(var1);
         super.R.r.writeShort(var2);
         super.R.r.writeByte(var3);
         super.R.r.writeShort(var4);
      } catch (IOException var6) {
      }

      this.U();
   }

   public final void d(String var1) {
      label11: {
         boolean var2 = _j.c();
         if (GameMidlet.a_int == 10) {
            this.W((byte)77);
            if (var2) {
               break label11;
            }
         }

         this.W((byte)55);
      }

      this.H(var1);
      this.U();
   }

   public final void B(int var1) {
      this.W((byte)-21);
      this.z(var1);
      this.U();
   }

   public final void c(int var1, boolean var2) {
      this.W((byte)-19);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeBoolean(var2);
      } catch (IOException var4) {
      }

      this.U();
   }

   public final void v(int var1, int var2, int var3) {
      StringBuffer var10000 = new StringBuffer();
      String[] var5 = b;
      var10000.append(var5[4]).append(var1).append(var5[1]).append(GameMidlet.a_m6.Y).toString();
      this.W((byte)58);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeShort(var2);
         super.R.r.writeByte(var3);
      } catch (IOException var6) {
      }

      this.U();
   }

   public final void Z(int var1, int var2) {
      this.W((byte)59);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeShort(var2);
      } catch (IOException var4) {
      }

      this.U();
   }

   public final void a(int var1) {
      (new StringBuffer()).append(b[7]).append(var1).toString();
      this.W((byte)-22);
      this.z(var1);
      this.U();
   }

   public final void S(byte var1) {
      this.W((byte)60);
      this.P(var1);
      this.U();
   }

   public final void M(short var1) {
      this.W((byte)-38);
      this.R(var1);
      this.U();
   }

   public final void E(boolean var1, byte[] var2) {
      boolean var3 = _j.c();
      this.W((byte)84);

      sr var10000;
      label25: {
         try {
            super.R.r.writeBoolean(true);
            super.R.r.writeByte(var2.length);
            int var4 = 0;

            while(var4 < var2.length) {
               var10000 = this;
               if (!var3) {
                  break label25;
               }

               super.R.r.writeByte(var2[var4]);
               ++var4;
               if (!var3) {
                  break;
               }
            }
         } catch (Exception var5) {
         }

         var10000 = this;
      }

      var10000.U();
   }

   public final void j() {
      this.W((byte)85);
      this.U();
   }

   public final void k(int var1, int var2) {
      this.W((byte)-68);

      try {
         super.R.r.writeByte(var1);
         super.R.r.writeInt(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void C(int var1, int var2, int var3) {
      this.W((byte)-77);
      StringBuffer var10000 = new StringBuffer();
      String[] var5 = b;
      var10000.append(var5[2]).append(var1).append(var5[5]).append(var2).append(var5[6]).append(var3).toString();

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeByte(var3);
      } catch (Exception var6) {
      }

      this.U();
   }

   public final void n(int var1, int var2, int var3) {
      this.W((byte)-78);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeShort(var3);
      } catch (Exception var5) {
      }

      this.U();
   }

   public final void A(int var1) {
      this.W((byte)89);

      try {
         super.R.r.writeByte(0);
         super.R.r.writeInt(var1);
      } catch (Exception var3) {
      }

      this.U();
   }

   public final void P(int var1, int var2) {
      this.W((byte)93);

      try {
         super.R.r.writeByte(var1);
         super.R.r.writeByte(var2);
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      this.U();
   }

   static {
      String[] var5 = new String[]{
         "   ", // [0]
         "    ", // [1]
         "bossId = ", // [2]
         "doJoinPark: ", // [3]
         "doGiftGiving: ", // [4]
         ", popupId = ", // [5]
         ", selection = ", // [6]
         "doRequestYourInfo: " // [7]
      };
      b = var5;
   }
}
