package O0;

import android.app.AlertDialog;
import android.net.Uri;
import com.goat.app.ApkFileProvider;
import com.goat.app.MainActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: O0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final /* synthetic */ class RunnableC0037t implements Runnable {
    public final /* synthetic */ int Il;
    public final /* synthetic */ MainActivity lI;

    public /* synthetic */ RunnableC0037t(MainActivity mainActivity, int i) {
        this.Il = i;
        this.lI = mainActivity;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0312 A[PHI: r0 r2 r6 r16 r18 r19 r20
  0x0312: PHI (r0v30 'e' java.lang.Exception) = (r0v32 'e' java.lang.Exception), (r0v50 'e' java.lang.Exception) binds: [B:145:0x0346, B:132:0x02fc] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r2v9 java.net.HttpURLConnection) = (r2v11 java.net.HttpURLConnection), (r2v14 java.net.HttpURLConnection) binds: [B:145:0x0346, B:132:0x02fc] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r6v5 java.lang.String) = (r6v8 java.lang.String), (r6v17 java.lang.String) binds: [B:145:0x0346, B:132:0x02fc] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r16v2 java.util.Iterator) = (r16v4 java.util.Iterator), (r16v6 java.util.Iterator) binds: [B:145:0x0346, B:132:0x02fc] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r18v2 java.lang.String) = (r18v4 java.lang.String), (r18v15 java.lang.String) binds: [B:145:0x0346, B:132:0x02fc] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r19v2 java.lang.String) = (r19v4 java.lang.String), (r19v14 java.lang.String) binds: [B:145:0x0346, B:132:0x02fc] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r20v4 com.goat.app.MainActivity) = (r20v6 com.goat.app.MainActivity), (r20v13 com.goat.app.MainActivity) binds: [B:145:0x0346, B:132:0x02fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:206:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0153 A[Catch: all -> 0x0130, Exception -> 0x0134, LOOP:2: B:48:0x014d->B:50:0x0153, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0134, blocks: (B:39:0x0129, B:50:0x0153), top: B:191:0x0129 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x018e A[Catch: all -> 0x0182, Exception -> 0x0186, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0169, B:55:0x017b, B:64:0x0195, B:66:0x0199, B:68:0x019d, B:71:0x01aa, B:89:0x01cd, B:92:0x01d8, B:94:0x01e3, B:97:0x01f0, B:106:0x0221, B:108:0x028b, B:121:0x02c8, B:126:0x02d5, B:111:0x02b2, B:132:0x02fc, B:91:0x01d3, B:80:0x01b8, B:81:0x01bb, B:61:0x018e), top: B:180:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        lII lii;
        String message;
        HttpURLConnection httpURLConnection;
        Iterator it;
        String str;
        HttpURLConnection httpURLConnectionIlI;
        int responseCode;
        InputStream errorStream;
        InputStream inputStream;
        BufferedReader bufferedReader;
        String strIIlO0;
        JSONObject jSONObject;
        String str2;
        boolean z = false;
        boolean z2 = true;
        switch (this.Il) {
            case 0:
                int i = MainActivity.IlIlIlI;
                MainActivity mainActivity = this.lI;
                AbstractC0000a.OO0(mainActivity, "this$0");
                if (mainActivity.isFinishing() || mainActivity.isDestroyed() || mainActivity.IIllI || mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                    return;
                }
                mainActivity.IIllI = true;
                new AlertDialog.Builder(mainActivity).setTitle("Chưa kết nối với Windows").setMessage("Hãy mở GOAT PC trên máy tính Windows trước khi bấm Bắt đầu:\n\n1. Mở file GOAT-PC.exe (hoặc Chay_GOAT.bat) trên Windows và để cửa sổ chạy ngầm.\n2. Với MuMu Player: hỗ trợ chạy đa tab không cần bật ADB.\n3. Với LDPlayer: đảm bảo đã bật ADB Debugging trong Cài đặt -> Khác.\n4. Quay lại app GOAT PC và bấm Thử lại.").setPositiveButton("Thử lại", new DialogInterfaceOnClickListenerC0035s(mainActivity, 0)).setNegativeButton("Đóng", new DialogInterfaceOnClickListenerC0035s(mainActivity, 1)).setOnDismissListener(new DialogInterfaceOnDismissListenerC0030p(mainActivity, 1)).show();
                return;
            case 1:
                MainActivity mainActivity2 = this.lI;
                int i2 = MainActivity.IlIlIlI;
                AbstractC0000a.OO0(mainActivity2, "this$0");
                try {
                    File fileIlO0l = AbstractC0000a.IlO0l(mainActivity2);
                    int i3 = ApkFileProvider.Il;
                    mainActivity2.IlII.post(new IlO0IlI(AbstractC0000a.IIO0(mainActivity2, fileIlO0l), mainActivity2, 3));
                    return;
                } catch (Exception e) {
                    C0036s0 c0036s0 = OO0OO0.IlI;
                    OO0OO0 oo0oo0 = OO0OO0.lIl;
                    if (oo0oo0 != null) {
                        oo0oo0.lI("diagnostic_export_failed", e);
                    }
                    mainActivity2.IlII.post(new IlO0IlI(mainActivity2, e, 4));
                    return;
                }
            case 2:
                int i4 = MainActivity.IlIlIlI;
                MainActivity mainActivity3 = this.lI;
                AbstractC0000a.OO0(mainActivity3, "this$0");
                String str3 = "/download";
                String str4 = "GET";
                C0016i c0016i = C0016i.Il;
                List listO0O0O = AbstractC0000a.O0O0O(C0016i.OO);
                String packageName = mainActivity3.getPackageName();
                String string = X0.llO0IlI(C0016i.lII(mainActivity3)).toString();
                Locale locale = Locale.US;
                AbstractC0000a.O0O(locale, "US");
                String upperCase = string.toUpperCase(locale);
                AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
                Iterator it2 = listO0O0O.iterator();
                Exception e2 = null;
                while (true) {
                    if (it2.hasNext()) {
                        String str5 = (String) it2.next();
                        if (f1.O0IlO0(str5, "https://", z2)) {
                            ?? r14 = z;
                            while (true) {
                                if (r14 < 2) {
                                    try {
                                        try {
                                            it = it2;
                                            try {
                                                String str6 = "/api/app/version?pkg=" + Uri.encode(packageName) + "&edition=" + Uri.encode("root") + "&manual=1";
                                                try {
                                                    httpURLConnectionIlI = llI.IlI(new URL(X0.O0IlIlI(str5, '/') + str6));
                                                    httpURLConnectionIlI.setRequestMethod(str4);
                                                    httpURLConnectionIlI.setConnectTimeout(3000);
                                                    httpURLConnectionIlI.setReadTimeout(8000);
                                                    httpURLConnectionIlI.setRequestProperty("Accept", "application/json");
                                                    httpURLConnectionIlI.setRequestProperty("Cache-Control", "no-cache");
                                                    if (upperCase.length() > 0) {
                                                        try {
                                                            httpURLConnectionIlI.setRequestProperty("X-License-Key", upperCase);
                                                            for (Map.Entry entry : llI.Il(str4, str6, new byte[0]).entrySet()) {
                                                                httpURLConnectionIlI.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                                break;
                                                            }
                                                            try {
                                                                try {
                                                                    responseCode = httpURLConnectionIlI.getResponseCode();
                                                                    String headerField = httpURLConnectionIlI.getHeaderField("X-Server-Time");
                                                                    if (200 <= responseCode || responseCode >= 300) {
                                                                        errorStream = httpURLConnectionIlI.getErrorStream();
                                                                    } else {
                                                                        errorStream = httpURLConnectionIlI.getInputStream();
                                                                    }
                                                                    inputStream = errorStream;
                                                                    if (inputStream != null) {
                                                                        try {
                                                                            str4 = str4;
                                                                            try {
                                                                                upperCase = upperCase;
                                                                                try {
                                                                                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream, llO0.Il));
                                                                                    try {
                                                                                        strIIlO0 = AbstractC0000a.IIlO0(bufferedReader);
                                                                                        try {
                                                                                            AbstractC0000a.IIll(bufferedReader, null);
                                                                                        } catch (Exception e3) {
                                                                                            e2 = e3;
                                                                                            str = str3;
                                                                                        }
                                                                                    } catch (Throwable th) {
                                                                                        try {
                                                                                            throw th;
                                                                                        } catch (Throwable th2) {
                                                                                            AbstractC0000a.IIll(bufferedReader, th);
                                                                                            throw th2;
                                                                                        }
                                                                                    }
                                                                                } catch (Exception e4) {
                                                                                    e2 = e4;
                                                                                    str = str3;
                                                                                    if (httpURLConnectionIlI != null) {
                                                                                        httpURLConnectionIlI.disconnect();
                                                                                    }
                                                                                    str3 = str;
                                                                                    it2 = it;
                                                                                    str4 = str4;
                                                                                    upperCase = upperCase;
                                                                                    mainActivity3 = mainActivity3;
                                                                                    z = false;
                                                                                    z2 = true;
                                                                                }
                                                                            } catch (Exception e5) {
                                                                                e2 = e5;
                                                                                upperCase = upperCase;
                                                                                str = str3;
                                                                                if (httpURLConnectionIlI != null) {
                                                                                    httpURLConnectionIlI.disconnect();
                                                                                }
                                                                                str3 = str;
                                                                                it2 = it;
                                                                                str4 = str4;
                                                                                upperCase = upperCase;
                                                                                mainActivity3 = mainActivity3;
                                                                                z = false;
                                                                                z2 = true;
                                                                            }
                                                                        } catch (Exception e6) {
                                                                            e2 = e6;
                                                                            str4 = str4;
                                                                        }
                                                                    } else {
                                                                        str4 = str4;
                                                                        upperCase = upperCase;
                                                                        strIIlO0 = "";
                                                                    }
                                                                    try {
                                                                        jSONObject = new JSONObject(strIIlO0);
                                                                    } catch (Exception unused) {
                                                                        jSONObject = new JSONObject();
                                                                    }
                                                                    ConcurrentHashMap concurrentHashMap = llI.Il;
                                                                    mainActivity3 = mainActivity3;
                                                                    str2 = str3;
                                                                    try {
                                                                        llI.llI(jSONObject.optLong("server_time", 0L), headerField);
                                                                        if (responseCode != 403 && r14 == 0 && AbstractC0000a.lI(jSONObject.optString("error_code"), "app_clock_skew")) {
                                                                            httpURLConnectionIlI.disconnect();
                                                                            z2 = true;
                                                                            it2 = it;
                                                                            str4 = str4;
                                                                            upperCase = upperCase;
                                                                            mainActivity3 = mainActivity3;
                                                                            str3 = str2;
                                                                            z = false;
                                                                            r14++;
                                                                        } else {
                                                                            if (200 <= responseCode || responseCode >= 300) {
                                                                                str = str2;
                                                                                try {
                                                                                    e2 = new RuntimeException("HTTP " + responseCode);
                                                                                } catch (Exception e7) {
                                                                                    e2 = e7;
                                                                                    if (httpURLConnectionIlI != null) {
                                                                                    }
                                                                                    str3 = str;
                                                                                    it2 = it;
                                                                                    str4 = str4;
                                                                                    upperCase = upperCase;
                                                                                    mainActivity3 = mainActivity3;
                                                                                    z = false;
                                                                                    z2 = true;
                                                                                }
                                                                                httpURLConnectionIlI.disconnect();
                                                                                str3 = str;
                                                                                it2 = it;
                                                                                str4 = str4;
                                                                                upperCase = upperCase;
                                                                                mainActivity3 = mainActivity3;
                                                                                z = false;
                                                                                z2 = true;
                                                                            } else {
                                                                                boolean zOptBoolean = jSONObject.optBoolean("available", false);
                                                                                String strOptString = jSONObject.optString("package_name", "");
                                                                                AbstractC0000a.O0O(strOptString, "optString(...)");
                                                                                String string2 = X0.llO0IlI(strOptString).toString();
                                                                                int iOptInt = jSONObject.optInt("version_code", 0);
                                                                                String strOptString2 = jSONObject.optString("version_name", "");
                                                                                AbstractC0000a.O0O(strOptString2, "optString(...)");
                                                                                String string3 = X0.llO0IlI(strOptString2).toString();
                                                                                long jOptLong = jSONObject.optLong("size", 0L);
                                                                                String strOptString3 = jSONObject.optString("sha256", "");
                                                                                AbstractC0000a.O0O(strOptString3, "optString(...)");
                                                                                String string4 = X0.llO0IlI(strOptString3).toString();
                                                                                Locale locale2 = Locale.US;
                                                                                AbstractC0000a.O0O(locale2, "US");
                                                                                String lowerCase = string4.toLowerCase(locale2);
                                                                                AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                                                                                String strOptString4 = jSONObject.optString("updated_at", "");
                                                                                AbstractC0000a.O0O(strOptString4, "optString(...)");
                                                                                String string5 = X0.llO0IlI(strOptString4).toString();
                                                                                str = str2;
                                                                                String strOptString5 = jSONObject.optString("download_url", str);
                                                                                AbstractC0000a.O0O(strOptString5, "optString(...)");
                                                                                String string6 = X0.llO0IlI(strOptString5).toString();
                                                                                String strOptString6 = jSONObject.optString("notes", "");
                                                                                AbstractC0000a.O0O(strOptString6, "optString(...)");
                                                                                lii = new lII(zOptBoolean, zOptBoolean && (string2.length() == 0 || string2.equals(packageName)) && iOptInt > 86, string2, iOptInt, string3, jOptLong, lowerCase, string5, string6.length() == 0 ? str : string6, X0.llO0IlI(strOptString6).toString(), X0.O0IlIlI(str5, '/'), null, 2048);
                                                                                httpURLConnectionIlI.disconnect();
                                                                            }
                                                                            e2 = e7;
                                                                            if (httpURLConnectionIlI != null) {
                                                                                httpURLConnectionIlI.disconnect();
                                                                            }
                                                                            str3 = str;
                                                                            it2 = it;
                                                                            str4 = str4;
                                                                            upperCase = upperCase;
                                                                            mainActivity3 = mainActivity3;
                                                                            z = false;
                                                                            z2 = true;
                                                                        }
                                                                    } catch (Exception e8) {
                                                                        e2 = e8;
                                                                        str = str2;
                                                                    }
                                                                } catch (Exception e9) {
                                                                    e2 = e9;
                                                                    str4 = str4;
                                                                    upperCase = upperCase;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                httpURLConnection = httpURLConnectionIlI;
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (Exception e10) {
                                                            e2 = e10;
                                                            str4 = str4;
                                                            upperCase = upperCase;
                                                            httpURLConnectionIlI = null;
                                                            str = str3;
                                                            if (httpURLConnectionIlI != null) {
                                                                httpURLConnectionIlI.disconnect();
                                                            }
                                                            str3 = str;
                                                            it2 = it;
                                                            str4 = str4;
                                                            upperCase = upperCase;
                                                            mainActivity3 = mainActivity3;
                                                            z = false;
                                                            z2 = true;
                                                        }
                                                    } else {
                                                        while (r1.hasNext()) {
                                                            httpURLConnectionIlI.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                                            break;
                                                        }
                                                        responseCode = httpURLConnectionIlI.getResponseCode();
                                                        String headerField2 = httpURLConnectionIlI.getHeaderField("X-Server-Time");
                                                        if (200 <= responseCode) {
                                                            errorStream = httpURLConnectionIlI.getErrorStream();
                                                        } else {
                                                            errorStream = httpURLConnectionIlI.getErrorStream();
                                                        }
                                                        inputStream = errorStream;
                                                        if (inputStream != null) {
                                                            str4 = str4;
                                                            upperCase = upperCase;
                                                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, llO0.Il));
                                                            strIIlO0 = AbstractC0000a.IIlO0(bufferedReader);
                                                            AbstractC0000a.IIll(bufferedReader, null);
                                                        } else {
                                                            str4 = str4;
                                                            upperCase = upperCase;
                                                            strIIlO0 = "";
                                                        }
                                                        jSONObject = new JSONObject(strIIlO0);
                                                        ConcurrentHashMap concurrentHashMap2 = llI.Il;
                                                        mainActivity3 = mainActivity3;
                                                        str2 = str3;
                                                        llI.llI(jSONObject.optLong("server_time", 0L), headerField2);
                                                        if (responseCode != 403) {
                                                        }
                                                        if (200 <= responseCode) {
                                                        }
                                                        str = str2;
                                                        e2 = new RuntimeException("HTTP " + responseCode);
                                                        httpURLConnectionIlI.disconnect();
                                                        str3 = str;
                                                        it2 = it;
                                                        str4 = str4;
                                                        upperCase = upperCase;
                                                        mainActivity3 = mainActivity3;
                                                        z = false;
                                                        z2 = true;
                                                    }
                                                } catch (Exception e11) {
                                                    e2 = e11;
                                                    str = str3;
                                                    httpURLConnectionIlI = null;
                                                }
                                            } catch (Exception e12) {
                                                e2 = e12;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            httpURLConnection = null;
                                        }
                                    } catch (Exception e13) {
                                        e2 = e13;
                                        it = it2;
                                    }
                                    break;
                                }
                            }
                        } else {
                            e2 = new IllegalStateException("Máy chủ cập nhật bắt buộc dùng HTTPS");
                        }
                    } else {
                        mainActivity3 = mainActivity3;
                        if (e2 == null || (message = e2.getMessage()) == null) {
                            message = "lỗi kết nối";
                        }
                        lii = new lII(false, false, null, 0, null, 0L, null, null, null, null, null, "Không kiểm tra được phiên bản: ".concat(message), 2047);
                    }
                }
                MainActivity mainActivity4 = mainActivity3;
                mainActivity4.IlII.post(new IlO0IlI(mainActivity4, lii, 5));
                return;
            case 3:
                int i5 = MainActivity.IlIlIlI;
                MainActivity mainActivity5 = this.lI;
                AbstractC0000a.OO0(mainActivity5, "this$0");
                if (mainActivity5.isFinishing() || mainActivity5.isDestroyed() || mainActivity5.O0O0.Il) {
                    return;
                }
                C0016i c0016i2 = C0016i.Il;
                if (f1.lIlIO0(C0016i.lII(mainActivity5))) {
                    mainActivity5.llII.execute(new r(mainActivity5, z));
                    return;
                }
                return;
            default:
                int i6 = MainActivity.IlIlIlI;
                MainActivity mainActivity6 = this.lI;
                AbstractC0000a.OO0(mainActivity6, "this$0");
                if (mainActivity6.llO0I) {
                    mainActivity6.llO0I = false;
                    mainActivity6.IlO0l();
                    if (mainActivity6.isFinishing() || mainActivity6.isDestroyed()) {
                        return;
                    }
                    mainActivity6.finish();
                    return;
                }
                return;
        }
    }
}
