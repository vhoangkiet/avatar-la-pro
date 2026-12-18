package avatar;

import java.io.DataInputStream;
import java.io.InputStream;

/**
 * Giải captcha 4 chữ số offline bằng template + bảng điểm trong /captcha.bin.
 * Port 1:1 từ app.fo của AVATAR_NST (giữ nguyên thuật toán gốc).
 */
public final class CaptchaOCR {
   private static boolean tried;
   private static boolean ready;

   private static int baseX;
   private static int advance;
   private static int glyphW;
   private static int lastOffset;
   private static int lastW;
   private static int glyphH;
   private static int minBlob;
   private static int threshold;

   private static int[] table;
   private static int[][] first;
   private static int[][] last;

   private CaptchaOCR() {
   }

   public static synchronized boolean isReady() {
      ensureLoaded();
      return ready;
   }

   /**
    * @param rgb    mảng ARGB lấy từ Image.getRGB
    * @param width  chiều rộng ảnh
    * @param height chiều cao ảnh
    * @return chuỗi 4 chữ số, hoặc null nếu không giải được
    */
   public static String solve(int[] rgb, int width, int height) {
      ensureLoaded();
      if (!ready || rgb == null || width <= 0 || height < glyphH) {
         return null;
      }
      boolean[][] ink = toInk(rgb, width, height);
      ink = keepLarge(ink, width, height, minBlob);
      String head = matchFirstThree(ink, width);
      int tail = matchLast(ink, width, height);
      if (tail < 0) {
         return null;
      }
      return head + tail;
   }

   private static void ensureLoaded() {
      if (tried) {
         return;
      }
      tried = true;
      try {
         InputStream is = CaptchaOCR.class.getResourceAsStream("/captcha.bin");
         if (is == null) {
            return;
         }
         DataInputStream in = new DataInputStream(is);
         try {
            baseX = in.readByte();
            advance = in.readByte();
            glyphW = in.readByte();
            lastOffset = in.readByte();
            lastW = in.readByte();
            glyphH = in.readByte();
            minBlob = in.readByte();
            threshold = in.readByte();

            table = new int[256];
            for (int i = 0; i < 256; ++i) {
               table[i] = in.readInt();
            }
            first = readTemplates(in, glyphW);
            last = readTemplates(in, lastW);
         } finally {
            try {
               in.close();
            } catch (Throwable ignored) {
            }
         }
      } catch (Throwable t) {
         first = null;
         last = null;
      }
      if (first != null && last != null && allPresent(first) && allPresent(last)) {
         ready = true;
      } else {
         first = null;
         last = null;
      }
   }

   private static int[][] readTemplates(DataInputStream in, int width) throws Exception {
      int[][] out = new int[10][];
      for (int i = 0; i < 10; ++i) {
         boolean present = in.readByte() != 0;
         int[] cells = new int[glyphH * width];
         for (int j = 0; j < cells.length; ++j) {
            cells[j] = in.readUnsignedByte();
         }
         out[i] = present ? cells : null;
      }
      return out;
   }

   private static boolean allPresent(int[][] templates) {
      for (int i = 0; i < templates.length; ++i) {
         if (templates[i] == null) {
            return false;
         }
      }
      return true;
   }

   // pixel đậm (alpha != 0 và có kênh RGB <= 127) được coi là mực
   private static boolean[][] toInk(int[] rgb, int width, int height) {
      boolean[][] ink = new boolean[height][width];
      for (int y = 0; y < height; ++y) {
         for (int x = 0; x < width; ++x) {
            int px = rgb[y * width + x];
            ink[y][x] = px >>> 24 != 0
                  && (((px >> 16) & 255) <= 127 || ((px >> 8) & 255) <= 127 || (px & 255) <= 127);
         }
      }
      return ink;
   }

   // bỏ các đốm mực nhỏ hơn minBlob (khử nhiễu)
   private static boolean[][] keepLarge(boolean[][] ink, int width, int height, int minBlob) {
      boolean[][] out = new boolean[height][width];
      boolean[][] seen = new boolean[height][width];
      int[] stack = new int[width * height];
      int[] comp = new int[width * height];
      for (int y = 0; y < height; ++y) {
         for (int x = 0; x < width; ++x) {
            if (!ink[y][x] || seen[y][x]) {
               continue;
            }
            int sp = 0;
            int n = 0;
            stack[sp++] = y * width + x;
            seen[y][x] = true;
            while (sp > 0) {
               int idx = stack[--sp];
               comp[n++] = idx;
               int cy = idx / width;
               int cx = idx % width;
               for (int dy = -1; dy <= 1; ++dy) {
                  for (int dx = -1; dx <= 1; ++dx) {
                     int ny = cy + dy;
                     int nx = cx + dx;
                     if (ny < 0 || ny >= height || nx < 0 || nx >= width || !ink[ny][nx] || seen[ny][nx]) {
                        continue;
                     }
                     seen[ny][nx] = true;
                     stack[sp++] = ny * width + nx;
                  }
               }
            }
            if (n < minBlob) {
               continue;
            }
            for (int i = 0; i < n; ++i) {
               out[comp[i] / width][comp[i] % width] = true;
            }
         }
      }
      return out;
   }

   private static int score(boolean ink, int v) {
      if (v < threshold) {
         v = threshold;
      } else if (v > 255 - threshold) {
         v = 255 - threshold;
      }
      return ink ? table[v] : table[255 - v];
   }

   private static boolean at(boolean[][] ink, int width, int height, int x, int y) {
      return y >= 0 && y < height && x >= 0 && x < width && ink[y][x];
   }

   private static String matchFirstThree(boolean[][] ink, int width) {
      int height = ink.length;
      int span = 2 * advance + glyphW;
      int bestScore = Integer.MIN_VALUE;
      String best = null;
      for (int d0 = 0; d0 < 10; ++d0) {
         for (int d1 = 0; d1 < 10; ++d1) {
            for (int d2 = 0; d2 < 10; ++d2) {
               int sum = 0;
               for (int y = 0; y < glyphH; ++y) {
                  for (int x = 0; x < span; ++x) {
                     int dark = 255;
                     for (int j = 0; j < 3; ++j) {
                        int nx = x - j * advance;
                        if (nx >= 0 && nx < glyphW) {
                           int[] t = j == 0 ? first[d0] : (j == 1 ? first[d1] : first[d2]);
                           dark = dark * (255 - t[y * glyphW + nx]) / 255;
                        }
                     }
                     sum += score(at(ink, width, height, baseX + x, y), 255 - dark);
                  }
               }
               if (sum > bestScore) {
                  bestScore = sum;
                  best = "" + d0 + d1 + d2;
               }
            }
         }
      }
      return best;
   }

   private static int matchLast(boolean[][] ink, int width, int height) {
      int bestScore = Integer.MIN_VALUE;
      int best = -1;
      for (int shift = -1; shift <= 1; ++shift) {
         int x0 = baseX + lastOffset + shift;
         for (int d = 0; d < 10; ++d) {
            int sum = 0;
            for (int y = 0; y < glyphH; ++y) {
               for (int x = 0; x < lastW; ++x) {
                  sum += score(at(ink, width, height, x0 + x, y), last[d][y * lastW + x]);
               }
            }
            if (sum > bestScore) {
               bestScore = sum;
               best = d;
            }
         }
      }
      return best;
   }
}
