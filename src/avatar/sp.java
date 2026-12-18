package avatar;

public final class sp extends sz {
   private int f;
   private int E;
   private int M;
   private int T;
   private final int[] R = new int[16];
   private int Z;
   private static long[] a;
   private static Integer[] b;

   public sp() {
      this.T();
   }

   public final int e() {
      return 16;
   }

   public final void I(byte[] var1, int var2) {
      this.R[this.Z++] = var1[var2] & 255 | (var1[var2 + 1] & 255) << 8 | (var1[var2 + 2] & 255) << 16 | (var1[var2 + 3] & 255) << 24;
      if (this.Z == 16) {
         this.y();
      }

   }

   public final void x(long var1) {
      if (this.Z > 14) {
         this.y();
      }

      this.R[14] = (int)var1;
      this.R[15] = (int)(var1 >>> 32);
   }

   private static void d(int var0, byte[] var1, int var2) {
      var1[var2] = (byte)var0;
      var1[var2 + 1] = (byte)(var0 >>> 8);
      var1[var2 + 2] = (byte)(var0 >>> 16);
      var1[var2 + 3] = (byte)(var0 >> 24);
   }

   public final int r(byte[] var1, int var2) {
      this.d();
      d(this.f, var1, 0);
      d(this.E, var1, 4);
      d(this.M, var1, 8);
      d(this.T, var1, 12);
      this.T();
      return 16;
   }

   public final void T() {
      super.T();
      this.f = a(3319, 3516377631025501580L);
      this.E = a(83, 5389214975912253742L);
      boolean var10000 = _j.R();
      this.M = a(10211, 6034980588249824934L);
      this.T = a(29420, 3637273732786318258L);
      this.Z = 0;
      boolean var1 = var10000;
      int var2 = 0;

      while(var2 != this.R.length) {
         this.R[var2] = 0;
         ++var2;
         if (var1) {
            break;
         }
      }

   }

   private static int r(int var0, int var1) {
      return var0 << var1 | var0 >>> 32 - var1;
   }

   private static int D(int var0, int var1, int var2) {
      return var0 & var1 | ~var0 & var2;
   }

   private static int i(int var0, int var1, int var2) {
      return var0 & var2 | var1 & ~var2;
   }

   private static int L(int var0, int var1, int var2) {
      return var1 ^ (var0 | ~var2);
   }

   public final void y() {
      int var2 = this.f;
      int var3 = this.E;
      int var4 = this.M;
      int var5 = this.T;
      boolean var10000 = _j.c();
      var2 = r(var2 + D(var3, var4, var5) + this.R[0] + a(23914, 6223132202411213840L), 7) + var3;
      var5 = r(var5 + D(var2, var3, var4) + this.R[1] + a(19046, 9035437732133098258L), 12) + var2;
      var4 = r(var4 + D(var5, var2, var3) + this.R[2] + a(3436, 6755427972053406762L), 17) + var5;
      var3 = r(var3 + D(var4, var5, var2) + this.R[3] + a(25873, 3965220338106465360L), 22) + var4;
      var2 = r(var2 + D(var3, var4, var5) + this.R[4] + a(25825, 8962002436380261795L), 7) + var3;
      var5 = r(var5 + D(var2, var3, var4) + this.R[5] + a(2765, 3936172502037533609L), 12) + var2;
      var4 = r(var4 + D(var5, var2, var3) + this.R[6] + a(4342, 4918902283902192017L), 17) + var5;
      var3 = r(var3 + D(var4, var5, var2) + this.R[7] + a(26096, 475827255921540241L), 22) + var4;
      var2 = r(var2 + D(var3, var4, var5) + this.R[8] + a(13575, 1177895584752446576L), 7) + var3;
      var5 = r(var5 + D(var2, var3, var4) + this.R[9] + a(5737, 5675777386329837340L), 12) + var2;
      var4 = r(var4 + D(var5, var2, var3) + this.R[10] + a(21152, 2510010520098753535L), 17) + var5;
      var3 = r(var3 + D(var4, var5, var2) + this.R[11] + a(3211, 1602996192223434200L), 22) + var4;
      var2 = r(var2 + D(var3, var4, var5) + this.R[12] + a(14553, 3297401270084477369L), 7) + var3;
      var5 = r(var5 + D(var2, var3, var4) + this.R[13] + a(29980, 1346023115174702191L), 12) + var2;
      var4 = r(var4 + D(var5, var2, var3) + this.R[14] + a(21055, 8410661790749018961L), 17) + var5;
      var3 = r(var3 + D(var4, var5, var2) + this.R[15] + a(9118, 3685903842476964564L), 22) + var4;
      var2 = r(var2 + i(var3, var4, var5) + this.R[1] + a(10604, 1434719308147732496L), 5) + var3;
      var5 = r(var5 + i(var2, var3, var4) + this.R[6] + a(16876, 4703877409668290694L), 9) + var2;
      var4 = r(var4 + i(var5, var2, var3) + this.R[11] + a(31616, 1204735577002959563L), 14) + var5;
      var3 = r(var3 + i(var4, var5, var2) + this.R[0] + a(7081, 4916442815144231595L), 20) + var4;
      var2 = r(var2 + i(var3, var4, var5) + this.R[5] + a(27095, 673714103673155768L), 5) + var3;
      var5 = r(var5 + i(var2, var3, var4) + this.R[10] + a(29331, 6476554063556963291L), 9) + var2;
      var4 = r(var4 + i(var5, var2, var3) + this.R[15] + a(32169, 1465761172955522216L), 14) + var5;
      var3 = r(var3 + i(var4, var5, var2) + this.R[4] + a(29370, 8660208387347999734L), 20) + var4;
      var2 = r(var2 + i(var3, var4, var5) + this.R[9] + a(4081, 5492485224225248919L), 5) + var3;
      var5 = r(var5 + i(var2, var3, var4) + this.R[14] + a(25924, 8633709890859367424L), 9) + var2;
      var4 = r(var4 + i(var5, var2, var3) + this.R[3] + a(22356, 6435098731956948514L), 14) + var5;
      var3 = r(var3 + i(var4, var5, var2) + this.R[8] + a(4972, 6641147461693835797L), 20) + var4;
      var2 = r(var2 + i(var3, var4, var5) + this.R[13] + a(14211, 5438482042624945888L), 5) + var3;
      var5 = r(var5 + i(var2, var3, var4) + this.R[2] + a(32155, 4133703928534951166L), 9) + var2;
      var4 = r(var4 + i(var5, var2, var3) + this.R[7] + a(17228, 2341820013432265243L), 14) + var5;
      var3 = r(var3 + i(var4, var5, var2) + this.R[12] + a(27340, 4199929547167167410L), 20) + var4;
      var2 = r(var2 + (var3 ^ var4 ^ var5) + this.R[5] + a(21787, 3747094086855511147L), 4) + var3;
      var5 = r(var5 + (var2 ^ var3 ^ var4) + this.R[8] + a(12235, 7464330239709918877L), 11) + var2;
      var4 = r(var4 + (var5 ^ var2 ^ var3) + this.R[11] + a(16156, 3643118296301872756L), 16) + var5;
      var3 = r(var3 + (var4 ^ var5 ^ var2) + this.R[14] + a(12063, 1980428148837725774L), 23) + var4;
      var2 = r(var2 + (var3 ^ var4 ^ var5) + this.R[1] + a(26909, 4286936436982313037L), 4) + var3;
      var5 = r(var5 + (var2 ^ var3 ^ var4) + this.R[4] + a(18956, 3685044550834213717L), 11) + var2;
      var4 = r(var4 + (var5 ^ var2 ^ var3) + this.R[7] + a(14910, 3433071374172988221L), 16) + var5;
      var3 = r(var3 + (var4 ^ var5 ^ var2) + this.R[10] + a(11922, 5296271611095594951L), 23) + var4;
      var2 = r(var2 + (var3 ^ var4 ^ var5) + this.R[13] + a(2836, 990181876294324812L), 4) + var3;
      var5 = r(var5 + (var2 ^ var3 ^ var4) + this.R[0] + a(7636, 2805454145793852628L), 11) + var2;
      var4 = r(var4 + (var5 ^ var2 ^ var3) + this.R[3] + a(13321, 7876204008431988039L), 16) + var5;
      var3 = r(var3 + (var4 ^ var5 ^ var2) + this.R[6] + a(25110, 970099464666184514L), 23) + var4;
      var2 = r(var2 + (var3 ^ var4 ^ var5) + this.R[9] + a(1502, 5640748182352141465L), 4) + var3;
      var5 = r(var5 + (var2 ^ var3 ^ var4) + this.R[12] + a(29054, 4221029593300396053L), 11) + var2;
      var4 = r(var4 + (var5 ^ var2 ^ var3) + this.R[15] + a(10642, 2035654258402472155L), 16) + var5;
      var3 = r(var3 + (var4 ^ var5 ^ var2) + this.R[2] + a(30414, 8992966912771223444L), 23) + var4;
      var2 = r(var2 + (var4 ^ (var3 | ~var5)) + this.R[0] + a(30166, 2665542532354829462L), 6) + var3;
      var5 = r(var5 + (var3 ^ (var2 | ~var4)) + this.R[7] + a(3849, 7100458735238452854L), 10) + var2;
      var4 = r(var4 + L(var5, var2, var3) + this.R[14] + a(2358, 6787346530058047595L), 15) + var5;
      var3 = r(var3 + L(var4, var5, var2) + this.R[5] + a(2413, 3903056372844105760L), 21) + var4;
      boolean var1 = var10000;
      var2 = r(var2 + L(var3, var4, var5) + this.R[12] + a(12826, 8424762128056953707L), 6) + var3;
      var5 = r(var5 + L(var2, var3, var4) + this.R[3] + a(4871, 1482616752964471397L), 10) + var2;
      var4 = r(var4 + L(var5, var2, var3) + this.R[10] + a(20536, 1817464198739511636L), 15) + var5;
      var3 = r(var3 + L(var4, var5, var2) + this.R[1] + a(2685, 2969100530724967206L), 21) + var4;
      var2 = r(var2 + L(var3, var4, var5) + this.R[8] + a(20721, 6028673090194229635L), 6) + var3;
      var5 = r(var5 + L(var2, var3, var4) + this.R[15] + a(24640, 5515949770909448489L), 10) + var2;
      var4 = r(var4 + L(var5, var2, var3) + this.R[6] + a(15221, 9047108915843965464L), 15) + var5;
      var3 = r(var3 + L(var4, var5, var2) + this.R[13] + a(28997, 5628960169972066314L), 21) + var4;
      var2 = r(var2 + L(var3, var4, var5) + this.R[4] + a(22910, 1054478001025368098L), 6) + var3;
      var5 = r(var5 + L(var2, var3, var4) + this.R[11] + a(31562, 4309367707273257522L), 10) + var2;
      var4 = r(var4 + L(var5, var2, var3) + this.R[2] + a(32121, 1969887320567571514L), 15) + var5;
      var3 = r(var3 + L(var4, var5, var2) + this.R[9] + a(8163, 4261880251909047985L), 21) + var4;
      this.f += var2;
      this.E += var3;
      this.M += var4;
      this.T += var5;
      this.Z = 0;
      var2 = 0;

      while(var2 != this.R.length) {
         this.R[var2] = 0;
         ++var2;
         if (!var1) {
            _9.S(new _9[1]);
            break;
         }
      }

   }

   static {
      long var0 = 5995389772241708882L;
      long[] var6 = new long[68];
      int var3 = 0;
      String var4 = "\u0011\u0095\u0086ÅOT\u0011Ó~ü×æå§U^\nÐ@^í:\u0095ì\u0099ºï@*çi\u0080Í·\u0088\u0013\u0085)kò\u00adÏ\u0087äg¡C£\u0018¶AÎõÂÅ\n'6`ôa?Ü\u0084\u009eNÇ¹U\u00ad\u001fÈx\fËÕþØ\u0015§Çëpö\u0082Okq\u0005^¥?äÒØÚ.Î<\r\u0094sÞùr.¨¶¡\u008dº\u0090Ã\u001fX!Ý[\u0017Kú'|\u009fG\u0015·l\t·BL\u001cîå4±ËÊkq¶rr7\u001c\u001bMÇ7)\u00108h[®éÆ½[5zýHË\u0092ÿ\u0090\u0091K\u0010O\u000f\u0016gNYê¤\u001a3\u0093,å¾Ò\u0010\u0013`ËA\u0015ñ\u001a\u0005å\u0081·i¥þÒ¯oÌG\u009e£×§´\u0097BR»®ËÃÔb\u001flËØ²Ï\u0083y§\u007f·\u001c1é²\u0006éÞ\u0018\u0096\u009embô@y\u0014\u009e-Z iå½\u0099òC\u0097)0u\u0099à·®\u0002JÂÍ\u000ba¥\u0002\u0086ûG\u001e\u009aNÂÕ\u0088F~Ò¤\u0097É\u0010\u00020\\Ü\u0093hÐ!Àl@\u0085\u009cü#.ÒÓà\u0006càT\u0006s«wÉfrÑ\u008cíÄ&QµV¢n\u0013fW\u0096yÌ\u0094®nÉ Û¢¸\u009bE,\u00064\u0018+à\u0004Ã.èõ\u0013ÎÇ·\u0093óÀ¯M\u0088¯\u008d\u0092³¯Î\u0016]F^B\u0002wÉjN\u001a{ÜQO\u009b\u001a\u0091º®hî,µ8)\u0090\u009e\u0088°\u0081½\"ÞÕú¨ pþM}R{ßÒ\u0015\u0000îQ\u0013úèµ}Öèsd÷&\u000eïå3\\_áÎe\u000e!\u0095IÃ\u00164¯:(îX\u0091ßÁK×ÊL\u0013G:e>¹\u0017þ\u001f¹ªËáÖí\u001bÏ7UA°¬ÑseÎ³\u0091ìÚuéÀ\u0098j<Û&ÓîÀ\u0095õ´o«\u0016¬î2 \u0016¯nQ\u0094åÏ\u000f\u009b\u009cMijýbS";
      int var5 = "\u0011\u0095\u0086ÅOT\u0011Ó~ü×æå§U^\nÐ@^í:\u0095ì\u0099ºï@*çi\u0080Í·\u0088\u0013\u0085)kò\u00adÏ\u0087äg¡C£\u0018¶AÎõÂÅ\n'6`ôa?Ü\u0084\u009eNÇ¹U\u00ad\u001fÈx\fËÕþØ\u0015§Çëpö\u0082Okq\u0005^¥?äÒØÚ.Î<\r\u0094sÞùr.¨¶¡\u008dº\u0090Ã\u001fX!Ý[\u0017Kú'|\u009fG\u0015·l\t·BL\u001cîå4±ËÊkq¶rr7\u001c\u001bMÇ7)\u00108h[®éÆ½[5zýHË\u0092ÿ\u0090\u0091K\u0010O\u000f\u0016gNYê¤\u001a3\u0093,å¾Ò\u0010\u0013`ËA\u0015ñ\u001a\u0005å\u0081·i¥þÒ¯oÌG\u009e£×§´\u0097BR»®ËÃÔb\u001flËØ²Ï\u0083y§\u007f·\u001c1é²\u0006éÞ\u0018\u0096\u009embô@y\u0014\u009e-Z iå½\u0099òC\u0097)0u\u0099à·®\u0002JÂÍ\u000ba¥\u0002\u0086ûG\u001e\u009aNÂÕ\u0088F~Ò¤\u0097É\u0010\u00020\\Ü\u0093hÐ!Àl@\u0085\u009cü#.ÒÓà\u0006càT\u0006s«wÉfrÑ\u008cíÄ&QµV¢n\u0013fW\u0096yÌ\u0094®nÉ Û¢¸\u009bE,\u00064\u0018+à\u0004Ã.èõ\u0013ÎÇ·\u0093óÀ¯M\u0088¯\u008d\u0092³¯Î\u0016]F^B\u0002wÉjN\u001a{ÜQO\u009b\u001a\u0091º®hî,µ8)\u0090\u009e\u0088°\u0081½\"ÞÕú¨ pþM}R{ßÒ\u0015\u0000îQ\u0013úèµ}Öèsd÷&\u000eïå3\\_áÎe\u000e!\u0095IÃ\u00164¯:(îX\u0091ßÁK×ÊL\u0013G:e>¹\u0017þ\u001f¹ªËáÖí\u001bÏ7UA°¬ÑseÎ³\u0091ìÚuéÀ\u0098j<Û&ÓîÀ\u0095õ´o«\u0016¬î2 \u0016¯nQ\u0094åÏ\u000f\u009b\u009cMijýbS".length();
      int var2 = 0;

      label20:
      while (var2 < var5 || a == null) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var10003 = -1;

         while(true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[68];
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "t\u0092\u000f\t/I%{\u001a×ýFËk\u0084|";
                  var5 = "t\u0092\u000f\t/I%{\u001a×ýFËk\u0084|".length();
                  var2 = 0;
            }

            if (var2 >= var5) {
               break;
            }
            var10001 = var2;
            var2 += 8;
            var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6467;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
