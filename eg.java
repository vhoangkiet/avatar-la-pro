import java.util.Hashtable;

public final class eg {
   private static String l;
   public static int L;
   public static int n;
   public static final Hashtable w;
   public static final Hashtable K;
   public static boolean d;
   public static boolean c;
   private static boolean B;
   private static final String[] a;
   private static final long b;

   public static void N(String param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   private static void x(String var0, String var1, String var2) {
      t6 var3 = new t6();
      long var4 = System.currentTimeMillis();

      try {
         String[] var6 = a;
         var3.t(var6[21], var4);
         var3.g(var6[36], var0);
         var3.g(var6[22], var1);
         var3.g(var6[18], var2);
      } catch (kd var8) {
         var8.printStackTrace();
      }

      try {
         String[] var9 = a;
         (new Thread(new ka((new dh(tv.j(var9[9]))).G(var3.toString()), var9[5], var9[35], new l7()))).start();
      } catch (Exception var7) {
      }
   }

   public static void b() {
      B = false;
      if (!c) {
         String[] var4 = a;
         vo.a(var4[30]);
         t6 var0 = new t6();
         long var1 = System.currentTimeMillis();

         try {
            Runtime var3 = Runtime.getRuntime();

            t6 var10000;
            String var10001;
            String var10002;
            label28: {
               try {
                  var0.t(var4[32], var1);
                  var0.t(var4[19], var3.totalMemory() / b);
                  var0.g(var4[4], _z.Q + ":" + _w.c);
                  var10000 = var0;
                  var10001 = var4[0];
                  if (System.getProperty(var4[26]) == null) {
                     var10002 = var4[31];
                     break label28;
                  }
               } catch (kd var5) {
                  throw a(var5);
               }

               var4 = a;
               var10002 = System.getProperty(var4[25]);
            }

            var10000.g(var10001, var10002);
         } catch (kd var6) {
            var6.printStackTrace();
         }

         try {
            var4 = a;
            (new Thread(new ka((new dh(tv.j(var4[2]))).G(var0.toString()), var4[8], var4[24], new vl(var1)))).start();
            return;
         } catch (Exception var7) {
            vo.I(a[23]);
         }
      }

   }

   static {
      String[] var7 = new String[37];
      int var5 = 0;
      String var4 = "D}\u000fkk0EY\u0014\u001d1\u0018ÿb\u007fCở1ſvỎ1\u0017@xốqj\u007f\nkv\u000bkL)sUe\u000f\u0007Bx\u000bkc>Z\u0015Dc\u0001id;RFP\u0000{N3^Q\u007f\u001aKt/R\u000f\\e\u001ao7p\u0018Aa\u0016j#1R@\bUg\u000fkl-vb\u0007Q\u007f\tsd,_\u000f\\e\u001ao7p\u0018Aa\u0016j#1R@\u000bkb\u000fih\u001eApp\u001a~\u0003u\u007f\u0006\u0014\u001d1\u0018ÿb\u007fCở1ſvỎ1\u0017@xốqj\u007f\u0003u\u007f\u0006\tĤòNkeµZ\u00149\u0007Bx\u000bkc>Z\u0007W~@xd>X\u0003\u001a?@\u0006Ĥð\u001e?ì1\u0004@h\u001ez\u0006Yt\u0003p\u007f&\u0004bxẩk\u0004@x\u0003z\u0006U\u007f\u001dhh-\u000ewâNsỚ6\u0017LẲ\u0017?\u007f>\u0016\tSt\u001a^{\u001bV@p\u0015Yx\rmb:S]e\u0007pcqGXp\u001ayb-Z\u0015Yx\rmb:S]e\u0007pcqGXp\u001ayb-Z\t@x\u000bqjqVZy\u0007Q\u007f\tsd,_\rĤòN|Ạ/\u0017Zyểk-w\u001aĤp\u0000x-3ẒM1\nỰ-3^ỳdNkỦ\u007fĦ]Ồ\u00001#\u0004Zd\u0002s\u0004@x\u0003z\n@x\u000bqjqA]t\u001a\u0004bxẩk";
      int var6 = "D}\u000fkk0EY\u0014\u001d1\u0018ÿb\u007fCở1ſvỎ1\u0017@xốqj\u007f\nkv\u000bkL)sUe\u000f\u0007Bx\u000bkc>Z\u0015Dc\u0001id;RFP\u0000{N3^Q\u007f\u001aKt/R\u000f\\e\u001ao7p\u0018Aa\u0016j#1R@\bUg\u000fkl-vb\u0007Q\u007f\tsd,_\u000f\\e\u001ao7p\u0018Aa\u0016j#1R@\u000bkb\u000fih\u001eApp\u001a~\u0003u\u007f\u0006\u0014\u001d1\u0018ÿb\u007fCở1ſvỎ1\u0017@xốqj\u007f\u0003u\u007f\u0006\tĤòNkeµZ\u00149\u0007Bx\u000bkc>Z\u0007W~@xd>X\u0003\u001a?@\u0006Ĥð\u001e?ì1\u0004@h\u001ez\u0006Yt\u0003p\u007f&\u0004bxẩk\u0004@x\u0003z\u0006U\u007f\u001dhh-\u000ewâNsỚ6\u0017LẲ\u0017?\u007f>\u0016\tSt\u001a^{\u001bV@p\u0015Yx\rmb:S]e\u0007pcqGXp\u001ayb-Z\u0015Yx\rmb:S]e\u0007pcqGXp\u001ayb-Z\t@x\u000bqjqVZy\u0007Q\u007f\tsd,_\rĤòN|Ạ/\u0017Zyểk-w\u001aĤp\u0000x-3ẒM1\nỰ-3^ỳdNkỦ\u007fĦ]Ồ\u00001#\u0004Zd\u0002s\u0004@x\u0003z\n@x\u000bqjqA]t\u001a\u0004bxẩk".length();
      char var3 = '\b';
      int var10 = -1;

      label55:
      while(true) {
         byte var10000 = 7;
         ++var10;
         String var10001 = var4.substring(var10, var10 + var3);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var28 = var10001.toCharArray();
               int var10004 = var28.length;
               int var8 = 0;
               byte var31 = var10000;
               var23 = var28;
               int var16 = var10004;
               char[] var40;
               int var10006;
               if (var10004 <= 1) {
                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               } else {
                  var31 = var10000;
                  var16 = var10004;
                  if (var10004 <= var8) {
                     break label50;
                  }

                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               }

               while(true) {
                  int var49 = var40[var10006];
                  switch (var8 % 7) {
                     case 0:
                        var49 = 51;
                        break;
                     case 1:
                        var49 = 22;
                        break;
                     case 2:
                        var49 = 105;
                        break;
                     case 3:
                        var49 = 24;
                        break;
                     case 4:
                        var49 = 10;
                        break;
                     case 5:
                        var49 = 88;
                        break;
                     default:
                        var49 = 48;
                  }

                  var40[var10006] = (char)(var49 ^ var10004 ^ var49);
                  ++var8;
                  if (var31 == 0) {
                     var10006 = var31;
                     var40 = var23;
                     var10004 = var31;
                  } else {
                     if (var16 <= var8) {
                        break;
                     }

                     var40 = var23;
                     var10004 = var31;
                     var10006 = var8;
                  }
               }
            }

            String var39 = new String(var23);
            switch (var10002) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     a = var7;
                     long var0 = 7464896547888194380L;
                     long var26 = 7464896547888195404L ^ var0;
                     boolean var18 = true;
                     b = var26;
                     l = a[6];
                     w = new Hashtable();
                     K = new Hashtable();
                     d = true;
                     return;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label55;
                  }

                  var4 = "uB*H~\u001bAgW=\bwV9^K\u0004jh";
                  var6 = "uB*H~\u001bAgW=\bwV9^K\u0004jh".length();
                  var3 = '\n';
                  var10 = -1;
            }

            var10000 = 53;
            ++var10;
            var10001 = var4.substring(var10, var10 + var3);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
