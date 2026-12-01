package avatar;

public class ms extends mq {
   public int g = 0;
   public byte v;
   private static final long[] e;
   private static final Integer[] j;

   public ms(int var1, byte var2) {
      super(0, 0, var1, var2);
   }

   public void S() {
      super.S();
   }

   public final void h() {
      super.h();
      if (!super.T && super.Y == this.g && super.q > 150) {
         super.q = c(26582, 8541949598202196159L);
      }

   }

   public void q() {
   }

   public final void U() {
      boolean var1 = _j.R();
      if (!super.T && this.g == super.Y) {
         this.t();
      } else {
         label62: {
            ta var2 = new ta();
            byte var10000 = 0;
            if (super.T && _6._E[this.v].size() > 0) {
               mg var6;
               if ((var6 = (mg)_6._E[this.v].elementAt(tn.W(_6._E[this.v].size()))) == null) {
                  break label62;
               }

               var2.e = var6.H;
               var2.X = var6.G;
               super.O = c(24618, 9183609396581234498L);
               super.u = var2;
               if (var1) {
                  break label62;
               }
            } else {
               int var3 = m9.K.size();
               int var4 = 0;

               boolean var10001;
               label42: {
                  while(var4 < var3) {
                     m8 var5;
                     var10001 = (var5 = (m8)m9.K.elementAt(var4)) instanceof ms;
                     if (var1) {
                        break label42;
                     }

                     if (var10001 && var5.Y == this.g) {
                        var2 = new ta(var5.H, var5.G);
                        if (!var1) {
                           break;
                        }
                     }

                     ++var4;
                     if (var1) {
                        break;
                     }
                  }

                  var10000 = this.v;
               }

               if (var10000 != 1 && !m9.R(super.H, super.G)) {
                  this.t();
                  return;
               }

               this.i(var2);
            }

            return;
         }

         this.t();
      }
   }

   public void i(ta var1) {
   }

   public final void P() {
      int var1 = _6._E[this.v].size();
      if (super.R && super.T && var1 > 0) {
         for(int var2 = 0; var2 < var1; ++var2) {
            mg var3;
            if (tn.h((var3 = (mg)_6._E[this.v].elementAt(var2)).H - super.H) <= 2 && tn.h(var3.G - super.G) <= 2) {
               _6._E[this.v].removeElement(var3);
               m9.F.removeElement(var3);
               super.R = false;
               super.T = false;
               super.O = 1;
               _6.w();
               _6.y(var3.C, super.Y);
               break;
            }
         }
      }

      super.P();
      super.f = 100 - (this.g != super.Y ? this.v * tn.W(70) : 0);
   }

   public final void z() {
      if (_6._E[this.v].size() == 0) {
         super.T = false;
      } else {
         if (super.R && !super.T) {
            super.T = true;
         }

      }
   }

   static {
      long var0 = 2794096787352455615L;
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "<K5¥l\u0015ù\u0096ÛLÿ\u0012±\u001dþÿ";
      int var5 = "<K5¥l\u0015ù\u0096ÛLÿ\u0012±\u001dþÿ".length();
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

      e = var6;
      j = new Integer[2];
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5993;
      if (j[var3] == null) {
         j[var3] = new Integer((int)(e[var3] ^ var1));
      }

      return j[var3];
   }
}
