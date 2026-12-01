package avatar;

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
      try {
         super.W(var1);
         super.R.r.writeByte(_u.u);
         super.R.r.writeByte(_u.Z);
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      }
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
            boolean var10000 = var3 >= 8;

            label35:
            while(true) {
               if (var10000) {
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

                  if (var10000) {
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
      } catch (RuntimeException var2) {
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

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      b = "CasinoService.requestBoardList roomId = ";
   }
}
