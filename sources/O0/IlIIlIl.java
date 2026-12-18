package O0;

import android.os.SystemClock;
import com.goat.app.GoatForegroundService;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IlIIlIl extends AbstractC0004c implements lI0OIl, IIlO0I {
    public final /* synthetic */ int Il;
    public final /* synthetic */ GoatForegroundService lI;

    public /* synthetic */ IlIIlIl(GoatForegroundService goatForegroundService, int i) {
        this.Il = i;
        this.lI = goatForegroundService;
    }

    @Override // O0.lI0OIl
    public Object Il() {
        GoatForegroundService goatForegroundService = this.lI;
        goatForegroundService.Il.post(new OOlIll(goatForegroundService, 12));
        return lI0O.II;
    }

    @Override // O0.IIlO0I
    public Object lI(Object obj) {
        switch (this.Il) {
            case 1:
                int iIntValue = ((Number) obj).intValue();
                GoatForegroundService goatForegroundService = this.lI;
                if (!goatForegroundService.OO0O) {
                    H0 h0 = goatForegroundService.ll;
                    if (h0 == null) {
                        AbstractC0000a.llO0Il("runner");
                        throw null;
                    }
                    if (h0.IIl()) {
                        H0 h1 = goatForegroundService.ll;
                        if (h1 == null) {
                            AbstractC0000a.llO0Il("runner");
                            throw null;
                        }
                        if (!h1.lIl()) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime() + ((long) AbstractC0000a.lIll(iIntValue, 120, 400));
                            if (jElapsedRealtime > goatForegroundService.O0O0) {
                                goatForegroundService.O0O0 = jElapsedRealtime;
                            }
                            goatForegroundService.Il.post(new OOlIll(goatForegroundService, 6));
                        }
                    }
                }
                return lI0O.II;
            case 2:
                String str = (String) obj;
                AbstractC0000a.OO0(str, "reason");
                GoatForegroundService goatForegroundService2 = this.lI;
                goatForegroundService2.Il.post(new IlO0IlI(goatForegroundService2, str, 1));
                return lI0O.II;
            default:
                IIO0 iio0 = (IIO0) obj;
                AbstractC0000a.OO0(iio0, "ui");
                GoatForegroundService goatForegroundService3 = this.lI;
                goatForegroundService3.Il.post(new IlO0IlI(goatForegroundService3, iio0, 2));
                return lI0O.II;
        }
    }
}
