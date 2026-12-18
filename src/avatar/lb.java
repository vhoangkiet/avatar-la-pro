package avatar;

public final class lb {
   private int K = 0;
   private final String E;
   private static final String[] a;

   public lb(String var1) {
      this.E = var1;
   }

   public final void L() {
      if (this.K > 0) {
         --this.K;
      }

   }

   public final char d() {
      if (this.K < this.E.length()) {
         char var1 = this.E.charAt(this.K);
         ++this.K;
         return var1;
      } else {
         return '\u0000';
      }
   }

   private String n(int var1) {
      int var2;
      int var3;
      if ((var3 = (var2 = this.K) + var1) >= this.E.length()) {
         throw new RuntimeException(this.v(a[7]));
      } else {
         this.K += var1;
         return this.E.substring(var2, var3);
      }
   }

   public final char R() {
      label50:
      while(true) {
         char var1;
         if ((var1 = this.d()) == '/') {
            switch (this.d()) {
               case '*':
                  while((var1 = this.d()) != 0) {
                     if (var1 == '*') {
                        if (this.d() == '/') {
                           continue label50;
                        }

                        this.L();
                     }
                  }

                  throw new RuntimeException(this.v(a[2]));
               case '/':
                  while((var1 = this.d()) != '\n' && var1 != '\r' && var1 != 0) {
                  }
                  break;
               default:
                  this.L();
                  return '/';
            }
         } else if (var1 == '#') {
            while((var1 = this.d()) != '\n' && var1 != '\r' && var1 != 0) {
            }
         } else if (var1 == 0 || var1 > ' ') {
            return var1;
         }
      }
   }

    public final Object Z() { return null; }

   public final kd v(String var1) {
      return new kd(var1 + this.toString());
   }

   public final String toString() {
      StringBuffer var10000 = new StringBuffer();
      String[] var1 = a;
      return var10000.append(var1[1]).append(this.K).append(var1[4]).append(this.E).toString();
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      String[] var5 = new String[]{
         "Missing value.", // [0]
         " at character ", // [1]
         "Unclosed comment.", // [2]
         ",:]}/\\\"[{;=#", // [3]
         " of ", // [4]
         "false", // [5]
         "null", // [6]
         "Substring bounds error", // [7]
         "true", // [8]
         "Unterminated string" // [9]
      };
      a = var5;
   }
}
