package O0;

import android.content.Context;
import android.widget.Toast;
import com.goat.app.MainActivity;

/* JADX INFO: renamed from: O0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class RunnableC0008e implements Runnable {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il = 0;
    public final /* synthetic */ boolean lI;
    public final /* synthetic */ Object ll;

    public /* synthetic */ RunnableC0008e(llO0lI llo0li, Context context, boolean z) {
        this.lI = z;
        this.II = llo0li;
        this.ll = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        S0 s0;
        IIO0 iio0O0;
        switch (this.Il) {
            case 0:
                boolean z = this.lI;
                llO0lI llo0li = (llO0lI) this.II;
                Context context = (Context) this.ll;
                while (true) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C0016i c0016i = C0016i.Il;
                        AbstractC0000a.Ill(context);
                        s0 = C0016i.ll(context);
                        iio0O0 = s0.Il ? lI0O.O0(context, true, new OO0O(new T0(s0.lI, s0.II, s0.ll, s0.f30O0, s0.OO, s0.IlI, s0.lIl, s0.IIl), jCurrentTimeMillis, z)) : null;
                    } catch (Exception e) {
                        s0 = new S0(false, null, 0, 0, 0, 0, 0, 0, null, 0, false, false, "Không kết nối được server: " + e.getMessage(), 4094);
                    }
                    if (llo0li != null) {
                        try {
                            llo0li.II(s0, iio0O0);
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                    synchronized (C0016i.IlI) {
                        if (!C0016i.IIl) {
                            C0016i.lIl = false;
                            return;
                        }
                        C0016i.IIl = false;
                        z = C0016i.llI;
                        C0016i.llI = true;
                        llo0li = C0016i.Ill;
                        C0016i.Ill = null;
                    }
                    break;
                }
                break;
            default:
                int i = MainActivity.IlIlIlI;
                MainActivity mainActivity = (MainActivity) this.II;
                AbstractC0000a.OO0(mainActivity, "this$0");
                C0006d c0006d = (C0006d) this.ll;
                AbstractC0000a.OO0(c0006d, "$res");
                if (mainActivity.isFinishing() || mainActivity.isDestroyed() || mainActivity.O0O0.Il) {
                    return;
                }
                if (!c0006d.Il || !(!f1.lIlIO0(c0006d.OO))) {
                    if (this.lI && X0.IlIlII(c0006d.lI, "Không kết nối được server", true)) {
                        mainActivity.IlII.postDelayed(new RunnableC0037t(mainActivity, 3), 2500L);
                        return;
                    }
                    return;
                }
                C0016i c0016i2 = C0016i.Il;
                mainActivity.O0O0 = C0016i.O0O(mainActivity);
                mainActivity.O0O0();
                MainActivity.O0O0O(mainActivity);
                Toast.makeText(mainActivity, "Đã tự động khôi phục bản quyền cho thiết bị này", 0).show();
                return;
        }
    }

    public /* synthetic */ RunnableC0008e(MainActivity mainActivity, C0006d c0006d, boolean z) {
        this.II = mainActivity;
        this.ll = c0006d;
        this.lI = z;
    }
}
