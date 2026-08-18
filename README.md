# LegalProtech DMS Backend

Backend Spring Boot của hệ thống LegalProtech DMS.

## Trạng thái mã nguồn

Repository này được phục dựng từ đúng JAR `be-0.0.1-SNAPSHOT.jar` đang triển khai trên VPS ngày 2026-08-18, vì VPS không còn repository Maven gốc.

- Java 17
- Spring Boot 4.1.0
- 235 lớp Java được phục dựng từ bytecode
- Maven metadata và resources được lấy từ JAR triển khai
- File Java gốc duy nhất còn trên VPS được giữ riêng trong `recovered-original-vps`

Xem [README_RECOVERY.md](README_RECOVERY.md) để biết nguồn gốc, checksum và giới hạn của quá trình phục dựng.

## Cấu hình

Các cấu hình nhạy cảm sử dụng biến môi trường. Không commit mật khẩu, JWT secret hoặc Google Drive credentials trực tiếp vào repository.

## Lưu ý khi build

JAR triển khai là runtime source of truth. Source decompile vẫn còn một số lỗi generic/cast do công cụ phục dựng bytecode tạo ra; cần hoàn thiện thủ công trước khi dùng source này để build thay thế JAR production.
