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
         if (GameMidlet.a == 10) {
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
      var10000.append(var5[4]).append(var1).append(var5[1]).append(GameMidlet.a.Y).toString();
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
            var1 = 0;

            while(var1 < var2.length) {
               var10000 = this;
               if (!var3) {
                  break label25;
               }

               super.R.r.writeByte(var2[var1]);
               ++var1;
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
      String[] var5 = new String[8];
      int var3 = 0;
      String var2 = "!j\u001c\u0004!j\u001c7\tc%Od:o&<j\fe%vx\u001aeV`8W-S\u000ee%{~\u0015\u007fAh<Uy\u00141&\f-jLx\u0003~vH.\u001c*S";
      int var4 = "!j\u001c\u0004!j\u001c7\tc%Od:o&<j\fe%vx\u001aeV`8W-S\u000ee%{~\u0015\u007fAh<Uy\u00141&\f-jLx\u0003~vH.\u001c*S".length();
      char var1 = 3;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 21;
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
                        var45 = 20;
                        break;
                     case 1:
                        var45 = 95;
                        break;
                     case 2:
                        var45 = 41;
                        break;
                     case 3:
                        var45 = 2;
                        break;
                     case 4:
                        var45 = 102;
                        break;
                     case 5:
                        var45 = 30;
                        break;
                     default:
                        var45 = 19;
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

                  var2 = "\u0016QtI$U^N\u0018hBh\r\u001d\u0013^\u001eUI9EXI\u0005^C=BtT\u0017h\u0016h";
                  var4 = "\u0016QtI$U^N\u0018hBh\r\u001d\u0013^\u001eUI9EXI\u0005^C=BtT\u0017h\u0016h".length();
                  var1 = 14;
                  var8 = -1;
            }

            var10000 = 46;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
