package avatar;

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
      byte[] var3 = null;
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

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      int var3 = 0;

      String[] var5 = new String[]{
         "UTF-8", // [0]
         "TranDucHuy1997", // [1]
         "UTF-8" // [2]
      };
      a = var5;
   }
}
