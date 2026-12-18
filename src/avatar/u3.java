package avatar;

import vn.lapro.GameMidlet;

import javax.microedition.lcdui.Image;

public class u3 implements hm {
   private _o P;
   private static final String[] a;
   private static final long b;

   u3(_o var1) {
      this.P = var1;
   }

   public final void l() {
      _o.C(this.P);
      _o var1 = this.P;
      _o.O(this.P, -1);
      _o.q(var1, -1);
      vo.p();
   }

   public u3() {
   }

    public static boolean m(Image object, hm hm2) {
        String[] stringArray;
        Object object2;
        int n2;
        int n3;
        boolean bl;
        block22: {
            bl = _j.c();
            if (GameMidlet.a_int != 3) return false;
            try {
                if (!GameMidlet.a_m6.kz) break block22;
                return false;
            }
            catch (kd kd3) {
                throw u3.a(kd3);
            }
        }
        cf cf2 = new cf((Image)object);
        Object object3 = cf2;
        int n4 = cf2.f.getWidth();
        int n5 = ((cf)object3).f.getHeight();
        int[] nArray = new int[n4 * n5];
        ((cf)object3).f.getRGB(nArray, 0, n4, 0, 0, n4, n5);
        int[][] nArray2 = new int[n5][n4];
        int n6 = 0;
        block16: while (true) {
            int n7 = n6;
            int n8 = n5;
            block17: while (n7 < n8) {
                for (n3 = 0; n3 < n4; ++n3) {
                    int n9;
                    block24: {
                        block23: {
                            int n10 = nArray[n6 * n4 + n3];
                            n8 = n10;
                            n7 = n10;
                            if (!bl) continue block17;
                            n2 = n8;
                            if (n7 == -1) break block23;
                            try {
                                block28: {
                                    if (n2 == 0) break block23;
                                    break block28;
                                }
                                n9 = 0;
                                break block24;
                            }
                            catch (kd kd5) {
                                throw u3.a(kd5);
                            }
                        }
                        n9 = 1;
                    }
                    nArray2[n6][n3] = n2 = n9;
                    if (bl) continue;
                }
                ++n6;
                if (bl) continue block16;
            }
            break;
        }
        StringBuffer stringBuffer = new StringBuffer(n5 * n4);
        n3 = 0;
        while (n3 < n5) {
            block25: {
                for (n2 = 0; n2 < n4; ++n2) {
                    try {
                        stringBuffer.append(nArray2[n3][n2]);
                        if (bl) {
                            if (bl) continue;
                            break;
                        }
                        break block25;
                    }
                    catch (kd kd6) {
                        throw u3.a(kd6);
                    }
                }
                ++n3;
            }
            if (bl) continue;
        }
        ((cf)object3).l = stringBuffer.toString();
        String string = cf2.l;
        object3 = new t6();
        try {
            String string2;
            String string3;
            Object object4;
            block27: {
                block26: {
                    object2 = Runtime.getRuntime();
                    try {
                        ((t6)object3).g(a[6], string);
                        ((t6)object3).g(a[9], _t.o().HD.L().trim());
                        ((t6)object3).t(a[0], ((Runtime)object2).totalMemory() / b);
                        ((t6)object3).g(a[5], _z.Q + ":" + _w.c + ":" + d9.t);
                        object4 = object3;
                        string3 = a[10];
                        if (System.getProperty(a[7]) != null) break block26;
                        string2 = a[4];
                        break block27;
                    }
                    catch (kd kd7) {
                        throw u3.a(kd7);
                    }
                }
                stringArray = a;
                string2 = System.getProperty(stringArray[8]);
            }
            ((t6)object4).g(string3, string2);
        }
        catch (kd kd8) {
            object2 = kd8;
            kd8.printStackTrace();
        }
        try {
            stringArray = a;
            new Thread(new ka(new dh(stringArray[1]).G(((t6)object3).toString()), stringArray[2], stringArray[3], new vh(hm2))).start();
            return true;
        }
        catch (Exception exception) {
            object2 = exception;
            exception.printStackTrace();
            return false;
        }
    }

   private static kd a(kd var0) {
      return var0;
   }

   static {
      String[] var7 = new String[]{
         "memory", // [0]
         "k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb", // [1]
         "http://captcha.kietvh.io.vn", // [2]
         "deCaptcha", // [3]
         "null", // [4]
         "providerAndClientType", // [5]
         "captchaText", // [6]
         "microedition.platform", // [7]
         "microedition.platform", // [8]
         "userName", // [9]
         "platform" // [10]
      };
      a = var7;
      long var0 = 2326726933580378027L;
      long var26 = 2326726933580377003L ^ var0;
      boolean var18 = true;
      b = var26;
   }
}
