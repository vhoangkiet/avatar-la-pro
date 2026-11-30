package avatar;

public abstract class sz {
   public final byte[] c = new byte[4];
   public int C = 0;
   public long O;

   public abstract int e();

   public void q(byte var1) {
      this.c[this.C++] = var1;
      if (this.C == this.c.length) {
         this.I(this.c, 0);
         this.C = 0;
      }

      ++this.O;
   }

   public void f(byte[] var1, int var2, int var3) {
      boolean var4 = _j.R();

      while(true) {
         int var10000;
         if (this.C != 0) {
            var10000 = var3;
            if (!var4) {
               if (var3 > 0) {
                  this.q(var1[var2]);
                  ++var2;
                  --var3;
                  if (!var4) {
                     continue;
                  }
               }

               var10000 = var3;
            }
         } else {
            var10000 = var3;
         }

         while(true) {
            if (var10000 > this.c.length) {
               this.I(var1, var2);
               var10000 = var2 + this.c.length;
               if (!var4) {
                  var2 = var10000;
                  var3 -= this.c.length;
                  this.O += (long)this.c.length;
                  if (!var4) {
                     var10000 = var3;
                     continue;
                  }

                  var10000 = var3;
               }
            } else {
               var10000 = var3;
            }

            while(var10000 > 0) {
               this.q(var1[var2]);
               ++var2;
               --var3;
               if (var4) {
                  return;
               }

               var10000 = var3;
            }

            return;
         }
      }
   }

   public abstract int r(byte[] var1, int var2);

   public void d() {
      long var1 = this.O << 3;
      this.q((byte)-128);

      while(this.C != 0) {
         this.q((byte)0);
      }

      this.x(var1);
      this.y();
   }

   public void T() {
      this.O = 0L;
      this.C = 0;

      for(int var1 = 0; var1 < this.c.length; ++var1) {
         this.c[var1] = 0;
      }

   }

   public abstract void I(byte[] var1, int var2);

   public abstract void x(long var1);

   public abstract void y();
}
