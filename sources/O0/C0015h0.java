package O0;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: O0.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0015h0 extends AbstractC0004c implements lI0OIl {
    public final /* synthetic */ C0036s0 II;
    public final /* synthetic */ Process Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ C0036s0 f41O0;
    public final /* synthetic */ C0036s0 OO;
    public final /* synthetic */ List lI;
    public final /* synthetic */ int ll;

    public C0015h0(Process process, ArrayList arrayList, C0036s0 c0036s0, int i, C0036s0 c0036s1, C0036s0 c0036s2) {
        this.Il = process;
        this.lI = arrayList;
        this.II = c0036s0;
        this.ll = i;
        this.f41O0 = c0036s1;
        this.OO = c0036s2;
    }

    @Override // O0.lI0OIl
    public final Object Il() {
        try {
            InputStream inputStream = this.Il.getInputStream();
            AbstractC0000a.O0O(inputStream, "getInputStream(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, llO0.Il), 8192);
            List list = this.lI;
            C0036s0 c0036s0 = this.II;
            int i = this.ll;
            C0036s0 c0036s1 = this.f41O0;
            C0036s0 c0036s2 = this.OO;
            for (int i2 = 0; i2 < 400; i2++) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    synchronized (list) {
                        try {
                            if (X0.IlIlII(line, "Permission denied", true) || X0.IlIlII(line, "Operation not permitted", true)) {
                                c0036s0.lI = "permission_denied";
                            }
                            if (i > 0 && ((Pattern) c0036s1.lI).matcher(line).find() && ((Pattern) c0036s2.lI).matcher(line).find()) {
                                list.add(X0.lI0OlIl(line, 500));
                                if (list.size() > 12) {
                                    list.remove(0);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return lI0O.II;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC0000a.IIll(bufferedReader, th2);
                        throw th3;
                    }
                }
            }
            AbstractC0000a.IIll(bufferedReader, null);
        } catch (Exception unused) {
        }
        return lI0O.II;
    }
}
