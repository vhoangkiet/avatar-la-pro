public final class v implements hm {
   private static final String[] a;

   public final void l() {
      String[] var4 = a;
      _b var1;
      (var1 = _b.v(var4[3])).y(var4[14], var4[5], 50, 1000, 50, _h.Q, var4[9], (hm)null);
      var1.r(var4[13], var4[0], new String[]{var4[2], var4[7], var4[8]}, _h.mt, new v6(this, var1));
      var1.Y(var4[10], var4[6], _h.d, (hm)null);
      var1.Y(var4[11], var4[4], _h.m, (hm)null);
      var1.C(var4[1]).s(_h.mt == 0);
      String var3 = a[12];
      var1.c = var3;
      er var5 = new er(this, var1);
      var1.l = var5;
      var1.y();
   }

   static {
      String[] var5 = new String[15];
      int var3 = 0;
      String var2 = "j\u001adj\u0010Q\u0014|\tj\u001adj\u001cP\u0017u\u000f\u0005(Jj÷>\u000fZ\u008ad$Ōẉ\u00049\u001bxe$\u001e\u0003Ỉ\bt\u000buW-W\u001ej\n}\u000fae$i\u0018|\u000fa\tj\u001adj\u001cP\u0017u\u000f\nW\rẦq}P\u0018p\u0080c\nM\u001ftẻ3\u001e\u0004ô\u0004e\u0002t\u0019\b^\u0099n$,K\u0011`\u000bJẻ-hỺPPh\u001fl}\u000eĉ\u0089-hǭKPz\u008ad$Ōẉ\u0004";
      int var4 = "j\u001adj\u0010Q\u0014|\tj\u001adj\u001cP\u0017u\u000f\u0005(Jj÷>\u000fZ\u008ad$Ōẉ\u00049\u001bxe$\u001e\u0003Ỉ\bt\u000buW-W\u001ej\n}\u000fae$i\u0018|\u000fa\tj\u001adj\u001cP\u0017u\u000f\nW\rẦq}P\u0018p\u0080c\nM\u001ftẻ3\u001e\u0004ô\u0004e\u0002t\u0019\b^\u0099n$,K\u0011`\u000bJẻ-hỺPPh\u001fl}\u000eĉ\u0089-hǭKPz\u008ad$Ōẉ\u0004".length();
      char var1 = '\b';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 80;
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
                        var45 = 73;
                        break;
                     case 1:
                        var45 = 58;
                        break;
                     case 2:
                        var45 = 93;
                        break;
                     case 3:
                        var45 = 84;
                        break;
                     case 4:
                        var45 = 13;
                        break;
                     case 5:
                        var45 = 110;
                        break;
                     default:
                        var45 = 32;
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

                  var2 = ".vỆPĸẓ$\u001ck\u0018\t\u0005){\u0015\u0011P";
                  var4 = ".vỆPĸẓ$\u001ck\u0018\t\u0005){\u0015\u0011P".length();
                  var1 = 11;
                  var8 = -1;
            }

            var10000 = 36;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
