package avatar;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import vn.lapro.GameMidlet;

public final class t1 {
   private static byte i;
   private static short[] z;
   private static int u;
   private static int R;
   public static kt[] m;
   public static k7[] F;
   public static Image[] N;
   private static y[] E;
   public static Vector s;
   public static Vector o;
   public static Vector v;
   public static final Hashtable A;
   public static int I;
   private static final String[] a;
   private static final long[] b;
   private static final Long[] c;

   public static void T() {
      I = -1;
   }

    public static void f(byte n2, short[] sArray, int n3, int n4) {
        block39: {
            block38: {
                block37: {
                    block36: {
                        String[] stringArray = a;
                        Object object = tn.X(stringArray[10]);
                        if (object != null) {
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])object);
                            object = new DataInputStream(byteArrayInputStream);
                            try {
                                R = ((DataInputStream)object).readInt();
                                u = ((DataInputStream)object).readInt();
                            }
                            catch (IOException iOException) {
                                stringArray = a;
                                k9.t(stringArray[20]);
                            }
                        }
                        I = 0;
                        N = new Image[n2];
                        if (!t1.a()) {
                            i = n2;
                            z = sArray;
                            u = -1;
                            R = -1;
                            try {
                                for (int i2 = 0; i2 < n2; ++i2) {
                                    ep.u().l((short)i2);
                                    ++I;
                                }
                            }
                            catch (Exception iOException) {
                                throw t1.a(iOException);
                            }
                        } else if (i > 0) {
                            for (int i3 = 0; i3 < i; ++i3) {
                                object = tn.X(a[11] + i3);
                                t1.N[i3] = tn.N((byte[])object);
                            }
                        }
                        int n5 = 0;
                        while (true) {
                            block35: {
                                try {
                                    try {
                                        if (n5 >= i) break;
                                        if (sArray[n5] == z[n5]) break block35;
                                    }
                                    catch (Exception iOException) {
                                        throw t1.a(iOException);
                                    }
                                    ep.u().l((short)n5);
                                    ++I;
                                }
                                catch (Exception iOException) {
                                    throw t1.a(iOException);
                                }
                            }
                            ++n5;
                        }
                        if (n2 - i > 0) {
                            int n6;
                            object = z;
                            z = new short[sArray.length];
                            try {
                                for (n6 = 0; n6 < ((byte[])object).length; ++n6) {
                                    t1.z[n6] = ((byte[])object)[n6];
                                }
                            }
                            catch (Exception iOException) {
                                throw t1.a(iOException);
                            }
                            try {
                                for (n6 = (int)i; n6 < n2; ++n6) {
                                    ep.u().l((short)n6);
                                    ++I;
                                }
                            }
                            catch (Exception iOException) {
                                throw t1.a(iOException);
                            }
                        }
                        try {
                            if (t1.v()) break block36;
                            u = n3;
                            ep.u().D();
                            ++I;
                            break block37;
                        }
                        catch (Exception iOException) {
                            throw t1.a(iOException);
                        }
                    }
                    try {
                        if (u != n3) {
                            u = n3;
                            ep.u().D();
                            ++I;
                        }
                    }
                    catch (Exception iOException) {
                        throw t1.a(iOException);
                    }
                }
                try {
                    if (t1.e()) break block38;
                    R = n4;
                    ep.u().W();
                    ++I;
                    break block39;
                }
                catch (Exception iOException) {
                    throw t1.a(iOException);
                }
            }
            try {
                if (R != n4) {
                    R = n4;
                    ep.u().W();
                    ++I;
                }
            }
            catch (Exception iOException) {
                throw t1.a(iOException);
            }
        }
        try {
            if (I == 0) {
                ep.u().Y();
            }
        }
        catch (Exception iOException) {
            throw t1.a(iOException);
        }
        tn.h();
    }

   public static void p(short var0, short var1, byte[] var2) {
      --I;
      z[var0] = var1;
      N[var0] = tn.N(var2);

      try {
         tn.v(a[5] + var0, var2);
      } catch (Exception var4) {
      }

      try {
         d(i, z, u, R);
         if (I == 0) {
            ep.u().Y();
         }

      } catch (Exception var3) {
         throw a(var3);
      }
   }

   public static void N() {
      ByteArrayOutputStream var0 = new ByteArrayOutputStream();
      DataOutputStream var1 = new DataOutputStream(var0);

      try {
         var1.writeInt(R);
         var1.writeInt(u);
         tn.v(a[20], var0.toByteArray());
         var1.close();
      } catch (Exception var2) {
      }
   }

   private static void g(byte[] var0) throws java.io.IOException {
      ByteArrayInputStream var11 = new ByteArrayInputStream(var0);
      DataInputStream var2;
      short var12;
      k7[] var3 = new k7[var12 = (var2 = new DataInputStream(var11)).readShort()];
      int var4 = 0;
      boolean var1 = _j.R();

      int var5;
      label286: {
         label285: {
            label284: {
               label283: {
                  label282:
                  while(true) {
                     if (var4 < var12) {
                        label291: {
                           var3[var4] = new k7();
                           var3[var4].V = (short)var2.readByte();
                           var3[var4].H = var2.readUTF();
                           var3[var4].z = var3[var4].H.toLowerCase();
                           var3[var4].P = new byte[2];
                           var3[var4].P[0] = var2.readByte();
                           var3[var4].P[1] = var2.readByte();
                           if (var1) {
                              var5 = 0;
                              break;
                           }

                           var3[var4].i = var2.readShort();
                           var3[var4].v = var2.readShort();
                           var3[var4].K[0] = var2.readShort();
                           var3[var4].L = var2.readShort();
                           var3[var4].E = var2.readShort();
                           var3[var4].y = new short[8];
                           var5 = 0;

                           while(var5 < var3[var4].y.length) {
                              k7 var29 = var3[var4];
                              if (var1) {
                                 var29.K[1] = var2.readShort();
                                 if (var1) {
                                    break label284;
                                 }

                                 ++var5;
                                 if (var1) {
                                    var5 = 0;
                                    break label284;
                                 }
                                 break label283;
                              }

                              var29.y[var5] = var2.readShort();
                              ++var5;
                              if (var1) {
                                 ++var4;
                                 if (!var1) {
                                    continue label282;
                                 }
                                 break label291;
                              }
                           }

                           ++var4;
                           if (!var1) {
                              continue;
                           }
                        }
                     }

                     E = new y[var4 = var2.readShort()];
                     var5 = 0;
                     break;
                  }

                  while(true) {
                     if (var5 >= var4) {
                        var5 = 0;
                        break;
                     }

                     y[] var30 = E;
                     if (var1) {
                        var30[var5].f[1] = var2.readShort();
                        if (var1) {
                           break label286;
                        }

                        ++var5;
                        if (var1) {
                           break label285;
                        }
                        break label284;
                     }

                     var30[var5] = new y();
                     E[var5].B = (short)var2.readByte();
                     E[var5].f[0] = var2.readShort();
                     ++var5;
                     if (var1) {
                        var5 = 0;
                        break;
                     }
                  }
               }

               while(true) {
                  if (var5 >= var12) {
                     var5 = 0;
                     break;
                  }

                  var3[var5].K[1] = var2.readShort();
                  if (var1) {
                     break;
                  }

                  ++var5;
                  if (var1) {
                     var5 = 0;
                     break;
                  }
               }
            }

            while(var5 < var4) {
               E[var5].f[1] = var2.readShort();
               if (var1) {
                  break label286;
               }

               ++var5;
               if (var1) {
                  break;
               }
            }
         }

         var5 = var2.readShort();
         s = new Vector();
      }

      var4 = 0;

      label212:
      while(true) {
         int var10000 = var4;

         label209:
         while(var10000 < var5) {
            ul var6;
            ul var32 = null;
            ul var33 = null;
            (var6 = new ul()).p = var2.readByte();
            if (var1) {
               break label212;
            }

            var6.V = var2.readUTF();
            var6.Z = var2.readUTF();
            var6.D[0] = var2.readInt();
            var6.D[1] = var2.readShort();
            var6.Y = var2.readShort();
            var6.H = var2.readShort();
            int var7 = 0;

            while(true) {
               if (var7 < 3) {
                  var32 = var6;
                  if (var1) {
                     break;
                  }

                  var6.A[var7] = var2.readShort();
                  ++var7;
                  if (!var1) {
                     continue;
                  }
               }

               var32 = var6;
               break;
            }

            var32.X = var2.readByte();
            var7 = 0;

            label197:
            while(true) {
               if (var7 < 3) {
                  var10000 = 0;
                  if (var1) {
                     continue label209;
                  }

                  int var8 = 0;

                  while(var8 < 12) {
                     var33 = var6;
                     if (var1) {
                        break label197;
                     }

                     var6.K[var7][var8] = var2.readByte();
                     ++var8;
                     if (var1) {
                        break;
                     }
                  }

                  ++var7;
                  if (!var1) {
                     continue;
                  }
               }

               var6.Q = var2.readByte();
               var6.h = var2.readShort();
               var6.O = var2.readShort();
               var33 = var6;
               break;
            }

            var33.k = var2.readShort();
            s.addElement(var6);
            ++var4;
            if (!var1) {
               continue label212;
            }
            break;
         }

         o = new Vector();
         var4 = (short)var2.readByte();
         break;
      }

      int var17 = 0;

      while(true) {
         if (var17 < var4) {
            e6 var23;
            (var23 = new e6()).B = true;
            var23.J = var2.readShort();
            var23.a = var2.readShort();
            var23.Y = var2.readByte();
            var23.l = var2.readByte();
            var23.w = var2.readUTF();
            var23.j = var2.readShort();
            if (var1) {
               break;
            }

            var23.o = var2.readShort();
            o.addElement(var23);
            ++var17;
            if (!var1) {
               continue;
            }
         }

         var17 = var2.readByte();
         break;
      }

      int var24 = 0;

      while(var24 < var17) {
         e6 var26;
         (var26 = new e6()).B = false;
         var26.J = var2.readShort();
         var26.a = var2.readShort();
         var26.w = var2.readUTF();
         var26.j = var2.readShort();
         var26.o = var2.readShort();
         ++var24;
         if (var1) {
            break;
         }
      }

      k7[] var27 = new k7[var24 = var2.readByte()];
      var4 = 0;

      while(true) {
         if (var4 < var24) {
            var27[var4] = new k7();
            var27[var4].A = true;
            if (var1) {
               break;
            }

            var27[var4].V = var2.readShort();
            var27[var4].H = var2.readUTF();
            var27[var4].z = var27[var4].H.toLowerCase();
            var27[var4].i = var2.readShort();
            var27[var4].K[0] = var2.readShort();
            short[] var34 = var27[var4].K;
            int var10001 = 1;
            DataInputStream var10002 = var2;

            label151:
            while(true) {
               var34[var10001] = var10002.readShort();
               var27[var4].N = var2.readShort();
               var27[var4].E = var2.readShort();
               var27[var4].m = var2.readByte();
               var27[var4].y = new short[8];
               var5 = 0;

               while(true) {
                  if (var5 >= var27[var4].y.length) {
                     break label151;
                  }

                  var34 = var27[var4].y;
                  var10001 = var5;
                  var10002 = var2;
                  if (var1) {
                     break;
                  }

                  var34[var5] = var2.readShort();
                  ++var5;
                  if (var1) {
                     break label151;
                  }
               }
            }

            ++var4;
            if (!var1) {
               continue;
            }
         }

         var4 = var2.readShort();
         break;
      }

      var5 = 0;

      while(true) {
         if (var5 < var4) {
            l var18;
            (var18 = new l()).X = var2.readShort();
            var18.x = var2.readUTF();
            if (var1) {
               break;
            }

            var18.T = var2.readShort();
            var18.w = var2.readShort();
            short var9 = var2.readShort();
            var18.z = new short[var9];
            var18.B = new short[var9];
            int var10 = 0;

            label130: {
               while(var10 < var9) {
                  var18.z[var10] = var2.readShort();
                  var18.B[var10] = var2.readShort();
                  if (var1) {
                     break label130;
                  }

                  ++var10;
                  if (var1) {
                     break;
                  }
               }

               v.addElement(var18);
               ++var5;
            }

            if (!var1) {
               continue;
            }
         }

         var5 = var2.readByte();
         break;
      }

      var17 = 0;

      while(true) {
         if (var17 < var5) {
            e6 var28;
            (var28 = new e6()).B = false;
            var28.J = var2.readShort();
            var28.a = var2.readShort();
            var28.w = var2.readUTF();
            var28.j = var2.readInt();
            if (var1) {
               break;
            }

            var28.o = var2.readInt();
            o.addElement(var28);
            ++var17;
            if (!var1) {
               continue;
            }
         }

         F = new k7[var12 + var24];
         break;
      }

      var17 = 0;

      while(true) {
         if (var17 < var12) {
            k7[] var35 = F;
            k7 var36 = var3[var17];
            if (!var1) {
               var35[var17] = var36;
               ++var17;
               if (!var1) {
                  continue;
               }

               var17 = var12;
            } else {
               var35[var17] = var36;
               ++var17;
               if (var1) {
                  return;
               }
            }
         } else {
            var17 = var12;
         }

         while(var17 < var24 + var12) {
            F[var17] = var27[var17 - var12];
            ++var17;
            if (var1) {
               return;
            }
         }

         return;
      }
   }

   public static void R() {
      GameMidlet.b_int = (int)(System.currentTimeMillis() % a(26427, 7954638874255308205L));
      _z.W();
      w1.V();
      _w.s();
      String var0 = vo.i(_6._4, 8);
      StringBuffer var10000 = new StringBuffer();
      String[] var4 = a;
      _6._4 = var10000.append(var4[0]).append(var0).toString();
      d9.t = _6._4 + GameMidlet.c + _w.c + vo.i(GameMidlet.b_str, -3);

      for(int var5 = 0; var5 < GameMidlet.b_str.length() + GameMidlet.c.length(); ++var5) {
         StringBuffer var1 = new StringBuffer(String.valueOf(d9.t));
         String var2 = vo.i(GameMidlet.b_str, -3) + vo.i(GameMidlet.c, 2) + vo.i(w1.U + (var5 - 7) + "l", -3);
         int var3 = var5 - GameMidlet.b_int;
         var10000 = (new StringBuffer()).append(var2).append(_6._4.substring(3));
         var4 = a;
         if ((var2 = System.getProperty(var10000.append(var4[24]).toString())) == null) {
            if (var3 % 2 == 0) {
               var2 = GameMidlet.c + var4[23] + GameMidlet.b_int + var4[2] + GameMidlet.b_int * 82 + var4[13] + var3 + var4[21];
            } else if (var3 % 3 == 0) {
               var10000 = (new StringBuffer()).append(GameMidlet.c);
               var4 = a;
               var2 = var10000.append(var4[12]).append(GameMidlet.b_int).append(GameMidlet.b_int).append(var4[7]).append(GameMidlet.b_int * 93).append(var3).append(var4[19]).toString();
            } else {
               var10000 = (new StringBuffer()).append(GameMidlet.c);
               var4 = a;
               var2 = var10000.append(var4[16]).append(GameMidlet.b_int).append(GameMidlet.b_int).append(var4[4]).append(GameMidlet.b_int * 121).append(var4[22]).append(var3).append(var4[14]).toString();
            }

            _t.f = _t.f + GameMidlet.b_int;
            var2 = var2;
         } else {
            _t.f = _t.f + w1.U;
            var10000 = new StringBuffer();
            var4 = a;
            var2 = var10000.append(var4[15]).append(GameMidlet.b_int).append("y").append(vo.i(var2, GameMidlet.b_int)).append(var3).append(var4[9]).toString();
         }

         d9.t = var1.append(var2).toString();
         _w.c = _w.c + d9.t.substring(0, 2);
      }

      w1.V();
   }

   public static void f(byte[] var0) throws java.io.IOException {
      --I;
      g(var0);
      tn.v(a[6], var0);
      if (I == 0) {
         ep.u().Y();
      }

   }

   private static boolean e() {
      String[] var1 = a;
      byte[] var0;
      byte[] var10000 = var0 = tn.X(var1[8]);

      try {
         if (var10000 == null) {
            return false;
         }
      } catch (Exception var3) {
         throw a(var3);
      }

      try {
         g(var0);
      } catch (Exception var2) {
         k9.t(a[8]);
      }

      return true;
   }

   private static void W(byte[] var0) throws java.io.IOException {
      ByteArrayInputStream var6 = new ByteArrayInputStream(var0);
      DataInputStream var7;
      short var1 = (var7 = new DataInputStream(var6)).readShort();
      Vector var2 = new Vector();
      short var3 = 0;

      for(int var4 = 0; var4 < var1; ++var4) {
         kt var5;
         (var5 = new kt()).n = var7.readShort();
         if (var5.n > var3) {
            var3 = var5.n;
         }

         var5.V = var7.readShort();
         var5.w = (short)var7.readByte();
         var5.Z = (short)var7.readByte();
         var5.p = (short)var7.readByte();
         var5.U = (short)var7.readByte();
         var2.addElement(var5);
      }

      m = new kt[var3 + 1];

      for(int var8 = 0; var8 < var1; ++var8) {
         kt var9 = (kt)var2.elementAt(var8);
         m[var9.n] = var9;
      }

   }

   public static void P(byte[] var0) throws java.io.IOException {
      --I;
      W(var0);
      tn.v(a[1], var0);
      if (I == 0) {
         ep.u().Y();
      }

   }

   private static boolean v() {
      String[] var1 = a;
      byte[] var0;
      byte[] var10000 = var0 = tn.X(var1[17]);

      try {
         if (var10000 == null) {
            return false;
         }
      } catch (Exception var3) {
         throw a(var3);
      }

      try {
         W(var0);
      } catch (Exception var2) {
         k9.t(a[17]);
      }

      return true;
   }

   private static void d(byte var0, short[] var1, int var2, int var3) {
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();
      DataOutputStream var5 = new DataOutputStream(var4);

      try {
         var5.writeByte(var0);
         var5.writeInt(var2);
         var5.writeInt(var3);
         var2 = 0;

         try {
            while(var2 < var0) {
               var5.writeShort(var1[var2]);
               ++var2;
            }
         } catch (Exception var6) {
            throw a(var6);
         }

         byte[] var9 = var4.toByteArray();
         tn.v(a[18], var9);
         var5.close();
      } catch (Exception var7) {
      }
   }

   private static boolean a() {
      String[] var2 = a;
      DataInputStream var0;
      DataInputStream var10000 = var0 = k9.E(var2[3]);

      try {
         if (var10000 == null) {
            return false;
         }
      } catch (Exception var5) {
         throw a(var5);
      }

      try {
         i = var0.readByte();
         u = var0.readInt();
         R = var0.readInt();
         z = new short[i];
         int var1 = 0;

         try {
            while(var1 < i) {
               z[var1] = var0.readShort();
               ++var1;
            }
         } catch (IOException var3) {
            throw a(var3);
         }

         var0.close();
      } catch (IOException var4) {
         k9.t(a[18]);
      }

      return true;
   }

   public static y O(int var0) {
      for(int var1 = 0; var1 < E.length; ++var1) {
         if (E[var1].B == var0) {
            return E[var1];
         }
      }

      return null;
   }

   public static k7 q(int var0) {
      for(int var1 = 0; var1 < F.length; ++var1) {
         if (var0 == F[var1].V) {
            return F[var1];
         }
      }

      return null;
   }

   public static ul L(int var0) {
      int var1 = s.size();

      for(int var2 = 0; var2 < var1; ++var2) {
         ul var3;
         if ((var3 = (ul)s.elementAt(var2)).p == var0) {
            return var3;
         }
      }

      return null;
   }

   public static k7 I(int var0) {
      for(int var1 = 0; var1 < F.length; ++var1) {
         if (F[var1].V == var0) {
            return F[var1];
         }
      }

      return null;
   }

   public static void o(Graphics var0, int var1, int var2, int var3, int var4) {
      if (m((short)var1).T != -1) {
         var0.drawImage(m((short)var1).g, var2, var3, var4);
      }

   }

   public static qs m(short var0) {
      qs var1;
      if ((var1 = (qs)A.get("" + var0)) == null) {
         var1 = new qs();
         A.put("" + var0, var1);
         ep.u().v(var0);
      } else if (var1.T >= 0) {
         var1.T = (int)(System.currentTimeMillis() / a(24423, 3994373864442596850L));
      }

      return var1;
   }

   public static void H() {
      if (A.size() > 50) {
         Enumeration var0 = A.keys();

         while(var0.hasMoreElements()) {
            String var1 = (String)var0.nextElement();
            qs var2;
            if ((var2 = (qs)A.get(var1)).T != -1 && System.currentTimeMillis() / a(9707, 2048632994985310076L) - (long)var2.T > (long)vo.i) {
               A.remove(var1);
            }
         }
      }

   }

   public static l C(short var0) {
      for(int var1 = 0; var1 < v.size(); ++var1) {
         l var2;
         if ((var2 = (l)v.elementAt(var1)).X == var0) {
            return var2;
         }
      }

      return null;
   }

   static {
      int var32 = 0;
      int var33 = 0;

      String[] var13 = new String[]{
         "xac", // [0]
         "avatarImgFarm", // [1]
         "3555d", // [2]
         "avatarDataFarm", // [3]
         "11233r8ddd", // [4]
         "avatarImgBigFarm", // [5]
         "avatarTreeInfoFarm", // [6]
         "11233r3yr7839", // [7]
         "avatarTreeInfoFarm", // [8]
         "t251", // [9]
         "avatarVSFarm", // [10]
         "avatarImgBigFarm", // [11]
         "xs", // [12]
         "824d87", // [13]
         "t252", // [14]
         "ig_", // [15]
         "fv", // [16]
         "avatarImgFarm", // [17]
         "avatarDataFarm", // [18]
         "t251", // [19]
         "avatarVSFarm", // [20]
         "t250", // [21]
         "srg", // [22]
         "tr", // [23]
         "ei" // [24]
      };
      a = var13;
      long var0 = 3066573821150953251L;
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "6à\u009c~B\b\u008b·Dê%M·¶Ê\u0088\u001dàuyM\u0002q9";
      int var5 = "6à\u009c~B\b\u008b·Dê%M·¶Ê\u0088\u001dàuyM\u0002q9".length();
      int var2 = 0;

      do {
         int var24 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var24, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         var24 = var3++;
         long var47 = (((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L) ^ var0;
         boolean var39 = true;
         var6[var24] = var47;
      } while(var2 < var5);

      b = var6;
      c = new Long[3];
      s = new Vector();
      o = new Vector();
      v = new Vector();
      A = new Hashtable();
      I = -1;
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 21143) & 32767;
      if (c[var3] == null) {
         c[var3] = new Long(b[var3] ^ var1);
      }

      return c[var3];
   }
}
