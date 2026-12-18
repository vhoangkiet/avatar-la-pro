package avatar;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class _n extends _j {
   private static _n Z;
   private byte G = 1;
   public int L = 0;
   private int W;
   public int r;
   public int o;
   private Vector t;
   private Vector w;
   private Vector d;
   private int l = 0;
   private static final String a;
   private static final long[] b;
   private static final Integer[] c;

   public static _n C() {
      if (Z == null) {
         Z = new _n();
      }

      return Z;
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            Vector var3;
            (var3 = new Vector()).addElement(new li(cx.B7, 0, this));
            var3.addElement(new li(cx.dk, 1, this));
            vo.b(cx.ds, var3);
         default:
      }
   }

   public final void d(int var1) {
      switch (var1) {
         case 0:
            s();
            return;
         case 1:
            s();
         default:
      }
   }

   public final void P() {
      GameMidlet.a_m6.r = 0;
      GameMidlet.a_m6.kS = new Vector();
      this.z();
      super.g = new li(cx.dy, 0);
      e var1 = new e();
      int var2 = tn.v.nextInt(this.d.size());
      var1.X = ((wy)this.d.elementAt(var2)).n;
      GameMidlet.a_m6.Q(var1);
      var1 = new e();
      var2 = tn.v.nextInt(this.w.size());
      var1.X = ((wy)this.w.elementAt(var2)).n;
      GameMidlet.a_m6.Q(var1);
      (var1 = new e()).X = (short)b(22945, 1794587372387196371L);
      GameMidlet.a_m6.Q(var1);
      var1 = new e();
      var2 = tn.v.nextInt(this.t.size());
      var1.X = ((wy)this.t.elementAt(var2)).n;
      GameMidlet.a_m6.Q(var1);
      GameMidlet.a_m6.Q(new e((short)0));
      GameMidlet.a_m6.G();
      w1.W().e(cx.Gx, 150 * _9.j, 170 + (_9.j == 2 ? 120 : 0), 1);
      super.P();
   }

   private void z() {
      boolean var1 = _j.R();
      GameMidlet.a_m6.n = this.G;
      if (this.t != null) {
         this.t.removeAllElements();
         this.w.removeAllElements();
         this.d.removeAllElements();
      }

      this.t = new Vector();
      this.w = new Vector();
      this.d = new Vector();
      int var2 = 0;

      byte var10000 = 0;
      boolean var10001;
      while(true) {
         if (var2 < k9.K.length) {
            var10001 = k9.K[var2] instanceof wy;
            if (var1) {
               break;
            }

            wy var3;
            if (var10001 && (var3 = (wy)k9.K[var2]) != null && (var3.L == this.G || var3.L == 0) && var3.l == 0) {
               label61: {
                  if (var3.A == 50) {
                     this.t.addElement(var3);
                     if (!var1) {
                        break label61;
                     }
                  }

                  if (var3.A == 20) {
                     this.w.addElement(var3);
                     if (!var1) {
                        break label61;
                     }
                  }

                  if (var3.A == 10) {
                     this.d.addElement(var3);
                  }
               }
            }

            ++var2;
            if (!var1) {
               continue;
            }
         }

         this.W = 0;
         this.K();
         var10000 = GameMidlet.a_m6.w;
         break;
      }

      if (var10000 != 10) {
         GameMidlet.a_m6.B((byte)1);
      }

      GameMidlet.a_m6.G();
   }

   private static void s() {
      vo.Gh = true;
      vo.a(cx.Gx + a);
      sa.r().H();
   }

   public final void i() {
      if (this.r > 0) {
         --this.r;
      }

      if (this.o > 0) {
         --this.o;
      }

      ++this.l;
      if (this.l > 50) {
         this.l = 0;
         int var1 = tn.v.nextInt(3);
         if (GameMidlet.a_m6.w != 10) {
            if (var1 == 0) {
               GameMidlet.a_m6.B((byte)1);
            } else {
               GameMidlet.a_m6.B((byte)0);
            }
         }
      }

      GameMidlet.a_m6.J();
   }

   public final void j(int var1) {
      this.L = var1;
      if (this.L < 0) {
         this.L = 1;
      }

      if (this.L > 1) {
         this.L = 0;
      }

   }

   public final void I(int var1) {
      this.W += var1;
      if (this.W < 0) {
         this.W = 1;
      }

      if (this.W > 1) {
         this.W = 0;
      }

      if (this.L == 0) {
         if (this.G == 1) {
            this.G = (byte)b(9176, 661886587574167467L);
         } else {
            this.G = 1;
         }

         this.z();
      } else {
         this.K();
      }
   }

   public final void l() {
      vo.GU.e();
      super.l();
   }

   private void K() {
      for(int var1 = 0; var1 < GameMidlet.a_m6.kS.size(); ++var1) {
         e var2;
         wy var3;
         if ((var3 = (wy)k9.J((var2 = (e)GameMidlet.a_m6.kS.elementAt(var1)).X)).A == 50 && this.t.size() != 0 && this.W < this.t.size()) {
            var2.X = ((wy)this.t.elementAt(this.W)).n;
         }

         if (var3.A == 20 && this.w.size() != 0 && this.W < this.w.size()) {
            var2.X = ((wy)this.w.elementAt(this.W)).n;
         }

         if (var3.A == 10 && this.d.size() != 0 && this.W < this.d.size()) {
            var2.X = ((wy)this.d.elementAt(this.W)).n;
         }
      }

      GameMidlet.a_m6.G();
   }

   public final void y(Graphics var1) {
      vo.q.U(var1);
      vo.q.m(var1);
      vo.U(var1);
      w1.W().F(var1);
      var1.translate(w1.W().T, w1.W().R);
      vo.GU.W(var1, this.L, this.G, this.r, this.o);
      super.y(var1);
   }

   public static void W(boolean var0) {
      vo.p();
      if (var0) {
         d9.d9_P().K();
      } else {
         vo.I(cx.GL);
      }
   }

   static {
      int var16 = 0;

      a = "...";
                     long var0 = 5639035749976063860L;
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Øh{#@\u0087b£©\u008c¨¿tù\u0018Ý";
                     int var5 = "Øh{#@\u0087b£©\u008c¨¿tù\u0018Ý".length();
                     int var2 = 0;

                     do {
                        var16 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var16, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var16 = var3++;
                        long var33 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
                        boolean var27 = true;
                        var6[var16] = var33;
                     } while(var2 < var5);

                     b = var6;
                     c = new Integer[2];
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1138;
      if (c[var3] == null) {
         c[var3] = new Integer((int)(b[var3] ^ var1));
      }

      return c[var3];
   }
}
