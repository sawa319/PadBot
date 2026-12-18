package O0;

import android.app.AlertDialog;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.goat.app.MainActivity;

/* JADX INFO: renamed from: O0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class RunnableC0047y implements Runnable {
    public final /* synthetic */ MainActivity II;
    public final /* synthetic */ Object IIl;
    public final /* synthetic */ int Il = 1;
    public final /* synthetic */ Object IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ Button f57O0;
    public final /* synthetic */ TextView OO;
    public final /* synthetic */ C0029o0 lI;
    public final /* synthetic */ Object lIl;
    public final /* synthetic */ AlertDialog ll;

    public /* synthetic */ RunnableC0047y(C0029o0 c0029o0, MainActivity mainActivity, AlertDialog alertDialog, Button button, ProgressBar progressBar, TextView textView, AbstractC0000a abstractC0000a, TextView textView2) {
        this.lI = c0029o0;
        this.II = mainActivity;
        this.ll = alertDialog;
        this.f57O0 = button;
        this.IlI = progressBar;
        this.OO = textView;
        this.lIl = abstractC0000a;
        this.IIl = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.IIl;
        Object obj2 = this.lIl;
        Object obj3 = this.IlI;
        switch (this.Il) {
            case 0:
                int i = MainActivity.IlIlIlI;
                C0036s0 c0036s0 = (C0036s0) obj3;
                AbstractC0000a.OO0(c0036s0, "$createdOrder");
                C0029o0 c0029o0 = this.lI;
                AbstractC0000a.OO0(c0029o0, "$dialogDismissed");
                C0029o0 c0029o1 = (C0029o0) obj;
                AbstractC0000a.OO0(c0029o1, "$checkingPayment");
                Button button = this.f57O0;
                AbstractC0000a.OO0(button, "$btnAction");
                MainActivity mainActivity = this.II;
                AbstractC0000a.OO0(mainActivity, "this$0");
                C0036s0 c0036s1 = (C0036s0) obj2;
                AbstractC0000a.OO0(c0036s1, "$pollRunnable");
                TextView textView = this.OO;
                AbstractC0000a.OO0(textView, "$tvStatus");
                MainActivity.llO0(c0036s0, c0029o0, c0029o1, button, mainActivity, c0036s1, this.ll, textView, false);
                break;
            default:
                int i2 = MainActivity.IlIlIlI;
                C0029o0 c0029o2 = this.lI;
                AbstractC0000a.OO0(c0029o2, "$inProgress");
                MainActivity mainActivity2 = this.II;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                Button button2 = this.f57O0;
                AbstractC0000a.OO0(button2, "$btnUpdate");
                ProgressBar progressBar = (ProgressBar) obj3;
                AbstractC0000a.OO0(progressBar, "$progressBar");
                TextView textView2 = this.OO;
                AbstractC0000a.OO0(textView2, "$tvProgress");
                AbstractC0000a abstractC0000a = (AbstractC0000a) obj2;
                AbstractC0000a.OO0(abstractC0000a, "$dlRes");
                TextView textView3 = (TextView) obj;
                AbstractC0000a.OO0(textView3, "$btnBrowser");
                c0029o2.Il = false;
                if (!mainActivity2.isFinishing() && !mainActivity2.isDestroyed()) {
                    AlertDialog alertDialog = this.ll;
                    if (alertDialog.isShowing()) {
                        button2.setEnabled(true);
                        button2.setText("Thử lại");
                        progressBar.setVisibility(8);
                        textView2.setText(((O0IlIl) abstractC0000a).O0O0);
                        textView2.setTextColor(mainActivity2.Ill);
                        textView3.setVisibility(0);
                        Button button3 = alertDialog.getButton(-2);
                        if (button3 != null) {
                            button3.setText("Đóng");
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC0047y(C0036s0 c0036s0, C0029o0 c0029o0, C0029o0 c0029o1, Button button, MainActivity mainActivity, C0036s0 c0036s1, AlertDialog alertDialog, TextView textView) {
        this.IlI = c0036s0;
        this.lI = c0029o0;
        this.IIl = c0029o1;
        this.f57O0 = button;
        this.II = mainActivity;
        this.lIl = c0036s1;
        this.ll = alertDialog;
        this.OO = textView;
    }
}
