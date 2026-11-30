import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class th {
   private int o;
   private int D;
   private int K;
   private int T;
   private int B;
   private static byte k;
   private static byte x;
   public static ta t;
   public static boolean i;
   private static boolean Q;
   private Image R;
   private static final String[] a;
   private static final long b;

   public final void b(byte var1) {
      if (!i && GameMidlet.a.w != -1) {
         String[] var2 = a;
         cs.F(var2[0]);
         this.R = cs.r(var2[1]);
         cs.V();
         x = var1;
         if (var1 == 1) {
            qq.W().u = qq.W().j = t.e * _9.j - vo.f - 300;
         }

         this.D = m9.Q * m9.z + (vo.O != 0 ? vo.y : 0) / _9.j + 20 * _9.j;
         this.o = t.e + 300;
         this.K = this.T = 15;
         this.B = 0;
         k = 1;
         i = true;
         GameMidlet.a.B((byte)-1);
         qq.n = true;
         Q = false;
         if (x == 1) {
            GameMidlet.a.Z = true;
         }
      }

   }

   public final void d() {
      boolean var1 = _j.c();
      if ((k == 1 && x == 1 || k == -1 && x == -1) && x == -1 && !Q) {
         sa.r().D(8);
         GameMidlet.a.Z = true;
         Q = true;
      }

      this.o -= this.K;
      this.B += tn.h(this.T - this.K / 2);
      if (this.B >= 20) {
         this.B = 0;
         this.K -= k;
         if (this.K == 0) {
            k = -1;
            this.T = (int)b;
            GameMidlet.a.f(this.o, t.X);
            GameMidlet.a.B((byte)0);
            qq.n = false;
            GameMidlet.a.Z = false;
            if (vo.Gh && w9.g().O()) {
               label68: {
                  if (m9.r == 9) {
                     (vo.Gx = new d4()).C();
                     if (var1) {
                        break label68;
                     }
                  }

                  if (x == 1 && m9.r == 25) {
                     (vo.Gx = new d4()).U(d9.q);
                     if (var1) {
                        break label68;
                     }
                  }

                  if (m9.r == 13 && d4.T < 8) {
                     (vo.Gx = new d4()).H();
                     if (var1) {
                        break label68;
                     }
                  }

                  if (x == 1 && m9.r == 23) {
                     (vo.Gx = new d4()).S();
                  }
               }
            }
         }
      }

      if ((this.o + 58) * _9.j < qq.W().u) {
         i = false;
         if (x == -1) {
            vo.e();
         }
      }

   }

   public final void G(Graphics var1) {
      int var2 = 0;
      if (this.K > 1) {
         var2 = vo.v % 6 < 3 ? 1 : 0;
      }

      var1.drawImage(this.R, this.o * _9.j, (this.D + var2) * _9.j - this.R.getHeight(), 17);
   }

   static {
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "N\u001bQT\u0019\bC\u0017\u0003Y@\u0007";
      int var6 = "N\u001bQT\u0019\bC\u0017\u0003Y@\u0007".length();
      char var3 = '\b';
      int var2 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var2;
            char[] var10003 = var4.substring(var2, var2 + var3).toCharArray();
            int var10004 = var10003.length;
            int var8 = 0;
            byte var17 = 67;
            var10002 = var10003;
            int var10 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 67;
               var10006 = var8;
            } else {
               var17 = 67;
               var10 = var10004;
               if (var10004 <= var8) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 67;
               var10006 = var8;
            }

            while(true) {
               int var32 = var10005[var10006];
               switch (var8 % 7) {
                  case 0:
                     var32 = 34;
                     break;
                  case 1:
                     var32 = 48;
                     break;
                  case 2:
                     var32 = 125;
                     break;
                  case 3:
                     var32 = 122;
                     break;
                  case 4:
                     var32 = 63;
                     break;
                  case 5:
                     var32 = 101;
                     break;
                  default:
                     var32 = 97;
               }

               var10005[var10006] = (char)(var32 ^ var10004 ^ var32);
               ++var8;
               if (var17 == 0) {
                  var10006 = var17;
                  var10005 = var10002;
                  var10004 = var17;
               } else {
                  if (var10 <= var8) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var17;
                  var10006 = var8;
               }
            }
         }

         String var23 = new String(var10002);
         boolean var12 = true;
         var7[var5++] = var23;
         if ((var2 += var3) >= var6) {
            a = var7;
            long var0 = 6762255019372893500L;
            long var16 = 842728842015724852L ^ var0;
            var12 = true;
            b = var16;
            i = false;
            Q = false;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }
}
