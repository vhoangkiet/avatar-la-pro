import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class kp {
   public boolean t;
   public final String k;
   public final li S;
   public final li h;
   public final Vector z = new Vector();
   public String d = "";
   public final int v;
   public final boolean I;
   public int Q;
   private static final int V;
   public static int O;
   private static int R;
   private static int D;
   private static int q;
   public static int e;
   private int a = 0;
   private int B;
   private int i;
   private boolean N = false;
   private long L;
   private long Y;
   private static final String c;
   private static final long f;

   public kp(String var1, int var2, li var3, li var4, boolean var5) {
      this.k = var1;
      this.v = var2;
      this.S = var3;
      this.I = var5;
      if (var4 == null && _f.S != null) {
         this.h = _f.S.A;
      } else {
         this.h = var4;
      }

      this.U();
      this.s();
      this.t = true;
   }

   private void U() {
      this.Q = w1.W().V - w1.o - (_9.M << 1) - 7 - (this.I ? _f.W.A : 0);
   }

   public final void P(String var1, String var2) {
      this.t = true;
      this.Q(var1 + c + var2);
   }

   public final void Q(String var1) {
      Vector var4;
      int var2 = (var4 = vo.GO.z(var1, vo.N - ((_f.o << 1) + 30 + 10 * (_9.j - 1)))).size();

      for(int var3 = 0; var3 < var2; ++var3) {
         this.z.addElement(var4.elementAt(var3));
         if (this.z.size() > 100) {
            this.z.removeElementAt(0);
         }
      }

      if (_f.l().I(_f.l().b) == this) {
         this.u();
      }

   }

   public final void u() {
      int var1 = this.z.size();
      wh.C().N(var1 * V, this.Q);
      if ((e = var1 * V - this.Q) < 0) {
         e = 0;
      }

      if (tn.h(O - e) <= V) {
         O = e;
      }

   }

   public final void Q(Graphics var1) {
      wh.C().o(var1, vo.N - 50);
      var1.setClip(0, 0, vo.N - (_f.o << 1), this.Q + 4);
      var1.translate(0, -R);
      int var2;
      if ((var2 = R / V) < 0) {
         var2 = 0;
      }

      int var3;
      if ((var3 = var2 + this.Q / V + 1) > this.z.size()) {
         var3 = this.z.size();
      }

      for(int var5 = var2; var5 < var3; ++var5) {
         String var4 = (String)this.z.elementAt(var5);
         vo.GO.R(var1, var4, 10 * _9.j, var5 * V + 5, 0);
      }

   }

   public final void p() {
      boolean var1;
      boolean var2;
      label113: {
         ++this.L;
         boolean var10000 = _j.R();
         var2 = false;
         var1 = var10000;
         if (vo.GS[2]) {
            var2 = true;
            O -= V;
            if (!var1) {
               break label113;
            }
         }

         if (vo.GS[8]) {
            O += V;
            var2 = true;
         }
      }

      if (vo.r) {
         vo.r = false;
         this.a = R;
         this.N = true;
         this.B = 0;
      }

      if (this.N) {
         if (vo.W) {
            if (vo.v % 3 == 0) {
               this.i = vo.D;
               this.Y = this.L;
            }

            this.B = 0;
            if ((O = this.a + vo.Z()) < 0 || O > e) {
               O = this.a + vo.Z() / 2;
            }

            R = O;
         }

         if (vo.G8) {
            int var3 = (int)(this.L - this.Y);
            int var4;
            if (tn.h(var4 = this.i - vo.D) > 40 && var3 < 10 && O > 0 && O < e) {
               this.B = var4 / var3 * 10;
            }

            this.Y = f;
         }
      }

      if (var2) {
         if (O < 0) {
            O = 0;
         }

         if (O > e) {
            O = e;
         }
      }

      label117: {
         if (this.B != 0) {
            if (R < 0 || R > e) {
               this.B -= this.B / 4;
               R += this.B / 20;
               if (this.B / 10 <= 1) {
                  this.B = 0;
               }
            }

            label119: {
               if (R < 0) {
                  if (R >= -this.Q / 2) {
                     break label119;
                  }

                  R = -this.Q / 2;
                  O = 0;
                  this.B = 0;
                  if (!var1) {
                     break label119;
                  }
               }

               if (R > e) {
                  if (R >= e + this.Q / 2) {
                     break label119;
                  }

                  R = e + this.Q / 2;
                  O = e;
                  this.B = 0;
                  if (!var1) {
                     break label119;
                  }
               }

               R += this.B / 10;
            }

            O = R;
            this.B -= this.B / 10;
            if (this.B / 10 != 0) {
               break label117;
            }

            this.B = 0;
            if (!var1) {
               break label117;
            }
         }

         if (R < 0) {
            O = 0;
            if (!var1) {
               break label117;
            }
         }

         if (R > e) {
            O = e;
         }
      }

      if (R != O) {
         q = O - R << 2;
         D += q;
         R += D >> 4;
         D &= 15;
      }

      wh.C().r(R, O);
   }

   public final void s() {
      this.U();
      R = 0;
      O = 0;
      this.u();
      O = R;
   }

   static {
      char[] var10003 = "F\u0019".toCharArray();
      int var10004 = var10003.length;
      int var2 = 0;
      byte var13 = 32;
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
         var10007 = 32;
         var10006 = (char)var21;
         switch (var2 % 7) {
            case 0:
               var21 = 92;
               break;
            case 1:
               var21 = 25;
               break;
            case 2:
               var21 = 88;
               break;
            case 3:
               var21 = 56;
               break;
            case 4:
               var21 = 111;
               break;
            case 5:
               var21 = 87;
               break;
            default:
               var21 = 21;
         }
      } else {
         var13 = 32;
         var4 = var10004;
         if (var10004 <= var2) {
            String var19 = new String(var10003);
            var4 = -1;
            c = var19;
            long var3 = 8656742935825693856L;
            long var12 = -8656742935825693857L ^ var3;
            var4 = -1;
            f = var12;
            V = vo.GO.n();
            return;
         }

         var15 = var10003;
         var10005 = var2;
         var21 = var10003[var2];
         var10007 = 32;
         var10006 = (char)var21;
         switch (var2 % 7) {
            case 0:
               var21 = 92;
               break;
            case 1:
               var21 = 25;
               break;
            case 2:
               var21 = 88;
               break;
            case 3:
               var21 = 56;
               break;
            case 4:
               var21 = 111;
               break;
            case 5:
               var21 = 87;
               break;
            default:
               var21 = 21;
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
                  var21 = 92;
                  break;
               case 1:
                  var21 = 25;
                  break;
               case 2:
                  var21 = 88;
                  break;
               case 3:
                  var21 = 56;
                  break;
               case 4:
                  var21 = 111;
                  break;
               case 5:
                  var21 = 87;
                  break;
               default:
                  var21 = 21;
            }
         } else {
            if (var4 <= var2) {
               String var18 = new String(var10002);
               var4 = -1;
               c = var18;
               long var0 = 8656742935825693856L;
               long var11 = -8656742935825693857L ^ var0;
               var4 = -1;
               f = var11;
               V = vo.GO.n();
               return;
            }

            var15 = var10002;
            var10005 = var2;
            var21 = var10002[var2];
            var10007 = var13;
            var10006 = (char)var21;
            switch (var2 % 7) {
               case 0:
                  var21 = 92;
                  break;
               case 1:
                  var21 = 25;
                  break;
               case 2:
                  var21 = 88;
                  break;
               case 3:
                  var21 = 56;
                  break;
               case 4:
                  var21 = 111;
                  break;
               case 5:
                  var21 = 87;
                  break;
               default:
                  var21 = 21;
            }
         }
      }
   }
}
