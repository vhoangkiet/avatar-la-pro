import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;

public final class ka implements Runnable {
   private final String u;
   private final q4 B;
   private final String q;
   private final String r;
   private static final String[] a;

   public ka(String var1, String var2, String var3, q4 var4) {
      this.B = var4;
      this.q = var1;
      this.u = var2;
      this.r = var3;
   }

   public final void run() {
      HttpConnection var2 = null;
      DataOutputStream var3 = null;
      boolean var10000 = _j.c();
      DataInputStream var4 = null;
      boolean var1 = var10000;
      boolean var12 = false;

      label82: {
         try {
            var12 = true;
            String var6 = this.u;
            HttpConnection var7;
            HttpConnection var27 = var7 = (HttpConnection)Connector.open(var6, 3);
            String[] var8 = a;
            var27.setRequestProperty(var8[1], var8[9]);
            var7.setRequestProperty(var8[5], var8[4]);
            var7.setRequestProperty(var8[0], this.r);
            int var5 = this.q.getBytes(var8[7]).length;
            var7.setRequestProperty(var8[2], String.valueOf(var5));
            var7.setRequestMethod(var8[8]);
            var2 = var7;
            (var3 = var7.openDataOutputStream()).write(this.q.getBytes(var8[3]));
            if (var7.getResponseCode() == 200) {
               var4 = var7.openDataInputStream();
               DataInputStream var18 = var4;
               ByteArrayOutputStream var19 = new ByteArrayOutputStream();

               while(true) {
                  if ((var5 = var18.read()) != -1) {
                     try {
                        var19.write(var5);
                        if (!var1) {
                           var12 = false;
                           return;
                        }

                        if (var1) {
                           continue;
                        }
                     } catch (Exception var13) {
                        throw a(var13);
                     }
                  }

                  byte[] var10002 = var19.toByteArray();
                  var8 = a;
                  String var17 = new String(var10002, var8[3]);
                  k(var19);
                  this.B.T(var17);
                  var12 = false;
                  break label82;
               }
            }

            q4 var28 = this.B;
            (new StringBuffer()).append(a[6]).append(var7.getResponseCode()).toString();
            var28.J();
            var12 = false;
            break label82;
         } catch (Exception var14) {
            q4 var26 = this.B;
            var14.getMessage();
            var26.J();
            var12 = false;
         } finally {
            if (var12) {
               k(var3);
               k(var4);
               k(var2);
            }
         }

         k(var3);
         k(var4);
         k(var2);
         return;
      }

      k(var3);
      k(var4);
      k(var2);
   }

   private static void k(Object param0) {
      // $FF: Couldn't be decompiled
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "3\u000f\u0004\u0012oZD\n\u001d\u0013\r(sIU7\u0013\r\u000e\u001d\u0013\r2sDUs\u0010\u0006(q^I\u0005\u000b(%k.\u001f?\f\u0013*\u007fI@*\u0015\f(9@R1\u0012XfuB@,\u000f\u00062+_U8Q[\f\u001d\u0013\r2sDUs(\u001a6s\f\u0016(7\u00166oS,\u0013\u0011|6\u0005\u000b(%k.";
      int var4 = "3\u000f\u0004\u0012oZD\n\u001d\u0013\r(sIU7\u0013\r\u000e\u001d\u0013\r2sDUs\u0010\u0006(q^I\u0005\u000b(%k.\u001f?\f\u0013*\u007fI@*\u0015\f(9@R1\u0012XfuB@,\u000f\u00062+_U8Q[\f\u001d\u0013\r2sDUs(\u001a6s\f\u0016(7\u00166oS,\u0013\u0011|6\u0005\u000b(%k.".length();
      char var1 = 7;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 59;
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
                        var45 = 101;
                        break;
                     case 1:
                        var45 = 71;
                        break;
                     case 2:
                        var45 = 88;
                        break;
                     case 3:
                        var45 = 125;
                        break;
                     case 4:
                        var45 = 45;
                        break;
                     case 5:
                        var45 = 17;
                        break;
                     default:
                        var45 = 26;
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

                  var2 = "mPSq\nVzeUX(.Tie";
                  var4 = "mPSq\nVzeUX(.Tie".length();
                  var1 = 4;
                  var8 = -1;
            }

            var10000 = 88;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
