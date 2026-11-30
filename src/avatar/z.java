package avatar;

public final class z implements kz {
   private final byte[] h;
   private byte[] y;
   private byte[] X;
   private final int p;
   private kz m = null;
   private boolean Z;
   private static final String[] a;

   public z(kz var1) {
      this.m = var1;
      this.p = var1.v();
      this.h = new byte[this.p];
      this.y = new byte[this.p];
      this.X = new byte[this.p];
   }

   public final void B(boolean var1, vw var2) {
      boolean var3 = this.Z;
      this.Z = var1;
      if (var2 instanceof d3) {
         byte[] var4;
         d3 var9;
         byte[] var10000 = var4 = (var9 = (d3)var2).W;

         try {
            if (var10000.length != this.p) {
               throw new IllegalArgumentException(a[2]);
            }
         } catch (IllegalArgumentException var7) {
            throw a(var7);
         }

         System.arraycopy(var4, 0, this.h, 0, var4.length);
         this.W();
         if (var9.o == null) {
            try {
               if (var3 != var1) {
                  throw new IllegalArgumentException(a[1]);
               }

               return;
            } catch (IllegalArgumentException var5) {
               throw a(var5);
            }
         }

         this.m.B(var1, var9.o);
      } else {
         try {
            this.W();
            if (var2 != null) {
               this.m.B(var1, var2);
               return;
            }
         } catch (IllegalArgumentException var8) {
            throw a(var8);
         }

         try {
            if (var3 != var1) {
               throw new IllegalArgumentException(a[3]);
            }
         } catch (IllegalArgumentException var6) {
            throw a(var6);
         }
      }

   }

   public final int v() {
      return this.m.v();
   }

   public final int d(byte[] var1, int var2, byte[] var3, int var4) {
      boolean var5 = _j.R();
      if (this.Z) {
         int var19 = var2;
         byte[] var17 = var1;
         z var13 = this;

         try {
            if (var19 + var13.p > var17.length) {
               throw new la(a[4]);
            }
         } catch (IllegalArgumentException var9) {
            throw a(var9);
         }

         int var23 = 0;

         Object var25;
         while(true) {
            if (var23 < var13.p) {
               try {
                  var25 = var13;
                  if (var5) {
                     break;
                  }

                  var13.y[var23] ^= var17[var19 + var23];
                  ++var23;
                  if (!var5) {
                     continue;
                  }
               } catch (IllegalArgumentException var8) {
                  throw a(var8);
               }
            }

            var25 = var13.m;
            break;
         }

         var23 = ((kz)var25).d(var13.y, 0, var3, var4);
         System.arraycopy(var3, var4, var13.y, 0, var13.y.length);
         return var23;
      } else {
         int var6 = var4;
         byte[] var20 = var3;
         int var18 = var2;
         byte[] var14 = var1;
         z var12 = this;

         try {
            if (var18 + var12.p > var14.length) {
               throw new la(a[0]);
            }
         } catch (IllegalArgumentException var11) {
            throw a(var11);
         }

         System.arraycopy(var1, var2, this.X, 0, this.p);
         int var7 = this.m.d(var1, var2, var3, var4);
         int var15 = 0;

         byte[] var10000;
         while(true) {
            if (var15 < var12.p) {
               try {
                  var10000 = var20;
                  if (var5) {
                     break;
                  }

                  var20[var6 + var15] ^= var12.y[var15];
                  ++var15;
                  if (!var5) {
                     continue;
                  }
               } catch (IllegalArgumentException var10) {
                  throw a(var10);
               }
            }

            var10000 = var12.y;
            break;
         }

         byte[] var16 = var10000;
         var12.y = var12.X;
         var12.X = var16;
         return var7;
      }
   }

   public final void W() {
      System.arraycopy(this.h, 0, this.y, 0, this.h.length);
      boolean var1 = false;
      byte[] var4 = this.X;
      int var2 = 0;

      try {
         while(var2 < var4.length) {
            var4[var2] = 0;
            ++var2;
         }
      } catch (IllegalArgumentException var3) {
         throw a(var3);
      }

      this.m.W();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var5 = new String[]{
         "input buffer too short", // [0]
         "cannot change encrypting state without providing key.", // [1]
         "initialisation vector must be the same length as block size", // [2]
         "cannot change encrypting state without providing key.", // [3]
         "input buffer too short" // [4]
      };
      a = var5;
   }
}
