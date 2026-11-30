import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import vn.lapro.GameMidlet;

public final class vo extends vs implements Runnable, CommandListener {
   public static vo n;
   private static boolean L;
   public static final boolean[] Gw;
   public static final boolean[] P;
   public static final boolean[] GS;
   public static boolean W;
   public static boolean G8;
   public static boolean r;
   public static int u;
   public static int D;
   public static int Gj;
   public static int GR;
   public static long GC;
   public static int v;
   public static int N;
   public static int m;
   public static int f;
   public static int V;
   public static int T;
   private static boolean s;
   public static _j GB;
   public static dx Gv;
   public static _m j;
   public static d_ J;
   public static d1 Gs;
   private static int R;
   public static m9 q;
   public static uc G0;
   public static h4 g;
   public static _4 E;
   public static final Vector k;
   private static long[] o;
   public static final Vector d;
   public static d4 Gx;
   public static boolean F;
   private static boolean e;
   public static boolean C;
   public static boolean U;
   public static boolean K;
   public static boolean Gh;
   public static int GL;
   private static Command Y;
   private static Command Gr;
   private static final Object z;
   public static mr S;
   public static mr GA;
   public static mr a;
   public static mr GO;
   public static mr h;
   public static mr Ga;
   public static mr p;
   public static mr Z;
   public static mx GU;
   public static int y;
   private static int G;
   public static int i;
   public static int b;
   public static Image x;
   public static int O;
   private int B;
   private static boolean I;
   public static Image w;
   public static byte H;
   private long t = 0L;
   public static final Vector Q;
   private int M;
   private int X;
   private static Vector A;
   public static li Gp;
   public static final ta[] l;
   public static ta c;
   private static final String[] ab;
   private static final long[] bb;
   private static final Integer[] cb;
   private static final long[] db;
   private static final Long[] eb;

   public vo() {
      this.setFullScreenMode(true);
      N = this.getWidth();
      T = m = this.getHeight();
      qu.I();
      new cx();
      _9.j = 1;
      if (tn.R(GameMidlet.b) == null) {
         t1.R();
      }

      O = 0;
      S = new kv(0);
      GA = new kv(1);
      a = new kv(2);
      GO = new kv(3);
      h = new kv(4);
      Ga = new kv(5);
      p = new kv(6);
      Z = new kv(7);
      GU = new kq();
      _j.y = S.n() + 6;
      _9.z = (byte)GO.n();
      _9.C = (byte)GA.n();
      _9.U = (byte)S.n();
      _9.N = (byte)Ga.n();
      this.f();
      f = N / 2;
      V = m / 2;
      n = this;
      System.gc();
      q5.L(0);
      if (s = this.getKeyCode(8) == -20) {
         q5.L(1);
      }

      String[] var2 = ab;
      String var1;
      F = (var1 = System.getProperty(var2[3])).indexOf(var2[5]) == 0 || var1.indexOf(var2[6]) == 0;
      var2 = ab;
      e = var1.indexOf(var2[1]) == 0;
      var2 = ab;
      C = var1.indexOf(var2[12]) == 0;
      K = this.hasPointerEvents();
      if (F) {
         R = a(18830, 4359319482136676220L);
         if (var1.indexOf(ab[8]) == 0) {
            R = 1;
         }

         q5.L(3);
         this.setCommandListener(this);
         Gr = new Command(cx.dp, 2, 1);
         Y = new Command(cx.Gi, 1, 1);
         this.addCommand(Y);
         this.addCommand(Gr);
      }

      if (e) {
         R = a(5365, 924028663012694552L);
      }

      if (F || e) {
         o = new long[4];
      }

      q5.h(n.getGameAction(48) == 0 && n.getGameAction(49) == 0 && n.getGameAction(50) == 0 && n.getGameAction(51) == 0 && n.getGameAction(52) == 0 && n.getGameAction(53) == 0 && n.getGameAction(54) == 0 && n.getGameAction(55) == 0 && n.getGameAction(56) == 0 && n.getGameAction(57) == 0);
      tn.k();
      j = new __();
      Gv = new dx();
      new k9();
      J = new d_();
      q = new m9();
      G0 = new uc();
      _v.i().L();
      GU.m();
      if (this.hasPointerEvents()) {
         A = new Vector();
      }

      v();
      if ((i = (G = (int)(Runtime.getRuntime().totalMemory() / b(31604, 8892828085204614460L))) / 17) < 60) {
         i = a(24394, 1009537894253711778L);
      }

   }

   public static void v() {
      Gp = new li(cx.dk, -1);
      __.G().F();
      if (GB != null) {
         GB.F();
      }

   }

   public final void sizeChanged(int var1, int var2) {
      this.setFullScreenMode(true);
      this.f();
   }

   public final void f() {
      N = this.getWidth();
      m = this.getHeight();
      _9.Y = a(16037, 5532283955295432783L);
      if (N < 176) {
         _9.Y = a(17316, 5460656898132462932L);
      }

      if (_v.P && K) {
         g = new h4();
      } else {
         U = false;
         g = null;
      }

      T = m;
      f = N / 2;
      GU.m();
      V = m / 2;
      GU.i();
      if (j != null) {
         j = null;
      }

      if (_t.A != null) {
         _t.o().p();
      }

      qq.W().v(m9.r);
      if (_z.ah != null) {
         _z.A();
      }

      if (w1.i != null) {
         w1.W().P();
      }

      if (Gv != null) {
         Gv.P();
         Gv.i(Gv.r);
      }

      if (GB != null) {
         if (GB == _q.Ip) {
            _q.x();
         }

         if (_u.G == GB) {
            _u.G.K();
         }

         if (_f.S != null) {
            _f.S.g();
         }

         if (_w.wc != null) {
            _w.S().w();
         }

         if (_i.Z == GB) {
            _i.Z.H();
         }

         if (_g.x == GB) {
            _g.x.Q();
         }
      }

      if (J != null) {
         J.N();
      }

      if (dj.Q != null) {
         dj.n().Z();
      }

      if (_1.G != null) {
         _1.Z().K();
      }

      if (K && _j.n == null) {
         String[] var1 = ab;
         cs.F(var1[11]);
         _j.n = cs.r(var1[15]);
         _j.R = cs.r(var1[17]);
         cs.V();
      }

      if (GB != null) {
         if (GB == _r.t) {
            _r.E().G();
         }

         if (GB == _v.G) {
            _v.i().L();
         }

         if (GB == _c.R()) {
            _c.R().t();
         }

         if (GB == _y.d()) {
            _y.d().U();
         }

         if (E != null) {
            E = null;
         }
      }

   }

   public static void B(String var0) {
      if (!_l.l && !var0.equals("")) {
         mh var1;
         (var1 = new mh(var0, -S.Q(var0))).H = N + 10;
         d.addElement(var1);
         if (H == 0) {
            H = 1;
         }

         if (var0.indexOf(ab[4]) != -1 && !ti.I) {
            int var2 = Integer.parseInt(qu.R(var0));
            if (GameMidlet.a.a != null) {
               GameMidlet.a.a.interrupt();
               GameMidlet.a.a = null;
            }

            GameMidlet.a.a = new sk(var2);
            GameMidlet.a.a.start();
         }
      }

   }

   public static void D() {
      if (!w9.g().O()) {
         int var0;
         if ((var0 = _r.E().K - 1) < 0) {
            var0 = 0;
         }

         StringBuffer var10000 = new StringBuffer();
         String[] var1 = ab;
         String var2 = var10000.append(var1[7]).append(GameMidlet.b[_v.i().O[4]][_r.E().e][var0]).append(":").append(GameMidlet.a[_v.i().O[4]][_r.E().e][var0]).toString();
         if (F) {
            var2 = _v.c ? var2 + var1[2] : var2 + ab[10];
         }

         w9.g().r(var2);
         sa.r().D();
      }

   }

   public final void J() {
      if (!I) {
         (new Thread(this)).start();
      }

      I = true;
      w9.g().O();
   }

   public final void run() {
      // $FF: Couldn't be decompiled
   }

   public final void E(int var1) {
      GC = System.currentTimeMillis();
      if (GL == -1) {
         this.t = System.currentTimeMillis();
         if (s) {
            switch (this.getGameAction(var1)) {
               case 1:
                  GS[2] = true;
                  Gw[2] = true;
                  return;
               case 2:
                  GS[4] = true;
                  Gw[4] = true;
                  return;
               case 3:
               case 4:
               case 7:
               default:
                  if (var1 == -21) {
                     var1 = -6;
                  } else if (var1 == -22) {
                     var1 = -7;
                  }
                  break;
               case 5:
                  GS[6] = true;
                  Gw[6] = true;
                  return;
               case 6:
                  GS[8] = true;
                  Gw[8] = true;
                  return;
               case 8:
                  GS[5] = true;
                  Gw[5] = true;
                  return;
            }
         } else if (F) {
            long var2 = System.currentTimeMillis() / b(14558, 4300680059539439255L);
            switch (var1) {
               case -8:
                  GS[5] = true;
                  Gw[5] = true;
                  return;
               case -7:
               case -6:
               case -5:
               case -4:
               case -3:
               case -2:
               case -1:
               case 0:
               case 3:
               case 4:
               default:
                  break;
               case 1:
                  o[0] = var2;
                  GS[2] = true;
                  Gw[2] = true;
                  return;
               case 2:
                  o[1] = var2;
                  GS[4] = true;
                  Gw[4] = true;
                  return;
               case 5:
                  o[2] = var2;
                  GS[6] = true;
                  Gw[6] = true;
                  return;
               case 6:
                  o[3] = var2;
                  GS[8] = true;
                  Gw[8] = true;
                  return;
            }
         }

         if (Gs != null) {
            Gs.A(var1);
         } else if (E != null) {
            E.A(var1);
         } else if (j == null) {
            if (dj.k) {
               dj.n().G(var1);
            } else {
               GB.A(var1);
            }
         }

         if (e) {
            long var4 = System.currentTimeMillis() / b(31072, 1661738351543156524L);
            switch (var1) {
               case -39:
               case -2:
                  o[3] = var4;
                  break;
               case -38:
               case -1:
                  o[0] = var4;
                  break;
               case -4:
                  o[2] = var4;
                  break;
               case -3:
                  o[1] = var4;
            }
         }

         switch (var1) {
            case -39:
            case -2:
               GS[8] = true;
               Gw[8] = true;
               return;
            case -38:
            case -1:
               GS[2] = true;
               Gw[2] = true;
               return;
            case -22:
            case -7:
               GS[13] = true;
               Gw[13] = true;
               return;
            case -21:
            case -6:
               GS[12] = true;
               Gw[12] = true;
               return;
            case -5:
            case 10:
               GS[5] = true;
               Gw[5] = true;
               return;
            case -4:
               GS[6] = true;
               Gw[6] = true;
            default:
               return;
            case -3:
               GS[4] = true;
               Gw[4] = true;
               return;
            case 35:
               GS[11] = true;
               Gw[11] = true;
               return;
            case 42:
               GS[10] = true;
               Gw[10] = true;
         }
      }

   }

   public static boolean g(int var0) {
      if (Gw[var0]) {
         Gw[var0] = false;
         return true;
      } else {
         return false;
      }
   }

   public final void f(int var1) {
      if (s) {
         switch (this.getGameAction(var1)) {
            case 1:
               GS[2] = false;
               return;
            case 2:
               GS[4] = false;
               return;
            case 3:
            case 4:
            case 7:
            default:
               if (var1 == -21) {
                  var1 = -6;
               } else if (var1 == -22) {
                  var1 = -7;
               }
               break;
            case 5:
               GS[6] = false;
               return;
            case 6:
               GS[8] = false;
               return;
            case 8:
               GS[5] = false;
               return;
         }
      } else if (F && var1 == 27) {
         var1 = -7;
      }

      switch (var1) {
         case -39:
         case -2:
            if (!e && !F) {
               GS[8] = false;
            }

            P[8] = true;
            return;
         case -38:
         case -1:
            if (!e && !F) {
               GS[2] = false;
            }

            P[2] = true;
            return;
         case -22:
         case -7:
            GS[13] = false;
            P[13] = true;
            return;
         case -21:
         case -6:
            GS[12] = false;
            P[12] = true;
            return;
         case -5:
         case 10:
            GS[5] = false;
            P[5] = true;
            return;
         case -4:
            if (!e && !F) {
               GS[6] = false;
            }

            P[6] = true;
         default:
            return;
         case -3:
            if (!e && !F) {
               GS[4] = false;
            }

            P[4] = true;
            return;
         case 35:
            GS[11] = false;
            P[11] = true;
            return;
         case 42:
            GS[10] = false;
            P[10] = true;
      }
   }

   protected final void pointerDragged(int var1, int var2) {
      GC = System.currentTimeMillis();
      A.addElement(new ta(var1, var2));
      u = var1;
      D = var2;
   }

   protected final void pointerPressed(int var1, int var2) {
      GC = System.currentTimeMillis();
      r = true;
      W = true;
      Gj = var1;
      GR = var2;
      u = var1;
      D = var2;
   }

   protected final void pointerReleased(int var1, int var2) {
      W = false;
      G8 = true;
      u = var1;
      D = var2;
   }

   public static void B() {
      G8 = false;

      for(int var0 = 0; var0 < 14; ++var0) {
         Gw[var0] = false;
      }

   }

   public static void l() {
      G8 = false;
      W = false;

      for(int var0 = 0; var0 < 14; ++var0) {
         GS[var0] = false;
      }

   }

   public static void r() {
      W = false;

      for(int var0 = 0; var0 < 14; ++var0) {
         P[var0] = false;
      }

   }

   public static String i(String var0, int var1) {
      String var2 = "";

      for(int var3 = 0; var3 < var0.length(); ++var3) {
         var2 = var2 + (char)(var0.charAt(var3) + var1);
      }

      return var2;
   }

   public static void j(int var0, int var1, int var2, int var3) {
      Q.addElement(new v1(var1, var2, var0, -1, (Image)null, var3, -1, -1));
   }

   public static void u(int var0, int var1, int var2, int var3) {
      Q.addElement(new v1(var1, var2, var0, -1, (Image)null, 0, var3, -1));
   }

   public static void y(int var0, int var1, int var2, Image var3, int var4) {
      Q.addElement(new v1(var1, var2, var0, -1, var3, var4, -1, -1));
   }

   public static void V(String var0, int var1, int var2, int var3, int var4) {
      Q.addElement(new v1(var1, var2, var0, -1, var3, var4));
   }

   public static void M(Graphics var0) {
      var0.drawImage(x, 0, 1, 0);
   }

   public static void k(Graphics var0) {
      var0.drawImage(x, 0, 1, 0);
   }

   protected final void paint(Graphics var1) {
      boolean var2 = _j.c();
      var1.translate(0, 0);
      if (tr.d()) {
         var1.setClip(0, 0, N, m);
         var1.setColor(a(20055, 5141566324850704567L));
         var1.fillRect(0, 0, N, m);
         if (Gs != null) {
            Gs.y(var1);
         }

         tr.G(var1);
      } else {
         Object var10000;
         label315: {
            if (GL != 0) {
               if (GB != null) {
                  GB.y(var1);
               }

               if (k.size() > 0 && GB != _i.Z && GB != _g.x) {
                  int var3 = 0;

                  while(var3 < k.size()) {
                     var10000 = (k6)k.elementAt(var3);
                     if (!var2) {
                        break label315;
                     }

                     ((k6)var10000).V(var1);
                     ++var3;
                     if (!var2) {
                        break;
                     }
                  }
               }

               if (dj.k) {
                  dj.n().y(var1);
               }

               if (E != null) {
                  E.y(var1);
               }

               label288: {
                  if (Gs != null) {
                     Gs.y(var1);
                     if (var2) {
                        break label288;
                     }
                  }

                  if (j != null) {
                     j.y(var1);
                  }
               }

               if (Gx != null) {
                  Gx.y(var1);
               }

               Graphics var10 = var1;
               U(var1);
               var1.translate(-qq.W().u, -qq.W().g);
               int var4 = 0;

               while(var4 < Q.size()) {
                  v1 var27 = (v1)Q.elementAt(var4);
                  Graphics var6 = var10;
                  v1 var5 = var27;
                  var10000 = GB;
                  if (!var2) {
                     break label315;
                  }

                  if (var10000 == _q.Ip) {
                     U(var6);
                  }

                  if (var5.m <= 0) {
                     label347: {
                        int var7 = _9.j;
                        if (GB == _u.G && (_u.a || _u.Q3) || GB == _q.Ip) {
                           var7 = 1;
                        }

                        mr var8 = h;
                        if (var5.J) {
                           label341: {
                              if (var5.Q == 0) {
                                 var8 = Ga;
                                 if (var2) {
                                    break label341;
                                 }
                              }

                              var8 = GA;
                           }
                        }

                        var8.R(var6, var5.S, var5.c * var7, var5.v * var7, 2);
                        if (var5.O == null) {
                           if (var5.e != -1) {
                              t1.o(var6, var5.e, var5.c * var7, (var5.v - 5) * var7, 33);
                              if (var2) {
                                 break label347;
                              }
                           }

                           if (var5.l == -1) {
                              break label347;
                           }

                           k9.J(var6, var5.l, var5.c * var7, (var5.v - 5) * var7, 33);
                           if (var2) {
                              break label347;
                           }
                        }

                        if (!var5.J) {
                           var6.drawImage(var5.O, var5.c * var7, var5.v * var7, 33);
                        }
                     }
                  }

                  ++var4;
                  if (!var2) {
                     break;
                  }
               }

               if (H > 0) {
                  var10 = var1;
                  var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
                  var1.setClip(0, 0, N, m);
                  var1.setColor(0);
                  var4 = 0;

                  while(var4 < N / 30 + 1) {
                     var10000 = var10;
                     Image var10001 = w;
                     if (!var2) {
                        break label315;
                     }

                     ((Graphics)var10000).drawImage(var10001, var4 * 30, H - 30, 0);
                     ++var4;
                     if (!var2) {
                        break;
                     }
                  }

                  ((Graphics)var10).fillRect(0, H, N, 1);
                  if (d.size() > 0) {
                     U(var10);
                     var4 = H / 2 - _9.C / 2;
                     ((Graphics)var10).setClip(0, var4, N, _9.C + 2);
                     mh var16 = (mh)d.elementAt(0);
                     GA.R(var10, (var16).i, (var16).H, var4, 0);
                     U(var10);
                  }
               }
            }

            if (GL != -1) {
               U(var1);
               var1.setColor(1);
               var1.fillRect(0, 0, N, V - this.M);
               var1.fillRect(0, V + this.M, N, V - this.M + 2 + y);
               if (GL != 1) {
                  dx.v.H(this.X, f, V, 0, 3, var1);
               }
            }

            if (g != null) {
               label325: {
                  h4 var17;
                  Graphics var18;
                  int var31;
                  label232: {
                     int var10002;
                     int var10003;
                     label231: {
                        label230: {
                           label229: {
                              label326: {
                                 var18 = var1;
                                 var17 = g;
                                 var1.translate(-var1.getTranslateX(), -var1.getTranslateY());
                                 var1.setClip(var17.g - 4, var17.p - 4, var17.j + 4, var17.W + 4);
                                 if (var17.o) {
                                    var1.setClip(var17.g, var17.p, var17.j, var17.W);
                                    w1.f(var17.B, var17.X, var17.j, var17.W, a(14927, 1037898412691403947L), var1);
                                    var1.setColor(1);
                                    var1.drawRect(var17.B, var17.X, var17.j - 1, var17.W - 1);
                                    int var19 = 1;

                                    while(var19 < var17.Z) {
                                       var28 = var18;
                                       var31 = var17.B;
                                       if (!var2) {
                                          break label232;
                                       }

                                       var18.fillRect(var31 + var19 * var17.m, var17.X, 1, var17.W);
                                       ++var19;
                                       if (!var2) {
                                          break;
                                       }
                                    }

                                    var19 = 1;

                                    while(var19 < var17.N) {
                                       var29 = var18;
                                       var31 = var17.B;
                                       var10002 = var17.X + var19 * var17.C;
                                       var10003 = var17.j;
                                       if (!var2) {
                                          break label231;
                                       }

                                       var18.fillRect(var31, var10002, var10003, 1);
                                       ++var19;
                                       if (!var2) {
                                          break;
                                       }
                                    }

                                    var19 = 0;

                                    while(var19 < var17.T.length) {
                                       var10000 = var17;
                                       if (!var2) {
                                          break label315;
                                       }

                                       int var25 = var17.X + var19 / var17.Z * var17.C;
                                       var18.setClip(var17.B + var19 % var17.Z * var17.m, var25 - 5, var17.m, var17.C + 5);
                                       if (var17.H == var19) {
                                          var18.setColor(a(25909, 195677134371548114L));
                                          var18.fillRect(var17.B + var19 % var17.Z * var17.m + 1, var25 + 1, var17.m - 2, var17.C - 2);
                                       }

                                       S.R(var18, var17.d[var19], var17.B + var19 % var17.Z * var17.m + var17.m / 2, var25 - 5 + var17.C / 2, 2);
                                       ++var19;
                                       if (!var2) {
                                          break;
                                       }
                                    }

                                    if (var2) {
                                       break label326;
                                    }
                                 }

                                 var18.setClip(var17.g - 4, var17.p - 4, var17.j + 4, var17.W + 4);
                                 w1.f(var17.g, var17.p, var17.j, var17.W, a(9892, 30030081670359115L), var18);
                                 var18.setColor(0);
                                 var18.drawRect(var17.g, var17.p, var17.j - 1, var17.W - 1);
                                 int var22 = 1;

                                 while(var22 < var17.L + 1) {
                                    var29 = var18;
                                    var33 = var17;
                                    if (!var2) {
                                       break label229;
                                    }

                                    var18.fillRect(var17.g + var22 * var17.D, var17.p, 1, var17.W);
                                    ++var22;
                                    if (!var2) {
                                       break;
                                    }
                                 }

                                 var22 = 1;

                                 while(var22 < var17.M) {
                                    var29 = var18;
                                    var31 = var17.g;
                                    var35 = var17;
                                    if (!var2) {
                                       break label230;
                                    }

                                    var18.fillRect(var31, var17.p + var22 * var17.G, var17.j, 1);
                                    ++var22;
                                    if (!var2) {
                                       break;
                                    }
                                 }

                                 var22 = 0;

                                 while(var22 < var17.K.length) {
                                    var10000 = var17;
                                    if (!var2) {
                                       break label315;
                                    }

                                    if (var17.H == var22) {
                                       var18.setColor(a(14920, 8654564739545478318L));
                                       var18.fillRect(var17.g + var22 % var17.L * var17.D + 1, var17.p + var22 / var17.L * var17.G + 1, var17.D - 2, var17.G - 2);
                                    }

                                    int var26 = var17.g + var22 % var17.L * var17.D + var17.D / 2;
                                    int var12 = var17.p + var22 / var17.L * var17.G + var17.G / 2;
                                    String[] var30 = var17.K;
                                    var31 = var22;

                                    label180:
                                    while(true) {
                                       if (var30[var31].equals(ab[18])) {
                                          S.R(var18, q5.o[q5.i], var26, var12 - 5, 2);
                                          if (var2) {
                                             break;
                                          }
                                       }

                                       int var15 = 0;

                                       while(true) {
                                          if (var15 >= 4) {
                                             break label180;
                                          }

                                          var30 = var17.K;
                                          var31 = var22;
                                          if (!var2) {
                                             break;
                                          }

                                          if (var30[var22].equals(var17.q[var15])) {
                                             w1.j.H(0, var26, var12, var17.R[var15], 3, var18);
                                          }

                                          ++var15;
                                          if (!var2) {
                                             break label180;
                                          }
                                       }
                                    }

                                    ++var22;
                                    if (!var2) {
                                       break;
                                    }
                                 }
                              }

                              var29 = var18;
                              var33 = var17;
                           }

                           var31 = var33.g - 4;
                           var35 = var17;
                        }

                        var10002 = var35.p - 4;
                        var10003 = var17.j + 4;
                     }

                     var29.setClip(var31, var10002, var10003, var17.W + 4);
                     var28 = var18;
                     var31 = a(31161, 1405180904433022808L);
                  }

                  var28.setColor(var31);
                  if (U) {
                     var18.drawRect(var17.g - 4, var17.p, 4, var17.W);
                     var18.setColor(a(2498, 6588291659438458665L));
                     var18.fillRect(var17.g - 4 + 1, var17.p + 1, 3, var17.W - 2);
                     var18.setColor(a(25225, 7210729542969388138L));
                     var18.fillRect(var17.g - 4 + 3, var17.p + 1, 1, var17.W - 1);
                     if (var2) {
                        break label325;
                     }
                  }

                  var18.drawRect(var17.g, var17.p - 4, var17.j, 4);
                  var18.setColor(a(29022, 5242420091057799099L));
                  var18.fillRect(var17.g + 1, var17.p - 4 + 1, var17.j - 2, 3);
                  var18.setColor(a(29068, 7992319515228274533L));
                  var18.fillRect(var17.g + 1, var17.p - 4 + 3, var17.j - 1, 1);
               }
            }

            U(var1);
            if (!F) {
               return;
            }

            var10000 = z;
         }

         synchronized(var10000) {
            z.notify();
         }
      }
   }

   public static void U(Graphics var0) {
      var0.translate(-var0.getTranslateX(), -var0.getTranslateY());
      var0.translate(0, 0);
      var0.setClip(0, 0, N, T);
   }

   public static void p() {
      Gv.i(false);
      Gs = null;
   }

   public static void H(String var0) {
      String var1 = var0;
      dx var2 = Gv;
      if (var1 != null) {
         var2.y = var1;
         var2.P();
         var2.U();
         var2.h = (long)I();
      }

   }

   public static void I(String var0) {
      Gv.k(var0, new li(cx.Jr, -1), (Vector)null);
   }

   public static void b(String var0, Vector var1) {
      if (_l.l) {
         Gv.k(var0, (li)null, var1);
      } else {
         Gv.k(var0, new li("", -1), var1);
      }
   }

   public static void U(String var0, hm var1) {
      Vector var2;
      (var2 = new Vector()).addElement(new li(cx.B7, var1));
      var2.addElement(Gp);
      b(var0, var2);
   }

   public static void h(String var0, int var1, _9 var2) {
      Vector var3;
      (var3 = new Vector()).addElement(new li(cx.B7, var1, var2));
      var3.addElement(Gp);
      b(var0, var3);
   }

   public static void s(String var0, hm var1) {
      Vector var2;
      (var2 = new Vector()).addElement(new li(cx.Jr, var1));
      b(var0, var2);
   }

   public static void F(String var0, int var1) {
      Vector var2;
      (var2 = new Vector()).addElement(new li(cx.B7, var1));
      var2.addElement(Gp);
      b(var0, var2);
   }

   public static void U(String var0, int var1, _9 var2) {
      Vector var3;
      (var3 = new Vector()).addElement(new li(cx.Jr, var1, var2));
      b(var0, var3);
   }

   public static void a(String var0) {
      Gv.k(var0, (li)null, (Vector)null);
      Gv.i(true);
   }

   public static void k(String var0) {
      Gv.k(var0, new li(cx.z, -1), (Vector)null);
   }

   public static void e() {
      a(cx.p);
   }

   public static String c(int var0, int var1, int var2) {
      String var3 = "";
      if (var0 > 0) {
         var3 = var3 + b(var0) + cx.Gu;
      }

      if (var1 > 0) {
         if (var0 > 0) {
            StringBuffer var10000 = (new StringBuffer()).append(String.valueOf(var3));
            String[] var4 = ab;
            var3 = var10000.append(var4[14]).toString();
         }

         var3 = var3 + b(var1) + cx.Ji;
      }

      if (var2 >= 0) {
         if (!var3.equals("")) {
            var3 = var3 + ab[20];
         }

         var3 = var3 + b(var2) + cx.G1;
      }

      return var3;
   }

   public static String x(int var0, int var1, boolean var2) {
      String var3 = "";
      if (var0 > 0) {
         var3 = var3 + b(var0) + (var2 ? cx.Gu : cx.Jd);
      }

      if (var1 > 0) {
         if (var0 > 0) {
            var3 = var3 + ab[20];
         }

         var3 = var3 + b(var1) + cx.Ji;
      }

      return var3;
   }

   public static String b(int var0) {
      String var1 = "";
      int var2 = var0 / 1000 + 1;

      for(int var3 = 0; var3 < var2; ++var3) {
         if (var0 < 1000) {
            var1 = var0 + var1;
            break;
         }

         int var4;
         String var7;
         if ((var4 = var0 % 1000) == 0) {
            StringBuffer var10000 = new StringBuffer();
            String[] var5 = ab;
            var7 = var10000.append(var5[16]).append(var1).toString();
         } else if (var4 < 10) {
            StringBuffer var8 = new StringBuffer();
            String[] var6 = ab;
            var7 = var8.append(var6[0]).append(var4).append(var1).toString();
         } else {
            var7 = var4 < 100 ? ab[9] + var4 + var1 : "." + var4 + var1;
         }

         var1 = var7;
         var0 /= 1000;
      }

      return var1;
   }

   public final void commandAction(Command var1, Displayable var2) {
      if (var1 != null && var1 != List.SELECT_COMMAND) {
         if (var1 == null) {
            if (GB == _0.x) {
               _l.X().P();
            } else {
               d9.P().P();
            }

            Display.getDisplay(GameMidlet.a).setCurrent(this);
            this.setFullScreenMode(true);
         }
      } else {
         if (null.getSelectedIndex() != 0) {
            _l.l = true;
            _l.X().P();
         }

         Display.getDisplay(GameMidlet.a).setCurrent(this);
         this.setFullScreenMode(true);
      }

      if (var1 == Y) {
         Gw[12] = true;
      } else {
         if (var1 == Gr) {
            Gw[13] = true;
         }

      }
   }

   public static boolean S(int var0, int var1, int var2, int var3) {
      return !W && !G8 ? false : g(var0, var1, var2, var3);
   }

   public static boolean g(int var0, int var1, int var2, int var3) {
      return u >= var0 && u <= var0 + var2 && D >= var1 && D <= var1 + var3;
   }

   public static void B(int var0, int var1, hm var2, hm var3, hm var4) {
      String var5 = "";
      Vector var6 = new Vector();
      if (var0 > 0) {
         var6.addElement(new li(var1 <= 0 ? cx.B7 : cx.Gu, var2));
         var5 = " " + var0 + cx.Gu;
      }

      if (var1 > 0) {
         var6.addElement(new li(var0 <= 0 ? cx.B7 : cx.Ji, var3));
         var5 = " " + var1 + cx.Ji;
      }

      String var10;
      if (var6.size() == 1) {
         StringBuffer var10000 = (new StringBuffer()).append(String.valueOf(cx.dt)).append(var5).append(" ").append(cx.dk);
         String[] var7 = ab;
         var10 = var10000.append(var7[19]).toString();
      } else {
         StringBuffer var11 = (new StringBuffer()).append(String.valueOf(cx.Gc));
         String[] var9 = ab;
         var10 = var11.append(var9[13]).append(var0).append(cx.Gu).append(var9[20]).append(var1).append(" ").append(cx.Ji).toString();
      }

      var5 = var10;
      if (var4 == null) {
         var6.addElement(Gp);
      } else {
         var6.addElement(new li(cx.dk, var4));
      }

      b(var5, var6);
   }

   public static int I() {
      return (int)(System.currentTimeMillis() / b(7828, 378243831857453274L));
   }

   public static int u() {
      return Gj - u;
   }

   public static int Z() {
      return GR - D;
   }

   public static boolean Z() {
      return Gs == null && j == null && GB != _f.S && GB != _z.C() && GB != _c.b && GB != _i.Z && GB != _g.x && GB != _k.c && GB != _l.s && GB != _w.wc && !(GB instanceof _b) && GB != _y.G && !_o.u && !_o.r && GB != _2.O && (GB != _d.sI || !_u.a);
   }

   static {
      String[] var21 = new String[21];
      int var19 = 0;
      String var18 = "2y\u0000\u0002R\u0011\u000f' ^3l0M}*Uz~+Mu\u0015q S5f'Ou=Y(gl[p(D!f0F\u0013čŊ^ ),Cằ9\u00106|£\u000br!Q)a\u0003N\u0000}\n^%Q$b\u0000Nn;I\to&S,l6\u00113f\n^%Q$b\u0000Nn;I\u00022y\u0010'-U1`!No T\"46Yi,\b3$Q.glJj\u0007R&[.h\f\u001c\u0002<C\u0003<d\u0010\u0003~9Q\u00042y\u0000w\tu*_)V!C}=\u0003]\u000bs";
      int var20 = "2y\u0000\u0002R\u0011\u000f' ^3l0M}*Uz~+Mu\u0015q S5f'Ou=Y(gl[p(D!f0F\u0013čŊ^ ),Cằ9\u00106|£\u000br!Q)a\u0003N\u0000}\n^%Q$b\u0000Nn;I\to&S,l6\u00113f\n^%Q$b\u0000Nn;I\u00022y\u0010'-U1`!No T\"46Yi,\b3$Q.glJj\u0007R&[.h\f\u001c\u0002<C\u0003<d\u0010\u0003~9Q\u00042y\u0000w\tu*_)V!C}=\u0003]\u000bs".length();
      char var17 = 3;
      int var26 = -1;

      label91:
      while(true) {
         byte var10000 = 111;
         ++var26;
         String var10001 = var18.substring(var26, var26 + var17);
         byte var10002 = -1;

         while(true) {
            label86: {
               char[] var54 = var10001.toCharArray();
               int var10004 = var54.length;
               int var22 = 0;
               byte var57 = var10000;
               var46 = var54;
               int var34 = var10004;
               char[] var74;
               int var10006;
               if (var10004 <= 1) {
                  var74 = var54;
                  var10004 = var10000;
                  var10006 = var22;
               } else {
                  var57 = var10000;
                  var34 = var10004;
                  if (var10004 <= var22) {
                     break label86;
                  }

                  var74 = var54;
                  var10004 = var10000;
                  var10006 = var22;
               }

               while(true) {
                  int var83 = var74[var10006];
                  switch (var22 % 7) {
                     case 0:
                        var83 = 115;
                        break;
                     case 1:
                        var83 = 38;
                        break;
                     case 2:
                        var83 = 95;
                        break;
                     case 3:
                        var83 = 40;
                        break;
                     case 4:
                        var83 = 102;
                        break;
                     case 5:
                        var83 = 45;
                        break;
                     default:
                        var83 = 68;
                  }

                  var74[var10006] = (char)(var83 ^ var10004 ^ var83);
                  ++var22;
                  if (var57 == 0) {
                     var10006 = var57;
                     var74 = var46;
                     var10004 = var57;
                  } else {
                     if (var34 <= var22) {
                        break;
                     }

                     var74 = var46;
                     var10004 = var57;
                     var10006 = var22;
                  }
               }
            }

            String var69 = new String(var46);
            switch (var10002) {
               case 0:
                  var21[var19++] = var69;
                  if ((var26 += var17) >= var20) {
                     ab = var21;
                     long var8 = 7827909470629625801L;
                     long[] var14 = new long[19];
                     int var11 = 0;
                     String var12 = "æ\u0003\u0096\u008cO\n$Z?Èò4ï\u000bCÃX7þ[ï\"3x}\u009f\u009a\u000e6øàÈÐ\u0097PÛû&\u001d®Û6WZ\u0098K éyç\u001b«X(*\u0096\u0006ënÇ¦óuê\u00057&w4\u0082®WAdó¨\u0086xsÇU®h>\u00ad1O\u0092><je'êX{¥\u009cº6\u009e\u000eÅÀ\u0090r \u00adßíåÓx\u0093t\u009f±À\u0089Yµ\u00adÆ\u007f¼Æ\u0001N³?5 ß³²\u0099";
                     int var13 = "æ\u0003\u0096\u008cO\n$Z?Èò4ï\u000bCÃX7þ[ï\"3x}\u009f\u009a\u000e6øàÈÐ\u0097PÛû&\u001d®Û6WZ\u0098K éyç\u001b«X(*\u0096\u0006ënÇ¦óuê\u00057&w4\u0082®WAdó¨\u0086xsÇU®h>\u00ad1O\u0092><je'êX{¥\u009cº6\u009e\u000eÅÀ\u0090r \u00adßíåÓx\u0093t\u009f±À\u0089Yµ\u00adÆ\u007f¼Æ\u0001N³?5 ß³²\u0099".length();
                     int var10 = 0;

                     label62:
                     while(true) {
                        int var36 = var10;
                        var10 += 8;
                        byte[] var15 = var12.substring(var36, var10).getBytes("ISO-8859-1");
                        long[] var28 = var14;
                        var36 = var11++;
                        long var49 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                        byte var59 = -1;

                        while(true) {
                           long var71 = var49 ^ var8;
                           switch (var59) {
                              case 0:
                                 var28[var36] = var71;
                                 if (var10 >= var13) {
                                    bb = var14;
                                    cb = new Integer[19];
                                    long var0 = 1908025619898966652L;
                                    long[] var6 = new long[10];
                                    int var3 = 0;
                                    String var4 = "\u0007üÔäöf@«\u008fnv¡J\u000f´ëa\u0013\u00077ËPÛ@!Õ¾\u008bY\u0018\u001c\u008f\u001fEaóä4¹N2.A«\u009añ}\u0018\ru\u0005\bÉ3]4\u0000ó9~ûÂ\b³";
                                    int var5 = "\u0007üÔäöf@«\u008fnv¡J\u000f´ëa\u0013\u00077ËPÛ@!Õ¾\u008bY\u0018\u001c\u008f\u001fEaóä4¹N2.A«\u009añ}\u0018\ru\u0005\bÉ3]4\u0000ó9~ûÂ\b³".length();
                                    int var2 = 0;

                                    label52:
                                    while(true) {
                                       var36 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                                       var28 = var6;
                                       var36 = var3++;
                                       var49 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                       var59 = -1;

                                       while(true) {
                                          var71 = var49 ^ var0;
                                          switch (var59) {
                                             case 0:
                                                var28[var36] = var71;
                                                if (var2 >= var5) {
                                                   db = var6;
                                                   eb = new Long[10];
                                                   Gw = new boolean[14];
                                                   P = new boolean[14];
                                                   GS = new boolean[14];
                                                   GC = System.currentTimeMillis();
                                                   N = 0;
                                                   k = new Vector();
                                                   d = new Vector();
                                                   K = false;
                                                   Gh = false;
                                                   GL = -1;
                                                   z = new Object();
                                                   y = 0;
                                                   O = 1;
                                                   I = false;
                                                   H = 0;
                                                   Q = new Vector();
                                                   l = new ta[3];
                                                   return;
                                                }
                                                break;
                                             default:
                                                var28[var36] = var71;
                                                if (var2 < var5) {
                                                   continue label52;
                                                }

                                                var4 = "\u0001\u001f²20ZH\u00ad|GÅB\u0087\u008b\u008a)";
                                                var5 = "\u0001\u001f²20ZH\u00ad|GÅB\u0087\u008b\u008a)".length();
                                                var2 = 0;
                                          }

                                          var36 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                                          var28 = var6;
                                          var36 = var3++;
                                          var49 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                          var59 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var28[var36] = var71;
                                 if (var10 < var13) {
                                    continue label62;
                                 }

                                 var12 = "1\u0092ZÖ¦\u0011ÏyÑ0\u0083Çiù8°";
                                 var13 = "1\u0092ZÖ¦\u0011ÏyÑ0\u0083Çiù8°".length();
                                 var10 = 0;
                           }

                           var36 = var10;
                           var10 += 8;
                           var15 = var12.substring(var36, var10).getBytes("ISO-8859-1");
                           var28 = var14;
                           var36 = var11++;
                           var49 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var17 = var18.charAt(var26);
                  break;
               default:
                  var21[var19++] = var69;
                  if ((var26 += var17) < var20) {
                     var17 = var18.charAt(var26);
                     continue label91;
                  }

                  var18 = "W\u001d\u0003W\u000f{";
                  var20 = "W\u001d\u0003W\u000f{".length();
                  var17 = 2;
                  var26 = -1;
            }

            var10000 = 4;
            ++var26;
            var10001 = var18.substring(var26, var26 + var17);
            var10002 = 0;
         }
      }
   }

   private static InterruptedException a(InterruptedException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3808;
      if (cb[var3] == null) {
         cb[var3] = new Integer((int)(bb[var3] ^ var1));
      }

      return cb[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 1610) & 32767;
      if (eb[var3] == null) {
         eb[var3] = new Long(db[var3] ^ var1);
      }

      return eb[var3];
   }
}
