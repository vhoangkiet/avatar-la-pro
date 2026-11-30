# Avatar LAPRO — Project & Rebuild Guide

## 1. Tổng quan dự án
- **Nền tảng**: J2ME (CLDC-1.0 / MIDP-2.0), entry point `vn.lapro.GameMidlet` (khai báo trong `META-INF/MANIFEST.MF`).
- **File gốc**: `Avatar_LAPRO.jar` (1.1 MB, chứa toàn bộ `.class` gốc hợp lệ + resources).
- **Emulator trên máy**: `/home/hoangkiet/microemu/microemulator.jar` (dùng làm compile classpath cho `javax.microedition.*` và chạy `.jar`).
- **JDK**: OpenJDK 17 (`javac --release 8` tương thích bytecode Java 8).

## 2. Cấu trúc thư mục hiện tại
- `src/avatar/*.java`: 517 class đã chuyển từ default package vào `package avatar;`.
- `src/vn/lapro/GameMidlet.java`: Entry point, đã thêm `import avatar.*;`.
- `normal/`, `META-INF/`, `icon.png`, `hello16.png`, `agent.txt`, `provider.txt`, `DataVQBD`, `vietnamese.cm.dict`: Tài nguyên game (load từ root JAR qua `getResourceAsStream("/...")`).
- `Avatar_LAPRO.jar`: Bản JAR gốc để đối chiếu bytecode (`javap -c`) hoặc làm base hybrid build.

## 3. Các bước giải mã & dựng lại đã hoàn thành (trên nhánh `develop`)
1. **Giải mã toàn bộ chuỗi (ZKM XOR)**:
   - Đã giải mã **2.280 chuỗi** trên **211 file `.java`** sang UTF-8 tiếng Việt thuần (`0` lỗi, `0` ký tự control bất thường).
   - Không còn khối `switch (... % 7)` nào trong source.
2. **Tái cấu trúc package & sửa lỗi cú pháp decompiler**:
   - Đưa 517 class vào `package avatar;` (đã kiểm tra không có `Class.forName` nào trong source).
   - Xóa `return;` bất hợp lệ trong `static {}`, khai báo bù các biến `varXX` bị thiếu trong `static {}` ở 63 file.
   - Sửa 6 lỗi `new Class; ... <init>(...)` ở `_6.java`, `d9.java`, `e8.java`, `da.java`.
3. **Tách member trùng tên kiểu bytecode**:
   - `GameMidlet.java`: Đổi tên các field `a` trùng tên khác kiểu thành `a_str3`, `b_str3`, `a_int3`, `a_str2`, `a_int`, `a_byte`, `a_str`, `a_vo`, `a_midlet`, `a_m6`, `a_cv`, `a_vec`, `a_disp`, `a_thread`; `b` thành `b_int`, `b_str`; `String a(String)` thành `a_get(String)`.
   - `vo.java`: `boolean Z()` → `Z_bool()`.
   - `m9.java`: `InputStream u(int)` → `u_stream(int)`, `int q(int)` → `q_int(int)`, `ta E(int)` → `E_ta(int)`.
   - `t6.java`: `Object O(String)` → `O_obj(String)`, `boolean V(String)` → `hasKey(String)`.
   - `_w.java`: `private static void S()` → `S_void()`.
   - `d9.java`: `public static d9 P()` → `d9_P()`.
4. **Khôi phục hàm lỗi decompile**:
   - Đã ghép lại **130 / 163** hàm `// $FF: Couldn't be decompiled` từ CFR 0.152 và sửa **38** lỗi `'catch' without 'try'`.
   - Hiện tại: **0 lỗi cú pháp (parse error)**; **416 / 518 file** biên dịch sạch không lỗi.

## 4. Kiến trúc Check Active / Backend / Captcha
Mọi giao tiếp backend của bản mod đi qua **`http://upxu.net`** (qua `ka.java` và `vu.k` / `vu.Q`, mã hóa bằng `dh(tv.j(...))`):
- **Khởi động (`getDefaultData`)**: `to.m()` (`to.java`) → callback `sy.java` → `to.X()` kiểm tra `Mod-Version`, `isEventSupport`, `isAutoLogin`, `listBlockUsers`... Nếu lỗi mạng, `to.h()` hiện `"Không thể lấy dữ liệu, auto không thể dùng được!"`.
- **Active Auto Câu Cá (`getFishing` / `_getFishing`)**: `uf.l()` (`uf.java`) → `g.java` kiểm tra `status == 1` → bật `GameMidlet.a_m6.kK = true` và đọc `color2`.
- **Giải Captcha (Online)**: `u3.m(Image, hm)` (`u3.java`) gửi ảnh captcha + thông tin user lên `http://upxu.net` với action `deCaptcha` (key `k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb`) và nhận `captchaText`. Kiểm tra gói captcha qua `s6.java` / `qo.java` (`getPeriodCaptcha`).
- **Dữ liệu cô giáo (`getAvData`)**: `eg.java` / `vl.java`.

## 5. Việc cần làm tiếp cho Agent sau (để build `.jar` chạy được)
Lệnh kiểm tra biên dịch hiện tại:
```bash
mkdir -p /tmp/src_build && find src -name "*.java" > /tmp/src_files.txt
javac --release 8 -encoding UTF-8 -Xmaxerrs 2000 -cp /home/hoangkiet/microemu/microemulator.jar -d /tmp/src_build @/tmp/src_files.txt
```
Hiện còn **102 file** (~1.051 lỗi semantic) và **32 hàm** chưa decompile được:
1. **Sửa lỗi shadowing & trùng hàm trong `_6.java`, `d9.java`, `s9.java`**:
   - Trong `_6.java`, field `_9`, `_6`, `r` che tên class `avatar._9`, `avatar._6`, `avatar.r` (thay `_9.j` → `avatar._9.j`, v.v.).
   - Xử lý 4 hàm trùng tên còn sót ở `_6.java` (`int_Q(int)`, `t()`, `f(_6)`, `P()`) và 1 hàm ở `s9.java` (`F(hj)`).
2. **Sửa lỗi biến `int`/`boolean` dùng chung**:
   - Ví dụ `var90` trong `ks.java` (khai báo `boolean` nhưng gán `0`, `1`, `-1`, `2`).
   - Một số chỗ `GameMidlet.a_m6` / `GameMidlet.a_int` / `GameMidlet.a_str` còn sót hoặc sai kiểu do context.
3. **Khôi phục 32 hàm `// $FF: Couldn't be decompiled` còn lại**:
   - Dùng `javap -c -p` trên `Avatar_LAPRO.jar` (ví dụ `javap -c -p -cp Avatar_LAPRO.jar _6`) để dựng lại 32 hàm còn thiếu (tập trung ở `_6.java`, `d9.java`, `e3.java`, `_s.java`, `t8.java`, `k9.java`, `vv.run`, `eg.N`, `ka.k`, ...).
4. **Đóng gói & chạy thử**:
   - Biên dịch `src/` vào `build/classes/`, copy resources (`normal/`, `META-INF/`, `icon.png`, `hello16.png`, `agent.txt`, `provider.txt`, `DataVQBD`, `vietnamese.cm.dict`), đóng gói `dist/Avatar_LAPRO.jar` giữ nguyên `META-INF/MANIFEST.MF`.
   - Chạy thử bằng: `java -jar /home/hoangkiet/microemu/microemulator.jar dist/Avatar_LAPRO.jar`.

