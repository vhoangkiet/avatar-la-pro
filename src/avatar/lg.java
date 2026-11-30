package avatar;

final class lg implements hm {
   private final _6 p;
   private final mq I;

   lg(_6 var1, mq var2) {
      this.p = var1;
      this.I = var2;
   }

   public final void l() {
      byte var2 = 0;
      short var10000 = _j.R();
      ul var3 = t1.L(this.I.A);
      int var4 = 0;
      boolean var1 = (boolean)var10000;

      while(true) {
         if (var4 < _6._2.size()) {
            y var5;
            var10000 = (var5 = (y)_6._2.elementAt(var4)).B;
            if (var1) {
               break;
            }

            e6 var6;
            if ((var6 = _6.i(var10000)).Y == var3.Q && var6.l == 5 && var5.c > 0) {
               var2 = 1;
               this.I.R = false;
               _6.w();
               _6.y(var6.J, this.I.Y);
               this.p.j(10, -1);
            }

            ++var4;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      if (var10000 == 0) {
         vo.I(cx.GA);
         this.p.K(8, -1);
      }

   }
}
