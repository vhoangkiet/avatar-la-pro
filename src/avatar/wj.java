package avatar;

import java.util.Vector;

public class wj implements hm {
   private final _h p;

   wj(_h var1) {
      this.p = var1;
   }

   public final void l() {
      _h.r(this.p, _h.e(this.p, 90));
      this.p.mg = new boolean[3];
      this.p.q = new Vector();
      _h.e(this.p, new Vector());
      this.p.g = _h.m(this.p);
      _h.i(this.p, false);
      _h.F(this.p, false);
   }

   public wj() {
   }

   public static void t(byte[] var0) {
      for(int var1 = 0; var1 < var0.length - 1; ++var1) {
         for(int var2 = var1 + 1; var2 < var0.length; ++var2) {
            if (var0[var1] > var0[var2]) {
               byte var3 = var0[var1];
               var0[var1] = var0[var2];
               var0[var2] = var3;
            }
         }
      }

   }

   public static byte k(byte[] var0) {
      boolean var1 = _j.R();
      if (var0.length == 1) {
         return 0;
      } else if (var0.length == 2 && var0[0] / 4 == var0[1] / 4) {
         return 2;
      } else if (var0.length == 3 && var0[0] / 4 == var0[1] / 4 && var0[1] / 4 == var0[2] / 4) {
         return 3;
      } else {
         int var2;
         label152: {
            if (var0.length != 6) {
               var2 = 0;
               if (!var1) {
                  break label152;
               }
            }

            var2 = 1;

            do {
               int var10000;
               label138: {
                  if (var2 >= var0.length) {
                     var10000 = 1;
                     if (var1) {
                        break label138;
                     }

                     var2 = 1;
                     if (!var1) {
                        break;
                     }
                  }

                  var10000 = var2 % 2;
               }

               if (var10000 == 1 && var0[var2 - 1] / 4 != var0[var2] / 4) {
                  var2 = 0;
                  if (!var1) {
                     break;
                  }
               }

               if (var2 % 2 == 0 && var0[var2 - 1] / 4 != var0[var2] / 4 - 1) {
                  var2 = 0;
                  if (!var1) {
                     break;
                  }
               }

               ++var2;
            } while(!var1);
         }

         if (var2 != 0) {
            return 4;
         } else {
            label154: {
               if (var0.length != 8) {
                  var2 = 0;
                  if (!var1) {
                     break label154;
                  }
               }

               var2 = 1;

               do {
                  int var5;
                  label113: {
                     if (var2 >= var0.length) {
                        var5 = 1;
                        if (var1) {
                           break label113;
                        }

                        var2 = 1;
                        if (!var1) {
                           break;
                        }
                     }

                     var5 = var2 % 2;
                  }

                  if (var5 == 1 && var0[var2 - 1] / 4 != var0[var2] / 4) {
                     var2 = 0;
                     if (!var1) {
                        break;
                     }
                  }

                  if (var2 % 2 == 0 && var0[var2 - 1] / 4 != var0[var2] / 4 - 1) {
                     var2 = 0;
                     if (!var1) {
                        break;
                     }
                  }

                  ++var2;
               } while(!var1);
            }

            if (var2 != 0) {
               return 5;
            } else if (var0.length == 4 && var0[0] / 4 == var0[1] / 4 && var0[1] / 4 == var0[2] / 4 && var0[2] / 4 == var0[3] / 4) {
               return 6;
            } else {
               boolean var7;
               if (var0.length >= 3) {
                  var2 = 1;

                  byte var10001;
                  label89: {
                     while(var2 < var0.length) {
                        var7 = var0[var2 - 1];
                        var10001 = 4;
                        if (var1) {
                           break label89;
                        }

                        if (var7 / 4 != var0[var2] / 4 - 1) {
                           return -1;
                        }

                        ++var2;
                        if (var1) {
                           break;
                        }
                     }

                     var7 = var0[var0.length - 1] / 4;
                     var10001 = 12;
                  }

                  if (var7 != var10001) {
                     var7 = 1;
                     return (byte)(var7 ? 1 : -1);
                  }
               }

               var7 = 0;
               return (byte)(var7 ? 1 : -1);
            }
         }
      }
   }
}
