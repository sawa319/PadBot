package O0;

import android.app.AlertDialog;
import android.widget.Button;
import android.widget.TextView;
import com.goat.app.MainActivity;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class C implements Runnable {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ Object f2O0;
    public final /* synthetic */ MainActivity lI;
    public final /* synthetic */ TextView ll;

    public /* synthetic */ C(MainActivity mainActivity, Button button, C0006d c0006d, TextView textView) {
        this.Il = 1;
        this.lI = mainActivity;
        this.II = button;
        this.f2O0 = c0006d;
        this.ll = textView;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        Object obj = this.II;
        Object obj2 = this.f2O0;
        TextView textView = this.ll;
        MainActivity mainActivity = this.lI;
        switch (this.Il) {
            case 0:
                int i = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                String str = (String) obj2;
                AbstractC0000a.OO0(str, "$rawKey");
                Button button = (Button) obj;
                AbstractC0000a.OO0(button, "$btnActivate");
                AbstractC0000a.OO0(textView, "$tvKeyMsg");
                mainActivity.IlII.post(new C(mainActivity, button, C0016i.Il.Il(mainActivity, str, false), textView));
                break;
            case 1:
                int i2 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                Button button2 = (Button) obj;
                AbstractC0000a.OO0(button2, "$btnActivate");
                C0006d c0006d = (C0006d) obj2;
                AbstractC0000a.OO0(c0006d, "$res");
                AbstractC0000a.OO0(textView, "$tvKeyMsg");
                if (!mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                    button2.setEnabled(true);
                    button2.setText("Kích hoạt Key");
                    if (!c0006d.Il) {
                        textView.setText(c0006d.lI);
                        textView.setTextColor(mainActivity.Ill);
                        textView.setVisibility(0);
                    } else {
                        C0016i c0016i = C0016i.Il;
                        mainActivity.O0O0 = C0016i.O0O(mainActivity);
                        mainActivity.O0O0();
                        MainActivity.O0O0O(mainActivity);
                    }
                    break;
                }
                break;
            case 2:
                int i3 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                C0029o0 c0029o0 = (C0029o0) obj;
                AbstractC0000a.OO0(c0029o0, "$dialogDismissed");
                AbstractC0000a.OO0(textView, "$tvStatus");
                String str2 = (String) obj2;
                AbstractC0000a.OO0(str2, "$bankDetails");
                if (!mainActivity.isFinishing() && !mainActivity.isDestroyed() && !c0029o0.Il) {
                    textView.setText(!f1.lIlIO0(str2) ? "Không tải được ảnh QR.\n" + str2 + "\nHệ thống tự kích hoạt sau khi chuyển khoản..." : "Không tải được mã QR. Vui lòng thử lại hoặc chuyển qua Binance Pay.");
                    break;
                }
                break;
            default:
                AbstractC0000a.OO0(mainActivity, "this$0");
                AbstractC0000a.OO0(textView, "$tvProgress");
                String str3 = (String) obj2;
                AbstractC0000a.OO0(str3, "$status");
                if (!mainActivity.isFinishing() && !mainActivity.isDestroyed() && ((AlertDialog) obj).isShowing()) {
                    textView.setText(str3);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ C(MainActivity mainActivity, Object obj, TextView textView, String str, int i) {
        this.Il = i;
        this.lI = mainActivity;
        this.II = obj;
        this.ll = textView;
        this.f2O0 = str;
    }

    public /* synthetic */ C(MainActivity mainActivity, String str, Button button, TextView textView) {
        this.Il = 0;
        this.lI = mainActivity;
        this.f2O0 = str;
        this.II = button;
        this.ll = textView;
    }
}
