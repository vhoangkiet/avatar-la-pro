import java.util.Hashtable;

public class tv implements hm {
   private final t6 K;
   private static final String[] a;

   tv(t6 var1) {
      this.K = var1;
   }

   public final void l() {
      try {
         _1.G = null;
         _1 var10000 = _1.Z();
         Hashtable var10001 = new Hashtable();
         String[] var2 = a;
         var10000.G(var10001, var2[0], this.K.Q(var2[2]), (byte)-1);
         vo.E = _1.Z();
      } catch (kd var3) {
         var3.printStackTrace();
      }
   }

   public tv() {
   }

   public static String j(String var0) {
      boolean var1 = _j.R();

      try {
         byte[] var7 = var0.getBytes(a[1]);
         sp var2;
         (var2 = new sp()).f(var7, 0, var7.length);
         var7 = new byte[((sz)var2).e()];
         ((sz)var2).r(var7, 0);
         var7 = var7;
         StringBuffer var10 = new StringBuffer();
         int var3 = 0;

         String var10000;
         while(true) {
            if (var3 < var7.length) {
               var10000 = Integer.toHexString(var7[var3] & 255);
               if (var1) {
                  break;
               }

               String var4 = var10000;

               try {
                  if (var10000.length() == 1) {
                     var10.append("0");
                  }
               } catch (Exception var5) {
                  throw a(var5);
               }

               var10.append(var4);
               ++var3;
               if (!var1) {
                  continue;
               }
            }

            var10000 = var10.toString();
            break;
         }

         return var10000;
      } catch (Exception var6) {
         var6.printStackTrace();
         return null;
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "K\u0006W\u001bRX)H\nJ\u001cS1>^\u0005R\u0013Ad%\u0005f%h<i";
      int var4 = "K\u0006W\u001bRX)H\nJ\u001cS1>^\u0005R\u0013Ad%\u0005f%h<i".length();
      char var1 = 15;
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 11;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 11;
               var10006 = var6;
            } else {
               var13 = 11;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 11;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 12;
                     break;
                  case 1:
                     var28 = 76;
                     break;
                  case 2:
                     var28 = 12;
                     break;
                  case 3:
                     var28 = 66;
                     break;
                  case 4:
                     var28 = 22;
                     break;
                  case 5:
                     var28 = 115;
                     break;
                  default:
                     var28 = 97;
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
