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

   private static IOException a(IOException var0) {
      return var0;
   }

   static {
      char[] var10003 = "xd\u001fz0>p6".toCharArray();
      int var10004 = var10003.length;
      int var0 = 0;
      byte var6 = 124;
      char[] var10002 = var10003;
      int var1 = var10004;
      char[] var10005;
      int var10006;
      if (var10004 <= 1) {
         var10005 = var10003;
         var10004 = 124;
         var10006 = var0;
      } else {
         var6 = 124;
         var1 = var10004;
         if (var10004 <= var0) {
            String var13 = new String(var10003);
            var1 = -1;
            a = var13;
            return;
         }

         var10005 = var10003;
         var10004 = 124;
         var10006 = var0;
      }

      while(true) {
         int var22 = var10005[var10006];
         switch (var0 % 7) {
            case 0:
               var22 = 119;
               break;
            case 1:
               var22 = 125;
               break;
            case 2:
               var22 = 13;
               break;
            case 3:
               var22 = 98;
               break;
            case 4:
               var22 = 47;
               break;
            case 5:
               var22 = 47;
               break;
            default:
               var22 = 104;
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
               a = var12;
               return;
            }

            var10005 = var10002;
            var10004 = var6;
            var10006 = var0;
         }
      }
   }
}
