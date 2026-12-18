package O0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Handler;
import android.os.Process;
import com.goat.app.GoatForegroundService;
import com.goat.app.MainActivity;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class llO0IlI extends BroadcastReceiver {
    public final /* synthetic */ int Il;
    public final /* synthetic */ ContextWrapper lI;

    public /* synthetic */ llO0IlI(ContextWrapper contextWrapper, int i) {
        this.Il = i;
        this.lI = contextWrapper;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ContextWrapper contextWrapper = this.lI;
        switch (this.Il) {
            case 0:
                if (AbstractC0000a.lI(intent != null ? intent.getAction() : null, "com.goat.app.ACTION_STATE_UPDATED") && intent.getIntExtra("sender_pid", -1) != Process.myPid()) {
                    GoatForegroundService goatForegroundService = (GoatForegroundService) contextWrapper;
                    goatForegroundService.Il.post(new OOlIll(goatForegroundService, 11));
                    break;
                }
                break;
            default:
                MainActivity mainActivity = (MainActivity) contextWrapper;
                if (AbstractC0000a.lI(intent != null ? intent.getAction() : null, "com.goat.app.ACTION_LICENSE_EXPIRED")) {
                    String stringExtra = intent.getStringExtra("license_reason");
                    int i = MainActivity.IlIlIlI;
                    mainActivity.OO(stringExtra, true);
                } else if (!AbstractC0000a.lI(intent != null ? intent.getAction() : null, "com.goat.app.ACTION_SESSION_NOTICE")) {
                    IIO0 iio0LI = lI0O.lI(mainActivity);
                    mainActivity.OO0O = iio0LI;
                    if (iio0LI.Il && mainActivity.IlIlI && mainActivity.llI()) {
                        mainActivity.lIlIl++;
                        mainActivity.IlIlI = false;
                    }
                    if (mainActivity.llO0I) {
                        IIO0 iio0 = mainActivity.OO0O;
                        boolean z = iio0.Il;
                        RunnableC0037t runnableC0037t = mainActivity.O0IlI;
                        Handler handler = mainActivity.IlII;
                        if (z) {
                            mainActivity.llO0I = false;
                            handler.removeCallbacks(runnableC0037t);
                            if (!mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                                mainActivity.finish();
                                break;
                            }
                        } else if (!iio0.II) {
                            mainActivity.llO0I = false;
                            handler.removeCallbacks(runnableC0037t);
                        }
                    }
                    mainActivity.IlII();
                } else {
                    String stringExtra2 = intent.getStringExtra("license_reason");
                    int i2 = MainActivity.IlIlIlI;
                    mainActivity.lIl(stringExtra2);
                }
                break;
        }
    }
}
