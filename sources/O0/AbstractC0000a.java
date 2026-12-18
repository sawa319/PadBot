package O0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import android.view.InputEvent;
import android.view.MotionEvent;
import com.goat.app.ApkFileProvider;
import com.goat.app.GoatForegroundService;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: O0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class AbstractC0000a {
    public static final byte[][] Il = {new byte[]{19, 13, 109, -119, 12, -33, -115, 104, 10, 112, 98, 119, 39, 46, 15, 23, -92, -63, 105, -99, -75, -22, 24, -23, -6, -4, 116, 110, 38, 118, 87, 47}, new byte[]{-85, -114, 94, -25, -88, 106, 12, -116, -108, 59, 122, 23, -121, 51, 69, 13, 104, 96, -68, -108, 66, -28, -40, -54, -89, 92, 103, -55, -96, -104, -91, -27}, new byte[]{114, 33, -80, 25, 15, -13, -128, 31, 18, -10, 60, -105, 120, -106, 55, -65, -26, -12, 58, -80, 53, 18, -126, -20, 3, -21, 35, 54, -42, 64, -59, 81}, new byte[]{-28, -91, 120, 9, 41, -82, 106, -106, -40, 114, -125, -2, -19, 60, 98, -35, 61, -28, 126, 18, 52, -89, -110, 98, 87, 94, -111, 115, 122, 27, -17, -23}};
    public static final byte[][] lI = {new byte[]{-114, 110, 22, -76, 43, 118, 104, 24, -38, 6, 101, -50, -21, -125, -73, 29, -44, 80, 53, -25, 66, -64, -28, 8, -46, -67, -59, -33, -4, -12, 8, -2}, new byte[]{-43, -64, -42, -33, 0, -57, -38, -91, -55, -36, -44, 44, -125, 78, 127, -73, 92, -24, 23, 1, -103, -18, -46, 111, -54, -43, 29, -55, 120, -7, 46, 42}, new byte[]{121, -66, 21, -68, -111, 30, -15, 67, 52, 55, 62, -101, 9, -115, 120, -47, 34, -39, 98, 0, 52, 76, -106, -33, 121, -46, -7, -27, -41, -123, 106, -110}, new byte[]{-110, -124, -19, -53, 12, -10, 4, 112, 24, 81, -9, -88, 15, 44, 31, 24, 114, -6, -126, 51, -62, -67, -21, 76, -22, 15, -56, 96, -74, -3, 108, -37}};
    public static final byte[] II = {-70, -14, 44, -80, -25, -80, 64, -111, -117, 66, -114, -94, 7, 112, -119, 88};
    public static final byte[] ll = {-65, -7, 57, -61, 126, -75, -114, 14, 59, 44, -6, 101, -44, -110, -125, -102};

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final byte[] f37O0 = {-43, 102, 88, 79, 41, -41, 82, -100, 105, 101, 108, 81, 50, -78, 106, 112, 120, -105, -51, 94, -46, -105, 95, -96, 9, 122, -45, -30, 29, -14, 31, 97};
    public static final byte[] OO = {-90, 2, 98, -114, 88, -56, -10, -37, -121, 21, -80, -39, -51, 73, 88, -102, 112, 70, 104, -111, 27, -97, 46, 42, -50, -102, 43, 64, -37, 96, -45, 100};
    public static final byte[] IlI = {-23, 124, -38, 119, 36, 84, -113, 94, 74, -29, -119, -26, 27, -75, -78, 30};
    public static final byte[] lIl = {127, 112, 76, -41, -57, 84, 73, -86, 59, -18, 116, -85, 46, -127, -79, -66};
    public static final byte[][] IIl = {new byte[]{-119, 100, -125, 14, -101, 105, -42, -12, 56, 86, 82, -24, -92, -27, 49, 89, 81, -92, -71, -128, 17, -105, -41, -128, -52, 100, 55, -95, 18, -109, -127, 16}, new byte[]{-111, 101, -67, 126, 65, 29, 40, -45, 4, -12, 50, -44, 93, -17, 27, 10, -46, 78, 3, 27, 123, -15, 115, 12, -48, 40, 54, 28, -14, 66, 78, 38}, new byte[]{43, -40, -54, -12, -80, -42, -105, -80, -98, -90, 40, -113, -7, 61, 115, 22, -40, 118, -117, 103, -1, 13, 109, -47, 85, -105, -101, 74, -27, 9, 13, 122}, new byte[]{-121, 65, -12, 26, -112, -66, 63, -125, -34, 112, -59, -53, 96, 116, 60, -70, -41, 18, 92, -88, -19, 46, 51, -44, -13, 114, 125, 27, -61, -65, -118, -31}};
    public static final byte[][] llI = {new byte[]{42, 72, 16, 122, 59, 106, 75, -73, -66, 35, -60, 54, -48, -66, -82, 18, -38, 31, -123, 17, -43, 122, -8, -125, 117, -82, -29, 117, -55, -57, -63, -114}, new byte[]{-110, -121, -101, -49, 16, -20, 73, 97, -69, 27, -14, 61, -63, -44, 88, -15, 27, -59, 12, -28, 35, -128, 118, 18, -22, -52, -3, -72, -85, 54, -99, -70}, new byte[]{-25, 54, 92, -69, 105, -45, -62, -113, -109, 66, -125, 61, -95, 3, -104, 44, 37, -43, 32, -56, -50, 75, -17, 0, 39, 103, -55, 64, -57, 112, 39, 7}, new byte[]{63, 43, 118, -44, -111, 13, -18, -118, -23, 44, -28, 92, 16, 42, 45, -90, 126, -99, 18, -89, 117, -53, -9, 85, -104, 111, -34, -49, -51, 125, -78, 86}};
    public static final byte[] Ill = {-73, 3, 71, -44, 35, 79, -65, 127, 127, 109, 17, 125, -74, 42, -87, 71};
    public static final byte[] lII = {102, -25, -72, -92, 61, -61, -41, -49, 22, 18, 42, 2, -128, -31, 29, -81};
    public static final byte[] O0O = {-24, 73, 58, -123, 16, 17, 67, 9, -18, -3, -97, -56, 37, 48, -9, -35, -65, 39, -41, -53, 62, -13, 62, -83, -4, 69, 52, 48, -17, -128, 123, 105};
    public static final byte[] OO0 = {57, 44, -39, 106, 46, 34, -126, -9, -19, 52, 53, -27, 112, 85, -67, -118, 48, -66, -27, 40, 1, 16, -85, -59, 5, 12, 35, 11, -29, 21, -69, 73};
    public static final byte[] O00 = {21, -16, 89, -15, -66, 97, 44, -2, -41, 27, -57, -80, -4, 70, -3, 62};
    public static final byte[] IlIl = {109, -118, 71, 41, -32, 14, -11, 16, -81, 61, 54, 72, -25, 93, -122, 121};
    public static final byte[] lIlI = {84, 80, -80, 117, 30, -89, -29, 105, -116, -70, -30, 82, 102, -36, -111, -29, -106, -53, 85, -16, 46, 36, 53, 126, -102, 55, 92, 78, 87, -52, 108, 101};
    public static final byte[] IIll = {-67, -103, -6, 11, -36, -56, -34, -31, -10, -13, 31, 47, -39, -123, -57, 102, -42, -103, -89, 5, 17, -7, -2, -111, 38, -55, 113, 127, -81, 108, -24, 27};
    public static final byte[] llII = {30, -57, 55, -37, -85, -100, 122, -84, -9, 21, 85, -10, -34, -27, -42, -123};
    public static final byte[] IlII = {13, 75, 20, 3, 22, -78, -29, 91, 23, -117, 42, -115, 60, 61, 79, 24};
    public static final Object[] lIll = new Object[0];

    public static String II(Context context) {
        OO0(context, "context");
        return context.getPackageName() + ".apkprovider";
    }

    public static Uri IIO0(Context context, File file) {
        OO0(context, "context");
        Uri uri = Uri.parse("content://" + II(context) + "/reports/" + file.getName());
        O0O(uri, "parse(...)");
        return uri;
    }

    public static String IIl(String str, int i, String str2) {
        OO0(str2, "runId");
        Pattern patternCompile = Pattern.compile("[^A-Za-z0-9]");
        O0O(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        O0O(strReplaceAll, "replaceAll(...)");
        if (strReplaceAll.length() == 0) {
            strReplaceAll = "USR1";
        }
        return IlI(i, str2, false) + "if [ -n \"$target_pids\" ]; then kill -" + strReplaceAll + " $target_pids 2>/dev/null || true; fi";
    }

    public static final String IIlO0(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        while (true) {
            int i = reader.read(cArr);
            if (i < 0) {
                String string = stringWriter.toString();
                O0O(string, "toString(...)");
                return string;
            }
            stringWriter.write(cArr, 0, i);
        }
    }

    public static k1 IIlO0l(boolean z, String str, lI0OIl li0oil, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        k1 k1Var = new k1(li0oil);
        k1Var.setDaemon(true);
        if (str != null) {
            k1Var.setName(str);
        }
        if (z) {
            k1Var.start();
        }
        return k1Var;
    }

    public static final void IIll(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th != th2) {
                    Integer num = AbstractC0002b.Il;
                    if (num == null || num.intValue() >= 19) {
                        th.addSuppressed(th2);
                        return;
                    }
                    Method method = AbstractC0027n0.Il;
                    if (method != null) {
                        method.invoke(th, th2);
                    }
                }
            }
        }
    }

    public static AbstractC0000a IIllI(Context context, File file, C0014h c0014h) {
        O0O0IlI o0O0IlI;
        AbstractC0000a abstractC0000a;
        AbstractC0000a o0O0IlI2;
        OO0(context, "context");
        if (!file.isFile() || file.length() < 1024) {
            return new O0O0IlI("Không tìm thấy tệp APK đã tải.");
        }
        try {
            if (lI0O.lI(context).Il) {
                int i = GoatForegroundService.lI0O;
                llIIll(context, "com.goat.app.ACTION_STOP");
                Thread.sleep(300L);
            }
        } catch (Exception unused) {
        }
        c0014h.lI("Đang cài đặt tự động qua Root...");
        C0050z0 c0050z0 = C0050z0.Il;
        C0050z0.O0(context);
        try {
            Process processIIll = C0050z0.IIll();
            String absolutePath = file.getAbsolutePath();
            O0O(absolutePath, "getAbsolutePath(...)");
            String str = "'" + f1.llIIO0(absolutePath, "'", "'\\''", false) + "'";
            String packageName = context.getPackageName();
            O0O(packageName, "getPackageName(...)");
            String str2 = "'" + f1.llIIO0(packageName, "'", "'\\''", false) + "'";
            String strConcat = Y0.IIlIlI("\n            export PATH=\"/system/bin:/system/xbin:/vendor/bin:/sbin:$PATH\"\n            if [ \"$(id -u)\" != \"0\" ]; then\n              echo \"NO_ROOT\"\n              exit 0\n            fi\n            TMP_APK=/data/local/tmp/goat_update.apk\n            DONE_F=/data/local/tmp/goat_update.done\n            ERR_F=/data/local/tmp/goat_update.err\n            rm -f \"$TMP_APK\" \"$DONE_F\" \"$ERR_F\"\n            if ! cp " + str + " \"$TMP_APK\" 2>/dev/null; then\n              echo \"ERR:Không sao chép được APK sang /data/local/tmp\"\n              exit 0\n            fi\n            chmod 644 \"$TMP_APK\" 2>/dev/null || true\n            (\n              trap '' HUP PIPE\n              sleep 0.25\n              out=$(pm install -r -S " + file.length() + " < \"$TMP_APK\" 2>&1)\n              rc=$?\n              if [ \"$rc\" -ne 0 ] || ! printf '%s' \"$out\" | grep -q \"Success\"; then\n                if ! printf '%s' \"$out\" | grep -q \"INSTALL_FAILED_UPDATE_INCOMPATIBLE\"; then\n                  out2=$(pm install -r \"$TMP_APK\" 2>&1)\n                  rc2=$?\n                  if [ \"$rc2\" -eq 0 ] && printf '%s' \"$out2\" | grep -q \"Success\"; then\n                    out=\"$out2\"\n                    rc=0\n                  elif [ -n \"$out2\" ]; then\n                    out=\"$out2\"\n                  fi\n                fi\n              fi\n              rm -f \"$TMP_APK\"\n              if [ \"$rc\" -eq 0 ] && printf '%s' \"$out\" | grep -q \"Success\"; then\n                echo \"OK\" > \"$DONE_F\"\n                sleep 0.7\n                am start -f 0x10000000 -n " + str2 + "/.MainActivity >/dev/null 2>&1 || monkey -p " + str2 + " -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1\n                sleep 0.5\n                rm -f \"$DONE_F\"\n              else\n                printf '%s\\n' \"$out\" > \"$ERR_F\"\n              fi\n            ) </dev/null >/dev/null 2>&1 &\n            i=0\n            while [ \"$i\" -lt 70 ]; do\n              if [ -f \"$DONE_F\" ]; then\n                rm -f \"$DONE_F\"\n                echo \"DONE\"\n                exit 0\n              fi\n              if [ -f \"$ERR_F\" ]; then\n                err=$(tr '\\n' ' ' < \"$ERR_F\" 2>/dev/null)\n                rm -f \"$ERR_F\"\n                echo \"ERR:$err\"\n                exit 0\n              fi\n              sleep 0.5\n              i=$((i + 1))\n            done\n            echo \"TIMEOUT\"\n            exit 0\n        ").concat("\n");
            try {
                try {
                    OutputStream outputStream = processIIll.getOutputStream();
                    O0O(outputStream, "getOutputStream(...)");
                    Charset charset = llO0.Il;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, charset), 8192);
                    try {
                        bufferedWriter.write(strConcat);
                        Object obj = null;
                        IIll(bufferedWriter, null);
                        ArrayList arrayList = new ArrayList();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processIIll.getInputStream(), charset));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                String string = X0.llO0IlI(line).toString();
                                if (string.length() > 0) {
                                    arrayList.add(string);
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    IIll(bufferedReader, th);
                                    throw th2;
                                }
                            }
                        }
                        IIll(bufferedReader, null);
                        lIllIl(processIIll, 5L, TimeUnit.SECONDS);
                        if (!arrayList.isEmpty()) {
                            obj = arrayList.get(arrayList.size() - 1);
                        }
                        String strSubstring = (String) obj;
                        if (strSubstring == null) {
                            strSubstring = "";
                        }
                        if (strSubstring.equals("DONE")) {
                            abstractC0000a = IlIlO0I.O0O0;
                        } else {
                            if (f1.O0IlO0(strSubstring, "ERR:", false)) {
                                if (f1.O0IlO0(strSubstring, "ERR:", false)) {
                                    strSubstring = strSubstring.substring(4);
                                    O0O(strSubstring, "substring(...)");
                                }
                                String string2 = X0.llO0IlI(strSubstring).toString();
                                if (X0.IlIlII(string2, "INSTALL_FAILED_UPDATE_INCOMPATIBLE", true) || X0.IlIlII(string2, "INSTALL_FAILED_DUPLICATE_PERMISSION", true)) {
                                    o0O0IlI2 = new lIlIO0l(string2);
                                } else {
                                    if (string2.length() == 0) {
                                        string2 = "Lỗi cài đặt Root";
                                    }
                                    o0O0IlI2 = new O0O0IlI(string2);
                                }
                            } else {
                                if (strSubstring.length() == 0) {
                                    strSubstring = "Không thể cài đặt tự động qua Root";
                                }
                                o0O0IlI2 = new O0O0IlI(strSubstring);
                            }
                            abstractC0000a = o0O0IlI2;
                        }
                        try {
                            processIIll.destroy();
                        } catch (Exception unused2) {
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            IIll(bufferedWriter, th3);
                            throw th4;
                        }
                    }
                } catch (Exception e) {
                    o0O0IlI = new O0O0IlI("Lỗi tiến trình Root: " + e.getMessage());
                    try {
                        processIIll.destroy();
                    } catch (Exception unused3) {
                    }
                    abstractC0000a = o0O0IlI;
                }
                if ((abstractC0000a instanceof IlIlO0I) || (abstractC0000a instanceof lIlIO0l)) {
                    return abstractC0000a;
                }
                c0014h.lI("Đang mở trình cài đặt Android...");
                try {
                    int i2 = ApkFileProvider.Il;
                    Uri uri = Uri.parse("content://" + II(context) + "/goat.apk");
                    O0O(uri, "parse(...)");
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setDataAndType(uri, "application/vnd.android.package-archive");
                    intent.addFlags(1);
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                    return OO0OlIl.O0O0;
                } catch (Exception e2) {
                    return new O0O0IlI("Không mở được trình cài đặt Android: " + e2.getMessage());
                }
            } catch (Throwable th5) {
                try {
                    processIIll.destroy();
                } catch (Exception unused4) {
                }
                throw th5;
            }
        } catch (Exception e3) {
            o0O0IlI = new O0O0IlI("Không có quyền Root: " + e3.getMessage());
        }
    }

    public static void IIllII(RuntimeException runtimeException) {
        String name = AbstractC0000a.class.getName();
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (name.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static void Il(StringBuilder sb, Object obj, IIlO0I iIlO0I) {
        CharSequence charSequenceValueOf;
        if (iIlO0I == null) {
            if (!(obj == null ? true : obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    sb.append(((Character) obj).charValue());
                    return;
                }
                charSequenceValueOf = String.valueOf(obj);
            }
            sb.append(charSequenceValueOf);
        }
        obj = iIlO0I.lI(obj);
        charSequenceValueOf = (CharSequence) obj;
        sb.append(charSequenceValueOf);
    }

    public static String IlI(int i, String str, boolean z) {
        OO0(str, "runId");
        String strLIlIlI = lIlIlI(str);
        StringBuilder sb = new StringBuilder("target_pids=\"\"; ");
        if (i > 0) {
            sb.append("if [ -d /proc/" + i + " ]; then target_pids=\"" + i + "\"; fi; ");
        }
        if (strLIlIlI.length() > 0) {
            List list = H0.llII;
            sb.append("if [ -z \"$target_pids\" ]; then for p in $(pidof libgoat_core.so 2>/dev/null); do if tr '\\0' '\\n' < \"/proc/$p/environ\" 2>/dev/null | grep -Fq " + OO0OO0("GOAT_RUN_ID=".concat(strLIlIlI)) + "; then target_pids=\"$target_pids $p\"; fi; done; fi; ");
        }
        if (z) {
            sb.append("if [ -z \"$target_pids\" ]; then target_pids=$(pidof libgoat_core.so 2>/dev/null); fi; ");
        }
        String string = sb.toString();
        O0O(string, "toString(...)");
        return string;
    }

    public static float IlII(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static void IlIIlI(Context context, String str) {
        OO0(context, "context");
        Intent intentPutExtra = new Intent(context, (Class<?>) GoatForegroundService.class).setAction("com.goat.app.ACTION_UPDATE_TRANSFER_SEARCH").putExtra("transfer_search", X0.llO0IlI(str).toString());
        O0O(intentPutExtra, "putExtra(...)");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intentPutExtra);
            } else {
                context.startService(intentPutExtra);
            }
        } catch (Exception unused) {
        }
    }

    public static void IlIl(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("fromIndex: " + i + ", toIndex: " + i2 + ", size: " + i3);
        }
        if (i <= i2) {
            return;
        }
        throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
    }

    public static String IlIlI(String str, int i) {
        OO0(str, "versionName");
        String string = X0.llO0IlI(str).toString();
        if (string.length() > 0) {
            return f1.O0IlO0(string, "v", true) ? string : "v".concat(string);
        }
        if (i <= 0) {
            return "v?";
        }
        return "v" + i;
    }

    public static String IlIlIl(String str) {
        OO0(str, "raw");
        String lowerCase = X0.llO0IlI(str).toString().toLowerCase(Locale.ROOT);
        O0O(lowerCase, "toLowerCase(...)");
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (('0' <= cCharAt && cCharAt < ':') || ('a' <= cCharAt && cCharAt < 'g')) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        O0O(string, "toString(...)");
        return string.length() == 64 ? string : "";
    }

    public static String IlO0(String str, String str2) {
        String strSubstring;
        OO0(str, "stageDir");
        OO0(str2, "binSha256");
        String strIlIlIl = IlIlIl(str2);
        if (strIlIlIl.length() >= 16) {
            strSubstring = strIlIlIl.substring(0, 16);
            O0O(strSubstring, "substring(...)");
        } else {
            strSubstring = "cur";
        }
        return X0.O0IlIlI(str, '/') + "/.goat_core_" + strSubstring;
    }

    public static String IlO0Il(Throwable th) {
        OO0(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        O0O(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e1 A[Catch: all -> 0x00df, TryCatch #6 {all -> 0x00df, blocks: (B:16:0x0086, B:18:0x009d, B:20:0x00a6, B:22:0x00ae, B:24:0x00bd, B:26:0x00cc, B:32:0x00e1, B:33:0x00e4, B:34:0x00e6, B:35:0x00ea, B:37:0x00f0, B:38:0x00f7, B:40:0x0122, B:47:0x012b, B:48:0x012e, B:49:0x012f, B:50:0x0137, B:52:0x0148, B:54:0x0151, B:56:0x0162, B:57:0x0165, B:58:0x0167, B:61:0x0179, B:62:0x017b, B:63:0x017f, B:66:0x0187, B:67:0x018d, B:69:0x01cd, B:70:0x01d5, B:72:0x01e6, B:73:0x01fa), top: B:96:0x0086, outer: #2, inners: #1, #5 }] */
    public static File IlO0l(Context context) throws Exception {
        List<File> listIIllIl;
        int i = 2;
        int i2 = 1;
        OO0(context, "context");
        File file = new File(context.getCacheDir(), "diagnostic-reports");
        file.mkdirs();
        Object[] objArrListFiles = file.listFiles();
        if (objArrListFiles != null) {
            O0O0O0 o0o0o0 = new O0O0O0(i2);
            if (objArrListFiles.length != 0) {
                objArrListFiles = Arrays.copyOf(objArrListFiles, objArrListFiles.length);
                O0O(objArrListFiles, "copyOf(...)");
                if (objArrListFiles.length > 1) {
                    Arrays.sort(objArrListFiles, o0o0o0);
                }
            }
            List listAsList = Arrays.asList(objArrListFiles);
            O0O(listAsList, "asList(...)");
            Iterator it = O0Il.lIlIO0(listAsList, 2).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        File file2 = new File(file, "incident-" + UUID.randomUUID() + ".zip");
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2), 8192));
            try {
                JSONArray jSONArray = new JSONArray();
                File[] fileArrListFiles = new File(context.getFilesDir(), "diagnostics/sessions").listFiles();
                if (fileArrListFiles != null) {
                    ArrayList<File> arrayList = new ArrayList();
                    for (File file3 : fileArrListFiles) {
                        if (file3.isFile()) {
                            String name = file3.getName();
                            O0O(name, "getName(...)");
                            if (name.endsWith(".jsonl")) {
                                arrayList.add(file3);
                            } else {
                                String name2 = file3.getName();
                                O0O(name2, "getName(...)");
                                if (name2.endsWith(".jsonl.previous")) {
                                    arrayList.add(file3);
                                } else {
                                    String name3 = file3.getName();
                                    O0O(name3, "getName(...)");
                                    if (name3.endsWith(".meta.json")) {
                                        arrayList.add(file3);
                                    }
                                }
                            }
                        }
                    }
                    for (File file4 : arrayList) {
                        try {
                            Ill(file4);
                            FileInputStream fileInputStream = new FileInputStream(file4);
                            try {
                                zipOutputStream.putNextEntry(new ZipEntry("sessions/" + file4.getName()));
                                O0OO(fileInputStream, zipOutputStream, 8192);
                                zipOutputStream.closeEntry();
                                IIll(fileInputStream, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    IIll(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (FileNotFoundException unused) {
                            jSONArray.put(file4.getName());
                        }
                    }
                }
                File[] fileArrListFiles2 = new File(context.getFilesDir(), "diagnostics/outbox").listFiles();
                if (fileArrListFiles2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file5 : fileArrListFiles2) {
                        Ill(file5);
                        if (O0O0OO.O0O0Il(file5).equals("json")) {
                            arrayList2.add(file5);
                        }
                    }
                    listIIllIl = O0Il.IIllIl(arrayList2, new lI0OlI(new O0O0O0(i)));
                } else {
                    listIIllIl = null;
                }
                if (listIIllIl == null) {
                    listIIllIl = lIllIl.Il;
                }
                for (File file6 : listIIllIl) {
                    try {
                        C0036s0 c0036s0 = OO0OO0.IlI;
                        Charset charset = llO0.Il;
                        String strValueOf = String.valueOf(llO0I(new JSONObject(O0O0OO.lIlIO0(file6, charset))));
                        String str = "pending/" + file6.getName();
                        byte[] bytes = strValueOf.getBytes(charset);
                        O0O(bytes, "getBytes(...)");
                        zipOutputStream.putNextEntry(new ZipEntry(str));
                        zipOutputStream.write(bytes);
                        zipOutputStream.closeEntry();
                    } catch (FileNotFoundException unused2) {
                        jSONArray.put(file6.getName());
                    }
                }
                File file7 = new File(context.getFilesDir(), "diagnostics/outbox/overflow.txt");
                if (file7.isFile()) {
                    byte[] bArrIlIlO0 = O0O0OO.IlIlO0(file7);
                    zipOutputStream.putNextEntry(new ZipEntry("delivery-overflow.txt"));
                    zipOutputStream.write(bArrIlIlO0);
                    zipOutputStream.closeEntry();
                }
                JSONObject jSONObjectPut = new JSONObject().put("created_at_ms", System.currentTimeMillis()).put("app_version", "3.0.12").put("app_version_code", 86);
                C0016i c0016i = C0016i.Il;
                String string = jSONObjectPut.put("android_ver", C0016i.IlI()).put("device_model", C0016i.IIl()).put("pending_events_at_export_start", listIIllIl.size()).put("journal_retention", "four runs, two 512 KB segments per run").put("files_rotated_or_delivered_during_export", jSONArray).toString(2);
                O0O(string, "toString(...)");
                byte[] bytes2 = string.getBytes(llO0.Il);
                O0O(bytes2, "getBytes(...)");
                zipOutputStream.putNextEntry(new ZipEntry("manifest.json"));
                zipOutputStream.write(bytes2);
                zipOutputStream.closeEntry();
                IIll(zipOutputStream, null);
                return file2;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    IIll(zipOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Exception e) {
            file2.delete();
            throw e;
        }
    }

    public static void Ill(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        IIllII(nullPointerException);
        throw nullPointerException;
    }

    public static C0024m O0(C0024m c0024m) {
        if (c0024m.f52O0 != null) {
            throw new IllegalStateException();
        }
        c0024m.IlI();
        c0024m.ll = true;
        return c0024m.II > 0 ? c0024m : C0024m.IlI;
    }

    public static final void O00() {
        if (new O0IlO0I(2, 36, 1).Il(10)) {
            return;
        }
        throw new IllegalArgumentException("radix 10 was not in valid range " + new O0IlO0I(2, 36, 1));
    }

    public static final OO0OlI O0Il(Enum[] enumArr) {
        OO0(enumArr, "entries");
        return new OO0OlI(enumArr);
    }

    public static String O0IlI(lII lii) {
        OO0(lii, "info");
        String string = X0.llO0IlI(lii.IIl).toString();
        if (string.length() == 0) {
            string = "/download";
        }
        if (f1.O0IlO0(string, "http://", true) || f1.O0IlO0(string, "https://", true)) {
            return string;
        }
        String str = lii.Ill;
        if (f1.lIlIO0(str)) {
            str = C0016i.OO;
        }
        return X0.O0IlIlI(str, '/') + "/" + X0.OOlIlIl(string, '/');
    }

    public static final Object[] O0IlIl(Collection collection) {
        OO0(collection, "collection");
        int size = collection.size();
        Object[] objArr = lIll;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i = 0;
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                O0O(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i2);
                O0O(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i = i2;
        }
    }

    public static void O0O(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        IIllII(nullPointerException);
        throw nullPointerException;
    }

    public static int O0O0(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static List O0O0O(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        O0O(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static Set O0O0O0(Object... objArr) {
        int length;
        int length2 = objArr.length;
        llIlIl llilil = llIlIl.Il;
        if (length2 <= 0 || (length = objArr.length) == 0) {
            return llilil;
        }
        if (length == 1) {
            Set setSingleton = Collections.singleton(objArr[0]);
            O0O(setSingleton, "singleton(...)");
            return setSingleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(OO0OO(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static final long O0OO(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    public static Intent OO(Context context, String str, lIlI lili) {
        Intent action = new Intent(context, (Class<?>) GoatForegroundService.class).setAction(str);
        lili.Il.getClass();
        Intent intentPutExtra = action.putExtra("mode", "career").putExtra("matches", lili.lI).putExtra("rotation", lili.II).putExtra("dry_run", lili.ll).putExtra("bubble_enabled", lili.f49O0).putExtra("transfer_search", lili.IlI);
        C0016i c0016i = C0016i.Il;
        OO0(context, "context");
        Intent intentPutExtra2 = intentPutExtra.putExtra("server_url", C0016i.OO).putExtra("license_key", C0016i.lII(context)).putExtra("device_id", C0016i.lIl(context)).putExtra("hw_fp", C0016i.llI(context)).putExtra("is_emulator", C0016i.llII());
        O0O(intentPutExtra2, "putExtra(...)");
        return intentPutExtra2;
    }

    public static void OO0(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC0000a.class.getName();
            int i = 0;
            while (!stackTrace[i].getClassName().equals(name)) {
                i++;
            }
            while (stackTrace[i].getClassName().equals(name)) {
                i++;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            IIllII(nullPointerException);
            throw nullPointerException;
        }
    }

    public static final void OO0O(int i, int i2) {
        if (i <= i2) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
    }

    public static final int OO0OO(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static String OO0OO0(String str) {
        OO0(str, "s");
        return "'" + f1.llIIO0(str, "'", "'\\''", false) + "'";
    }

    public static String OOlI(long j) {
        if (j <= 0) {
            return "";
        }
        double d = j;
        double d2 = d / 1048576.0d;
        return d2 >= 1.0d ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)) : String.format(Locale.US, "%.0f KB", Arrays.copyOf(new Object[]{Double.valueOf(d / 1024.0d)}, 1));
    }

    public static l1 OOlIl() {
        Method method;
        Object objInvoke;
        try {
            try {
                method = InputEvent.class.getMethod("setDisplayId", Integer.TYPE);
            } catch (Throwable unused) {
                method = MotionEvent.class.getMethod("setDisplayId", Integer.TYPE);
            }
        } catch (Throwable unused2) {
            method = null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Object objInvoke2 = Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "input");
            IBinder iBinder = objInvoke2 instanceof IBinder ? (IBinder) objInvoke2 : null;
            if (iBinder != null && (objInvoke = Class.forName("android.hardware.input.IInputManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, iBinder)) != null) {
                Method method2 = objInvoke.getClass().getMethod("injectInputEvent", InputEvent.class, Integer.TYPE);
                Ill(method2);
                return new l1(objInvoke, method2, method);
            }
            arrayList.add("ServiceManager(input)=null");
            try {
                Class<?> cls = Class.forName("android.hardware.input.InputManagerGlobal");
                Object objInvoke3 = cls.getMethod("getInstance", null).invoke(null, null);
                if (objInvoke3 != null) {
                    Method method3 = cls.getMethod("injectInputEvent", InputEvent.class, Integer.TYPE);
                    Ill(method3);
                    return new l1(objInvoke3, method3, method);
                }
            } catch (Throwable th) {
                arrayList.add("InputManagerGlobal:".concat(th.getClass().getSimpleName()));
            }
            try {
                Class<?> cls2 = Class.forName("android.hardware.input.InputManager");
                Object objInvoke4 = cls2.getMethod("getInstance", null).invoke(null, null);
                if (objInvoke4 != null) {
                    Method method4 = cls2.getMethod("injectInputEvent", InputEvent.class, Integer.TYPE);
                    Ill(method4);
                    return new l1(objInvoke4, method4, method);
                }
            } catch (Throwable th2) {
                arrayList.add("InputManager:".concat(th2.getClass().getSimpleName()));
            }
            throw new IllegalStateException("Cannot resolve InputManager injector (" + O0Il.OOlIO0(arrayList, "; ", null, null, null, 62) + ")");
        } catch (Throwable th3) {
            arrayList.add("IInputManager:" + th3.getClass().getSimpleName() + ":" + th3.getMessage());
        }
    }

    public static final Object[] OOlIlI(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        OO0(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            lII(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i2 = i + 1;
            objArrCopyOf[i] = it.next();
            if (i2 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i3 = ((i2 * 3) + 1) >>> 1;
                if (i3 <= i2) {
                    i3 = 2147483645;
                    if (i2 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                O0O(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i2] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i2);
                O0O(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i = i2;
        }
    }

    public static boolean lI(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static final void lI0O(Process process) {
        OO0(process, "<this>");
        if (Build.VERSION.SDK_INT >= 26) {
            process.destroyForcibly();
        } else {
            process.destroy();
        }
    }

    public static final byte[] lI0OI(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        O0OO(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        O0O(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static boolean lI0OlI(Context context, lIlI lili, boolean z) {
        OO0(context, "context");
        OO0(lili, "cfg");
        Intent intentPutExtra = OO(context, "com.goat.app.ACTION_START", lili).putExtra("root_preverified", z);
        O0O(intentPutExtra, "putExtra(...)");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intentPutExtra);
            } else {
                context.startService(intentPutExtra);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void lII(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        IIllII(nullPointerException);
        throw nullPointerException;
    }

    public static String lIl(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z) {
        String strSubstring;
        String str7;
        String str8;
        String str9;
        OO0(str, "runId");
        OO0(str2, "kernelBootstrap");
        OO0(str3, "dnsEnv");
        OO0(str4, "binPath");
        OO0(str5, "flagArgs");
        OO0(str6, "binSha256");
        String strLIlIlI = lIlIlI(str);
        String strLlIIO0 = f1.llIIO0(f1.llIIO0(str2, "\r", " ", false), "\n", " ", false);
        String strLlIIO1 = f1.llIIO0(f1.llIIO0(str3, "\r", " ", false), "\n", " ", false);
        String strLIlIlI2 = lIlIlI(str4);
        String string = X0.llO0IlI(f1.llIIO0(f1.llIIO0(str5, "\r", " ", false), "\n", " ", false)).toString();
        String strIlIlIl = IlIlIl(str6);
        if (strIlIlIl.length() >= 16) {
            strSubstring = strIlIlIl.substring(0, 16);
            O0O(strSubstring, "substring(...)");
        } else {
            strSubstring = "cur";
        }
        if (string.length() > 0) {
            str7 = "set -- " + string + "; ";
        } else {
            str7 = "set --; ";
        }
        if (z) {
            if (i > 0) {
                str9 = "elif [ -r \"/proc/" + i + "/root$__goat_bin\" ]; then __goat_src=\"/proc/" + i + "/root$__goat_bin\"; ";
            } else {
                str9 = "";
            }
            String strOOlIO0 = O0Il.OOlIO0(H0.llII, " ", null, null, null, 62);
            str8 = "__goat_bin=" + OO0OO0(strLIlIlI2) + "; __goat_rc=127; if [ -x \"$__goat_bin\" ]; then \"$__goat_bin\" \"$@\"; __goat_rc=$?; fi; if [ \"$__goat_rc\" -eq 126 ] || [ \"$__goat_rc\" -eq 127 ]; then __goat_src=''; if [ -r \"$__goat_bin\" ]; then __goat_src=\"$__goat_bin\"; " + str9 + "fi; __goat_ran=0; for __goat_d in " + strOOlIO0 + "; do __goat_sub=\"$__goat_d/.goat_core_" + strSubstring + "\"; __goat_st=\"$__goat_sub/libgoat_core.so\"; __goat_ok=0; if [ -x \"$__goat_st\" ] && [ -n '" + strIlIlIl + "' ]; then __goat_h=$(sha256sum \"$__goat_st\" 2>/dev/null); __goat_h=${__goat_h%% *}; [ \"$__goat_h\" = '" + strIlIlIl + "' ] && __goat_ok=1; fi; if [ \"$__goat_ok\" -ne 1 ]; then [ -n \"$__goat_src\" ] || continue; mkdir -p \"$__goat_sub\" 2>/dev/null || continue; chmod 700 \"$__goat_sub\" 2>/dev/null || true; __goat_t=\"$__goat_st.tmp.$$\"; rm -f \"$__goat_t\" 2>/dev/null || true; cp \"$__goat_src\" \"$__goat_t\" 2>/dev/null || { rm -f \"$__goat_t\" 2>/dev/null || true; continue; }; chmod 700 \"$__goat_t\" 2>/dev/null || true; mv -f \"$__goat_t\" \"$__goat_st\" 2>/dev/null || { rm -f \"$__goat_t\" 2>/dev/null || true; continue; }; fi; for __goat_o in \"$__goat_d\"/.goat_core_*; do [ -e \"$__goat_o\" ] && [ \"$__goat_o\" != \"$__goat_sub\" ] && rm -rf \"$__goat_o\" 2>/dev/null || true; done; __goat_ran=1; __goat_via=shell_cp; [ \"$__goat_ok\" -eq 1 ] && __goat_via=cached; printf '{\"type\":\"core_staged\",\"path\":\"%s\",\"via\":\"%s\"}\\n' \"$__goat_st\" \"$__goat_via\"; \"$__goat_st\" \"$@\"; __goat_rc=$?; if [ \"$__goat_rc\" -eq 126 ] || [ \"$__goat_rc\" -eq 127 ]; then chcon u:object_r:system_file:s0 \"$__goat_st\" 2>/dev/null && { \"$__goat_st\" \"$@\"; __goat_rc=$?; }; fi; if [ \"$__goat_rc\" -ne 126 ] && [ \"$__goat_rc\" -ne 127 ]; then break; fi; done; if [ \"$__goat_ran\" -eq 0 ] && [ ! -x \"$__goat_bin\" ]; then \"$__goat_bin\" \"$@\"; __goat_rc=$?; fi; fi; ";
        } else {
            str8 = "__goat_bin=" + OO0OO0(strLIlIlI2) + "; \"$__goat_bin\" \"$@\"; __goat_rc=$?; if [ \"$__goat_rc\" -eq 126 ] || [ \"$__goat_rc\" -eq 127 ]; then chcon u:object_r:system_file:s0 \"$__goat_bin\" 2>/dev/null && { \"$__goat_bin\" \"$@\"; __goat_rc=$?; }; fi; ";
        }
        return "stale_core_pids=$(pidof libgoat_core.so 2>/dev/null); if [ -n \"$stale_core_pids\" ]; then printf '{\"type\":\"process_cleanup\",\"target_pids\":\"%s\",\"signal\":\"TERM\"}\\n' \"$stale_core_pids\"; kill -TERM $stale_core_pids 2>/dev/null || killall -TERM libgoat_core.so 2>/dev/null || true; sleep 0.15; fi; " + strLlIIO0 + "export GOMEMLIMIT=8MiB GOGC=25 DLS_DIAGNOSTIC_RELAY=1 GOAT_RUN_ID=" + OO0OO0(strLIlIlI) + strLlIIO1 + "; " + str7 + str8 + "printf '{\"type\":\"core_exit\",\"code\":%d}\\n' \"$__goat_rc\"; exit \"$__goat_rc\"";
    }

    public static void lIlI(Context context) {
        File[] fileArrListFiles;
        OO0(context, "context");
        try {
            int i = ApkFileProvider.Il;
            File file = new File(context.getCacheDir(), "updates");
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                try {
                    file2.delete();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static void lIlIl(l1 l1Var, m1 m1Var) {
        int length = m1Var.ll.length;
        if (length <= 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[length];
        for (int i = 0; i < length; i++) {
            MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
            pointerProperties.id = m1Var.ll[i];
            pointerProperties.toolType = 1;
            pointerPropertiesArr[i] = pointerProperties;
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[length];
        for (int i2 = 0; i2 < length; i2++) {
            MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
            pointerCoords.x = m1Var.f53O0[i2];
            pointerCoords.y = m1Var.OO[i2];
            pointerCoords.pressure = m1Var.IlI[i2];
            float[] fArr = m1Var.lIl;
            pointerCoords.size = IlII(fArr[i2] / 255.0f, 0.02f, 0.25f);
            float f = fArr[i2];
            pointerCoords.touchMajor = f;
            pointerCoords.touchMinor = f;
            pointerCoordsArr[i2] = pointerCoords;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(m1Var.lI, m1Var.II, m1Var.Il, length, pointerPropertiesArr, pointerCoordsArr, 0, 0, 1.0f, 1.0f, 0, 0, 4098, 0);
        try {
            Ill(motionEventObtain);
            l1Var.Il(motionEventObtain);
        } finally {
            motionEventObtain.recycle();
        }
    }

    public static String lIlIlI(String str) {
        OO0(str, "s");
        return X0.llO0IlI(f1.llIIO0(f1.llIIO0(str, "\r", " ", false), "\n", " ", false)).toString();
    }

    public static int lIll(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static final boolean lIllIl(Process process, long j, TimeUnit timeUnit) throws InterruptedException {
        OO0(process, "<this>");
        OO0(timeUnit, "unit");
        if (Build.VERSION.SDK_INT >= 26) {
            return process.waitFor(j, timeUnit);
        }
        long jLlII = llII(timeUnit.toMillis(j), 0L) + SystemClock.elapsedRealtime();
        while (true) {
            try {
                process.exitValue();
                return true;
            } catch (IllegalThreadStateException unused) {
                long jElapsedRealtime = jLlII - SystemClock.elapsedRealtime();
                if (jElapsedRealtime <= 0) {
                    return false;
                }
                if (jElapsedRealtime > 50) {
                    jElapsedRealtime = 50;
                }
                Thread.sleep(jElapsedRealtime);
            }
        }
    }

    public static String ll(File file) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    IIll(fileInputStream, null);
                    byte[] bArrDigest = messageDigest.digest();
                    O0O(bArrDigest, "digest(...)");
                    return IlIl.llIlIl(bArrDigest, O0O.ll);
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                IIll(fileInputStream, th);
                throw th2;
            }
        }
    }

    public static String llI(String str, String str2, String str3, String str4) {
        String strOO0OO0 = OO0OO0(lIlIlI(str));
        String strOO0OO1 = OO0OO0(lIlIlI(str2));
        return "__s=" + strOO0OO0 + "; __d=" + OO0OO0(lIlIlI(str3)) + "; __f=" + OO0OO0(lIlIlI(str4)) + "; __t=\"$__f.tmp.$$\"; { mkdir -p \"$__d\" && chmod 700 \"$__d\" && cp \"$__s\" \"$__t\" && chmod 700 \"$__t\" && mv -f \"$__t\" \"$__f\"; } || { rm -f \"$__t\" 2>/dev/null || true; exit 1; }; for __o in " + strOO0OO1 + "/.goat_core_*; do [ -e \"$__o\" ] && [ \"$__o\" != \"$__d\" ] && rm -rf \"$__o\" 2>/dev/null || true; done; __sz=$(wc -c < \"$__f\" 2>/dev/null); __h=$(sha256sum \"$__f\" 2>/dev/null); __h=${__h%% *}; printf 'GOAT_STAGED_OK|%s|%s|%s\\n' \"$__sz\" \"$__h\" \"$__f\"";
    }

    public static long llII(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static final N0 llIIl(BufferedReader bufferedReader) {
        return new OO0OO(new C0020k(bufferedReader));
    }

    public static void llIIll(Context context, String str) {
        OO0(context, "context");
        Intent action = new Intent(context, (Class<?>) GoatForegroundService.class).setAction(str);
        O0O(action, "setAction(...)");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(action);
            } else {
                context.startService(action);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:167:0x02fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [int] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    public static AbstractC0000a llO0(Context context, lII lii, llIlIlI llilili, X x) throws Throwable {
        HttpURLConnection httpURLConnection;
        boolean z;
        int i;
        ?? r9;
        int i2 = 4;
        boolean z2 = true;
        llO0Il llo0il = llO0Il.O0O0;
        OO0(context, "context");
        OO0(lii, "info");
        String str = lii.IlI;
        int i3 = ApkFileProvider.Il;
        File file = new File(context.getCacheDir(), "updates");
        if (!file.exists() && !file.mkdirs()) {
            return new O0IlIl("Không tạo được thư mục tạm để tải APK.");
        }
        File file2 = new File(file, "goat.apk.part");
        File file3 = new File(new File(context.getCacheDir(), "updates"), "goat.apk");
        file2.delete();
        C0016i c0016i = C0016i.Il;
        String string = X0.llO0IlI(C0016i.lII(context)).toString();
        Locale locale = Locale.US;
        O0O(locale, "US");
        String upperCase = string.toUpperCase(locale);
        O0O(upperCase, "toUpperCase(...)");
        try {
            String strO0IlI = O0IlI(lii);
            boolean z3 = false;
            int i4 = 0;
            HttpURLConnection httpURLConnection2 = null;
            while (!((Boolean) llilili.Il()).booleanValue()) {
                try {
                    if (!f1.O0IlO0(strO0IlI, "https://", z2)) {
                        O0IlIl o0IlIl = new O0IlIl("Liên kết tải bản cập nhật bắt buộc dùng HTTPS.");
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return o0IlIl;
                    }
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    ConcurrentHashMap concurrentHashMap = llI.Il;
                    HttpURLConnection httpURLConnectionIlI = llI.IlI(new URL(strO0IlI));
                    httpURLConnectionIlI.setRequestMethod("GET");
                    httpURLConnectionIlI.setConnectTimeout(8000);
                    httpURLConnectionIlI.setReadTimeout(20000);
                    httpURLConnectionIlI.setInstanceFollowRedirects(z3);
                    httpURLConnectionIlI.setRequestProperty("Cache-Control", "no-cache");
                    if (upperCase.length() > 0) {
                        httpURLConnectionIlI.setRequestProperty("X-License-Key", upperCase);
                    }
                    try {
                        int responseCode = httpURLConnectionIlI.getResponseCode();
                        if ((301 > responseCode || responseCode >= 304) && responseCode != 307 && responseCode != 308) {
                            if (200 > responseCode || responseCode >= 300) {
                                O0IlIl o0IlIl2 = new O0IlIl("Máy chủ trả về lỗi HTTP " + responseCode + " khi tải APK.");
                                httpURLConnectionIlI.disconnect();
                                return o0IlIl2;
                            }
                            long contentLengthLong = httpURLConnectionIlI.getContentLengthLong();
                            Long lValueOf = Long.valueOf(contentLengthLong);
                            if (contentLengthLong <= 0) {
                                lValueOf = null;
                            }
                            long jLongValue = lValueOf != null ? lValueOf.longValue() : lii.OO;
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            byte[] bArr = new byte[i2];
                            InputStream inputStream = httpURLConnectionIlI.getInputStream();
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                try {
                                    byte[] bArr2 = new byte[32768];
                                    ?? r10 = z3;
                                    long j = 0;
                                    long j2 = 0;
                                    while (true) {
                                        if (!((Boolean) llilili.Il()).booleanValue()) {
                                            int i5 = inputStream.read(bArr2);
                                            if (i5 <= 0) {
                                                z = false;
                                                break;
                                            }
                                            if (r10 < i2) {
                                                int iMin = Math.min((int) (4 - r10), i5);
                                                i = 0;
                                                System.arraycopy(bArr2, 0, bArr, r10, iMin);
                                                r9 = r10 + iMin;
                                            } else {
                                                i = 0;
                                                r9 = r10;
                                            }
                                            fileOutputStream.write(bArr2, i, i5);
                                            messageDigest.update(bArr2, i, i5);
                                            bArr = bArr;
                                            j2 += (long) i5;
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            if (jCurrentTimeMillis - j >= 80) {
                                                x.II(Long.valueOf(j2), Long.valueOf(jLongValue));
                                                j = jCurrentTimeMillis;
                                            }
                                            i2 = 4;
                                            r10 = r9;
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (!z) {
                                        fileOutputStream.flush();
                                    }
                                    IIll(fileOutputStream, null);
                                    IIll(inputStream, null);
                                    if (z) {
                                        file2.delete();
                                        httpURLConnectionIlI.disconnect();
                                        return llo0il;
                                    }
                                    Long lValueOf2 = Long.valueOf(j2);
                                    if (jLongValue <= 0) {
                                        jLongValue = j2;
                                    }
                                    x.II(lValueOf2, Long.valueOf(jLongValue));
                                    if (j2 >= 1024 && r10 >= 4 && bArr[0] == 'P' && bArr[1] == 'K' && bArr[2] == 3 && bArr[3] == 4) {
                                        if (str.length() == 64) {
                                            byte[] bArrDigest = messageDigest.digest();
                                            O0O(bArrDigest, "digest(...)");
                                            if (!IlIl.llIlIl(bArrDigest, O0O.lI).equalsIgnoreCase(str)) {
                                                file2.delete();
                                                O0IlIl o0IlIl3 = new O0IlIl("Tệp tải về bị lỗi kiểm tra toàn vẹn (SHA-256 không khớp).");
                                                httpURLConnectionIlI.disconnect();
                                                return o0IlIl3;
                                            }
                                        }
                                        if (file3.exists()) {
                                            file3.delete();
                                        }
                                        File file4 = file3;
                                        if (!file2.renameTo(file4)) {
                                            O0O0OO.IIlIlI(file2, file4);
                                            file2.delete();
                                        }
                                        OOlIlI oOlIlI = new OOlIlI(file4);
                                        httpURLConnectionIlI.disconnect();
                                        return oOlIlI;
                                    }
                                    file2.delete();
                                    O0IlIl o0IlIl4 = new O0IlIl("Tệp tải về không phải APK hợp lệ.");
                                    httpURLConnectionIlI.disconnect();
                                    return o0IlIl4;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        IIll(fileOutputStream, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    IIll(inputStream, th3);
                                    throw th4;
                                }
                            }
                        }
                        File file5 = file3;
                        int i6 = i2;
                        boolean z4 = z3;
                        String headerField = httpURLConnectionIlI.getHeaderField("Location");
                        if (headerField != null && !f1.lIlIO0(headerField) && i4 < 5) {
                            strO0IlI = new URL(new URL(strO0IlI), headerField).toString();
                            O0O(strO0IlI, "toString(...)");
                            z2 = true;
                            i4++;
                            z3 = z4;
                            i2 = i6;
                            file3 = file5;
                            httpURLConnection2 = httpURLConnectionIlI;
                        }
                        O0IlIl o0IlIl5 = new O0IlIl("Chuyển hướng tải xuống không hợp lệ (HTTP " + responseCode + ").");
                        httpURLConnectionIlI.disconnect();
                        return o0IlIl5;
                    } catch (Exception e) {
                        e = e;
                        httpURLConnection = httpURLConnectionIlI;
                    } catch (Throwable th5) {
                        th = th5;
                        httpURLConnection = httpURLConnectionIlI;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    httpURLConnection = httpURLConnection2;
                } catch (Throwable th6) {
                    th = th6;
                    httpURLConnection = httpURLConnection2;
                }
                try {
                    file2.delete();
                    if (((Boolean) llilili.Il()).booleanValue()) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return llo0il;
                    }
                    String message = e.getMessage();
                    if (message == null) {
                        message = "không xác định";
                    }
                    O0IlIl o0IlIl6 = new O0IlIl("Lỗi tải bản cập nhật: " + message);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return o0IlIl6;
                } catch (Throwable th7) {
                    th = th7;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            }
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            return llo0il;
        } catch (Exception e3) {
            e = e3;
            httpURLConnection = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    public static Object llO0I(Object obj) throws JSONException {
        ?? jSONArray;
        if (obj instanceof JSONObject) {
            jSONArray = new JSONObject();
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            O0O(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Ill(next);
                String lowerCase = next.toLowerCase(Locale.ROOT);
                O0O(lowerCase, "toLowerCase(...)");
                if (!lowerCase.equals("key") && !lowerCase.equals("device_id") && !lowerCase.equals("hw_fp") && !lowerCase.equals("authorization") && !X0.IlIlII(lowerCase, "token", false) && !X0.IlIlII(lowerCase, "password", false) && !X0.IlIlII(lowerCase, "secret", false)) {
                    C0036s0 c0036s0 = OO0OO0.IlI;
                    jSONArray.put(next, llO0I(jSONObject.opt(next)));
                }
            }
        } else {
            if (!(obj instanceof JSONArray)) {
                if (!(obj instanceof String)) {
                    return obj;
                }
                CharSequence charSequence = (CharSequence) obj;
                if (!X0.IlIlII(charSequence, "DLS-", false)) {
                    return (String) obj;
                }
                C0036s0 c0036s1 = OO0OO0.IlI;
                c0036s1.getClass();
                String strReplaceAll = ((Pattern) c0036s1.lI).matcher(charSequence).replaceAll("[license redacted]");
                O0O(strReplaceAll, "replaceAll(...)");
                return strReplaceAll;
            }
            jSONArray = new JSONArray();
            JSONArray jSONArray2 = (JSONArray) obj;
            int length = jSONArray2.length();
            for (int i = 0; i < length; i++) {
                C0036s0 c0036s2 = OO0OO0.IlI;
                jSONArray.put(llO0I(jSONArray2.opt(i)));
            }
        }
        return jSONArray;
    }

    public static void llO0Il(String str) {
        C0019j0 c0019j0 = new C0019j0("lateinit property " + str + " has not been initialized");
        IIllII(c0019j0);
        throw c0019j0;
    }
}
