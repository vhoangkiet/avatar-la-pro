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
         d9.P().K();
      }

      sj.V().I(GameMidlet.a.Y);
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
      if (GameMidlet.a == 9) {
         n = false;
      }

      StringBuffer var10000 = new StringBuffer();
      String[] var2 = a;
      var10000.append(var2[0]).append(var0).append(var2[1]).append(d9.Z).toString();
      if (s9.j().h != null) {
         switch (var0) {
            case 3:
               s7.b();
               d9.P();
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
               d9.P().r = true;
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

                  GameMidlet.a.U(4);
                  vo.p();
                  if (!var1) {
                     break;
                  }
               }

               d9.P().K();
               vo.p();
               if (!var1) {
                  break;
               }
            case 9:
               s1.x();
               if (m9.I == -1) {
                  if (!_l.l) {
                     if (GameMidlet.a == 12) {
                        m9.z = (int)b;
                        m9.f = -1;
                        sr.S().B(d9.TW, -1);
                        if (!var1) {
                           break;
                        }
                     }

                     if (GameMidlet.a == 3) {
                        vo.GU.z();
                        sr.S().B(d9.TW, -1);
                        if (!var1) {
                           break;
                        }
                     }

                     if (d9.Z != -1) {
                        d9.P();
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

                     d9.P().f();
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
               _6.w().R(GameMidlet.a.Y, false);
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
               if (a.z == null) {
                  a.z = new a();
               }

               s9.j().h = a.z;
               vo.e();
               sa.r().W((byte)1);
               sa.r().U();
         }
      }

      GameMidlet.a = var0;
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
      String[] var7 = new String[6];
      int var5 = 0;
      String var4 = "\"G\u000e4][[(L%4[)\u001a\u0004f\biq\u0010\b@ ẖD3Lả\b*°\t}R¤F\u000e\u0017]0ẐG3h/Â'6\tGƊ";
      int var6 = "\"G\u000e4][[(L%4[)\u001a\u0004f\biq\u0010\b@ ẖD3Lả\b*°\t}R¤F\u000e\u0017]0ẐG3h/Â'6\tGƊ".length();
      char var3 = 14;
      int var10 = -1;

      label55:
      while(true) {
         byte var10000 = 110;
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
                        var49 = 40;
                        break;
                     case 1:
                        var49 = 70;
                        break;
                     case 2:
                        var49 = 39;
                        break;
                     case 3:
                        var49 = 63;
                        break;
                     case 4:
                        var49 = 71;
                        break;
                     case 5:
                        var49 = 125;
                        break;
                     default:
                        var49 = 84;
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
                     a = var7;
                     long var0 = 4420728022268920138L;
                     long var26 = -1575711926913842862L ^ var0;
                     boolean var18 = true;
                     b = var26;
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

                  var4 = " O\u0015(GhR+D\t6V\u007f];N2!\u001a:\b\u001bHẇ6\u0000÷P'";
                  var6 = " O\u0015(GhR+D\t6V\u007f];N2!\u001a:\b\u001bHẇ6\u0000÷P'".length();
                  var3 = 20;
                  var10 = -1;
            }

            var10000 = 103;
            ++var10;
            var10001 = var4.substring(var10, var10 + var3);
            var10002 = 0;
         }
      }
   }
}
