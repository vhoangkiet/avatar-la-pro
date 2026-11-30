import java.io.ByteArrayInputStream;
import java.util.Vector;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public final class kj {
   private int X;
   private Player j;
   public static final kj f;
   private Vector I;
   private Vector A;
   int q = -1;
   private static final String[] a;

   public final void b(String var1, byte var2) {
      if (this.q != 0) {
         v9 var4 = new v9(this, var2);
         if (this.q == 1) {
            var4.l();
            return;
         }

         Vector var3 = new Vector();
         if (d9.T5) {
            _v.i().E(_v.i().r / 10);
            var4.l();
            return;
         }

         var3.addElement(new li(cx.J7[1], new m2(var4)));
         var3.addElement(new li(cx.J7[2], new hb(var4)));
         var3.addElement(new li(cx.dk, new es(this)));
         var3.addElement(new li(cx.J7[0], new tw(var4)));
         vo.b(var1, var3);
      }

   }

   public final int Q(String var1) {
      boolean var2 = _j.R();
      if (this.A == null) {
         this.A = new Vector();
      }

      int var3 = 0;

      byte var10000;
      while(true) {
         if (var3 < this.A.size()) {
            var10000 = ((String)this.A.elementAt(var3)).equals(var1);
            if (var2) {
               break;
            }

            if (var10000 != 0) {
               return var3;
            }

            ++var3;
            if (!var2) {
               continue;
            }
         }

         var10000 = -1;
         break;
      }

      return var10000;
   }

   public final void L(byte[] var1, byte var2) {
      try {
         if (this.I == null) {
            this.I = new Vector();
            this.A = new Vector();
         }
      } catch (Exception var4) {
         throw a(var4);
      }

      try {
         this.A.addElement("" + var2);
         this.I.addElement(var1);
         f.e(var1);
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public final void v() {
      label23: {
         try {
            if (this.j == null) {
               return;
            }

            if (this.j.getState() != 400) {
               break label23;
            }
         } catch (MediaException var3) {
            throw a(var3);
         }

         try {
            this.j.stop();
         } catch (MediaException var2) {
            var2.printStackTrace();
         }
      }

      this.j.close();
   }

   public final void e(byte[] var1) {
      this.v();

      try {
         ByteArrayInputStream var4 = new ByteArrayInputStream(var1);
         String[] var2 = a;
         this.j = Manager.createPlayer(var4, var2[0]);
         this.j.setLoopCount(1);
         var4.close();
         if (this.X > 0) {
            this.j.start();
            ((VolumeControl)this.j.getControl(var2[1])).setLevel(this.X * 20);
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public final void U(int var1) {
      boolean var2 = _j.c();

      label34: {
         try {
            if (this.j == null || this.j.getState() == 0) {
               break label34;
            }
         } catch (MediaException var6) {
            throw a(var6);
         }

         try {
            label27: {
               try {
                  if (var1 > 0) {
                     this.j.start();
                     ((VolumeControl)this.j.getControl(a[2])).setLevel(var1 * 20);
                     if (var2) {
                        break label27;
                     }
                  }
               } catch (MediaException var4) {
                  throw a(var4);
               }

               this.j.stop();
            }
         } catch (MediaException var5) {
            var5.printStackTrace();
         }
      }

      this.X = var1;
   }

   static Vector P(kj var0) {
      return var0.I;
   }

   static {
      String[] var5 = new String[3];
      int var3 = 0;
      String var2 = "W\u0006If?&9_\u0017D\r`\u001cAz=l\u0017Y\u001dY}?e\r`\u001cAz=l\u0017Y\u001dY}?e";
      int var4 = "W\u0006If?&9_\u0017D\r`\u001cAz=l\u0017Y\u001dY}?e\r`\u001cAz=l\u0017Y\u001dY}?e".length();
      char var1 = '\n';
      int var0 = -1;

      while(true) {
         char[] var10002;
         label41: {
            ++var0;
            char[] var10003 = var2.substring(var0, var0 + var1).toCharArray();
            int var10004 = var10003.length;
            int var6 = 0;
            byte var13 = 117;
            var10002 = var10003;
            int var8 = var10004;
            char[] var10005;
            int var10006;
            if (var10004 <= 1) {
               var10005 = var10003;
               var10004 = 117;
               var10006 = var6;
            } else {
               var13 = 117;
               var8 = var10004;
               if (var10004 <= var6) {
                  break label41;
               }

               var10005 = var10003;
               var10004 = 117;
               var10006 = var6;
            }

            while(true) {
               int var28 = var10005[var10006];
               switch (var6 % 7) {
                  case 0:
                     var28 = 67;
                     break;
                  case 1:
                     var28 = 6;
                     break;
                  case 2:
                     var28 = 88;
                     break;
                  case 3:
                     var28 = 122;
                     break;
                  case 4:
                     var28 = 37;
                     break;
                  case 5:
                     var28 = 124;
                     break;
                  default:
                     var28 = 33;
               }

               var10005[var10006] = (char)(var28 ^ var10004 ^ var28);
               ++var6;
               if (var13 == 0) {
                  var10006 = var13;
                  var10005 = var10002;
                  var10004 = var13;
               } else {
                  if (var8 <= var6) {
                     break;
                  }

                  var10005 = var10002;
                  var10004 = var13;
                  var10006 = var6;
               }
            }
         }

         String var19 = new String(var10002);
         boolean var10 = true;
         var5[var3++] = var19;
         if ((var0 += var1) >= var4) {
            a = var5;
            f = new kj();
            return;
         }

         var1 = var2.charAt(var0);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
