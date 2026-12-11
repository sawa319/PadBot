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
| Nhận diện bóng/cầu thủ → góc joystick + hành động | `vision/*` (Detector, BallTracker, Steering, VisionPipeline) | `NJJa7aFO` (đọc pixel thay vì RAM) |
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

## Nhận diện bóng và cầu thủ (mới)

Khối `"vision"` trong `layout.json` bật bộ nhận diện theo màu. Mỗi tick, `Brain` đưa khung hình qua
`VisionPipeline`: tách vùng màu (bóng, cầu thủ mình, đối thủ) → theo dõi bóng → chọn cầu thủ đang
điều khiển → ra góc joystick + hành động (`SPRINT/PASS/SHOOT/TACKLE`).

- Tấn công: chưa có bóng thì chạy chặn đầu bóng; có bóng thì chạy về khung thành, tránh đối thủ gần,
  sút khi đủ gần khung thành, chuyền khi bị chắn phía trước.
- Phòng thủ: áp sát bóng, tắc bóng khi đủ gần.
- Mất dấu bóng/cầu thủ ~10 tick (≈0,6 s) thì quay lại logic mẫu cũ. Không có khối `vision` hoặc `"enabled": false`
  thì bot chạy đúng như trước.
- `goal` khai báo cho trường hợp tấn công sang PHẢI; `Brain` tự lật theo `attackAngle` (180° = sang trái).

### Hiệu chỉnh nhận diện
1. Chụp ảnh khi đang trong trận (nhấn giữ bong bóng), mở PadBot → **Xem ảnh chụp**, chạm vào bóng / áo cầu thủ
   mình / áo đối thủ để lấy mã màu, dán vào `vision.ball.color`, `self.color`, `opponent.color`.
2. Bấm **Thử nhận diện trên ảnh chụp** (dùng JSON đang sửa, chưa cần lưu): vòng hồng = bóng,
   lục lam = mình, vàng = đối thủ. Chỉnh `tol`, `minArea`, `maxArea`, `roi` đến khi mỗi đối tượng chỉ ra đúng số lượng.
   PadBot chụp ở **nửa** độ phân giải nên diện tích tính theo ô lưới (mặc định `step` = 2).
3. Khi bot chạy, bong bóng hiện `b<bóng> s<mình> o<đối thủ> ok|?` để theo dõi.
4. Nếu bóng và áo trùng màu với vạch sân/HUD, thu hẹp `roi` hoặc đặt `marker` (màu mũi tên trên đầu cầu thủ đang điều khiển).

## Cấu hình cho chế độ khung thành ở phía trên

- Đội nhà áo đỏ; đối thủ là mọi cầu thủ không mặc đỏ (`opponentByShape`). Đối thủ áo xanh lá sẽ không nhận ra được.
- Khung thành đối phương ở phía trên (`attackAngle: 90`).
- Mất bóng: giữ B (tranh bóng), A (xoạc). Có bóng: B (chuyền), A (sút).
- `defending` nhận bằng chữ PRESSURE trên nút B; trong trận mà không thấy chữ này thì coi là `attacking`
  (chưa có ảnh chụp lúc có bóng để dò trực tiếp).
- Sau khi cài bản mới, bấm **Khôi phục mặc định** để bỏ cấu hình cũ đã lưu.

## Minimap

Khối `minimap` trong `layout.json` là đường biên sân trên minimap. Bot ưu tiên đọc minimap
(bóng trắng, hoặc hồng khi đè lên người giữ bóng; viền đen = cầu thủ đang điều khiển).
Không đọc được thì dùng màn hình chính.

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

- Nhận diện dựa trên màu: cần hiệu chỉnh theo từng game/giao diện; chưa phân biệt đồng đội với cầu thủ khác
  cùng màu, chưa dùng minimap, chưa tự hiệu chỉnh (bước tiếp theo).
- Phần vision có unit test (`gradle :app:testDebugUnitTest`, CI chạy trước khi build). Phần ghép vào
  `Brain`/`MainActivity` chưa được chạy thử trên thiết bị thật.
- Tối đa khoảng 10 ngón cùng lúc (`getMaxStrokeCount`); mỗi tick tối đa 4 lần bấm.
- Dùng bot có thể vi phạm điều khoản của game, nên tự cân nhắc rủi ro bị khoá tài khoản.
