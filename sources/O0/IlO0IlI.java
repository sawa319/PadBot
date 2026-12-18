package O0;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.widget.Toast;
import com.goat.app.GoatForegroundService;
import com.goat.app.MainActivity;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class IlO0IlI implements Runnable {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ Object lI;

    public /* synthetic */ IlO0IlI(Object obj, Object obj2, int i) {
        this.Il = i;
        this.lI = obj;
        this.II = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.Il) {
            case 0:
                int i = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService = (GoatForegroundService) this.lI;
                AbstractC0000a.OO0(goatForegroundService, "this$0");
                IlII ilII = (IlII) this.II;
                AbstractC0000a.OO0(ilII, "$resumeParams");
                goatForegroundService.llII = null;
                if (goatForegroundService.OO0 || goatForegroundService.lII) {
                    return;
                }
                H0 h0 = goatForegroundService.ll;
                if (h0 == null) {
                    AbstractC0000a.llO0Il("runner");
                    throw null;
                }
                if (h0.IlI()) {
                    return;
                }
                C0016i c0016i = C0016i.Il;
                if (f1.lIlIO0(C0016i.lII(goatForegroundService))) {
                    return;
                }
                goatForegroundService.IIll(ilII, true, true, false);
                return;
            case 1:
                GoatForegroundService goatForegroundService2 = (GoatForegroundService) this.lI;
                String str = (String) this.II;
                AbstractC0000a.OO0(goatForegroundService2, "this$0");
                AbstractC0000a.OO0(str, "$reason");
                if (goatForegroundService2.OO0) {
                    return;
                }
                goatForegroundService2.O0O = false;
                goatForegroundService2.II(true);
                goatForegroundService2.IIl(str);
                return;
            case 2:
                GoatForegroundService goatForegroundService3 = (GoatForegroundService) this.lI;
                AbstractC0000a.OO0(goatForegroundService3, "this$0");
                IIO0 iio0 = (IIO0) this.II;
                AbstractC0000a.OO0(iio0, "$ui");
                int i2 = GoatForegroundService.lI0O;
                goatForegroundService3.Il(iio0);
                return;
            case 3:
                int i3 = MainActivity.IlIlIlI;
                Uri uri = (Uri) this.lI;
                AbstractC0000a.OO0(uri, "$uri");
                MainActivity mainActivity = (MainActivity) this.II;
                AbstractC0000a.OO0(mainActivity, "this$0");
                try {
                    Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("application/zip").putExtra("android.intent.extra.STREAM", uri).addFlags(1);
                    AbstractC0000a.O0O(intentAddFlags, "addFlags(...)");
                    intentAddFlags.setClipData(ClipData.newUri(mainActivity.getContentResolver(), "Báo cáo lỗi GOAT", uri));
                    mainActivity.startActivity(Intent.createChooser(intentAddFlags, "Xuất báo cáo lỗi"));
                    return;
                } catch (Exception e) {
                    Toast.makeText(mainActivity, "Không mở được chia sẻ báo cáo: " + e.getMessage(), 1).show();
                    return;
                }
            case 4:
                int i4 = MainActivity.IlIlIlI;
                MainActivity mainActivity2 = (MainActivity) this.lI;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                Exception exc = (Exception) this.II;
                AbstractC0000a.OO0(exc, "$e");
                Toast.makeText(mainActivity2, "Không xuất được báo cáo: " + exc.getMessage(), 1).show();
                return;
            case 5:
                int i5 = MainActivity.IlIlIlI;
                MainActivity mainActivity3 = (MainActivity) this.lI;
                AbstractC0000a.OO0(mainActivity3, "this$0");
                lII lii = (lII) this.II;
                AbstractC0000a.OO0(lii, "$info");
                mainActivity3.IlO0 = false;
                if (mainActivity3.isFinishing() || mainActivity3.isDestroyed()) {
                    return;
                }
                String str2 = lii.lII;
                if (str2.length() > 0) {
                    mainActivity3.lIll();
                    Toast.makeText(mainActivity3, str2, 0).show();
                    return;
                }
                mainActivity3.O0OO = lii;
                mainActivity3.lIll();
                if (lii.lI) {
                    if (mainActivity3.lI0O) {
                        return;
                    }
                    mainActivity3.llIIl(lii);
                    return;
                }
                String string = X0.llO0IlI("3.0.12").toString();
                if (string.length() <= 0) {
                    string = "v86";
                } else if (!f1.O0IlO0(string, "v", true)) {
                    string = "v".concat(string);
                }
                Toast.makeText(mainActivity3, "Bạn đang dùng phiên bản mới nhất (" + string + ")", 0).show();
                return;
            case 6:
                H0 h1 = (H0) this.lI;
                AbstractC0000a.OO0(h1, "this$0");
                C0034r0 c0034r0 = (C0034r0) this.II;
                AbstractC0000a.OO0(c0034r0, "$stopGen");
                if (h1.IlI.get() == c0034r0.Il) {
                    try {
                        C0050z0 c0050z0 = C0050z0.Il;
                        List list = H0.llII;
                        Process processIlIl = C0050z0.Il.IlIl(AbstractC0000a.IlI(-1, "", true).concat("if [ -n \"$target_pids\" ]; then kill -TERM $target_pids 2>/dev/null || true; sleep 0.25; kill -KILL $target_pids 2>/dev/null || true; fi"), (4 & 2) != 0, true);
                        AbstractC0000a.lIllIl(processIlIl, 2000L, TimeUnit.MILLISECONDS);
                        AbstractC0000a.lI0O(processIlIl);
                        break;
                    } catch (Exception unused) {
                    }
                }
                h1.OO0O(true);
                return;
            default:
                C0036s0 c0036s0 = (C0036s0) this.lI;
                H0 h2 = (H0) this.II;
                AbstractC0000a.OO0(c0036s0, "$session");
                AbstractC0000a.OO0(h2, "this$0");
                C0 c0 = (C0) c0036s0.lI;
                if (h2.lIl != c0 || c0.OO0O || c0.lIlI <= 0) {
                    return;
                }
                Set set = AbstractC0017i0.Il;
                c0.lII = AbstractC0017i0.O0(h2.Il, c0.lIlI, c0.O0O);
                OO0OO0 oo0oo0 = c0.OO;
                JSONObject jSONObject = c0.lII;
                AbstractC0000a.Ill(jSONObject);
                C0036s0 c0036s1 = OO0OO0.IlI;
                oo0oo0.II("resource_sample", jSONObject, false);
                if (c0.f3O0) {
                    return;
                }
                C0050z0 c0050z1 = C0050z0.Il;
                C0050z0.Ill(c0.lIlI, Process.myPid());
                return;
        }
    }
}
