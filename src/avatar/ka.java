package avatar;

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

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "msgType", // [0]
         "Connection", // [1]
         "Content-length", // [2]
         "UTF-8", // [3]
         "application/json; charset=utf-8", // [4]
         "Content-Type", // [5]
         "HTTP Error: ", // [6]
         "UTF-8", // [7]
         "POST", // [8]
         "keep-alive" // [9]
      };
      a = var5;
   }
}
