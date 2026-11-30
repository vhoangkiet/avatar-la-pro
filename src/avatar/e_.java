package avatar;

public final class e_ {
   public static boolean w;
   public static long O;
   private final mg[][] u;
   private int v = 0;
   private int S = -1;
   private static final long b;

   public e_(mg[][] var1) {
      this.u = var1;
      this.C();
   }

   public static void n() {
      if (O == 0L) {
         O = System.currentTimeMillis();
      } else {
         if (System.currentTimeMillis() - O >= b) {
            _u.G.w();
            O = 0L;
         }

      }
   }

   private void C() {
      short[] var2 = new short[64];
      int var10000 = _j.R();
      int var3 = 0;
      boolean var1 = (boolean)var10000;
      int var4 = 0;

      while(true) {
         if (var4 < 8) {
            var10000 = (byte)0;
            if (var1) {
               break;
            }

            int var5 = 0;

            label213: {
               while(var5 < 8) {
                  var2[var3] = this.u[var4][var5].C;
                  ++var3;
                  if (var1) {
                     break label213;
                  }

                  ++var5;
                  if (var1) {
                     break;
                  }
               }

               ++var4;
            }

            if (!var1) {
               continue;
            }
         }

         var4 = 0;
         var10000 = (byte)0;
         break;
      }

      int var10 = var10000;

      label198:
      while(true) {
         var10000 = var10;

         label195:
         while(var10000 < 8) {
            var10000 = 0;
            if (var1) {
               break label198;
            }

            var3 = 0;

            while(var3 < 8) {
               var10000 = var3;
               if (var1) {
                  continue label195;
               }

               if (var3 < 7 && var2[var4] == var2[var4 + 1]) {
                  if (var3 > 1 && var2[var4] == var2[var4 - 2]) {
                     this.v = var4 - 2;
                     this.S = var4 - 1;
                  }

                  if (var3 < 5 && var2[var4] == var2[var4 + 3]) {
                     this.v = var4 + 3;
                     this.S = var4 + 2;
                  }

                  if (var10 > 0) {
                     if (var3 > 0 && var2[var4] == var2[var4 - 9]) {
                        this.v = var4 - 9;
                        this.S = var4 - 1;
                     }

                     if (var3 < 6 && var2[var4] == var2[var4 - 6]) {
                        this.v = var4 - 6;
                        this.S = var4 + 2;
                     }
                  }

                  if (var10 < 7) {
                     if (var3 > 0 && var2[var4] == var2[var4 + 7]) {
                        this.v = var4 + 7;
                        this.S = var4 - 1;
                     }

                     if (var3 < 6 && var2[var4] == var2[var4 + 10]) {
                        this.v = var4 + 10;
                        this.S = var4 + 2;
                     }
                  }
               }

               if (var3 < 6 && var2[var4] == var2[var4 + 2]) {
                  if (var10 > 0 && var2[var4] == var2[var4 - 7]) {
                     this.v = var4 - 7;
                     this.S = var4 + 1;
                  }

                  if (var10 < 7 && var2[var4] == var2[var4 + 9]) {
                     this.v = var4 + 9;
                     this.S = var4 + 1;
                  }
               }

               ++var4;
               ++var3;
               if (var1) {
                  break;
               }
            }

            ++var10;
            if (!var1) {
               continue label198;
            }
            break;
         }

         var10000 = this.S;
         break;
      }

      if (var10000 == -1) {
         var10 = 0;
         var3 = 0;
         var4 = 0;

         while(var4 < 8) {
            int var6 = 0;

            label169: {
               while(var6 < 8) {
                  var10000 = var4;
                  if (var1) {
                     break label169;
                  }

                  if (var4 < 7 && var2[var10] == var2[var10 + 8]) {
                     if (var4 > 1 && var2[var10] == var2[var10 - 16]) {
                        this.v = var10 - 16;
                        this.S = var10 - 8;
                     }

                     if (var4 < 5 && var2[var10] == var2[var10 + 24]) {
                        this.v = var10 + 24;
                        this.S = var10 + 16;
                     }

                     if (var4 > 0) {
                        if (var6 > 0 && var2[var10] == var2[var10 - 9]) {
                           this.v = var10 - 9;
                           this.S = var10 - 8;
                        }

                        if (var6 < 7 && var2[var10] == var2[var10 - 7]) {
                           this.v = var10 - 7;
                           this.S = var10 - 8;
                        }
                     }

                     if (var4 < 6) {
                        if (var6 > 0 && var2[var10] == var2[var10 + 15]) {
                           this.v = var10 + 15;
                           this.S = var10 + 16;
                        }

                        if (var6 < 7 && var2[var10] == var2[var10 + 17]) {
                           this.v = var10 + 17;
                           this.S = var10 + 16;
                        }
                     }
                  }

                  if (var4 < 6 && var2[var10] == var2[var10 + 16]) {
                     if (var6 > 0 && var2[var10] == var2[var10 + 7]) {
                        this.v = var10 + 7;
                        this.S = var10 + 8;
                     }

                     if (var6 < 7 && var2[var10] == var2[var10 + 9]) {
                        this.v = var10 + 9;
                        this.S = var10 + 8;
                     }
                  }

                  ++var10;
                  ++var6;
                  if (var1) {
                     break;
                  }
               }

               var10000 = var3;
            }

            if (var10000 > 3 && this.S != -1) {
               return;
            }

            ++var3;
            ++var4;
            if (var1) {
               break;
            }
         }
      }

   }

   public final int K() {
      return this.v;
   }

   public final int N() {
      return this.S;
   }

   static {
      long var0 = 5557527678564011737L;
      long var10002 = 5557527678564011313L ^ var0;
      boolean var10001 = true;
      b = var10002;
      w = false;
   }
}
