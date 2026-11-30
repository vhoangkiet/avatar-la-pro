package avatar;

import vn.lapro.GameMidlet;

final class up implements hm {
   final _o S;
   private final int P;
   private final String M;

   up(_o var1, int var2, String var3) {
      this.S = var1;
      this.P = var2;
      this.M = var3;
   }

   public final void l() {
      _o.x(this.S);
      if (_o.Q(this.S) != -1) {
         _o.e(this.S, _o.Q(this.S));
         _o.f(this.S, _o.O(this.S));
         GameMidlet.a_m6.H = _o.Q(this.S) * 24;
         GameMidlet.a_m6.G = _o.O(this.S) * 24;
         qq.W().X(GameMidlet.a_m6.H * _9.j, GameMidlet.a_m6.G * _9.j);
      }

      _o.r = true;
      _o.u = true;
      _o.L(this.S, this.P);
      this.S.g = new li(cx.dX, new c3(this, this.P, this.M));
      this.S.X = null;
      this.S.J = null;
   }
}
