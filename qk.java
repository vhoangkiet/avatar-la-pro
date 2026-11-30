import java.util.Vector;

public final class qk {
   public final Vector Q;
   private static final String[] a;

   public qk() {
      this.Q = new Vector();
   }

   public qk(lb var1) {
      this();
      if (var1.R() != '[') {
         String[] var2 = a;
         throw var1.v(var2[5]);
      } else if (var1.R() != ']') {
         var1.L();

         while(true) {
            if (var1.R() == ',') {
               var1.L();
               this.Q.addElement((Object)null);
            } else {
               var1.L();
               this.Q.addElement(var1.Z());
            }

            switch (var1.R()) {
               case ',':
               case ';':
                  if (var1.R() == ']') {
                     return;
                  }

                  var1.L();
                  break;
               case ']':
                  return;
               default:
                  throw var1.v(a[1]);
            }
         }
      }
   }

   public qk(String var1) {
      this(new lb(var1));
   }

   public final Object h(int var1) {
      Object var2;
      if ((var2 = this.y(var1)) == null) {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[0]).append(var1).append(var3[2]).toString());
      } else {
         return var2;
      }
   }

   public final t6 V(int var1) {
      Object var2;
      if ((var2 = this.h(var1)) instanceof t6) {
         return (t6)var2;
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[3]).append(var1).append(var3[4]).toString());
      }
   }

   public final String P(int var1) {
      return this.h(var1).toString();
   }

   private String z(String var1) {
      int var2 = this.Q.size();
      StringBuffer var3 = new StringBuffer();

      for(int var4 = 0; var4 < var2; ++var4) {
         if (var4 > 0) {
            var3.append(var1);
         }

         var3.append(t6.y(this.Q.elementAt(var4)));
      }

      return var3.toString();
   }

   public final Object y(int var1) {
      return var1 >= 0 && var1 < this.Q.size() ? this.Q.elementAt(var1) : null;
   }

   public final qk k(int var1) {
      this.c(new Integer(var1));
      return this;
   }

   public final qk c(Object var1) {
      this.Q.addElement(var1);
      return this;
   }

   public final String toString() {
      try {
         return '[' + this.z(",") + ']';
      } catch (Exception var1) {
         return null;
      }
   }

   static {
      String[] var5 = new String[6];
      int var3 = 0;
      String var2 = "\u00192[B\u0011+\u00032\u0018O\u0015\u0016\u0019di3-\u00147Au,wuVs\u000ef,w\u0004V\f\u000eAzc$y\u0017<\u0014zh~\n\u00192[B\u0011+\u00032\u0018O";
      int var4 = "\u00192[B\u0011+\u00032\u0018O\u0015\u0016\u0019di3-\u00147Au,wuVs\u000ef,w\u0004V\f\u000eAzc$y\u0017<\u0014zh~\n\u00192[B\u0011+\u00032\u0018O".length();
      char var1 = '\n';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 123;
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
                        var45 = 40;
                        break;
                     case 1:
                        var45 = 26;
                        break;
                     case 2:
                        var45 = 111;
                        break;
                     case 3:
                        var45 = 119;
                        break;
                     case 4:
                        var45 = 43;
                        break;
                     case 5:
                        var45 = 34;
                        break;
                     default:
                        var45 = 10;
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

                  var2 = "\\\u0013/-\"eLu\u0013'~HXlO|$4ghW/$@\u0013\f\rMEbsA''\"\u007fFyGf3wxW!@2?p\u007f\u0003vZ26\",x&";
                  var4 = "\\\u0013/-\"eLu\u0013'~HXlO|$4ghW/$@\u0013\f\rMEbsA''\"\u007fFyGf3wxW!@2?p\u007f\u0003vZ26\",x&".length();
                  var1 = 22;
                  var8 = -1;
            }

            var10000 = 41;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }
}
