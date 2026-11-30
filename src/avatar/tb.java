package avatar;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.AlertType;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.StringItem;
import javax.microedition.lcdui.TextField;
import javax.microedition.lcdui.Ticker;
import vn.lapro.GameMidlet;

public final class tb implements CommandListener, hm {
   private final TextField C;
   private final TextField s;
   private final StringItem f;
   private final StringItem N;
   private List W;
   private final Form T;
   private final Alert v;
   private final Command m;
   private final Command z;
   private final Command b;
   private final Command M;
   private final Command Q;
   private final Command Z;
   private final Command U;
   private final Command a;
   private final Command t;
   private ki d;
   private ki h;
   private int P;
   private static final String[] c;
   private static final long e;

   public tb() {
      this.C = new TextField(cx.JU, (String)null, 20, 0);
      this.s = new TextField(cx.Br, (String)null, 20, (int)e);
      this.f = new StringItem((String)null, "");
      this.N = new StringItem((String)null, "");
      String[] var1 = c;
      this.m = new Command(var1[13], 4, 1);
      this.z = new Command(var1[12], 4, 1);
      this.b = new Command(var1[1], 2, 2);
      this.M = new Command(var1[11], 8, 2);
      this.Q = new Command(var1[10], 8, 2);
      this.Z = new Command(var1[18], 8, 2);
      this.U = new Command(var1[20], 3, 2);
      this.a = new Command(var1[17], 4, 1);
      this.t = new Command(var1[4], 3, 2);
      this.T = new Form("");
      this.T.append(this.f);
      this.T.append(this.C);
      this.T.append(this.s);
      this.T.addCommand(this.m);
      this.T.addCommand(this.U);
      this.T.setCommandListener(this);
      this.T.setTicker(new Ticker(var1[15]));
      this.v = new Alert(var1[0], "", (Image)null, AlertType.CONFIRMATION);
      this.v.addCommand(this.a);
      this.v.addCommand(this.t);
      this.v.setCommandListener(this);
   }

   private static void E(Displayable var0) {
      Display.getDisplay(GameMidlet.a_midlet).setCurrent(var0);
   }

   public final void l() {
      uu.D();
      boolean var10000 = _j.c();
      this.d = null;
      boolean var1 = var10000;
      this.c();
      if (uu.J() <= 0) {
         String[] var9 = c;
         Form var7;
         (var7 = new Form(var9[14])).append(new StringItem((String)null, var9[23]));
         var7.addCommand(this.b);
         var7.addCommand(this.Z);
         var7.setCommandListener(this);
         E(var7);
      } else {
         String var2 = _t.o().HD.L();
         StringBuffer var10003 = new StringBuffer();
         String[] var6 = c;
         this.W = new List(var10003.append(var6[6]).append(uu.J()).append(")").toString(), 3);
         this.P = 0;
         int var3 = 0;

         while(true) {
            if (var3 < uu.J()) {
               ki var4;
               boolean var5 = (var4 = uu.m(var3)).C(var2);
               var10 = this;
               if (!var1) {
                  break;
               }

               List var11 = this.W;
               String var12;
               if (var5) {
                  StringBuffer var10001 = new StringBuffer();
                  var6 = c;
                  var12 = var10001.append(var6[9]).append(var4.b).toString();
               } else {
                  var12 = var4.b;
               }

               var11.append(var12, (Image)null);
               if (var5) {
                  this.P = var3;
               }

               ++var3;
               if (var1) {
                  continue;
               }
            }

            this.W.addCommand(this.z);
            this.W.addCommand(this.b);
            this.W.addCommand(this.Q);
            this.W.addCommand(this.M);
            this.W.addCommand(this.Z);
            this.W.setSelectedIndex(this.P, true);
            this.W.setCommandListener(this);
            var10 = this;
            break;
         }

         E(var10.W);
      }
   }

   public final void commandAction(Command var1, Displayable var2) {
      boolean var3 = _j.R();
      if (var2 == this.W) {
         this.P = this.W.getSelectedIndex();
         boolean var10000;
         if (var1 != this.z && var1 != List.SELECT_COMMAND) {
            if (var1 == this.M) {
               this.h = uu.m(this.P);
               Alert var11 = this.v;
               StringBuffer var10001 = new StringBuffer();
               String[] var8 = c;
               var11.setString(var10001.append(var8[21]).append(this.h.b).append(var8[16]).toString());
               E(this.v);
               var10000 = true;
            } else if (var1 == this.Q) {
               this.N(uu.m(this.P));
               var10000 = true;
            } else {
               var10000 = false;
            }
         } else {
            if (r.V) {
               r.c().A(false);
            }

            d9.X();
            ki var5;
            (var5 = uu.m(this.P)).r = System.currentTimeMillis();
            uu.t();
            _t.o().HD.M(var5.b);
            _t.o().Hb.M(var5.j);
            _t.o().P();
            vo.k(cx.dN);
            _t.o().Hu = System.currentTimeMillis();
            _t.o().N();
            E(vo.n);
            var10000 = true;
         }

         if (var10000) {
            return;
         }
      }

      if (var2 == this.T) {
         boolean var12;
         if (var1 != this.m) {
            if (var1 == this.U) {
               this.l();
               var12 = true;
            } else {
               var12 = false;
            }
         } else {
            String var9 = this.C.getString().trim();
            String var6 = this.s.getString().trim();
            if (var9.length() != 0 && var6.length() != 0) {
               ki var7;
               if ((var7 = uu.D(var9)) != null && var7 != this.d) {
                  this.q(c[5]);
                  var12 = true;
               } else {
                  label63: {
                     if (this.d == null) {
                        uu.q(new ki(var9, var6));
                        if (!var3) {
                           break label63;
                        }
                     }

                     this.d.b = var9.toLowerCase();
                     this.d.j = var6;
                     uu.t();
                  }

                  this.l();
                  var12 = true;
               }
            } else {
               String[] var10 = c;
               this.q(var10[2]);
               var12 = true;
            }
         }

         if (var12) {
            return;
         }
      }

      if (var2 == this.v) {
         if (var1 == this.a && this.h != null) {
            uu.s(this.h);
            this.h = null;
         }

         this.l();
      } else if (var1 == this.Z) {
         this.N((ki)null);
      } else {
         E(vo.n);
      }
   }

   private void N(ki var1) {
      this.d = var1;
      this.c();
      if (var1 == null) {
         String[] var2 = c;
         this.T.setTitle(var2[8]);
         this.f.setText(var2[22]);
         this.C.setString("");
         this.s.setString("");
      } else {
         String[] var3 = c;
         this.T.setTitle(var3[19]);
         this.f.setText(var3[7] + var1.b);
         this.C.setString(var1.b);
         this.s.setString(var1.j);
      }

      E(this.T);
   }

   private void q(String var1) {
      this.N.setText(c[3] + var1);
      if (this.w(this.N) < 0) {
         this.T.insert(0, this.N);
      }

   }

   private void c() {
      int var1;
      if ((var1 = this.w(this.N)) >= 0) {
         this.T.delete(var1);
      }

   }

   private int w(StringItem var1) {
      for(int var2 = 0; var2 < this.T.size(); ++var2) {
         if (this.T.get(var2) == var1) {
            return var2;
         }
      }

      return -1;
   }

   static {
      int var10 = 0;

      String[] var7 = new String[]{
         "Xóa tài khoản", // [0]
         "Quay lại", // [1]
         "Bạn chưa nhập tài khoản hoặc mật khẩu.", // [2]
         "! ", // [3]
         "Thôi", // [4]
         "Tài khoản đã tồn tại.", // [5]
         "Tài khoản (", // [6]
         "Đang sửa: ", // [7]
         "Thêm tài khoản", // [8]
         "» ", // [9]
         "Sửa", // [10]
         "Xóa", // [11]
         "Đăng nhập", // [12]
         "Lưu", // [13]
         "Thêm tài khoản", // [14]
         "Tài khoản được lưu trên máy", // [15]
         " khỏi máy?", // [16]
         "Xóa luôn", // [17]
         "Thêm", // [18]
         "Sửa tài khoản", // [19]
         "Đóng", // [20]
         "Xóa tài khoản ", // [21]
         "Nhập thông tin tài khoản mới", // [22]
         "Chưa có tài khoản nào được lưu." // [23]
      };
      c = var7;
      long var0 = 3698742263985014933L;
      long var26 = 4365933766624675989L ^ var0;
      boolean var18 = true;
      e = var26;
   }
}
