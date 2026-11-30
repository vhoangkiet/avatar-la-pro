import vn.lapro.GameMidlet;

public final class c1 extends Thread {
   public static int d;
   public static int S;
   private static final String a;

   public final void run() {
      boolean var1 = _j.R();
      if (GameMidlet.a.kQ[0] <= 3000) {
         vo.I(cx.JY + cx.Gu + a);
      } else {
         d = 0;
         sr.S().n(S, 0, 0);
         _6.H(1000);
         sr.S().B(34, -1);
         _6.H(200);
         sr.S().B(35, -1);
         _6.H(200);
         sr.S().B(36, -1);
         _6.H(200);
         sr.S().B(40, -1);
         _6.H(200);
         sr.S().B(41, -1);
         _6.H(200);
         sr.S().B(38, -1);
         _6.H(200);
         sr.S().B(43, -1);
         _6.H(200);
         sr.S().B(54, -1);
         _6.H(200);
         sr.S().B(47, -1);
         _6.H(200);
         sr.S().B(50, -1);
         _6.H(200);
         sr.S().B(44, -1);
         _6.H(200);
         int var2 = 0;

         while(var2 < 10) {
            if (d != 0) {
               sa.r().C(d);
               return;
            }

            _6.H(100);
            ++var2;
            if (var1) {
               break;
            }
         }

      }
   }

   static {
      a = " để mua vé vào ai cập.";
                     return;
   }
}
