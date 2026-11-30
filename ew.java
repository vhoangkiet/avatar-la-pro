import javax.microedition.io.Connector;
import javax.wireless.messaging.MessageConnection;
import javax.wireless.messaging.TextMessage;

public final class ew implements Runnable {
   private final String p;
   private final String i;
   private static final String c;

   public ew(String var1, String var2) {
      this.p = var1;
      this.i = var2;
   }

   public final void run() {
      try {
         MessageConnection var1;
         TextMessage var2;
         (var2 = (TextMessage)(var1 = (MessageConnection)Connector.open(this.p)).newMessage(c)).setAddress(this.p);
         var2.setPayloadText(this.i);
         var1.send(var2);
         vo.I(cx.s);
      } catch (Exception var3) {
         vo.I(cx.GF);
      }
   }

   static {
      char[] var10003 = "PmR'".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 74;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 74;
         var10006 = var0;
      } else {
         var6 = 74;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            c = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 74;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 110;
               break;
            case 1:
               var22 = 66;
               break;
            case 2:
               var22 = 96;
               break;
            case 3:
               var22 = 25;
               break;
            case 4:
               var22 = 56;
               break;
            case 5:
               var22 = 39;
               break;
            default:
               var22 = 36;
         }

         var10005[var10006] = (char)(var22 ^ var10004 ^ var22);
         ++var0;
         if (var6 == 0) {
            var10006 = var6;
            var10005 = var10002;
            var10004 = var6;
         } else {
            if (var1 <= var0) {
               String var12 = new String(var10002);
               var1 = -1;
               c = var12;
               return;
            }

            var10005 = var10002;
            var10004 = var6;
            var10006 = var0;
         }
      }
   }
}
