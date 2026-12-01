package avatar;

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

   private Object O_obj(String var1) {
      Object var2;
      if ((var2 = this.J(var1)) == null) {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O_obj(var1)).append(var3[28]).toString());
      } else {
         return var2;
      }
   }

   public final boolean G(String var1) {
      Object var2;
      if (!(var2 = this.O_obj(var1)).equals(i)) {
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
         throw new kd(var10002.append(var5[24]).append(O_obj(var1)).append(var5[16]).toString());
      } else {
         return false;
      }
   }

   private double y(String var1) {
      Object var2;
      Object var10000 = var2 = this.O_obj(var1);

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
            throw new kd(var12.append(var11[24]).append(O_obj(var1)).append(var11[18]).toString());
         }
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O_obj(var1)).append(var3[18]).toString());
      }
   }

   public final int O(String var1) {
      Object var2;
      if ((var2 = this.O_obj(var1)) instanceof Byte) {
         return (Byte)var2;
      } else if (var2 instanceof Short) {
         return (Short)var2;
      } else if (var2 instanceof Integer) {
         return (Integer)var2;
      } else if (var2 instanceof Long) {
         return ((Long)var2).intValue();
      } else if (var2 instanceof Float) {
         return ((Float)var2).intValue();
      } else if (var2 instanceof Double) {
         return ((Double)var2).intValue();
      } else if (var2 instanceof String) {
         return (int)this.y(var1);
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O_obj(var1)).append(var3[30]).toString());
      }
   }

   public final qk V(String var1) {
      Object var2;
      if ((var2 = this.O_obj(var1)) instanceof qk) {
         return (qk)var2;
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[4]).append(O_obj(var1)).append(var3[3]).toString());
      }
   }

   public final t6 D(String var1) {
      Object var2;
      if ((var2 = this.O_obj(var1)) instanceof t6) {
         return (t6)var2;
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O_obj(var1)).append(var3[8]).toString());
      }
   }

   public final long f(String var1) {
      Object var2;
      if ((var2 = this.O_obj(var1)) instanceof Byte) {
         return (long)(Byte)var2;
      } else if (var2 instanceof Short) {
         return (long)(Short)var2;
      } else if (var2 instanceof Integer) {
         return (long)(Integer)var2;
      } else if (var2 instanceof Long) {
         return (Long)var2;
      } else if (var2 instanceof Float) {
         return ((Float)var2).longValue();
      } else if (var2 instanceof Double) {
         return ((Double)var2).longValue();
      } else if (var2 instanceof String) {
         return (long)this.y(var1);
      } else {
         StringBuffer var10002 = new StringBuffer();
         String[] var3 = a;
         throw new kd(var10002.append(var3[24]).append(O_obj(var1)).append(var3[18]).toString());
      }
   }

   public final String Q(String var1) {
      return this.O_obj(var1).toString();
   }

   public final boolean hasKey(String var1) {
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

   private static String O_str(String var0) {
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
        try {
            Enumeration object = this.Y.keys();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (true) {
                block7: {
                    if (!object.hasMoreElements()) break;
                    try {
                        block8: {
                            if (stringBuffer.length() <= 1) break block7;
                            break block8;
                        }
                        stringBuffer.append(',');
                    }
                    catch (Exception exception) {
                        throw t6.a(exception);
                    }
                }
                Object e10 = object.nextElement();
                stringBuffer.append((String)t6.O_str(e10.toString()));
                stringBuffer.append(':');
                stringBuffer.append(t6.y(this.Y.get(e10)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
        catch (Exception exception) {
            return null;
        }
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
    static String y(Object object) {
        block24: {
            block23: {
                if (object == null) return a[10];
                try {
                    if (!object.equals(null)) break block23;
                    return a[10];
                } catch (Exception exception) {
                    throw t6.a(exception);
                }
            }
            if (object instanceof ml) {
                try {
                    object = ((ml)object).X();
                } catch (Exception exception) {
                    throw new kd(exception);
                }
                try {
                    if (!(object instanceof String)) throw new kd(a[29] + object);
                    return (String)object;
                } catch (Exception exception) {
                    throw t6.a(exception);
                }
            }
            try {
                try {
                    try {
                        try {
                            if (object instanceof Byte || object instanceof Short) return t6.m(object);
                        } catch (Exception exception) {
                            throw t6.a(exception);
                        }
                        if (object instanceof Integer) return t6.m(object);
                    } catch (Exception exception) {
                        throw t6.a(exception);
                    }
                    if (!(object instanceof Long)) break block24;
                    return t6.m(object);
                } catch (Exception exception) {
                    throw t6.a(exception);
                }
            } catch (Exception exception) {
                throw t6.a(exception);
            }
        }
        try {
            try {
                try {
                    if (object instanceof Boolean || object instanceof t6) return object.toString();
                } catch (Exception exception) {
                    throw t6.a(exception);
                }
                if (object instanceof qk) return object.toString();
                return object.toString();
            } catch (Exception exception) {
                throw t6.a(exception);
            }
        } catch (Exception exception) {
            throw t6.a(exception);
        }
    }

    static String M(Object object, int n2, int n3) {
        block36: {
            Object object2;
            block40: {
                Object object3;
                boolean bl;
                block38: {
                    bl = _j.R();
                    try {
                        if (object == null || object.equals(null)) break block36;
                    }
                    catch (Exception exception) {
                        throw t6.a(exception);
                    }
                    try {
                        if (object instanceof ml && (object3 = ((ml)object).X()) instanceof String) {
                            return (String)object3;
                        }
                    }
                    catch (Exception exception) {}
                    try {
                        block37: {
                            try {
                                try {
                                    try {
                                        if (object instanceof Byte || object instanceof Short) break block37;
                                    }
                                    catch (Exception exception) {
                                        throw t6.a(exception);
                                    }
                                    if (object instanceof Integer) break block37;
                                }
                                catch (Exception exception) {
                                    throw t6.a(exception);
                                }
                                if (!(object instanceof Long)) break block38;
                            }
                            catch (Exception exception) {
                                throw t6.a(exception);
                            }
                        }
                        return t6.m(object);
                    }
                    catch (Exception exception) {
                        throw t6.a(exception);
                    }
                }
                try {
                    if (object instanceof Boolean) {
                        return object.toString();
                    }
                }
                catch (Exception exception) {
                    throw t6.a(exception);
                }
                try {
                    if (object instanceof t6) {
                        return ((t6)object).t(n2, n3);
                    }
                }
                catch (Exception exception) {
                    throw t6.a(exception);
                }
                if (object instanceof qk) {
                    char c10;
                    StringBuffer stringBuffer;
                    StringBuffer stringBuffer2;
                    block45: {
                        block42: {
                            int n4;
                            block43: {
                                int n5;
                                int n6;
                                block41: {
                                    block39: {
                                        object3 = object = (qk)object;
                                        n6 = ((qk)object).Q.size();
                                        try {
                                            if (n6 != 0) break block39;
                                            object2 = a[5];
                                            break block40;
                                        }
                                        catch (Exception exception) {
                                            throw t6.a(exception);
                                        }
                                    }
                                    stringBuffer2 = new StringBuffer("[");
                                    try {
                                        if (n6 != 1) break block41;
                                        stringBuffer2.append(t6.M(((qk)object).Q.elementAt(0), n2, n3));
                                        if (!bl) break block42;
                                    }
                                    catch (Exception exception) {
                                        throw t6.a(exception);
                                    }
                                }
                                int n7 = n3 + n2;
                                stringBuffer2.append('\n');
                                block28: for (n4 = 0; n4 < n6; ++n4) {
                                    StringBuffer stringBuffer3;
                                    block44: {
                                        try {
                                            try {
                                                n5 = n4;
                                                if (bl) break block43;
                                                if (n5 <= 0) break block44;
                                            }
                                            catch (Exception exception) {
                                                throw t6.a(exception);
                                            }
                                            stringBuffer2.append(a[27]);
                                        }
                                        catch (Exception exception) {
                                            throw t6.a(exception);
                                        }
                                    }
                                    for (int i2 = 0; i2 < n7; ++i2) {
                                        try {
                                            stringBuffer3 = stringBuffer2.append(' ');
                                            if (bl) continue block28;
                                            if (!bl) continue;
                                            break;
                                        }
                                        catch (Exception exception) {
                                            throw t6.a(exception);
                                        }
                                    }
                                    stringBuffer3 = stringBuffer2.append(t6.M(((qk)object).Q.elementAt(n4), n2, n7));
                                    if (!bl) continue;
                                }
                                stringBuffer2.append('\n');
                                n5 = n4 = 0;
                            }
                            while (n4 < n3) {
                                try {
                                    stringBuffer = stringBuffer2;
                                    c10 = ' ';
                                    if (!bl) {
                                        stringBuffer.append(c10);
                                        ++n4;
                                        if (!bl) continue;
                                        break;
                                    }
                                    break block45;
                                }
                                catch (Exception exception) {
                                    throw t6.a(exception);
                                }
                            }
                        }
                        stringBuffer = stringBuffer2;
                        c10 = ']';
                    }
                    stringBuffer.append(c10);
                    return stringBuffer2.toString();
                }
                object2 = t6.O_str(object.toString());
            }
            return (String)object2;
        }
        return a[22];
    }

   static {
      String[] var5 = new String[]{
         "Expected a ',' or '}'", // [0]
         "\\n", // [1]
         "\\f", // [2]
         "] is not a JSONArray.", // [3]
         "JSONObject[", // [4]
         "[]", // [5]
         "\\r", // [6]
         "Expected a ':' after a key", // [7]
         "] is not a JSONObject.", // [8]
         "Null key.", // [9]
         "null", // [10]
         "JSON does not allow non-finite numbers.", // [11]
         "\\b", // [12]
         "A JSONObject text must begin with '{'", // [13]
         "\"\"", // [14]
         "false", // [15]
         "] is not a Boolean.", // [16]
         ": ", // [17]
         "] is not a number.", // [18]
         "\\t", // [19]
         "Null pointer", // [20]
         ": ", // [21]
         "null", // [22]
         "{}", // [23]
         "JSONObject[", // [24]
         "000", // [25]
         "A JSONObject text must end with '}'", // [26]
         ",\n", // [27]
         "] not found.", // [28]
         "Bad value from toJSONString: ", // [29]
         "] is not a number.", // [30]
         "\\u", // [31]
         "true", // [32]
         ",\n", // [33]
         "JSON does not allow non-finite numbers" // [34]
      };
      a = var5;
      R = Boolean.TRUE;
      i = Boolean.FALSE;
      Z = new sh();
   }

   private static RuntimeException a(Exception var0) {
      return var0 == null ? null : new RuntimeException(var0);
   }
}
