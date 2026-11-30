package avatar;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.SocketConnection;

public final class w9 implements v0 {
   private static final w9 f = new w9();
   private DataOutputStream S;
   public DataInputStream O;
   public vz n;
   private SocketConnection l;
   public boolean r;
   public boolean t;
   private final k4 j = new k4(this);
   private Thread g;
   public Thread k;
   public int X;
   public int T;
   boolean W;
   public byte[] V = null;
   private byte G;
   private byte H;
   long J;
   public String i = "";
   public static boolean h;

   public static w9 g() {
      return f;
   }

   public final boolean O() {
      return this.r;
   }

   public final void m(vz var1) {
      this.n = var1;
   }

   public final void r(String var1) {
      if (!this.r && !this.t) {
         this.W = false;
         this.l = null;
         this.g = new Thread(new qf(this, var1));
         this.g.start();
      }

   }

   public final void C(hj var1) {
      this.j.l.addElement(var1);
   }

   private synchronized void j(hj var1) {
      boolean var2 = _j.c();
      byte[] var3 = var1.R.toByteArray();

      try {
         if (this.W) {
            byte var11 = this.N(var1.Q);
            this.S.writeByte(var11);
         } else {
            this.S.writeByte(var1.Q);
         }

         label90: {
            IOException var15;
            if (var3 != null) {
               label91: {
                  int var12 = var3.length;
                  if (this.W) {
                     byte var4 = this.N((byte)(var12 >> 8));
                     boolean var10000 = var2;
                     this.S.writeByte(var4);
                     var12 = this.N((byte)var12);

                     try {
                        this.S.writeByte(var12);
                        if (var10000) {
                           break label91;
                        }
                     } catch (IOException var9) {
                        var15 = var9;
                        boolean var10001 = false;
                        throw a(var15);
                     }
                  }

                  try {
                     this.S.writeShort(var12);
                  } catch (IOException var8) {
                     var15 = var8;
                     boolean var16 = false;
                     throw a(var15);
                  }
               }

               label60: {
                  if (this.W) {
                     int var13 = 0;

                     while(var13 < var3.length) {
                        try {
                           var3[var13] = this.N(var3[var13]);
                           if (!var2) {
                              break label60;
                           }

                           ++var13;
                           if (!var2) {
                              break;
                           }
                        } catch (IOException var7) {
                           throw a(var7);
                        }
                     }
                  }

                  this.S.write(var3);
                  this.X += 5 + var3.length;
               }

               try {
                  if (var2) {
                     break label90;
                  }
               } catch (IOException var6) {
                  var15 = var6;
                  boolean var17 = false;
                  throw a(var15);
               }
            }

            try {
               this.S.writeShort(0);
               this.X += 5;
            } catch (IOException var5) {
               var15 = var5;
               boolean var18 = false;
               throw a(var15);
            }
         }

         this.S.flush();
      } catch (IOException var10) {
      }
   }

   private byte N(byte var1) {
      byte[] var10000 = this.V;
      byte var10003 = this.H;
      this.H = (byte)(var10003 + 1);
      var1 = (byte)(var10000[var10003] & 255 ^ var1 & 255);
      if (this.H >= this.V.length) {
         this.H = (byte)(this.H % this.V.length);
      }

      return var1;
   }

   public final void O() {
      this.i();
   }

   private void i() {
      this.V = null;
      this.G = 0;
      this.H = 0;

      try {
         this.r = false;
         this.t = false;
         if (this.l != null) {
            this.l.close();
            this.l = null;
         }

         try {
            if (this.S != null) {
               this.S.close();
               this.S = null;
            }
         } catch (Exception var2) {
            throw a(var2);
         }

         try {
            if (this.O != null) {
               this.O.close();
               this.O = null;
            }
         } catch (Exception var3) {
            throw a(var3);
         }

         this.k = null;
         System.gc();
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }

   static SocketConnection o(w9 var0) {
      return var0.l;
   }

   static k4 u(w9 var0) {
      return var0.j;
   }

   static void o(w9 var0, SocketConnection var1) {
      var0.l = var1;
   }

   static void u(w9 var0, DataOutputStream var1) {
      var0.S = var1;
   }

   static void D(w9 var0, hj var1) {
      var0.j(var1);
   }

   static void g(w9 var0) {
      var0.i();
   }

   static byte T(w9 var0, byte var1) {
      byte[] var10000 = var0.V;
      byte var10003 = var0.G;
      var0.G = (byte)(var10003 + 1);
      var1 = (byte)(var10000[var10003] & 255 ^ var1 & 255);
      if (var0.G >= var0.V.length) {
         var0.G = (byte)(var0.G % var0.V.length);
      }

      return var1;
   }

   private static Exception a(Exception var0) {
      return var0;
   }
}
