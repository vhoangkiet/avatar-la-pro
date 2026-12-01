package avatar;

import java.io.IOException;

final class w5 implements Runnable {
   private final w9 d;
   private static final String a;
   private static final long b;

   w5(w9 var1) {
      this.d = var1;
   }

    public final void run() {
        block33: {
            block34: {
                w9 w92;
                boolean bl;
                block28: {
                    bl = _j.R();
                    try {
                        while (this.d.O()) {
                            block31: {
                                byte[] byArray;
                                int n2;
                                int n3;
                                byte by;
                                Object object;
                                block37: {
                                    block36: {
                                        object = this;
                                        w92 = this.d;
                                        if (bl) break block28;
                                        by = w92.O.readByte();
                                        if (this.d.W) {
                                            by = w9.T(this.d, by);
                                        }
                                        if (!this.d.W) break block36;
                                        byte by2 = this.d.O.readByte();
                                        n3 = this.d.O.readByte();
                                        n2 = (w9.T(this.d, by2) & 0xFF) << 8 | w9.T(this.d, (byte)n3) & 0xFF;
                                        if (!bl) break block37;
                                    }
                                    n2 = this.d.O.readUnsignedShort();
                                }
                                byte[] byArray2 = new byte[n2];
                                block19: while (true) {
                                    int n4;
                                    int n5;
                                    block29: {
                                        byArray = byArray2;
                                        n3 = 0;
                                        int n6 = 0;
                                        while (n3 != -1) {
                                            try {
                                                n5 = n6;
                                                if (bl) break block29;
                                                if (n5 >= n2) break;
                                            }
                                            catch (Exception exception) {
                                                throw w5.a(exception);
                                            }
                                            n3 = ((w5)object).d.O.read(byArray, n6, n2 - n6);
                                            if (n3 <= 0) continue;
                                            ((w5)object).d.T += (n6 += n3) + 5;
                                            n4 = w9.g().T + w9.g().X;
                                            ((w5)object).d.i = n4 / 1024 + "." + n4 % 1024 / 102 + a;
                                            if (!bl) continue;
                                        }
                                        n5 = ((w5)object).d.W ? 1 : 0;
                                    }
                                    if (n5 == 0) break;
                                    for (n4 = 0; n4 < byArray.length; ++n4) {
                                        byArray2 = byArray;
                                        if (bl) continue block19;
                                        byArray2[n4] = w9.T(((w5)object).d, byArray[n4]);
                                        if (!bl) continue;
                                    }
                                    break;
                                }
                                hj hj2 = new hj(by, byArray);
                                try {
                                    block30: {
                                        try {
                                            if (hj2.Q != -27) break block30;
                                            this.l(hj2);
                                            if (!bl) break block31;
                                        }
                                        catch (Exception exception) {
                                            throw w5.a(exception);
                                        }
                                    }
                                    this.d.n.q(hj2);
                                    continue;
                                }
                                catch (Exception exception) {
                                    object = exception;
                                    exception.printStackTrace();
                                }
                            }
                            if (!bl) continue;
                            break;
                        }
                    }
                    catch (Exception exception) {}
                    w92 = this.d;
                }
                try {
                    block35: {
                        try {
                            try {
                                try {
                                    if (!w92.r) break block33;
                                    if (this.d.n == null) break block34;
                                }
                                catch (Exception exception) {
                                    throw w5.a(exception);
                                }
                                if (System.currentTimeMillis() - this.d.J <= b) break block35;
                            }
                            catch (Exception exception) {
                                throw w5.a(exception);
                            }
                            this.d.n.X();
                            if (!bl) break block34;
                        }
                        catch (Exception exception) {
                            throw w5.a(exception);
                        }
                    }
                    this.d.n.W();
                }
                catch (Exception exception) {
                    throw w5.a(exception);
                }
            }
            try {
                if (w9.o(this.d) != null) {
                    w9.g(this.d);
                }
            }
            catch (Exception exception) {
                throw w5.a(exception);
            }
        }
    }

   private void l(hj var1) throws IOException {
      byte var2 = var1.A.readByte();
      this.d.V = new byte[var2];

      for(int var3 = 0; var3 < var2; ++var3) {
         this.d.V[var3] = var1.A.readByte();
      }

      for(int var5 = 0; var5 < this.d.V.length - 1; ++var5) {
         this.d.V[var5 + 1] ^= this.d.V[var5];
      }

      this.d.W = true;
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   static {
      int var4 = 0;

      a = "Kb";
                     long var0 = 726086596978306867L;
                     long var11 = 726086596978306759L ^ var0;
                     var4 = -1;
                     b = var11;
   }
}
