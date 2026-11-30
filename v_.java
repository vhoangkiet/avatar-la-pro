public class v_ implements hm {
   private static final String[] a;

   v_(kn var1) {
   }

   public final void l() {
      vo.I(mp.Z[5]);
   }

   private v_() {
   }

   public static void U(s9 param0, hj param1) {
      // $FF: Couldn't be decompiled
   }

   public static void X(String var0) {
      boolean var1 = _j.R();
      int var2 = 0;

      while(var2 < to.e.Q.size()) {
         t6 var3;
         t6 var10000 = var3 = to.e.V(var2);
         String[] var8 = a;
         qk var4 = var10000.V(var8[0]);
         boolean var5 = true;
         int var6 = 0;

         label33: {
            while(true) {
               if (var6 < var4.Q.size()) {
                  String var11 = var0.toLowerCase();
                  if (var1) {
                     break;
                  }

                  if (var11.indexOf(var4.P(var6).toLowerCase()) == -1) {
                     var5 = false;
                  }

                  ++var6;
                  if (!var1) {
                     continue;
                  }
               }

               if (!var5) {
                  break label33;
               }

               StringBuffer var12 = new StringBuffer();
               var8 = a;
               var12.append(var8[17]).append(var0).toString();
               break;
            }

            var8 = a;
            var3.k(var8[6], var3.O(var8[13]) + 1);
            var3.g(var8[18], b(var0));
         }

         ++var2;
         if (var1) {
            break;
         }
      }

   }

   public static String b(String var0) {
      char[] var4 = var0.toCharArray();
      StringBuffer var1 = new StringBuffer();
      boolean var2 = false;

      for(int var3 = 0; var3 < var4.length; ++var3) {
         if (var4[var3] == ' ') {
            if (var2) {
               break;
            }

            var1.delete(0, var1.length());
         } else {
            if (var4[var3] >= '0' && var4[var3] <= '9' || var4[var3] == '/') {
               var1.append(var4[var3]);
            }

            if (var4[var3] == '/') {
               var2 = true;
            }
         }
      }

      return var1.toString();
   }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      String[] var5 = new String[19];
      int var3 = 0;
      String var2 = "jTT' \u001ch\u0004ċÏN4\nn]À=-Neî[G\u0018ċÖ\u00001,ốh:]Ì=-NrrÕN;e%ohWY\u0014wỞN4e\fầt\u0015ı°e\fçt\u0015ıǣẦ\r%XẔNs&\u009d&w@ự=e\foấ[\u0000;©\u0000n:AIỬ5NhỵT\u00008-\u009ah}\n\u0006t@M1 \u001c$j]ẃ:e\rõ:CÉs&\u008cs:VÁs(ểv:ĤợsŔǞụy\u0015C±0Neû\u001bIPR% \u001cHuAI0 &gtQL67@n{[D? N\u0003iTI\u0013j\\Ns.\u0006òtR\u00000-\u0083hr\u0015X²&\nK@A*e\u001aử:Aị\u000bt]ẍ#e\u0003å:EI=\u0006t@M1 \u001c\u0003rẊT w@AsŔǞụy\u0015MẊ1NpsßNs.\u0007k:VƐǲ+\t&bTN;\rj\\Ns&\u0006ët]\u0000+¤\r";
      int var4 = "jTT' \u001ch\u0004ċÏN4\nn]À=-Neî[G\u0018ċÖ\u00001,ốh:]Ì=-NrrÕN;e%ohWY\u0014wỞN4e\fầt\u0015ı°e\fçt\u0015ıǣẦ\r%XẔNs&\u009d&w@ự=e\foấ[\u0000;©\u0000n:AIỬ5NhỵT\u00008-\u009ah}\n\u0006t@M1 \u001c$j]ẃ:e\rõ:CÉs&\u008cs:VÁs(ểv:ĤợsŔǞụy\u0015C±0Neû\u001bIPR% \u001cHuAI0 &gtQL67@n{[D? N\u0003iTI\u0013j\\Ns.\u0006òtR\u00000-\u0083hr\u0015X²&\nK@A*e\u001aử:Aị\u000bt]ẍ#e\u0003å:EI=\u0006t@M1 \u001c\u0003rẊT w@AsŔǞụy\u0015MẊ1NpsßNs.\u0007k:VƐǲ+\t&bTN;\rj\\Ns&\u0006ët]\u0000+¤\r".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 73;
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
                        var45 = 83;
                        break;
                     case 1:
                        var45 = 124;
                        break;
                     case 2:
                        var45 = 105;
                        break;
                     case 3:
                        var45 = 26;
                        break;
                     case 4:
                        var45 = 12;
                        break;
                     case 5:
                        var45 = 39;
                        break;
                     default:
                        var45 = 79;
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
                     a = var5;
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

                  var2 = "ag}\u0004\u001a8Q\tce\u0005\u0018)\u0015Gig\t\u00158\u000f\t\u0007Jif\u000e\u00028G";
                  var4 = "ag}\u0004\u001a8Q\tce\u0005\u0018)\u0015Gig\t\u00158\u000f\t\u0007Jif\u000e\u00028G".length();
                  var1 = 22;
                  var8 = -1;
            }

            var10000 = 122;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
