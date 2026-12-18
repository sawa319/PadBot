package O0;

import android.os.SystemClock;
import android.provider.Settings;
import com.goat.app.GoatForegroundService;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class OOlIll implements Runnable {
    public final /* synthetic */ int Il;
    public final /* synthetic */ GoatForegroundService lI;

    public /* synthetic */ OOlIll(GoatForegroundService goatForegroundService, int i) {
        this.Il = i;
        this.lI = goatForegroundService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H0 h0;
        switch (this.Il) {
            case 0:
                int i = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService = this.lI;
                AbstractC0000a.OO0(goatForegroundService, "this$0");
                goatForegroundService.OO0(false);
                return;
            case 1:
                GoatForegroundService goatForegroundService2 = this.lI;
                int i2 = GoatForegroundService.lI0O;
                AbstractC0000a.OO0(goatForegroundService2, "this$0");
                if (goatForegroundService2.OO0 || !goatForegroundService2.O0O || goatForegroundService2.lII || (h0 = goatForegroundService2.ll) == null || h0.IlI()) {
                    return;
                }
                goatForegroundService2.O0O = false;
                IIO0 iio0LI = lI0O.lI(goatForegroundService2);
                IlII ilIILIl = goatForegroundService2.lIl(null);
                int i3 = ilIILIl.IlI + 1;
                goatForegroundService2.llI = ilIILIl;
                lI0O.Il(goatForegroundService2, "[GOAT] :svc bị tắt giữa chừng — chạy tiếp từ trận " + i3 + "/" + ilIILIl.Il.lI);
                if (iio0LI.Ill.f49O0 && Settings.canDrawOverlays(goatForegroundService2)) {
                    goatForegroundService2.IlIl();
                }
                goatForegroundService2.IIll(ilIILIl, false, false, false);
                return;
            case 2:
                int i4 = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService3 = this.lI;
                AbstractC0000a.OO0(goatForegroundService3, "this$0");
                goatForegroundService3.OO0(true);
                return;
            case 3:
                int i5 = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService4 = this.lI;
                AbstractC0000a.OO0(goatForegroundService4, "this$0");
                goatForegroundService4.OO0(true);
                return;
            case 4:
                int i6 = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService5 = this.lI;
                AbstractC0000a.OO0(goatForegroundService5, "this$0");
                goatForegroundService5.OO0(false);
                return;
            case 5:
                int i7 = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService6 = this.lI;
                AbstractC0000a.OO0(goatForegroundService6, "this$0");
                goatForegroundService6.OO0(false);
                return;
            case 6:
                GoatForegroundService goatForegroundService7 = this.lI;
                int i8 = GoatForegroundService.lI0O;
                AbstractC0000a.OO0(goatForegroundService7, "this$0");
                if (!goatForegroundService7.OO0O) {
                    H0 h1 = goatForegroundService7.ll;
                    if (h1 == null) {
                        AbstractC0000a.llO0Il("runner");
                        throw null;
                    }
                    if (h1.IIl()) {
                        H0 h2 = goatForegroundService7.ll;
                        if (h2 == null) {
                            AbstractC0000a.llO0Il("runner");
                            throw null;
                        }
                        if (!h2.lIl()) {
                            goatForegroundService7.O00(false);
                            goatForegroundService7.Il.removeCallbacks(goatForegroundService7.IlO0);
                            goatForegroundService7.Il.postDelayed(goatForegroundService7.IlO0, AbstractC0000a.llII(goatForegroundService7.O0O0 - SystemClock.elapsedRealtime(), 60L));
                            return;
                        }
                    }
                }
                goatForegroundService7.OO();
                return;
            case 7:
                GoatForegroundService goatForegroundService8 = this.lI;
                int i9 = GoatForegroundService.lI0O;
                AbstractC0000a.OO0(goatForegroundService8, "this$0");
                goatForegroundService8.O0O0 = 0L;
                goatForegroundService8.O00(true);
                return;
            case 8:
                int i10 = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService9 = this.lI;
                AbstractC0000a.OO0(goatForegroundService9, "this$0");
                goatForegroundService9.OO0(true);
                return;
            case 9:
                int i11 = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService10 = this.lI;
                AbstractC0000a.OO0(goatForegroundService10, "this$0");
                goatForegroundService10.O0();
                goatForegroundService10.OO0(true);
                return;
            case 10:
                int i12 = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService11 = this.lI;
                AbstractC0000a.OO0(goatForegroundService11, "this$0");
                goatForegroundService11.OO0(true);
                return;
            case 11:
                GoatForegroundService goatForegroundService12 = this.lI;
                AbstractC0000a.OO0(goatForegroundService12, "this$0");
                IIO0 iio0LI2 = lI0O.lI(goatForegroundService12);
                int i13 = GoatForegroundService.lI0O;
                goatForegroundService12.Il(iio0LI2);
                return;
            default:
                GoatForegroundService goatForegroundService13 = this.lI;
                AbstractC0000a.OO0(goatForegroundService13, "this$0");
                int i14 = GoatForegroundService.lI0O;
                goatForegroundService13.OO0(true);
                return;
        }
    }
}
