package avatar;

public final class h4 {
   public int g;
   public int p;
   public int j;
   public int W;
   public int D;
   public int G;
   public int B;
   public int X;
   public int C;
   public int m;
   public int L;
   public int M;
   public int Z;
   public int N;
   public String[] K;
   private String[] J;
   public String[] T;
   private String[] U;
   public String[] d;
   public byte[] Q;
   public int H;
   public boolean o;
   public boolean w;
   public long V;
   public String[] q;
   public byte[] R;
   private static final String[] h;
   private static long[] a;
   private static Integer[] b;
   private static final long c;

   public h4() {
      super();
      label45: {
         boolean var10000 = _j.R();
         this.H = -1;
         boolean var1 = var10000;
         this.o = false;
         this.w = false;
         String[] var10001 = new String[4];
         String[] var3 = h;
         var10001[0] = var3[7];
         var10001[1] = var3[14];
         var10001[2] = var3[21];
         var10001[3] = var3[25];
         this.q = var10001;
         this.R = new byte[]{4, 7, 0, 2};
         if (vo.m >= vo.N) {
            vo.U = false;
            this.W = vo.m / 6 << 1;
            vo.m -= this.W;
            this.g = 0;
            this.p = vo.m + 4;
            this.W -= 4;
            this.j = vo.N;
            this.D = this.j / 4;
            this.G = this.W / 2;
            this.B = this.g;
            this.X = this.p;
            this.C = this.W / 3;
            this.m = this.j / 4;
            this.L = a(20588, 6408518025965516129L);
            this.M = a(32180, 9008483339755624635L);
            this.Z = a(1087, 1655277981072679223L);
            this.N = a(26183, 2775050442324640590L);
            this.K = new String[]{"-", var3[15], var3[13], "-", var3[1], var3[11], var3[27], var3[0]};
            this.J = new String[]{var3[4], var3[17], var3[18], cx.Ju, var3[28], var3[3], var3[6], cx.J8, var3[23], var3[20], var3[8], "0"};
            this.T = new String[12];
            int var2 = 0;

            String[] var6 = null;
            int var8 = 0;
            String var10002 = null;
            label39: {
               while(var2 < 12) {
                  var6 = this.T;
                  var8 = var2;
                  var10002 = this.J[var2];
                  if (var1) {
                     break label39;
                  }

                  var6[var2] = var10002.toUpperCase();
                  ++var2;
                  if (var1) {
                     break;
                  }
               }

               var6 = this.T;
               var8 = 3;
               var10002 = this.J[3];
            }

            var6[var8] = var10002;
            this.U = new String[]{"1", "2", "3", cx.Ju, "4", "5", "6", cx.J8, "7", "8", "9", "0"};
            this.Q = new byte[]{-6, -1, 0, -7, -3, -2, -4, -5};
            break label45;
         }

         vo.U = true;
         this.j = vo.N / 6 << 1;
         vo.N -= this.j + 1;
         this.p = 1;
         this.W = vo.n.getHeight();
         this.g = vo.N + 4;
         this.j -= 4;
         this.D = this.j / 2;
         this.G = this.W / 4;
         this.B = this.g;
         this.X = this.p;
         this.C = this.W / 4;
         this.m = this.j / 3;
         this.L = a(13739, 8748218685229551783L);
         this.M = a(1087, 1655277981072679223L);
         this.Z = a(18630, 3081149504825470408L);
         this.N = a(1087, 1655277981072679223L);
         var10001 = new String[]{"-", null, null, null, null, null, null, null};
         var3 = h;
         var10001[1] = var3[16];
         var10001[2] = var3[12];
         var10001[3] = var3[15];
         var10001[4] = var3[1];
         var10001[5] = var3[27];
         var10001[6] = "-";
         var10001[7] = var3[11];
         this.K = var10001;
         this.J = new String[]{var3[5], var3[29], var3[22], var3[10], var3[19], var3[24], var3[2], var3[26], var3[9], cx.J8, "0", cx.Ju};
         this.T = new String[12];
         int var4 = 0;

         String[] var7 = null;
         int var10 = 0;
         String var11;
         label26: {
            while(var4 < 11) {
               var7 = this.T;
               var10 = var4;
               var11 = this.J[var4];
               if (var1) {
                  break label26;
               }

               var7[var4] = var11.toUpperCase();
               ++var4;
               if (var1) {
                  break;
               }
            }

            var7 = this.T;
            var10 = 11;
            var11 = this.J[11];
         }

         var7[var10] = var11;
         this.U = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", cx.J8, "0", cx.Ju};
         this.Q = new byte[]{-7, -5, 0, -1, -3, -4, -6, -2};
      }

      this.V = c;
      this.X();
   }

   public static void N() {
      if (vo.O > 0) {
         q5.y.l();
      } else if (dj.k) {
         dj.n().J.r();
      } else {
         if (vo.GB.J != null && vo.GB.J.R.equals(cx.Ju)) {
            vo.GB.J.s.l();
         }

      }
   }

   public void X() {
      switch (q5.i) {
         case 0:
         case 1:
            this.d = this.J;
            return;
         case 2:
            this.d = this.T;
            return;
         case 3:
            this.d = this.U;
         default:
      }
   }

   static {
      int var10 = 0;
      long[] var8 = null;

      String[] var15 = new String[]{
         "OK", // [0]
         "Left", // [1]
         "pqrs7", // [2]
         "jkl5", // [3]
         ".,?!1", // [4]
         ".,?!1", // [5]
         "mno6", // [6]
         "Top", // [7]
         "wxyz9", // [8]
         "wxyz9", // [9]
         "ghi4", // [10]
         "Down", // [11]
         "ABC", // [12]
         "ABC", // [13]
         "Down", // [14]
         "Top", // [15]
         "OK", // [16]
         "abc2", // [17]
         "def3", // [18]
         "jkl5", // [19]
         "tuv8", // [20]
         "Left", // [21]
         "def3", // [22]
         "pqrs7", // [23]
         "mno6", // [24]
         "Right", // [25]
         "tuv8", // [26]
         "Right", // [27]
         "ghi4", // [28]
         "abc2" // [29]
      };
      h = var15;
      long var2 = 7771239913753182672L;
      long[] var8b = new long[6];
      int var5 = 0;
      String var6 = "\u0099Ó\u0080\u009dÁÄ4µ>¥\u0080çU\u0012Qu\u008bÿ<\u008cL°\u0019i\u0014IZB}f¬\u001b";
      int var7 = "\u0099Ó\u0080\u009dÁÄ4µ>¥\u0080çU\u0012Qu\u008bÿ<\u008cL°\u0019i\u0014IZB}f¬\u001b".length();
      int var4 = 0;

      label44:
      while(true) {
         int var28 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var28, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var21 = var8;
         var28 = var5++;
         long var39 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
         byte var48 = -1;

         while(true) {
            long var58 = var39 ^ var2;
            switch (var48) {
               case 0:
                  var21[var28] = var58;
                  if (var4 >= var7) {
                     a = var8;
                     b = new Integer[6];
                     long var0 = 4834971246629250043L;
                     var39 = -4834971246629250044L ^ var0;
                     var28 = -1;
                     c = var39;
                     break label44;
                  }
                  break;
               default:
                  var21[var28] = var58;
                  if (var4 < var7) {
                     continue label44;
                  }

                  var6 = "ÐÿY\u009f³\u0015\u0082\u009d¾ö¾\u009eÙÄ`ã";
                  var7 = "ÐÿY\u009f³\u0015\u0082\u009d¾ö¾\u009eÙÄ`ã".length();
                  var4 = 0;
            }

            var28 = var4;
            var4 += 8;
            var9 = var6.substring(var28, var4).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var21 = var8;
            var28 = var5++;
            var39 = ((long)var9[0] & 255L) << 56 | ((long)var9[1] & 255L) << 48 | ((long)var9[2] & 255L) << 40 | ((long)var9[3] & 255L) << 32 | ((long)var9[4] & 255L) << 24 | ((long)var9[5] & 255L) << 16 | ((long)var9[6] & 255L) << 8 | (long)var9[7] & 255L;
            var48 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25869;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
