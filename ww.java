import vn.lapro.GameMidlet;

public final class ww {
   private static final int[] X;
   private static final int[] p;
   private static final boolean[] u;
   private static final int[] L;
   private final r g;
   private final wa W = wa.Y();
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   public ww(r var1) {
      this.g = var1;
   }

   public final void y() {
      if (this.W.w) {
         cn var2;
         if ((var2 = dr.u()).k == -1) {
            this.W.w = false;
         } else {
            String[] var4 = a;
            h_.I(var4[1]);
            B();
            Thread.sleep(a(27055, 7985451517409229150L));
            this.R(var2);
            h_.I(var4[11]);
            Thread.sleep(a(23347, 6030956844661296075L));
            this.W.w = false;
            this.L();
         }
      }

      if (this.W.X) {
         B();
         Thread.sleep(a(28701, 6410431649306566881L));
         cn var5 = dr.u();

         for(int var3 = 0; var3 < 50; ++var3) {
            Thread.sleep(a(22192, 7795384725822588493L));
            sj.V().i(var5.u, 1);
         }

         Thread.sleep(a(25190, 4525690459094577821L));
         this.W.X = false;
         this.L();
      }

      if (this.W.U) {
         this.g();
      }

   }

   public final void L() {
      // $FF: Couldn't be decompiled
   }

   private static void B() {
      sr.S().B(13, -1);
      if (!qz.Z(13, a(15182, 6769245128500947900L))) {
         if (m9.r != -1) {
            qz.N();
         }

         _w.S().o = 1;
         sa.r().D(9);
         if (!qz.Z(13, a(32227, 2879379782998060310L))) {
            qz.N();
         }
      }

   }

   private void g() {
      if (m9.r != 13) {
         B();
         Thread.sleep(a(28701, 6410431649306566881L));
      }

      String[] var4 = a;
      h_.I(var4[3]);
      cn var1 = dr.u();
      int var2 = GameMidlet.a.kQ[2] + GameMidlet.a.k5;
      int var3 = GameMidlet.a.kQ[0];
      if (var1.J == 15) {
         if (var3 < 12000) {
            vo.I(var4[6]);
            this.g.A(false);
         }

         sj.V().i(459, 1);
      } else if (var1.J == 16) {
         if (var2 < 2) {
            var4 = a;
            vo.I(var4[12]);
            this.g.A(false);
         }

         sj.V().i(460, 2);
      }

      h_.I(a[9]);
      Thread.sleep(a(25190, 4525690459094577821L));
      this.W.U = false;
      this.L();
   }

   private void R(cn var1) {
      int var2 = var1.k;
      int var3 = 0;

      int var10000;
      while(true) {
         if (var3 >= X.length) {
            var10000 = -1;
            break;
         }

         if (X[var3] == var2) {
            var10000 = var3;
            break;
         }

         ++var3;
      }

      var2 = var10000;
      if (var10000 != -1) {
         var3 = GameMidlet.a.kQ[2] + GameMidlet.a.k5;
         int var4 = GameMidlet.a.kQ[0];
         if (!(u[var2] ? var3 >= p[var2] : var4 >= p[var2])) {
            String var8;
            if (u[var2]) {
               String[] var5 = a;
               var8 = var5[13];
            } else {
               var8 = a[14];
            }

            vo.I(var8);
            this.g.A(false);
         }

         sj.V().i(var1.k, L[var2]);
      }
   }

   static {
      String[] var13 = new String[15];
      int var11 = 0;
      String var10 = "CẰUįẲ3;7,\u0000_K>ỻya\u0016Ü\u001e\u0012ć(US\u001e<|tỦ\u001b\u001e\b¿)7/\u009d\u001f\u001eCẰUįẲ3;75\u0099SK>4Ềa\u001bYẸ4|g)\u008c\u001e\u0003Ế,9o\rZ4\u0014\u001e\u001d´|t£\u0000\u001e\b¼\u0019B/\u0006K\u001b-3e5\u0010ZK;5d)\u001cP\f}1v1O\u001e\nQ4\u0019RK\r0v\"\u0010!\\)\u0081P\f}ōỰa\rKKŌẟ7,\u0000_K+µ7\"\u0097KK>½7-\u0086]J\u0014CẰUįẲ3;7%\u008cP\f}?Ằ/U]\u0089(\"\\)\u0081P\f}?å/U]\u0003Ẋ|y&ẦWG}ōv/\u0012\u001eźẈ57*\u001dKEs\u0013F4\u0014GK1ỽ~a\u0016VẼ}?õ4U]\u008aWC¡\u001c\u001e\u000053Ẵ/U]Ẍ<|uỠ\u001b\u001e\b5ǬvaŤĽ\u0005:||¼UZẠ>477Ẑ\u001e\n((xa\u0016Ü\u001e}?öa\u001bÔ\u0005}7\u007fµ\u001bYK)4Ổa\u0006ồK9ẹy&U]\u0003Ẵ?7/ŶP\f}2÷8T\u0013F4\u0014GK1ỽ~a\u0016VẼ}?õ4U]\u008a$\\)\u0081P\f}ōỰa\u0019ƎẈ3;7ŐẶ\u001e\u0006(=77\u009c\u001e\b¿)7\"\u0094\u001e\u0006Ự,6";
      int var12 = "CẰUįẲ3;7,\u0000_K>ỻya\u0016Ü\u001e\u0012ć(US\u001e<|tỦ\u001b\u001e\b¿)7/\u009d\u001f\u001eCẰUįẲ3;75\u0099SK>4Ềa\u001bYẸ4|g)\u008c\u001e\u0003Ế,9o\rZ4\u0014\u001e\u001d´|t£\u0000\u001e\b¼\u0019B/\u0006K\u001b-3e5\u0010ZK;5d)\u001cP\f}1v1O\u001e\nQ4\u0019RK\r0v\"\u0010!\\)\u0081P\f}ōỰa\rKKŌẟ7,\u0000_K+µ7\"\u0097KK>½7-\u0086]J\u0014CẰUįẲ3;7%\u008cP\f}?Ằ/U]\u0089(\"\\)\u0081P\f}?å/U]\u0003Ẋ|y&ẦWG}ōv/\u0012\u001eźẈ57*\u001dKEs\u0013F4\u0014GK1ỽ~a\u0016VẼ}?õ4U]\u008aWC¡\u001c\u001e\u000053Ẵ/U]Ẍ<|uỠ\u001b\u001e\b5ǬvaŤĽ\u0005:||¼UZẠ>477Ẑ\u001e\n((xa\u0016Ü\u001e}?öa\u001bÔ\u0005}7\u007fµ\u001bYK)4Ổa\u0006ồK9ẹy&U]\u0003Ẵ?7/ŶP\f}2÷8T\u0013F4\u0014GK1ỽ~a\u0016VẼ}?õ4U]\u008a$\\)\u0081P\f}ōỰa\u0019ƎẈ3;7ŐẶ\u001e\u0006(=77\u009c\u001e\b¿)7\"\u0094\u001e\u0006Ự,6".length();
      char var9 = 19;
      int var17 = -1;

      label73:
      while(true) {
         byte var10000 = 52;
         ++var17;
         String var10001 = var10.substring(var17, var17 + var9);
         byte var10002 = -1;

         while(true) {
            label68: {
               char[] var39 = var10001.toCharArray();
               int var10004 = var39.length;
               int var14 = 0;
               byte var42 = var10000;
               var33 = var39;
               int var24 = var10004;
               char[] var55;
               int var10006;
               if (var10004 <= 1) {
                  var55 = var39;
                  var10004 = var10000;
                  var10006 = var14;
               } else {
                  var42 = var10000;
                  var24 = var10004;
                  if (var10004 <= var14) {
                     break label68;
                  }

                  var55 = var39;
                  var10004 = var10000;
                  var10006 = var14;
               }

               while(true) {
                  int var64 = var55[var10006];
                  switch (var14 % 7) {
                     case 0:
                        var64 = 35;
                        break;
                     case 1:
                        var64 = 117;
                        break;
                     case 2:
                        var64 = 65;
                        break;
                     case 3:
                        var64 = 10;
                        break;
                     case 4:
                        var64 = 95;
                        break;
                     case 5:
                        var64 = 105;
                        break;
                     default:
                        var64 = 104;
                  }

                  var55[var10006] = (char)(var64 ^ var10004 ^ var64);
                  ++var14;
                  if (var42 == 0) {
                     var10006 = var42;
                     var55 = var33;
                     var10004 = var42;
                  } else {
                     if (var24 <= var14) {
                        break;
                     }

                     var55 = var33;
                     var10004 = var42;
                     var10006 = var14;
                  }
               }
            }

            String var52 = new String(var33);
            switch (var10002) {
               case 0:
                  var13[var11++] = var52;
                  if ((var17 += var9) >= var12) {
                     a = var13;
                     long var0 = 7861353379445954510L;
                     long[] var6 = new long[15];
                     int var3 = 0;
                     String var4 = "S×XAÂ\u0005£÷z\u0084¡þ®ÑôDD¸[·3õ\u0017ô>«`t®\u000e\u001a¡$\u0012à|c-Szm\u007f\u0018\u0006Àeã\u0088\u00017æ$m\u0098\u0011\u009d5ïN Rg´ÇCã\u0017\u0015\né\u008cë0è\u0013«\u0002fÛb\u0003Ë&çùö\u00adx:'å\u001f(©&,\u0017\u009a+8òËM²";
                     int var5 = "S×XAÂ\u0005£÷z\u0084¡þ®ÑôDD¸[·3õ\u0017ô>«`t®\u000e\u001a¡$\u0012à|c-Szm\u007f\u0018\u0006Àeã\u0088\u00017æ$m\u0098\u0011\u009d5ïN Rg´ÇCã\u0017\u0015\né\u008cë0è\u0013«\u0002fÛb\u0003Ë&çùö\u00adx:'å\u001f(©&,\u0017\u009a+8òËM²".length();
                     int var2 = 0;

                     label44:
                     while(true) {
                        int var26 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                        long[] var19 = var6;
                        var26 = var3++;
                        long var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while(true) {
                           long var54 = var36 ^ var0;
                           switch (var44) {
                              case 0:
                                 var19[var26] = var54;
                                 if (var2 >= var5) {
                                    b = var6;
                                    c = new Long[15];
                                    X = new int[]{442, 445, 446};
                                    p = new int[]{12000, 30, 110};
                                    u = new boolean[]{false, true, true};
                                    L = new int[]{1, 2, 2};
                                    return;
                                 }
                                 break;
                              default:
                                 var19[var26] = var54;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u00020Ù2\u0092ÐÆ\u0099Jì¿\u0097`»\u001dÈ";
                                 var5 = "\u00020Ù2\u0092ÐÆ\u0099Jì¿\u0097`»\u001dÈ".length();
                                 var2 = 0;
                           }

                           var26 = var2;
                           var2 += 8;
                           var7 = var4.substring(var26, var2).getBytes("ISO-8859-1");
                           var19 = var6;
                           var26 = var3++;
                           var36 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var9 = var10.charAt(var17);
                  break;
               default:
                  var13[var11++] = var52;
                  if ((var17 += var9) < var12) {
                     var9 = var10.charAt(var17);
                     continue label73;
                  }

                  var10 = "*ƀủ!}\fN\u0094^$>oÍ\r\u008bD%oQDÙ\bW$;rữ\r\u000bEeoyẋCFSæ:$>E$,èB\r\u0017Eåo÷X\fF{l»tK\r\u0012XệowYLFSả!:OÏ\u0013";
                  var12 = "*ƀủ!}\fN\u0094^$>oÍ\r\u008bD%oQDÙ\bW$;rữ\r\u000bEeoyẋCFSæ:$>E$,èB\r\u0017Eåo÷X\fF{l»tK\r\u0012XệowYLFSả!:OÏ\u0013".length();
                  var9 = '\'';
                  var17 = -1;
            }

            var10000 = 69;
            ++var17;
            var10001 = var10.substring(var17, var17 + var9);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 4347) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
