public class qz implements hm {
   private final short u;
   private static final String a;
   private static final long[] b;
   private static final Long[] c;

   public qz(short var1) {
      this.u = var1;
   }

   public final void l() {
      _z.C().h();
      _h.W().Z(vo.GB, this.u);
   }

   private qz() {
   }

   public static boolean Z(int var0, long var1) {
      // $FF: Couldn't be decompiled
   }

   public static void D(int var0, long var1) {
      try {
         if (!Z(var0, a(23040, 3059013626250391011L))) {
            N();
         }

      } catch (RuntimeException var3) {
         throw a(var3);
      }
   }

   public static void J(int var0, long var1) {
      try {
         if (!Z(var0, var1)) {
            throw new InterruptedException();
         }
      } catch (RuntimeException var3) {
         throw a(var3);
      }
   }

   public static void N() {
      s9.j().X();
      throw new RuntimeException(a);
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   static {
      char[] var10003 = "m1Z6\u000e\u007fWm1Z6\u0010\u0005 \u0000L+F~\u0004*\u0007J ".toCharArray();
      int var10004 = var10003.length;
      int var8 = 0;
      byte var25 = 80;
      char[] var10002 = var10003;
      int var16 = var10004;
      char[] var29;
      byte var37;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var29 = var10003;
         var10005 = var8;
         var37 = var10003[var8];
         var10007 = 80;
         var10006 = (char)var37;
         switch (var8 % 7) {
            case 0:
               var37 = 3;
               break;
            case 1:
               var37 = 95;
               break;
            case 2:
               var37 = 52;
               break;
            case 3:
               var37 = 88;
               break;
            case 4:
               var37 = 96;
               break;
            case 5:
               var37 = 17;
               break;
            default:
               var37 = 57;
         }
      } else {
         var25 = 80;
         var16 = var10004;
         if (var10004 <= var8) {
            String var34 = new String(var10003);
            var16 = -1;
            a = var34;
            long var9 = 1657867362560478261L;
            long[] var14 = new long[2];
            int var11 = 0;
            String var12 = "=r!:\u0095\u009a\u008b¶P\u0086ú\u0017ó÷Í\u0005";
            int var13 = "=r!:\u0095\u009a\u008b¶P\u0086ú\u0017ó÷Í\u0005".length();
            int var10 = 0;

            do {
               var16 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var16, var10).getBytes("ISO-8859-1");
               var16 = var11++;
               long var35 = (((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L) ^ var9;
               boolean var28 = true;
               var14[var16] = var35;
            } while(var10 < var13);

            b = var14;
            c = new Long[2];
            return;
         }

         var29 = var10003;
         var10005 = var8;
         var37 = var10003[var8];
         var10007 = 80;
         var10006 = (char)var37;
         switch (var8 % 7) {
            case 0:
               var37 = 3;
               break;
            case 1:
               var37 = 95;
               break;
            case 2:
               var37 = 52;
               break;
            case 3:
               var37 = 88;
               break;
            case 4:
               var37 = 96;
               break;
            case 5:
               var37 = 17;
               break;
            default:
               var37 = 57;
         }
      }

      while(true) {
         var29[var10005] = (char)(var10006 ^ var10007 ^ var37);
         ++var8;
         if (var25 == 0) {
            var29 = var10002;
            var10005 = var25;
            var37 = var10002[var25];
            var10007 = var25;
            var10006 = (char)var37;
            switch (var8 % 7) {
               case 0:
                  var37 = 3;
                  break;
               case 1:
                  var37 = 95;
                  break;
               case 2:
                  var37 = 52;
                  break;
               case 3:
                  var37 = 88;
                  break;
               case 4:
                  var37 = 96;
                  break;
               case 5:
                  var37 = 17;
                  break;
               default:
                  var37 = 57;
            }
         } else {
            if (var16 <= var8) {
               String var32 = new String(var10002);
               var16 = -1;
               a = var32;
               long var0 = 1657867362560478261L;
               long[] var6 = new long[2];
               int var3 = 0;
               String var4 = "=r!:\u0095\u009a\u008b¶P\u0086ú\u0017ó÷Í\u0005";
               int var5 = "=r!:\u0095\u009a\u008b¶P\u0086ú\u0017ó÷Í\u0005".length();
               int var2 = 0;

               do {
                  var16 = var2;
                  var2 += 8;
                  byte[] var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
                  var16 = var3++;
                  long var33 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                  boolean var27 = true;
                  var6[var16] = var33;
               } while(var2 < var5);

               b = var6;
               c = new Long[2];
               return;
            }

            var29 = var10002;
            var10005 = var8;
            var37 = var10002[var8];
            var10007 = var25;
            var10006 = (char)var37;
            switch (var8 % 7) {
               case 0:
                  var37 = 3;
                  break;
               case 1:
                  var37 = 95;
                  break;
               case 2:
                  var37 = 52;
                  break;
               case 3:
                  var37 = 88;
                  break;
               case 4:
                  var37 = 96;
                  break;
               case 5:
                  var37 = 17;
                  break;
               default:
                  var37 = 57;
            }
         }
      }
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 14307) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
