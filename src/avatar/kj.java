package avatar;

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
            _v.i_v().E(_v.i_v().r / 10);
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
            var10000 = (byte)(((String)this.A.elementAt(var3)).equals(var1) ? 1 : 0);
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
         } catch (RuntimeException var3) {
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
         } catch (RuntimeException var6) {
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
      String[] var5 = new String[]{
         "audio/midi", // [0]
         "VolumeControl", // [1]
         "VolumeControl" // [2]
      };
      a = var5;
      f = new kj();
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
