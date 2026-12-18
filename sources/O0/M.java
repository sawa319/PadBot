package O0;

import android.app.AlertDialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.goat.app.MainActivity;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class M implements Runnable {
    public final /* synthetic */ C0029o0 II;
    public final /* synthetic */ int Il = 1;
    public final /* synthetic */ Object IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ Object f21O0;
    public final /* synthetic */ Object OO;
    public final /* synthetic */ MainActivity lI;
    public final /* synthetic */ TextView ll;

    public /* synthetic */ M(C0021k0 c0021k0, MainActivity mainActivity, C0029o0 c0029o0, ImageView imageView, String str, TextView textView) {
        this.f21O0 = c0021k0;
        this.lI = mainActivity;
        this.II = c0029o0;
        this.OO = imageView;
        this.IlI = str;
        this.ll = textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ?? r2 = 0;
        HttpURLConnection httpURLConnection = null;
        TextView textView = this.ll;
        C0029o0 c0029o0 = this.II;
        MainActivity mainActivity = this.lI;
        Object obj = this.f21O0;
        Object obj2 = this.IlI;
        Object obj3 = this.OO;
        switch (this.Il) {
            case 0:
                int i = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(c0029o0, "$checkingPayment");
                AbstractC0000a.OO0(mainActivity, "this$0");
                C0029o0 c0029o1 = (C0029o0) obj;
                AbstractC0000a.OO0(c0029o1, "$dialogDismissed");
                C0036s0 c0036s0 = (C0036s0) obj3;
                AbstractC0000a.OO0(c0036s0, "$pollRunnable");
                Button button = (Button) obj2;
                AbstractC0000a.OO0(button, "$btnAction");
                AbstractC0000a.OO0(textView, "$tvStatus");
                c0029o0.Il = false;
                if (mainActivity.isFinishing() || mainActivity.isDestroyed() || c0029o1.Il) {
                    return;
                }
                Handler handler = mainActivity.IlII;
                Object obj4 = c0036s0.lI;
                if (obj4 == null) {
                    AbstractC0000a.llO0Il("pollRunnable");
                    throw null;
                }
                handler.removeCallbacks((Runnable) obj4);
                button.setEnabled(false);
                button.setText("Đã quá hạn");
                textView.setText("Đơn hàng quá hạn thanh toán (10 phút) — Thanh toán thất bại. Vui lòng tạo đơn mới.");
                textView.setTextColor(mainActivity.Ill);
                textView.setVisibility(0);
                return;
            case 1:
                int i2 = MainActivity.IlIlIlI;
                C0021k0 c0021k0 = (C0021k0) obj;
                AbstractC0000a.OO0(c0021k0, "$res");
                MainActivity mainActivity2 = this.lI;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                Handler handler2 = mainActivity2.IlII;
                C0029o0 c0029o2 = this.II;
                AbstractC0000a.OO0(c0029o2, "$dialogDismissed");
                ImageView imageView = (ImageView) obj3;
                AbstractC0000a.OO0(imageView, "$ivQr");
                String str = (String) obj2;
                AbstractC0000a.OO0(str, "$bankDetails");
                TextView textView2 = this.ll;
                AbstractC0000a.OO0(textView2, "$tvStatus");
                try {
                    try {
                        URLConnection uRLConnectionOpenConnection = new URL(c0021k0.IIl).openConnection();
                        AbstractC0000a.lII(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
                        httpURLConnection2.setConnectTimeout(8000);
                        httpURLConnection2.setReadTimeout(10000);
                        try {
                            InputStream inputStream = httpURLConnection2.getInputStream();
                            try {
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                                AbstractC0000a.IIll(inputStream, null);
                                M m = new M(mainActivity2, c0029o2, bitmapDecodeStream, imageView, str, textView2);
                                handler2.post(m);
                                httpURLConnection2.disconnect();
                                r2 = m;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC0000a.IIll(inputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Exception unused) {
                            httpURLConnection = httpURLConnection2;
                            handler2.post(new C(mainActivity2, c0029o2, textView2, str, 2));
                            r2 = httpURLConnection;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                                r2 = httpURLConnection;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r2 = httpURLConnection2;
                            if (r2 != 0) {
                                r2.disconnect();
                            }
                            throw th;
                        }
                    } catch (Exception unused2) {
                    }
                    return;
                } catch (Throwable th4) {
                    th = th4;
                }
                break;
            case 2:
                int i3 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                AbstractC0000a.OO0(c0029o0, "$installing");
                ProgressBar progressBar = (ProgressBar) obj3;
                AbstractC0000a.OO0(progressBar, "$progressBar");
                Button button2 = (Button) obj2;
                AbstractC0000a.OO0(button2, "$btnUpdate");
                AbstractC0000a.OO0(textView, "$tvProgress");
                if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                    return;
                }
                AlertDialog alertDialog = (AlertDialog) obj;
                if (alertDialog.isShowing()) {
                    c0029o0.Il = true;
                    alertDialog.setCancelable(false);
                    Button button3 = alertDialog.getButton(-2);
                    if (button3 != null) {
                        button3.setEnabled(false);
                    }
                    progressBar.setIndeterminate(true);
                    button2.setText("Đang cài đặt...");
                    textView.setTextColor(mainActivity.IlI);
                    textView.setText("Đã tải xong. Đang tự động cài đặt...");
                    return;
                }
                return;
            default:
                int i4 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                AbstractC0000a.OO0(c0029o0, "$dialogDismissed");
                ImageView imageView2 = (ImageView) obj3;
                AbstractC0000a.OO0(imageView2, "$ivQr");
                String str2 = (String) obj2;
                AbstractC0000a.OO0(str2, "$bankDetails");
                AbstractC0000a.OO0(textView, "$tvStatus");
                if (mainActivity.isFinishing() || mainActivity.isDestroyed() || c0029o0.Il) {
                    return;
                }
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    imageView2.setImageBitmap(bitmap);
                    imageView2.setVisibility(0);
                    return;
                } else {
                    if (true ^ f1.lIlIO0(str2)) {
                        textView.setText("Không tải được ảnh QR.\n" + str2 + "\nHệ thống tự kích hoạt sau khi chuyển khoản...");
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ M(C0029o0 c0029o0, MainActivity mainActivity, C0029o0 c0029o1, C0036s0 c0036s0, Button button, TextView textView) {
        this.II = c0029o0;
        this.lI = mainActivity;
        this.f21O0 = c0029o1;
        this.OO = c0036s0;
        this.IlI = button;
        this.ll = textView;
    }

    public /* synthetic */ M(MainActivity mainActivity, C0029o0 c0029o0, Bitmap bitmap, ImageView imageView, String str, TextView textView) {
        this.lI = mainActivity;
        this.II = c0029o0;
        this.f21O0 = bitmap;
        this.OO = imageView;
        this.IlI = str;
        this.ll = textView;
    }

    public /* synthetic */ M(MainActivity mainActivity, AlertDialog alertDialog, C0029o0 c0029o0, ProgressBar progressBar, Button button, TextView textView) {
        this.lI = mainActivity;
        this.f21O0 = alertDialog;
        this.II = c0029o0;
        this.OO = progressBar;
        this.IlI = button;
        this.ll = textView;
    }
}
