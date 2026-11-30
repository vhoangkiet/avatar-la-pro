package avatar;

final class lx implements hm {
   private final _6 t;
   private final mq R;

   lx(_6 var1, mq var2) {
      this.t = var1;
      this.R = var2;
   }

   public final void l() {
      byte var2 = 0;
      short var10000 = _j.c();
      int var3 = 0;
      boolean var1 = (boolean)var10000;

      while(true) {
         if (var3 < _6._2.size()) {
            label30: {
               y var4;
               var10000 = (var4 = (y)_6._2.elementAt(var3)).B;
               if (!var1) {
                  break;
               }

               if (var10000 == 121) {
                  e6 var5 = _6.i(var4.B);
                  _6.i(this.t, var5, var4.B, this.R);
                  var2 = 1;
                  if (var1) {
                     break label30;
                  }
               }

               ++var3;
               if (var1) {
                  continue;
               }
            }
         }

         var10000 = var2;
         break;
      }

      if (var10000 == 0) {
         vo.I(cx.dj);
         _6.w().K(8, -1);
      }

   }
}
