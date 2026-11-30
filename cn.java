public final class cn {
   public int u = a(7763, 3329708922790644794L);
   public int k = a(4840, 2259940771702472834L);
   public int J = a(8576, 8019034579261993960L);
   private long e;
   public boolean H;
   public boolean A;
   public boolean S = true;
   public static final tq[] I;
   public static final tq[] P;
   public static final tq[] i;
   private static final int[] p;
   private static final int[] r;
   private static final int[] N;
   private static final String[] a;
   private static final long[] b;
   private static final Integer[] c;

   public final void Z(int var1) {
      if (var1 >= 0 && var1 < p.length) {
         this.J = p[var1];
      }

   }

   public final int e() {
      for(int var1 = 0; var1 < p.length; ++var1) {
         if (this.J == p[var1]) {
            return var1;
         }
      }

      return 0;
   }

   public final void U(int var1) {
      if (var1 >= 0 && var1 < r.length) {
         this.k = r[var1];
      } else {
         this.k = -1;
      }
   }

   public final int X() {
      boolean var1 = _j.R();
      int var2 = 0;

      int var10000;
      while(true) {
         if (var2 < r.length) {
            var10000 = this.k;
            if (var1) {
               break;
            }

            if (var10000 == r[var2]) {
               return var2;
            }

            ++var2;
            if (!var1) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return var10000;
   }

   public final void i(int var1) {
      if (var1 >= 0 && var1 < N.length) {
         this.u = N[var1];
      }

   }

   public final int j() {
      boolean var1 = _j.c();
      int var2 = 0;

      int var10000;
      while(true) {
         if (var2 < N.length) {
            var10000 = this.u;
            if (!var1) {
               break;
            }

            if (var10000 == N[var2]) {
               return var2;
            }

            ++var2;
            if (var1) {
               continue;
            }
         }

         var10000 = 0;
         break;
      }

      return var10000;
   }

   public static cn y() {
      String[] var2 = a;
      String var0;
      if ((var0 = qm.P(var2[15])) != null) {
         try {
            t6 var4 = new t6(var0);
            cn var1;
            (var1 = new cn()).u = var4.O(var2[11]);
            var1.k = var4.O(var2[14]);
            var1.J = var4.O(var2[6]);
            var1.e = var4.f(var2[13]);
            var1.H = var4.G(var2[9]);
            var1.A = var4.G(var2[12]);
            var1.S = var4.G(var2[4]);
            return var1;
         } catch (kd var3) {
         }
      }

      return new cn();
   }

   public final void r() {
      try {
         t6 var1;
         t6 var10000 = var1 = new t6();
         String[] var2 = a;
         var10000.t(var2[2], (long)this.u).t(var2[8], (long)this.k).t(var2[7], (long)this.J).t(var2[3], this.e).g(var2[5], this.H).g(var2[1], this.A).g(var2[10], this.S);
         qm.N(var2[0], var1.toString());
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   static {
      String[] var13 = new String[16];
      int var11 = 0;
      String var10 = "\"!gcBg\u007f*.}l\r-;GnqhT-)yds`\u0006&)}\u007fT`\u000f0!ynNa|(\f}jpk~ \u000f-;U~ikR11@b~ou0\u0010-;_nxtI!$xdjBy7 \u000b\"!gctjw\u001e'zn\u000b\"!gctjw\u001e'zn\f\"!gctjw\u0016'pBy\u0010-;_nxtI!$xdjBy7 \u000f-;U~ikR11@b~ou0\u0006&)}\u007fT`\r-;GnqhT-)yds`\u000f0!ynNa|(\f}jpk~ ";
      int var12 = "\"!gcBg\u007f*.}l\r-;GnqhT-)yds`\u0006&)}\u007fT`\u000f0!ynNa|(\f}jpk~ \u000f-;U~ikR11@b~ou0\u0010-;_nxtI!$xdjBy7 \u000b\"!gctjw\u001e'zn\u000b\"!gctjw\u001e'zn\f\"!gctjw\u0016'pBy\u0010-;_nxtI!$xdjBy7 \u000f-;U~ikR11@b~ou0\u0006&)}\u007fT`\r-;GnqhT-)yds`\u000f0!ynNa|(\f}jpk~ ".length();
      char var9 = 11;
      int var16 = -1;

      label64:
      while(true) {
         byte var10000 = 64;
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
                        var57 = 4;
                        break;
                     case 1:
                        var57 = 8;
                        break;
                     case 2:
                        var57 = 84;
                        break;
                     case 3:
                        var57 = 75;
                        break;
                     case 4:
                        var57 = 93;
                        break;
                     case 5:
                        var57 = 68;
                        break;
                     default:
                        var57 = 80;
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
                     long var0 = 5548694647000334168L;
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "/-þ{\u008bìÌ¿.×Ç½µòr¢º\u0002ýhg/~`";
                     int var5 = "/-þ{\u008bìÌ¿.×Ç½µòr¢º\u0002ýhg/~`".length();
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
                     c = new Integer[3];
                     I = new tq[]{new tq(396, 95), new tq(396, 119), new tq(396, 143), new tq(396, 167), new tq(84, 95), new tq(84, 119), new tq(84, 143), new tq(84, 167)};
                     P = new tq[]{new tq(84, 71), new tq(84, 95), new tq(84, 119), new tq(372, 71), new tq(372, 95), new tq(372, 119), new tq(468, 71), new tq(468, 95), new tq(468, 119), new tq(756, 71), new tq(756, 95), new tq(756, 119)};
                     i = new tq[]{new tq(228, 95), new tq(228, 119), new tq(228, 143), new tq(420, 95), new tq(420, 119), new tq(420, 143)};
                     p = new int[]{14, 15, 16};
                     r = new int[]{-1, 442, 445, 446};
                     N = new int[]{443, 447, 448};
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

                  var10 = "LO\t\r\u001a\u0004\u0019xI\u001e,\u0017\u000bLO\t\r,\t\u0011D@\u0013\u0002";
                  var12 = "LO\t\r\u001a\u0004\u0019xI\u001e,\u0017\u000bLO\t\r,\t\u0011D@\u0013\u0002".length();
                  var9 = '\f';
                  var16 = -1;
            }

            var10000 = 46;
            ++var16;
            var10001 = var10.substring(var16, var16 + var9);
            var10002 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4712;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }
}
