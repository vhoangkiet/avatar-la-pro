import java.io.DataInputStream;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class kv implements mr {
   private Image w;
   private String R;
   private byte[] f;
   private int m;
   private static final String[] o;
   private char U;
   private char n;
   private static final String[] b;

   public kv(int var1) {
      try {
         StringBuffer var10002 = (new StringBuffer()).append(cx.s());
         String[] var4 = b;
         DataInputStream var2 = new DataInputStream(tn.J(var10002.append(var4[9]).append(o[var1]).toString()));
         this.R = var2.readUTF();
         this.f = new byte[this.R.length()];
         int var3 = 0;

         try {
            while(var3 < this.f.length) {
               this.f[var3] = var2.readByte();
               ++var3;
            }
         } catch (Exception var5) {
            throw a(var5);
         }

         this.m = var2.readByte();
         cs.F(b[5]);
         this.w = cs.r(String.valueOf(var1));
         cs.V();
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   public final void R(Graphics var1, String var2, int var3, int var4, int var5) {
      int var6 = var2.length();
      if (var5 == 0) {
         var5 = var3;
      } else if (var5 == 1) {
         var5 = var3 - this.Q(var2);
      } else {
         var5 = var3 - (this.Q(var2) >> 1);
      }

      for(int var8 = 0; var8 < var6; ++var8) {
         this.U = var2.charAt(var8);
         if (this.U == ' ') {
            var5 += this.f[0] >> 1;
         } else {
            int var7;
            if ((var7 = this.R.indexOf(this.U)) == -1) {
               var7 = 0;
            }

            if (var7 >= 0) {
               var1.drawRegion(this.w, 0, var7 * this.m, this.w.getWidth(), this.m, 0, var5, var4, 20);
            }

            var5 += this.f[var7];
         }
      }

   }

   public final int Q(String var1) {
      int var2 = 0;

      for(int var3 = 0; var3 < var1.length(); ++var3) {
         this.n = var1.charAt(var3);
         if (this.n == ' ') {
            var2 += this.f[0] >> 1;
         } else {
            int var4;
            if ((var4 = this.R.indexOf(this.n)) == -1) {
               var4 = 0;
            }

            var2 += this.f[var4];
         }
      }

      return var2;
   }

   public final String[] K(String var1, int var2) {
      Vector var5;
      int var6;
      String[] var3 = new String[var6 = (var5 = this.z(var1, var2)).size()];

      for(int var4 = 0; var4 < var6; ++var4) {
         var3[var4] = (String)var5.elementAt(var4);
      }

      return var3;
   }

   public final Vector z(String var1, int var2) {
      boolean var3 = _j.R();
      Vector var4 = new Vector();
      int var5;
      if ((var5 = var1.length()) <= 1) {
         Vector var10;
         (var10 = new Vector()).addElement(var1);
         return var10;
      } else {
         String var6 = "";
         int var7 = 0;
         int var8 = 0;

         do {
            String var10000;
            while(true) {
               if (this.Q(var6) < var2) {
                  var6 = var6 + var1.charAt(var8);
                  var10000 = var1;
                  ++var8;
                  if (var3) {
                     break;
                  }

                  if (var1.charAt(var8) != '\n') {
                     if (var8 < var5 - 1) {
                        continue;
                     }

                     var8 = var5 - 1;
                  }
               }

               if (var8 != var5 - 1 && var1.charAt(var8 + 1) != ' ') {
                  int var9 = var8;

                  label77:
                  do {
                     var10000 = var1;
                     int var10001 = var8;
                     byte var10002 = 1;

                     do {
                        if (var10000.charAt(var10001 + var10002) == '\n') {
                           break label77;
                        }

                        var10000 = var1;
                        var10001 = var8;
                        var10002 = 1;
                     } while(var3);

                     if (var1.charAt(var8 + 1) == ' ' && var1.charAt(var8) != ' ' || var8 == var7) {
                        break;
                     }

                     --var8;
                  } while(!var3);

                  if (var8 == var7) {
                     var8 = var9;
                  }
               }

               var4.addElement(var1.substring(var7, var8 + 1));
               if (var8 == var5 - 1) {
                  return var4;
               }

               var7 = var8 + 1;

               label57: {
                  while(var7 != var5 - 1) {
                     var12 = var1.charAt(var7);
                     if (var3) {
                        break label57;
                     }

                     if (var12 != 32) {
                        break;
                     }

                     ++var7;
                     if (var3) {
                        break;
                     }
                  }

                  var12 = var7;
               }

               if (var12 == var5 - 1) {
                  return var4;
               }

               var8 = var7;
               var10000 = "";
               break;
            }

            var6 = var10000;
         } while(!var3);

         return var4;
      }
   }

   public final String w(String var1, String var2, String var3) {
      StringBuffer var4 = new StringBuffer();
      int var5 = var1.indexOf(var2);
      int var6 = 0;

      for(int var7 = var2.length(); var5 != -1; var5 = var1.indexOf(var2, var6)) {
         var4.append(var1.substring(var6, var5)).append(var3);
         var6 = var5 + var7;
      }

      var4.append(var1.substring(var6, var1.length()));
      return var4.toString();
   }

   public final String[] d(String var1, String var2) {
      int var3 = 0;
      int var4 = var2.length();

      for(int var5 = var1.indexOf(var2, 0); var5 != -1; ++var3) {
         var5 += var4;
         var5 = var1.indexOf(var2, var5);
      }

      String[] var10 = new String[var3 + 1];
      var3 = var1.indexOf(var2);
      int var6 = 0;

      int var7;
      for(var7 = 0; var3 != -1; ++var7) {
         var10[var7] = var1.substring(var6, var3);
         var6 = var3 + var4;
         var3 = var1.indexOf(var2, var6);
      }

      var10[var7] = var1.substring(var6, var1.length());
      return var10;
   }

   public final int n() {
      return this.m;
   }

   static {
      String[] var5 = new String[10];
      int var3 = 0;
      String var2 = "O\u0019%v#5fX\u0006R\u0001)x*\u0015\u0005]\u0006-{#\u0006R\u001b6w.\u000b\u0006^\u001b6~*\u0015\b\u0013\u0012+t;IbJ\u0003^\u001d#\u0005^\u0018%y$";
      int var4 = "O\u0019%v#5fX\u0006R\u0001)x*\u0015\u0005]\u0006-{#\u0006R\u001b6w.\u000b\u0006^\u001b6~*\u0015\b\u0013\u0012+t;IbJ\u0003^\u001d#\u0005^\u0018%y$".length();
      char var1 = '\b';
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 106;
         ++var8;
         String var10001 = var2.substring(var8, var8 + var1);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var26 = var10001.toCharArray();
               int var10004 = var26.length;
               int var6 = 0;
               byte var29 = var10000;
               var22 = var26;
               int var16 = var10004;
               char[] var38;
               int var10006;
               if (var10004 <= 1) {
                  var38 = var26;
                  var10004 = var10000;
                  var10006 = var6;
               } else {
                  var29 = var10000;
                  var16 = var10004;
                  if (var10004 <= var6) {
                     break label50;
                  }

                  var38 = var26;
                  var10004 = var10000;
                  var10006 = var6;
               }

               while(true) {
                  int var47 = var38[var10006];
                  switch (var6 % 7) {
                     case 0:
                        var47 = 86;
                        break;
                     case 1:
                        var47 = 30;
                        break;
                     case 2:
                        var47 = 46;
                        break;
                     case 3:
                        var47 = 112;
                        break;
                     case 4:
                        var47 = 37;
                        break;
                     case 5:
                        var47 = 13;
                        break;
                     default:
                        var47 = 105;
                  }

                  var38[var10006] = (char)(var47 ^ var10004 ^ var47);
                  ++var6;
                  if (var29 == 0) {
                     var10006 = var29;
                     var38 = var22;
                     var10004 = var29;
                  } else {
                     if (var16 <= var6) {
                        break;
                     }

                     var38 = var22;
                     var10004 = var29;
                     var10006 = var6;
                  }
               }
            }

            String var37 = new String(var22);
            switch (var10002) {
               case 0:
                  var5[var3++] = var37;
                  if ((var8 += var1) >= var4) {
                     b = var5;
                     String[] var11 = new String[8];
                     String[] var9 = b;
                     var11[0] = var9[3];
                     var11[1] = var9[4];
                     var11[2] = var9[2];
                     var11[3] = var9[7];
                     var11[4] = var9[1];
                     var11[5] = var9[0];
                     var11[6] = var9[8];
                     var11[7] = var9[6];
                     o = var11;
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var37;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label55;
                  }

                  var2 = "\u0013Ey*\u007fb:\fDw1\u0006ONw(g\u0014";
                  var4 = "\u0013Ey*\u007fb:\fDw1\u0006ONw(g\u0014".length();
                  var1 = 11;
                  var8 = -1;
            }

            var10000 = 54;
            ++var8;
            var10001 = var2.substring(var8, var8 + var1);
            var10002 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
