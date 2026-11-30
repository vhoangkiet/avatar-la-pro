package avatar;

public final class ki {
   public String b;
   public String j;
   public long r;

   public ki(String var1, String var2) {
      this.b = var1 == null ? "" : var1.trim().toLowerCase();
      this.j = var2 == null ? "" : var2.trim();
      this.r = 0L;
   }

   public final boolean C(String var1) {
      return var1 != null && this.b.equalsIgnoreCase(var1.trim());
   }
}
