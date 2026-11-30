import javax.microedition.lcdui.Graphics;

public final class md extends mf {
   public short X;
   public short h;
   public short s;
   public short o;
   public int x;
   private int Q = 0;
   private int a = 0;
   public long C;
   public byte[] q;
   public byte[] J;
   private static final String c;
   private static final long d;

   public final void S() {
      boolean var1 = _j.c();
      if (System.currentTimeMillis() - this.C >= d) {
         if (this.x > 0) {
            --this.x;
            if (this.x == 0) {
               ep.u().W((byte)83);
               ep.u().U();
            }
         }

         this.C = System.currentTimeMillis();
         qs var2;
         if ((var2 = t1.m(this.h)).p > 0 && this.Q == 0) {
            this.Q = var2.p / 3 << 1;
            this.a = var2.s / 2;
            if (this.o > 0) {
               int var4 = tn.W(3) + 3;
               this.q = new byte[var4];
               this.J = new byte[var4];
               int var3 = 0;

               while(var3 < var4) {
                  this.q[var3] = (byte)(tn.W(this.Q - 10) - (this.Q - 10) / 2);
                  this.J[var3] = (byte)(tn.W(this.a - 10) - (this.a - 10) / 2);
                  ++var3;
                  if (!var1) {
                     break;
                  }
               }
            }
         }
      }

   }

   public final void V(Graphics var1) {
      boolean var2 = _j.c();
      if (super.u >= 0 || super.H * mb.P + this.Q / 2 >= qq.W().u && super.H * mb.P - this.Q / 2 <= qq.W().u + vo.N) {
         int var3;
         Graphics var10000;
         short var10001;
         int var10002;
         label43: {
            t1.o(var1, this.h, super.H * mb.P, super.G * mb.P, 33);
            if (this.o > 0 && this.q != null) {
               var3 = 0;

               while(var3 < this.q.length) {
                  var10000 = var1;
                  var10001 = this.s;
                  var10002 = super.H * mb.P + this.q[var3];
                  if (!var2) {
                     break label43;
                  }

                  t1.o(var1, var10001, var10002, super.G * mb.P - (t1.m(this.h).s / 2 + 5) + this.J[var3], 3);
                  ++var3;
                  if (!var2) {
                     break;
                  }
               }
            }

            var3 = t1.m(this.h).s + _9.C;
            if (this.x > 0) {
               var3 += _9.N;
            }

            var10000 = var1;
            var10001 = this.s;
            var10002 = (super.H - 8) * mb.P;
         }

         t1.o(var10000, var10001, var10002, super.G * mb.P - var3, 3);
         vo.GA.R(var1, c + this.X, super.H * mb.P, super.G * mb.P - var3 - _9.C / 2, 0);
         if (this.x > 0) {
            int var4 = this.x / 3600;
            int var5 = (this.x - var4 * 3600) / 60;
            int var6 = this.x - var4 * 3600 - var5 * 60;
            vo.p.R(var1, var4 + ":" + var5 + ":" + var6, (super.H + 3) * mb.P, super.G * mb.P - var3 + vo.GA.n() / 2 + 2 * mb.P, 2);
         }
      }

   }

   static {
      char[] var10003 = "\t<".toCharArray();
      int var10004 = var10003.length;
      int var2 = 0;
      byte var13 = 58;
      char[] var10002 = var10003;
      int var4 = var10004;
      char[] var15;
      byte var21;
      int var10005;
      char var10006;
      byte var10007;
      if (var10004 <= 1) {
         var15 = var10003;
         var10005 = var2;
         var21 = var10003[var2];
         var10007 = 58;
         var10006 = (char)var21;
         switch (var2 % 7) {
            case 0:
               var21 = 127;
               break;
            case 1:
               var21 = 112;
               break;
            case 2:
               var21 = 118;
               break;
            case 3:
               var21 = 38;
               break;
            case 4:
               var21 = 45;
               break;
            case 5:
               var21 = 23;
               break;
            default:
               var21 = 58;
         }
      } else {
         var13 = 58;
         var4 = var10004;
         if (var10004 <= var2) {
            String var19 = new String(var10003);
            var4 = -1;
            c = var19;
            long var3 = 4958994370237764012L;
            long var12 = 4958994370237764164L ^ var3;
            var4 = -1;
            d = var12;
            return;
         }

         var15 = var10003;
         var10005 = var2;
         var21 = var10003[var2];
         var10007 = 58;
         var10006 = (char)var21;
         switch (var2 % 7) {
            case 0:
               var21 = 127;
               break;
            case 1:
               var21 = 112;
               break;
            case 2:
               var21 = 118;
               break;
            case 3:
               var21 = 38;
               break;
            case 4:
               var21 = 45;
               break;
            case 5:
               var21 = 23;
               break;
            default:
               var21 = 58;
         }
      }

      while(true) {
         var15[var10005] = (char)(var10006 ^ var10007 ^ var21);
         ++var2;
         if (var13 == 0) {
            var15 = var10002;
            var10005 = var13;
            var21 = var10002[var13];
            var10007 = var13;
            var10006 = (char)var21;
            switch (var2 % 7) {
               case 0:
                  var21 = 127;
                  break;
               case 1:
                  var21 = 112;
                  break;
               case 2:
                  var21 = 118;
                  break;
               case 3:
                  var21 = 38;
                  break;
               case 4:
                  var21 = 45;
                  break;
               case 5:
                  var21 = 23;
                  break;
               default:
                  var21 = 58;
            }
         } else {
            if (var4 <= var2) {
               String var18 = new String(var10002);
               var4 = -1;
               c = var18;
               long var0 = 4958994370237764012L;
               long var11 = 4958994370237764164L ^ var0;
               var4 = -1;
               d = var11;
               return;
            }

            var15 = var10002;
            var10005 = var2;
            var21 = var10002[var2];
            var10007 = var13;
            var10006 = (char)var21;
            switch (var2 % 7) {
               case 0:
                  var21 = 127;
                  break;
               case 1:
                  var21 = 112;
                  break;
               case 2:
                  var21 = 118;
                  break;
               case 3:
                  var21 = 38;
                  break;
               case 4:
                  var21 = 45;
                  break;
               case 5:
                  var21 = 23;
                  break;
               default:
                  var21 = 58;
            }
         }
      }
   }
}
