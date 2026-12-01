package avatar;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public class m8 extends mb {
   public int Y;
   public String S = "";
   public int a;
   public byte d = (byte)a(10811, 3046196785415608922L);
   public byte k;
   public byte W;
   public int V;
   public int h;
   public int l = 0;
   public int J = 0;
   public int O = a(10913, 3245969377705450177L);
   public byte w = 0;
   public byte r = (byte)a(9645, 7991068248163866062L);
   public boolean Z = false;
   public boolean D = false;
   public short t = 0;
   public qe m;
   public final Vector i = new Vector();
   private static final long[] bb;
   private static final Integer[] cb;

   public void V(Graphics var1) {
      if (this.m != null && vo.GB != _k.D()) {
         this.m.r(var1);
      }

   }

   public final void f(int var1, int var2) {
      super.H = this.V = var1;
      super.G = this.h = var2;
   }

   public void S() {
      if (this.m != null) {
         this.m.L(super.H, super.G - super.p - 12);
         if (this.m.k()) {
            this.m = null;
            this.j();
         }
      }

   }

   private void j() {
      if (this.m == null && this.i.size() > 0) {
         this.m = (qe)this.i.elementAt(0);
         this.i.removeElementAt(0);
      }

   }

   public final boolean U(int var1, int var2) {
      boolean var3 = _j.R();
      if (this.w != -1 && this.w != 14) {
         if (this.w != 10 && this.w != 2 && this.w != 4) {
            this.w = 0;
         }

         if (this.w != 0 && this.w != 1) {
            this.l = 0;
            this.J = 0;
            return true;
         } else {
            this.w = 1;
            int var4 = super.H;
            int var5 = super.G;
            if (super.b == 2) {
               var4 = this.V;
               var5 = this.h;
            }

            if (!m9.R(var4 + var1, var5 + var2) && !mj.O(this.S)) {
               this.l = 0;
               this.J = 0;
               return true;
            } else {
               if (var1 != 0) {
                  label43: {
                     if (var1 > 0) {
                        this.l = this.O;
                        if (!var3) {
                           break label43;
                        }
                     }

                     this.l = -this.O;
                  }
               }

               if (var2 != 0) {
                  if (var2 > 0) {
                     this.J = this.O;
                     if (!var3) {
                        return false;
                     }
                  }

                  this.J = -this.O;
               }

               return false;
            }
         }
      } else {
         this.l = 0;
         this.J = 0;
         return true;
      }
   }

   public final boolean T(int var1, int var2) {
      boolean var3 = _j.R();
      if (this.w != 0 && this.w != 1) {
         return false;
      } else if (m9.u(super.H + var1, super.G + var2) == 90) {
         return false;
      } else {
         int var4 = super.H;
         if (super.b == 0) {
            var4 += var1 < 0 ? -7 : 7;
         }

         if (var1 != 0) {
            int var5 = m9.u(var4 + var1, super.G - 24);
            int var6 = m9.u(var4, super.G - 24);
            if (var5 == 80 && var6 == 80) {
               this.J = -this.O;
               this.V = var4;
               d9.d9_P();
               d9.s();
               return true;
            }

            var1 = m9.u(var4 + var1, super.G + 24);
            var2 = m9.u(var4, super.G + 24);
            if (var1 == 80 && var2 == 80) {
               this.J = this.O;
               this.V = var4;
               d9.d9_P();
               d9.s();
               return true;
            }

            if (!var3) {
               return false;
            }
         }

         if (var2 != 0) {
            int var10 = m9.u(var4 - 24, super.G + var2);
            int var11 = m9.u(var4 - 24, super.G);
            if (var10 == 80 && var11 == 80) {
               this.l = -this.O;
               this.h = super.G;
               d9.d9_P();
               d9.s();
               return true;
            }

            var1 = m9.u(var4 + 24, super.G + var2);
            var2 = m9.u(var4 + 24, super.G);
            if (var1 == 80 && var2 == 80) {
               this.l = this.O;
               this.h = super.G;
               d9.d9_P();
               d9.s();
               return true;
            }
         }

         return false;
      }
   }

   public void B(Graphics var1, int var2, int var3, boolean var4) {
   }

   public final void q(int var1, String var2, byte var3) {
      this.i.addElement(new qe(var1, var2, var3));
      this.j();
   }

   static {
      long var0 = 6181164271677426023L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "B±Á{Ù\t\u0013:\u008f\u0092Ï\u0010\u009aF\u0093¢ú²v«T\u001e\u009c«";
      int var5 = "B±Á{Ù\t\u0013:\u008f\u0092Ï\u0010\u009aF\u0093¢ú²v«T\u001e\u009c«".length();
      int var2 = 0;

      do {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var10001 = var3++;
         long var10004 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
         boolean var10003 = true;
         var6[var10001] = var10004;
      } while(var2 < var5);

      bb = var6;
      cb = new Integer[3];
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28769;
      if (cb[var3] == null) {
         cb[var3] = new Integer((int)(bb[var3] ^ var1));
      }

      return cb[var3];
   }
}
