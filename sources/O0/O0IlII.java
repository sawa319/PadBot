package O0;

import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract /* synthetic */ class O0IlII {
    public static /* synthetic */ void II() {
    }

    public static /* synthetic */ Notification.Builder Il(Context context) {
        return new Notification.Builder(context, "goat_svc_channel");
    }

    public static /* synthetic */ NotificationChannel lI() {
        return new NotificationChannel("goat_svc_channel", "GOAT Background", 2);
    }
}
