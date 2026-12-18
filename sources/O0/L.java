package O0;

import android.app.AlertDialog;
import android.os.Handler;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.goat.app.MainActivity;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class L implements Runnable {
    public final /* synthetic */ C0029o0 II;
    public final /* synthetic */ Object IIl;
    public final /* synthetic */ int Il = 1;
    public final /* synthetic */ Button IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f20O0;
    public final /* synthetic */ TextView OO;
    public final /* synthetic */ C0029o0 lI;
    public final /* synthetic */ Object lIl;
    public final /* synthetic */ MainActivity ll;
    public final /* synthetic */ Object llI;

    public /* synthetic */ L(C0029o0 c0029o0, C0029o0 c0029o1, MainActivity mainActivity, AlertDialog alertDialog, AbstractC0000a abstractC0000a, TextView textView, ProgressBar progressBar, Button button, TextView textView2) {
        this.lI = c0029o0;
        this.II = c0029o1;
        this.ll = mainActivity;
        this.f20O0 = alertDialog;
        this.lIl = abstractC0000a;
        this.OO = textView;
        this.IIl = progressBar;
        this.IlI = button;
        this.llI = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Button button;
        AlertDialog alertDialog = this.f20O0;
        Object obj = this.llI;
        Button button2 = this.IlI;
        Object obj2 = this.IIl;
        TextView textView = this.OO;
        Object obj3 = this.lIl;
        MainActivity mainActivity = this.ll;
        C0029o0 c0029o0 = this.II;
        C0029o0 c0029o1 = this.lI;
        switch (this.Il) {
            case 0:
                int i = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(c0029o1, "$checkingPayment");
                AbstractC0000a.OO0(mainActivity, "this$0");
                AbstractC0000a.OO0(c0029o0, "$dialogDismissed");
                C0036s0 c0036s0 = (C0036s0) obj3;
                AbstractC0000a.OO0(c0036s0, "$pollRunnable");
                C0006d c0006d = (C0006d) obj2;
                AbstractC0000a.OO0(c0006d, "$act");
                AbstractC0000a.OO0(button2, "$btnAction");
                AbstractC0000a.OO0(textView, "$tvStatus");
                C0023l0 c0023l0 = (C0023l0) obj;
                AbstractC0000a.OO0(c0023l0, "$lk");
                c0029o1.Il = false;
                if (mainActivity.isFinishing() || mainActivity.isDestroyed() || c0029o0.Il) {
                    return;
                }
                Handler handler = mainActivity.IlII;
                Object obj4 = c0036s0.lI;
                if (obj4 == null) {
                    AbstractC0000a.llO0Il("pollRunnable");
                    throw null;
                }
                handler.removeCallbacks((Runnable) obj4);
                if (c0006d.Il) {
                    alertDialog.dismiss();
                    C0016i c0016i = C0016i.Il;
                    mainActivity.O0O0 = C0016i.O0O(mainActivity);
                    mainActivity.O0O0();
                    MainActivity.O0O0O(mainActivity);
                    return;
                }
                button2.setEnabled(true);
                button2.setText("Kiểm tra thanh toán");
                textView.setText("Đã nhận key " + c0023l0.ll + ", lỗi kích hoạt: " + c0006d.lI);
                textView.setTextColor(mainActivity.Ill);
                textView.setVisibility(0);
                return;
            default:
                int i2 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(c0029o1, "$inProgress");
                AbstractC0000a.OO0(c0029o0, "$installing");
                AbstractC0000a.OO0(mainActivity, "this$0");
                AbstractC0000a abstractC0000a = (AbstractC0000a) obj3;
                AbstractC0000a.OO0(abstractC0000a, "$instRes");
                AbstractC0000a.OO0(textView, "$tvProgress");
                ProgressBar progressBar = (ProgressBar) obj2;
                AbstractC0000a.OO0(progressBar, "$progressBar");
                AbstractC0000a.OO0(button2, "$btnUpdate");
                TextView textView2 = (TextView) obj;
                AbstractC0000a.OO0(textView2, "$btnBrowser");
                c0029o1.Il = false;
                c0029o0.Il = false;
                if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                    return;
                }
                alertDialog.setCancelable(true);
                Button button3 = alertDialog.getButton(-2);
                if (button3 != null) {
                    button3.setEnabled(true);
                }
                if (abstractC0000a instanceof IlIlO0I) {
                    textView.setTextColor(mainActivity.IlI);
                    textView.setText("Cài đặt hoàn tất! Đang khởi động lại ứng dụng...");
                    alertDialog.dismiss();
                    return;
                }
                if (abstractC0000a instanceof OO0OlIl) {
                    alertDialog.dismiss();
                    Toast.makeText(mainActivity, "Bấm Cài đặt trên hộp thoại Android để hoàn tất cập nhật", 1).show();
                    return;
                }
                boolean z = abstractC0000a instanceof lIlIO0l;
                int i3 = mainActivity.Ill;
                if (z) {
                    progressBar.setVisibility(8);
                    button2.setEnabled(true);
                    button2.setText("Thử lại");
                    textView.setTextColor(i3);
                    textView.setText("Không thể cài đè do khác chữ ký với bản cũ. Hãy gỡ bản hiện tại rồi cài file mới (bản quyền sẽ tự động khôi phục khi mở lại app).");
                    textView2.setVisibility(0);
                    button = alertDialog.getButton(-2);
                    if (button == null) {
                        return;
                    }
                } else {
                    if (!(abstractC0000a instanceof O0O0IlI)) {
                        return;
                    }
                    progressBar.setVisibility(8);
                    button2.setEnabled(true);
                    button2.setText("Thử lại");
                    textView.setTextColor(i3);
                    textView.setText(((O0O0IlI) abstractC0000a).O0O0);
                    textView2.setVisibility(0);
                    button = alertDialog.getButton(-2);
                    if (button == null) {
                        return;
                    }
                }
                button.setText("Đóng");
                return;
        }
    }

    public /* synthetic */ L(C0029o0 c0029o0, MainActivity mainActivity, C0029o0 c0029o1, C0036s0 c0036s0, C0006d c0006d, AlertDialog alertDialog, Button button, TextView textView, C0023l0 c0023l0) {
        this.lI = c0029o0;
        this.ll = mainActivity;
        this.II = c0029o1;
        this.lIl = c0036s0;
        this.IIl = c0006d;
        this.f20O0 = alertDialog;
        this.IlI = button;
        this.OO = textView;
        this.llI = c0023l0;
    }
}
