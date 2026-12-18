package O0;

import android.app.AlertDialog;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.goat.app.MainActivity;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class X extends AbstractC0004c implements llO0lI {
    public final /* synthetic */ ProgressBar II;
    public final /* synthetic */ MainActivity Il;
    public final /* synthetic */ AlertDialog lI;
    public final /* synthetic */ TextView ll;

    public X(MainActivity mainActivity, AlertDialog alertDialog, ProgressBar progressBar, TextView textView) {
        this.Il = mainActivity;
        this.lI = alertDialog;
        this.II = progressBar;
        this.ll = textView;
    }

    @Override // O0.llO0lI
    public final Object II(Object obj, Object obj2) {
        final long jLongValue = ((Number) obj).longValue();
        final long jLongValue2 = ((Number) obj2).longValue();
        final MainActivity mainActivity = this.Il;
        Handler handler = mainActivity.IlII;
        final ProgressBar progressBar = this.II;
        final TextView textView = this.ll;
        final AlertDialog alertDialog = this.lI;
        handler.post(new Runnable() { // from class: O0.W
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                MainActivity mainActivity2 = mainActivity;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                ProgressBar progressBar2 = progressBar;
                AbstractC0000a.OO0(progressBar2, "$progressBar");
                TextView textView2 = textView;
                AbstractC0000a.OO0(textView2, "$tvProgress");
                if (mainActivity2.isFinishing() || mainActivity2.isDestroyed() || !alertDialog.isShowing()) {
                    return;
                }
                long j = jLongValue2;
                long j2 = jLongValue;
                if (j <= 0) {
                    progressBar2.setIndeterminate(true);
                    if (j2 <= 0) {
                        str = "";
                    } else {
                        double d = j2;
                        double d2 = d / 1048576.0d;
                        str = d2 >= 1.0d ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)) : String.format(Locale.US, "%.0f KB", Arrays.copyOf(new Object[]{Double.valueOf(d / 1024.0d)}, 1));
                    }
                    textView2.setText("Đang tải... ".concat(str));
                    return;
                }
                int iLIll = AbstractC0000a.lIll((int) ((100 * j2) / j), 0, 100);
                progressBar2.setIndeterminate(false);
                progressBar2.setProgress(iLIll);
                textView2.setText("Đang tải... " + iLIll + "% (" + AbstractC0000a.OOlI(j2) + " / " + AbstractC0000a.OOlI(j) + ")");
            }
        });
        return lI0O.II;
    }
}
