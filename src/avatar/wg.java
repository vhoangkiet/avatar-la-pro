package avatar;

import javax.microedition.lcdui.Graphics;

public abstract class wg {
   public String d;
   public String w;
   public hm n;
   public boolean E;
   public boolean k;

   public wg() {
   }

   public wg(String var1) {
      this.E = true;
      this.k = true;
      this.d = var1;
   }

   public wg F(String var1) {
      this.w = var1;
      return this;
   }

   public wg G(hm var1) {
      this.n = var1;
      return this;
   }

   protected void q(boolean var1) {
      this.E = false;
   }

   public boolean e() {
      return this.E;
   }

   public wg s(boolean var1) {
      this.k = var1;
      return this;
   }

   public boolean N() {
      return this.k;
   }

   public wg T(String var1) {
      this.d = var1;
      return this;
   }

   public String y() {
      return this.w;
   }

   public static int S() {
      int var0;
      return (var0 = 3 * _9.j) < 2 ? 2 : var0;
   }

   public int j() {
      int var1;
      if ((var1 = _j.i) <= 0) {
         var1 = 20;
      }

      return var1;
   }

   public abstract void t(Graphics var1, int var2, int var3, int var4, boolean var5);

   public boolean k() {
      return false;
   }

   public boolean L() {
      return false;
   }

   public boolean U() {
      return false;
   }

   public boolean o() {
      return this.U();
   }

   public void F() {
      if (this.n != null) {
         this.n.l();
      }

   }

   public void w(t6 var1) {
   }

   public void j(t6 var1) {
   }
}
