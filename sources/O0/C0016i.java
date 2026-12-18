package O0;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.MediaDrm;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: O0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0016i {
    public static boolean IIl;
    public static llO0lI Ill;
    public static boolean lIl;
    public static final C0016i Il = new C0016i();
    public static final Object lI = new Object();
    public static final UUID II = new UUID(-1301668207276963122L, -6645017420763422227L);
    public static final AtomicBoolean ll = new AtomicBoolean(false);

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final AtomicLong f42O0 = new AtomicLong(0);
    public static final String OO = X0.O0IlIlI("https://goatdls.duckdns.org", '/');
    public static final Object IlI = new Object();
    public static boolean llI = true;
    public static final ExecutorService lII = Executors.newSingleThreadExecutor(new IIll(3));
    public static final AtomicBoolean O0O = new AtomicBoolean(false);
    public static final ScheduledExecutorService OO0 = Executors.newSingleThreadScheduledExecutor(new IIll(4));

    public static void II(Context context, JSONObject jSONObject, String str, String str2) throws JSONException {
        AbstractC0000a.OO0(context, "context");
        AbstractC0000a.OO0(str, "key");
        AbstractC0000a.OO0(str2, "runId");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("diagnostics");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        jSONObject2.put("run_id", str2).put("core_abi", jSONObject.optString("abi"));
        String strOptString = jSONObject.optString("category", "bot_stop");
        String strOptString2 = jSONObject.optString("reason", "core_error");
        if (AbstractC0000a.lI(strOptString, "game_update") || AbstractC0000a.lI(strOptString2, "game_bss_auto_discovered")) {
            String strOptString3 = jSONObject2.optString("game_version");
            AbstractC0000a.O0O(strOptString3, "optString(...)");
            if (f1.lIlIO0(strOptString3)) {
                C0025m0 c0025m0IIO0 = IIO0(context);
                String str3 = (String) c0025m0IIO0.Il;
                long jLongValue = ((Number) c0025m0IIO0.lI).longValue();
                if (str3.length() > 0) {
                    jSONObject2.put("game_version", str3);
                    if (jLongValue > 0) {
                        jSONObject2.put("game_version_code", jLongValue);
                    }
                }
            }
        }
        String strOptString4 = jSONObject.optString("level", "error");
        AbstractC0000a.O0O(strOptString4, "optString(...)");
        AbstractC0000a.Ill(strOptString);
        AbstractC0000a.Ill(strOptString2);
        String strOptString5 = jSONObject.optString("message");
        AbstractC0000a.O0O(strOptString5, "optString(...)");
        String strOptString6 = jSONObject.optString("mode");
        AbstractC0000a.O0O(strOptString6, "optString(...)");
        int iOptInt = jSONObject.optInt("match_num");
        double dOptDouble = jSONObject.optDouble("duration_s", 0.0d);
        String strOptString7 = jSONObject.optString("tail_logs");
        AbstractC0000a.O0O(strOptString7, "optString(...)");
        String strOptString8 = jSONObject.optString("event_id");
        if (f1.lIlIO0(strOptString8)) {
            strOptString8 = UUID.randomUUID().toString();
        }
        String str4 = strOptString8;
        AbstractC0000a.O0O(str4, "ifBlank(...)");
        IlIlI(context, strOptString4, strOptString, strOptString2, strOptString5, strOptString6, iOptInt, dOptDouble, strOptString7, jSONObject2, str4, str);
    }

    public static C0025m0 IIO0(Context context) {
        AbstractC0000a.OO0(context, "context");
        try {
            PackageManager packageManager = context.getPackageManager();
            int i = Build.VERSION.SDK_INT;
            PackageInfo packageInfo = i >= 33 ? packageManager.getPackageInfo("com.firsttouchgames.dls7", PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo("com.firsttouchgames.dls7", 0);
            String str = packageInfo.versionName;
            if (str == null) {
                str = "";
            }
            return new C0025m0(X0.lI0OlIl(X0.llO0IlI(str).toString(), 32), Long.valueOf(i >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
        } catch (Throwable unused) {
            return new C0025m0("", 0L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    public static String IIl() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String string = X0.llO0IlI(str).toString();
        String str2 = Build.MODEL;
        String string2 = X0.llO0IlI(str2 != null ? str2 : "").toString();
        if (string.length() == 0) {
            string = string2;
        } else if (string2.length() != 0) {
            if (f1.O0IlO0(string2, string, true)) {
                string = string2;
            } else {
                string = string + " " + string2;
            }
        }
        return X0.lI0OlIl(string, 80);
    }

    public static void IIll(Context context, final String str) {
        AbstractC0000a.OO0(context, "context");
        if (ll.compareAndSet(false, true)) {
            final Context applicationContext = context.getApplicationContext();
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            C0036s0 c0036s0 = OO0OO0.IlI;
            if (OO0OO0.lIl == null) {
                AbstractC0000a.Ill(applicationContext);
                new OO0OO0(applicationContext);
            }
            AbstractC0000a.Ill(applicationContext);
            OO(applicationContext);
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: O0.f
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    String str2 = str;
                    Context context2 = applicationContext;
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    AbstractC0000a.OO0(str2, "$processTag");
                    try {
                        StringWriter stringWriter = new StringWriter();
                        th.printStackTrace(new PrintWriter(stringWriter));
                        String string = stringWriter.toString();
                        AbstractC0000a.O0O(string, "toString(...)");
                        String strLI0OlIl = X0.lI0OlIl(string, 24000);
                        C0036s0 c0036s1 = OO0OO0.IlI;
                        OO0OO0 oo0oo0 = OO0OO0.lIl;
                        if (oo0oo0 != null) {
                            oo0oo0.lI("uncaught_" + str2 + "/" + thread.getName(), th);
                        }
                        JSONObject jSONObjectPut = new JSONObject().put("reason", X0.lI0OlIl("uncaught_".concat(th.getClass().getSimpleName()), 64));
                        String name = thread.getName();
                        String simpleName = th.getClass().getSimpleName();
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        JSONObject jSONObjectPut2 = jSONObjectPut.put("message", X0.lI0OlIl("[" + str2 + "/" + name + "] " + simpleName + ": " + message, 400)).put("tail_logs", strLI0OlIl).put("event_id", UUID.randomUUID().toString()).put("occurred_at_ms", System.currentTimeMillis());
                        OO0OO0 oo0oo1 = OO0OO0.lIl;
                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("run_id", oo0oo1 != null ? oo0oo1.Il : null);
                        File file = new File(context2.getFilesDir(), "pending_crash_" + str2 + ".json");
                        String string2 = jSONObjectPut3.toString();
                        AbstractC0000a.O0O(string2, "toString(...)");
                        O0O0OO.llIIO0(file, string2, llO0.Il);
                    } catch (Throwable unused) {
                    }
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
        }
    }

    public static void IIllI(Context context, String str, String str2, int i, int i2, int i3) {
        RandomAccessFile randomAccessFile;
        AbstractC0000a.OO0(context, "context");
        AbstractC0000a.OO0(str2, "expiresAt");
        String upperCase = X0.llO0IlI(str).toString().toUpperCase(Locale.ROOT);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        context.getSharedPreferences("goat_license", 0).edit().putString("license_key", upperCase).putString("expires_at", str2).putInt("months", i).putInt("plan_days", i3).putInt("remaining_days", i2).putBoolean("manual_logout", false).commit();
        synchronized (lI) {
            FileLock fileLockLock = null;
            try {
                randomAccessFile = new RandomAccessFile(new File(context.getFilesDir(), "goat_license_sync.lock"), "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                randomAccessFile = null;
            }
            try {
                JSONObject jSONObjectPut = new JSONObject().put("license_key", upperCase).put("expires_at", str2).put("months", i).put("plan_days", i3).put("remaining_days", i2).put("manual_logout", false);
                AbstractC0000a.Ill(jSONObjectPut);
                O0O0O(context, jSONObjectPut);
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused3) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused4) {
                    }
                }
            } catch (Throwable th) {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused5) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Exception unused6) {
                    throw th;
                }
            }
        }
    }

    public static String IlI() {
        String str = Build.VERSION.RELEASE;
        if (str == null) {
            str = "?";
        }
        return "Android " + str + " (SDK " + Build.VERSION.SDK_INT + ")";
    }

    public static boolean IlII(String str) {
        String string = X0.llO0IlI(str == null ? "" : str).toString();
        Locale locale = Locale.ROOT;
        AbstractC0000a.O0O(locale, "ROOT");
        String lowerCase = string.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0) {
            return false;
        }
        String[] strArr = {"mất kết nối", "không kết nối", "phiên chạy tạm thời", "gia hạn phiên chạy", "không gia hạn được", "tạm bận", "giới hạn", "trận/ngày", "timeout", "timed out", "tại một thời điểm chỉ 1 thiết bị", "phiên này đã tự dừng", "mã phiên chạy không khớp"};
        for (int i = 0; i < 13; i++) {
            if (X0.IlIlII(lowerCase, strArr[i], false)) {
                return false;
            }
        }
        String[] strArr2 = {"hết hạn", "bị khóa", "admin khóa", "khóa", "key không hợp lệ", "thiết bị khác", "giả lập khác", "sao chép dữ liệu", "hết lượt kích hoạt", "đã được kích hoạt trên", "không thuộc thiết bị", "đã bị thu hồi", "đặt lại thiết bị", "chưa được kích hoạt", "bản cài đặt không hợp lệ", "đã bị chỉnh sửa", "xác thực toàn vẹn", "thiết bị này đã bị chặn", "địa chỉ ip đã bị khóa", "ip_banned", "license_key_mismatch"};
        for (int i2 = 0; i2 < 21; i2++) {
            if (X0.IlIlII(lowerCase, strArr2[i2], false)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ C0025m0 IlIl(C0016i c0016i, String str, JSONObject jSONObject, String str2, int i) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            str2 = "";
        }
        c0016i.getClass();
        return O00(str, jSONObject, z, str2);
    }

    public static boolean IlIlI(Context context, String str, String str2, String str3, String str4, String str5, int i, double d, String str6, JSONObject jSONObject, String str7, String str8) throws JSONException {
        String strLII;
        String string;
        JSONObject jSONObject2;
        String str9;
        boolean z;
        AbstractC0000a.OO0(context, "context");
        AbstractC0000a.OO0(str3, "reason");
        AbstractC0000a.OO0(str4, "message");
        String str10 = "mode";
        AbstractC0000a.OO0(str5, "mode");
        AbstractC0000a.OO0(str6, "tailLogs");
        AbstractC0000a.OO0(str7, "eventId");
        Context applicationContext = context.getApplicationContext();
        if (str8 == null) {
            AbstractC0000a.Ill(applicationContext);
            strLII = lII(applicationContext);
        } else {
            strLII = str8;
        }
        String upperCase = X0.llO0IlI(strLII).toString().toUpperCase(Locale.ROOT);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        if (f1.lIlIO0(upperCase)) {
            return false;
        }
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "{}";
        }
        JSONObject jSONObjectPut = new JSONObject(string).put("event_id", str7);
        if (!jSONObjectPut.has("occurred_at_ms")) {
            jSONObjectPut.put("occurred_at_ms", System.currentTimeMillis());
        }
        if (!jSONObjectPut.has("run_id")) {
            C0036s0 c0036s0 = OO0OO0.IlI;
            OO0OO0 oo0oo0 = OO0OO0.lIl;
            if (oo0oo0 != null) {
                jSONObjectPut.put("run_id", oo0oo0.Il);
            }
        }
        C0036s0 c0036s1 = OO0OO0.IlI;
        OO0OO0 oo0oo1 = OO0OO0.lIl;
        if (oo0oo1 != null) {
            oo0oo1.II("incident_evidence", jSONObjectPut, true);
        }
        String string2 = jSONObjectPut.toString();
        String str11 = "toString(...)";
        AbstractC0000a.O0O(string2, "toString(...)");
        byte[] bytes = string2.getBytes(llO0.Il);
        AbstractC0000a.O0O(bytes, "getBytes(...)");
        if (bytes.length <= 16384) {
            str10 = "mode";
            jSONObject2 = jSONObjectPut;
            str11 = "toString(...)";
        } else {
            jSONObject2 = new JSONObject();
            Iterator it = OOlI.llIlIl("source", "cause_code", "certainty", "event_id", "run_id", "occurred_at_ms", "report_site").iterator();
            while (it.hasNext()) {
                String str12 = (String) it.next();
                if (jSONObjectPut.has(str12)) {
                    jSONObject2.put(str12, jSONObjectPut.opt(str12));
                    it = it;
                }
            }
            String strOptString = jSONObjectPut.optString("summary");
            AbstractC0000a.O0O(strOptString, "optString(...)");
            JSONObject jSONObjectPut2 = jSONObject2.put("summary", X0.lI0OlIl(strOptString, 600)).put("truncated_for_upload", true);
            OO0OO0 oo0oo2 = OO0OO0.lIl;
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("full_diagnostics_kept_on_device", (oo0oo2 == null || (str9 = oo0oo2.OO) == null || str9.length() != 0) ? false : true);
            String string3 = jSONObjectPut.toString();
            AbstractC0000a.O0O(string3, "toString(...)");
            jSONObjectPut3.put("diagnostic_excerpt", X0.lI0OlIl(string3, 1200));
            JSONObject jSONObjectOptJSONObject = jSONObjectPut.optJSONObject("last_rpc");
            if (jSONObjectOptJSONObject != null) {
                JSONObject jSONObjectPut4 = new JSONObject().put("endpoint", jSONObjectOptJSONObject.optString("endpoint")).put("http_status", jSONObjectOptJSONObject.optInt("http_status")).put("started_at", jSONObjectOptJSONObject.optString("started_at")).put("error_code", jSONObjectOptJSONObject.optString("error_code"));
                String strOptString2 = jSONObjectOptJSONObject.optString("error");
                AbstractC0000a.O0O(strOptString2, "optString(...)");
                jSONObject2.put("last_rpc", jSONObjectPut4.put("error", X0.lI0OlIl(strOptString2, 600)));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectPut.optJSONObject("error_origin");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectPut5 = new JSONObject().put("site", jSONObjectOptJSONObject2.optJSONObject("site"));
                String strOptString3 = jSONObjectOptJSONObject2.optString("message");
                AbstractC0000a.O0O(strOptString3, "optString(...)");
                jSONObject2.put("error_origin", jSONObjectPut5.put("message", X0.lI0OlIl(strOptString3, 600)));
            }
        }
        JSONObject jSONObjectPut6 = new JSONObject().put("event_id", str7).put("key", upperCase);
        AbstractC0000a.Ill(applicationContext);
        JSONObject jSONObjectPut7 = jSONObjectPut6.put("device_id", lIl(applicationContext)).put("hw_fp", llI(applicationContext)).put("level", str).put("category", str2).put("reason", X0.lI0OlIl(str3, 64)).put("message", X0.lI0OlIl(str4, 1200)).put("app_version", "3.0.12").put("android_ver", IlI()).put("abi", Ill()).put("device_model", IIl()).put("is_emulator", llII()).put(str10, str5).put("match_num", i).put("duration_s", d).put("tail_logs", X0.IIlO0lI(str6, 8000)).put("diagnostics", jSONObject2);
        try {
            IIlO0l iIlO0l = new IIlO0l(new File(applicationContext.getFilesDir(), "diagnostics/outbox"));
            String string4 = jSONObjectPut7.toString();
            AbstractC0000a.O0O(string4, str11);
            iIlO0l.Il(str7, string4);
            C0036s0 c0036s2 = OO0OO0.IlI;
            OO0OO0 oo0oo3 = OO0OO0.lIl;
            if (oo0oo3 != null) {
                JSONObject jSONObjectPut8 = new JSONObject().put("event_id", str7).put("reason", str3).put("diagnostics", jSONObjectPut);
                AbstractC0000a.O0O(jSONObjectPut8, "put(...)");
                z = true;
                oo0oo3.II("incident_queued", jSONObjectPut8, true);
            } else {
                z = true;
            }
            OO(applicationContext);
            return z;
        } catch (Exception e) {
            Log.e("GoatDiagnostics", "Cannot save incident ".concat(str7), e);
            C0036s0 c0036s3 = OO0OO0.IlI;
            OO0OO0 oo0oo4 = OO0OO0.lIl;
            if (oo0oo4 != null) {
                oo0oo4.lI("incident_queue_failed", e);
            }
            return false;
        }
    }

    public static Long IlO0(String str) {
        String string = X0.llO0IlI(str).toString();
        if (string.length() == 0) {
            return null;
        }
        String strLlIIO0 = f1.llIIO0(string, "Z", "+00:00", true);
        Pattern patternCompile = Pattern.compile("\\.\\d+(?=[+-]\\d\\d:?\\d\\d$)");
        AbstractC0000a.O0O(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strLlIIO0).replaceAll("");
        AbstractC0000a.O0O(strReplaceAll, "replaceAll(...)");
        int iIlO0lI = X0.IlO0lI(strReplaceAll, "+", 0, false, 6);
        if (iIlO0lI != -1) {
            strReplaceAll = strReplaceAll.substring(0, iIlO0lI);
            AbstractC0000a.O0O(strReplaceAll, "substring(...)");
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            simpleDateFormat.setLenient(false);
            Date date = simpleDateFormat.parse(strReplaceAll);
            if (date != null) {
                return Long.valueOf(date.getTime());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String Ill() {
        String[] strArr = Build.SUPPORTED_ABIS;
        AbstractC0000a.O0O(strArr, "SUPPORTED_ABIS");
        String str = strArr.length == 0 ? null : strArr[0];
        if (str == null) {
            str = "";
        }
        return X0.lI0OlIl(str, 32);
    }

    public static void O0(Context context, String str) {
        AbstractC0000a.OO0(context, "context");
        Context applicationContext = context.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), "pending_crash_" + str + ".json");
        if (file.isFile()) {
            String upperCase = X0.llO0IlI(lII(applicationContext)).toString().toUpperCase(Locale.ROOT);
            AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
            if (f1.lIlIO0(upperCase)) {
                return;
            }
            AbstractC0000a.IIlO0l(false, "goat-crash-flush", new llIlIlI(file, applicationContext, 2), 21);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0184  */
    /* JADX WARN: Code duplicated, block: B:103:0x018b  */
    /* JADX WARN: Code duplicated, block: B:121:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01dd A[Catch: all -> 0x015e, Exception -> 0x02a0, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x02a0, blocks: (B:96:0x016b, B:101:0x0185, B:125:0x01dd), top: B:225:0x016b }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0201 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x0224 A[Catch: all -> 0x015e, Exception -> 0x01ed, TryCatch #3 {Exception -> 0x01ed, blocks: (B:129:0x01e8, B:143:0x0203, B:148:0x020e, B:150:0x0212, B:162:0x0262, B:165:0x0275, B:168:0x0293, B:161:0x0241, B:151:0x0224, B:155:0x022d, B:157:0x0231, B:140:0x01fb, B:138:0x01f7, B:139:0x01fa), top: B:213:0x01e8 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0228  */
    /* JADX WARN: Code duplicated, block: B:154:0x022b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0231 A[Catch: all -> 0x015e, Exception -> 0x01ed, TryCatch #3 {Exception -> 0x01ed, blocks: (B:129:0x01e8, B:143:0x0203, B:148:0x020e, B:150:0x0212, B:162:0x0262, B:165:0x0275, B:168:0x0293, B:161:0x0241, B:151:0x0224, B:155:0x022d, B:157:0x0231, B:140:0x01fb, B:138:0x01f7, B:139:0x01fa), top: B:213:0x01e8 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0239  */
    /* JADX WARN: Code duplicated, block: B:164:0x0273 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x02da  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:229:0x01e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0293 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x01d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x017b A[Catch: all -> 0x015e, Exception -> 0x0160, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x0160, blocks: (B:74:0x0145, B:80:0x0152, B:83:0x015a, B:94:0x0167, B:95:0x016a, B:98:0x017b, B:113:0x01a0, B:123:0x01d8), top: B:227:0x0145 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public static C0025m0 O00(String str, JSONObject jSONObject, boolean z, String str2) throws Exception {
        byte[] bytes;
        Iterator it;
        String str3;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnectionIlI;
        int i;
        M0 m0LIl;
        int responseCode;
        String headerField;
        String string;
        boolean zLI;
        InputStream errorStream;
        boolean z2;
        byte[] bArrLI0OI;
        boolean z3;
        String str4;
        JSONObject jSONObjectPut;
        int i2;
        byte[] bArr;
        OutputStream outputStream;
        String string2;
        String upperCase;
        String strOptString;
        String string3;
        ?? r3 = 1;
        String string4 = X0.llO0IlI(str2).toString();
        Locale locale = Locale.US;
        AbstractC0000a.O0O(locale, "US");
        String upperCase2 = string4.toUpperCase(locale);
        AbstractC0000a.O0O(upperCase2, "toUpperCase(...)");
        if (upperCase2.length() == 0) {
            upperCase2 = "";
            if (jSONObject == null || (strOptString = jSONObject.optString("key", "")) == null || (string3 = X0.llO0IlI(strOptString).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string3.toUpperCase(locale);
                AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
            }
            if (upperCase != null) {
                upperCase2 = upperCase;
            }
        }
        String str5 = upperCase2;
        List listO0O0O = AbstractC0000a.O0O0O(OO);
        int i3 = z ? 3 : 1;
        Iterator it2 = listO0O0O.iterator();
        Exception e = null;
        while (it2.hasNext()) {
            String str6 = (String) it2.next();
            if (!f1.O0IlO0(str6, "https://", r3)) {
                throw new IllegalStateException("Máy chủ bản quyền bắt buộc dùng HTTPS");
            }
            ?? r11 = (jSONObject == null || !f1.O0IlO0(str, "/api/licenses/", false)) ? 0 : r3;
            if (jSONObject == null || (string2 = jSONObject.toString()) == null) {
                bytes = new byte[0];
            } else {
                bytes = string2.getBytes(llO0.Il);
                AbstractC0000a.O0O(bytes, "getBytes(...)");
            }
            int i4 = 0;
            boolean z4 = false;
            while (i4 < i3) {
                try {
                    try {
                        URL url = new URL(str6 + str);
                        if (r11 != 0) {
                            try {
                                try {
                                    m0LIl = llI.lIl(str, bytes);
                                } catch (Throwable th) {
                                    th = th;
                                    httpURLConnection = null;
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    throw th;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                i = r3 == true ? 1 : 0;
                                it = it2;
                                str3 = str6;
                                httpURLConnectionIlI = null;
                                i4 += i;
                                if (z) {
                                    try {
                                        Thread.sleep(((long) i4) * 400);
                                    } catch (InterruptedException unused) {
                                        Thread.currentThread().interrupt();
                                        if (httpURLConnectionIlI != null) {
                                            httpURLConnectionIlI.disconnect();
                                        }
                                        r3 = i;
                                        it2 = it;
                                    }
                                }
                                if (httpURLConnectionIlI != null) {
                                    httpURLConnectionIlI.disconnect();
                                }
                                r3 = i;
                                it2 = it;
                                str6 = str3;
                            }
                        } else {
                            m0LIl = null;
                        }
                        String str7 = jSONObject != null ? "POST" : "GET";
                        httpURLConnectionIlI = llI.IlI(url);
                        httpURLConnectionIlI.setRequestMethod(str7);
                        httpURLConnectionIlI.setConnectTimeout(6000);
                        httpURLConnectionIlI.setReadTimeout(12000);
                        Exception exc = e;
                        it = it2;
                        if (m0LIl != null) {
                            str3 = str6;
                            try {
                                httpURLConnectionIlI.setDoOutput(true);
                                httpURLConnectionIlI.setRequestProperty("Content-Type", "application/octet-stream");
                                httpURLConnectionIlI.setRequestProperty("X-Goat-Enc", "1");
                            } catch (Exception e3) {
                                e = e3;
                                i = 1;
                                httpURLConnectionIlI = null;
                                i4 += i;
                                if (z) {
                                    Thread.sleep(((long) i4) * 400);
                                }
                                if (httpURLConnectionIlI != null) {
                                    httpURLConnectionIlI.disconnect();
                                }
                                r3 = i;
                                it2 = it;
                                str6 = str3;
                            }
                        } else {
                            str3 = str6;
                            try {
                                if (str5.length() > 0) {
                                    httpURLConnectionIlI.setRequestProperty("X-License-Key", str5);
                                }
                                try {
                                    if (f1.O0IlO0(str, "/api/licenses/", false)) {
                                        for (Map.Entry entry : llI.Il(str7, str, bytes).entrySet()) {
                                            httpURLConnectionIlI.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                                        }
                                    }
                                    if (jSONObject != null) {
                                        httpURLConnectionIlI.setDoOutput(true);
                                        httpURLConnectionIlI.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    httpURLConnectionIlI = null;
                                    i = 1;
                                    i4 += i;
                                    if (z) {
                                        Thread.sleep(((long) i4) * 400);
                                    }
                                    if (httpURLConnectionIlI != null) {
                                        httpURLConnectionIlI.disconnect();
                                    }
                                    r3 = i;
                                    it2 = it;
                                    str6 = str3;
                                }
                            } catch (Exception e5) {
                                e = e5;
                            }
                        }
                        if (jSONObject == null) {
                            try {
                                responseCode = httpURLConnectionIlI.getResponseCode();
                                String headerField2 = httpURLConnectionIlI.getHeaderField("X-Server-Time");
                                headerField = httpURLConnectionIlI.getHeaderField("X-Goat-Enc");
                                if (headerField != null) {
                                    string = X0.llO0IlI(headerField).toString();
                                } else {
                                    string = null;
                                }
                                zLI = AbstractC0000a.lI(string, "1");
                                if (z || (!(responseCode == 408 || responseCode == 429 || (500 <= responseCode && responseCode < 600)) || (i2 = i4 + 1) >= i3)) {
                                    if (200 <= responseCode || responseCode >= 300) {
                                        errorStream = httpURLConnectionIlI.getErrorStream();
                                    } else {
                                        errorStream = httpURLConnectionIlI.getInputStream();
                                    }
                                    if (errorStream != null) {
                                        try {
                                            bArrLI0OI = AbstractC0000a.lI0OI(errorStream);
                                            try {
                                                AbstractC0000a.IIll(errorStream, null);
                                                z2 = false;
                                            } catch (Exception e6) {
                                                e = e6;
                                                i = 1;
                                                i4 += i;
                                                if (z && i4 < i3) {
                                                    Thread.sleep(((long) i4) * 400);
                                                }
                                                if (httpURLConnectionIlI != null) {
                                                    httpURLConnectionIlI.disconnect();
                                                }
                                                r3 = i;
                                                it2 = it;
                                                str6 = str3;
                                            }
                                        } catch (Throwable th2) {
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                AbstractC0000a.IIll(errorStream, th2);
                                                throw th3;
                                            }
                                        }
                                    } else {
                                        z2 = false;
                                        bArrLI0OI = new byte[0];
                                    }
                                    if (zLI || m0LIl == null) {
                                        if (bArrLI0OI.length == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (!z3) {
                                            str4 = new String(bArrLI0OI, llO0.Il);
                                        } else {
                                            str4 = "{}";
                                        }
                                    } else if (!(bArrLI0OI.length == 0 ? true : z2)) {
                                        ConcurrentHashMap concurrentHashMap = llI.Il;
                                        str4 = new String(llI.OO(m0LIl.lI, m0LIl.II, bArrLI0OI), llO0.Il);
                                    } else {
                                        if (bArrLI0OI.length == 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (!z3) {
                                            str4 = new String(bArrLI0OI, llO0.Il);
                                        } else {
                                            str4 = "{}";
                                        }
                                    }
                                    try {
                                        jSONObjectPut = new JSONObject(str4);
                                    } catch (Exception unused2) {
                                        jSONObjectPut = new JSONObject().put("error", "Máy chủ tạm bận (HTTP " + responseCode + ")");
                                    }
                                    ConcurrentHashMap concurrentHashMap2 = llI.Il;
                                    llI.llI(jSONObjectPut.optLong("server_time", 0L), headerField2);
                                    if (responseCode == 403 || z4 || !AbstractC0000a.lI(jSONObjectPut.optString("error_code"), "app_clock_skew")) {
                                        C0025m0 c0025m0 = new C0025m0(Integer.valueOf(responseCode), jSONObjectPut);
                                        httpURLConnectionIlI.disconnect();
                                        return c0025m0;
                                    }
                                    httpURLConnectionIlI.disconnect();
                                    e = exc;
                                    it2 = it;
                                    str6 = str3;
                                    r3 = 1;
                                    z4 = true;
                                } else {
                                    e = new RuntimeException("HTTP " + responseCode);
                                    try {
                                        Thread.sleep(((long) i2) * 400);
                                        httpURLConnectionIlI.disconnect();
                                        i4 = i2;
                                        it2 = it;
                                        str6 = str3;
                                        r3 = 1;
                                    } catch (Exception e7) {
                                        e = e7;
                                        i4 = i2;
                                        i = 1;
                                        i4 += i;
                                        if (z) {
                                            Thread.sleep(((long) i4) * 400);
                                        }
                                        if (httpURLConnectionIlI != null) {
                                            httpURLConnectionIlI.disconnect();
                                        }
                                        r3 = i;
                                        it2 = it;
                                        str6 = str3;
                                    }
                                }
                            } catch (Exception e8) {
                                e = e8;
                            }
                        } else {
                            try {
                                if (m0LIl != null) {
                                    try {
                                        try {
                                            bArr = m0LIl.Il;
                                            if (bArr == null) {
                                            }
                                            outputStream = httpURLConnectionIlI.getOutputStream();
                                            outputStream.write(bArr);
                                            AbstractC0000a.IIll(outputStream, null);
                                            responseCode = httpURLConnectionIlI.getResponseCode();
                                            String headerField3 = httpURLConnectionIlI.getHeaderField("X-Server-Time");
                                            headerField = httpURLConnectionIlI.getHeaderField("X-Goat-Enc");
                                            if (headerField != null) {
                                                string = X0.llO0IlI(headerField).toString();
                                            } else {
                                                string = null;
                                            }
                                            zLI = AbstractC0000a.lI(string, "1");
                                            if (z) {
                                            }
                                            if (200 <= responseCode) {
                                                errorStream = httpURLConnectionIlI.getErrorStream();
                                            } else {
                                                errorStream = httpURLConnectionIlI.getErrorStream();
                                            }
                                            if (errorStream != null) {
                                                bArrLI0OI = AbstractC0000a.lI0OI(errorStream);
                                                AbstractC0000a.IIll(errorStream, null);
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                                bArrLI0OI = new byte[0];
                                            }
                                            if (zLI) {
                                                if (bArrLI0OI.length == 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (!z3) {
                                                    str4 = new String(bArrLI0OI, llO0.Il);
                                                } else {
                                                    str4 = "{}";
                                                }
                                            } else {
                                                if (bArrLI0OI.length == 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (!z3) {
                                                    str4 = new String(bArrLI0OI, llO0.Il);
                                                } else {
                                                    str4 = "{}";
                                                }
                                            }
                                            jSONObjectPut = new JSONObject(str4);
                                            ConcurrentHashMap concurrentHashMap3 = llI.Il;
                                            llI.llI(jSONObjectPut.optLong("server_time", 0L), headerField3);
                                            if (responseCode == 403) {
                                            }
                                            C0025m0 c0025m1 = new C0025m0(Integer.valueOf(responseCode), jSONObjectPut);
                                            httpURLConnectionIlI.disconnect();
                                            return c0025m1;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            httpURLConnection = httpURLConnectionIlI;
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        i = 1;
                                        i4 += i;
                                        if (z) {
                                            Thread.sleep(((long) i4) * 400);
                                        }
                                        if (httpURLConnectionIlI != null) {
                                            httpURLConnectionIlI.disconnect();
                                        }
                                        r3 = i;
                                        it2 = it;
                                        str6 = str3;
                                    }
                                }
                                outputStream.write(bArr);
                                AbstractC0000a.IIll(outputStream, null);
                                responseCode = httpURLConnectionIlI.getResponseCode();
                                String headerField4 = httpURLConnectionIlI.getHeaderField("X-Server-Time");
                                headerField = httpURLConnectionIlI.getHeaderField("X-Goat-Enc");
                                if (headerField != null) {
                                    string = X0.llO0IlI(headerField).toString();
                                } else {
                                    string = null;
                                }
                                zLI = AbstractC0000a.lI(string, "1");
                                if (z) {
                                }
                                if (200 <= responseCode) {
                                    errorStream = httpURLConnectionIlI.getErrorStream();
                                } else {
                                    errorStream = httpURLConnectionIlI.getErrorStream();
                                }
                                if (errorStream != null) {
                                    bArrLI0OI = AbstractC0000a.lI0OI(errorStream);
                                    AbstractC0000a.IIll(errorStream, null);
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    bArrLI0OI = new byte[0];
                                }
                                if (zLI) {
                                    if (bArrLI0OI.length == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        str4 = new String(bArrLI0OI, llO0.Il);
                                    } else {
                                        str4 = "{}";
                                    }
                                } else {
                                    if (bArrLI0OI.length == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        str4 = new String(bArrLI0OI, llO0.Il);
                                    } else {
                                        str4 = "{}";
                                    }
                                }
                                jSONObjectPut = new JSONObject(str4);
                                ConcurrentHashMap concurrentHashMap4 = llI.Il;
                                llI.llI(jSONObjectPut.optLong("server_time", 0L), headerField4);
                                if (responseCode == 403) {
                                }
                                C0025m0 c0025m2 = new C0025m0(Integer.valueOf(responseCode), jSONObjectPut);
                                httpURLConnectionIlI.disconnect();
                                return c0025m2;
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    AbstractC0000a.IIll(outputStream, th5);
                                    throw th6;
                                }
                            }
                            bArr = bytes;
                            outputStream = httpURLConnectionIlI.getOutputStream();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        it = it2;
                        str3 = str6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    httpURLConnection = null;
                }
            }
            r3 = r3;
        }
        if (e != null) {
            throw e;
        }
        throw new RuntimeException("Không kết nối được server");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    public static JSONObject O0Il(Context context) {
        RandomAccessFile randomAccessFile;
        JSONObject jSONObject;
        String string;
        String string2;
        synchronized (lI) {
            FileLock fileLockLock = null;
            try {
                randomAccessFile = new RandomAccessFile(new File(context.getFilesDir(), "goat_license_sync.lock"), "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                randomAccessFile = null;
            }
            try {
                File file = new File(context.getFilesDir(), "goat_license_sync.json");
                if (file.isFile()) {
                    try {
                        jSONObject = new JSONObject(O0O0OO.lIlIO0(file, llO0.Il));
                    } catch (Exception unused3) {
                        SharedPreferences sharedPreferences = context.getSharedPreferences("goat_license", 0);
                        JSONObject jSONObject2 = new JSONObject();
                        string = sharedPreferences.getString("license_key", "");
                        if (string == null) {
                            string = "";
                        }
                        JSONObject jSONObjectPut = jSONObject2.put("license_key", string);
                        string2 = sharedPreferences.getString("expires_at", "");
                        if (string2 == null) {
                            string2 = "";
                        }
                        jSONObject = jSONObjectPut.put("expires_at", string2).put("months", sharedPreferences.getInt("months", 0)).put("plan_days", sharedPreferences.getInt("plan_days", 0)).put("remaining_days", sharedPreferences.getInt("remaining_days", 0)).put("manual_logout", sharedPreferences.getBoolean("manual_logout", false));
                        AbstractC0000a.Ill(jSONObject);
                        O0O0O(context, jSONObject);
                    }
                } else {
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences("goat_license", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    string = sharedPreferences2.getString("license_key", "");
                    if (string == null) {
                        string = "";
                    }
                    JSONObject jSONObjectPut2 = jSONObject3.put("license_key", string);
                    string2 = sharedPreferences2.getString("expires_at", "");
                    if (string2 == null) {
                        string2 = "";
                    }
                    jSONObject = jSONObjectPut2.put("expires_at", string2).put("months", sharedPreferences2.getInt("months", 0)).put("plan_days", sharedPreferences2.getInt("plan_days", 0)).put("remaining_days", sharedPreferences2.getInt("remaining_days", 0)).put("manual_logout", sharedPreferences2.getBoolean("manual_logout", false));
                    AbstractC0000a.Ill(jSONObject);
                    O0O0O(context, jSONObject);
                }
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused4) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused5) {
                    }
                }
            } catch (Throwable th) {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused6) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Exception unused7) {
                    throw th;
                }
            }
        }
        return jSONObject;
    }

    public static j1 O0O(Context context) {
        int i;
        String str;
        AbstractC0000a.OO0(context, "context");
        JSONObject jSONObjectO0Il = O0Il(context);
        String strOptString = jSONObjectO0Il.optString("license_key", "");
        int i2 = 0;
        int iOptInt = jSONObjectO0Il.optInt("months", 0);
        int iOptInt2 = jSONObjectO0Il.optInt("plan_days", 0);
        int iOptInt3 = jSONObjectO0Il.optInt("remaining_days", 0);
        String strOptString2 = jSONObjectO0Il.optString("expires_at", "");
        AbstractC0000a.Ill(strOptString);
        if (f1.lIlIO0(strOptString) || (iOptInt <= 0 && iOptInt2 <= 0)) {
            return new j1();
        }
        AbstractC0000a.Ill(strOptString2);
        Long lIlO0 = IlO0(strOptString2);
        if (lIlO0 != null) {
            long jLongValue = lIlO0.longValue() - System.currentTimeMillis();
            if (jLongValue > 0) {
                int i3 = (int) ((jLongValue + 86399999) / 86400000);
                i2 = i3 < 1 ? 1 : i3;
            }
            i = i2;
        } else {
            if (iOptInt3 < 1) {
                iOptInt3 = 1;
            }
            i = iOptInt3;
        }
        if (1 > iOptInt2 || iOptInt2 >= 30) {
            if (iOptInt < 1) {
                iOptInt = 1;
            }
            str = "Gói " + iOptInt + " Tháng";
        } else {
            str = "Gói " + iOptInt2 + " Ngày";
        }
        return new j1(true, str, i, strOptString, OO0(strOptString));
    }

    public static boolean O0O0(int i, JSONObject jSONObject) {
        AbstractC0000a.OO0(jSONObject, "json");
        if (jSONObject.optBoolean("tampered", false)) {
            return true;
        }
        if (i != 403 || jSONObject.optBoolean("kicked", false) || jSONObject.optBoolean("daily_limit", false)) {
            return false;
        }
        String strOptString = jSONObject.optString("error", "");
        AbstractC0000a.O0O(strOptString, "optString(...)");
        String string = X0.llO0IlI(strOptString).toString();
        Locale locale = Locale.ROOT;
        AbstractC0000a.O0O(locale, "ROOT");
        String lowerCase = string.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0) {
            return true;
        }
        return X0.IlIlII(lowerCase, "blocked", false) || X0.IlIlII(lowerCase, "ip_banned", false) || X0.IlIlII(lowerCase, "license_key_mismatch", false) || IlII(lowerCase);
    }

    public static void O0O0O(Context context, JSONObject jSONObject) {
        try {
            File file = new File(context.getFilesDir(), "goat_license_sync.json");
            File file2 = new File(context.getFilesDir(), "goat_license_sync.json." + Process.myPid() + ".tmp");
            String string = jSONObject.toString();
            AbstractC0000a.O0O(string, "toString(...)");
            Charset charset = llO0.Il;
            O0O0OO.llIIO0(file2, string, charset);
            if (file2.renameTo(file)) {
                return;
            }
            String string2 = jSONObject.toString();
            AbstractC0000a.O0O(string2, "toString(...)");
            O0O0OO.llIIO0(file, string2, charset);
            file2.delete();
        } catch (Exception unused) {
        }
    }

    public static String O0OO(String str) {
        AbstractC0000a.OO0(str, "key");
        String upperCase = X0.llO0IlI(str).toString().toUpperCase(Locale.ROOT);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 8) {
            return upperCase;
        }
        String strIIlO0lI = X0.IIlO0lI(upperCase, 4);
        return (f1.O0IlO0(upperCase, "DLS-", false) ? "DLS-" : X0.lI0OlIl(upperCase, 4)) + "••••-" + strIIlO0lI;
    }

    public static void OO(Context context) {
        AbstractC0000a.OO0(context, "context");
        Context applicationContext = context.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), "diagnostics/outbox");
        IIlO0l iIlO0l = new IIlO0l(file);
        if (iIlO0l.II().isEmpty() || !O0O.compareAndSet(false, true)) {
            return;
        }
        AbstractC0000a.IIlO0l(false, "goat-incident-upload", new C0014h(file, iIlO0l, applicationContext, 0), 21);
    }

    public static String OO0(String str) throws NoSuchAlgorithmException {
        AbstractC0000a.OO0(str, "key");
        String upperCase = X0.llO0IlI(str).toString().toUpperCase(Locale.ROOT);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        if (upperCase.length() == 0) {
            return "";
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = "GOAT-SID:".concat(upperCase).getBytes(llO0.Il);
        AbstractC0000a.O0O(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        AbstractC0000a.Ill(bArrDigest);
        return "ID-".concat(X0.lI0OlIl(IlIl.llIlIl(bArrDigest, O0O.Ill), 6));
    }

    public static boolean OO0O(String str) {
        AbstractC0000a.OO0(str, "androidId");
        String string = X0.llO0IlI(str).toString();
        if (string.length() < 8 || string.equalsIgnoreCase("9774d56d682e549c")) {
            return false;
        }
        for (int i = 0; i < string.length(); i++) {
            if (string.charAt(i) != '0') {
                for (int i2 = 0; i2 < string.length(); i2++) {
                    char cCharAt = string.charAt(i2);
                    if (cCharAt != 'f' && cCharAt != 'F') {
                        return true;
                    }
                }
                break;
            }
        }
        return false;
    }

    public static String OOlI() {
        String strLI0OlIl = "";
        MediaDrm mediaDrm = null;
        try {
            try {
                MediaDrm mediaDrm2 = new MediaDrm(II);
                try {
                    byte[] propertyByteArray = mediaDrm2.getPropertyByteArray("deviceUniqueId");
                    AbstractC0000a.O0O(propertyByteArray, "getPropertyByteArray(...)");
                    if (!(propertyByteArray.length == 0)) {
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(propertyByteArray);
                        AbstractC0000a.O0O(bArrDigest, "digest(...)");
                        strLI0OlIl = X0.lI0OlIl(IlIl.llIlIl(bArrDigest, O0O.lII), 32);
                    }
                    if (Build.VERSION.SDK_INT >= 28) {
                        mediaDrm2.release();
                    } else {
                        mediaDrm2.release();
                    }
                } catch (Throwable unused) {
                    mediaDrm = mediaDrm2;
                    if (Build.VERSION.SDK_INT >= 28) {
                        if (mediaDrm != null) {
                            mediaDrm.release();
                        }
                    } else if (mediaDrm != null) {
                        mediaDrm.release();
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
        }
        return strLI0OlIl;
    }

    public static void lI(Context context, boolean z) {
        RandomAccessFile randomAccessFile;
        AbstractC0000a.OO0(context, "context");
        f42O0.incrementAndGet();
        context.getSharedPreferences("goat_license", 0).edit().remove("license_key").remove("hw_fp").remove("expires_at").remove("months").remove("plan_days").remove("remaining_days").putBoolean("manual_logout", z).commit();
        synchronized (lI) {
            FileLock fileLockLock = null;
            try {
                randomAccessFile = new RandomAccessFile(new File(context.getFilesDir(), "goat_license_sync.lock"), "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                randomAccessFile = null;
            }
            try {
                JSONObject jSONObjectPut = new JSONObject().put("license_key", "").put("expires_at", "").put("months", 0).put("plan_days", 0).put("remaining_days", 0).put("manual_logout", z);
                AbstractC0000a.Ill(jSONObjectPut);
                O0O0O(context, jSONObjectPut);
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused3) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused4) {
                    }
                }
            } catch (Throwable th) {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused5) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Exception unused6) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #6 {all -> 0x009b, blocks: (B:15:0x005c, B:17:0x0066, B:19:0x006b, B:21:0x0073, B:23:0x0084, B:25:0x0095), top: B:62:0x005c }] */
    public static void lI0O(Context context, boolean z) {
        RandomAccessFile randomAccessFile;
        AbstractC0000a.OO0(context, "context");
        Context applicationContext = context.getApplicationContext();
        AbstractC0000a.Ill(applicationContext);
        lI(applicationContext, z);
        synchronized (lI) {
            FileLock fileLockLock = null;
            try {
                randomAccessFile = new RandomAccessFile(new File(applicationContext.getFilesDir(), "goat_license_sync.lock"), "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                randomAccessFile = null;
            }
            try {
                new File(applicationContext.getFilesDir(), "goat_license_sync.json").delete();
            } catch (Throwable unused3) {
            }
            try {
                new File(applicationContext.getFilesDir(), "legacy_migration.json").delete();
            } catch (Throwable unused4) {
            }
            try {
                new File(applicationContext.getFilesDir(), "pc_core.pid").delete();
            } catch (Throwable unused5) {
            }
            try {
                File[] fileArrListFiles = applicationContext.getFilesDir().listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (file.isFile()) {
                            String name = file.getName();
                            AbstractC0000a.O0O(name, "getName(...)");
                            if (f1.O0IlO0(name, "goat_license_sync.json", false)) {
                                file.delete();
                            } else {
                                String name2 = file.getName();
                                AbstractC0000a.O0O(name2, "getName(...)");
                                if (name2.endsWith(".tmp")) {
                                    file.delete();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused6) {
            }
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (Exception unused7) {
                }
            }
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (Exception unused8) {
                }
            }
        }
        try {
            O0O0OO.llIlIl(new File(applicationContext.getFilesDir(), "diagnostics/outbox"));
        } catch (Throwable unused9) {
        }
        try {
            O0O0OO.llIlIl(new File(applicationContext.getFilesDir(), "diagnostics/sessions"));
        } catch (Throwable unused10) {
        }
        try {
            O0O0OO.llIlIl(new File(applicationContext.getCacheDir(), "updates"));
        } catch (Throwable unused11) {
        }
        try {
            O0O0OO.llIlIl(new File(applicationContext.getCacheDir(), "diagnostic-reports"));
        } catch (Throwable unused12) {
        }
    }

    public static String lII(Context context) {
        AbstractC0000a.OO0(context, "context");
        String strOptString = O0Il(context).optString("license_key", "");
        AbstractC0000a.O0O(strOptString, "optString(...)");
        return strOptString;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
    public static String lIl(Context context) throws NoSuchAlgorithmException {
        StringBuilder sb;
        String strLI0OlIl;
        AbstractC0000a.OO0(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("goat_license", 0);
        String string = sharedPreferences.getString("device_id", null);
        String string2 = sharedPreferences.getString("license_key", "");
        String str = string2 != null ? string2 : "";
        if (string != null && !f1.lIlIO0(string) && string.length() >= 16 && (!f1.lIlIO0(str))) {
            return string;
        }
        String strLlO0 = llO0(context);
        boolean zOO0O = OO0O(strLlO0);
        String strOOlIO0 = O0Il.OOlIO0(OOlI.llIlIl(Build.BOARD, Build.BRAND, Build.DEVICE, Build.HARDWARE, Build.MANUFACTURER, Build.MODEL, Build.FINGERPRINT), "|", null, null, null, 62);
        if (!zOO0O) {
            strLlO0 = OOlI();
            if (strLlO0.length() > 0) {
                sb = new StringBuilder("dls-dev-v2-drm|");
            } else {
                if (string != null && !f1.lIlIO0(string) && string.length() >= 16) {
                    return string;
                }
                UUID uuidRandomUUID = UUID.randomUUID();
                sb = new StringBuilder("dls-dev-v2-fb|");
                sb.append(strOOlIO0);
                sb.append("|");
                sb.append(uuidRandomUUID);
            }
            String string3 = sb.toString();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = string3.getBytes(llO0.Il);
            AbstractC0000a.O0O(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            AbstractC0000a.Ill(bArrDigest);
            strLI0OlIl = X0.lI0OlIl(IlIl.llIlIl(bArrDigest, O0O.IIl), 32);
            if (!strLI0OlIl.equals(string)) {
                sharedPreferences.edit().putString("device_id", strLI0OlIl).commit();
            }
            return strLI0OlIl;
        }
        sb = new StringBuilder("dls-dev-v2|");
        sb.append(strLlO0);
        sb.append("|");
        sb.append(strOOlIO0);
        String string4 = sb.toString();
        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
        byte[] bytes2 = string4.getBytes(llO0.Il);
        AbstractC0000a.O0O(bytes2, "getBytes(...)");
        byte[] bArrDigest2 = messageDigest2.digest(bytes2);
        AbstractC0000a.Ill(bArrDigest2);
        strLI0OlIl = X0.lI0OlIl(IlIl.llIlIl(bArrDigest2, O0O.IIl), 32);
        if (!strLI0OlIl.equals(string)) {
            sharedPreferences.edit().putString("device_id", strLI0OlIl).commit();
        }
        return strLI0OlIl;
    }

    public static boolean lIlI(Context context, String str, String str2, String str3, String str4, int i, int i2, boolean z) {
        RandomAccessFile randomAccessFile;
        AbstractC0000a.OO0(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("goat_license", 0);
        if (!f1.lIlIO0(lII(context))) {
            return false;
        }
        String string = X0.llO0IlI(str).toString();
        String string2 = X0.llO0IlI(str2).toString();
        String upperCase = X0.llO0IlI(str3).toString().toUpperCase(Locale.ROOT);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        if (upperCase.length() == 0) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (string.length() >= 16) {
            editorEdit.putString("device_id", string);
        }
        if (string2.length() >= 16) {
            editorEdit.putString("hw_fp", string2);
        }
        editorEdit.putString("license_key", upperCase);
        editorEdit.putString("expires_at", X0.llO0IlI(str4).toString());
        editorEdit.putInt("months", i < 1 ? 1 : i);
        editorEdit.putInt("plan_days", 0);
        editorEdit.putInt("remaining_days", i2 < 1 ? 1 : i2);
        editorEdit.putBoolean("manual_logout", z);
        editorEdit.commit();
        synchronized (lI) {
            FileLock fileLockLock = null;
            try {
                randomAccessFile = new RandomAccessFile(new File(context.getFilesDir(), "goat_license_sync.lock"), "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                randomAccessFile = null;
            }
            try {
                JSONObject jSONObjectPut = new JSONObject().put("license_key", upperCase).put("expires_at", X0.llO0IlI(str4).toString());
                if (i < 1) {
                    i = 1;
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("months", i).put("plan_days", 0);
                if (i2 < 1) {
                    i2 = 1;
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("remaining_days", i2).put("manual_logout", z);
                AbstractC0000a.Ill(jSONObjectPut3);
                O0O0O(context, jSONObjectPut3);
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused3) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused4) {
                    }
                }
            } catch (Throwable th) {
                if (fileLockLock != null) {
                    try {
                        fileLockLock.release();
                    } catch (Exception unused5) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (Exception unused6) {
                    throw th;
                }
            }
        }
        return true;
    }

    public static /* synthetic */ boolean lIlIl(Context context, String str, String str2, String str3, String str4, int i, String str5, JSONObject jSONObject, String str6, String str7, int i2) {
        String str8;
        String str9 = (i2 & 32) != 0 ? "" : str4;
        int i3 = (i2 & 64) != 0 ? 0 : i;
        String str10 = (i2 & 256) != 0 ? "" : str5;
        JSONObject jSONObject2 = (i2 & 512) != 0 ? null : jSONObject;
        if ((i2 & 1024) != 0) {
            String string = UUID.randomUUID().toString();
            AbstractC0000a.O0O(string, "toString(...)");
            str8 = string;
        } else {
            str8 = str6;
        }
        return IlIlI(context, "error", str, str2, str3, str9, i3, 0.0d, str10, jSONObject2, str8, (i2 & 2048) != 0 ? null : str7);
    }

    public static boolean lIll(String str) {
        if (str == null) {
            str = "";
        }
        String string = X0.llO0IlI(str).toString();
        Locale locale = Locale.ROOT;
        AbstractC0000a.O0O(locale, "ROOT");
        String lowerCase = string.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0) {
            return false;
        }
        return X0.IlIlII(lowerCase, "tại một thời điểm chỉ 1 thiết bị", false) || X0.IlIlII(lowerCase, "phiên này đã tự dừng", false) || X0.IlIlII(lowerCase, "mã phiên chạy không khớp", false) || X0.IlIlII(lowerCase, "trùng key", false);
    }

    public static S0 ll(Context context) {
        S0 s0;
        String string = X0.llO0IlI(lII(context)).toString();
        Locale locale = Locale.US;
        AbstractC0000a.O0O(locale, "US");
        String upperCase = string.toUpperCase(locale);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        if (f1.lIlIO0(upperCase)) {
            return new S0(false, null, 0, 0, 0, 0, 0, 0, null, 0, false, false, "Chưa có key bản quyền", 4094);
        }
        try {
            int i = 1;
            C0025m0 c0025m0O00 = O00("/api/licenses/daily_stats", new JSONObject().put("key", upperCase).put("device_id", lIl(context)).put("hw_fp", llI(context)), true, upperCase);
            int iIntValue = ((Number) c0025m0O00.Il).intValue();
            JSONObject jSONObject = (JSONObject) c0025m0O00.lI;
            if (200 > iIntValue || iIntValue >= 300 || !jSONObject.optBoolean("valid", false)) {
                String strOptString = jSONObject.optString("error", "Không đồng bộ được kết quả trận đấu (HTTP " + iIntValue + ")");
                boolean zO0O0 = O0O0(iIntValue, jSONObject);
                if (zO0O0) {
                    lI0O(context, false);
                }
                boolean z = zO0O0 || (iIntValue == 403 && IlII(strOptString));
                AbstractC0000a.Ill(strOptString);
                s0 = new S0(false, null, 0, 0, 0, 0, 0, 0, null, iIntValue, z, zO0O0, strOptString, 510);
            } else {
                String strOptString2 = jSONObject.optString("expires_at", "");
                AbstractC0000a.O0O(strOptString2, "optString(...)");
                String string2 = X0.llO0IlI(strOptString2).toString();
                if (string2.length() > 0) {
                    int iOptInt = jSONObject.optInt("months", 1);
                    int iOptInt2 = jSONObject.optInt("days", 0);
                    IIllI(context, upperCase, string2, iOptInt, jSONObject.optInt("remaining_days", iOptInt2 > 0 ? iOptInt2 : iOptInt * 30), iOptInt2);
                }
                int iOptInt3 = jSONObject.optInt(jSONObject.has("played") ? "played" : "today_matches", 0);
                int i2 = iOptInt3 < 0 ? 0 : iOptInt3;
                int iOptInt4 = jSONObject.optInt("limit", 240);
                if (iOptInt4 < 1) {
                    iOptInt4 = 1;
                }
                int iOptInt5 = jSONObject.optInt("yesterday_played", 0);
                int i3 = iOptInt5 < 0 ? 0 : iOptInt5;
                int iOptInt6 = jSONObject.optInt("wins", 0);
                int i4 = iOptInt6 < 0 ? 0 : iOptInt6;
                int iOptInt7 = jSONObject.optInt("draws", 0);
                int i5 = iOptInt7 < 0 ? 0 : iOptInt7;
                int iOptInt8 = jSONObject.optInt("losses", 0);
                int i6 = iOptInt8 < 0 ? 0 : iOptInt8;
                String strOptString3 = jSONObject.optString("stats_day_key", "");
                AbstractC0000a.O0O(strOptString3, "optString(...)");
                String string3 = X0.llO0IlI(strOptString3).toString();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("history");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    int i7 = 0;
                    while (i7 < length) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
                        if (jSONObjectOptJSONObject != null) {
                            lI0O li0o = lIll.Il;
                            jSONObjectOptJSONObject.optString("mode", "career");
                            li0o.getClass();
                            int i8 = i2 - i7;
                            if (i8 < i) {
                                i8 = i;
                            }
                            int iOptInt9 = jSONObjectOptJSONObject.optInt("match", i8);
                            if (iOptInt9 < i) {
                                iOptInt9 = i;
                            }
                            arrayList.add(new C0005c0(iOptInt9, jSONObjectOptJSONObject.optInt("our_goals", 0), jSONObjectOptJSONObject.optInt("opp_goals", 0), "Career"));
                        }
                        i7++;
                        jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                        i = 1;
                    }
                }
                s0 = new S0(true, string3, i2, iOptInt4, i3, i4, i5, i6, arrayList, iIntValue, false, false, null, 7168);
            }
            return s0;
        } catch (Exception e) {
            return new S0(false, null, 0, 0, 0, 0, 0, 0, null, 0, false, false, "Không kết nối được server: " + e.getMessage(), 4094);
        }
    }

    public static String llI(Context context) throws NoSuchAlgorithmException {
        AbstractC0000a.OO0(context, "context");
        int i = 0;
        SharedPreferences sharedPreferences = context.getSharedPreferences("goat_license", 0);
        String string = sharedPreferences.getString("license_key", "");
        if (string == null) {
            string = "";
        }
        String string2 = sharedPreferences.getString("hw_fp", null);
        int i2 = 1;
        if (string2 != null && !f1.lIlIO0(string2) && string2.length() >= 16 && (!f1.lIlIO0(string))) {
            return string2;
        }
        String strLlO0 = llO0(context);
        if (!OO0O(strLlO0) && !(!f1.lIlIO0(string))) {
            String strOOlI = OOlI();
            strLlO0 = strOOlI.length() > 0 ? "drm:".concat(strOOlI) : "dev:".concat(lIl(context));
        }
        String str = strLlO0;
        String str2 = Build.BOARD;
        String str3 = Build.BRAND;
        String str4 = Build.DEVICE;
        String str5 = Build.HARDWARE;
        String str6 = Build.MANUFACTURER;
        String str7 = Build.MODEL;
        String str8 = Build.FINGERPRINT;
        String[] strArr = Build.SUPPORTED_ABIS;
        AbstractC0000a.O0O(strArr, "SUPPORTED_ABIS");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int length = strArr.length;
        int i3 = 0;
        while (i < length) {
            String str9 = strArr[i];
            String[] strArr2 = strArr;
            int i4 = i3 + 1;
            if (i4 > i2) {
                sb.append((CharSequence) ",");
            }
            AbstractC0000a.Il(sb, str9, null);
            i++;
            i3 = i4;
            i2 = 1;
            strArr = strArr2;
        }
        sb.append((CharSequence) "");
        String string3 = sb.toString();
        AbstractC0000a.O0O(string3, "toString(...)");
        String strOOlIO0 = O0Il.OOlIO0(OOlI.llIlIl(str, str2, str3, str4, str5, str6, str7, str8, string3), "|", null, null, null, 62);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = strOOlIO0.getBytes(llO0.Il);
        AbstractC0000a.O0O(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        AbstractC0000a.Ill(bArrDigest);
        String strLI0OlIl = X0.lI0OlIl(IlIl.llIlIl(bArrDigest, O0O.llI), 32);
        if (!strLI0OlIl.equals(string2)) {
            sharedPreferences.edit().putString("hw_fp", strLI0OlIl).commit();
        }
        return strLI0OlIl;
    }

    public static boolean llII() {
        String str = Build.FINGERPRINT;
        AbstractC0000a.O0O(str, "FINGERPRINT");
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
        String str2 = Build.MODEL;
        AbstractC0000a.O0O(str2, "MODEL");
        String lowerCase2 = str2.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase2, "toLowerCase(...)");
        String str3 = Build.HARDWARE;
        AbstractC0000a.O0O(str3, "HARDWARE");
        String lowerCase3 = str3.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase3, "toLowerCase(...)");
        String str4 = Build.PRODUCT;
        AbstractC0000a.O0O(str4, "PRODUCT");
        String lowerCase4 = str4.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase4, "toLowerCase(...)");
        String str5 = Build.BRAND;
        AbstractC0000a.O0O(str5, "BRAND");
        String lowerCase5 = str5.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase5, "toLowerCase(...)");
        String str6 = Build.BOARD;
        AbstractC0000a.O0O(str6, "BOARD");
        String lowerCase6 = str6.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase6, "toLowerCase(...)");
        String str7 = Build.DEVICE;
        AbstractC0000a.O0O(str7, "DEVICE");
        String lowerCase7 = str7.toLowerCase(locale);
        AbstractC0000a.O0O(lowerCase7, "toLowerCase(...)");
        return X0.IlIlII(lowerCase, "generic", false) || X0.IlIlII(lowerCase, "unknown", false) || X0.IlIlII(lowerCase2, "emulator", false) || X0.IlIlII(lowerCase2, "android sdk built for", false) || X0.IlIlII(lowerCase3, "goldfish", false) || X0.IlIlII(lowerCase3, "ranchu", false) || X0.IlIlII(lowerCase3, "vbox", false) || X0.IlIlII(lowerCase3, "redroid", false) || X0.IlIlII(lowerCase3, "ttvm", false) || X0.IlIlII(lowerCase3, "mumu", false) || X0.IlIlII(lowerCase3, "nemu", false) || X0.IlIlII(lowerCase4, "sdk", false) || X0.IlIlII(lowerCase4, "vbox", false) || X0.IlIlII(lowerCase4, "nox", false) || X0.IlIlII(lowerCase4, "bluestacks", false) || X0.IlIlII(lowerCase4, "ldplayer", false) || X0.IlIlII(lowerCase4, "mumu", false) || X0.IlIlII(lowerCase4, "nemu", false) || X0.IlIlII(lowerCase6, "vbox", false) || X0.IlIlII(lowerCase7, "ttvm", false) || X0.IlIlII(lowerCase5, "generic", false);
    }

    public static void llIIl(llO0lI llo0li, Context context, boolean z) {
        boolean z2;
        boolean z3;
        AbstractC0000a.OO0(context, "context");
        Context applicationContext = context.getApplicationContext();
        AbstractC0000a.Ill(applicationContext);
        if (f1.lIlIO0(lII(applicationContext))) {
            llo0li.II(new S0(false, null, 0, 0, 0, 0, 0, 0, null, 0, false, false, "Chưa có key bản quyền", 4094), null);
            return;
        }
        synchronized (IlI) {
            try {
                z2 = true;
                if (lIl) {
                    if (IIl) {
                        z3 = llI || z;
                    } else {
                        z3 = z;
                    }
                    llI = z3;
                    IIl = true;
                    llO0lI llo0li2 = Ill;
                    Ill = llo0li2 == null ? llo0li : new llIlIlI(llo0li2, llo0li, 3);
                    z2 = false;
                } else {
                    lIl = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            lII.execute(new RunnableC0008e(llo0li, applicationContext, z));
        }
    }

    public static String llO0(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (string == null) {
            string = "";
        }
        return X0.llO0IlI(string).toString();
    }

    public final C0006d Il(Context context, String str, boolean z) throws NoSuchAlgorithmException {
        StringBuilder sb;
        AbstractC0000a.OO0(context, "context");
        String upperCase = X0.llO0IlI(str).toString().toUpperCase(Locale.ROOT);
        AbstractC0000a.O0O(upperCase, "toUpperCase(...)");
        if (f1.lIlIO0(upperCase)) {
            return new C0006d(false, "Vui lòng nhập Key", null, 0, 0, null, false, 124);
        }
        AtomicLong atomicLong = f42O0;
        long j = atomicLong.get();
        String strLIl = lIl(context);
        String strLlI = llI(context);
        C0025m0 c0025m0IIO0 = IIO0(context);
        String str2 = (String) c0025m0IIO0.Il;
        long jLongValue = ((Number) c0025m0IIO0.lI).longValue();
        try {
            JSONObject jSONObjectPut = new JSONObject().put("key", upperCase).put("device_id", strLIl).put("hw_fp", strLlI);
            if (str2.length() > 0) {
                jSONObjectPut.put("game_version", str2).put("game_version_code", jLongValue).put("abi", Ill()).put("device_model", IIl());
            }
            C0025m0 c0025m0IlIl = IlIl(this, "/api/licenses/activate", jSONObjectPut, null, 12);
            int iIntValue = ((Number) c0025m0IlIl.Il).intValue();
            JSONObject jSONObject = (JSONObject) c0025m0IlIl.lI;
            if (z && atomicLong.get() != j) {
                return new C0006d(false, "Đã hủy kiểm tra bản quyền", null, 0, 0, null, false, 124);
            }
            if (200 > iIntValue || iIntValue >= 300 || !jSONObject.optBoolean("valid", false)) {
                boolean zO0O0 = O0O0(iIntValue, jSONObject);
                if (zO0O0) {
                    lI0O(context, false);
                }
                String strOptString = jSONObject.optString("error", "Key không hợp lệ (HTTP " + iIntValue + ")");
                AbstractC0000a.O0O(strOptString, "optString(...)");
                return new C0006d(false, strOptString, null, 0, 0, null, zO0O0, 60);
            }
            String strOptString2 = jSONObject.optString("expires_at", "");
            int iOptInt = jSONObject.optInt("months", 1);
            int iOptInt2 = jSONObject.optInt("days", 0);
            int iOptInt3 = jSONObject.optInt("remaining_days", iOptInt2 > 0 ? iOptInt2 : iOptInt * 30);
            AbstractC0000a.Ill(strOptString2);
            IIllI(context, upperCase, strOptString2, iOptInt, iOptInt3, iOptInt2);
            if (1 > iOptInt2 || iOptInt2 >= 30) {
                sb = new StringBuilder();
                sb.append(iOptInt);
                sb.append(" tháng");
            } else {
                sb = new StringBuilder();
                sb.append(iOptInt2);
                sb.append(" ngày");
            }
            return new C0006d(true, "Kích hoạt thành công (" + sb.toString() + ")", strOptString2, iOptInt, iOptInt3, upperCase, false, 64);
        } catch (Exception e) {
            return new C0006d(false, "Không kết nối được server: " + e.getMessage(), null, 0, 0, null, false, 124);
        }
    }
}
