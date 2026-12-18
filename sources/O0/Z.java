package O0;

import android.widget.Toast;
import com.goat.app.MainActivity;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class Z implements Runnable {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ Object f36O0;
    public final /* synthetic */ boolean lI;
    public final /* synthetic */ Object ll;

    public /* synthetic */ Z(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.Il = i;
        this.II = obj;
        this.ll = obj2;
        this.f36O0 = obj3;
        this.lI = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Toast toastMakeText;
        switch (this.Il) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.II;
                AbstractC0000a.OO0(mainActivity, "this$0");
                S0 s0 = (S0) this.ll;
                AbstractC0000a.OO0(s0, "$res");
                if (!mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                    boolean z = s0.Il;
                    boolean z2 = this.lI;
                    if (!z) {
                        boolean z3 = s0.lII;
                        String str = s0.O0O;
                        if (!z3 && !s0.Ill) {
                            C0016i c0016i = C0016i.Il;
                            if (!C0016i.IlII(str)) {
                                if (z2) {
                                    if (f1.lIlIO0(str)) {
                                        str = "Không đồng bộ được kết quả từ máy chủ";
                                    }
                                    toastMakeText = Toast.makeText(mainActivity, str, 0);
                                }
                            }
                        }
                        mainActivity.OO(str, false);
                    } else {
                        C0016i c0016i2 = C0016i.Il;
                        mainActivity.O0O0 = C0016i.O0O(mainActivity);
                        IIO0 iio0LI = (IIO0) this.f36O0;
                        if (iio0LI == null) {
                            iio0LI = lI0O.lI(mainActivity);
                        }
                        mainActivity.OO0O = iio0LI;
                        mainActivity.IlII();
                        if (z2) {
                            toastMakeText = Toast.makeText(mainActivity, "Đã đồng bộ kết quả trận đấu từ máy chủ", 0);
                        }
                    }
                    toastMakeText.show();
                    break;
                }
                break;
            default:
                H0 h0 = (H0) this.II;
                C0036s0 c0036s0 = (C0036s0) this.ll;
                C0034r0 c0034r0 = (C0034r0) this.f36O0;
                boolean z4 = this.lI;
                AbstractC0000a.OO0(h0, "this$0");
                AbstractC0000a.OO0(c0036s0, "$session");
                AbstractC0000a.OO0(c0034r0, "$reqSeq");
                C0 c0 = h0.lIl;
                Object obj = c0036s0.lI;
                if (c0 == obj && !((C0) obj).OO0O && ((C0) c0036s0.lI).OOlI == c0034r0.Il) {
                    if (!((C0) c0036s0.lI).lIlIl || ((C0) c0036s0.lI).IIllI != z4) {
                        C0 c1 = (C0) c0036s0.lI;
                        if (!c1.f3O0) {
                            int i = c1.lIlI;
                            String str2 = z4 ? "USR1" : "USR2";
                            OO0OO0 oo0oo0 = ((C0) c0036s0.lI).OO;
                            JSONObject jSONObjectPut = new JSONObject().put("signal", str2).put("native_pid", i);
                            AbstractC0000a.O0O(jSONObjectPut, "put(...)");
                            C0036s0 c0036s1 = OO0OO0.IlI;
                            oo0oo0.II("pause_signal_fallback", jSONObjectPut, false);
                            try {
                                C0050z0 c0050z0 = C0050z0.Il;
                                List list = H0.llII;
                                Process processIlIl = C0050z0.Il.IlIl(AbstractC0000a.IIl(str2, i, ((C0) c0036s0.lI).IIl), (4 & 2) != 0, true);
                                AbstractC0000a.lIllIl(processIlIl, 1500L, TimeUnit.MILLISECONDS);
                                AbstractC0000a.lI0O(processIlIl);
                            } catch (Exception e) {
                                ((C0) c0036s0.lI).OO.lI("pause_signal_failed", e);
                            }
                            break;
                        }
                    }
                }
                break;
        }
    }
}
