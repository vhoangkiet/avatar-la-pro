package avatar;

final class h7 implements hm {
   private final _6 O;
   private final mq J;

   h7(_6 var1, mq var2) {
      this.O = var1;
      this.J = var2;
   }

   public final void l() {
      byte var2 = 0;
      short var10000 = _j.R();
      int var3 = 0;
      boolean var1 = (boolean)var10000;

      while(true) {
         if (var3 < _6._2.size()) {
            label30: {
               y var4;
               var10000 = (var4 = (y)_6._2.elementAt(var3)).B;
               if (var1) {
                  break;
               }

               e6 var5 = _6.i(var10000);
               if (var4.B == 120) {
                  _6.i(this.O, var5, var4.B, this.J);
                  var2 = 1;
                  if (!var1) {
                     break label30;
                  }
               }

               ++var3;
               if (!var1) {
                  continue;
               }
            }
         }

         var10000 = var2;
         break;
      }

      if (var10000 == 0) {
         vo.I(cx.dG);
         _6.w().K(8, -1);
      }

   }
}
