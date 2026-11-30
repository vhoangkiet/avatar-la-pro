package avatar;

public class ko {
   public byte[] J;
   public int m;
   public boolean z;
   public kz H;
   private boolean S;
   private boolean t;
   private static final String[] a;

   public void V(boolean var1, vw var2) {
      this.z = var1;
      this.J();
      this.H.B(var1, var2);
   }

   public final int L() {
      return this.H.v();
   }

   public int j(int var1) {
      boolean var2 = _j.R();
      var1 += this.m;
      int var3;
      if (this.t) {
         var3 = var1 % this.J.length - (this.H.v() + 2);
         if (!var2) {
            return var1 - var3;
         }
      }

      var3 = var1 % this.J.length;
      return var1 - var3;
   }

   public int K(int var1) {
      return var1 + this.m;
   }

    public int E(byte[] byArray, int n2, int n3, byte[] byArray2, int n4) {
        int n5;
        block14: {
            int n6;
            int n7;
            byte[] byArray3;
            int n8;
            byte[] byArray4;
            kz kz2;
            int n9;
            block13: {
                boolean bl;
                block12: {
                    bl = _j.R();
                    try {
                        if (n3 < 0) {
                            throw new IllegalArgumentException(a[3]);
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ko.a(illegalArgumentException);
                    }
                    n4 = this.L();
                    n5 = this.j(n3);
                    try {
                        try {
                            if (n5 <= 0 || n5 + 0 <= byArray2.length) break block12;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ko.a(illegalArgumentException);
                        }
                        throw new la(a[0]);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ko.a(illegalArgumentException);
                    }
                }
                n5 = 0;
                int n10 = this.J.length - this.m;
                if (n3 > n10) {
                    System.arraycopy(byArray, 0, this.J, this.m, n10);
                    n5 = 0 + this.H.d(this.J, 0, byArray2, 0);
                    this.m = 0;
                    n3 -= n10;
                    n2 = n10 + 0;
                    while (n3 > this.J.length) {
                        n9 = n5;
                        kz2 = this.H;
                        byArray4 = byArray;
                        n8 = n2;
                        byArray3 = byArray2;
                        n7 = n5;
                        n6 = 0;
                        if (!bl) {
                            n5 = n9 + kz2.d(byArray4, n8, byArray3, n7 + n6);
                            n3 -= n4;
                            n2 += n4;
                            if (!bl) continue;
                        }
                        break block13;
                    }
                }
                try {
                    System.arraycopy(byArray, n2, this.J, this.m, n3);
                    this.m += n3;
                    if (this.m != this.J.length) break block14;
                    n9 = n5;
                    kz2 = this.H;
                    byArray4 = this.J;
                    n8 = 0;
                    byArray3 = byArray2;
                    n7 = n5;
                    n6 = 0;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ko.a(illegalArgumentException);
                }
            }
            n5 = n9 + kz2.d(byArray4, n8, byArray3, n7 + n6);
            this.m = 0;
        }
        return n5;
    }

    public int P(byte[] byArray, int n2) {
        int n3;
        try {
            int n4;
            block10: {
                block11: {
                    n4 = 0;
                    try {
                        if (n2 + this.m > byArray.length) {
                            throw new la(a[2]);
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ko.a(illegalArgumentException);
                    }
                    if (this.m == 0) break block10;
                    try {
                        block13: {
                            if (this.S) break block11;
                            break block13;
                        }
                        throw new la(a[1]);
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ko.a(illegalArgumentException);
                    }
                }
                this.H.d(this.J, 0, this.J, 0);
                n4 = this.m;
                this.m = 0;
                System.arraycopy(this.J, 0, byArray, n2, n4);
            }
            n3 = n4;
        }
        finally {
            this.J();
        }
        return n3;
    }

   public final void J() {
      int var1 = 0;

      try {
         while(var1 < this.J.length) {
            this.J[var1] = 0;
            ++var1;
         }
      } catch (IllegalArgumentException var2) {
         throw a(var2);
      }

      this.m = 0;
      this.H.W();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var5 = new String[]{
         "output buffer too short", // [0]
         "data not block size aligned", // [1]
         "output buffer too short for doFinal()", // [2]
         "Can't have a negative input length!" // [3]
      };
      a = var5;
   }
}
