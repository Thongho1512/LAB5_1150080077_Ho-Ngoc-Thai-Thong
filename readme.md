# LAB 5: Hàm băm – Chứng chỉ số – BCrypt

- **Sinh viên:** Hồ Ngọc Thái Thông - MSSV: 1150080077

---

## 1. Yêu cầu hệ thống
- **Java:** JDK 17 trở lên
- **Build tool:** Apache Maven 3.8+
- **CSDL (Tùy chọn):** Microsoft SQL Server (cổng `14333`, dùng cho chức năng lưu lịch sử và đăng ký/đăng nhập BCrypt)

---

## 2. Cài đặt Cơ sở Dữ liệu (Tùy chọn)
Mở **SQL Server Management Studio (SSMS)** và chạy lần lượt các script trong thư mục `03_SQL_SERVER/`:
1. `01_TAO_CSDL.sql`: Tạo database `LAB5_HamBam` và 3 bảng `dbo.HashHistory`, `dbo.PasswordUsers`, `dbo.CertificateHistory`.
2. `02_TAO_TAI_KHOAN.sql`: Tạo tài khoản đăng nhập `lab5_user` (mật khẩu: `LabUser@2026`).
3. `03_KIEM_TRA.sql`: Kiểm tra 20 dòng mới nhất trong cả 3 bảng.

---

## 3. Hướng dẫn chạy chương trình

### Cách 1: Chạy bằng IDE (NetBeans / IntelliJ / Eclipse / VS Code)
1. Mở IDE và chọn **Open Project** trỏ đến thư mục chứa file `pom.xml`.
2. Bấm **Run Project** (hoặc phím `F6`) để khởi động Menu giao diện chính (`week_05.frm_Menu`).

### Cách 2: Chạy bằng dòng lệnh (Terminal / Command Prompt)

```bash
# 1. Khởi chạy Menu giao diện chính:
mvn compile exec:java -Dexec.mainClass="week_05.frm_Menu"

# 2. Chạy kiểm thử tự động (Unit Tests):
mvn test
```
