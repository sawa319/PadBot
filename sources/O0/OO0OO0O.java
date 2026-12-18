package O0;

import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Handler;
import android.os.Process;
import android.provider.Settings;
import android.widget.Toast;
import com.goat.app.GoatForegroundService;
import com.goat.app.MainActivity;
import com.goat.app.RootStatus;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.InetAddress;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class OO0OO0O implements Runnable {
    public final /* synthetic */ long II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ ContextWrapper lI;
    public final /* synthetic */ Object ll;

    public /* synthetic */ OO0OO0O(ContextWrapper contextWrapper, long j, Object obj, int i) {
        this.Il = i;
        this.lI = contextWrapper;
        this.II = j;
        this.ll = obj;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x024b A[Catch: all -> 0x024e, DONT_GENERATE, TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:97:0x0227, B:101:0x022d, B:102:0x0234, B:113:0x024b, B:119:0x025a, B:120:0x025b, B:123:0x026c, B:125:0x0290, B:126:0x0291, B:103:0x0235, B:105:0x0239, B:110:0x0245, B:118:0x0250), top: B:139:0x0227, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0250 A[Catch: all -> 0x0243, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0243, blocks: (B:103:0x0235, B:105:0x0239, B:110:0x0245, B:118:0x0250), top: B:132:0x0235, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x026b  */
    /* JADX WARN: Code duplicated, block: B:58:0x010e  */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        final J0 j0;
        final boolean z;
        int i2;
        int i3 = 0;
        switch (this.Il) {
            case 0:
                GoatForegroundService goatForegroundService = (GoatForegroundService) this.lI;
                long j = this.II;
                IlII ilII = (IlII) this.ll;
                int i4 = GoatForegroundService.lI0O;
                AbstractC0000a.OO0(goatForegroundService, "this$0");
                AbstractC0000a.OO0(ilII, "$params");
                if (goatForegroundService.lI.get() != j) {
                    return;
                }
                goatForegroundService.lII = false;
                final H0 h0 = goatForegroundService.ll;
                if (h0 == null) {
                    AbstractC0000a.llO0Il("runner");
                    throw null;
                }
                final IlII ilIIIl = IlII.Il(ilII, null, 0, 127);
                final IIlO0 iIlO0 = new IIlO0(goatForegroundService, j);
                List list = H0.llII;
                synchronized (h0) {
                    if (h0.O00) {
                        return;
                    }
                    final C0034r0 c0034r0 = new C0034r0();
                    synchronized (h0.OO) {
                        try {
                            if (h0.lIl != null) {
                                C0 c0 = h0.lIl;
                                AbstractC0000a.Ill(c0);
                                if (c0.OO0O) {
                                    if (h0.IIl != 0) {
                                        long jIncrementAndGet = h0.IlI.incrementAndGet();
                                        c0034r0.Il = jIncrementAndGet;
                                        h0.IIl = jIncrementAndGet;
                                        int iLIll = AbstractC0000a.lIll(ilIIIl.Il.lI, 1, 100);
                                        int i5 = ilIIIl.IlI;
                                        i = iLIll - 1;
                                        if (i < 0) {
                                            i = 0;
                                        }
                                        h0.f9O0.lI(lI0O.O0(h0.Il, true, new G0(AbstractC0000a.lIll(i5, 0, i), iLIll, ilIIIl)));
                                        final lI0OIl li0oil = null;
                                        h0.lIlI.execute(new Runnable() { // from class: O0.B0
                                            /* JADX WARN: Code duplicated, block: B:105:0x0293  */
                                            /* JADX WARN: Code duplicated, block: B:109:0x02be A[Catch: all -> 0x02c3, TRY_LEAVE, TryCatch #4 {, blocks: (B:107:0x02b6, B:109:0x02be), top: B:258:0x02b6 }] */
                                            /* JADX WARN: Code duplicated, block: B:116:0x02d2  */
                                            /* JADX WARN: Code duplicated, block: B:119:0x0309  */
                                            /* JADX WARN: Code duplicated, block: B:121:0x033b  */
                                            /* JADX WARN: Code duplicated, block: B:124:0x0343  */
                                            /* JADX WARN: Code duplicated, block: B:127:0x0392  */
                                            /* JADX WARN: Code duplicated, block: B:130:0x03de  */
                                            /* JADX WARN: Code duplicated, block: B:134:0x03ff A[Catch: all -> 0x048c, TryCatch #10 {all -> 0x048c, blocks: (B:132:0x03f3, B:134:0x03ff, B:137:0x0405, B:139:0x040b, B:142:0x0413, B:144:0x0419, B:145:0x0422, B:147:0x0428, B:149:0x0434, B:152:0x0446, B:155:0x044d, B:157:0x0453, B:162:0x045d, B:164:0x0464, B:169:0x0471, B:171:0x0479), top: B:269:0x03f3 }] */
                                            /* JADX WARN: Code duplicated, block: B:135:0x0402  */
                                            /* JADX WARN: Code duplicated, block: B:140:0x0410  */
                                            /* JADX WARN: Code duplicated, block: B:165:0x0469  */
                                            /* JADX WARN: Code duplicated, block: B:167:0x046c  */
                                            /* JADX WARN: Code duplicated, block: B:168:0x046f  */
                                            /* JADX WARN: Code duplicated, block: B:171:0x0479 A[Catch: all -> 0x048c, TRY_LEAVE, TryCatch #10 {all -> 0x048c, blocks: (B:132:0x03f3, B:134:0x03ff, B:137:0x0405, B:139:0x040b, B:142:0x0413, B:144:0x0419, B:145:0x0422, B:147:0x0428, B:149:0x0434, B:152:0x0446, B:155:0x044d, B:157:0x0453, B:162:0x045d, B:164:0x0464, B:169:0x0471, B:171:0x0479), top: B:269:0x03f3 }] */
                                            /* JADX WARN: Code duplicated, block: B:174:0x0492  */
                                            /* JADX WARN: Code duplicated, block: B:181:0x04b5  */
                                            /* JADX WARN: Code duplicated, block: B:192:0x04ee  */
                                            /* JADX WARN: Code duplicated, block: B:197:0x0541 A[Catch: IOException -> 0x0572, LOOP:1: B:195:0x053b->B:197:0x0541, LOOP_END, TryCatch #9 {IOException -> 0x0572, blocks: (B:194:0x051c, B:195:0x053b, B:197:0x0541, B:200:0x0578, B:203:0x0584, B:205:0x0592, B:206:0x05a4), top: B:267:0x051c }] */
                                            /* JADX WARN: Code duplicated, block: B:202:0x0582  */
                                            /* JADX WARN: Code duplicated, block: B:205:0x0592 A[Catch: IOException -> 0x0572, TryCatch #9 {IOException -> 0x0572, blocks: (B:194:0x051c, B:195:0x053b, B:197:0x0541, B:200:0x0578, B:203:0x0584, B:205:0x0592, B:206:0x05a4), top: B:267:0x051c }] */
                                            /* JADX WARN: Code duplicated, block: B:212:0x064e A[Catch: all -> 0x0653, TryCatch #12 {all -> 0x0653, blocks: (B:210:0x0646, B:212:0x064e, B:215:0x0655, B:217:0x0661, B:218:0x0667), top: B:273:0x0646 }] */
                                            /* JADX WARN: Code duplicated, block: B:217:0x0661 A[Catch: all -> 0x0653, TryCatch #12 {all -> 0x0653, blocks: (B:210:0x0646, B:212:0x064e, B:215:0x0655, B:217:0x0661, B:218:0x0667), top: B:273:0x0646 }] */
                                            /* JADX WARN: Code duplicated, block: B:218:0x0667 A[Catch: all -> 0x0653, TRY_LEAVE, TryCatch #12 {all -> 0x0653, blocks: (B:210:0x0646, B:212:0x064e, B:215:0x0655, B:217:0x0661, B:218:0x0667), top: B:273:0x0646 }] */
                                            /* JADX WARN: Code duplicated, block: B:222:0x0676  */
                                            /* JADX WARN: Code duplicated, block: B:223:0x067d A[DONT_INVERT] */
                                            /* JADX WARN: Code duplicated, block: B:226:0x0684  */
                                            /* JADX WARN: Code duplicated, block: B:256:0x067f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:258:0x02b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:273:0x0646 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                            /* JADX WARN: Code duplicated, block: B:298:? A[RETURN, SYNTHETIC] */
                                            /* JADX WARN: Instruction removed from duplicated block: B:192:0x04ee, please report this as an issue */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Type inference failed for: r2v1 */
                                            /* JADX WARN: Type inference failed for: r2v13 */
                                            /* JADX WARN: Type inference failed for: r2v15 */
                                            /* JADX WARN: Type inference failed for: r2v16 */
                                            /* JADX WARN: Type inference failed for: r2v2 */
                                            /* JADX WARN: Type inference failed for: r2v3 */
                                            /* JADX WARN: Type inference failed for: r2v74 */
                                            /* JADX WARN: Type inference failed for: r2v81 */
                                            /* JADX WARN: Type inference failed for: r2v82 */
                                            /* JADX WARN: Type inference failed for: r9v35 */
                                            /* JADX WARN: Type inference failed for: r9v36, types: [android.net.ConnectivityManager] */
                                            /* JADX WARN: Type inference failed for: r9v37 */
                                            /* JADX WARN: Type inference failed for: r9v38, types: [android.net.LinkProperties] */
                                            /* JADX WARN: Type inference failed for: r9v48 */
                                            /* JADX WARN: Type inference failed for: r9v49 */
                                            @Override // java.lang.Runnable
                                            public final void run() throws JSONException, NoSuchAlgorithmException {
                                                String strLl;
                                                ?? r2;
                                                ArrayList arrayList;
                                                char c;
                                                Throwable th;
                                                C0024m c0024m;
                                                int iLIll2;
                                                int iLIll3;
                                                String string;
                                                String str;
                                                lIllIl lillil;
                                                LinkedHashMap linkedHashMap;
                                                String lowerCase;
                                                int i6;
                                                StringBuilder sb;
                                                String str2;
                                                String string2;
                                                C0 c1;
                                                IIO0 iio0O0;
                                                boolean z2;
                                                C0036s0 c0036s0;
                                                String host;
                                                String string3;
                                                Object systemService;
                                                ?? r9;
                                                ?? linkProperties;
                                                List listIlIlO0;
                                                List list2;
                                                List<InetAddress> dnsServers;
                                                Network activeNetwork;
                                                H0 h1 = h0;
                                                C0034r0 c0034r1 = c0034r0;
                                                IlII ilII2 = ilIIIl;
                                                IIlO0I iIlO0I = iIlO0;
                                                lI0OIl li0oil2 = li0oil;
                                                AbstractC0000a.OO0(h1, "this$0");
                                                AbstractC0000a.OO0(c0034r1, "$gen");
                                                AbstractC0000a.OO0(ilII2, "$params");
                                                AbstractC0000a.OO0(iIlO0I, "$onExit");
                                                if (h1.IlI.get() != c0034r1.Il) {
                                                    synchronized (h1.OO) {
                                                        if (h1.IIl == c0034r1.Il) {
                                                            h1.IIl = 0L;
                                                        }
                                                    }
                                                    return;
                                                }
                                                OO0OO0 oo0oo0 = new OO0OO0(h1.Il);
                                                JSONObject jSONObjectPut = new JSONObject().put("app_version", "3.0.12").put("app_version_code", 86);
                                                C0016i c0016i = C0016i.Il;
                                                JSONObject jSONObjectPut2 = jSONObjectPut.put("device_model", C0016i.IIl()).put("android_ver", C0016i.IlI()).put("abi", C0016i.Ill());
                                                ilII2.Il.Il.getClass();
                                                JSONObject jSONObjectPut3 = jSONObjectPut2.put("mode", "career").put("resume_from", ilII2.IlI).put("matches", ilII2.Il.lI);
                                                AbstractC0000a.O0O(jSONObjectPut3, "put(...)");
                                                oo0oo0.II("launch_requested", jSONObjectPut3, true);
                                                C0016i.OO(h1.Il);
                                                File file = new File(h1.Il.getApplicationInfo().nativeLibraryDir, "libgoat_core.so");
                                                if (file.isFile()) {
                                                    try {
                                                        strLl = AbstractC0000a.ll(file);
                                                        JSONObject jSONObjectPut4 = new JSONObject().put("sha256", strLl).put("bytes", file.length());
                                                        AbstractC0000a.O0O(jSONObjectPut4, "put(...)");
                                                        oo0oo0.II("core_build", jSONObjectPut4, false);
                                                    } catch (Exception e) {
                                                        oo0oo0.lI("core_hash_read_failed", e);
                                                        strLl = "";
                                                    }
                                                    String str3 = strLl;
                                                    ConcurrentHashMap concurrentHashMap = llI.Il;
                                                    Context context = h1.Il;
                                                    AbstractC0000a.OO0(context, "context");
                                                    OOlIO0l oOlIO0lLII = llI.lII(context);
                                                    if (oOlIO0lLII != null) {
                                                        r2 = 0;
                                                    } else {
                                                        try {
                                                            File canonicalFile = new File(context.getApplicationInfo().nativeLibraryDir).getCanonicalFile();
                                                            try {
                                                                File canonicalFile2 = file.getCanonicalFile();
                                                                if (AbstractC0000a.lI(canonicalFile2.getName(), "libgoat_core.so") && AbstractC0000a.lI(canonicalFile2.getParentFile(), canonicalFile)) {
                                                                    byte[][] bArr = AbstractC0000a.IIl;
                                                                    byte[][] bArr2 = AbstractC0000a.llI;
                                                                    byte[] bArrIll = llI.Ill(AbstractC0000a.Ill, AbstractC0000a.lII);
                                                                    if (bArrIll == null || bArrIll.length != 16) {
                                                                        arrayList = null;
                                                                        break;
                                                                    }
                                                                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                                    byte[] bytes = "goat-core-v1|".getBytes(llO0.Il);
                                                                    AbstractC0000a.O0O(bytes, "getBytes(...)");
                                                                    messageDigest.update(bytes);
                                                                    int i7 = 4;
                                                                    arrayList = new ArrayList(4);
                                                                    int i8 = 0;
                                                                    while (true) {
                                                                        if (i8 >= i7) {
                                                                            byte[] bArrDigest = messageDigest.digest();
                                                                            AbstractC0000a.O0O(bArrDigest, "digest(...)");
                                                                            byte[] bArrCopyOf = Arrays.copyOf(bArrDigest, 16);
                                                                            AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
                                                                            if (llI.II(bArrCopyOf, bArrIll)) {
                                                                                break;
                                                                            } else {
                                                                                break;
                                                                            }
                                                                        }
                                                                        byte[][] bArr3 = bArr;
                                                                        byte[] bArrIll2 = llI.Ill(bArr[i8], bArr2[i8]);
                                                                        if (bArrIll2 != null) {
                                                                            byte[][] bArr4 = bArr2;
                                                                            if (bArrIll2.length == 32) {
                                                                                messageDigest.update(bArrIll2);
                                                                                arrayList.add(bArrIll2);
                                                                                i8++;
                                                                                bArr = bArr3;
                                                                                bArr2 = bArr4;
                                                                                i7 = 4;
                                                                            }
                                                                        }
                                                                        arrayList = null;
                                                                        break;
                                                                    }
                                                                    if (arrayList == null) {
                                                                        oOlIO0lLII = new OOlIO0l("apk_core_hash_config_missing", "Cấu hình toàn vẹn tệp thực thi bị hỏng — vui lòng cài lại bản chính thức");
                                                                        r2 = 0;
                                                                    } else if (arrayList.isEmpty()) {
                                                                        r2 = 0;
                                                                        oOlIO0lLII = null;
                                                                    } else {
                                                                        try {
                                                                            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                                            FileInputStream fileInputStream = new FileInputStream(canonicalFile2);
                                                                            c = 32768;
                                                                            try {
                                                                                try {
                                                                                    byte[] bArr5 = new byte[32768];
                                                                                    while (true) {
                                                                                        int i9 = fileInputStream.read(bArr5);
                                                                                        if (i9 <= 0) {
                                                                                            break;
                                                                                        }
                                                                                        try {
                                                                                            messageDigest2.update(bArr5, 0, i9);
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            c = 0;
                                                                                            try {
                                                                                                throw th;
                                                                                            } catch (Throwable th3) {
                                                                                                AbstractC0000a.IIll(fileInputStream, th);
                                                                                                throw th3;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    r2 = 0;
                                                                                    r2 = 0;
                                                                                    AbstractC0000a.IIll(fileInputStream, null);
                                                                                    byte[] bArrDigest2 = messageDigest2.digest();
                                                                                    AbstractC0000a.O0O(bArrDigest2, "digest(...)");
                                                                                    if (arrayList.isEmpty()) {
                                                                                        oOlIO0lLII = new OOlIO0l("apk_core_integrity_failed", "Phát hiện tệp thực thi lõi đã bị chỉnh sửa — vui lòng tải bản GOAT chính thức");
                                                                                        break;
                                                                                    }
                                                                                    Iterator it = arrayList.iterator();
                                                                                    while (true) {
                                                                                        if (it.hasNext()) {
                                                                                            if (llI.II(bArrDigest2, (byte[]) it.next())) {
                                                                                                oOlIO0lLII = null;
                                                                                                break;
                                                                                            }
                                                                                        } else {
                                                                                            oOlIO0lLII = new OOlIO0l("apk_core_integrity_failed", "Phát hiện tệp thực thi lõi đã bị chỉnh sửa — vui lòng tải bản GOAT chính thức");
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th4) {
                                                                                    c = 0;
                                                                                    th = th4;
                                                                                }
                                                                            } catch (Throwable unused) {
                                                                                oOlIO0lLII = new OOlIO0l("apk_core_unreadable", "Không đọc được tệp thực thi lõi để kiểm tra toàn vẹn");
                                                                                r2 = c;
                                                                                if (oOlIO0lLII == null) {
                                                                                    JSONObject jSONObjectPut5 = new JSONObject().put("reason", oOlIO0lLII.Il).put("message", oOlIO0lLII.lI);
                                                                                    AbstractC0000a.O0O(jSONObjectPut5, "put(...)");
                                                                                    oo0oo0.II("launch_integrity_failed", jSONObjectPut5, true);
                                                                                    synchronized (h1.OO) {
                                                                                        if (h1.IIl == c0034r1.Il) {
                                                                                            h1.IIl = 0L;
                                                                                        }
                                                                                        if (h1.IlI.get() == c0034r1.Il) {
                                                                                            return;
                                                                                        }
                                                                                        h1.f9O0.lI(lI0O.O0(h1.Il, true, new OOlIlIl(oOlIO0lLII, 1)));
                                                                                        C0016i c0016i2 = C0016i.Il;
                                                                                        C0016i.lIlIl(h1.Il, "security", oOlIO0lLII.Il, oOlIO0lLII.lI, null, 0, null, null, null, null, 4064);
                                                                                        i6 = -2;
                                                                                    }
                                                                                } else {
                                                                                    c0024m = new C0024m();
                                                                                    c0024m.add(file.getAbsolutePath());
                                                                                    c0024m.add("-matches");
                                                                                    c0024m.add(String.valueOf(AbstractC0000a.lIll(ilII2.Il.lI, 1, 100)));
                                                                                    int i10 = ilII2.IlI;
                                                                                    iLIll2 = AbstractC0000a.lIll(ilII2.Il.lI, 1, 100) - 1;
                                                                                    if (iLIll2 < 0) {
                                                                                        iLIll2 = 0;
                                                                                    }
                                                                                    iLIll3 = AbstractC0000a.lIll(i10, 0, iLIll2);
                                                                                    if (iLIll3 > 0) {
                                                                                        c0024m.add("-start-completed");
                                                                                        c0024m.add(String.valueOf(iLIll3));
                                                                                    }
                                                                                    c0024m.add("-mode");
                                                                                    ilII2.Il.Il.getClass();
                                                                                    c0024m.add("career");
                                                                                    c0024m.add("-rotation");
                                                                                    c0024m.add(String.valueOf(ilII2.Il.II));
                                                                                    c0024m.add("-key");
                                                                                    c0024m.add(ilII2.II);
                                                                                    c0024m.add("-device-id");
                                                                                    c0024m.add(ilII2.ll);
                                                                                    c0024m.add("-hw-fp");
                                                                                    c0024m.add(ilII2.f13O0);
                                                                                    if (ilII2.OO) {
                                                                                        c0024m.add("-is-emulator");
                                                                                    }
                                                                                    c0024m.add("-app-ver");
                                                                                    c0024m.add("3.0.12");
                                                                                    c0024m.add("-android-ver");
                                                                                    C0016i c0016i3 = C0016i.Il;
                                                                                    c0024m.add(C0016i.IlI());
                                                                                    c0024m.add("-device-model");
                                                                                    c0024m.add(C0016i.IIl());
                                                                                    string = X0.llO0IlI(f1.llIIO0(f1.llIIO0(ilII2.Il.IlI, "\r", " ", false), "\n", ",", false)).toString();
                                                                                    if (string.length() > 0) {
                                                                                        c0024m.add("-transfer-search");
                                                                                        c0024m.add(string);
                                                                                    }
                                                                                    C0024m c0024mO0 = AbstractC0000a.O0(c0024m);
                                                                                    str = ilII2.lI;
                                                                                    lillil = lIllIl.Il;
                                                                                    linkedHashMap = new LinkedHashMap();
                                                                                    try {
                                                                                        systemService = h1.Il.getSystemService("connectivity");
                                                                                        if (systemService instanceof ConnectivityManager) {
                                                                                            r9 = (ConnectivityManager) systemService;
                                                                                        } else {
                                                                                            r9 = r2;
                                                                                        }
                                                                                        if (r9 != 0) {
                                                                                            linkProperties = r2;
                                                                                        } else {
                                                                                            linkProperties = r2;
                                                                                        }
                                                                                        if (linkProperties != 0) {
                                                                                            listIlIlO0 = null;
                                                                                        } else {
                                                                                            listIlIlO0 = null;
                                                                                        }
                                                                                        if (listIlIlO0 == null) {
                                                                                            list2 = lillil;
                                                                                        } else {
                                                                                            list2 = listIlIlO0;
                                                                                        }
                                                                                        if (!list2.isEmpty()) {
                                                                                            linkedHashMap.put("DLS_SYSTEM_DNS", O0Il.OOlIO0(list2, ",", null, null, null, 62));
                                                                                        }
                                                                                    } catch (Throwable unused2) {
                                                                                    }
                                                                                    if (f1.lIlIO0(str)) {
                                                                                        str = "https://goatdls.duckdns.org";
                                                                                    }
                                                                                    try {
                                                                                        host = new URI(str).getHost();
                                                                                        if (host != null) {
                                                                                            lowerCase = null;
                                                                                        } else {
                                                                                            lowerCase = null;
                                                                                        }
                                                                                    } catch (Throwable unused3) {
                                                                                    }
                                                                                    if (lowerCase != null) {
                                                                                        c0036s0 = new C0036s0(false);
                                                                                        c0036s0.lI = lillil;
                                                                                        try {
                                                                                            AbstractC0000a.IIlO0l(true, "goat-dns-hint", new llIlIlI(c0036s0, lowerCase), 20).join(1500L);
                                                                                        } catch (InterruptedException unused4) {
                                                                                            Thread.currentThread().interrupt();
                                                                                        }
                                                                                        if (!((Collection) c0036s0.lI).isEmpty()) {
                                                                                            linkedHashMap.put("DLS_DNS_HINTS", lowerCase + "=" + O0Il.OOlIO0((Iterable) c0036s0.lI, ",", null, null, null, 62));
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        String strOOlIO0 = O0Il.OOlIO0(O0Il.lIlIO0(c0024mO0, 1), " ", null, null, O0O.IlO0, 30);
                                                                                        sb = new StringBuilder();
                                                                                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                                                            String str4 = (String) entry.getKey();
                                                                                            String str5 = (String) entry.getValue();
                                                                                            sb.append(' ');
                                                                                            List list3 = H0.llII;
                                                                                            sb.append(AbstractC0000a.lIlIlI(str4));
                                                                                            sb.append('=');
                                                                                            sb.append(AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str5)));
                                                                                        }
                                                                                        str2 = h1.Il.getApplicationInfo().sourceDir;
                                                                                        if (str2 == null) {
                                                                                            str2 = "";
                                                                                        }
                                                                                        string2 = X0.llO0IlI(str2).toString();
                                                                                        if (string2.length() > 0) {
                                                                                            sb.append(" GOAT_APK_PATH=");
                                                                                            List list4 = H0.llII;
                                                                                            sb.append(AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(string2)));
                                                                                        }
                                                                                        sb.append(" GOAT_SVC_PID=");
                                                                                        sb.append(Process.myPid());
                                                                                        String string4 = sb.toString();
                                                                                        AbstractC0000a.O0O(string4, "toString(...)");
                                                                                        String strLI = h1.lI();
                                                                                        D0 d0 = new D0(file, str3, strLI, string4, strOOlIO0);
                                                                                        List list5 = H0.llII;
                                                                                        String str6 = oo0oo0.Il;
                                                                                        String absolutePath = file.getAbsolutePath();
                                                                                        AbstractC0000a.O0O(absolutePath, "getAbsolutePath(...)");
                                                                                        String strLIl = AbstractC0000a.lIl(str6, strLI, string4, absolutePath, strOOlIO0, str3, Process.myPid(), true);
                                                                                        Process processIIll = C0050z0.IIll();
                                                                                        try {
                                                                                            OutputStream outputStream = processIIll.getOutputStream();
                                                                                            byte[] bytes2 = (strLIl + "\n").getBytes(llO0.Il);
                                                                                            AbstractC0000a.O0O(bytes2, "getBytes(...)");
                                                                                            outputStream.write(bytes2);
                                                                                            processIIll.getOutputStream().flush();
                                                                                        } catch (IOException unused5) {
                                                                                        }
                                                                                        c1 = new C0(c0034r1.Il, processIIll, new BufferedWriter(new OutputStreamWriter(processIIll.getOutputStream(), llO0.Il)), iIlO0I, oo0oo0, ilII2.II, d0, null, 0L, 0L, null, -512);
                                                                                        synchronized (h1.OO) {
                                                                                            try {
                                                                                                if (h1.IIl == c0034r1.Il) {
                                                                                                    h1.IIl = 0L;
                                                                                                }
                                                                                                if (h1.IlI.get() != c0034r1.Il) {
                                                                                                    c1.OO0O = true;
                                                                                                    iio0O0 = null;
                                                                                                    z2 = true;
                                                                                                } else {
                                                                                                    h1.lIl = c1;
                                                                                                    iio0O0 = lI0O.O0(h1.Il, true, O0O.OO0O);
                                                                                                    z2 = false;
                                                                                                }
                                                                                                if (z2) {
                                                                                                    h1.O0OO(c1, -1L);
                                                                                                    return;
                                                                                                }
                                                                                                if (li0oil2 != null) {
                                                                                                    try {
                                                                                                        li0oil2.Il();
                                                                                                    } catch (Throwable unused6) {
                                                                                                    }
                                                                                                }
                                                                                                if (iio0O0 != null) {
                                                                                                    h1.f9O0.lI(iio0O0);
                                                                                                }
                                                                                                h1.OO0O(true);
                                                                                                AbstractC0000a.IIlO0l(false, "goat-native-" + c0034r1.Il, new llIlIlI(h1, c1, 8), 21);
                                                                                                return;
                                                                                            } catch (Throwable th5) {
                                                                                                throw th5;
                                                                                            }
                                                                                        }
                                                                                    } catch (IOException e2) {
                                                                                        oo0oo0.lI("process_launch_failed", e2);
                                                                                        synchronized (h1.OO) {
                                                                                            if (h1.IIl == c0034r1.Il) {
                                                                                                h1.IIl = 0L;
                                                                                            }
                                                                                            if (h1.IlI.get() != c0034r1.Il) {
                                                                                                return;
                                                                                            }
                                                                                            h1.f9O0.lI(lI0O.O0(h1.Il, true, new Il(3, e2)));
                                                                                            C0016i c0016i4 = C0016i.Il;
                                                                                            C0016i.lIlIl(h1.Il, "bot_stop", "process_launch_failed", "Không khởi chạy được lõi bot: " + e2.getClass().getSimpleName() + ": " + e2.getMessage(), null, 0, null, new JSONObject().put("run_id", oo0oo0.Il).put("certainty", "confirmed").put("summary", "Lệnh khởi chạy tiến trình thất bại").put("evidence", new JSONObject().put("exception_type", e2.getClass().getName()).put("stack_trace", X0.lI0OlIl(AbstractC0000a.IlO0Il(e2), 3000))), null, ilII2.II, 1504);
                                                                                            i6 = -1;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                iIlO0I.lI(i6);
                                                                            }
                                                                        } catch (Throwable unused7) {
                                                                            c = 0;
                                                                        }
                                                                    }
                                                                } else {
                                                                    r2 = 0;
                                                                    oOlIO0lLII = new OOlIO0l("apk_core_bad_path", "Đường dẫn tệp thực thi lõi không hợp lệ");
                                                                }
                                                            } catch (Throwable unused8) {
                                                                r2 = 0;
                                                                oOlIO0lLII = new OOlIO0l("apk_core_path_unreadable", "Không xác minh được đường dẫn tệp thực thi");
                                                            }
                                                        } catch (Throwable unused9) {
                                                            r2 = 0;
                                                            oOlIO0lLII = new OOlIO0l("apk_core_dir_unreadable", "Không xác minh được thư mục thực thi ứng dụng");
                                                        }
                                                    }
                                                    if (oOlIO0lLII == null) {
                                                        c0024m = new C0024m();
                                                        c0024m.add(file.getAbsolutePath());
                                                        c0024m.add("-matches");
                                                        c0024m.add(String.valueOf(AbstractC0000a.lIll(ilII2.Il.lI, 1, 100)));
                                                        int i11 = ilII2.IlI;
                                                        iLIll2 = AbstractC0000a.lIll(ilII2.Il.lI, 1, 100) - 1;
                                                        if (iLIll2 < 0) {
                                                            iLIll2 = 0;
                                                        }
                                                        iLIll3 = AbstractC0000a.lIll(i11, 0, iLIll2);
                                                        if (iLIll3 > 0) {
                                                            c0024m.add("-start-completed");
                                                            c0024m.add(String.valueOf(iLIll3));
                                                        }
                                                        c0024m.add("-mode");
                                                        ilII2.Il.Il.getClass();
                                                        c0024m.add("career");
                                                        c0024m.add("-rotation");
                                                        c0024m.add(String.valueOf(ilII2.Il.II));
                                                        c0024m.add("-key");
                                                        c0024m.add(ilII2.II);
                                                        c0024m.add("-device-id");
                                                        c0024m.add(ilII2.ll);
                                                        c0024m.add("-hw-fp");
                                                        c0024m.add(ilII2.f13O0);
                                                        if (ilII2.OO) {
                                                            c0024m.add("-is-emulator");
                                                        }
                                                        c0024m.add("-app-ver");
                                                        c0024m.add("3.0.12");
                                                        c0024m.add("-android-ver");
                                                        C0016i c0016i5 = C0016i.Il;
                                                        c0024m.add(C0016i.IlI());
                                                        c0024m.add("-device-model");
                                                        c0024m.add(C0016i.IIl());
                                                        string = X0.llO0IlI(f1.llIIO0(f1.llIIO0(ilII2.Il.IlI, "\r", " ", false), "\n", ",", false)).toString();
                                                        if (string.length() > 0) {
                                                            c0024m.add("-transfer-search");
                                                            c0024m.add(string);
                                                        }
                                                        C0024m c0024mO1 = AbstractC0000a.O0(c0024m);
                                                        str = ilII2.lI;
                                                        lillil = lIllIl.Il;
                                                        linkedHashMap = new LinkedHashMap();
                                                        systemService = h1.Il.getSystemService("connectivity");
                                                        if (systemService instanceof ConnectivityManager) {
                                                            r9 = (ConnectivityManager) systemService;
                                                        } else {
                                                            r9 = r2;
                                                        }
                                                        if (r9 != 0 || (activeNetwork = r9.getActiveNetwork()) == null) {
                                                            linkProperties = r2;
                                                        } else {
                                                            linkProperties = r9.getLinkProperties(activeNetwork);
                                                        }
                                                        if (linkProperties != 0 || (dnsServers = linkProperties.getDnsServers()) == null) {
                                                            listIlIlO0 = null;
                                                        } else {
                                                            ArrayList arrayList2 = new ArrayList();
                                                            for (InetAddress inetAddress : dnsServers) {
                                                                String hostAddress = inetAddress.getHostAddress();
                                                                String string5 = hostAddress != null ? X0.llO0IlI(X0.IlO0IlI(hostAddress, '%')).toString() : null;
                                                                if (string5 == null || string5.length() == 0 || inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) {
                                                                    string5 = null;
                                                                }
                                                                if (string5 != null) {
                                                                    arrayList2.add(string5);
                                                                }
                                                            }
                                                            listIlIlO0 = O0Il.IlIlO0(arrayList2);
                                                        }
                                                        if (listIlIlO0 == null) {
                                                            list2 = lillil;
                                                        } else {
                                                            list2 = listIlIlO0;
                                                        }
                                                        if (!list2.isEmpty()) {
                                                            linkedHashMap.put("DLS_SYSTEM_DNS", O0Il.OOlIO0(list2, ",", null, null, null, 62));
                                                        }
                                                        if (f1.lIlIO0(str)) {
                                                            str = "https://goatdls.duckdns.org";
                                                        }
                                                        host = new URI(str).getHost();
                                                        if (host != null || (string3 = X0.llO0IlI(host).toString()) == null) {
                                                            lowerCase = null;
                                                        } else {
                                                            lowerCase = string3.toLowerCase(Locale.ROOT);
                                                            AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                                                        }
                                                        if (lowerCase != null && lowerCase.length() != 0) {
                                                            c0036s0 = new C0036s0(false);
                                                            c0036s0.lI = lillil;
                                                            AbstractC0000a.IIlO0l(true, "goat-dns-hint", new llIlIlI(c0036s0, lowerCase), 20).join(1500L);
                                                            if (!((Collection) c0036s0.lI).isEmpty()) {
                                                                linkedHashMap.put("DLS_DNS_HINTS", lowerCase + "=" + O0Il.OOlIO0((Iterable) c0036s0.lI, ",", null, null, null, 62));
                                                            }
                                                        }
                                                        String strOOlIO1 = O0Il.OOlIO0(O0Il.lIlIO0(c0024mO1, 1), " ", null, null, O0O.IlO0, 30);
                                                        sb = new StringBuilder();
                                                        while (r1.hasNext()) {
                                                            String str7 = (String) entry.getKey();
                                                            String str8 = (String) entry.getValue();
                                                            sb.append(' ');
                                                            List list6 = H0.llII;
                                                            sb.append(AbstractC0000a.lIlIlI(str7));
                                                            sb.append('=');
                                                            sb.append(AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str8)));
                                                        }
                                                        str2 = h1.Il.getApplicationInfo().sourceDir;
                                                        if (str2 == null) {
                                                            str2 = "";
                                                        }
                                                        string2 = X0.llO0IlI(str2).toString();
                                                        if (string2.length() > 0) {
                                                            sb.append(" GOAT_APK_PATH=");
                                                            List list7 = H0.llII;
                                                            sb.append(AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(string2)));
                                                        }
                                                        sb.append(" GOAT_SVC_PID=");
                                                        sb.append(Process.myPid());
                                                        String string6 = sb.toString();
                                                        AbstractC0000a.O0O(string6, "toString(...)");
                                                        String strLI2 = h1.lI();
                                                        D0 d1 = new D0(file, str3, strLI2, string6, strOOlIO1);
                                                        List list8 = H0.llII;
                                                        String str9 = oo0oo0.Il;
                                                        String absolutePath2 = file.getAbsolutePath();
                                                        AbstractC0000a.O0O(absolutePath2, "getAbsolutePath(...)");
                                                        String strLIl2 = AbstractC0000a.lIl(str9, strLI2, string6, absolutePath2, strOOlIO1, str3, Process.myPid(), true);
                                                        Process processIIll2 = C0050z0.IIll();
                                                        OutputStream outputStream2 = processIIll2.getOutputStream();
                                                        byte[] bytes3 = (strLIl2 + "\n").getBytes(llO0.Il);
                                                        AbstractC0000a.O0O(bytes3, "getBytes(...)");
                                                        outputStream2.write(bytes3);
                                                        processIIll2.getOutputStream().flush();
                                                        c1 = new C0(c0034r1.Il, processIIll2, new BufferedWriter(new OutputStreamWriter(processIIll2.getOutputStream(), llO0.Il)), iIlO0I, oo0oo0, ilII2.II, d1, null, 0L, 0L, null, -512);
                                                        synchronized (h1.OO) {
                                                            if (h1.IIl == c0034r1.Il) {
                                                                h1.IIl = 0L;
                                                            }
                                                            if (h1.IlI.get() != c0034r1.Il) {
                                                                c1.OO0O = true;
                                                                iio0O0 = null;
                                                                z2 = true;
                                                            } else {
                                                                h1.lIl = c1;
                                                                iio0O0 = lI0O.O0(h1.Il, true, O0O.OO0O);
                                                                z2 = false;
                                                            }
                                                        }
                                                        if (z2) {
                                                            h1.O0OO(c1, -1L);
                                                            return;
                                                        }
                                                        if (li0oil2 != null) {
                                                            li0oil2.Il();
                                                        }
                                                        if (iio0O0 != null) {
                                                            h1.f9O0.lI(iio0O0);
                                                        }
                                                        h1.OO0O(true);
                                                        AbstractC0000a.IIlO0l(false, "goat-native-" + c0034r1.Il, new llIlIlI(h1, c1, 8), 21);
                                                        return;
                                                    }
                                                    JSONObject jSONObjectPut6 = new JSONObject().put("reason", oOlIO0lLII.Il).put("message", oOlIO0lLII.lI);
                                                    AbstractC0000a.O0O(jSONObjectPut6, "put(...)");
                                                    oo0oo0.II("launch_integrity_failed", jSONObjectPut6, true);
                                                    synchronized (h1.OO) {
                                                        if (h1.IIl == c0034r1.Il) {
                                                            h1.IIl = 0L;
                                                        }
                                                    }
                                                    if (h1.IlI.get() == c0034r1.Il) {
                                                        return;
                                                    }
                                                    h1.f9O0.lI(lI0O.O0(h1.Il, true, new OOlIlIl(oOlIO0lLII, 1)));
                                                    C0016i c0016i6 = C0016i.Il;
                                                    C0016i.lIlIl(h1.Il, "security", oOlIO0lLII.Il, oOlIO0lLII.lI, null, 0, null, null, null, null, 4064);
                                                    i6 = -2;
                                                } else {
                                                    JSONObject jSONObjectPut7 = new JSONObject().put("path", file.getAbsolutePath());
                                                    AbstractC0000a.O0O(jSONObjectPut7, "put(...)");
                                                    oo0oo0.II("launch_binary_missing", jSONObjectPut7, true);
                                                    synchronized (h1.OO) {
                                                        if (h1.IIl == c0034r1.Il) {
                                                            h1.IIl = 0L;
                                                        }
                                                    }
                                                    if (h1.IlI.get() != c0034r1.Il) {
                                                        return;
                                                    }
                                                    h1.f9O0.lI(lI0O.O0(h1.Il, true, O0O.O0OO));
                                                    i6 = -1;
                                                }
                                                iIlO0I.lI(i6);
                                            }
                                        });
                                    }
                                }
                            } else if (h0.IIl != 0) {
                                long jIncrementAndGet2 = h0.IlI.incrementAndGet();
                                c0034r0.Il = jIncrementAndGet2;
                                h0.IIl = jIncrementAndGet2;
                                int iLIll2 = AbstractC0000a.lIll(ilIIIl.Il.lI, 1, 100);
                                int i6 = ilIIIl.IlI;
                                i = iLIll2 - 1;
                                if (i < 0) {
                                    i = 0;
                                }
                                h0.f9O0.lI(lI0O.O0(h0.Il, true, new G0(AbstractC0000a.lIll(i6, 0, i), iLIll2, ilIIIl)));
                                final lI0OIl li0oil2 = null;
                                h0.lIlI.execute(new Runnable() { // from class: O0.B0
                                    /* JADX WARN: Code duplicated, block: B:105:0x0293  */
                                    /* JADX WARN: Code duplicated, block: B:109:0x02be A[Catch: all -> 0x02c3, TRY_LEAVE, TryCatch #4 {, blocks: (B:107:0x02b6, B:109:0x02be), top: B:258:0x02b6 }] */
                                    /* JADX WARN: Code duplicated, block: B:116:0x02d2  */
                                    /* JADX WARN: Code duplicated, block: B:119:0x0309  */
                                    /* JADX WARN: Code duplicated, block: B:121:0x033b  */
                                    /* JADX WARN: Code duplicated, block: B:124:0x0343  */
                                    /* JADX WARN: Code duplicated, block: B:127:0x0392  */
                                    /* JADX WARN: Code duplicated, block: B:130:0x03de  */
                                    /* JADX WARN: Code duplicated, block: B:134:0x03ff A[Catch: all -> 0x048c, TryCatch #10 {all -> 0x048c, blocks: (B:132:0x03f3, B:134:0x03ff, B:137:0x0405, B:139:0x040b, B:142:0x0413, B:144:0x0419, B:145:0x0422, B:147:0x0428, B:149:0x0434, B:152:0x0446, B:155:0x044d, B:157:0x0453, B:162:0x045d, B:164:0x0464, B:169:0x0471, B:171:0x0479), top: B:269:0x03f3 }] */
                                    /* JADX WARN: Code duplicated, block: B:135:0x0402  */
                                    /* JADX WARN: Code duplicated, block: B:140:0x0410  */
                                    /* JADX WARN: Code duplicated, block: B:165:0x0469  */
                                    /* JADX WARN: Code duplicated, block: B:167:0x046c  */
                                    /* JADX WARN: Code duplicated, block: B:168:0x046f  */
                                    /* JADX WARN: Code duplicated, block: B:171:0x0479 A[Catch: all -> 0x048c, TRY_LEAVE, TryCatch #10 {all -> 0x048c, blocks: (B:132:0x03f3, B:134:0x03ff, B:137:0x0405, B:139:0x040b, B:142:0x0413, B:144:0x0419, B:145:0x0422, B:147:0x0428, B:149:0x0434, B:152:0x0446, B:155:0x044d, B:157:0x0453, B:162:0x045d, B:164:0x0464, B:169:0x0471, B:171:0x0479), top: B:269:0x03f3 }] */
                                    /* JADX WARN: Code duplicated, block: B:174:0x0492  */
                                    /* JADX WARN: Code duplicated, block: B:181:0x04b5  */
                                    /* JADX WARN: Code duplicated, block: B:192:0x04ee  */
                                    /* JADX WARN: Code duplicated, block: B:197:0x0541 A[Catch: IOException -> 0x0572, LOOP:1: B:195:0x053b->B:197:0x0541, LOOP_END, TryCatch #9 {IOException -> 0x0572, blocks: (B:194:0x051c, B:195:0x053b, B:197:0x0541, B:200:0x0578, B:203:0x0584, B:205:0x0592, B:206:0x05a4), top: B:267:0x051c }] */
                                    /* JADX WARN: Code duplicated, block: B:202:0x0582  */
                                    /* JADX WARN: Code duplicated, block: B:205:0x0592 A[Catch: IOException -> 0x0572, TryCatch #9 {IOException -> 0x0572, blocks: (B:194:0x051c, B:195:0x053b, B:197:0x0541, B:200:0x0578, B:203:0x0584, B:205:0x0592, B:206:0x05a4), top: B:267:0x051c }] */
                                    /* JADX WARN: Code duplicated, block: B:212:0x064e A[Catch: all -> 0x0653, TryCatch #12 {all -> 0x0653, blocks: (B:210:0x0646, B:212:0x064e, B:215:0x0655, B:217:0x0661, B:218:0x0667), top: B:273:0x0646 }] */
                                    /* JADX WARN: Code duplicated, block: B:217:0x0661 A[Catch: all -> 0x0653, TryCatch #12 {all -> 0x0653, blocks: (B:210:0x0646, B:212:0x064e, B:215:0x0655, B:217:0x0661, B:218:0x0667), top: B:273:0x0646 }] */
                                    /* JADX WARN: Code duplicated, block: B:218:0x0667 A[Catch: all -> 0x0653, TRY_LEAVE, TryCatch #12 {all -> 0x0653, blocks: (B:210:0x0646, B:212:0x064e, B:215:0x0655, B:217:0x0661, B:218:0x0667), top: B:273:0x0646 }] */
                                    /* JADX WARN: Code duplicated, block: B:222:0x0676  */
                                    /* JADX WARN: Code duplicated, block: B:223:0x067d A[DONT_INVERT] */
                                    /* JADX WARN: Code duplicated, block: B:226:0x0684  */
                                    /* JADX WARN: Code duplicated, block: B:256:0x067f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:258:0x02b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:273:0x0646 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                    /* JADX WARN: Code duplicated, block: B:298:? A[RETURN, SYNTHETIC] */
                                    /* JADX WARN: Instruction removed from duplicated block: B:192:0x04ee, please report this as an issue */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference failed for: r2v1 */
                                    /* JADX WARN: Type inference failed for: r2v13 */
                                    /* JADX WARN: Type inference failed for: r2v15 */
                                    /* JADX WARN: Type inference failed for: r2v16 */
                                    /* JADX WARN: Type inference failed for: r2v2 */
                                    /* JADX WARN: Type inference failed for: r2v3 */
                                    /* JADX WARN: Type inference failed for: r2v74 */
                                    /* JADX WARN: Type inference failed for: r2v81 */
                                    /* JADX WARN: Type inference failed for: r2v82 */
                                    /* JADX WARN: Type inference failed for: r9v35 */
                                    /* JADX WARN: Type inference failed for: r9v36, types: [android.net.ConnectivityManager] */
                                    /* JADX WARN: Type inference failed for: r9v37 */
                                    /* JADX WARN: Type inference failed for: r9v38, types: [android.net.LinkProperties] */
                                    /* JADX WARN: Type inference failed for: r9v48 */
                                    /* JADX WARN: Type inference failed for: r9v49 */
                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException, NoSuchAlgorithmException {
                                        String strLl;
                                        ?? r2;
                                        ArrayList arrayList;
                                        char c;
                                        Throwable th;
                                        C0024m c0024m;
                                        int iLIll3;
                                        int iLIll4;
                                        String string;
                                        String str;
                                        lIllIl lillil;
                                        LinkedHashMap linkedHashMap;
                                        String lowerCase;
                                        int i7;
                                        StringBuilder sb;
                                        String str2;
                                        String string2;
                                        C0 c1;
                                        IIO0 iio0O0;
                                        boolean z2;
                                        C0036s0 c0036s0;
                                        String host;
                                        String string3;
                                        Object systemService;
                                        ?? r9;
                                        ?? linkProperties;
                                        List listIlIlO0;
                                        List list2;
                                        List<InetAddress> dnsServers;
                                        Network activeNetwork;
                                        H0 h1 = h0;
                                        C0034r0 c0034r1 = c0034r0;
                                        IlII ilII2 = ilIIIl;
                                        IIlO0I iIlO0I = iIlO0;
                                        lI0OIl li0oil3 = li0oil2;
                                        AbstractC0000a.OO0(h1, "this$0");
                                        AbstractC0000a.OO0(c0034r1, "$gen");
                                        AbstractC0000a.OO0(ilII2, "$params");
                                        AbstractC0000a.OO0(iIlO0I, "$onExit");
                                        if (h1.IlI.get() != c0034r1.Il) {
                                            synchronized (h1.OO) {
                                                if (h1.IIl == c0034r1.Il) {
                                                    h1.IIl = 0L;
                                                }
                                            }
                                            return;
                                        }
                                        OO0OO0 oo0oo0 = new OO0OO0(h1.Il);
                                        JSONObject jSONObjectPut = new JSONObject().put("app_version", "3.0.12").put("app_version_code", 86);
                                        C0016i c0016i = C0016i.Il;
                                        JSONObject jSONObjectPut2 = jSONObjectPut.put("device_model", C0016i.IIl()).put("android_ver", C0016i.IlI()).put("abi", C0016i.Ill());
                                        ilII2.Il.Il.getClass();
                                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("mode", "career").put("resume_from", ilII2.IlI).put("matches", ilII2.Il.lI);
                                        AbstractC0000a.O0O(jSONObjectPut3, "put(...)");
                                        oo0oo0.II("launch_requested", jSONObjectPut3, true);
                                        C0016i.OO(h1.Il);
                                        File file = new File(h1.Il.getApplicationInfo().nativeLibraryDir, "libgoat_core.so");
                                        if (file.isFile()) {
                                            try {
                                                strLl = AbstractC0000a.ll(file);
                                                JSONObject jSONObjectPut4 = new JSONObject().put("sha256", strLl).put("bytes", file.length());
                                                AbstractC0000a.O0O(jSONObjectPut4, "put(...)");
                                                oo0oo0.II("core_build", jSONObjectPut4, false);
                                            } catch (Exception e) {
                                                oo0oo0.lI("core_hash_read_failed", e);
                                                strLl = "";
                                            }
                                            String str3 = strLl;
                                            ConcurrentHashMap concurrentHashMap = llI.Il;
                                            Context context = h1.Il;
                                            AbstractC0000a.OO0(context, "context");
                                            OOlIO0l oOlIO0lLII = llI.lII(context);
                                            if (oOlIO0lLII != null) {
                                                r2 = 0;
                                            } else {
                                                try {
                                                    File canonicalFile = new File(context.getApplicationInfo().nativeLibraryDir).getCanonicalFile();
                                                    try {
                                                        File canonicalFile2 = file.getCanonicalFile();
                                                        if (AbstractC0000a.lI(canonicalFile2.getName(), "libgoat_core.so") && AbstractC0000a.lI(canonicalFile2.getParentFile(), canonicalFile)) {
                                                            byte[][] bArr = AbstractC0000a.IIl;
                                                            byte[][] bArr2 = AbstractC0000a.llI;
                                                            byte[] bArrIll = llI.Ill(AbstractC0000a.Ill, AbstractC0000a.lII);
                                                            if (bArrIll == null || bArrIll.length != 16) {
                                                                arrayList = null;
                                                                break;
                                                            }
                                                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                            byte[] bytes = "goat-core-v1|".getBytes(llO0.Il);
                                                            AbstractC0000a.O0O(bytes, "getBytes(...)");
                                                            messageDigest.update(bytes);
                                                            int i8 = 4;
                                                            arrayList = new ArrayList(4);
                                                            int i9 = 0;
                                                            while (true) {
                                                                if (i9 >= i8) {
                                                                    byte[] bArrDigest = messageDigest.digest();
                                                                    AbstractC0000a.O0O(bArrDigest, "digest(...)");
                                                                    byte[] bArrCopyOf = Arrays.copyOf(bArrDigest, 16);
                                                                    AbstractC0000a.O0O(bArrCopyOf, "copyOf(...)");
                                                                    if (llI.II(bArrCopyOf, bArrIll)) {
                                                                        break;
                                                                    } else {
                                                                        break;
                                                                    }
                                                                }
                                                                byte[][] bArr3 = bArr;
                                                                byte[] bArrIll2 = llI.Ill(bArr[i9], bArr2[i9]);
                                                                if (bArrIll2 != null) {
                                                                    byte[][] bArr4 = bArr2;
                                                                    if (bArrIll2.length == 32) {
                                                                        messageDigest.update(bArrIll2);
                                                                        arrayList.add(bArrIll2);
                                                                        i9++;
                                                                        bArr = bArr3;
                                                                        bArr2 = bArr4;
                                                                        i8 = 4;
                                                                    }
                                                                }
                                                                arrayList = null;
                                                                break;
                                                            }
                                                            if (arrayList == null) {
                                                                oOlIO0lLII = new OOlIO0l("apk_core_hash_config_missing", "Cấu hình toàn vẹn tệp thực thi bị hỏng — vui lòng cài lại bản chính thức");
                                                                r2 = 0;
                                                            } else if (arrayList.isEmpty()) {
                                                                r2 = 0;
                                                                oOlIO0lLII = null;
                                                            } else {
                                                                try {
                                                                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                                    FileInputStream fileInputStream = new FileInputStream(canonicalFile2);
                                                                    c = 32768;
                                                                    try {
                                                                        try {
                                                                            byte[] bArr5 = new byte[32768];
                                                                            while (true) {
                                                                                int i10 = fileInputStream.read(bArr5);
                                                                                if (i10 <= 0) {
                                                                                    break;
                                                                                }
                                                                                try {
                                                                                    messageDigest2.update(bArr5, 0, i10);
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                    c = 0;
                                                                                    try {
                                                                                        throw th;
                                                                                    } catch (Throwable th3) {
                                                                                        AbstractC0000a.IIll(fileInputStream, th);
                                                                                        throw th3;
                                                                                    }
                                                                                }
                                                                            }
                                                                            r2 = 0;
                                                                            r2 = 0;
                                                                            AbstractC0000a.IIll(fileInputStream, null);
                                                                            byte[] bArrDigest2 = messageDigest2.digest();
                                                                            AbstractC0000a.O0O(bArrDigest2, "digest(...)");
                                                                            if (arrayList.isEmpty()) {
                                                                                oOlIO0lLII = new OOlIO0l("apk_core_integrity_failed", "Phát hiện tệp thực thi lõi đã bị chỉnh sửa — vui lòng tải bản GOAT chính thức");
                                                                                break;
                                                                            }
                                                                            Iterator it = arrayList.iterator();
                                                                            while (true) {
                                                                                if (it.hasNext()) {
                                                                                    if (llI.II(bArrDigest2, (byte[]) it.next())) {
                                                                                        oOlIO0lLII = null;
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    oOlIO0lLII = new OOlIO0l("apk_core_integrity_failed", "Phát hiện tệp thực thi lõi đã bị chỉnh sửa — vui lòng tải bản GOAT chính thức");
                                                                                    break;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            c = 0;
                                                                            th = th4;
                                                                        }
                                                                    } catch (Throwable unused) {
                                                                        oOlIO0lLII = new OOlIO0l("apk_core_unreadable", "Không đọc được tệp thực thi lõi để kiểm tra toàn vẹn");
                                                                        r2 = c;
                                                                        if (oOlIO0lLII == null) {
                                                                            JSONObject jSONObjectPut6 = new JSONObject().put("reason", oOlIO0lLII.Il).put("message", oOlIO0lLII.lI);
                                                                            AbstractC0000a.O0O(jSONObjectPut6, "put(...)");
                                                                            oo0oo0.II("launch_integrity_failed", jSONObjectPut6, true);
                                                                            synchronized (h1.OO) {
                                                                                if (h1.IIl == c0034r1.Il) {
                                                                                    h1.IIl = 0L;
                                                                                }
                                                                                if (h1.IlI.get() == c0034r1.Il) {
                                                                                    return;
                                                                                }
                                                                                h1.f9O0.lI(lI0O.O0(h1.Il, true, new OOlIlIl(oOlIO0lLII, 1)));
                                                                                C0016i c0016i6 = C0016i.Il;
                                                                                C0016i.lIlIl(h1.Il, "security", oOlIO0lLII.Il, oOlIO0lLII.lI, null, 0, null, null, null, null, 4064);
                                                                                i7 = -2;
                                                                            }
                                                                        } else {
                                                                            c0024m = new C0024m();
                                                                            c0024m.add(file.getAbsolutePath());
                                                                            c0024m.add("-matches");
                                                                            c0024m.add(String.valueOf(AbstractC0000a.lIll(ilII2.Il.lI, 1, 100)));
                                                                            int i11 = ilII2.IlI;
                                                                            iLIll3 = AbstractC0000a.lIll(ilII2.Il.lI, 1, 100) - 1;
                                                                            if (iLIll3 < 0) {
                                                                                iLIll3 = 0;
                                                                            }
                                                                            iLIll4 = AbstractC0000a.lIll(i11, 0, iLIll3);
                                                                            if (iLIll4 > 0) {
                                                                                c0024m.add("-start-completed");
                                                                                c0024m.add(String.valueOf(iLIll4));
                                                                            }
                                                                            c0024m.add("-mode");
                                                                            ilII2.Il.Il.getClass();
                                                                            c0024m.add("career");
                                                                            c0024m.add("-rotation");
                                                                            c0024m.add(String.valueOf(ilII2.Il.II));
                                                                            c0024m.add("-key");
                                                                            c0024m.add(ilII2.II);
                                                                            c0024m.add("-device-id");
                                                                            c0024m.add(ilII2.ll);
                                                                            c0024m.add("-hw-fp");
                                                                            c0024m.add(ilII2.f13O0);
                                                                            if (ilII2.OO) {
                                                                                c0024m.add("-is-emulator");
                                                                            }
                                                                            c0024m.add("-app-ver");
                                                                            c0024m.add("3.0.12");
                                                                            c0024m.add("-android-ver");
                                                                            C0016i c0016i5 = C0016i.Il;
                                                                            c0024m.add(C0016i.IlI());
                                                                            c0024m.add("-device-model");
                                                                            c0024m.add(C0016i.IIl());
                                                                            string = X0.llO0IlI(f1.llIIO0(f1.llIIO0(ilII2.Il.IlI, "\r", " ", false), "\n", ",", false)).toString();
                                                                            if (string.length() > 0) {
                                                                                c0024m.add("-transfer-search");
                                                                                c0024m.add(string);
                                                                            }
                                                                            C0024m c0024mO1 = AbstractC0000a.O0(c0024m);
                                                                            str = ilII2.lI;
                                                                            lillil = lIllIl.Il;
                                                                            linkedHashMap = new LinkedHashMap();
                                                                            try {
                                                                                systemService = h1.Il.getSystemService("connectivity");
                                                                                if (systemService instanceof ConnectivityManager) {
                                                                                    r9 = (ConnectivityManager) systemService;
                                                                                } else {
                                                                                    r9 = r2;
                                                                                }
                                                                                if (r9 != 0) {
                                                                                    linkProperties = r2;
                                                                                } else {
                                                                                    linkProperties = r2;
                                                                                }
                                                                                if (linkProperties != 0) {
                                                                                    listIlIlO0 = null;
                                                                                } else {
                                                                                    listIlIlO0 = null;
                                                                                }
                                                                                if (listIlIlO0 == null) {
                                                                                    list2 = lillil;
                                                                                } else {
                                                                                    list2 = listIlIlO0;
                                                                                }
                                                                                if (!list2.isEmpty()) {
                                                                                    linkedHashMap.put("DLS_SYSTEM_DNS", O0Il.OOlIO0(list2, ",", null, null, null, 62));
                                                                                }
                                                                            } catch (Throwable unused2) {
                                                                            }
                                                                            if (f1.lIlIO0(str)) {
                                                                                str = "https://goatdls.duckdns.org";
                                                                            }
                                                                            try {
                                                                                host = new URI(str).getHost();
                                                                                if (host != null) {
                                                                                    lowerCase = null;
                                                                                } else {
                                                                                    lowerCase = null;
                                                                                }
                                                                            } catch (Throwable unused3) {
                                                                            }
                                                                            if (lowerCase != null) {
                                                                                c0036s0 = new C0036s0(false);
                                                                                c0036s0.lI = lillil;
                                                                                try {
                                                                                    AbstractC0000a.IIlO0l(true, "goat-dns-hint", new llIlIlI(c0036s0, lowerCase), 20).join(1500L);
                                                                                } catch (InterruptedException unused4) {
                                                                                    Thread.currentThread().interrupt();
                                                                                }
                                                                                if (!((Collection) c0036s0.lI).isEmpty()) {
                                                                                    linkedHashMap.put("DLS_DNS_HINTS", lowerCase + "=" + O0Il.OOlIO0((Iterable) c0036s0.lI, ",", null, null, null, 62));
                                                                                }
                                                                            }
                                                                            try {
                                                                                String strOOlIO1 = O0Il.OOlIO0(O0Il.lIlIO0(c0024mO1, 1), " ", null, null, O0O.IlO0, 30);
                                                                                sb = new StringBuilder();
                                                                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                                                    String str7 = (String) entry.getKey();
                                                                                    String str8 = (String) entry.getValue();
                                                                                    sb.append(' ');
                                                                                    List list6 = H0.llII;
                                                                                    sb.append(AbstractC0000a.lIlIlI(str7));
                                                                                    sb.append('=');
                                                                                    sb.append(AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str8)));
                                                                                }
                                                                                str2 = h1.Il.getApplicationInfo().sourceDir;
                                                                                if (str2 == null) {
                                                                                    str2 = "";
                                                                                }
                                                                                string2 = X0.llO0IlI(str2).toString();
                                                                                if (string2.length() > 0) {
                                                                                    sb.append(" GOAT_APK_PATH=");
                                                                                    List list7 = H0.llII;
                                                                                    sb.append(AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(string2)));
                                                                                }
                                                                                sb.append(" GOAT_SVC_PID=");
                                                                                sb.append(Process.myPid());
                                                                                String string6 = sb.toString();
                                                                                AbstractC0000a.O0O(string6, "toString(...)");
                                                                                String strLI2 = h1.lI();
                                                                                D0 d1 = new D0(file, str3, strLI2, string6, strOOlIO1);
                                                                                List list8 = H0.llII;
                                                                                String str9 = oo0oo0.Il;
                                                                                String absolutePath2 = file.getAbsolutePath();
                                                                                AbstractC0000a.O0O(absolutePath2, "getAbsolutePath(...)");
                                                                                String strLIl2 = AbstractC0000a.lIl(str9, strLI2, string6, absolutePath2, strOOlIO1, str3, Process.myPid(), true);
                                                                                Process processIIll2 = C0050z0.IIll();
                                                                                try {
                                                                                    OutputStream outputStream2 = processIIll2.getOutputStream();
                                                                                    byte[] bytes3 = (strLIl2 + "\n").getBytes(llO0.Il);
                                                                                    AbstractC0000a.O0O(bytes3, "getBytes(...)");
                                                                                    outputStream2.write(bytes3);
                                                                                    processIIll2.getOutputStream().flush();
                                                                                } catch (IOException unused5) {
                                                                                }
                                                                                c1 = new C0(c0034r1.Il, processIIll2, new BufferedWriter(new OutputStreamWriter(processIIll2.getOutputStream(), llO0.Il)), iIlO0I, oo0oo0, ilII2.II, d1, null, 0L, 0L, null, -512);
                                                                                synchronized (h1.OO) {
                                                                                    try {
                                                                                        if (h1.IIl == c0034r1.Il) {
                                                                                            h1.IIl = 0L;
                                                                                        }
                                                                                        if (h1.IlI.get() != c0034r1.Il) {
                                                                                            c1.OO0O = true;
                                                                                            iio0O0 = null;
                                                                                            z2 = true;
                                                                                        } else {
                                                                                            h1.lIl = c1;
                                                                                            iio0O0 = lI0O.O0(h1.Il, true, O0O.OO0O);
                                                                                            z2 = false;
                                                                                        }
                                                                                        if (z2) {
                                                                                            h1.O0OO(c1, -1L);
                                                                                            return;
                                                                                        }
                                                                                        if (li0oil3 != null) {
                                                                                            try {
                                                                                                li0oil3.Il();
                                                                                            } catch (Throwable unused6) {
                                                                                            }
                                                                                        }
                                                                                        if (iio0O0 != null) {
                                                                                            h1.f9O0.lI(iio0O0);
                                                                                        }
                                                                                        h1.OO0O(true);
                                                                                        AbstractC0000a.IIlO0l(false, "goat-native-" + c0034r1.Il, new llIlIlI(h1, c1, 8), 21);
                                                                                        return;
                                                                                    } catch (Throwable th5) {
                                                                                        throw th5;
                                                                                    }
                                                                                }
                                                                            } catch (IOException e2) {
                                                                                oo0oo0.lI("process_launch_failed", e2);
                                                                                synchronized (h1.OO) {
                                                                                    if (h1.IIl == c0034r1.Il) {
                                                                                        h1.IIl = 0L;
                                                                                    }
                                                                                    if (h1.IlI.get() != c0034r1.Il) {
                                                                                        return;
                                                                                    }
                                                                                    h1.f9O0.lI(lI0O.O0(h1.Il, true, new Il(3, e2)));
                                                                                    C0016i c0016i4 = C0016i.Il;
                                                                                    C0016i.lIlIl(h1.Il, "bot_stop", "process_launch_failed", "Không khởi chạy được lõi bot: " + e2.getClass().getSimpleName() + ": " + e2.getMessage(), null, 0, null, new JSONObject().put("run_id", oo0oo0.Il).put("certainty", "confirmed").put("summary", "Lệnh khởi chạy tiến trình thất bại").put("evidence", new JSONObject().put("exception_type", e2.getClass().getName()).put("stack_trace", X0.lI0OlIl(AbstractC0000a.IlO0Il(e2), 3000))), null, ilII2.II, 1504);
                                                                                    i7 = -1;
                                                                                }
                                                                            }
                                                                        }
                                                                        iIlO0I.lI(i7);
                                                                    }
                                                                } catch (Throwable unused7) {
                                                                    c = 0;
                                                                }
                                                            }
                                                        } else {
                                                            r2 = 0;
                                                            oOlIO0lLII = new OOlIO0l("apk_core_bad_path", "Đường dẫn tệp thực thi lõi không hợp lệ");
                                                        }
                                                    } catch (Throwable unused8) {
                                                        r2 = 0;
                                                        oOlIO0lLII = new OOlIO0l("apk_core_path_unreadable", "Không xác minh được đường dẫn tệp thực thi");
                                                    }
                                                } catch (Throwable unused9) {
                                                    r2 = 0;
                                                    oOlIO0lLII = new OOlIO0l("apk_core_dir_unreadable", "Không xác minh được thư mục thực thi ứng dụng");
                                                }
                                            }
                                            if (oOlIO0lLII == null) {
                                                c0024m = new C0024m();
                                                c0024m.add(file.getAbsolutePath());
                                                c0024m.add("-matches");
                                                c0024m.add(String.valueOf(AbstractC0000a.lIll(ilII2.Il.lI, 1, 100)));
                                                int i12 = ilII2.IlI;
                                                iLIll3 = AbstractC0000a.lIll(ilII2.Il.lI, 1, 100) - 1;
                                                if (iLIll3 < 0) {
                                                    iLIll3 = 0;
                                                }
                                                iLIll4 = AbstractC0000a.lIll(i12, 0, iLIll3);
                                                if (iLIll4 > 0) {
                                                    c0024m.add("-start-completed");
                                                    c0024m.add(String.valueOf(iLIll4));
                                                }
                                                c0024m.add("-mode");
                                                ilII2.Il.Il.getClass();
                                                c0024m.add("career");
                                                c0024m.add("-rotation");
                                                c0024m.add(String.valueOf(ilII2.Il.II));
                                                c0024m.add("-key");
                                                c0024m.add(ilII2.II);
                                                c0024m.add("-device-id");
                                                c0024m.add(ilII2.ll);
                                                c0024m.add("-hw-fp");
                                                c0024m.add(ilII2.f13O0);
                                                if (ilII2.OO) {
                                                    c0024m.add("-is-emulator");
                                                }
                                                c0024m.add("-app-ver");
                                                c0024m.add("3.0.12");
                                                c0024m.add("-android-ver");
                                                C0016i c0016i7 = C0016i.Il;
                                                c0024m.add(C0016i.IlI());
                                                c0024m.add("-device-model");
                                                c0024m.add(C0016i.IIl());
                                                string = X0.llO0IlI(f1.llIIO0(f1.llIIO0(ilII2.Il.IlI, "\r", " ", false), "\n", ",", false)).toString();
                                                if (string.length() > 0) {
                                                    c0024m.add("-transfer-search");
                                                    c0024m.add(string);
                                                }
                                                C0024m c0024mO2 = AbstractC0000a.O0(c0024m);
                                                str = ilII2.lI;
                                                lillil = lIllIl.Il;
                                                linkedHashMap = new LinkedHashMap();
                                                systemService = h1.Il.getSystemService("connectivity");
                                                if (systemService instanceof ConnectivityManager) {
                                                    r9 = (ConnectivityManager) systemService;
                                                } else {
                                                    r9 = r2;
                                                }
                                                if (r9 != 0 || (activeNetwork = r9.getActiveNetwork()) == null) {
                                                    linkProperties = r2;
                                                } else {
                                                    linkProperties = r9.getLinkProperties(activeNetwork);
                                                }
                                                if (linkProperties != 0 || (dnsServers = linkProperties.getDnsServers()) == null) {
                                                    listIlIlO0 = null;
                                                } else {
                                                    ArrayList arrayList2 = new ArrayList();
                                                    for (InetAddress inetAddress : dnsServers) {
                                                        String hostAddress = inetAddress.getHostAddress();
                                                        String string5 = hostAddress != null ? X0.llO0IlI(X0.IlO0IlI(hostAddress, '%')).toString() : null;
                                                        if (string5 == null || string5.length() == 0 || inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) {
                                                            string5 = null;
                                                        }
                                                        if (string5 != null) {
                                                            arrayList2.add(string5);
                                                        }
                                                    }
                                                    listIlIlO0 = O0Il.IlIlO0(arrayList2);
                                                }
                                                if (listIlIlO0 == null) {
                                                    list2 = lillil;
                                                } else {
                                                    list2 = listIlIlO0;
                                                }
                                                if (!list2.isEmpty()) {
                                                    linkedHashMap.put("DLS_SYSTEM_DNS", O0Il.OOlIO0(list2, ",", null, null, null, 62));
                                                }
                                                if (f1.lIlIO0(str)) {
                                                    str = "https://goatdls.duckdns.org";
                                                }
                                                host = new URI(str).getHost();
                                                if (host != null || (string3 = X0.llO0IlI(host).toString()) == null) {
                                                    lowerCase = null;
                                                } else {
                                                    lowerCase = string3.toLowerCase(Locale.ROOT);
                                                    AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                                                }
                                                if (lowerCase != null && lowerCase.length() != 0) {
                                                    c0036s0 = new C0036s0(false);
                                                    c0036s0.lI = lillil;
                                                    AbstractC0000a.IIlO0l(true, "goat-dns-hint", new llIlIlI(c0036s0, lowerCase), 20).join(1500L);
                                                    if (!((Collection) c0036s0.lI).isEmpty()) {
                                                        linkedHashMap.put("DLS_DNS_HINTS", lowerCase + "=" + O0Il.OOlIO0((Iterable) c0036s0.lI, ",", null, null, null, 62));
                                                    }
                                                }
                                                String strOOlIO2 = O0Il.OOlIO0(O0Il.lIlIO0(c0024mO2, 1), " ", null, null, O0O.IlO0, 30);
                                                sb = new StringBuilder();
                                                while (r1.hasNext()) {
                                                    String str10 = (String) entry.getKey();
                                                    String str11 = (String) entry.getValue();
                                                    sb.append(' ');
                                                    List list9 = H0.llII;
                                                    sb.append(AbstractC0000a.lIlIlI(str10));
                                                    sb.append('=');
                                                    sb.append(AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str11)));
                                                }
                                                str2 = h1.Il.getApplicationInfo().sourceDir;
                                                if (str2 == null) {
                                                    str2 = "";
                                                }
                                                string2 = X0.llO0IlI(str2).toString();
                                                if (string2.length() > 0) {
                                                    sb.append(" GOAT_APK_PATH=");
                                                    List list10 = H0.llII;
                                                    sb.append(AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(string2)));
                                                }
                                                sb.append(" GOAT_SVC_PID=");
                                                sb.append(Process.myPid());
                                                String string7 = sb.toString();
                                                AbstractC0000a.O0O(string7, "toString(...)");
                                                String strLI3 = h1.lI();
                                                D0 d2 = new D0(file, str3, strLI3, string7, strOOlIO2);
                                                List list11 = H0.llII;
                                                String str12 = oo0oo0.Il;
                                                String absolutePath3 = file.getAbsolutePath();
                                                AbstractC0000a.O0O(absolutePath3, "getAbsolutePath(...)");
                                                String strLIl3 = AbstractC0000a.lIl(str12, strLI3, string7, absolutePath3, strOOlIO2, str3, Process.myPid(), true);
                                                Process processIIll3 = C0050z0.IIll();
                                                OutputStream outputStream3 = processIIll3.getOutputStream();
                                                byte[] bytes4 = (strLIl3 + "\n").getBytes(llO0.Il);
                                                AbstractC0000a.O0O(bytes4, "getBytes(...)");
                                                outputStream3.write(bytes4);
                                                processIIll3.getOutputStream().flush();
                                                c1 = new C0(c0034r1.Il, processIIll3, new BufferedWriter(new OutputStreamWriter(processIIll3.getOutputStream(), llO0.Il)), iIlO0I, oo0oo0, ilII2.II, d2, null, 0L, 0L, null, -512);
                                                synchronized (h1.OO) {
                                                    if (h1.IIl == c0034r1.Il) {
                                                        h1.IIl = 0L;
                                                    }
                                                    if (h1.IlI.get() != c0034r1.Il) {
                                                        c1.OO0O = true;
                                                        iio0O0 = null;
                                                        z2 = true;
                                                    } else {
                                                        h1.lIl = c1;
                                                        iio0O0 = lI0O.O0(h1.Il, true, O0O.OO0O);
                                                        z2 = false;
                                                    }
                                                }
                                                if (z2) {
                                                    h1.O0OO(c1, -1L);
                                                    return;
                                                }
                                                if (li0oil3 != null) {
                                                    li0oil3.Il();
                                                }
                                                if (iio0O0 != null) {
                                                    h1.f9O0.lI(iio0O0);
                                                }
                                                h1.OO0O(true);
                                                AbstractC0000a.IIlO0l(false, "goat-native-" + c0034r1.Il, new llIlIlI(h1, c1, 8), 21);
                                                return;
                                            }
                                            JSONObject jSONObjectPut7 = new JSONObject().put("reason", oOlIO0lLII.Il).put("message", oOlIO0lLII.lI);
                                            AbstractC0000a.O0O(jSONObjectPut7, "put(...)");
                                            oo0oo0.II("launch_integrity_failed", jSONObjectPut7, true);
                                            synchronized (h1.OO) {
                                                if (h1.IIl == c0034r1.Il) {
                                                    h1.IIl = 0L;
                                                }
                                            }
                                            if (h1.IlI.get() == c0034r1.Il) {
                                                return;
                                            }
                                            h1.f9O0.lI(lI0O.O0(h1.Il, true, new OOlIlIl(oOlIO0lLII, 1)));
                                            C0016i c0016i8 = C0016i.Il;
                                            C0016i.lIlIl(h1.Il, "security", oOlIO0lLII.Il, oOlIO0lLII.lI, null, 0, null, null, null, null, 4064);
                                            i7 = -2;
                                        } else {
                                            JSONObject jSONObjectPut8 = new JSONObject().put("path", file.getAbsolutePath());
                                            AbstractC0000a.O0O(jSONObjectPut8, "put(...)");
                                            oo0oo0.II("launch_binary_missing", jSONObjectPut8, true);
                                            synchronized (h1.OO) {
                                                if (h1.IIl == c0034r1.Il) {
                                                    h1.IIl = 0L;
                                                }
                                            }
                                            if (h1.IlI.get() != c0034r1.Il) {
                                                return;
                                            }
                                            h1.f9O0.lI(lI0O.O0(h1.Il, true, O0O.O0OO));
                                            i7 = -1;
                                        }
                                        iIlO0I.lI(i7);
                                    }
                                });
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
            case 1:
                int i7 = GoatForegroundService.lI0O;
                GoatForegroundService goatForegroundService2 = (GoatForegroundService) this.lI;
                AbstractC0000a.OO0(goatForegroundService2, "this$0");
                Throwable th2 = (Throwable) this.ll;
                AbstractC0000a.OO0(th2, "$t");
                if (goatForegroundService2.lI.get() != this.II) {
                    return;
                }
                goatForegroundService2.lII = false;
                goatForegroundService2.O00 = 0L;
                goatForegroundService2.lII();
                goatForegroundService2.Il(lI0O.O0(goatForegroundService2, true, new llIlIlI("Lỗi khởi động: ".concat(th2.getClass().getSimpleName()), th2, i3)));
                if (goatForegroundService2.lIl) {
                    return;
                }
                goatForegroundService2.stopForeground(1);
                goatForegroundService2.stopSelf();
                return;
            case 2:
                int i8 = MainActivity.IlIlIlI;
                MainActivity mainActivity = (MainActivity) this.lI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                String str = (String) this.ll;
                AbstractC0000a.OO0(str, "$savedKey");
                mainActivity.IlII.post(new OO0OO0O(mainActivity, this.II, C0016i.Il.Il(mainActivity, str, true), 3));
                return;
            case 3:
                int i9 = MainActivity.IlIlIlI;
                MainActivity mainActivity2 = (MainActivity) this.lI;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                C0006d c0006d = (C0006d) this.ll;
                AbstractC0000a.OO0(c0006d, "$res");
                mainActivity2.llIIl = false;
                if (mainActivity2.isFinishing() || mainActivity2.isDestroyed()) {
                    return;
                }
                if (this.II != mainActivity2.O0O0O) {
                    return;
                }
                if (c0006d.Il) {
                    boolean z2 = mainActivity2.O0O0.Il;
                    C0016i c0016i = C0016i.Il;
                    mainActivity2.O0O0 = C0016i.O0O(mainActivity2);
                    if (z2) {
                        mainActivity2.IlII();
                    } else {
                        mainActivity2.O0O0();
                    }
                    MainActivity.O0O0O(mainActivity2);
                    return;
                }
                boolean z3 = c0006d.IlI;
                String str2 = c0006d.lI;
                if (!z3) {
                    C0016i c0016i2 = C0016i.Il;
                    if (!C0016i.IlII(str2)) {
                        return;
                    }
                }
                mainActivity2.OO(str2, false);
                return;
            default:
                int i10 = MainActivity.IlIlIlI;
                String str3 = "";
                final MainActivity mainActivity3 = (MainActivity) this.lI;
                AbstractC0000a.OO0(mainActivity3, "this$0");
                Runnable runnable = (Runnable) this.ll;
                AbstractC0000a.OO0(runnable, "$watchdog");
                try {
                    C0050z0 c0050z0 = C0050z0.Il;
                    j0 = C0050z0.O0O(mainActivity3);
                } catch (Throwable th3) {
                    RootStatus rootStatus = RootStatus.NO_ROOT_BINARY;
                    String simpleName = th3.getClass().getSimpleName();
                    String message = th3.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    j0 = new J0(rootStatus, "root_probe_err=" + simpleName + ":" + X0.lI0OlIl(message, 120));
                }
                RootStatus rootStatus2 = RootStatus.GRANTED;
                RootStatus rootStatus3 = j0.Il;
                if ((rootStatus3 == rootStatus2) || rootStatus3 != RootStatus.NO_ROOT_BINARY) {
                    z = false;
                } else {
                    C0050z0 c0050z1 = C0050z0.Il;
                    C0050z0.O0(mainActivity3);
                    if (C0050z0.lI() == null && !C0050z0.OO() && !AbstractC0000a.lI(C0050z0.lII("init.svc.xu_daemon"), "running") && C0050z0.lII("ro.boot.armcloud_server_addr").length() <= 0) {
                        try {
                            File file = new File("/proc/self/mounts");
                            if (file.canRead()) {
                                FileInputStream fileInputStream = new FileInputStream(file);
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                                    byte[] bArr = new byte[4096];
                                    int i11 = 0;
                                    while (i11 < 65536 && (i2 = fileInputStream.read(bArr, 0, Math.min(4096, 65536 - i11))) > 0) {
                                        byteArrayOutputStream.write(bArr, 0, i2);
                                        i11 += i2;
                                    }
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    AbstractC0000a.O0O(byteArray, "toByteArray(...)");
                                    String str4 = new String(byteArray, llO0.Il);
                                    AbstractC0000a.IIll(fileInputStream, null);
                                    str3 = str4;
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        AbstractC0000a.IIll(fileInputStream, th4);
                                        throw th5;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        if (!X0.IlIlII(str3, "tmpfs /system/bin ", false) && !X0.IlIlII(str3, " /system/bin tmpfs ", false) && !X0.IlIlII(str3, "/mnt/bin_tmpfs", false)) {
                            z = false;
                        }
                    }
                    z = true;
                }
                Handler handler = mainActivity3.IlII;
                final long j2 = this.II;
                final D d = (D) runnable;
                handler.post(new Runnable() { // from class: O0.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        String strConcat;
                        int i12 = MainActivity.IlIlIlI;
                        MainActivity mainActivity4 = mainActivity3;
                        AbstractC0000a.OO0(mainActivity4, "this$0");
                        Runnable runnable2 = d;
                        AbstractC0000a.OO0(runnable2, "$watchdog");
                        J0 j1 = j0;
                        AbstractC0000a.OO0(j1, "$res");
                        mainActivity4.IlII.removeCallbacks(runnable2);
                        if (mainActivity4.lIlIl != j2) {
                            return;
                        }
                        mainActivity4.IlIlI = false;
                        if (mainActivity4.isFinishing() || mainActivity4.isDestroyed()) {
                            return;
                        }
                        IIO0 iio0LI = lI0O.lI(mainActivity4);
                        if (iio0LI.Il && mainActivity4.llI()) {
                            mainActivity4.OO0O = iio0LI;
                            mainActivity4.IlII();
                            return;
                        }
                        RootStatus rootStatus4 = RootStatus.GRANTED;
                        RootStatus rootStatus5 = j1.Il;
                        if (rootStatus5 == rootStatus4) {
                            boolean zOO0O = mainActivity4.IIO0 ? mainActivity4.OO0O() : false;
                            if (mainActivity4.OO0O.Ill.f49O0 && Settings.canDrawOverlays(mainActivity4)) {
                                mainActivity4.O0Il = true;
                            }
                            int i13 = GoatForegroundService.lI0O;
                            if (!AbstractC0000a.lI0OlI(mainActivity4, mainActivity4.OO0O.Ill, true)) {
                                mainActivity4.IlII();
                                Toast.makeText(mainActivity4, "Hãy giữ app mở và bấm Bắt đầu lại", 0).show();
                                return;
                            } else {
                                if (zOO0O) {
                                    return;
                                }
                                mainActivity4.finish();
                                return;
                            }
                        }
                        if (z) {
                            if (mainActivity4.IIO0) {
                                mainActivity4.OO0O();
                            }
                            if (mainActivity4.OO0O.Ill.f49O0 && Settings.canDrawOverlays(mainActivity4)) {
                                mainActivity4.O0Il = true;
                            }
                            int i14 = GoatForegroundService.lI0O;
                            if (AbstractC0000a.lI0OlI(mainActivity4, mainActivity4.OO0O.Ill, false)) {
                                mainActivity4.OO0O = IIO0.Il(mainActivity4.OO0O, false, false, true, 0, 0, 0, 0, "Đang kiểm tra quyền Root...", null, null, null, null, null, 8059);
                                mainActivity4.IlII();
                                return;
                            }
                        }
                        mainActivity4.OO0O = lI0O.O0(mainActivity4, true, new lIllIlI(j1, 1));
                        C0016i c0016i3 = C0016i.Il;
                        int i15 = S.Il[rootStatus5.ordinal()];
                        if (i15 == 1) {
                            strConcat = "root_denied";
                        } else if (i15 == 2) {
                            strConcat = "root_timeout";
                        } else if (i15 != 3) {
                            String lowerCase = rootStatus5.name().toLowerCase(Locale.ROOT);
                            AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                            strConcat = "root_".concat(lowerCase);
                        } else {
                            strConcat = "root_missing";
                        }
                        String str5 = strConcat;
                        String strIl = j1.Il();
                        StringBuilder sb = new StringBuilder();
                        sb.append(strIl);
                        sb.append(" (");
                        String strII = Ill.II(sb, j1.lI, ")");
                        mainActivity4.OO0O.Ill.Il.getClass();
                        C0016i.lIlIl(mainActivity4, "root_uinput", str5, strII, "career", 0, null, null, null, null, 4032);
                        mainActivity4.IlII();
                        mainActivity4.IIllI(j1);
                    }
                });
                return;
        }
    }

    public /* synthetic */ OO0OO0O(MainActivity mainActivity, Object obj, long j, int i) {
        this.Il = i;
        this.lI = mainActivity;
        this.ll = obj;
        this.II = j;
    }
}
