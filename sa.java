import java.io.IOException;
import javax.microedition.rms.RecordStore;
import vn.lapro.GameMidlet;

public final class sa extends el {
   private static sa s;
   private static final String[] b;
   private static final long[] c;
   private static final Long[] d;

   public static sa r() {
      if (s == null) {
         s = new sa();
      }

      return s;
   }

   public final void W(byte var1, String var2) {
      if (var2 == null) {
         var2 = "";
      }

      super.W((byte)-55);

      try {
         super.R.r.writeByte(var1);
         super.R.r.writeUTF(var2);
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      this.U();
   }

   public final void D() {
      super.W((byte)-1);
      this.P(GameMidlet.a);
      this.U();
      super.W((byte)-17);

      try {
         super.R.r.writeByte(GameMidlet.a);
         Runtime var1 = Runtime.getRuntime();
         super.R.r.writeInt((int)(var1.totalMemory() / a(28408, 2342975999993301524L)));
         String[] var3 = b;
         String var6;
         if ((var6 = System.getProperty(var3[3])) == null) {
            var6 = var3[14];
         }

         super.R.r.writeUTF(var6);
         super.R.r.writeInt(Y());
         super.R.r.writeInt(vo.N);
         super.R.r.writeInt(vo.m);
         super.R.r.writeBoolean(vo.K);
         super.R.r.writeByte(_9.j - 1);
         var3 = b;
         super.R.r.writeUTF(var3[7]);
         (new StringBuffer()).append(var3[4]).append(_z.Q).append(var3[13]).append(_w.c).append(var3[12]).append(d9.t).toString();
         super.R.r.writeUTF(_z.Q);
         super.R.r.writeUTF(_w.c);
         super.R.r.writeUTF(d9.t);
      } catch (IOException var5) {
      }

      this.U();
      super.W((byte)-79);

      try {
         super.R.r.writeUTF(GameMidlet.a);
      } catch (IOException var4) {
         var4.printStackTrace();
      }

      this.U();
   }

   private static int Y() {
      long var0 = 0L;
      RecordStore var2 = null;
      boolean var11 = false;

      label119: {
         label118: {
            try {
               var11 = true;
               String[] var3 = b;
               var0 = (long)((var2 = RecordStore.openRecordStore(var3[11], true)).getSizeAvailable() + var2.getSize());
               var11 = false;
               break label118;
            } catch (Exception var17) {
               var11 = false;
            } finally {
               if (var11) {
                  try {
                     try {
                        if (var2 != null) {
                           var2.closeRecordStore();
                        }
                     } catch (Exception var13) {
                        throw a(var13);
                     }

                     RecordStore.deleteRecordStore(b[15]);
                  } catch (Exception var14) {
                  }

               }
            }

            try {
               if (var2 != null) {
                  var2.closeRecordStore();
               }

               String[] var19 = b;
               RecordStore.deleteRecordStore(var19[15]);
            } catch (Exception var12) {
            }
            break label119;
         }

         try {
            try {
               if (var2 != null) {
                  var2.closeRecordStore();
               }
            } catch (Exception var15) {
               throw a(var15);
            }

            String[] var20 = b;
            RecordStore.deleteRecordStore(var20[15]);
         } catch (Exception var16) {
         }
      }

      if (var0 > 0L) {
         var0 /= a(29490, 1173365984072423391L);
      }

      return (int)var0;
   }

   public final void G(int var1) {
      super.W((byte)34);
      this.z(var1);
      this.U();
   }

   public final void R(String var1, String var2, String var3) {
      super.W((byte)-2);

      try {
         super.R.r.writeUTF(var1);
         super.R.r.writeUTF(var2);
         super.R.r.writeUTF(var3);
      } catch (IOException var5) {
      }

      this.U();
   }

   public final void e(int var1) {
      super.W((byte)61);
      this.P(var1);
      this.U();
   }

   public final void o(int var1, String var2) {
      super.W((byte)-6);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeUTF(var2);
      } catch (IOException var4) {
      }

      this.U();
   }

   public final void H() {
      boolean var1 = _j.R();
      super.W((byte)-35);

      try {
         super.R.r.writeByte(GameMidlet.a.n);
         int var2 = GameMidlet.a.kS.size();
         super.R.r.writeByte(var2);
         int var3 = 0;

         while(var3 < var2) {
            e var4 = (e)GameMidlet.a.kS.elementAt(var3);
            if (var1) {
               return;
            }

            super.R.r.writeShort(var4.X);
            ++var3;
            if (var1) {
               break;
            }
         }
      } catch (IOException var6) {
      }

      this.U();
   }

   public final void f(int var1, int var2) {
      super.W((byte)-36);

      try {
         super.R.r.writeShort(var1);
         super.R.r.writeByte(var2);
      } catch (IOException var4) {
      }

      this.U();
   }

   public final void Y(int var1) {
      super.W((byte)-47);
      this.z(var1);
      this.U();
   }

   public final void U(short var1, byte var2) {
      super.W((byte)-48);

      try {
         super.R.r.writeShort(var1);
         super.R.r.writeByte(var2);
      } catch (IOException var4) {
      }

      this.U();
   }

   public final void D(int var1) {
      super.W((byte)-1);
      this.P(var1);
      this.U();
   }

   public final void x(byte var1) {
      super.W((byte)-51);
      this.P(var1);
      this.U();
   }

   public final void k(int var1) {
      super.W((byte)-49);
      (new StringBuffer()).append(b[10]).append(var1).toString();
      this.P(var1);
      this.U();
   }

   public final void l(int var1) {
      super.W((byte)-52);
      this.z(var1);
      this.U();
   }

   public final void T(int var1) {
      (new StringBuffer()).append(b[5]).append(var1).toString();
      super.W((byte)-53);
      this.P(var1);
      this.U();
   }

   public final void F(int var1, byte var2, int var3) {
      super.W((byte)-59);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeByte(var3);
      } catch (IOException var5) {
      }

      this.U();
   }

   public final void U(int var1, byte var2, String var3) {
      super.W((byte)-60);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeUTF(var3);
      } catch (IOException var5) {
      }

      this.U();
   }

   public final void C(int var1) {
      (new StringBuffer()).append(b[1]).append(var1).toString();
      super.W((byte)-61);
      this.z(var1);
      this.U();
   }

   public final void u(String var1, String var2, String var3) {
      super.W((byte)-56);

      try {
         super.R.r.writeUTF(var1);
         super.R.r.writeUTF(var2);
         super.R.r.writeUTF(var3);
      } catch (IOException var5) {
      }

      this.U();
   }

   public final void o(String var1, String var2) {
      super.W((byte)-62);

      try {
         super.R.r.writeUTF(var1);
         super.R.r.writeUTF(var2);
      } catch (IOException var4) {
      }

      this.U();
   }

   public final void i(short var1, int var2) {
      super.W((byte)-64);

      try {
         super.R.r.writeShort(var1);
         super.R.r.writeShort(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void a(int var1, String var2) {
      super.W((byte)-72);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeUTF(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void F(int var1, byte var2, int var3, byte var4) {
      super.W((byte)-81);

      try {
         super.R.r.writeInt(var1);
         super.R.r.writeByte(var2);
         super.R.r.writeShort(var3);
         super.R.r.writeByte(var4);
      } catch (Exception var6) {
      }

      this.U();
   }

   public final void R(int var1, int var2) {
      (new StringBuffer()).append(b[9]).append(var1).toString();
      super.W((byte)-83);

      try {
         super.R.r.writeShort(var1);
         super.R.r.writeInt(var2);
      } catch (IOException var4) {
      }

      this.U();
   }

   public final void m(byte var1) {
      super.W((byte)-58);
      this.P(var1);
      this.U();
   }

   public final void C(String var1) {
      super.W((byte)-88);

      try {
         super.R.r.writeByte(0);
         super.R.r.writeUTF(var1);
      } catch (Exception var3) {
      }

      this.U();
   }

   public final void s(String var1, String var2) {
      super.W((byte)-88);

      try {
         super.R.r.writeByte(1);
         super.R.r.writeUTF(var1);
         super.R.r.writeUTF(var2);
      } catch (Exception var4) {
      }

      this.U();
   }

   public final void g(int var1) {
      super.W((byte)-90);
      this.P(var1);
      this.U();
   }

   public final void c(int var1, int var2, short var3) {
      super.W((byte)-89);

      try {
         super.R.r.writeByte(var1);
         super.R.r.writeShort(var2);
         super.R.r.writeShort(var3);
      } catch (Exception var5) {
      }

      this.U();
   }

   public final void M(byte var1) {
      (new StringBuffer()).append(b[2]).append(var1).toString();
      super.W((byte)-92);
      if (var1 != -1) {
         this.P(var1);
      }

      this.U();
   }

   public final void n(byte var1) {
      super.W((byte)-94);
      this.P(var1);
      this.U();
   }

   public final void m(short var1) {
      (new StringBuffer()).append(b[0]).append(var1).toString();
      super.W((byte)-95);

      try {
         super.R.r.writeByte(d9.T6);
         super.R.r.writeByte(0);
         super.R.r.writeShort(var1);
      } catch (Exception var3) {
      }

      this.U();
   }

   public final void v(short var1) {
      super.W((byte)-97);
      this.R(var1);
      this.U();
   }

   public final void h(short var1) {
      super.W((byte)-98);
      this.R(var1);
      this.U();
   }

   public final void v(int var1) {
      vo.e();
      super.W((byte)-99);
      this.P(var1);
      this.U();
   }

   public final void J(int var1, int var2) {
      vo.e();
      super.W((byte)5);
      this.P(var1);
      this.z(var2);
      this.U();
   }

   public final void m(int var1) {
      super.W((byte)2);
      this.P(var1);
      this.U();
   }

   public final void V(int var1) {
      super.W((byte)-106);
      this.P(var1);
      this.U();
   }

   public final void p(byte var1, short var2) {
      super.W((byte)-107);

      try {
         super.R.r.writeByte(var1);
         super.R.r.writeShort(var2);
         this.U();
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }

   public final void M(String var1, String var2, String var3) {
      StringBuffer var10000 = new StringBuffer();
      String[] var4 = b;
      var10000.append(var4[6]).append(var1).append(var4[8]).append(var3).toString();
      super.W((byte)-25);

      try {
         this.H(var1);
         this.H(var2);
         this.H(var3);
         this.U();
      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var13 = new String[16];
      int var11 = 0;
      String var10 = "\n&T5pU\u001b]i\u000f\u0004&~4T\\N\u000e ^:MT\u0001@\f\u0003 I\"tPK)-\u001df\u0019\u0015\r ^)VT_\t=T4W\u001fK\f(I=VCV\u001a\u0013,I\u000bK^M\t-X)x__#%T>WEo\u00199Xa\u0019\u0014\u0004&h+^CZ\u0004,t5OTU\u0014&O\"\u0003\u0011\u0013\u0004&o>^XH\u0014,O\u0019@tV\u0001 Qa\u0019\u0005Rg\bu\u0001\u0003@i\u001d\u0014\u0004&o>HD^\u0013=~6]cT\u0014(I>\u0003\u0011\r\u0012,L.\\BO3!R+\u0003\u0011\u0007\u0014,E/K\\H\u0004@i\u001d{\u0004@i\u001d{";
      int var12 = "\n&T5pU\u001b]i\u000f\u0004&~4T\\N\u000e ^:MT\u0001@\f\u0003 I\"tPK)-\u001df\u0019\u0015\r ^)VT_\t=T4W\u001fK\f(I=VCV\u001a\u0013,I\u000bK^M\t-X)x__#%T>WEo\u00199Xa\u0019\u0014\u0004&h+^CZ\u0004,t5OTU\u0014&O\"\u0003\u0011\u0013\u0004&o>^XH\u0014,O\u0019@tV\u0001 Qa\u0019\u0005Rg\bu\u0001\u0003@i\u001d\u0014\u0004&o>HD^\u0013=~6]cT\u0014(I>\u0003\u0011\r\u0012,L.\\BO3!R+\u0003\u0011\u0007\u0014,E/K\\H\u0004@i\u001d{\u0004@i\u001d{".length();
      char var9 = '\t';
      int var16 = -1;

      label64:
      while(true) {
         byte var10000 = 79;
         ++var16;
         String var10001 = var10.substring(var16, var16 + var9);
         byte var10002 = -1;

         while(true) {
            label59: {
               char[] var34 = var10001.toCharArray();
               int var10004 = var34.length;
               int var14 = 0;
               byte var37 = var10000;
               var30 = var34;
               int var22 = var10004;
               char[] var48;
               int var10006;
               if (var10004 <= 1) {
                  var48 = var34;
                  var10004 = var10000;
                  var10006 = var14;
               } else {
                  var37 = var10000;
                  var22 = var10004;
                  if (var10004 <= var14) {
                     break label59;
                  }

                  var48 = var34;
                  var10004 = var10000;
                  var10006 = var14;
               }

               while(true) {
                  int var57 = var48[var10006];
                  switch (var14 % 7) {
                     case 0:
                        var57 = 47;
                        break;
                     case 1:
                        var57 = 6;
                        break;
                     case 2:
                        var57 = 114;
                        break;
                     case 3:
                        var57 = 20;
                        break;
                     case 4:
                        var57 = 118;
                        break;
                     case 5:
                        var57 = 126;
                        break;
                     default:
                        var57 = 116;
                  }

                  var48[var10006] = (char)(var57 ^ var10004 ^ var57);
                  ++var14;
                  if (var37 == 0) {
                     var10006 = var37;
                     var48 = var30;
                     var10004 = var37;
                  } else {
                     if (var22 <= var14) {
                        break;
                     }

                     var48 = var30;
                     var10004 = var37;
                     var10006 = var14;
                  }
               }
            }

            String var46 = new String(var30);
            switch (var10002) {
               case 0:
                  var13[var11++] = var46;
                  if ((var16 += var9) >= var12) {
                     b = var13;
                     long var0 = 6930068617224024720L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "pd.\u0095æ\u0091¡O@¯`ò\u0092e¼\u0084";
                     int var5 = "pd.\u0095æ\u0091¡O@¯`ò\u0092e¼\u0084".length();
                     int var2 = 0;

                     do {
                        int var24 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var24, var2).getBytes("ISO-8859-1");
                        var24 = var3++;
                        long var47 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        boolean var39 = true;
                        var6[var24] = var47;
                     } while(var2 < var5);

                     c = var6;
                     d = new Long[2];
                     return;
                  }

                  var9 = var10.charAt(var16);
                  break;
               default:
                  var13[var11++] = var46;
                  if ((var16 += var9) < var12) {
                     var9 = var10.charAt(var16);
                     continue label64;
                  }

                  var10 = "^l\u0001g\u0007D|\u0015\u007f\u001b\f\u0018";
                  var12 = "^l\u0001g\u0007D|\u0015\u007f\u001b\f\u0018".length();
                  var9 = 4;
                  var16 = -1;
            }

            var10000 = 31;
            ++var16;
            var10001 = var10.substring(var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 9453) & 32767;
      if (d[var3] == null) {
         d[var3] = new Long(c[var3] ^ var1);
      }

      return d[var3];
   }
}
