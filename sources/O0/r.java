package O0;

import com.goat.app.MainActivity;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ MainActivity Il;
    public final /* synthetic */ boolean lI;

    public /* synthetic */ r(MainActivity mainActivity, boolean z) {
        this.Il = mainActivity;
        this.lI = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        C0006d c0006d;
        C0006d c0006d2;
        StringBuilder sb;
        int i = MainActivity.IlIlIlI;
        MainActivity mainActivity = this.Il;
        AbstractC0000a.OO0(mainActivity, "this$0");
        C0016i c0016i = C0016i.Il;
        if (C0016i.OO0O(C0016i.llO0(mainActivity))) {
            AtomicLong atomicLong = C0016i.f42O0;
            long j = atomicLong.get();
            String strLIl = C0016i.lIl(mainActivity);
            String strLlI = C0016i.llI(mainActivity);
            C0025m0 c0025m0IIO0 = C0016i.IIO0(mainActivity);
            String str = (String) c0025m0IIO0.Il;
            long jLongValue = ((Number) c0025m0IIO0.lI).longValue();
            try {
                JSONObject jSONObjectPut = new JSONObject().put("device_id", strLIl).put("hw_fp", strLlI).put("android_id_valid", true);
                if (str.length() > 0) {
                    jSONObjectPut.put("game_version", str).put("game_version_code", jLongValue).put("abi", C0016i.Ill()).put("device_model", C0016i.IIl());
                }
                C0025m0 c0025m0IlIl = C0016i.IlIl(c0016i, "/api/licenses/restore", jSONObjectPut, C0016i.lII(mainActivity), 4);
                int iIntValue = ((Number) c0025m0IlIl.Il).intValue();
                JSONObject jSONObject = (JSONObject) c0025m0IlIl.lI;
                if (atomicLong.get() != j || C0016i.O0Il(mainActivity).optBoolean("manual_logout", false)) {
                    c0006d = new C0006d(false, "Đã hủy tự khôi phục bản quyền", null, 0, 0, null, false, 124);
                } else {
                    String strOptString = jSONObject.optString("key", "");
                    AbstractC0000a.O0O(strOptString, "optString(...)");
                    String upperCase = X0.llO0IlI(strOptString).toString().toUpperCase(Locale.ROOT);
                    AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
                    if (200 > iIntValue || iIntValue >= 300 || !jSONObject.optBoolean("valid", false) || !(!f1.lIlIO0(upperCase))) {
                        boolean zO0O0 = C0016i.O0O0(iIntValue, jSONObject);
                        if (zO0O0) {
                            C0016i.lI0O(mainActivity, false);
                        }
                        String strOptString2 = jSONObject.optString("error", "Chưa có bản quyền đang hoạt động cho thiết bị này");
                        AbstractC0000a.O0O(strOptString2, "optString(...)");
                        c0006d2 = new C0006d(false, strOptString2, null, 0, 0, null, zO0O0, 60);
                    } else {
                        String strOptString3 = jSONObject.optString("expires_at", "");
                        int iOptInt = jSONObject.optInt("months", 1);
                        int iOptInt2 = jSONObject.optInt("days", 0);
                        int iOptInt3 = jSONObject.optInt("remaining_days", iOptInt2 > 0 ? iOptInt2 : iOptInt * 30);
                        AbstractC0000a.Ill(strOptString3);
                        C0016i.IIllI(mainActivity, upperCase, strOptString3, iOptInt, iOptInt3, iOptInt2);
                        if (1 > iOptInt2 || iOptInt2 >= 30) {
                            sb = new StringBuilder();
                            sb.append(iOptInt);
                            sb.append(" tháng");
                        } else {
                            sb = new StringBuilder();
                            sb.append(iOptInt2);
                            sb.append(" ngày");
                        }
                        c0006d2 = new C0006d(true, "Đã khôi phục bản quyền (" + sb.toString() + ")", strOptString3, iOptInt, iOptInt3, upperCase, false, 64);
                    }
                    c0006d = c0006d2;
                }
            } catch (Exception e) {
                c0006d = new C0006d(false, "Không kết nối được server: " + e.getMessage(), null, 0, 0, null, false, 124);
            }
        } else {
            c0006d = new C0006d(false, "Thiết bị không có ANDROID_ID hợp lệ để tự khôi phục bản quyền", null, 0, 0, null, false, 124);
        }
        mainActivity.IlII.post(new RunnableC0008e(mainActivity, c0006d, this.lI));
    }
}
