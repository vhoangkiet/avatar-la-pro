package avatar;

import vn.lapro.GameMidlet;

final class wv implements hm {
   private final uv q;

   wv(uv var1) {
      this.q = var1;
   }

   public final void l() {
      if (this.q.N != -1) {
         sa.r().k(this.q.N);
         vo.e();
      } else if (this.q.q != null && !this.q.q.equals("")) {
         GameMidlet.a(this.q.q);
      } else {
         GameMidlet.a(this.q.O, this.q.u);
      }
   }
}
