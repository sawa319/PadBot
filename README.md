# AutoTap (dựng lại từ hội thoại cũ)

## Đưa lên GitHub để build APK
1. Tạo repo mới trên GitHub, giải nén thư mục này rồi `git init && git add . && git commit -m init`, đẩy lên nhánh `main`.
2. Tab **Actions** -> workflow "Build APK" tự chạy (hoặc bấm *Run workflow*). APK nằm ở mục Artifacts (`AutoTap-apk`).
3. Muốn có Release: `git tag v1.0 && git push --tags`.

## Nạp kịch bản DLS27 (chưa có trong gói này)
Cần giải nén DLS27.zip để có thư mục chứa `8.json` và các file `Condition_*`, rồi chạy:
    python3 convert.py <thư_mục_chứa_8.json> app/src/main/assets/scenarios/DLS27
(cần `pip install pillow`). Sau đó commit thư mục `assets/scenarios`.

## Lưu ý
- Chưa từng build thật (môi trường cũ không có Android SDK). Lần chạy GitHub Actions đầu tiên sẽ cho biết lỗi biên dịch còn lại, gửi log đó để sửa tiếp.
- Khoá ký `app/autotap.jks` được tạo lại, khác khoá của phiên làm việc cũ.
