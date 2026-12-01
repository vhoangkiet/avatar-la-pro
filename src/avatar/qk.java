package avatar;

import java.util.Vector;

public final class qk {
   public final Vector Q;
   private static final String[] a;

   public qk() {
      this.Q = new Vector();
   }

   public qk(lb var1) throws kd {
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

   public qk(String var1) throws kd {
      this(new lb(var1));
   }

   public final Object h(int var1) throws kd {
      Object var2;
      if ((var2 = this.y(var1)) == null) {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[0]).append(var1).append(var3[2]).toString());
      } else {
         return var2;
      }
   }

   public final t6 V(int var1) throws kd {
      Object var2;
      if ((var2 = this.h(var1)) instanceof t6) {
         return (t6)var2;
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[3]).append(var1).append(var3[4]).toString());
      }
   }

   public final String P(int var1) throws kd {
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
      String[] var5 = new String[]{
         "JSONArray[", // [0]
         "Expected a ',' or ']'", // [1]
         "] not found.", // [2]
         "JSONArray[", // [3]
         "] is not a JSONObject.", // [4]
         "A JSONArray text must start with '['" // [5]
      };
      a = var5;
   }
}
