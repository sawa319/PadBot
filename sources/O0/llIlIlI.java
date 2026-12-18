package O0;

import android.content.Context;
import android.util.Log;
import com.goat.app.MainActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class llIlIlI extends AbstractC0004c implements IIlO0I, lI0OIl, llO0lI {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ Object lI;

    public llIlIlI(C0036s0 c0036s0, String str) {
        this.Il = 7;
        this.II = c0036s0;
        this.lI = str;
    }

    @Override // O0.llO0lI
    public Object II(Object obj, Object obj2) {
        S0 s0 = (S0) obj;
        IIO0 iio0 = (IIO0) obj2;
        AbstractC0000a.OO0(s0, "res");
        ((llO0lI) this.lI).II(s0, iio0);
        ((llO0lI) this.II).II(s0, iio0);
        return lI0O.II;
    }

    @Override // O0.lI0OIl
    public Object Il() throws Throwable {
        OO0OO0 oo0oo0;
        String str;
        boolean z = true;
        switch (this.Il) {
            case 2:
                try {
                    File file = (File) this.lI;
                    Charset charset = llO0.Il;
                    String strLIlIO0 = O0O0OO.lIlIO0(file, charset);
                    JSONObject jSONObject = new JSONObject(strLIlIO0);
                    C0036s0 c0036s0 = OO0OO0.IlI;
                    OO0OO0 oo0oo1 = OO0OO0.lIl;
                    if (oo0oo1 != null) {
                        oo0oo1.II("recovered_crash_evidence", jSONObject, true);
                    }
                    String strOptString = jSONObject.optString("tail_logs");
                    String str2 = strOptString.length() > 3000 ? X0.lI0OlIl(strOptString, 1500) + "\n[stack shortened for upload; full stack kept on device]\n" + X0.IIlO0lI(strOptString, 1500) : strOptString;
                    C0016i c0016i = C0016i.Il;
                    Context context = (Context) this.II;
                    AbstractC0000a.O0O(context, "$appCtx");
                    String strOptString2 = jSONObject.optString("reason", "uncaught_exception");
                    AbstractC0000a.O0O(strOptString2, "optString(...)");
                    String strOptString3 = jSONObject.optString("message", "App crash");
                    AbstractC0000a.O0O(strOptString3, "optString(...)");
                    JSONObject jSONObjectPut = new JSONObject().put("source", "java_uncaught_exception").put("certainty", "confirmed").put("summary", jSONObject.optString("message")).put("occurred_at_ms", jSONObject.optLong("occurred_at_ms")).put("run_id", jSONObject.optString("run_id")).put("evidence", new JSONObject().put("stack_trace", str2).put("stack_truncated_for_upload", strOptString.length() > 3000));
                    String strOptString4 = jSONObject.optString("event_id");
                    if (f1.lIlIO0(strOptString4)) {
                        strOptString4 = UUID.randomUUID().toString();
                    }
                    AbstractC0000a.O0O(strOptString4, "ifBlank(...)");
                    if (C0016i.lIlIl(context, "app_crash", strOptString2, strOptString3, null, 0, null, jSONObjectPut, strOptString4, null, 2528) && (oo0oo0 = OO0OO0.lIl) != null && (str = oo0oo0.OO) != null && str.length() == 0 && O0O0OO.lIlIO0((File) this.lI, charset).equals(strLIlIO0)) {
                        ((File) this.lI).delete();
                    }
                    break;
                } catch (Exception e) {
                    Log.e("GoatDiagnostics", "Pending crash could not be recovered; original file retained", e);
                    C0036s0 c0036s1 = OO0OO0.IlI;
                    OO0OO0 oo0oo2 = OO0OO0.lIl;
                    if (oo0oo2 != null) {
                        oo0oo2.lI("pending_crash_recovery_failed", e);
                    }
                }
                return lI0O.II;
            case 3:
            case 4:
            default:
                ((H0) this.lI).lII((C0) this.II);
                return lI0O.II;
            case 5:
                if (!((AtomicBoolean) this.lI).get()) {
                    MainActivity mainActivity = (MainActivity) this.II;
                    if (!mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 6:
                try {
                    InputStream inputStream = ((Process) this.lI).getInputStream();
                    AbstractC0000a.O0O(inputStream, "getInputStream(...)");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, llO0.Il), 8192);
                    List list = (List) this.II;
                    for (int i = 0; i < 20; i++) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                AbstractC0000a.IIll(bufferedReader, null);
                                return lI0O.II;
                            }
                            String string = X0.llO0IlI(line).toString();
                            if (string.length() > 0) {
                                synchronized (list) {
                                    if (list.size() < 12) {
                                        list.add(X0.lI0OlIl(string, 220));
                                    }
                                    break;
                                }
                            }
                            return lI0O.II;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC0000a.IIll(bufferedReader, th);
                                throw th2;
                            }
                        }
                    }
                    AbstractC0000a.IIll(bufferedReader, null);
                } catch (Exception unused) {
                }
                return lI0O.II;
            case 7:
                try {
                    C0036s0 c0036s2 = (C0036s0) this.II;
                    InetAddress[] allByName = InetAddress.getAllByName((String) this.lI);
                    AbstractC0000a.O0O(allByName, "getAllByName(...)");
                    ArrayList arrayList = new ArrayList();
                    for (InetAddress inetAddress : allByName) {
                        String hostAddress = inetAddress.getHostAddress();
                        String string2 = hostAddress != null ? X0.llO0IlI(X0.IlO0IlI(hostAddress, '%')).toString() : null;
                        if (string2 == null || string2.length() == 0 || inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) {
                            string2 = null;
                        }
                        if (string2 != null) {
                            arrayList.add(string2);
                        }
                    }
                    c0036s2.lI = O0Il.IlIlO0(arrayList);
                    break;
                } catch (Throwable unused2) {
                }
                return lI0O.II;
        }
    }

    @Override // O0.IIlO0I
    public Object lI(Object obj) {
        IIO0 iio0 = (IIO0) obj;
        switch (this.Il) {
            case 0:
                AbstractC0000a.OO0(iio0, "cur");
                String message = ((Throwable) this.II).getMessage();
                if (message == null) {
                    message = "";
                }
                String strLI0OlIl = X0.lI0OlIl(message, 120);
                StringBuilder sb = new StringBuilder("[SVC] ");
                String str = (String) this.lI;
                sb.append(str);
                sb.append(" (");
                sb.append(strLI0OlIl);
                sb.append(")");
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, str, null, null, null, null, O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, sb.toString()), 40), 3960);
            case 1:
                AbstractC0000a.OO0(iio0, "cur");
                return IIO0.Il(iio0, false, false, true, 0, 0, 0, 0, (String) this.lI, null, "", lIlI.Il(((IlII) this.II).Il, 0, false, iio0.Ill.OO, null, 95), null, null, 6520);
            default:
                AbstractC0000a.OO0(iio0, "cur");
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, null, null, null, lIlI.Il(iio0.Ill, 0, false, IlO0l.Il(iio0.Ill.OO.II(), false, ((Integer) this.lI).intValue(), ((Integer) this.II).intValue(), 0L, 0L, "", 17), null, 95), null, null, 7167);
        }
    }

    public /* synthetic */ llIlIlI(Object obj, Object obj2, int i) {
        this.Il = i;
        this.lI = obj;
        this.II = obj2;
    }
}
