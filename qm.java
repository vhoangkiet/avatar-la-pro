import javax.microedition.rms.RecordStore;

public class qm implements hm {
   private final _6 V;
   private final e6 P;
   private final int u;
   private static final String[] a;

   qm(_6 var1, e6 var2, int var3) {
      this.V = var1;
      this.P = var2;
      this.u = var3;
   }

   public final void l() {
      _6.f(this.V, (byte)3, this.P.J);
      ep.u().U(_6._v, this.u, this.P.J);
   }

   public qm() {
   }

   public static void p(byte[] var0) {
      for(int var1 = 0; var1 < var0.length; ++var1) {
         var0[var1] = (byte)(var0[var1] ^ a[1].hashCode());
      }

   }

   public static byte[] m(String var0) {
      try {
         RecordStore var1;
         var3 = (var1 = RecordStore.openRecordStore(var0, false)).getRecord(1);
         var1.closeRecordStore();
      } catch (Exception var2) {
         return null;
      }

      p(var3);
      return var3;
   }

   public static String P(String var0) {
      byte[] var3;
      byte[] var10000 = var3 = m(var0);

      try {
         if (var10000 == null) {
            return null;
         }
      } catch (Exception var2) {
         throw a(var2);
      }

      try {
         return new String(var3, a[0]);
      } catch (Exception var1) {
         return new String(var3);
      }
   }

   public static void N(String param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "|o#]\n\u000e}I\u0004\u001ev GaN\u001cA\u000bl\u0013\u0005|o#]\n";
      int var4 = "|o#]\n\u000e}I\u0004\u001ev GaN\u001cA\u000bl\u0013\u0005|o#]\n".length();
      char var1 = 5;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 64;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 64;
               var10006 = var6;
            } else {
               var13 = 64;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 64;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 105;
                     break;
                  case 1:
                     var28 = 123;
                     break;
                  case 2:
                     var28 = 37;
                     break;
                  case 3:
                     var28 = 48;
                     break;
                  case 4:
                     var28 = 114;
                     break;
                  case 5:
                     var28 = 21;
                     break;
                  default:
                     var28 = 100;
               }

               var10005[var10006] = (char)(var28 ^ var10004 ^ var28);
               ++var6;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var10004 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var13;
                  var10006 = var6;
               }
            }
         }

         String var19 = new String(var10002);
         boolean var10 = true;
         var5[var3++] = var19;
         if ((var0 += var1) >= var4) {
            a = var5;
            return;
         }

         var1 = var2.charAt(var0);
      }
   }
}
