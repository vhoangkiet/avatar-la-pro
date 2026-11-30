package vn.lapro;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public class GameMidlet extends MIDlet {
   public static String[][][] a;
   public static String[][][] b;
   public static int[][][] a;
   public static final String[][] a;
   public static int a;
   public static byte a;
   public static String a;
   private static .vo a;
   public static GameMidlet a;
   public static .m6 a;
   public static .cv a;
   public static Vector a;
   public static Display a;
   public static int b;
   public static String b;
   public static String c;
   public Thread a;
   private static int V;
   private static final String[] d;

   public GameMidlet() {
      // $FF: Couldn't be decompiled
   }

   public void destroyApp(boolean var1) {
      a.notifyDestroyed();
   }

   public static void a() {
      try {
         a.destroyApp(true);
      } catch (Exception var1) {
         var1.printStackTrace();
      }
   }

   protected void pauseApp() {
   }

   protected void startApp() {
      (a = Display.getDisplay(this)).setCurrent(a);
   }

   public static void a(String var0, String var1) {
      (new Thread(new .ew(var1, var0))).start();
   }

   public static String a(String var0) {
      try {
         HttpConnection var6;
         HttpConnection var10000 = var6 = (HttpConnection)Connector.open(var0);
         String[] var3 = d;
         var10000.setRequestMethod(var3[10]);
         var6.setRequestProperty(var3[3], var3[2]);
         var6.setRequestProperty(var3[4], var3[11]);
         if (var6.getResponseCode() != 200) {
            return null;
         } else {
            InputStream var7 = var6.openInputStream();
            ByteArrayOutputStream var1 = new ByteArrayOutputStream();

            while(true) {
               int var2;
               int var9 = var2 = var7.read();

               try {
                  if (var9 == -1) {
                     break;
                  }

                  var1.write(var2);
               } catch (IOException var4) {
                  throw a((Exception)var4);
               }
            }

            String var8 = new String(var1.toByteArray(), d[16]);
            var1.close();
            return var8;
         }
      } catch (IOException var5) {
         return null;
      }
   }

   public static void a(String var0) {
      try {
         a.platformRequest(var0);
         a.notifyDestroyed();
      } catch (ConnectionNotFoundException var1) {
         var1.printStackTrace();
      }
   }

   static {
      String[] var9 = new String[19];
      int var7 = 0;
      String var6 = "1@E\u0015Y]\u0003-QP\b\f\u0010EwW^\bL\u0001^/]A\u0016L\u0013Z8@P\u0017\n\u001cX<FUWM\u0006T-01@E\u0015Y]\u0003-F^\u0006\u000b\u001dE=]U\n\r\u0015\u0002,G\u001e\u0016\u0011\u0004E)G\u001e\u0004\u0015\u0013X8FX\u000b\u0017\u0017^\u0006w\u001f\u0011\u001b\u0006\u0013v\u001bE\u0000\u001b\u0006a0ZX(\u0002\u0002\f)XP\f\r\f\u001a[_\u0011\u0006\u001cXt`H\u0015\u0006\n\u001a[_\u000b\u0006\u0011X0[_\u00068BP\u0011\u0002\u0000\r\u0001A\u00116\fRh0QDE(\u000b\u0005\u0015ua7,\u0011\r\\P\u000b\u000bR|1[\u0011!\n\u0017Yy\u007fH+1@E\u0015Y]\u0003-F^\u0006\u000b\u001dE=]U\n\r\u0015\u0002,G\u001e\u0016\u0011\u0004E)G\u001e\u0004\u0015\u0013X8Fn&M\u0006T-\u0003\u001eqe\u0005:X^\u0016\u0006\u0011\r\\P\u000b\u000bR|1[\u0011-\f\u0013ByyH%1@E\u0015Y]\u0003-QP\b\f\u0010EwW^\bL\u0001^/]A\u0016L\u0013Z8@P\u0017Q\\X!@\nvUV\u0000\r\u0006\u0002-LE\u000eh\u0005\u0003KQC\u001fw\f\u0004KRB\u001d\u0005\f`wH[";
      int var8 = "1@E\u0015Y]\u0003-QP\b\f\u0010EwW^\bL\u0001^/]A\u0016L\u0013Z8@P\u0017\n\u001cX<FUWM\u0006T-01@E\u0015Y]\u0003-F^\u0006\u000b\u001dE=]U\n\r\u0015\u0002,G\u001e\u0016\u0011\u0004E)G\u001e\u0004\u0015\u0013X8FX\u000b\u0017\u0017^\u0006w\u001f\u0011\u001b\u0006\u0013v\u001bE\u0000\u001b\u0006a0ZX(\u0002\u0002\f)XP\f\r\f\u001a[_\u0011\u0006\u001cXt`H\u0015\u0006\n\u001a[_\u000b\u0006\u0011X0[_\u00068BP\u0011\u0002\u0000\r\u0001A\u00116\fRh0QDE(\u000b\u0005\u0015ua7,\u0011\r\\P\u000b\u000bR|1[\u0011!\n\u0017Yy\u007fH+1@E\u0015Y]\u0003-F^\u0006\u000b\u001dE=]U\n\r\u0015\u0002,G\u001e\u0016\u0011\u0004E)G\u001e\u0004\u0015\u0013X8Fn&M\u0006T-\u0003\u001eqe\u0005:X^\u0016\u0006\u0011\r\\P\u000b\u000bR|1[\u0011-\f\u0013ByyH%1@E\u0015Y]\u0003-QP\b\f\u0010EwW^\bL\u0001^/]A\u0016L\u0013Z8@P\u0017Q\\X!@\nvUV\u0000\r\u0006\u0002-LE\u000eh\u0005\u0003KQC\u001fw\f\u0004KRB\u001d\u0005\f`wH[".length();
      char var5 = '+';
      int var12 = -1;
      E(40);

      label55:
      while(true) {
         byte var10000 = 3;
         ++var12;
         String var10001 = var6.substring(var12, var12 + var5);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var32 = var10001.toCharArray();
               int var10004 = var32.length;
               int var10 = 0;
               byte var35 = var10000;
               var27 = var32;
               int var20 = var10004;
               char[] var45;
               int var10006;
               if (var10004 <= 1) {
                  var45 = var32;
                  var10004 = var10000;
                  var10006 = var10;
               } else {
                  var35 = var10000;
                  var20 = var10004;
                  if (var10004 <= var10) {
                     break label50;
                  }

                  var45 = var32;
                  var10004 = var10000;
                  var10006 = var10;
               }

               while(true) {
                  int var55 = var45[var10006];
                  switch (var10 % 7) {
                     case 0:
                        var55 = 90;
                        break;
                     case 1:
                        var55 = 55;
                        break;
                     case 2:
                        var55 = 50;
                        break;
                     case 3:
                        var55 = 102;
                        break;
                     case 4:
                        var55 = 96;
                        break;
                     case 5:
                        var55 = 113;
                        break;
                     default:
                        var55 = 47;
                  }

                  var45[var10006] = (char)(var55 ^ var10004 ^ var55);
                  ++var10;
                  if (var35 == 0) {
                     var10006 = var35;
                     var45 = var27;
                     var10004 = var35;
                  } else {
                     if (var20 <= var10) {
                        break;
                     }

                     var45 = var27;
                     var10004 = var35;
                     var10006 = var10;
                  }
               }
            }

            String var44 = new String(var27);
            switch (var10002) {
               case 0:
                  var9[var7++] = var44;
                  if ((var12 += var5) >= var8) {
                     d = var9;
                     long var2 = 8366034171078363199L;
                     long var30 = 800444911192623159L ^ var2;
                     boolean var22 = true;
                     long var0 = var30;
                     String[][][] var15 = new String[1][][];
                     String[][] var37 = new String[1][];
                     String[] var52 = new String[3];
                     String[] var13 = d;
                     var52[0] = var13[6];
                     var52[1] = var13[12];
                     var52[2] = var13[8];
                     var37[0] = var52;
                     var15[0] = var37;
                     a = var15;
                     b = new String[][][]{{{var13[18], var13[15]}}};
                     a = new int[][][]{{{19128, 19128}}};
                     a = new String[][]{{var13[13], var13[9]}, {var13[0], var13[1]}};
                     a = (int)var0;
                     a = -1;
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var44;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label55;
                  }

                  var6 = "hZ]\u0014\u000b\u0005V\"X\u0001\u000f\u0005\u0018\u000ev\u001b\u001dUO]\u0001i\u0012\u001aUL\\\u0000";
                  var8 = "hZ]\u0014\u000b\u0005V\"X\u0001\u000f\u0005\u0018\u000ev\u001b\u001dUO]\u0001i\u0012\u001aUL\\\u0000".length();
                  var5 = '\r';
                  var12 = -1;
            }

            var10000 = 29;
            ++var12;
            var10001 = var6.substring(var12, var12 + var5);
            var10002 = 0;
         }
      }
   }

   public static void E(int var0) {
      V = var0;
   }

   public static int r() {
      return V;
   }

   public static int j() {
      int var0 = r();
      return var0 == 0 ? 122 : 0;
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
