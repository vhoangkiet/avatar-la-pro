import java.util.Enumeration;
import java.util.Hashtable;

public final class t6 {
   public static final Boolean R;
   public static final Boolean i;
   private final Hashtable Y;
   public static final Object Z;
   private static final String[] a;

   public t6() {
      this.Y = new Hashtable();
   }

   public t6(lb var1) {
      this();
      if (var1.R() != '{') {
         String[] var6 = a;
         throw var1.v(var6[13]);
      } else {
         while(true) {
            switch (var1.R()) {
               case '\u0000':
                  String[] var4 = a;
                  throw var1.v(var4[26]);
               case '}':
                  return;
               default:
                  var1.L();
                  String var3 = var1.Z().toString();
                  char var2;
                  if ((var2 = var1.R()) == '=') {
                     if (var1.d() != '>') {
                        var1.L();
                     }
                  } else if (var2 != ':') {
                     String[] var5 = a;
                     throw var1.v(var5[7]);
                  }

                  this.g(var3, var1.Z());
                  switch (var1.R()) {
                     case ',':
                     case ';':
                        if (var1.R() == '}') {
                           return;
                        }

                        var1.L();
                        break;
                     case '}':
                        return;
                     default:
                        throw var1.v(a[0]);
                  }
            }
         }
      }
   }

   public t6(String var1) {
      this(new lb(var1));
   }

   private Object O(String var1) {
      Object var2;
      if ((var2 = this.J(var1)) == null) {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O(var1)).append(var3[28]).toString());
      } else {
         return var2;
      }
   }

   public final boolean G(String var1) {
      Object var2;
      if (!(var2 = this.O(var1)).equals(i)) {
         if (var2 instanceof String) {
            String var10000 = ((String)var2).toLowerCase();
            String[] var3 = a;
            if (var10000.equals(var3[15])) {
               return false;
            }
         }

         label19: {
            if (!var2.equals(R)) {
               if (!(var2 instanceof String)) {
                  break label19;
               }

               String var6 = ((String)var2).toLowerCase();
               String[] var4 = a;
               if (!var6.equals(var4[32])) {
                  break label19;
               }
            }

            return true;
         }

         StringBuffer var10002 = new StringBuffer();
         String[] var5 = a;
         throw new kd(var10002.append(var5[24]).append(O(var1)).append(var5[16]).toString());
      } else {
         return false;
      }
   }

   private double y(String var1) {
      Object var2;
      Object var10000 = var2 = this.O(var1);

      try {
         if (var10000 instanceof Byte) {
            return (double)(Byte)var2;
         }
      } catch (Exception var7) {
         throw a(var7);
      }

      try {
         if (var2 instanceof Short) {
            return (double)(Short)var2;
         }
      } catch (Exception var10) {
         throw a(var10);
      }

      try {
         if (var2 instanceof Integer) {
            return (double)(Integer)var2;
         }
      } catch (Exception var6) {
         throw a(var6);
      }

      try {
         if (var2 instanceof Long) {
            return (double)(Long)var2;
         }
      } catch (Exception var9) {
         throw a(var9);
      }

      try {
         if (var2 instanceof Float) {
            return (double)(Float)var2;
         }
      } catch (Exception var5) {
         throw a(var5);
      }

      try {
         if (var2 instanceof Double) {
            return (Double)var2;
         }
      } catch (Exception var8) {
         throw a(var8);
      }

      if (var2 instanceof String) {
         try {
            return Double.valueOf((String)var2);
         } catch (Exception var4) {
            StringBuffer var12 = new StringBuffer();
            String[] var11 = a;
            throw new kd(var12.append(var11[24]).append(O(var1)).append(var11[18]).toString());
         }
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O(var1)).append(var3[18]).toString());
      }
   }

   public final int O(String var1) {
      Object var2;
      if ((var2 = this.O(var1)) instanceof Byte) {
         return (Byte)var2;
      } else if (var2 instanceof Short) {
         return (Short)var2;
      } else if (var2 instanceof Integer) {
         return (Integer)var2;
      } else if (var2 instanceof Long) {
         return (int)(Long)var2;
      } else if (var2 instanceof Float) {
         return (int)(Float)var2;
      } else if (var2 instanceof Double) {
         return (int)(Double)var2;
      } else if (var2 instanceof String) {
         return (int)this.y(var1);
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O(var1)).append(var3[30]).toString());
      }
   }

   public final qk V(String var1) {
      Object var2;
      if ((var2 = this.O(var1)) instanceof qk) {
         return (qk)var2;
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[4]).append(O(var1)).append(var3[3]).toString());
      }
   }

   public final t6 D(String var1) {
      Object var2;
      if ((var2 = this.O(var1)) instanceof t6) {
         return (t6)var2;
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O(var1)).append(var3[8]).toString());
      }
   }

   public final long f(String var1) {
      Object var2;
      if ((var2 = this.O(var1)) instanceof Byte) {
         return (long)(Byte)var2;
      } else if (var2 instanceof Short) {
         return (long)(Short)var2;
      } else if (var2 instanceof Integer) {
         return (long)(Integer)var2;
      } else if (var2 instanceof Long) {
         return (Long)var2;
      } else if (var2 instanceof Float) {
         return (long)(Float)var2;
      } else if (var2 instanceof Double) {
         return (long)(Double)var2;
      } else if (var2 instanceof String) {
         return (long)this.y(var1);
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O(var1)).append(var3[18]).toString());
      }
   }

   public final String Q(String var1) {
      return this.O(var1).toString();
   }

   public final boolean V(String var1) {
      return this.Y.containsKey(var1);
   }

   private static String m(Object var0) {
      if (var0 == null) {
         throw new kd(a[20]);
      } else {
         G(var0);
         String var1;
         if ((var1 = var0.toString()).indexOf(46) > 0 && var1.indexOf(101) < 0 && var1.indexOf(69) < 0) {
            while(var1.endsWith("0")) {
               var1 = var1.substring(0, var1.length() - 1);
            }

            if (var1.endsWith(".")) {
               var1 = var1.substring(0, var1.length() - 1);
            }
         }

         return var1;
      }
   }

   private Object J(String var1) {
      return var1 == null ? null : this.Y.get(var1);
   }

   public final long A(String var1, long var2) {
      try {
         return this.f(var1);
      } catch (Exception var4) {
         return 0L;
      }
   }

   public final String b(String var1, String var2) {
      Object var3;
      return (var3 = this.J(var1)) != null ? var3.toString() : var2;
   }

   public final t6 g(String var1, boolean var2) {
      this.g(var1, var2 ? Boolean.TRUE : Boolean.FALSE);
      this.g(var1, var2 ? R : i);
      return this;
   }

   public final t6 k(String var1, int var2) {
      this.g(var1, new Integer(var2));
      return this;
   }

   public final t6 t(String var1, long var2) {
      this.g(var1, new Long(var2));
      return this;
   }

   public final t6 g(String var1, Object var2) {
      if (var1 == null) {
         throw new kd(a[9]);
      } else {
         if (var2 != null) {
            G(var2);
            this.Y.put(var1, var2);
         } else {
            this.Y.remove(var1);
         }

         return this;
      }
   }

   private static String O(String var0) {
      if (var0 != null && var0.length() != 0) {
         char var1 = 0;
         int var2 = var0.length();
         StringBuffer var3;
         (var3 = new StringBuffer(var2 + 4)).append('"');

         for(int var4 = 0; var4 < var2; ++var4) {
            char var5 = var1;
            switch (var1 = var0.charAt(var4)) {
               case '\b':
                  String[] var11 = a;
                  var3.append(var11[12]);
                  break;
               case '\t':
                  String[] var10 = a;
                  var3.append(var10[19]);
                  break;
               case '\n':
                  String[] var9 = a;
                  var3.append(var9[1]);
                  break;
               case '\f':
                  String[] var8 = a;
                  var3.append(var8[2]);
                  break;
               case '\r':
                  String[] var6 = a;
                  var3.append(var6[6]);
                  break;
               case '"':
               case '\\':
                  var3.append('\\');
                  var3.append(var1);
                  break;
               case '/':
                  if (var5 == '<') {
                     var3.append('\\');
                  }

                  var3.append(var1);
                  break;
               default:
                  if (var1 < ' ') {
                     StringBuffer var10000 = new StringBuffer();
                     String[] var12 = a;
                     String var7 = var10000.append(var12[25]).append(Integer.toHexString(var1)).toString();
                     var3.append(var12[31] + var7.substring(var7.length() - 4));
                  } else {
                     var3.append(var1);
                  }
            }
         }

         var3.append('"');
         return var3.toString();
      } else {
         return a[14];
      }
   }

   private static void G(Object var0) {
      if (var0 != null) {
         if (var0 instanceof Double) {
            if (((Double)var0).isInfinite() || ((Double)var0).isNaN()) {
               String[] var1 = a;
               throw new kd(var1[34]);
            }
         } else if (var0 instanceof Float && (((Float)var0).isInfinite() || ((Float)var0).isNaN())) {
            throw new kd(a[11]);
         }
      }

   }

   public final String toString() {
      // $FF: Couldn't be decompiled
   }

   public final String G(int var1) {
      return this.t(1, 0);
   }

   private String t(int var1, int var2) {
      int var3;
      if ((var3 = this.Y.size()) == 0) {
         String[] var13 = a;
         return var13[23];
      } else {
         Enumeration var4 = this.Y.keys();
         StringBuffer var5 = new StringBuffer("{");
         int var6 = var2 + var1;
         if (var3 == 1) {
            Object var11 = var4.nextElement();
            var5.append(O(var11.toString()));
            String[] var12 = a;
            var5.append(var12[17]);
            var5.append(M(this.Y.get(var11), var1, var2));
         } else {
            while(var4.hasMoreElements()) {
               Object var9 = var4.nextElement();
               if (var5.length() > 1) {
                  String[] var8 = a;
                  var5.append(var8[33]);
               } else {
                  var5.append('\n');
               }

               for(int var7 = 0; var7 < var6; ++var7) {
                  var5.append(' ');
               }

               var5.append(O(var9.toString()));
               var5.append(a[21]);
               var5.append(M(this.Y.get(var9), var1, var6));
            }

            if (var5.length() > 1) {
               var5.append('\n');

               for(int var10 = 0; var10 < var2; ++var10) {
                  var5.append(' ');
               }
            }
         }

         var5.append('}');
         return var5.toString();
      }
   }

   static String y(Object param0) {
      // $FF: Couldn't be decompiled
   }

   static String M(Object param0, int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   static {
      String[] var5 = new String[35];
      int var3 = 0;
      String var2 = "vQ8\u0019'MvW\t)\\c\u00154\u0013F:\\cD4\u0002oG\u0002oO\u0015n\t!\u000fdW|G\t)\\\u000ej\\}h:\u000e%@=\u000byz\u00072\u000b[yVJ<'\u0002ht\u0002o[\u001avQ8\u0019'MvW\t)\\c\u00034\u0013H.\b!K3R\t#\u0019=\u0016n\t!\u000fdW|G\t)\\\u000ej\\}f*\u0016!Zg\u001d\t}\\$\u0010dRvJ\u0007\u0004]\\$\u0010'yz\u00072d]|VZh\u0012+M3RE$\u00133\u0019}\\Ge\u001a-WzGLh\u00121TqV[;R\u0002oK%r\t\u0002/\u000bw\\QC-\u001f0\u0019gVQ<\\)L`G\t*\u0019#P}\u0013^!\b,\u00194H\u000e\u0002\u0011\u000b\u0005UH$\u000f!\u0013n\t!\u000fdW|G\t)\\\u0006V|_L)\u0012j\u0002\t\t\u0012n\t!\u000fdW|G\t)\\*L~QL:R\u0002o]\f}\\$\u0010dI|ZG<\u00196\u0002\t\t\u0004]\\$\u0010\u0002HT\u000byz\u00072\u000b[yVJ<'\u0003\u0003\u0019x#r\t\u0002/\u000bw\\QC-\u001f0\u0019gVQ<\\)L`G\t-\u0012 \u0019dZ] \\cD4\u0002\u001f#\fn\t&\u00130\u0019u\\\\&\u0018j\u001dqH,\\2X\u007fFLh\u001a6V~\u0013]'6\u0017v]`]:\u0015*^)\u0013\u0012n\t!\u000fdW|G\t)\\*L~QL:R\u0002o\\\u0004G[=\u0019";
      int var4 = "vQ8\u0019'MvW\t)\\c\u00154\u0013F:\\cD4\u0002oG\u0002oO\u0015n\t!\u000fdW|G\t)\\\u000ej\\}h:\u000e%@=\u000byz\u00072\u000b[yVJ<'\u0002ht\u0002o[\u001avQ8\u0019'MvW\t)\\c\u00034\u0013H.\b!K3R\t#\u0019=\u0016n\t!\u000fdW|G\t)\\\u000ej\\}f*\u0016!Zg\u001d\t}\\$\u0010dRvJ\u0007\u0004]\\$\u0010'yz\u00072d]|VZh\u0012+M3RE$\u00133\u0019}\\Ge\u001a-WzGLh\u00121TqV[;R\u0002oK%r\t\u0002/\u000bw\\QC-\u001f0\u0019gVQ<\\)L`G\t*\u0019#P}\u0013^!\b,\u00194H\u000e\u0002\u0011\u000b\u0005UH$\u000f!\u0013n\t!\u000fdW|G\t)\\\u0006V|_L)\u0012j\u0002\t\t\u0012n\t!\u000fdW|G\t)\\*L~QL:R\u0002o]\f}\\$\u0010dI|ZG<\u00196\u0002\t\t\u0004]\\$\u0010\u0002HT\u000byz\u00072\u000b[yVJ<'\u0003\u0003\u0019x#r\t\u0002/\u000bw\\QC-\u001f0\u0019gVQ<\\)L`G\t-\u0012 \u0019dZ] \\cD4\u0002\u001f#\fn\t&\u00130\u0019u\\\\&\u0018j\u001dqH,\\2X\u007fFLh\u001a6V~\u0013]'6\u0017v]`]:\u0015*^)\u0013\u0012n\t!\u000fdW|G\t)\\*L~QL:R\u0002o\\\u0004G[=\u0019".length();
      char var1 = 21;
      int var8 = -1;

      label55:
      while(true) {
         byte var10000 = 79;
         ++var8;
         String var10001 = var2.substring(var8, var8 + var1);
         byte var10002 = -1;

         while(true) {
            label50: {
               char[] var24 = var10001.toCharArray();
               int var10004 = var24.length;
               int var6 = 0;
               byte var27 = var10000;
               var20 = var24;
               int var14 = var10004;
               char[] var36;
               int var10006;
               if (var10004 <= 1) {
                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               } else {
                  var27 = var10000;
                  var14 = var10004;
                  if (var10004 <= var6) {
                     break label50;
                  }

                  var36 = var24;
                  var10004 = var10000;
                  var10006 = var6;
               }

               while(true) {
                  int var45 = var36[var10006];
                  switch (var6 % 7) {
                     case 0:
                        var45 = 124;
                        break;
                     case 1:
                        var45 = 102;
                        break;
                     case 2:
                        var45 = 7;
                        break;
                     case 3:
                        var45 = 51;
                        break;
                     case 4:
                        var45 = 11;
                        break;
                     case 5:
                        var45 = 118;
                        break;
                     default:
                        var45 = 92;
                  }

                  var36[var10006] = (char)(var45 ^ var10004 ^ var45);
                  ++var6;
                  if (var27 == 0) {
                     var10006 = var27;
                     var36 = var20;
                     var10004 = var27;
                  } else {
                     if (var14 <= var6) {
                        break;
                     }

                     var36 = var20;
                     var10004 = var27;
                     var10006 = var6;
                  }
               }
            }

            String var35 = new String(var20);
            switch (var10002) {
               case 0:
                  var5[var3++] = var35;
                  if ((var8 += var1) >= var4) {
                     a = var5;
                     R = Boolean.TRUE;
                     i = Boolean.FALSE;
                     Z = new sh();
                     return;
                  }

                  var1 = var2.charAt(var8);
                  break;
               default:
                  var5[var3++] = var35;
                  if ((var8 += var1) < var4) {
                     var1 = var2.charAt(var8);
                     continue label55;
                  }

                  var2 = "eY&\u0003\u0000}H\u001e'\u0006, \u0012hQ7I(?^iIc\u0007&=\u001f`W-\u0000=6\u0012hK.\u000b,!A";
                  var4 = "eY&\u0003\u0000}H\u001e'\u0006, \u0012hQ7I(?^iIc\u0007&=\u001f`W-\u0000=6\u0012hK.\u000b,!A".length();
                  var1 = 2;
                  var8 = -1;
            }

            var10000 = 53;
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
