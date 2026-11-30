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
      c = "text";
                     return;
   }
}
