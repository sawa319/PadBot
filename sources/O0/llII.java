package O0;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class llII implements AutoCloseable {
    public final ExecutorService Il = Executors.newSingleThreadExecutor(new IIll(0));
    public final ScheduledThreadPoolExecutor lI;

    public llII() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new IIll(1));
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
        scheduledThreadPoolExecutor.setContinueExistingPeriodicTasksAfterShutdownPolicy(false);
        this.lI = scheduledThreadPoolExecutor;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.lI.shutdownNow();
        this.Il.shutdown();
    }
}
