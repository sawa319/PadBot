# PadBot – bộ điều khiển game tự viết (không cần root)

Khung bot điều khiển game bóng đá dạng joystick + nút (ví dụ Dream League Soccer).
Chạy bằng AccessibilityService và MediaProjection, không cần root, không đụng tới bộ nhớ game.

## Kiến trúc (đối chiếu với app gốc)

| Tầng | File | Tương đương trong `libgoat_core.so` |
|---|---|---|
| Chạm (joystick, nút, giữ nhiều ngón) | `TouchController.kt` | `Q772jPQaU7r`, `LPm4_wfVKIre` |
| Quyết định (nhận diện trạng thái → hành động) | `Brain.kt` | `IS35FtLd4IO` (`Handle*`) |
| Nhìn (đọc pixel màn hình) | `Capture.kt`, `CaptureService.kt` | `NJJa7aFO` (app gốc đọc RAM, ở đây đọc pixel) |
| Vòng lặp + bong bóng nổi | `BotService.kt` | overlay + service |
| Cấu hình toạ độ/màu | `assets/layout.json`, `Config.kt` | `BotConfig` |
| Cấp quyền + hiệu chỉnh | `MainActivity.kt` | `MainActivity` |

Vòng lặp: mỗi tick (mặc định 60 ms) thì `Brain.step()` đọc khung hình mới nhất, nhận diện trạng thái
và ra lệnh cho `TouchController`. Sau đó `flush()` gom tất cả thành một gesture nhiều ngón.
Tick kế chỉ chạy khi gesture trước đã xong.

## Build APK (không cần Android Studio)

1. Tạo repo GitHub mới và đẩy toàn bộ thư mục này lên.
2. Vào tab **Actions**, chọn workflow **build-apk** và để nó chạy (tự chạy mỗi lần push).
3. Khi xong, tải file **PadBot-apk** ở mục Artifacts, giải nén để lấy `app-debug.apk`.

Nếu có Android Studio: mở thư mục và bấm Run.

## Cài đặt trên điện thoại

1. Cài APK. Trên Android 13 trở lên, nếu không bật được trợ năng thì vào
   *Cài đặt → Ứng dụng → PadBot → ⋮ → Cho phép cài đặt bị hạn chế*.
2. Mở PadBot, bấm **1. Bật dịch vụ trợ năng PadBot**. Bong bóng ▶ sẽ hiện ra.
3. Bấm **2. Cho phép đọc màn hình** và chọn *Toàn bộ màn hình*.

## Hiệu chỉnh (bắt buộc, vì toạ độ mặc định chỉ là ước lượng)

1. Vào game, đến màn hình cần nhận diện (đang tấn công, phòng ngự, menu...).
2. **Nhấn giữ** bong bóng khoảng 1 giây để chụp.
3. Mở PadBot, bấm **Xem ảnh chụp**, rồi chạm vào ảnh. Bạn sẽ nhận được dòng
   `{ "x": .., "y": .., "color": "#RRGGBB", "tol": 30 }`.
4. Dán vào `layout.json` trong app:
   - `joystick` / `buttons`: toạ độ tâm joystick và các nút.
   - `states`: mỗi trạng thái là danh sách điểm dò màu. **Tất cả** điểm phải khớp
     thì trạng thái mới được nhận. Trạng thái nào đứng trước thì được ưu tiên.
     Nên chọn điểm đặc trưng, ví dụ icon nút đổi màu khi có hoặc mất bóng.
   - `menuTaps`: trạng thái menu nào thì bấm vào đâu.
   - `attackAngle`: hướng tấn công tính bằng độ (0 = sang phải, 180 = sang trái). Đổi sân sau hiệp 1 thì phải đổi giá trị này.
5. Bấm **Lưu cấu hình**, rồi dừng và chạy lại bong bóng.

Toạ độ chuẩn hoá trong khoảng 0..1 theo màn hình **ngang**, nên dùng được cho mọi độ phân giải.

## Viết logic của bạn

Mọi chiến thuật nằm trong `Brain.kt`. Các lệnh có sẵn:

```kotlin
t.joystick(angleDeg, strength)   // đẩy joystick, ngón được giữ liên tục giữa các tick
t.releaseJoystick()
t.hold("sprint", true/false)     // giữ / thả một nút
t.tap("pass")                    // bấm nhanh
t.tap("shoot", 300)              // giữ 300 ms (lực mạnh hơn)
t.tapAt(P(0.5f, 0.5f))           // bấm vào toạ độ bất kỳ
t.releaseAll()
```

Thêm trạng thái mới: khai báo trong `states` của JSON, rồi thêm một nhánh trong `when` của `Brain.step()`
(ví dụ `"free_kick" -> freeKick(t, now)`).

## Giới hạn hiện tại

- Bot chưa biết vị trí bóng và cầu thủ, mới chỉ biết "đang ở màn hình nào". Bước nâng cấp tiếp theo
  là xử lý ảnh trong `Frame`: tìm minimap, chấm màu cầu thủ, quả bóng.
- Tối đa khoảng 10 ngón cùng lúc (`getMaxStrokeCount`); mỗi tick tối đa 4 lần bấm.
- Dùng bot có thể vi phạm điều khoản của game, nên tự cân nhắc rủi ro bị khoá tài khoản.
