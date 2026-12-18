package O0;

import android.os.SystemClock;
import java.io.BufferedWriter;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0 {
    public final BufferedWriter II;
    public volatile boolean IIO0;
    public final String IIl;
    public volatile boolean IIll;
    public volatile boolean IIllI;
    public final long Il;
    public final String IlI;
    public volatile String IlII;
    public final O00 IlIl;
    public volatile long IlIlI;
    public volatile String IlO0;
    public volatile String IlO0l;
    public final long Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final boolean f3O0;
    public final List O00;
    public volatile boolean O0Il;
    public volatile JSONObject O0O;
    public volatile boolean O0O0;
    public volatile String O0O0O;
    public volatile boolean O0OO;
    public final OO0OO0 OO;
    public final O00 OO0;
    public volatile boolean OO0O;
    public volatile String OO0OO;
    public volatile long OOlI;
    public final Process lI;
    public volatile Boolean lI0O;
    public volatile boolean lI0OI;
    public volatile JSONObject lII;
    public final D0 lIl;
    public volatile int lIlI;
    public volatile boolean lIlIl;
    public volatile String lIll;
    public final IIlO0I ll;
    public final long llI;
    public volatile Integer llII;
    public volatile String llIIl;
    public volatile String llO0;

    public C0(long j, Process process, BufferedWriter bufferedWriter, IIlO0I iIlO0I, OO0OO0 oo0oo0, String str, D0 d0, String str2, long j2, long j3, String str3, int i) {
        String str4 = (i & 512) != 0 ? oo0oo0.Il : str2;
        long jCurrentTimeMillis = (i & 1024) != 0 ? System.currentTimeMillis() : j2;
        long jUptimeMillis = (i & 2048) != 0 ? SystemClock.uptimeMillis() : j3;
        O00 o00 = new O00();
        ArrayList arrayList = new ArrayList();
        O00 o01 = new O00();
        String str5 = (i & 1048576) != 0 ? "" : str3;
        AbstractC0000a.OO0(iIlO0I, "onExit");
        AbstractC0000a.OO0(oo0oo0, "diagnostics");
        AbstractC0000a.OO0(str, "licenseKey");
        AbstractC0000a.OO0(str4, "runId");
        AbstractC0000a.OO0(str5, "stagedCorePath");
        this.Il = j;
        this.lI = process;
        this.II = bufferedWriter;
        this.ll = iIlO0I;
        this.f3O0 = false;
        this.OO = oo0oo0;
        this.IlI = str;
        this.lIl = d0;
        this.IIl = str4;
        this.llI = jCurrentTimeMillis;
        this.Ill = jUptimeMillis;
        this.lII = null;
        this.O0O = null;
        this.OO0 = o00;
        this.O00 = arrayList;
        this.IlIl = o01;
        this.lIlI = -1;
        this.IIll = false;
        this.llII = null;
        this.IlII = str5;
        this.lIll = "";
        this.O0O0 = false;
        this.OO0O = false;
        this.O0OO = false;
        this.IlO0 = null;
        this.lI0O = null;
        this.IIO0 = false;
        this.llO0 = null;
        this.O0Il = false;
        this.OOlI = 0L;
        this.IlIlI = 0L;
        this.lIlIl = false;
        this.IIllI = false;
        this.llIIl = "";
        this.O0O0O = "";
        this.OO0OO = "";
        this.IlO0l = "Đang chạy...";
        this.lI0OI = false;
    }

    public final List II() {
        return this.O00;
    }

    public final void IIl() {
        this.IIll = true;
    }

    public final OO0OO0 Il() {
        return this.OO;
    }

    public final boolean IlI() {
        return this.OO0O;
    }

    public final void Ill(String str) {
        AbstractC0000a.OO0(str, "<set-?>");
        this.O0O0O = str;
    }

    public final boolean O0() {
        return this.O0Il;
    }

    public final void O0O(String str) {
        AbstractC0000a.OO0(str, "<set-?>");
        this.IlII = str;
    }

    public final long OO() {
        return this.llI;
    }

    public final String lI() {
        return this.OO0OO;
    }

    public final void lII(Integer num) {
        this.llII = num;
    }

    public final boolean lIl() {
        return this.f3O0;
    }

    public final int ll() {
        return this.lIlI;
    }

    public final void llI(JSONObject jSONObject) {
        this.O0O = jSONObject;
    }
}
