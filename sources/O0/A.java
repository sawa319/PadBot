package O0;

import com.goat.app.MainActivity;
import com.goat.app.RootStatus;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class A implements Runnable {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ Object lI;
    public final /* synthetic */ Object ll;

    public /* synthetic */ A(Object obj, Object obj2, Serializable serializable, int i) {
        this.Il = i;
        this.II = obj;
        this.ll = obj2;
        this.lI = serializable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.Il) {
            case 0:
                int i = MainActivity.IlIlIlI;
                MainActivity mainActivity = (MainActivity) this.II;
                AbstractC0000a.OO0(mainActivity, "this$0");
                RootStatus rootStatus = (RootStatus) this.ll;
                AbstractC0000a.OO0(rootStatus, "$status");
                String str = (String) this.lI;
                AbstractC0000a.OO0(str, "$detail");
                if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                    return;
                }
                if (mainActivity.IlIlI) {
                    mainActivity.lIlIl++;
                    mainActivity.IlIlI = false;
                }
                mainActivity.OO0O = lI0O.lI(mainActivity);
                mainActivity.IlII();
                mainActivity.IIllI(new J0(rootStatus, str));
                return;
            case 1:
                H0 h0 = (H0) this.II;
                C0036s0 c0036s0 = (C0036s0) this.ll;
                String str2 = (String) this.lI;
                AbstractC0000a.OO0(h0, "this$0");
                AbstractC0000a.OO0(c0036s0, "$session");
                AbstractC0000a.OO0(str2, "$cmdLine");
                C0 c0 = h0.lIl;
                Object obj = c0036s0.lI;
                if (c0 == obj && !((C0) obj).OO0O && ((C0) c0036s0.lI).IIll) {
                    try {
                        synchronized (((C0) c0036s0.lI).II) {
                            ((C0) c0036s0.lI).II.write(str2);
                            ((C0) c0036s0.lI).II.flush();
                        }
                        return;
                    } catch (Exception e) {
                        ((C0) c0036s0.lI).OO.lI("pause_control_write_failed", e);
                        return;
                    }
                }
                return;
            case 2:
                H0 h1 = (H0) this.II;
                C0 c1 = (C0) this.ll;
                String str3 = (String) this.lI;
                AbstractC0000a.OO0(h1, "this$0");
                AbstractC0000a.OO0(c1, "$session");
                AbstractC0000a.OO0(str3, "$line");
                if (h1.lIl == c1 && !c1.OO0O && c1.IIll) {
                    try {
                        synchronized (c1.II) {
                            c1.II.write(str3);
                            c1.II.flush();
                        }
                        return;
                    } catch (Exception e2) {
                        c1.OO.lI("control_write_failed", e2);
                        return;
                    }
                }
                return;
            default:
                H0 h2 = (H0) this.II;
                C0 c2 = (C0) this.ll;
                List list = (List) this.lI;
                AbstractC0000a.OO0(h2, "this$0");
                AbstractC0000a.OO0(c2, "$session");
                AbstractC0000a.OO0(list, "$lines");
                if (h2.lIl == c2 && !c2.OO0O && c2.IIll) {
                    try {
                        synchronized (c2.II) {
                            try {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    c2.II.write((String) it.next());
                                }
                                c2.II.flush();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return;
                    } catch (Exception e3) {
                        c2.OO.lI("control_flush_failed", e3);
                        return;
                    }
                }
                return;
        }
    }
}
