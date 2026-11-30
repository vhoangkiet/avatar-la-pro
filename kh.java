import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.TextField;
import vn.lapro.GameMidlet;

public final class kh implements Runnable, CommandListener, hm {
   public static boolean X;
   private static boolean c;
   private static boolean e;
   private static boolean p;
   private static kh v;
   private static int m;
   private static cw[] t;
   private static int Y;
   private Form O;
   private TextField D;
   private Command T;
   private Command f;
   private Command M;
   private Command b;
   private static final String[] a;

   private static void x() {
      StringBuffer var1;
      (var1 = new StringBuffer(a[1])).append(m).append(';');
      boolean var10000 = _j.c();
      int var2 = 0;
      boolean var0 = var10000;

      while(true) {
         if (var2 < t.length) {
            var1.append(t[var2].V).append(',').append(t[var2].P).append(';');
            if (!var0) {
               break;
            }

            ++var2;
            if (var0) {
               continue;
            }
         }

         tn.b(mp.d[2], var1.toString());
         break;
      }

   }

   private static String x(int var0) {
      try {
         return vo.n.getKeyName(var0);
      } catch (Exception var1) {
         return mp.F[10] + var0;
      }
   }

   public static boolean z(int var0) {
      if (e) {
         e = false;
         m = var0;
         x();
         vo.I(mp.F[19] + x(var0));
         if (v != null) {
            v.l();
         }

         return true;
      } else if (p) {
         p = false;
         cw[] var1 = new cw[t.length + 1];
         System.arraycopy(t, 0, var1, 0, t.length);
         var1[t.length] = new cw(var0, Y);
         t = var1;
         x();
         vo.I(mp.F[3] + x(var0));
         if (v != null) {
            v.l();
         }

         return true;
      } else if (var0 == m) {
         k();
         return true;
      } else {
         return false;
      }
   }

   public static void k(int var0) {
      if (var0 == m && !c && !e && !p) {
         X = false;
         (new kh()).l();
      }

   }

   public static void k() {
      if (t.length == 0) {
         vo.I(mp.F[7]);
      } else if (X = !X) {
         vo.I(mp.F[5]);
         (new Thread(new kh())).start();
      } else {
         vo.I(mp.F[6]);
      }
   }

   private static void B() {
      c = false;
      Display.getDisplay(GameMidlet.a).setCurrent(vo.n);
   }

   private static String L() {
      boolean var0 = _j.c();
      if (t.length == 0) {
         return mp.F[9];
      } else {
         StringBuffer var1 = new StringBuffer();
         int var2 = 0;

         StringBuffer var5;
         while(true) {
            if (var2 < t.length) {
               var5 = var1.append(var2 + 1);
               String[] var4 = a;
               var5 = var5.append(var4[4]);
               if (!var0) {
                  break;
               }

               var5.append(x(t[var2].V));
               var5 = var1.append(var4[6]);
               int var3 = t[var2].P;
               var5.append(var3 + var4[0]).append(')');
               if (var2 < t.length - 1) {
                  var1.append('\n');
               }

               ++var2;
               if (var0) {
                  continue;
               }
            }

            var5 = var1;
            break;
         }

         return var5.toString();
      }
   }

   public final void l() {
      v = this;
      c = true;
      StringBuffer var10003 = new StringBuffer();
      String[] var1 = a;
      this.O = new Form(var10003.append(var1[2]).append(mp.F[0]).toString());
      this.O.append(new StringItem(mp.F[8], L()));
      this.O.append(this.D = new TextField(mp.F[12], var1[5], 7, 2));
      this.O.append(new StringItem(mp.F[11], x(m)));
      this.O.addCommand(this.T = new Command(mp.F[13], 4, 1));
      this.O.addCommand(this.f = new Command(mp.F[14], 8, 1));
      this.O.addCommand(this.M = new Command(mp.F[15], 8, 1));
      this.O.addCommand(this.b = new Command(mp.F[16], 8, 1));
      this.O.addCommand(new Command(mp.F[17], 2, 1));
      this.O.setCommandListener(this);
      Display.getDisplay(GameMidlet.a).setCurrent(this.O);
   }

   public final void commandAction(Command var1, Displayable var2) {
      if (var1 == this.T) {
         try {
            if ((var7 = Integer.parseInt(this.D.getString().trim())) < 0) {
               var7 = 0;
            }
         } catch (Exception var4) {
            vo.I(mp.F[21]);
            return;
         }

         Y = var7;
         p = true;
         B();
         vo.I(mp.F[2] + (t.length + 1));
      } else {
         try {
            if (var1 == this.f) {
               B();
               k();
               return;
            }
         } catch (Exception var6) {
            throw a(var6);
         }

         try {
            if (var1 == this.M) {
               t = new cw[0];
               x();
               B();
               vo.I(mp.F[20]);
               return;
            }
         } catch (Exception var3) {
            throw a(var3);
         }

         try {
            if (var1 == this.b) {
               e = true;
               B();
               vo.I(mp.F[18]);
               return;
            }
         } catch (Exception var5) {
            throw a(var5);
         }

         B();
      }
   }

   public final void run() {
      for(cw[] var1 = t; X && var1.length > 0; var1 = t) {
         for(int var2 = 0; var2 < var1.length && X; ++var2) {
            vo.n.keyPressed(var1[var2].V);
            _6.H(50);
            vo.n.keyReleased(var1[var2].V);
            _6.H(var1[var2].P);
         }
      }

   }

   static {
      String[] var13 = new String[7];
      int var11 = 0;
      String var10 = "?\u0001\u0003$@5\b\u0011\u0092g&ČỐDr\u0003$@5\u0002|R";
      int var12 = "?\u0001\u0003$@5\b\u0011\u0092g&ČỐDr\u0003$@5\u0002|R".length();
      char var9 = 2;
      int var24 = -1;

      label124:
      while(true) {
         byte var10000 = 25;
         ++var24;
         String var10001 = var10.substring(var24, var24 + var9);
         byte var10002 = -1;

         while(true) {
            label119: {
               char[] var46 = var10001.toCharArray();
               int var10004 = var46.length;
               int var14 = 0;
               byte var49 = var10000;
               var42 = var46;
               int var34 = var10004;
               char[] var60;
               int var10006;
               if (var10004 <= 1) {
                  var60 = var46;
                  var10004 = var10000;
                  var10006 = var14;
               } else {
                  var49 = var10000;
                  var34 = var10004;
                  if (var10004 <= var14) {
                     break label119;
                  }

                  var60 = var46;
                  var10004 = var10000;
                  var10006 = var14;
               }

               while(true) {
                  int var69 = var60[var10006];
                  switch (var14 % 7) {
                     case 0:
                        var69 = 75;
                        break;
                     case 1:
                        var69 = 107;
                        break;
                     case 2:
                        var69 = 23;
                        break;
                     case 3:
                        var69 = 31;
                        break;
                     case 4:
                        var69 = 4;
                        break;
                     case 5:
                        var69 = 126;
                        break;
                     default:
                        var69 = 41;
                  }

                  var60[var10006] = (char)(var69 ^ var10004 ^ var69);
                  ++var14;
                  if (var49 == 0) {
                     var10006 = var49;
                     var60 = var42;
                     var10004 = var49;
                  } else {
                     if (var34 <= var14) {
                        break;
                     }

                     var60 = var42;
                     var10004 = var49;
                     var10006 = var14;
                  }
               }
            }

            String var58 = new String(var42);
            switch (var10002) {
               case 0:
                  var13[var11++] = var58;
                  if ((var24 += var9) >= var12) {
                     a = var13;
                     long var1 = 2462118557053751193L;
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "\u0085\u008dÎ±d\u0016\u000eµ<\u0095ã\u001b\u009béðo";
                     int var6 = "\u0085\u008dÎ±d\u0016\u000eµ<\u0095ã\u001b\u009béðo".length();
                     int var3 = 0;

                     do {
                        int var36 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var36, var3).getBytes("ISO-8859-1");
                        var36 = var4++;
                        long var59 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var1;
                        boolean var51 = true;
                        var0[var36] = var59;
                     } while(var3 < var6);

                     m = (int)var0[1];
                     t = new cw[0];
                     Y = (int)var0[0];

                     try {
                        String var15;
                        String var28 = var15 = tn.R(mp.d[2]);

                        try {
                           if (var28 == null || !var15.startsWith(a[3])) {
                              return;
                           }
                        } catch (Exception var21) {
                           throw a(var21);
                        }

                        int var16 = a[3].length();
                        int var17;
                        if ((var17 = var15.indexOf(59, var16)) < 0) {
                           return;
                        }

                        m = Integer.parseInt(var15.substring(var16, var17));
                        Vector var18 = new Vector();

                        for(int var25 = var17 + 1; var25 < var15.length(); var25 = var17 + 1) {
                           if ((var17 = var15.indexOf(59, var25)) < 0) {
                              var17 = var15.length();
                           }

                           int var19;
                           int var29 = var19 = var15.indexOf(44, var25);

                           try {
                              if (var29 < 0 || var19 > var17) {
                                 return;
                              }
                           } catch (Exception var20) {
                              throw a(var20);
                           }

                           var18.addElement(new cw(Integer.parseInt(var15.substring(var25, var19)), Math.abs(Integer.parseInt(var15.substring(var19 + 1, var17)))));
                        }

                        t = new cw[var18.size()];
                        var18.copyInto(t);
                        return;
                     } catch (Exception var22) {
                        var22.printStackTrace();
                        return;
                     }
                  }

                  var9 = var10.charAt(var24);
                  break;
               default:
                  var13[var11++] = var58;
                  if ((var24 += var9) < var12) {
                     var9 = var10.charAt(var24);
                     continue label124;
                  }

                  var10 = "!\u0002~\u00022\u001a";
                  var12 = "!\u0002~\u00022\u001a".length();
                  var9 = 3;
                  var24 = -1;
            }

            var10000 = 89;
            ++var24;
            var10001 = var10.substring(var24, var24 + var9);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
