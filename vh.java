import vn.lapro.GameMidlet;

public final class vh implements q4 {
   private final hm O;
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   public vh(hm var1) {
      this.O = var1;
   }

   public final void T(String var1) {
      boolean var2 = _j.R();

      try {
         String[] var3 = a;
         t6 var6;
         t6 var10000 = var6 = new t6((new dh(var3[1])).H(var1));

         try {
            if (var10000.O(var3[2]) == 1) {
               vo.J.v.M(var6.Q(var3[0]));
               Thread.sleep(a(7464, 2525810531376432810L));
               this.O.l();
               if (!var2) {
                  return;
               }
            }
         } catch (Exception var4) {
            throw a(var4);
         }

         GameMidlet.a.kz = true;
         Thread.sleep(a(21977, 7495274215943229018L));
         vo.I(var6.Q(a[3]));
      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }

   public final void J() {
      vo.I(a[4]);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var13 = new String[5];
      int var11 = 0;
      String var10 = "\u0012\u001e\u0000E_!  \u001aJ>k^.\u0018<N6re\u0003'7\u00052@W\u001e(\u0004-9Aw\u0018s\u0003(\u0017S\u0006\u0002\u000b\u0011EI:";
      int var12 = "\u0012\u001e\u0000E_!  \u001aJ>k^.\u0018<N6re\u0003'7\u00052@W\u001e(\u0004-9Aw\u0018s\u0003(\u0017S\u0006\u0002\u000b\u0011EI:".length();
      char var9 = 7;
      int var16 = -1;

      label64:
      while(true) {
         byte var10000 = 111;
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
                        var57 = 30;
                        break;
                     case 1:
                        var57 = 16;
                        break;
                     case 2:
                        var57 = 31;
                        break;
                     case 3:
                        var57 = 94;
                        break;
                     case 4:
                        var57 = 83;
                        break;
                     case 5:
                        var57 = 38;
                        break;
                     default:
                        var57 = 46;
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
                     a = var13;
                     long var0 = 2537994634531695055L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "K<T\u009cVk,-\u00005¿ç\u009d¹äÝ";
                     int var5 = "K<T\u009cVk,-\u00005¿ç\u009d¹äÝ".length();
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

                     b = var6;
                     c = new Long[2];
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

                  var10 = "\u0014\u0012\u000bJU&,\u001d2\u001f\u008cWSa=\u0011ẴXUẑ8i\u001dẘXU]Ẇ<Y\u0014\u0019I@\"!\u0018";
                  var12 = "\u0014\u0012\u000bJU&,\u001d2\u001f\u008cWSa=\u0011ẴXUẑ8i\u001dẘXU]Ẇ<Y\u0014\u0019I@\"!\u0018".length();
                  var9 = 7;
                  var16 = -1;
            }

            var10000 = 103;
            ++var16;
            var10001 = var10.substring(var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 7043) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
