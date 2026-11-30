import java.util.Hashtable;

final class vl implements q4 {
   private final long D;
   private static final String[] a;

   vl(long var1) {
      this.D = var1;
   }

   public final void T(String var1) {
      boolean var2 = _j.R();

      try {
         String[] var6 = a;
         t6 var9;
         if ((var9 = new t6((new dh(tv.j(var6[10]))).H(var1))).f(var6[2]) != this.D) {
            vo.I(var6[6]);
         } else {
            var6 = a;
            qk var3 = var9.V(var6[11]);
            int var4 = 0;

            while(var4 < var3.Q.size()) {
               Hashtable var10000 = eg.w;
               t6 var10003 = var3.V(var4);
               var6 = a;
               var10000.put(new String(eh.O(var10003.Q(var6[8])), var6[3]), var3.V(var4).Q(var6[1]));
               ++var4;
               if (var2) {
                  break;
               }
            }

            var6 = a;
            qk var11 = var9.V(var6[9]);
            int var10 = 0;

            while(true) {
               if (var10 < var11.Q.size()) {
                  try {
                     eg.K.put(new String(eh.O(var11.V(var10).Q(a[5])), a[7]), new String(eh.O(var11.V(var10).Q(a[0])), a[7]));
                     if (var2) {
                        break;
                     }

                     ++var10;
                     if (!var2) {
                        continue;
                     }
                  } catch (Exception var7) {
                     throw a(var7);
                  }
               }

               eg.c = true;
               vo.I(a[12]);
               break;
            }

         }
      } catch (Exception var8) {
         var8.printStackTrace();
      }
   }

   public final void J() {
      vo.I(a[4]);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[13];
      int var3 = 0;
      String var2 = "\u001bS\u000e\u001aV~\u0006\u001bS\u000e\u001aV~\u0004\u000eT\u0010\b\u0005/i;@\u000b*1Ẃ\tM]ờ?ZI\u0015ỈG,4ớT]\u0005Ðuv\u0011TẾ\u0000\u0013x$\u001b\u001d\u0011ỌZ,?\u0014I\u0018\u001f]i\"\b\u000bH\u0018\u001eGe9\u0014\u000e9Î]\u0001Ụev\u0002ẞ\u0004MAmw\u0005/i;@\u000b\b\u000bH\u0018\u001eGe9\u0014\u0007\fT\u0018\u0019]m;\n%Z\u0018\u0019rz\u0012\u001bI\u001c";
      int var4 = "\u001bS\u000e\u001aV~\u0006\u001bS\u000e\u001aV~\u0004\u000eT\u0010\b\u0005/i;@\u000b*1Ẃ\tM]ờ?ZI\u0015ỈG,4ớT]\u0005Ðuv\u0011TẾ\u0000\u0013x$\u001b\u001d\u0011ỌZ,?\u0014I\u0018\u001f]i\"\b\u000bH\u0018\u001eGe9\u0014\u000e9Î]\u0001Ụev\u0002ẞ\u0004MAmw\u0005/i;@\u000b\b\u000bH\u0018\u001eGe9\u0014\u0007\fT\u0018\u0019]m;\n%Z\u0018\u0019rz\u0012\u001bI\u001c".length();
      char var1 = 6;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 41;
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
                        var45 = 20;
                        break;
                     case 2:
                        var45 = 84;
                        break;
                     case 3:
                        var45 = 68;
                        break;
                     case 4:
                        var45 = 26;
                        break;
                     case 5:
                        var45 = 37;
                        break;
                     default:
                        var45 = 127;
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

                  var2 = "C\u000fF]\u0006#b\u001bĶ\u0082\u0001]Ị)*^\u000eOVO4ụ\u0006\rHỶ\u001apiÒAFX\u008e?";
                  var4 = "C\u000fF]\u0006#b\u001bĶ\u0082\u0001]Ị)*^\u000eOVO4ụ\u0006\rHỶ\u001apiÒAFX\u008e?".length();
                  var1 = 7;
                  var8 = -1;
            }

            var10000 = 117;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
