package avatar;

public final class kk extends ko {
   private m1 T;
   private static final String[] b;

   private kk(kz var1, m1 var2) {
      super.H = var1;
      this.T = var2;
      super.J = new byte[var1.v()];
      super.m = 0;
   }

   public kk(kz var1) {
      this(var1, new m1());
   }

   public final void V(boolean var1, vw var2) {
      super.z = var1;
      this.J();
      if (var2 instanceof dv) {
         var2 = var2;
         super.H.B(var1, (vw)null);
      } else {
         super.H.B(var1, var2);
      }
   }

    public final int K(int n2) {
        int n3;
        block4: {
            block5: {
                n3 = (n2 += this.m) % this.J.length;
                try {
                    try {
                        if (n3 != 0) break block4;
                        if (!this.z) break block5;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw kk.b(illegalArgumentException);
                    }
                    return n2 + this.J.length;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw kk.b(illegalArgumentException);
                }
            }
            return n2;
        }
        return n2 - n3 + this.J.length;
    }

   public final int j(int var1) {
      int var2;
      int var4;
      int var10000 = var2 = (var4 = var1 + super.m) % super.J.length;

      try {
         if (var10000 == 0) {
            return var4 - super.J.length;
         }
      } catch (IllegalArgumentException var3) {
         throw b(var3);
      }

      return var4 - var2;
   }

    public final int E(byte[] byArray, int n2, int n3, byte[] byArray2, int n4) {
        int n5;
        boolean bl;
        block11: {
            bl = _j.R();
            try {
                if (n3 < 0) {
                    throw new IllegalArgumentException(b[1]);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw kk.b(illegalArgumentException);
            }
            n4 = this.L();
            n5 = this.j(n3);
            try {
                try {
                    if (n5 <= 0 || n5 + 0 <= byArray2.length) break block11;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw kk.b(illegalArgumentException);
                }
                throw new la(b[2]);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw kk.b(illegalArgumentException);
            }
        }
        n5 = 0;
        int n6 = this.J.length - this.m;
        if (n3 > n6) {
            System.arraycopy(byArray, 0, this.J, this.m, n6);
            n5 = 0 + this.H.d(this.J, 0, byArray2, 0);
            this.m = 0;
            n3 -= n6;
            n2 = n6 + 0;
            while (n3 > this.J.length) {
                n5 += this.H.d(byArray, n2, byArray2, n5 + 0);
                n3 -= n4;
                if (!bl) {
                    n2 += n4;
                    if (!bl) continue;
                }
                break;
            }
        } else {
            System.arraycopy(byArray, n2, this.J, this.m, n3);
            this.m += n3;
        }
        return n5;
    }

   public final int P(byte[] param1, int param2) {
      // $FF: Couldn't be decompiled
      return 0;
   }

   private static IllegalArgumentException b(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var5 = new String[]{
         "last block incomplete in decryption", // [0]
         "Can't have a negative input length!", // [1]
         "output buffer too short", // [2]
         "output buffer too short" // [3]
      };
      b = var5;
   }
}
