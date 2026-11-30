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
      Display.getDisplay(GameMidlet.a).setCurrent(var0);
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
      String[] var7 = new String[24];
      int var5 = 0;
      String var4 = "\u001b±x\u0002Z\u0091Sc)qMẍ\u001f\b\u00127x[\u000e\u001dẛ*&\u0001ợw\u0002M\u0019Ɗ\"bwJẃ\u0001\u001a7¢p\u0002E\u0019UỠ,9JAỆYc/ẴV\u000e\u001aRỪ77\u0002bb\u0004\u0017*íK\u0015\u0017¢p\u0002E\u0019UỠ,9ĳÍQNẐ,9Vẏ\u0018\u0014\u000b\u0017¢p\u0002E\u0019UỠ,9\n\nœ#wE\u000e\u0002ỗ\"x9\u000e\u0017*óO\u000e\u0005Ú*brJAỒT\u0002øb\u0003\u0010ắx\u0003\u001b±x\tœŁwE\u000e\u001fRỮ2\u0003\u000fǲl\u000e\u0017*óO\u000e\u0005Ú*brJAỒT\u001b\u0017¢p\u0002E\u0019UỠ,9ĳƞẒYc.ƩW\u000e\u0005H©,9OÏ\b\nc)qửGQW¢;&\b\u001b±x\u0002B\u0004Î-\u0004\u0017*óO\r\u0010ắx\u0002Z\u0091Sc)qMẍ\u001f\u0004œ±wE\u000e\u001b±x\u0002Z\u0091Sc)qMẍ\u001f\u001a";
      int var6 = "\u001b±x\u0002Z\u0091Sc)qMẍ\u001f\b\u00127x[\u000e\u001dẛ*&\u0001ợw\u0002M\u0019Ɗ\"bwJẃ\u0001\u001a7¢p\u0002E\u0019UỠ,9JAỆYc/ẴV\u000e\u001aRỪ77\u0002bb\u0004\u0017*íK\u0015\u0017¢p\u0002E\u0019UỠ,9ĳÍQNẐ,9Vẏ\u0018\u0014\u000b\u0017¢p\u0002E\u0019UỠ,9\n\nœ#wE\u000e\u0002ỗ\"x9\u000e\u0017*óO\u000e\u0005Ú*brJAỒT\u0002øb\u0003\u0010ắx\u0003\u001b±x\tœŁwE\u000e\u001fRỮ2\u0003\u000fǲl\u000e\u0017*óO\u000e\u0005Ú*brJAỒT\u001b\u0017¢p\u0002E\u0019UỠ,9ĳƞẒYc.ƩW\u000e\u0005H©,9OÏ\b\nc)qửGQW¢;&\b\u001b±x\u0002B\u0004Î-\u0004\u0017*óO\r\u0010ắx\u0002Z\u0091Sc)qMẍ\u001f\u0004œ±wE\u000e\u001b±x\u0002Z\u0091Sc)qMẍ\u001f\u001a".length();
      char var3 = '\r';
      int var10 = -1;

      label55:
      while(true) {
         byte var10000 = 30;
         ++var10;
         String var10001 = var4.substring(var10, var10 + var3);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var28 = var10001.toCharArray();
               int var10004 = var28.length;
               int var8 = 0;
               byte var31 = var10000;
               var23 = var28;
               int var16 = var10004;
               char[] var40;
               int var10006;
               if (var10004 <= 1) {
                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               } else {
                  var31 = var10000;
                  var16 = var10004;
                  if (var10004 <= var8) {
                     break label50;
                  }

                  var40 = var28;
                  var10004 = var10000;
                  var10006 = var8;
               }

               while(true) {
                  int var49 = var40[var10006];
                  switch (var8 % 7) {
                     case 0:
                        var49 = 93;
                        break;
                     case 1:
                        var49 = 92;
                        break;
                     case 2:
                        var49 = 7;
                        break;
                     case 3:
                        var49 = 60;
                        break;
                     case 4:
                        var49 = 48;
                        break;
                     case 5:
                        var49 = 111;
                        break;
                     default:
                        var49 = 36;
                  }

                  var40[var10006] = (char)(var49 ^ var10004 ^ var49);
                  ++var8;
                  if (var31 == 0) {
                     var10006 = var31;
                     var40 = var23;
                     var10004 = var31;
                  } else {
                     if (var16 <= var8) {
                        break;
                     }

                     var40 = var23;
                     var10004 = var31;
                     var10006 = var8;
                  }
               }
            }

            String var39 = new String(var23);
            switch (var10002) {
               case 0:
                  var7[var5++] = var39;
                  if ((var10 += var3) >= var6) {
                     c = var7;
                     long var0 = 3698742263985014933L;
                     long var26 = 4365933766624675989L ^ var0;
                     boolean var18 = true;
                     e = var26;
                     return;
                  }

                  var3 = var4.charAt(var10);
                  break;
               default:
                  var7[var5++] = var39;
                  if ((var10 += var3) < var6) {
                     var3 = var4.charAt(var10);
                     continue label55;
                  }

                  var4 = "Pwứ\u000fSX\u000fêq#_\u0007E\t>k¤\u0016SG\u000fqẼ*_\u001eỷ\u000e\u001f]wǴ\u001eSO\u0094>k¤\u0016SG\u000fqẼ*_\u001dÌ\b>ĎǴẜ\u0010\f\u000bƮjj";
                  var6 = "Pwứ\u000fSX\u000fêq#_\u0007E\t>k¤\u0016SG\u000fqẼ*_\u001eỷ\u000e\u001f]wǴ\u001eSO\u0094>k¤\u0016SG\u000fqẼ*_\u001dÌ\b>ĎǴẜ\u0010\f\u000bƮjj".length();
                  var3 = 28;
                  var10 = -1;
            }

            var10000 = 67;
            ++var10;
            var10001 = var4.substring(var10, var10 + var3);
            var10002 = 0;
         }
      }
   }
}
