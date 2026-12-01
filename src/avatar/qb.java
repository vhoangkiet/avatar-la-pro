package avatar;

import java.util.Hashtable;
import java.util.Vector;
import vn.lapro.GameMidlet;

public final class qb {
   public static boolean n;
   private static final String[] a;
   private static final long b;

   public static void K(String var0) {
      vo.I(var0);
   }

   public static void J() {
      ec.D();
      if (k9.U == -1) {
         sj.V().G();
      } else {
         d9.d9_P().K();
      }

      sj.V().I(GameMidlet.a_m6.Y);
      k9.L = new Hashtable();
      k9.J = new Hashtable();
   }

   public final void k(String var1, String var2) {
      wu var4 = new wu(var2);
      Vector var3;
      (var3 = new Vector()).addElement(new li(cx.Jr, var4));
      var3.addElement(new li(cx.dp, new ej()));
      vo.Gv.i(false);
      vo.b(var1, var3);
      n = true;
   }

   public static void A(byte var0) {
      boolean var1 = _j.R();
      if (GameMidlet.a_int == 9) {
         n = false;
      }

      StringBuffer var10000 = new StringBuffer();
      String[] var2 = a;
      var10000.append(var2[0]).append(var0).append(var2[1]).append(d9.Z).toString();
      if (s9.j().h != null) {
         switch (var0) {
            case 3:
               s7.b();
               d9.d9_P();
               d9.y();
            case 4:
            case 5:
            case 6:
            case 7:
            default:
               if (!var1) {
                  break;
               }
            case 8:
               d9.d9_P().r = true;
               ec.D();
               if (d9.s != -1) {
                  sa.r().v(d9.s);
                  d9.s = -1;
                  if (!var1) {
                     break;
                  }
               }

               if (d9.Z != -1) {
                  vo.q.X(57 + d9.Z);
                  if (vo.Gh && m9.r == 57) {
                     (vo.Gx = new d4()).W(d9.q);
                  }

                  GameMidlet.a_m6.U(4);
                  vo.p();
                  if (!var1) {
                     break;
                  }
               }

               d9.d9_P().K();
               vo.p();
               if (!var1) {
                  break;
               }
            case 9:
               s1.x();
               if (m9.I == -1) {
                  if (!_l.l) {
                     if (GameMidlet.a_int == 12) {
                        m9.z = (int)b;
                        m9.f = -1;
                        sr.S().B(d9.TW, -1);
                        if (!var1) {
                           break;
                        }
                     }

                     if (GameMidlet.a_int == 3) {
                        vo.GU.z();
                        sr.S().B(d9.TW, -1);
                        if (!var1) {
                           break;
                        }
                     }

                     if (d9.Z != -1) {
                        d9.d9_P();
                        d9.u();
                        if (!var1) {
                           break;
                        }
                     }

                     if (d9.Tg != -1) {
                        vo.e();
                        sr.S().B(d9.Tg, -1);
                        d9.Tg = -1;
                        if (!var1) {
                           break;
                        }
                     }

                     d9.d9_P().f();
                     if (!var1) {
                        break;
                     }
                  }

                  vo.GU.z();
                  _l.X().P();
                  vo.p();
                  if (!var1) {
                     break;
                  }
               }

               m9.P = -1;
               if (!var1) {
                  break;
               }
            case 10:
               if (e2.j == null) {
                  e2.j = new e2();
               }

               s9.j().h = e2.j;
               if (t1.I == -1) {
                  ep.u().W((byte)51);
                  ep.u().H(k9.h);
                  ep.u().U();
                  if (!var1) {
                     break;
                  }
               }

               if (_6._z == null) {
                  ep.u().Y();
                  if (!var1) {
                     break;
                  }
               }

               sr.S().B(25, 0);
               _6.T();
               _6.w().R(GameMidlet.a_m6.Y, false);
               if (!var1) {
                  break;
               }
            case 11:
               ez.u();
               m9.r = -1;
               sr.S().B(21, 0);
               if (d9.a == -1) {
                  break;
               }

               vo.e();
               sj.V().w(0);
               if (!var1) {
                  break;
               }
            case 12:
               if (avatar.a.z == null) {
                  avatar.a.z = new avatar.a();
               }

               s9.j().h = avatar.a.z;
               vo.e();
               sa.r().W((byte)1);
               sa.r().U();
         }
      }

      GameMidlet.a_int = var0;
   }

   public final void N(int var1, byte var2, String[] var3) {
      if (vo.j != null) {
         vo.j = null;
      }

      vo.p();
      Vector var4 = new Vector();
      boolean var5 = false;

      for(int var6 = 0; var6 < var3.length; ++var6) {
         String var10000 = var3[var6];
         String[] var7 = a;
         if (var10000.equals(var7[3])) {
            var5 = true;
         } else {
            if (var3[var6].indexOf(qu.c[3]) != -1) {
               _h.mB = new kw(var6, var1, var2);
               var4.addElement(new li(qu.c[5] + qu.v(_h.mh), new qy(this, 7)));
               continue;
            }

            var10000 = var3[var6];
            var7 = a;
            if (var10000.indexOf(var7[2]) != -1 && eu.v().K()) {
               continue;
            }
         }

         var4.addElement(new li(var3[var6], new kw(var6, var1, var2)));
      }

      if (var5) {
         var4.insertElementAt(new li(a[5], new qy(this, 1)), 0);
      }

      __.G().b(var4, 2);
   }

   public final void y(byte var1, byte var2, String var3) {
      (new StringBuffer()).append(a[4]).append(var1).append(" ").append(var2).append(" ").append(var3).toString();
      if (var2 == 0) {
         vo.U(var3, new vf(var1));
      } else {
         vo.I(var3);
      }
   }

   static {
      String[] var7 = new String[]{
         "doGetHandler: ", // [0]
         "    ", // [1]
         "Nhiệm vụ cá nhân", // [2]
         "Quyền Riêng Tư", // [3]
         "onUpgradeInventory: ", // [4]
         "Tiện ích" // [5]
      };
      a = var7;
      long var0 = 4420728022268920138L;
      long var26 = -1575711926913842862L ^ var0;
      boolean var18 = true;
      b = var26;
   }
}
