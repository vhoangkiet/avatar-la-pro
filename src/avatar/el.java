package avatar;

import java.io.IOException;

public class el {
   private final v0 x = w9.g();
   protected hj R;
   private static final String a;

   protected final void z(int var1) {
      try {
         this.R.r.writeInt(var1);
      } catch (IOException var3) {
      }
   }

   protected final void P(int var1) {
      try {
         this.R.r.writeByte(var1);
      } catch (IOException var3) {
      }
   }

   protected final void R(int var1) {
      try {
         this.R.r.writeShort(var1);
      } catch (IOException var3) {
      }
   }

   public final void H(String var1) {
      try {
         this.R.r.writeUTF(var1);
      } catch (IOException var3) {
      }
   }

   public final void U() {
      this.x.C(this.R);
      hj var1 = this.R;

      try {
         try {
            if (var1.A != null) {
               var1.A.close();
            }
         } catch (IOException var2) {
            throw a(var2);
         }

         if (var1.r != null) {
            var1.r.close();
         }
      } catch (IOException var3) {
      }
   }

   public final void W(byte var1) {
      if (var1 != -97 && var1 != -98 && var1 != 54 && var1 != 55 && var1 != -80 && var1 != 51 && var1 != 53 && var1 != 57) {
         (new StringBuffer()).append(a).append(var1).toString();
      }

      this.R = new hj(var1);
   }

   private static RuntimeException a(IOException var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      a = "sendcmd=";
   }
}
