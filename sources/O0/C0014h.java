package O0;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.TextView;
import com.goat.app.MainActivity;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: O0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0014h extends AbstractC0004c implements lI0OIl, IIlO0I {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ Object lI;
    public final /* synthetic */ Object ll;

    public /* synthetic */ C0014h(Object obj, Object obj2, Object obj3, int i) {
        this.Il = i;
        this.lI = obj;
        this.II = obj2;
        this.ll = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x017a  */
    @Override // O0.lI0OIl
    public Object Il() {
        ScheduledExecutorService scheduledExecutorService;
        RunnableC0012g runnableC0012g;
        FileLock fileLockTryLock;
        Throwable th;
        int i = 0;
        try {
            switch (this.Il) {
                case 0:
                    try {
                        ((File) this.lI).mkdirs();
                        RandomAccessFile randomAccessFile = new RandomAccessFile(new File((File) this.lI, "delivery.lock"), "rw");
                        IIlO0l iIlO0l = (IIlO0l) this.II;
                        String str = null;
                        try {
                            try {
                                fileLockTryLock = randomAccessFile.getChannel().tryLock();
                                break;
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AbstractC0000a.IIll(randomAccessFile, th2);
                                    throw th3;
                                }
                            }
                        } catch (OverlappingFileLockException unused) {
                            fileLockTryLock = null;
                        }
                        if (fileLockTryLock != null) {
                            try {
                                int i2 = 8;
                                for (File file : O0Il.llIIlI(new C0009e0(iIlO0l.II()), 8)) {
                                    C0025m0 c0025m0IlIl = C0016i.IlIl(C0016i.Il, "/api/licenses/client_event", new JSONObject(O0O0OO.lIlIO0(file, llO0.Il)), str, i2);
                                    int iIntValue = ((Number) c0025m0IlIl.Il).intValue();
                                    JSONObject jSONObject = (JSONObject) c0025m0IlIl.lI;
                                    boolean z = 200 <= iIntValue && iIntValue < 300 && jSONObject.optBoolean("saved", false);
                                    C0036s0 c0036s0 = OO0OO0.IlI;
                                    OO0OO0 oo0oo0 = OO0OO0.lIl;
                                    if (oo0oo0 != null) {
                                        JSONObject jSONObjectPut = new JSONObject().put("event_id", O0O0OO.OO0OlI(file)).put("http_status", iIntValue).put("saved", z).put("server_error", jSONObject.optString("error"));
                                        AbstractC0000a.O0O(jSONObjectPut, "put(...)");
                                        oo0oo0.II("incident_upload_result", jSONObjectPut, false);
                                    }
                                    if (z) {
                                        iIlO0l.lI(O0O0OO.OO0OlI(file)).delete();
                                    } else if (iIntValue == 429 || iIntValue >= 500) {
                                        fileLockTryLock.release();
                                        th = null;
                                    }
                                    str = null;
                                    i2 = 8;
                                    break;
                                }
                                fileLockTryLock.release();
                                th = null;
                            } catch (Throwable th4) {
                                fileLockTryLock.release();
                                throw th4;
                            }
                        } else {
                            th = null;
                        }
                        AbstractC0000a.IIll(randomAccessFile, th);
                        C0016i.O0O.set(false);
                        if (!((IIlO0l) this.II).II().isEmpty()) {
                            scheduledExecutorService = C0016i.OO0;
                            runnableC0012g = new RunnableC0012g(i, (Context) this.ll);
                            scheduledExecutorService.schedule(runnableC0012g, 60L, TimeUnit.SECONDS);
                        }
                    } catch (Exception e) {
                        C0036s0 c0036s1 = OO0OO0.IlI;
                        OO0OO0 oo0oo1 = OO0OO0.lIl;
                        if (oo0oo1 != null) {
                            oo0oo1.lI("incident_upload_failed", e);
                        }
                        C0016i.O0O.set(false);
                        if (!((IIlO0l) this.II).II().isEmpty()) {
                            scheduledExecutorService = C0016i.OO0;
                            runnableC0012g = new RunnableC0012g(i, (Context) this.ll);
                        }
                    }
                    return lI0O.II;
                default:
                    CountDownLatch countDownLatch = (CountDownLatch) this.ll;
                    try {
                        ((AtomicReference) this.lI).set(((lI0OIl) this.II).Il());
                        break;
                    } catch (Throwable unused2) {
                    }
                    C0050z0.lII.set(false);
                    countDownLatch.countDown();
                    return lI0O.II;
            }
        } catch (Throwable th5) {
            C0016i.O0O.set(false);
            if (!((IIlO0l) this.II).II().isEmpty()) {
                C0016i.OO0.schedule(new RunnableC0012g(i, (Context) this.ll), 60L, TimeUnit.SECONDS);
            }
            throw th5;
        }
        C0016i.O0O.set(false);
        if (!((IIlO0l) this.II).II().isEmpty()) {
            C0016i.OO0.schedule(new RunnableC0012g(i, (Context) this.ll), 60L, TimeUnit.SECONDS);
        }
        throw th5;
    }

    @Override // O0.IIlO0I
    public Object lI(Object obj) {
        switch (this.Il) {
            case 1:
                String str = (String) obj;
                AbstractC0000a.OO0(str, "status");
                MainActivity mainActivity = (MainActivity) this.lI;
                mainActivity.IlII.post(new C(mainActivity, (AlertDialog) this.II, (TextView) this.ll, str, 3));
                return lI0O.II;
            case 2:
            default:
                IIO0 iio0 = (IIO0) obj;
                AbstractC0000a.OO0(iio0, "cur");
                C0 c0 = (C0) ((C0036s0) this.II).lI;
                ((H0) this.lI).getClass();
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, (String) ((C0036s0) this.ll).lI, null, null, null, null, H0.lIll(c0, iio0.O0O, 40), 3960);
            case 3:
                IIO0 iio1 = (IIO0) obj;
                AbstractC0000a.OO0(iio1, "cur");
                String str2 = (String) this.lI;
                AbstractC0000a.O0O(str2, "$msg");
                ArrayList arrayListIlIlII = O0Il.IlIlII(iio1.O0O, "[LỖI] ".concat(str2));
                ((H0) this.II).getClass();
                return IIO0.Il(iio1, false, false, false, 0, 0, 0, 0, str2, null, null, null, null, H0.lIll((C0) this.ll, arrayListIlIlII, 40), 3967);
        }
    }
}
