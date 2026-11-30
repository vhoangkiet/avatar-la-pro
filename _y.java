import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class _y extends _j {
   public static _y G;
   private Vector W;
   private int f = 0;
   private int s = 0;
   private _j r;
   private li Z;
   private li t;
   private li a;
   private Image m;
   private int w;
   private int S;
   private int o;
   private int l;
   private int x;
   private int L;
   private int e;
   private static final String[] b;
   private static final long c;

   public static _y d() {
      if (G == null) {
         G = new _y();
      }

      return G;
   }

   public final void A(_j var1) {
      this.U();
      this.s = 0;
      super.K = 0;
      this.r = var1;
      this.F();
      super.P();
   }

   public final void U() {
      if (this.m == null) {
         String[] var2 = b;
         cs.F(var2[0]);
         this.m = cs.r(var2[3]);
         cs.V();
      }

      String var1;
      if (m9.r == 25) {
         this.f = 1;
         var1 = cx.GO[1];
         ep.u().X(0, 0);
         vo.e();
      } else {
         var1 = cx.GO[0];
         this.f = 0;
      }

      this.u();
      w1.W().e(var1, this.o, this.l, 2);
      if (_l.l) {
         w1.W().R = 25 + _j.y + 1;
      }

      this.S = w1.W().R;
      this.J();
   }

   public final void Z(int var1, boolean var2) {
      if (var2 && super.K == var1) {
         if (super.g != null) {
            super.g.r();
         } else if (super.X != null) {
            super.X.r();
         }
      }

      super.Z(var1, var2);
   }

   public final void K(int var1, int var2) {
      label69: {
         try {
            switch (var1) {
               case 0:
                  vo.G0.k = false;
                  this.r.P();
                  this.m = null;
                  return;
               case 1:
               case 2:
                  break label69;
               case 100:
                  break;
               default:
                  return;
            }
         } catch (Exception var8) {
            throw a(var8);
         }

         try {
            if (vo.J.v.L().equals("")) {
               return;
            }

            var2 = Integer.parseInt(vo.J.v.L());

            ep var10000;
            int var10001;
            byte var10002;
            label51: {
               try {
                  var10000 = ep.u();
                  var10001 = var2;
                  if (super.K == 0) {
                     var10002 = 1;
                     break label51;
                  }
               } catch (Exception var6) {
                  throw a(var6);
               }

               var10002 = 0;
            }

            var10000.X(var10001, var10002);
            vo.e();
            return;
         } catch (Exception var7) {
            return;
         }
      }

      try {
         if (this.f != 0) {
            vo.J.x(cx.J, 100, 1);
            return;
         }
      } catch (Exception var5) {
         throw a(var5);
      }

      String[] var4 = b;
      ve var9;
      if ((var9 = (ve)this.W.elementAt(super.K)).T.indexOf(var4[2]) != -1) {
         String var17 = vo.S.w(var9.T, var4[4], GameMidlet.a.S);
         vo.U(cx.Jv, new mj(var17));
      } else {
         var4 = b;
         if (var9.T.indexOf(var4[5]) != -1) {
            String var15 = var9.T.substring(0, var9.T.indexOf(var4[7]) + var4[7].length());
            var15 = vo.S.w(var9.T, var15, "");
            String var10 = var9.x;
            q5[] var3;
            (var3 = new q5[2])[0] = new q5();
            var3[1] = new q5();
            var3[0].c(0);
            var3[1].c(1);
            _a.S().t(var3, var10, cx.P, new li(cx.J8, new q2(this, var15, var3)));
            vo.E = _a.S();
         } else {
            var4 = b;
            if (var9.T.indexOf(var4[6]) == -1) {
               vo.e();
               String var14 = var9.A;
               sa.r().W((byte)-91);
               sa.r().H(var14);
               sa.r().U();
            } else {
               var4 = b;
               String var12 = var9.T.substring(0, var9.T.indexOf(var4[1]) + var4[1].length());
               var12 = vo.S.w(var9.T, var12, "");
               sj.V().W((byte)-76);
               sj.V().H(var12);
               sj.V().U();
               vo.e();
            }
         }
      }
   }

   public final void F() {
      this.Z = new li(cx.GO[0], 1);
      super.X = this.Z;
      this.t = new li(cx.dZ, 2);
      super.g = this.t;
      this.a = new li(cx.dp, 0);
      super.J = this.a;
   }

   public _y() {
      new ta(0, 1);
      this.L = 0;
      this.e = -1;
   }

   public final void y(Graphics var1) {
      boolean var2;
      label58: {
         var2 = _j.c();
         vo.U(var1);
         if (_l.l) {
            vo.GU.y(var1);
            vo.GU.V(var1, cx.dR.toUpperCase(), GameMidlet.a.kQ[0] + cx.Gu, GameMidlet.a.kQ[2] + cx.Ji);
            if (var2) {
               break label58;
            }
         }

         if (this.r != null) {
            this.r.v(var1);
         }
      }

      if (_a.S == null || vo.E != _a.S) {
         label48: {
            if (!_l.l) {
               w1.W().F(var1);
               var1.translate(0, this.S + w1.o + _9.M);
               var1.setClip(this.w + 5, 0, this.o - 10, w1.W().V - w1.o - 2 * _9.M);
               if (var2) {
                  break label48;
               }
            }

            var1.translate(0, this.S);
            var1.setClip(this.w + 5, 0, this.o - 10, this.l);
         }

         label62: {
            if (this.s == 1) {
               int var3 = (this.l - w1.o + (_9.M << 1)) / 6;
               vo.GO.R(var1, cx.BU + GameMidlet.a.S, this.w + this.o / 2, var3 / 2, 2);
               if (!_6._e) {
                  vo.GO.R(var1, cx.Je + b[8] + GameMidlet.a.F, this.w + this.o / 2, var3 / 2 + var3, 2);
               }

               vo.GO.R(var1, GameMidlet.a.kQ[2] + cx.Ji, this.w + this.o / 2, var3 / 2 + (var3 << 1), 2);
               if (_6._e) {
                  vo.GO.R(var1, d9.J(), this.w + this.o / 2, var3 / 2 + var3 * 3, 2);
               }

               if (var2) {
                  break label62;
               }
            }

            var1.translate(0, -uc.I);
            if (this.f == 0) {
               this.H(var1);
               if (var2) {
                  break label62;
               }
            }

            this.e(var1);
         }

         if (vo.Gx == null || !d4.u) {
            super.y(var1);
         }

         vo.M(var1);
      }

   }

   public final void u(Vector var1) {
      this.u();
      this.W = var1;
      this.J();
      this.L = 0;
   }

   private void J() {
      if (this.W != null) {
         this.W.size();
         int var1 = this.W.size() * this.x;
         int var2 = this.W.size();
         if (m9.r == 25) {
            var1 = this.x << 1;
            var2 = 2;
         }

         vo.G0.C(this.w, this.S + (!_l.l ? w1.o + _9.M : 0), this.o, this.x, this.o, var1, this.o, this.l - (w1.o + 2 * _9.M) - _9.M, var2);
      }

   }

   private void u() {
      if (_l.l) {
         this.o = vo.N + 8;
         this.l = vo.m - 25 - _j.y + (_9.M << 1);
      } else {
         this.o = _t.o().x;
         this.l = _t.o().q;
      }

      this.x = _j.i;
      this.w = vo.f - this.o / 2;
   }

   private void e(Graphics var1) {
      for(int var2 = 0; var2 < 2; ++var2) {
         if (!super.B && var2 == super.K) {
            vo.GU.u(var1, this.w + 3 * _9.j, var2 * this.x + 5, this.o - 6 * _9.j, this.x);
         }

         vo.S.R(var1, cx.u[var2], this.w + 10 + (super.K == var2 ? this.L : 0), var2 * this.x + 5 + this.x / 2 - _9.U / 2, 0);
      }

   }

   private void H(Graphics var1) {
      int var2 = this.m.getWidth() + 14;
      int var3 = this.W.size();

      for(int var4 = 0; var4 < var3; ++var4) {
         if (var4 == super.K && !super.B) {
            if (_l.l) {
               var1.setColor((int)c);
               var1.fillRect(this.w, var4 * this.x, this.o - 3 * _9.j, this.x);
            } else {
               vo.GU.u(var1, this.w + 6, var4 * this.x, this.o - 6 * _9.j, this.x);
            }
         }

         var1.drawImage(this.m, this.w + var2 / 2, var4 * this.x + this.x / 2, 3);
      }

      for(int var6 = 0; var6 < var3; ++var6) {
         ve var5 = (ve)this.W.elementAt(var6);
         var1.setClip(this.w + var2 - 3, uc.I, this.o - var2 - 2, this.l - (!_l.l ? w1.o + 2 * _9.M : 0));
         vo.S.R(var1, var5.x, this.w + var2, var6 * this.x + this.x / 2 - _9.U / 2, 0);
      }

   }

   public final void l() {
      super.l();
      if (!_l.l) {
         if (vo.Gw[4] || vo.Gw[6]) {
            this.e();
         }

         if (vo.r && vo.S(0, w1.W().R, vo.N, w1.o)) {
            vo.r = false;
            this.e();
         }
      }

   }

   private void e() {
      String var1;
      if (this.s == 0) {
         this.s = 1;
         super.X = null;
         var1 = cx.GO[2];
      } else {
         if (this.f == 1) {
            var1 = cx.GO[1];
         } else {
            var1 = cx.GO[0];
         }

         this.s = 0;
      }

      w1.W().F(var1, this.s);
   }

   public final void A(int var1) {
   }

   public final void i() {
      if (this.r != null) {
         this.r.i();
      }

      int var2;
      if (this.f == 0) {
         ve var1 = (ve)this.W.elementAt(super.K);
         var2 = vo.S.Q(var1.x);
      } else {
         var2 = vo.S.Q(cx.u[super.K]);
      }

      if (var2 > this.o - 20) {
         this.L += this.e;
         if (this.L <= -(var2 - (this.o - 30))) {
            this.e = 1;
         }

         if (this.L > 0) {
            this.e = -1;
         }
      } else {
         this.L = 0;
      }

      if (this.s == 0) {
         if (m9.r != 25) {
            super.X = this.Z;
            super.g = null;
         } else {
            super.X = null;
            super.g = this.t;
         }
      } else {
         super.X = null;
         super.g = null;
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var7 = new String[9];
      int var5 = 0;
      String var4 = "Q_]I\u0003 T\b\n-\\NM\u000b|{\u001fI\u0006\u0007\u0016MHKT!\u001a\u0004\u001dVUU\t>LO^\u001c`T\u0013\\\u0007\u0010XLO\u0006k\u000f\n-\\NM\u000b|{\u001fI\u0006";
      int var6 = "Q_]I\u0003 T\b\n-\\NM\u000b|{\u001fI\u0006\u0007\u0016MHKT!\u001a\u0004\u001dVUU\t>LO^\u001c`T\u0013\\\u0007\u0010XLO\u0006k\u000f\n-\\NM\u000b|{\u001fI\u0006".length();
      char var3 = '\b';
      int var10 = -1;

      label55:
      while(true) {
         byte var10000 = 30;
         ++var10;
         String var10001 = var4.substring(var10, var10 + var3);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var28 = var10001.toCharArray();
               int var10004 = var28.length;
               int var8 = 0;
               byte var31 = var10000;
               var23 = var28;
               int var16 = var10004;
               char[] var40;
               int var10006;
               if (var10004 <= 1) {
                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               } else {
                  var31 = var10000;
                  var16 = var10004;
                  if (var10004 <= var8) {
                     break label50;
                  }

                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               }

               while(true) {
                  int var49 = var40[var10006];
                  switch (var8 % 7) {
                     case 0:
                        var49 = 96;
                        break;
                     case 1:
                        var49 = 39;
                        break;
                     case 2:
                        var49 = 34;
                        break;
                     case 3:
                        var49 = 37;
                        break;
                     case 4:
                        var49 = 112;
                        break;
                     case 5:
                        var49 = 16;
                        break;
                     default:
                        var49 = 43;
                  }

                  var40[var10006] = (char)(var49 ^ var10004 ^ var49);
                  ++var8;
                  if (var31 == 0) {
                     var10006 = var31;
                     var40 = var23;
                     var10004 = var31;
                  } else {
                     if (var16 <= var8) {
                        break;
                     }

                     var40 = var23;
                     var10004 = var31;
                     var10006 = var8;
                  }
               }
            }

            String var39 = new String(var23);
            switch (var10002) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     b = var7;
                     long var0 = 1029144392637704736L;
                     long var26 = 2266783512966975031L ^ var0;
                     boolean var18 = true;
                     c = var26;
                     return;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label55;
                  }

                  var4 = "\u001eVBA\be\u0001\u0002J\u0017";
                  var6 = "\u001eVBA\be\u0001\u0002J\u0017".length();
                  var3 = 7;
                  var10 = -1;
            }

            var10000 = 16;
            ++var10;
            var10001 = var4.substring(var10, var10 + var3);
            var10002 = 0;
         }
      }
   }
}
