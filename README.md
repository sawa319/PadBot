# AutoTap (dựng lại từ hội thoại cũ)

## Đưa lên GitHub để build APK
1. Tạo repo mới trên GitHub, giải nén thư mục này rồi `git init && git add . && git commit -m init`, đẩy lên nhánh `main`.
2. Tab **Actions** -> workflow "Build APK" tự chạy (hoặc bấm *Run workflow*). APK nằm ở mục Artifacts (`AutoTap-apk`).
3. Muốn có Release: `git tag v1.0 && git push --tags`.

## Nhập / xuất kịch bản (trong app)
Màn hình chính, mục "2. Chọn kịch bản": **⬇ Nhập zip** và **⬆ Xuất zip**.
- Nhập được cả zip do AutoTap xuất ra lẫn zip gốc của Smart AutoClicker (như DLS27.zip), app tự chuyển đổi ảnh.
- Nếu trùng tên, kịch bản mới được đặt tên "Tên (2)".
- Kịch bản DLS27 vẫn được đóng sẵn trong `app/src/main/assets/scenarios/DLS27` và chép ra lần chạy đầu.

## Sự kiện ưu tiên (ngắt sự kiện đang chạy)
Trong màn hình sửa sự kiện, bật "Ưu tiên: ngắt sự kiện khác đang chạy" cho sự kiện cần chen vào. Khi sự kiện khác đang chạy (kể cả đang chờ) mà sự kiện này đạt điều kiện, sự kiện kia dừng ngay và chuyển sang sự kiện này. Kiểm tra mỗi khoảng 100 ms, chỉ với các sự kiện đã bật tùy chọn này.

## Lưu ý
- Chưa từng build thật (môi trường cũ không có Android SDK). Lần chạy GitHub Actions đầu tiên sẽ cho biết lỗi biên dịch còn lại, gửi log đó để sửa tiếp.
- Khoá ký `app/autotap.jks` được tạo lại, khác khoá của phiên làm việc cũ.
