package vn.lapro;

import avatar.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

public class GameMidlet extends MIDlet {
   public static String[][][] a_str3;
   public static String[][][] b_str3;
   public static int[][][] a_int3;
   public static final String[][] a_str2;
   public static int a_int;
   public static byte a_byte;
   public static String a_str;
   private static vo a_vo;
   public static GameMidlet a_midlet;
   public static m6 a_m6;
   public static cv a_cv;
   public static Vector a_vec;
   public static Display a_disp;
   public static int b_int;
   public static String b_str;
   public static String c;
   public Thread a_thread;
   private static int V;
   private static final String[] d;

   public GameMidlet() {
      a_midlet = this;
      String[] stringArray = d;
      InputStream inputStream = this.getClass().getResourceAsStream(stringArray[17]);
      StringBuffer stringBuffer = new StringBuffer();
      int n2 = GameMidlet.r();
      try {
         StringBuffer stringBuffer2;
         label18: {
            int n3;
            while ((n3 = inputStream.read()) != -1) {
               try {
                  stringBuffer2 = stringBuffer.append((char)n3);
                  if (n2 == 0) {
                     break label18;
                  }
                  if (n2 != 0) {
                     continue;
                  }
               } catch (Exception exception) {
                  throw new RuntimeException(exception);
               }
               _9.S(new _9[4]);
               break;
            }
            stringBuffer2 = stringBuffer;
         }
         a_byte = Byte.parseByte(stringBuffer2.toString());
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      try {
         if (a_byte == -1) {
            k9.o();
         }
      } catch (Exception exception) {
         throw new RuntimeException(exception);
      }

      stringArray = d;
      InputStream inputStream2 = tn.J(stringArray[14]);
      StringBuffer sb2 = new StringBuffer();
      try {
         StringBuffer object2;
         label19: {
            int n4;
            while ((n4 = inputStream2.read()) != -1) {
               try {
                  object2 = sb2;
                  if (n2 != 0) {
                     object2.append((char)n4);
                     if (n2 != 0) {
                        continue;
                     }
                     break;
                  }
                  break label19;
               } catch (Exception exception) {
                  throw new RuntimeException(exception);
               }
            }
            object2 = sb2;
         }
         a_str = object2.toString();
      } catch (Exception exception) {
      }

      a_vo = new vo();
      a_vo.J();
      a_m6 = new m6();
      a_cv = new cv();
      _0._0_c().P();
      a_vo.sizeChanged(0, 0);
      a_vo.f();
      Display.getDisplay(this).setCurrent((Displayable)a_vo);
      w9.g().m(s9.j());
      stringArray = d;
      String string = tn.R(stringArray[5]);
      try {
         if (string == null || !string.equals(stringArray[7])) {
            k9.T();
         }
      } catch (Exception exception) {
         throw new RuntimeException(exception);
      }
   }

   public void destroyApp(boolean var1) {
      a_midlet.notifyDestroyed();
   }

   public static void a() {
      try {
         a_midlet.destroyApp(true);
      } catch (Exception var1) {
         var1.printStackTrace();
      }
   }

   protected void pauseApp() {
   }

   protected void startApp() {
      (a_disp = Display.getDisplay(this)).setCurrent(a_vo);
   }

   public static void a(String var0, String var1) {
      (new Thread(new ew(var1, var0))).start();
   }

   public static String a_get(String var0) {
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
               } catch (Exception var4) {
                  throw new RuntimeException(var4);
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
         a_midlet.platformRequest(var0);
         a_midlet.notifyDestroyed();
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
      a_str3 = var15;
      b_str3 = new String[][][]{{{var13[18], var13[15]}}};
      a_int3 = new int[][][]{{{19128, 19128}}};
      a_str2 = new String[][]{{var13[13], var13[9]}, {var13[0], var13[1]}};
      a_int = (int)var0;
      a_byte = -1;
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
