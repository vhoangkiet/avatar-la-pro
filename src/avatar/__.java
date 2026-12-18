package avatar;

import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class __ extends _m {
   private static __ w;
   private Vector s;
   public int E;
   public int d;
   public int u;
   public int P;
   public int T;
   private int r;
   public int i;
   public static t t;
   private boolean W = false;
   private int e;
   private int p;
   private int h;
   private int n;
   private int a;
   private int b;
   private int I = 0;
   public static hm S;
   public static short[] Z;
   private int f;
   private int Q;
   private int o = 0;
   private int k;
   private boolean y = false;
   private long A;
   private long H;
   private long l;
   private static final long m;
   private static long[] c;
   private static Long[] q;

   public static __ G() {
      return w == null ? (w = new __()) : w;
   }

   public __() {
      if (vo.O == 0) {
         super.X = new li(cx.dZ, 0);
      }

      super.J = new li(cx.dp, 1);
   }

   public final void K(int var1, int var2) {
      switch (var1) {
         case 0:
            this.v();
            return;
         case 1:
            this.W = false;
            vo.j = null;
            if (S != null) {
               S.l();
            }
         default:
      }
   }

   public final void p(Vector var1, int var2, int var3, int var4) {
      if (var1.size() != 0) {
         if (vo.O > 0) {
            super.B = true;
         }

         this.I = var1.size();
         this.b = vo.m;
         this.W = true;
         this.P = this.I * var3 + (_9.M << 1) + 4;
         if (this.P > vo.N) {
            this.P = vo.N;
         }

         this.d = var2 - this.P / 2;
         this.T = var4 + (_9.M << 1) + 4;
         if (this.d < 0) {
            this.d = 0;
         }

         this.u = vo.T - vo.y - this.T - (_9.M << 1);
         this.r = this.u;
         this.i = var4;
         this.s = var1;
         this.L();
         this.a = this.I * this.i - (this.P - (_9.M << 1) - 4);
         if (this.a < 0) {
            this.a = 0;
         }

         this.Q = this.P;
         S = null;
         Z = null;
         vo.j = this;
      }

   }

   private void L() {
      if (this.E < 0) {
         this.E = 0;
      }

      if (this.E >= this.I) {
         this.E = 0;
      }

   }

   public final void b(Vector var1, int var2) {
      if (var1.size() != 0) {
         if (vo.O > 0) {
            super.B = true;
         }

         this.i = _j.i;
         Z = null;
         this.b = vo.m;
         this.s = var1;
         this.I = this.s.size();
         this.P = this.T = 0;

         for(int var4 = 0; var4 < this.I; ++var4) {
            li var3 = (li)this.s.elementAt(var4);
            int var5;
            if ((var5 = vo.S.Q(var3.R) + 20) > this.P) {
               this.P = var5;
            }

            this.T += this.i;
         }

         if (this.P < vo.N / 3) {
            this.P = vo.N / 3;
         }

         if (this.P > vo.N - 4) {
            this.P = vo.N - 4;
         }

         this.T += 4;
         if (var2 == 0) {
            this.d = 2 * (vo.O != 0 ? 2 : 1);
         } else if (var2 == 1) {
            this.d = vo.N - this.P - 2;
         } else {
            this.d = (vo.N >> 1) - (this.P >> 1);
         }

         if (this.I > 5) {
            this.T = _j.i * 5 + 4;
         }

         this.u = vo.m - this.T - _9.M - vo.y;
         if (_l.l) {
            this.u = vo.T - vo.y - this.T - 5;
         }

         if (vo.m < 200) {
            this.u += 10;
         }

         this.r = vo.m - this.i;
         if (vo.O > 0) {
            this.u = vo.T - this.T - _9.M - 3;
            if (vo.O == 1) {
               this.u -= 7;
            }

            super.X = null;
         }

         this.W = false;
         this.E = 0;
         this.a = (this.I - 5) * this.i;
         if (this.a < 0) {
            this.a = 0;
         }

         this.e = 0;
         this.p = 0;
         if (vo.F) {
            vo.r();
         }

         S = null;
         this.Q = this.T;
         vo.j = this;
      }

   }

   private void v() {
      this.W = false;
      vo.j = null;
      li var1;
      if ((var1 = (li)this.s.elementAt(this.E)).j != null) {
         var1.j.d(var1.I);
      } else if (var1.s != null) {
         var1.s.l();
      } else {
         vo.GB.j(var1.I, var1.v);
      }
   }

   public final void l() {
      super.l();
      ++this.H;
      boolean var1 = false;
      if (!vo.g(2) && !vo.g(4)) {
         if (vo.g(8) || vo.g(6)) {
            var1 = true;
            ++this.E;
            if (this.E > this.I - 1) {
               this.E = 0;
            }

            super.B = false;
         }
      } else {
         var1 = true;
         --this.E;
         if (this.E < 0) {
            this.E = this.I - 1;
         }

         super.B = false;
      }

      if (vo.r && vo.g(this.d - 2, this.r - 7, this.P + 4, this.T + 15)) {
         vo.r = false;
         this.o = this.p;
         this.A = System.currentTimeMillis() / a(16392, 3379109146538892316L);
         this.y = true;
      }

      if (this.y) {
         int var2 = vo.Z();
         if (this.W) {
            var2 = vo.u();
         }

         long var3 = System.currentTimeMillis() / a(8936, 5675049178099171069L) - this.A;
         if (vo.W) {
            if (vo.v % 3 == 0) {
               this.k = vo.D;
               this.l = this.H;
            }

            this.f = 0;
            if (Math.abs(var2) < 20 * _9.j) {
               int var5 = this.r;
               int var6 = (this.e + vo.D - var5) / this.i;
               if (this.W) {
                  var5 = this.d;
                  var6 = (this.e + vo.u - var5) / this.i;
               }

               this.E = var6;
               this.L();
            }

            if (tn.h(var2) >= 20 * _9.j) {
               super.B = true;
            } else if (var3 > a(8936, 5675049178099171069L) && var3 < a(28994, 4236782866159856981L)) {
               super.B = false;
            }

            this.e = this.o + var2;
            if (this.e < 0 || this.e > this.a) {
               this.e = this.o + var2 / 3;
            }

            this.p = this.e;
         }

         if (vo.G8 && vo.g(this.d - 2, this.r - 7, this.P + 4, this.T + 15)) {
            int var11 = (int)(this.H - this.l);
            int var12;
            if (tn.h(var12 = this.k - vo.D) > 40 && var11 < 10 && this.e > 0 && this.e < this.a) {
               this.f = var12 / var11 * 10;
            }

            this.l = a(10598, 7362691546323367280L);
            if (Math.abs(var2) < 20 * _9.j) {
               if (var3 <= a(8936, 5675049178099171069L)) {
                  super.B = false;
               }

               if (!super.B) {
                  var2 = this.r;
                  var2 = (this.e + vo.D - var2) / this.i;
                  if (this.W) {
                     var2 = this.d;
                     var2 = (this.e + vo.u - var2) / this.i;
                  }

                  this.E = var2;
                  this.L();
                  this.v();
               }
            }

            vo.G8 = false;
         }
      }

      if (vo.G8) {
         if (!this.y) {
            this.W = false;
            vo.j = null;
            if (S != null) {
               S.l();
            }
         }

         this.y = false;
         vo.G8 = false;
      }

      if (var1) {
         this.e = this.E * this.i - this.P / 2 + this.i / 2;
         if (this.e > this.a) {
            this.e = this.a;
            return;
         }

         if (this.e < 0) {
            this.e = 0;
         }
      }

   }

   public final void g() {
      this.e = this.E * this.i - this.P / 2 + this.i / 2;
      if (this.e > this.a) {
         this.e = this.a;
      } else {
         if (this.e < 0) {
            this.e = 0;
         }

      }
   }

   public final void y(Graphics var1) {
      label117: {
         boolean var2 = _j.c();
         var1.translate(0, this.b);
         if (this.W) {
            vo.U(var1);
            vo.GU.f(var1, this.d, this.u, this.P, this.T);
            var1.translate(this.d + _9.M + 2, this.u + _9.M + 2);
            var1.setClip(0, 0, this.P - (_9.M << 1) - 4, this.i);
            var1.translate(-this.p, 0);
            int var3;
            if ((var3 = this.p / this.i) < 0) {
               var3 = 0;
            }

            int var4;
            if ((var4 = var3 + this.P / this.i + 2) > this.I) {
               var4 = this.I;
            }

            if (!super.B) {
               w1.K(var1, this.E * this.i, 0, this.i, this.i);
            }

            int var5 = var3;

            label121: {
               li var10000;
               while(true) {
                  if (var5 < var4) {
                     var10000 = (li)this.s.elementAt(var5);
                     if (!var2) {
                        break;
                     }

                     var10000.O(var1, var5 * this.i + this.i / 2, this.i / 2);
                     ++var5;
                     if (var2) {
                        continue;
                     }
                  }

                  if (this.E < 0 || this.E >= this.s.size()) {
                     break label121;
                  }

                  var10000 = (li)this.s.elementAt(this.E);
                  break;
               }

               li var10 = var10000;
               var1.setClip(this.p - 50, -100, this.p + vo.N + 100, this.T + 200);
               var3 = this.E * this.i + this.i / 2;
               if (this.I * this.i + (_9.M << 1) + 10 > vo.N) {
                  label103: {
                     var4 = vo.GA.Q(var10.R) / 2;
                     if (var3 - var4 < this.p) {
                        var3 = this.p + var4;
                        if (var2) {
                           break label103;
                        }
                     }

                     if (var3 + var4 > vo.N + this.p - 15) {
                        var3 = vo.N + this.p - var4 - 15;
                     }
                  }
               }

               vo.GA.R(var1, var10.R, var3, -_9.C - _9.M - 6 - (_9.j == 2 ? 15 : 0), 2);
            }

            vo.U(var1);
            if (var2) {
               break label117;
            }
         }

         if (this.I != 0) {
            label90: {
               var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
               vo.U(var1);
               if (_l.l) {
                  vo.GU.P(var1, this.d - 2, this.r - 7, this.P + 4, this.T + 15);
                  if (var2) {
                     break label90;
                  }
               }

               vo.GU.f(var1, this.d - 2, this.r - 7, this.P + 4, this.T + 15);
            }

            var1.setClip(this.d, this.r, this.P, this.T);
            var1.translate(this.d + 3, this.r + 1);
            var1.translate(0, -this.p);
            int var7 = (this.i - _9.U) / 2;
            int var9 = 0;

            while(var9 < this.I) {
               var1.setColor(0);
               if (!var2) {
                  return;
               }

               if (!this.B && var9 == this.E) {
                  label80: {
                     if (_l.l) {
                        var1.setColor((int)m);
                        var1.fillRect(0, var9 * this.i, this.P - 6, this.i);
                        if (var2) {
                           break label80;
                        }
                     }

                     vo.GU.C(var1, var9 * this.i, this.P - 6, this.i);
                  }
               }

               short var11 = 0;
               if (Z != null && var9 < Z.length && Z[var9] != -1 && k9.I(Z[var9]) != null) {
                  var11 = k9.I(Z[var9]).p;
                  k9.J(var1, Z[var9], 3, var9 * this.i + var7 + 1, 0);
               }

               label74: {
                  if (_l.l) {
                     vo.GA.R(var1, ((li)this.s.elementAt(var9)).R, var11 + 5, var9 * this.i + var7, 0);
                     if (var2) {
                        break label74;
                     }
                  }

                  vo.GU.y(var1, ((li)this.s.elementAt(var9)).R, var11 + 5, var9 * this.i + var7, 0);
               }

               ++var9;
               if (!var2) {
                  break;
               }
            }
         }
      }

      super.y(var1);
   }

   public final void i() {
      if (this.b != 0) {
         this.b += -this.b >> 1;
      }

      if (this.b == -1) {
         this.b = 0;
      }

      if (this.f != 0) {
         if (this.p < 0 || this.p > this.a) {
            this.f -= this.f / 4;
            this.p += this.f / 20;
            if (this.f / 10 <= 1) {
               this.f = 0;
            }
         }

         if (this.p < 0) {
            if (this.p < -this.Q / 2) {
               this.p = -this.Q / 2;
               this.e = 0;
               this.f = 0;
            }
         } else if (this.p > this.a) {
            if (this.p < this.a + this.Q / 2) {
               this.p = this.a + this.Q / 2;
               this.e = this.a;
               this.f = 0;
            }
         } else {
            this.p += this.f / 10;
         }

         this.e = this.p;
         this.f -= this.f / 10;
         if (this.f / 10 == 0) {
            this.f = 0;
         }
      } else if (this.p < 0) {
         this.e = 0;
      } else if (this.p > this.a) {
         this.e = this.a;
      }

      if (this.p != this.e) {
         this.n = this.e - this.p << 2;
         this.h += this.n;
         this.p += this.h >> 4;
         this.h &= 15;
      }

      if (this.r > this.u) {
         int var1;
         if ((var1 = this.r - this.u >> 2) <= 0) {
            var1 = 1;
         }

         this.r -= var1;
      }

      this.r = this.u;
   }

   static {
      long var8 = 528424991947202493L;
      long var10002 = 9088235314693215788L ^ var8;
      int var10001 = -1;
      m = var10002;
      long var0 = 3884330275077400608L;
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "\u000f+ú_££Åa¬5\u009eÂ\"×b¯";
      int var5 = "\u000f+ú_££Åa¬5\u009eÂ\"×b¯".length();
      int var2 = 0;

      label23:
      while (var2 < var5) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var10003 = -1;

         innerLoop: while(true) {
            long var17 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var17;
                  if (var2 >= var5) {
                     c = var6;
                     q = new Long[4];
                     break innerLoop;
                  }
                  break;
               default:
                  var10000[var10001] = var17;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "{&:æû1\u0096×\u001b\u0002è\u0013\u008cñô6";
                  var5 = "{&:æû1\u0096×\u001b\u0002è\u0013\u008cñô6".length();
                  var2 = 0;
            }

            var10001 = var2;
            var2 += 8;
            var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 7191) & 32767;
      if (q[var3] == null) {
         q[var3] = new Long(c[var3] ^ var1);
      }

      return q[var3];
   }
}
