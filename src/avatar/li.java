package avatar;

import javax.microedition.lcdui.Graphics;

public class li {
   public String R;
   public hm s;
   public byte I;
   public _9 j;
   public short v = -1;

   public li(String var1, hm var2) {
      this.R = var1;
      this.s = var2;
   }

   public li(String var1, int var2) {
      this.R = var1;
      this.I = (byte)var2;
   }

   public li(String var1, int var2, _9 var3) {
      this.R = var1;
      this.I = (byte)var2;
      this.j = var3;
   }

   public li(String var1, int var2, int var3) {
      this.R = var1;
      this.I = (byte)var2;
      this.v = (byte)var3;
   }

   public final void r() {
      if (this.s != null) {
         this.s.l();
      } else if (this.j != null) {
         this.j.d(this.I);
      } else if (dj.k) {
         dj.n().K(this.I, this.v);
      } else {
         vo.GB.K(this.I, this.v);
      }
   }

   public void Z() {
   }

   public void O(Graphics var1, int var2, int var3) {
      vo.GA.R(var1, this.R, var2, var3, 2);
   }
}
