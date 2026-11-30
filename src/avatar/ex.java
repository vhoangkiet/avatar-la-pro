package avatar;

final class ex implements hm {
   private final _6 j;
   private final mq Z;

   ex(_6 var1, mq var2) {
      this.j = var1;
      this.Z = var2;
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

               if (_6.i(var10000).l == 6) {
                  ep.u().U(_6._v, this.Z.Y, var4.B);
                  var2 = 1;
                  this.j.j(10, -1);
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
         _6.w().K(8, -1);
         vo.I(cx.Jp);
      }

   }
}
