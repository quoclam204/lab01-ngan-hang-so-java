# Lab 01 — NGÂN HÀNG SỐ (Java Console) — Kiểm tra CCCD

**MSSV:** 2212399 • **Tác giả:** Nguyễn Lê Quốc Lâm • **Phiên bản:** v1.0.0

> Bài tập xây dựng ứng dụng console **Ngân hàng số** cho phép nhập và kiểm tra **CCCD** (12 chữ số) để hiển thị **nơi sinh**, **giới tính – năm sinh** và **số ngẫu nhiên** theo đúng quy định mã hóa.

---

## 📄 Tài liệu bài tập
- File đề bài chi tiết: **[Lab01.pdf](sandbox:/mnt/data/Lab01.pdf)**  
  (bao gồm mô tả cấu trúc CCCD, bảng mã tỉnh/thành và yêu cầu chức năng).

---

## 🎯 Mục tiêu học tập
- Làm quen với **biến**, **kiểu dữ liệu**, **câu điều kiện**, **vòng lặp**.
- Sử dụng **Scanner**, **ArrayList** và **hàm** trong Java.
- Xử lý **validate đầu vào** và xây dựng **menu console** rõ ràng.

---

## 🧩 Chức năng chính
### Menu chính
- `1` — **Nhập CCCD** (có xác thực mã bảo mật).
- `0` — **Thoát** chương trình.  
> Nếu nhập khác `0` hoặc `1`, yêu cầu nhập lại.

### Luồng “Nhập CCCD”
1. Hệ thống sinh **mã bảo mật** ngẫu nhiên:
   - **Cơ bản:** số có 3 chữ số từ `100` → `999`.
   - **Nâng cao (tùy chọn):** chuỗi 6 ký tự gồm **chữ và số** (ví dụ: `xY6gf2`).
2. Người dùng nhập lại **mã bảo mật** để xác thực.
   - Sai ⇒ Hiện: `Ma xac thuc khong dung. Vui long thu lai.` và yêu cầu nhập lại.
   - Đúng ⇒ Cho nhập **CCCD**.
3. Kiểm tra hợp lệ CCCD (phải **12 ký tự số**). Nếu hợp lệ mở menu phụ:
   - `1` — **Kiểm tra nơi sinh** (từ 3 số đầu).
   - `2` — **Kiểm tra tuổi, giới tính** (từ số thứ 4 + 2 số năm sinh).
   - `3` — **Hiển thị 6 số ngẫu nhiên** (6 số cuối).
   - `0` — Quay lại/thoát.
   > Nếu nhập khác `0/1/2/3`, yêu cầu nhập lại.

---

## 🧠 Quy tắc giải mã CCCD (tóm tắt)
- **Độ dài:** 12 ký tự, tất cả là **chữ số** `[0–9]`.
- **3 số đầu:** Mã **tỉnh/thành phố** nơi khai sinh (ví dụ: `001` Hà Nội, `048` Đà Nẵng, `079` TP.HCM, `068` Lâm Đồng, …).  
  *Bảng đầy đủ nằm trong Lab01.pdf.*
- **Số thứ 4:** Mã **thế kỷ + giới tính**  
  - Thế kỷ 20 (1900–1999): **Nam `0`**, **Nữ `1`**  
  - Thế kỷ 21 (2000–2099): **Nam `2`**, **Nữ `3`**  
  - Thế kỷ 22 (2100–2199): **Nam `4`**, **Nữ `5`**  
  - Thế kỷ 23 (2200–2299): **Nam `6`**, **Nữ `7`**  
  - Thế kỷ 24 (2300–2399): **Nam `8`**, **Nữ `9`**
- **2 số tiếp theo:** **Năm sinh** (hai chữ số cuối), kết hợp với **thế kỷ** để ra năm đầy đủ.  
  > Ví dụ: mã giới tính/thế kỷ = `1` (Nữ, TK20) và năm `53` ⇒ **1953**.
- **6 số cuối:** **Khoảng số ngẫu nhiên**.

---

## 🧪 Bộ kiểm thử gợi ý
Hãy chạy thử các CCCD sau để đối chiếu kết quả chương trình:
```
001215000001
079025000002
037153000003
002193000004
048299000005
```
> Kỳ vọng: mỗi CCCD hợp lệ sẽ giải mã đúng **tỉnh/thành**, **giới tính + năm sinh**, và **6 số ngẫu nhiên**.

---

## 🏗️ Cấu trúc dự án (gợi ý)
```
Lab01/
├─ src/
│  ├─ main/
│  │  └─ java/
│  │     └─ ... (các lớp: Main.java, CccdService.java, SecurityCode.java, ProvinceMap.java, ...)
│  └─ test/ (tùy chọn)
├─ README.md
└─ Lab01.pdf
```

---

## ▶️ Cách chạy (không dùng IDE)
Yêu cầu **JDK 8+** đã cài trong máy.
```
# 1) Biên dịch
javac -d out -encoding UTF-8 $(git ls-files '*.java' 2>/dev/null || find ./src -name "*.java")

# 2) Chạy (ví dụ nếu Main có package mặc định)
java -cp out Main
```
> Nếu bạn dùng package, thay `Main` bằng **tên đầy đủ** kèm package, ví dụ: `com.lab01.Main`.

### Chạy bằng IDE
- **IntelliJ IDEA / Eclipse / VS Code**: Import thư mục dự án → chọn class `Main` → **Run**.
- Bật **UTF-8** cho console để in tiếng Việt không lỗi font.

---

## 🖥️ Ví dụ giao diện console
```
NGAN HANG SO
2212399@v1.0.0
-----------------------------
1. Nhap CCCD
0. Thoat
-----------------------------
Chon chuc nang: 1

Ma xac thuc: 482
Nhap lai ma xac thuc: 482

Nhap so CCCD: 037153000257

1. Kiem tra noi sinh
2. Kiem tra tuoi, gioi tinh
3. Kiem tra so ngau nhien
0. Thoat
Chon: 1
Noi sinh: Ninh Binh
```

---

## 🔧 Gợi ý triển khai
- Tách logic thành các lớp/phương thức: `validateCccd`, `parseProvince`, `parseGenderAndDob`, `randomSecurityCode`, …
- Dùng `Map<String,String>` lưu **mã tỉnh** → **tên tỉnh** (khởi tạo từ tệp/tĩnh).  
- Xử lý nhập liệu an toàn (trim, kiểm tra độ dài, kiểm tra toàn số).

---

## 🌟 Mở rộng (tùy chọn)
- **Mã bảo mật nâng cao:** chuỗi 6 ký tự gồm số + chữ cái.
- Thêm **log**, **đếm số lần nhập sai**, **unit test**.
- Xuất **kết quả giải mã** ra file `.txt`.

---

## 👤 Thông tin
- **Tác giả:** Nguyễn Lê Quốc Lâm (MSSV 2212399) — Đại học Đà Lạt
- **Phiên bản:** v1.0.0
- **Môn/Lab:** Lab 01 — Ngân hàng số (Java Console)

---

## 📦 Nộp bài
- Nén toàn bộ mã nguồn + tài nguyên thành `.zip` theo mẫu: `2212399_NguyenLeQuocLam_Lab01.zip`.
- Đảm bảo kèm **Lab01.pdf** và chạy qua các **testcase** trước khi nộp.
