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
      String[] var9 = new String[]{
         "http://teamobi.com/srvips/avatarinterd2.txt", // [0]
         "http://trochoididong.us/srvips/avatarinter_C.txt", // [1]
         "//textMiniMap plain", // [2]
         "Content-Type", // [3]
         "Connection", // [4]
         "avatar", // [5]
         "Xu So Dieu Ky", // [6]
         "LAPRO", // [7]
         "Thanh Pho Dieu Ky", // [8]
         "http://trochoididong.us/srvips/avatar_C.txt", // [9]
         "GET", // [10]
         "close", // [11]
         "Thanh Pho Hoan My", // [12]
         "http://teamobi.com/srvips/avatar2.txt", // [13]
         "/agent.txt", // [14]
         "112.213.85.101", // [15]
         "UTF-8", // [16]
         "/provider.txt", // [17]
         "112.213.85.102" // [18]
      };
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
