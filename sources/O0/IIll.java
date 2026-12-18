package O0;

import com.goat.app.GoatForegroundService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class IIll implements ThreadFactory {
    public final /* synthetic */ int Il;

    public /* synthetic */ IIll(int i) {
        this.Il = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.Il) {
            case 0:
                Thread thread = new Thread(runnable, "goat-core-lifecycle");
                thread.setDaemon(true);
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, "goat-core-cmd");
                thread2.setDaemon(true);
                return thread2;
            case 2:
                int i = GoatForegroundService.lI0O;
                Thread thread3 = new Thread(runnable, "goat-bringup");
                thread3.setDaemon(true);
                return thread3;
            case 3:
                Thread thread4 = new Thread(runnable, "goat-daily-stats");
                thread4.setDaemon(true);
                return thread4;
            default:
                Thread thread5 = new Thread(runnable, "goat-incident-retry");
                thread5.setDaemon(true);
                return thread5;
        }
    }
}
