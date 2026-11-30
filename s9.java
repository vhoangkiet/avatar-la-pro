import java.io.IOException;
import java.util.Random;
import java.util.Vector;
import vn.lapro.GameMidlet;

public final class s9 extends el implements vz {
   private final qb X = new qb();
   private static s9 m;
   public tt h;
   public static final Vector I;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long e;

   public static s9 j() {
      if (m == null) {
         m = new s9();
      }

      return m;
   }

   public final void W() {
      if (vo.GB != _t.A) {
         vo.s(cx.Bw, new wl(this));
      } else {
         vo.I(cx.Bw);
      }

      ti.Q();
   }

   public final void X() {
      vo.p();
      GameMidlet.a = a(15617, 3300084221472068678L);
      if (vo.GB != _t.A) {
         vo.s(cx.Bi, new e4());
      } else {
         vo.I(cx.Bi);
      }

      vo.j = null;
      _o.b = null;
      _f.S = null;
      kj.f.v();
      if (dj.n().X.s != null) {
         dj.n().X.s.l();
      }

      t1.T();
      ti.Q();
   }

   public final void q(hj param1) {
      // $FF: Couldn't be decompiled
   }

   private static void w() {
      Vector var0 = new Vector();

      for(int var1 = 0; var1 < d9.I.size(); ++var1) {
         mh var2 = (mh)d9.I.elementAt(var1);
         if (!var0.contains(var2)) {
            var0.addElement(var2);
         }
      }

      I = var0;
   }

   private static String o() {
      try {
         String[] var0 = b;
         return to.i.Q(var0[28]);
      } catch (kd var1) {
         return b[11];
      }
   }

   public static Vector B(hj param0) {
      // $FF: Couldn't be decompiled
   }

   private static Vector S(hj var0) {
      try {
         byte var1 = var0.A.readByte();
         (new StringBuffer()).append(b[40]).append(var1).toString();
         Vector var2 = new Vector();

         for(byte var3 = 0; var3 < var1; ++var3) {
            m5 var4;
            (var4 = new m5()).u = var0.A.readByte();
            var4.f = (short)var0.A.readByte();
            var4.H = var0.A.readByte();
            var4.G = var0.A.readByte();
            var4.h = true;
            var2.addElement(var4);
         }

         return var2;
      } catch (Exception var6) {
         return null;
      }
   }

   private static Vector F(hj var0) {
      try {
         byte var1 = var0.A.readByte();
         Vector var2 = new Vector();
         (new StringBuffer()).append(b[29]).append(var1).toString();

         for(byte var3 = 0; var3 < var1; ++var3) {
            v4 var4;
            (var4 = new v4()).S = (short)var0.A.readByte();
            var4.h = var0.A.readShort();
            var4.b = (short)var0.A.readByte();
            var4.A = var0.A.readShort();
            var4.c = var0.A.readShort();
            byte var5 = var0.A.readByte();
            var4.f = new Vector();

            for(byte var6 = 0; var6 < var5; ++var6) {
               ta var7;
               (var7 = new ta()).e = var0.A.readByte();
               var7.X = var0.A.readByte();
               var4.f.addElement(var7);
            }

            var2.addElement(var4);
         }

         return var2;
      } catch (IOException var9) {
         return null;
      }
   }

   public static void F(hj var0) {
      try {
         int var1 = var0.A.readInt();
         short var2 = var0.A.readShort();
         short var3 = var0.A.readShort();
         byte var4 = var0.A.readByte();
         short var5 = 0;
         if (var0.A.available() > 0) {
            var5 = var0.A.readShort();
         }

         d9.P();
         d9.s(var1, var2, var3, var4, var5);
      } catch (IOException var7) {
      }
   }

   public static void P(byte var0) {
      sa.r().W((byte)-17);

      try {
         sa.r().R.r.writeByte(GameMidlet.a);
         sa.r().R.r.writeInt((int)(Runtime.getRuntime().totalMemory() / e));
         String[] var3 = b;
         String var1;
         if ((var1 = System.getProperty(var3[41])) == null) {
            var1 = var3[25];
         }

         sa.r().R.r.writeUTF(var1);
         sa.r().R.r.writeInt(a(26849, 8926415455559516580L));
         sa.r().R.r.writeInt(vo.N);
         sa.r().R.r.writeInt(vo.m);
         sa.r().R.r.writeBoolean(vo.K);
         sa.r().R.r.writeByte(var0);
         sa.r().R.r.writeUTF(b[12]);
         sa.r().R.r.writeUTF(_z.Q);
         sa.r().R.r.writeUTF(_w.c);
         sa.r().R.r.writeUTF(d9.t);
      } catch (IOException var4) {
         var4.printStackTrace();
      }

      sa.r().U();
   }

   public final void m(String var1, boolean var2) {
      boolean var3 = var2;
      String var5 = var1;
      qb var4 = this.X;
      if (var3) {
         vo.s(var5, new dy());
      } else {
         vo.I(var5);
      }
   }

   public static void W(hj var0) {
      try {
         int var1 = var0.A.readInt();
         String var4 = var0.A.readUTF();
         d9.P();
         d9.y(var1, var4);
      } catch (IOException var3) {
      }
   }

   static {
      String[] var15 = new String[42];
      int var13 = 0;
      String var12 = "^3/\u0002A=\n\u001dof0-\u0006U\u0012n{\u0016ūþ/6¡\u0017\u0019ŪƭỬ6c\u000fỠ\u000f=j8c\u0001ØZ\n[kĦ;+BO\u0012Ộa\u0007\u0016ra0:X\u0019\u0003[=/\u0004[=/u\u0002U=\n\u0012sH4.\u0007w\u0014if\u00028ül:kn!\"\u0010\u0019IE/7Ỡ\f\u0019\nhvẔ-BM\u0013hỖ6c\u0014Ỹ[Ij4.\r[\u00121/ńǳẁZ[p`1c\u000eẘ\u0012=mẊ*Bm\tẺauœẋZ[Uz,c\u0014Ù[~g<\"BJỆ=b<Ẇ\f\u0019\u000buâu7ểP[u{!3X\u0016Tqn%1\r\u0017\rs!\u0005I3:{{\u0006\u0018ü/8Ữ\u0012\u000f8H\\\u0001\f/f/\\MdrS\u0003[\n_3/\u0019&\u0014\\\u0017'/\u000b?O@\u0005\u001c2x)I5u\u0005\u0018pkoc\u0005\u001ayb<-\u0003[=/\u0002A=\u000b\u0015uẢ%c\u000fÚ[mf;\b\u001a|n4\"\u0003\u0003[\f8H\\\u0001\f/f/\\Moc\tqzỢ<cT\tI-\u0004\u0015hc9%8uõ6c\u000fỒ\u0015z/7Ợ\f\u0019Ūþ/$6\u0003@[i}¯-\u0005\u0019\rẰ{u3\nẐ\u0016=&\"rzu+\u0003O\u001e=n67\u000bO\u001aij1c\u0016Q\u001e=\u007f'&\u000fP\u000ep/9*\u0001\\\u0015nj\n\u0012sH4.\u0007w\u0014if\u000b\btu0c\u000bM\u001ep5u\u000b4MJ\u001b\u001c1q4M5u*/÷au(\nVỘs/6°BM\u0013Ở/ńŀ\f^[vò_\u0000\u0098\u0019\u000buî%cųĺ\u0015z/>¾X3\u000b-Ằ{u3\nẐ\u0016=Ầ;\u0002U=\u0002[=\u0004\u0003xa2\u000f\u0013rb0c\u0001V\u0015in<-\u0007K[\u000eqNỞu/ễW[lz4:X\u0019\u0004M-=e\u0004[=/u";
      int var14 = "^3/\u0002A=\n\u001dof0-\u0006U\u0012n{\u0016ūþ/6¡\u0017\u0019ŪƭỬ6c\u000fỠ\u000f=j8c\u0001ØZ\n[kĦ;+BO\u0012Ộa\u0007\u0016ra0:X\u0019\u0003[=/\u0004[=/u\u0002U=\n\u0012sH4.\u0007w\u0014if\u00028ül:kn!\"\u0010\u0019IE/7Ỡ\f\u0019\nhvẔ-BM\u0013hỖ6c\u0014Ỹ[Ij4.\r[\u00121/ńǳẁZ[p`1c\u000eẘ\u0012=mẊ*Bm\tẺauœẋZ[Uz,c\u0014Ù[~g<\"BJỆ=b<Ẇ\f\u0019\u000buâu7ểP[u{!3X\u0016Tqn%1\r\u0017\rs!\u0005I3:{{\u0006\u0018ü/8Ữ\u0012\u000f8H\\\u0001\f/f/\\MdrS\u0003[\n_3/\u0019&\u0014\\\u0017'/\u000b?O@\u0005\u001c2x)I5u\u0005\u0018pkoc\u0005\u001ayb<-\u0003[=/\u0002A=\u000b\u0015uẢ%c\u000fÚ[mf;\b\u001a|n4\"\u0003\u0003[\f8H\\\u0001\f/f/\\Moc\tqzỢ<cT\tI-\u0004\u0015hc9%8uõ6c\u000fỒ\u0015z/7Ợ\f\u0019Ūþ/$6\u0003@[i}¯-\u0005\u0019\rẰ{u3\nẐ\u0016=&\"rzu+\u0003O\u001e=n67\u000bO\u001aij1c\u0016Q\u001e=\u007f'&\u000fP\u000ep/9*\u0001\\\u0015nj\n\u0012sH4.\u0007w\u0014if\u000b\btu0c\u000bM\u001ep5u\u000b4MJ\u001b\u001c1q4M5u*/÷au(\nVỘs/6°BM\u0013Ở/ńŀ\f^[vò_\u0000\u0098\u0019\u000buî%cųĺ\u0015z/>¾X3\u000b-Ằ{u3\nẐ\u0016=Ầ;\u0002U=\u0002[=\u0004\u0003xa2\u000f\u0013rb0c\u0001V\u0015in<-\u0007K[\u000eqNỞu/ễW[lz4:X\u0019\u0004M-=e\u0004[=/u".length();
      char var11 = 3;
      int var19 = -1;

      label73:
      while(true) {
         byte var10000 = 17;
         ++var19;
         String var10001 = var12.substring(var19, var19 + var11);
         byte var10002 = -1;

         while(true) {
            label68: {
               char[] var45 = var10001.toCharArray();
               int var10004 = var45.length;
               int var16 = 0;
               byte var48 = var10000;
               var38 = var45;
               int var28 = var10004;
               char[] var61;
               int var10006;
               if (var10004 <= 1) {
                  var61 = var45;
                  var10004 = var10000;
                  var10006 = var16;
               } else {
                  var48 = var10000;
                  var28 = var10004;
                  if (var10004 <= var16) {
                     break label68;
                  }

                  var61 = var45;
                  var10004 = var10000;
                  var10006 = var16;
               }

               while(true) {
                  int var70 = var61[var10006];
                  switch (var16 % 7) {
                     case 0:
                        var70 = 106;
                        break;
                     case 1:
                        var70 = 12;
                        break;
                     case 2:
                        var70 = 30;
                        break;
                     case 3:
                        var70 = 68;
                        break;
                     case 4:
                        var70 = 82;
                        break;
                     case 5:
                        var70 = 115;
                        break;
                     default:
                        var70 = 40;
                  }

                  var61[var10006] = (char)(var70 ^ var10004 ^ var70);
                  ++var16;
                  if (var48 == 0) {
                     var10006 = var48;
                     var61 = var38;
                     var10004 = var48;
                  } else {
                     if (var28 <= var16) {
                        break;
                     }

                     var61 = var38;
                     var10004 = var48;
                     var10006 = var16;
                  }
               }
            }

            String var58 = new String(var38);
            switch (var10002) {
               case 0:
                  var15[var13++] = var58;
                  if ((var19 += var11) >= var14) {
                     b = var15;
                     long var2 = 8241413514754715212L;
                     long[] var8 = new long[4];
                     int var5 = 0;
                     String var6 = "åe\u0084åeñP+\u001daXê'¸:\u0002";
                     int var7 = "åe\u0084åeñP+\u001daXê'¸:\u0002".length();
                     int var4 = 0;

                     label44:
                     while(true) {
                        int var30 = var4;
                        var4 += 8;
                        byte[] var9 = var6.substring(var30, var4).getBytes("ISO-8859-1");
                        long[] var21 = var8;
                        var30 = var5++;
                        long var41 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
                        byte var50 = -1;

                        while(true) {
                           long var60 = var41 ^ var2;
                           switch (var50) {
                              case 0:
                                 var21[var30] = var60;
                                 if (var4 >= var7) {
                                    c = var8;
                                    d = new Integer[4];
                                    long var0 = 7687936915924195356L;
                                    var41 = 7687936915924196380L ^ var0;
                                    var30 = -1;
                                    e = var41;
                                    I = new Vector();
                                    int[] var22 = new int[]{50, 60, 70, 80, 90};
                                    var22 = new int[]{30, 35, 40, 45};
                                    new Random();
                                    return;
                                 }
                                 break;
                              default:
                                 var21[var30] = var60;
                                 if (var4 < var7) {
                                    continue label44;
                                 }

                                 var6 = "1dô\u001c#Gq\bø\u009dà´H#ñ'";
                                 var7 = "1dô\u001c#Gq\bø\u009dà´H#ñ'".length();
                                 var4 = 0;
                           }

                           var30 = var4;
                           var4 += 8;
                           var9 = var6.substring(var30, var4).getBytes("ISO-8859-1");
                           var21 = var8;
                           var30 = var5++;
                           var41 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
                           var50 = 0;
                        }
                     }
                  }

                  var11 = var12.charAt(var19);
                  break;
               default:
                  var15[var13++] = var58;
                  if ((var19 += var11) < var14) {
                     var11 = var12.charAt(var19);
                     continue label73;
                  }

                  var12 = "6GQ\u000e1<v\rVU\u0007\u001d<g%\u0018\u0010\u0015)KS\u0018\u00138b-VY\u0005\u0012sv(CD\f\u0013/k";
                  var14 = "6GQ\u000e1<v\rVU\u0007\u001d<g%\u0018\u0010\u0015)KS\u0018\u00138b-VY\u0005\u0012sv(CD\f\u0013/k".length();
                  var11 = 17;
                  var19 = -1;
            }

            var10000 = 46;
            ++var19;
            var10001 = var12.substring(var19, var19 + var11);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26950;
      if (d[var3] == null) {
         d[var3] = new Integer((int)(c[var3] ^ var1));
      }

      return d[var3];
   }
}
