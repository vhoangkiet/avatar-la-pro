import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class cs {
   static cs h;
   private String[] E;
   private int[] f;
   private int[] t;
   private byte[] s;
   private int J;
   private int x;
   private String u;
   private final byte[] c = new byte[]{78, 103, 117, 121, 101, 110, 86, 97, 110, 77, 105, 110, 104};
   private final int b;
   private DataInputStream g;
   private static final String d;

   public cs() {
      this.b = this.c.length;
   }

   public static void V() {
      h.f();
      h = null;
      System.gc();
   }

   public cs(String var1) {
      this.b = this.c.length;
      int var2 = 0;
      int var3 = 0;
      this.u = var1;
      this.x = 0;
      this.g = new DataInputStream(this.getClass().getResourceAsStream(this.u));

      try {
         this.J = this.g.readUnsignedByte();
         ++this.x;
         this.E = new String[this.J];
         this.f = new int[this.J];
         this.t = new int[this.J];

         for(int var7 = 0; var7 < this.J; ++var7) {
            byte var4;
            byte[] var5 = new byte[var4 = this.g.readByte()];
            this.g.read(var5);
            this.o(var5);
            this.E[var7] = new String(var5);
            this.f[var7] = var2;
            this.t[var7] = this.g.readUnsignedShort();
            var2 += this.t[var7];
            var3 += this.t[var7];
            this.x += var4 + 3;
         }

         this.s = new byte[var3];
         this.g.readFully(this.s);
         this.o(this.s);
      } catch (IOException var6) {
         var6.printStackTrace();
      }

      this.f();
   }

   public static Image r(String var0) {
      return h.s(var0 + d);
   }

   public static void F(String var0) {
      h = new cs(cx.s() + var0);
   }

   private void o(byte[] var1) {
      int var2 = var1.length;

      for(int var3 = 0; var3 < var2; ++var3) {
         var1[var3] ^= this.c[var3 % this.b];
      }

   }

   private void f() {
      try {
         if (this.g != null) {
            this.g.close();
         }
      } catch (IOException var1) {
      }
   }

   private Image s(String var1) {
      for(int var2 = 0; var2 < this.J; ++var2) {
         if (this.E[var2].compareTo(var1) == 0) {
            return Image.createImage(this.s, this.f[var2], this.t[var2]);
         }
      }

      return null;
   }

   public final byte[] b(String var1) {
      boolean var2 = _j.R();
      int var3 = 0;

      while(var3 < this.J) {
         if (this.E[var3].compareTo(var1) == 0) {
            byte[] var4 = new byte[this.t[var3]];
            System.arraycopy(this.s, this.f[var3], var4, 0, this.t[var3]);
            return var4;
         }

         ++var3;
         if (var2) {
            break;
         }
      }

      return null;
   }

   static {
      d = ".png";
                     return;
   }
}
