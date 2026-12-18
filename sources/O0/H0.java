package O0;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class H0 implements AutoCloseable {
    public static final List llII = OOlI.llIlIl("/data/local/tmp", "/dev", "/cache");
    public final IIlO0I II;
    public volatile long IIl;
    public final ScheduledThreadPoolExecutor IIll;
    public final Context Il;
    public final AtomicLong IlI;
    public final llII IlIl;
    public volatile boolean Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final IIlO0I f9O0;
    public volatile boolean O00;
    public volatile long O0O;
    public final Object OO;
    public volatile boolean OO0;
    public final lI0OIl lI;
    public volatile String lII;
    public volatile C0 lIl;
    public final ExecutorService lIlI;
    public final IIlO0I ll;
    public volatile String llI;

    public H0(Context context, IlIIlIl ilIIlIl, IlIIlIl ilIIlIl2, IlIIlIl ilIIlIl3, IlIIlIl ilIIlIl4) {
        AbstractC0000a.OO0(context, "context");
        this.Il = context;
        this.lI = ilIIlIl;
        this.II = ilIIlIl2;
        this.ll = ilIIlIl3;
        this.f9O0 = ilIIlIl4;
        this.OO = new Object();
        this.IlI = new AtomicLong(0L);
        this.llI = "";
        this.lII = "";
        llII llii = new llII();
        this.IlIl = llii;
        this.lIlI = llii.Il;
        this.IIll = llii.lI;
    }

    public static String Il(File file) {
        if (file == null) {
            return "";
        }
        String absolutePath = file.getAbsolutePath();
        AbstractC0000a.O0O(absolutePath, "getAbsolutePath(...)");
        String strOO0OO0 = AbstractC0000a.OO0OO0(absolutePath);
        if (strOO0OO0 == null) {
            return "";
        }
        return "rm -f /data/local/tmp/dls_mem.ko 2>/dev/null || true; if [ ! -c /dev/goat_io ]; then INSMOD_ERR=$(insmod " + strOO0OO0 + " 2>&1 || true); if [ ! -c /dev/goat_io ] && [ ! -r /sys/class/misc/goat_io/dev ]; then TMP_KO=\"/data/local/tmp/.gio_$$.ko\"; if cp " + strOO0OO0 + " \"$TMP_KO\" 2>/dev/null; then chmod 600 \"$TMP_KO\" 2>/dev/null || true; INSMOD_ERR=$(insmod \"$TMP_KO\" 2>&1 || true); rm -f \"$TMP_KO\" 2>/dev/null || true; fi; fi; i=0; while [ ! -c /dev/goat_io ] && [ \"$i\" -lt 15 ]; do sleep 0.05; i=$((i+1)); done; if [ ! -c /dev/goat_io ] && [ -r /sys/class/misc/goat_io/dev ]; then DEVMM=$(cat /sys/class/misc/goat_io/dev 2>/dev/null || true); MAJ=${DEVMM%%:*}; MIN=${DEVMM##*:}; if [ -n \"$MAJ\" ] && [ -n \"$MIN\" ]; then mknod -m 600 /dev/goat_io c \"$MAJ\" \"$MIN\" 2>/dev/null || true; fi; fi; if [ ! -c /dev/goat_io ] && [ -n \"$INSMOD_ERR\" ]; then echo \"[KERNEL] insmod failed: $INSMOD_ERR\"; fi; fi; ";
    }

    public static String Ill(String str, long j, String str2) {
        Long lIlIlO0;
        String strIlIlIl = AbstractC0000a.IlIlIl(str2);
        IlO0lI ilO0lIIIlO0I = X0.IIlO0I(str);
        Iterator it = ((N0) ilO0lIIIlO0I.lI).iterator();
        while (it.hasNext()) {
            String string = X0.llO0IlI((String) ((IIlO0I) ilO0lIIIlO0I.II).lI(it.next())).toString();
            if (f1.O0IlO0(string, "GOAT_STAGED_OK|", false)) {
                List listIIllIIl = X0.IIllIIl(string, new char[]{'|'}, 4, 2);
                if (listIIllIIl.size() >= 4 && (lIlIlO0 = e1.IlIlO0(X0.llO0IlI((String) listIIllIIl.get(1)).toString())) != null) {
                    long jLongValue = lIlIlO0.longValue();
                    String lowerCase = X0.llO0IlI((String) listIIllIIl.get(2)).toString().toLowerCase(Locale.ROOT);
                    AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                    String string2 = X0.llO0IlI((String) listIIllIIl.get(3)).toString();
                    if (string2.length() != 0 && jLongValue == j && (strIlIlIl.length() <= 0 || lowerCase.length() <= 0 || lowerCase.equals(strIlIlIl))) {
                        return string2;
                    }
                }
            }
        }
        return null;
    }

    public static void O0O(C0 c0, String str) {
        if (str.length() == 0) {
            return;
        }
        synchronized (c0.IlIl) {
            c0.IlIl.II(X0.lI0OlIl(str, 260));
            while (true) {
                O00 o00 = c0.IlIl;
                if (o00.II > 40) {
                    o00.lIl();
                }
            }
        }
    }

    public static C0025m0 OO0(String str, File file, long j) {
        OutputStream outputStream;
        int iExitValue = -1;
        try {
            boolean zLIllIl = false;
            Process processIlIl = C0050z0.Il.IlIl(str, true, false);
            StringBuilder sb = new StringBuilder();
            k1 k1VarIIlO0l = AbstractC0000a.IIlO0l(false, "goat-stage-io", new C0048y0(processIlIl, sb, 2), 21);
            try {
                try {
                    if (file != null) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                byte[] bArr = new byte[32768];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i <= 0) {
                                        break;
                                    }
                                    processIlIl.getOutputStream().write(bArr, 0, i);
                                    outputStream = processIlIl.getOutputStream();
                                }
                                AbstractC0000a.IIll(fileInputStream, null);
                                processIlIl.getOutputStream().flush();
                                outputStream = processIlIl.getOutputStream();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC0000a.IIll(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (IOException unused) {
                            outputStream = processIlIl.getOutputStream();
                        } catch (Throwable th3) {
                            try {
                                processIlIl.getOutputStream().close();
                            } catch (IOException unused2) {
                            }
                            throw th3;
                        }
                    } else {
                        outputStream = processIlIl.getOutputStream();
                    }
                    outputStream.close();
                } catch (Throwable th4) {
                    AbstractC0000a.lI0O(processIlIl);
                    throw th4;
                }
            } catch (IOException unused3) {
            }
            try {
                zLIllIl = AbstractC0000a.lIllIl(processIlIl, j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused4) {
            }
            if (!zLIllIl) {
                AbstractC0000a.lI0O(processIlIl);
                C0025m0 c0025m0 = new C0025m0(-2, "timeout");
                AbstractC0000a.lI0O(processIlIl);
                return c0025m0;
            }
            try {
                k1VarIIlO0l.join(300L);
            } catch (InterruptedException unused5) {
            }
            try {
                iExitValue = processIlIl.exitValue();
            } catch (Exception unused6) {
            }
            Integer numValueOf = Integer.valueOf(iExitValue);
            String string = sb.toString();
            AbstractC0000a.O0O(string, "toString(...)");
            C0025m0 c0025m1 = new C0025m0(numValueOf, X0.llO0IlI(string).toString());
            AbstractC0000a.lI0O(processIlIl);
            return c0025m1;
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            return new C0025m0(-1, message);
        }
    }

    public static List lIll(C0 c0, List list, int i) {
        List listOO0O0O;
        synchronized (c0.IlIl) {
            listOO0O0O = O0Il.OO0O0O(c0.IlIl);
        }
        return listOO0O0O.isEmpty() ^ true ? O0Il.O0O0OO(listOO0O0O, i) : O0Il.O0O0OO(list, i);
    }

    public static void llII(C0 c0) {
        if (c0.IIll) {
            synchronized (c0.II) {
                if (c0.O0OO) {
                    return;
                }
                c0.O0OO = true;
                try {
                    c0.II.write("STOP\n");
                    c0.II.flush();
                } catch (Exception e) {
                    c0.OO.lI("stop_control_write_failed", e);
                }
            }
        }
    }

    public final void II(int i) {
        Integer numOO0OlI;
        try {
            File file = new File(this.Il.getFilesDir(), "goat_core_pc.pid");
            if (file.isFile()) {
                if (i <= 0 || (numOO0OlI = e1.OO0OlI(X0.llO0IlI(O0O0OO.lIlIO0(file, llO0.Il)).toString())) == null || numOO0OlI.intValue() == i) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final boolean IIl() {
        C0 c0 = this.lIl;
        return (c0 == null || c0.OO0O) ? false : true;
    }

    public final synchronized void IIll(C0 c0, String str) {
        if (this.O00) {
            return;
        }
        if (this.lIl == c0 && !c0.OO0O) {
            this.IIll.execute(new A(this, c0, str, 2));
        }
    }

    public final boolean IlI() {
        return IIl() || llI();
    }

    public final synchronized boolean IlII(boolean z) {
        String str;
        int i = 1;
        synchronized (this) {
            if (this.O00) {
                return false;
            }
            C0036s0 c0036s0 = new C0036s0(false);
            C0034r0 c0034r0 = new C0034r0();
            synchronized (this.OO) {
                C0 c0 = this.lIl;
                if (c0 == null) {
                    return false;
                }
                if (c0.OO0O) {
                    return false;
                }
                if (c0.O0O0 == z) {
                    OO0O(true);
                    return true;
                }
                c0.O0O0 = z;
                c0.OOlI++;
                c0.lIlIl = false;
                c0034r0.Il = c0.OOlI;
                c0036s0.lI = c0;
                if (z) {
                    str = "Đã tạm dừng";
                } else {
                    str = c0.IlO0l;
                    if (f1.lIlIO0(str)) {
                        str = "Đang tiếp tục...";
                    }
                }
                this.f9O0.lI(lI0O.O0(this.Il, true, new E0(i, str, z)));
                OO0OO0 oo0oo0 = ((C0) c0036s0.lI).OO;
                JSONObject jSONObjectPut = new JSONObject().put("paused", z).put("native_pid", ((C0) c0036s0.lI).lIlI).put("request_seq", c0034r0.Il).put("core_ready", ((C0) c0036s0.lI).IIll);
                AbstractC0000a.O0O(jSONObjectPut, "put(...)");
                C0036s0 c0036s1 = OO0OO0.IlI;
                oo0oo0.II("pause_control_requested", jSONObjectPut, false);
                String str2 = z ? "PAUSE\n" : "RESUME\n";
                if (((C0) c0036s0.lI).IIll) {
                    this.IIll.execute(new A(this, c0036s0, str2, i));
                }
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.IIll;
                Z z2 = new Z(this, c0036s0, c0034r0, z, 1);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                scheduledThreadPoolExecutor.schedule(z2, 400L, timeUnit);
                this.IIll.schedule(new A0(this, c0036s0, c0034r0, 0), 1200L, timeUnit);
                return true;
            }
        }
    }

    public final void IlIl(boolean z) {
        C0 c0 = this.lIl;
        if (c0 == null || c0.OO0O) {
            return;
        }
        c0.lI0O = Boolean.valueOf(z);
        if (c0.IIll) {
            IIll(c0, z ? "HOLD 1\n" : "HOLD 0\n");
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0294  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:111:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:134:0x036e  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:174:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:216:0x045b  */
    /* JADX WARN: Code duplicated, block: B:217:0x0460  */
    /* JADX WARN: Code duplicated, block: B:220:0x046b  */
    /* JADX WARN: Code duplicated, block: B:222:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:223:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:225:0x0513  */
    /* JADX WARN: Code duplicated, block: B:228:0x053a  */
    /* JADX WARN: Code duplicated, block: B:229:0x053d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0547  */
    /* JADX WARN: Code duplicated, block: B:233:0x054a  */
    /* JADX WARN: Code duplicated, block: B:306:0x035e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x06c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x055b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0280  */
    /* JADX WARN: Instruction removed from duplicated block: B:220:0x046b, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final C0 IlO0(C0 c0) throws Throwable {
        D0 d0;
        C0025m0 c0025m0;
        C0025m0 c0025m1;
        String str;
        String str2;
        String str3;
        D0 d1;
        C0 c1;
        boolean z;
        String strIll;
        String str4;
        String str5;
        D0 d2;
        String str6;
        Process processIIll;
        C0 c2;
        boolean z2;
        String strIlO0;
        Context context;
        String str7;
        String string;
        File file;
        File noBackupFilesDir;
        File file2;
        File file3;
        File file4;
        ZipFile zipFile;
        Throwable th;
        ZipOutputStream zipOutputStream;
        Throwable th2;
        Enumeration<? extends ZipEntry> enumerationEntries;
        int i;
        ZipEntry zipEntryNextElement;
        String name;
        long length;
        String str8;
        String strIll2;
        H0 h0 = this;
        C0 c3 = c0;
        D0 d3 = c3.lIl;
        C0 c4 = null;
        if (d3 == null) {
            return null;
        }
        if (d3.OO == 0) {
            O00 o00 = c3.OO0;
            String str9 = (String) (o00.isEmpty() ? null : o00.lI[o00.Il]);
            if (str9 != null) {
                if (!(!f1.lIlIO0(str9))) {
                    str9 = null;
                }
                if (str9 != null) {
                    d3.IlI.add("orig_stderr=".concat(X0.lI0OlIl(str9, 160)));
                }
            }
        }
        while (true) {
            int i2 = d3.OO;
            List list = llII;
            if (i2 >= list.size()) {
                return c4;
            }
            if (h0.O00 || c3.OO0O || h0.lIl != c3 || h0.IlI.get() != c3.Il) {
                return c4;
            }
            int i3 = d3.OO;
            d3.OO = i3 + 1;
            String str10 = (String) list.get(i3);
            File file5 = d3.Il;
            String str11 = d3.lI;
            long length2 = file5.length();
            if (length2 <= 0) {
                c0025m1 = new C0025m0(c4, "empty_bin");
            } else {
                String strIlO1 = AbstractC0000a.IlO0(str10, str11);
                String str12 = strIlO1 + "/libgoat_core.so";
                AbstractC0000a.OO0(strIlO1, "subDir");
                AbstractC0000a.OO0(str12, "targetPath");
                String strOO0OO0 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str10));
                String strOO0OO1 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(strIlO1));
                String strOO0OO2 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str12));
                StringBuilder sb = new StringBuilder("__d=");
                sb.append(strOO0OO1);
                sb.append("; __f=");
                sb.append(strOO0OO2);
                sb.append("; __t=\"$__f.tmp.$$\"; { mkdir -p \"$__d\" && chmod 700 \"$__d\" && cat > \"$__t\" && chmod 700 \"$__t\" && mv -f \"$__t\" \"$__f\"; } || { rm -f \"$__t\" 2>/dev/null || true; exit 1; }; for __o in ");
                C0025m0 c0025m0OO0 = OO0(Ill.II(sb, strOO0OO0, "/.goat_core_*; do [ -e \"$__o\" ] && [ \"$__o\" != \"$__d\" ] && rm -rf \"$__o\" 2>/dev/null || true; done; __sz=$(wc -c < \"$__f\" 2>/dev/null); __h=$(sha256sum \"$__f\" 2>/dev/null); __h=${__h%% *}; printf 'GOAT_STAGED_OK|%s|%s|%s\\n' \"$__sz\" \"$__h\" \"$__f\""), file5, 8000L);
                int iIntValue = ((Number) c0025m0OO0.Il).intValue();
                String str13 = (String) c0025m0OO0.lI;
                String strIll3 = Ill(str13, length2, str11);
                if (strIll3 != null) {
                    c0025m1 = new C0025m0(strIll3, "stdin_ok(" + str10 + ")");
                } else {
                    Context context2 = h0.Il;
                    File noBackupFilesDir2 = context2.getNoBackupFilesDir();
                    if (noBackupFilesDir2 == null) {
                        noBackupFilesDir2 = context2.getFilesDir();
                    }
                    File file6 = new File(noBackupFilesDir2, ".goat_core_xfer.tmp");
                    try {
                        try {
                            if (!noBackupFilesDir2.exists()) {
                                try {
                                    noBackupFilesDir2.mkdirs();
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        file6.delete();
                                    } catch (Exception unused) {
                                    }
                                    throw th;
                                }
                            }
                            FileInputStream fileInputStream = new FileInputStream(file5);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file6);
                                try {
                                    byte[] bArr = new byte[32768];
                                    while (true) {
                                        int i4 = fileInputStream.read(bArr);
                                        if (i4 <= 0) {
                                            break;
                                        }
                                        d0 = d3;
                                        try {
                                            fileOutputStream.write(bArr, 0, i4);
                                            d3 = d0;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            Throwable th5 = th;
                                            try {
                                                throw th5;
                                            } catch (Throwable th6) {
                                                AbstractC0000a.IIll(fileOutputStream, th5);
                                                throw th6;
                                            }
                                        }
                                    }
                                    d0 = d3;
                                    try {
                                        AbstractC0000a.IIll(fileOutputStream, null);
                                        try {
                                            AbstractC0000a.IIll(fileInputStream, null);
                                            file6.setReadable(true, false);
                                            String absolutePath = file6.getAbsolutePath();
                                            AbstractC0000a.O0O(absolutePath, "getAbsolutePath(...)");
                                            C0025m0 c0025m0OO1 = OO0(AbstractC0000a.llI(absolutePath, str10, strIlO1, str12), null, 8000L);
                                            int iIntValue2 = ((Number) c0025m0OO1.Il).intValue();
                                            String str14 = (String) c0025m0OO1.lI;
                                            String strIll4 = Ill(str14, length2, str11);
                                            if (strIll4 != null) {
                                                c0025m0 = new C0025m0(strIll4, "appcopy_ok(" + str10 + ")");
                                                file6.delete();
                                            } else {
                                                str = "cp_rc=" + iIntValue2 + ":" + X0.lI0OlIl(f1.llIIO0(str14, "\n", " ", false), 120);
                                                try {
                                                    file6.delete();
                                                } catch (Exception unused2) {
                                                }
                                                String str15 = "pipe_rc=" + iIntValue + ":" + X0.lI0OlIl(f1.llIIO0(str13, "\n", " ", false), 120);
                                                StringBuilder sb2 = new StringBuilder("stage_failed(");
                                                sb2.append(str10);
                                                sb2.append("|");
                                                sb2.append(str15);
                                                sb2.append("|");
                                                c0025m0 = new C0025m0(null, Ill.II(sb2, str, ")"));
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            String simpleName = e.getClass().getSimpleName();
                                            String message = e.getMessage();
                                            if (message == null) {
                                                message = "";
                                            }
                                            str = "cp_err=" + simpleName + ":" + X0.lI0OlIl(message, 80);
                                        }
                                        c0025m1 = c0025m0;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        Throwable th8 = th;
                                        try {
                                            throw th8;
                                        } catch (Throwable th9) {
                                            AbstractC0000a.IIll(fileInputStream, th8);
                                            throw th9;
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    d0 = d3;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                d0 = d3;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        d0 = d3;
                    }
                }
                str2 = (String) c0025m1.Il;
                str3 = (String) c0025m1.lI;
                d1 = d0;
                d1.IlI.add(str3);
                if (str2 != null) {
                    strIlO0 = AbstractC0000a.IlO0(str10, d1.lI);
                    context = this.Il;
                    str7 = context.getApplicationInfo().sourceDir;
                    if (str7 == null) {
                        str7 = "";
                    }
                    string = X0.llO0IlI(str7).toString();
                    if (string.length() == 0) {
                        file3 = null;
                        z = false;
                    } else {
                        file = new File(string);
                        if (file.isFile()) {
                            noBackupFilesDir = context.getNoBackupFilesDir();
                            if (noBackupFilesDir == null) {
                                noBackupFilesDir = context.getFilesDir();
                            }
                            if (!noBackupFilesDir.exists()) {
                                noBackupFilesDir.mkdirs();
                            }
                            String str16 = file.length() + ":" + file.lastModified();
                            File file7 = new File(noBackupFilesDir, ".goat_touch_daemon.stamp");
                            file2 = new File(noBackupFilesDir, ".goat_touch_daemon.jar");
                            try {
                                if (file2.isFile() || file2.length() <= 0 || !file7.isFile() || !AbstractC0000a.lI(X0.llO0IlI(O0O0OO.lIlIO0(file7, llO0.Il)).toString(), str16)) {
                                    file4 = new File(noBackupFilesDir, ".goat_touch_daemon.jar.tmp");
                                    zipFile = new ZipFile(file);
                                    try {
                                        zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file4), 8192));
                                        try {
                                            enumerationEntries = zipFile.entries();
                                            byte[] bArr2 = new byte[32768];
                                            i = 0;
                                            while (enumerationEntries.hasMoreElements()) {
                                                try {
                                                    Enumeration<? extends ZipEntry> enumeration = enumerationEntries;
                                                    zipEntryNextElement = enumerationEntries.nextElement();
                                                    if (zipEntryNextElement.isDirectory()) {
                                                        str2 = str2;
                                                        str3 = str3;
                                                        d1 = d1;
                                                    } else {
                                                        d1 = d1;
                                                        try {
                                                            name = zipEntryNextElement.getName();
                                                            AbstractC0000a.Ill(name);
                                                            str2 = str2;
                                                            try {
                                                                if (f1.O0IlO0(name, "classes", false) || !name.endsWith(".dex")) {
                                                                    str3 = str3;
                                                                } else {
                                                                    str3 = str3;
                                                                    try {
                                                                        if (!(X0.OO0O0O(name, '/', false, 2) >= 0)) {
                                                                            zipOutputStream.putNextEntry(new ZipEntry(name));
                                                                            InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                                                                            while (true) {
                                                                                try {
                                                                                    int i5 = inputStream.read(bArr2);
                                                                                    if (i5 <= 0) {
                                                                                        break;
                                                                                    }
                                                                                    zipOutputStream.write(bArr2, 0, i5);
                                                                                } catch (Throwable th13) {
                                                                                    try {
                                                                                        throw th13;
                                                                                    } catch (Throwable th14) {
                                                                                        AbstractC0000a.IIll(inputStream, th13);
                                                                                        throw th14;
                                                                                    }
                                                                                }
                                                                            }
                                                                            AbstractC0000a.IIll(inputStream, null);
                                                                            zipOutputStream.closeEntry();
                                                                            i++;
                                                                        }
                                                                    } catch (Throwable th15) {
                                                                        th = th15;
                                                                        th2 = th;
                                                                        z = false;
                                                                        try {
                                                                            throw th2;
                                                                        } catch (Throwable th16) {
                                                                            try {
                                                                                AbstractC0000a.IIll(zipOutputStream, th2);
                                                                                throw th16;
                                                                            } catch (Throwable th17) {
                                                                                th = th17;
                                                                                th = th;
                                                                                try {
                                                                                    throw th;
                                                                                } catch (Throwable th18) {
                                                                                    AbstractC0000a.IIll(zipFile, th);
                                                                                    throw th18;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th19) {
                                                                th = th19;
                                                                str3 = str3;
                                                                th2 = th;
                                                                z = false;
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th20) {
                                                            th = th20;
                                                            str2 = str2;
                                                        }
                                                    }
                                                    str2 = str2;
                                                    enumerationEntries = enumeration;
                                                    str3 = str3;
                                                    d1 = d1;
                                                } catch (Throwable th21) {
                                                    th = th21;
                                                    str2 = str2;
                                                    str3 = str3;
                                                    d1 = d1;
                                                }
                                            }
                                            str2 = str2;
                                            str3 = str3;
                                            d1 = d1;
                                            try {
                                                AbstractC0000a.IIll(zipOutputStream, null);
                                                try {
                                                    AbstractC0000a.IIll(zipFile, null);
                                                    if (i == 0 && file4.isFile() && file4.length() > 0) {
                                                        z = false;
                                                        try {
                                                            file4.setReadable(true, false);
                                                            if (!file4.renameTo(file2)) {
                                                                O0O0OO.IIlIlI(file4, file2);
                                                                file4.delete();
                                                            }
                                                            z = false;
                                                            file2.setReadable(true, false);
                                                            O0O0OO.llIIO0(file7, str16, llO0.Il);
                                                            file3 = file2;
                                                        } catch (Throwable unused3) {
                                                            file3 = null;
                                                        }
                                                    } else {
                                                        z = false;
                                                        file4.delete();
                                                        file3 = null;
                                                    }
                                                } catch (Throwable unused4) {
                                                    z = false;
                                                }
                                            } catch (Throwable th22) {
                                                th = th22;
                                                z = false;
                                                th = th;
                                                throw th;
                                            }
                                        } catch (Throwable th23) {
                                            str2 = str2;
                                            str3 = str3;
                                            d1 = d1;
                                            z = false;
                                            th2 = th23;
                                        }
                                    } catch (Throwable th24) {
                                        th = th24;
                                        str2 = str2;
                                        str3 = str3;
                                        d1 = d1;
                                    }
                                } else {
                                    file3 = file2;
                                }
                            } catch (Throwable unused5) {
                                str2 = str2;
                                str3 = str3;
                                d1 = d1;
                            }
                        } else {
                            file3 = null;
                        }
                        z = false;
                    }
                    if (file3 == null) {
                        c1 = null;
                        strIll = null;
                    } else {
                        length = file3.length();
                        if (length <= 0) {
                            c1 = null;
                            strIll = null;
                        } else {
                            str8 = strIlO0 + "/touch.jar";
                            AbstractC0000a.OO0(strIlO0, "subDir");
                            AbstractC0000a.OO0(str8, "targetPath");
                            strIll2 = Ill((String) OO0("__d=" + AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(strIlO0)) + "; __f=" + AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str8)) + "; __t=\"$__f.tmp.$$\"; { mkdir -p \"$__d\" && chmod 711 \"$__d\" && cat > \"$__t\" && chmod 444 \"$__t\" && mv -f \"$__t\" \"$__f\"; } || { rm -f \"$__t\" 2>/dev/null || true; exit 1; }; __sz=$(wc -c < \"$__f\" 2>/dev/null); printf 'GOAT_STAGED_OK|%s||%s\\n' \"$__sz\" \"$__f\"", file3, 5000L).lI, length, "");
                            if (strIll2 != null) {
                                strIll = strIll2;
                                c1 = null;
                            } else {
                                String absolutePath2 = file3.getAbsolutePath();
                                AbstractC0000a.O0O(absolutePath2, "getAbsolutePath(...)");
                                String strOO0OO3 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(absolutePath2));
                                String strOO0OO4 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(strIlO0));
                                String strOO0OO5 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str8));
                                StringBuilder sb3 = new StringBuilder("__s=");
                                sb3.append(strOO0OO3);
                                sb3.append("; __d=");
                                sb3.append(strOO0OO4);
                                sb3.append("; __f=");
                                c1 = null;
                                strIll = Ill((String) OO0(Ill.II(sb3, strOO0OO5, "; __t=\"$__f.tmp.$$\"; { mkdir -p \"$__d\" && chmod 711 \"$__d\" && cp \"$__s\" \"$__t\" && chmod 444 \"$__t\" && mv -f \"$__t\" \"$__f\"; } || { rm -f \"$__t\" 2>/dev/null || true; exit 1; }; __sz=$(wc -c < \"$__f\" 2>/dev/null); printf 'GOAT_STAGED_OK|%s||%s\\n' \"$__sz\" \"$__f\""), null, 5000L).lI, length, "");
                            }
                        }
                    }
                } else {
                    str2 = str2;
                    str3 = str3;
                    d1 = d1;
                    c1 = null;
                    z = false;
                    strIll = null;
                }
                OO0OO0 oo0oo0 = c0.OO;
                JSONObject jSONObjectPut = new JSONObject().put("dir", str10).put("note", str3);
                if (str2 == null) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("staged_path", str4);
                if (strIll == null) {
                    str5 = "";
                } else {
                    str5 = strIll;
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("staged_touch_jar", str5);
                AbstractC0000a.O0O(jSONObjectPut3, "put(...)");
                oo0oo0.II("core_stage_fallback", jSONObjectPut3, true);
                if (str2 == null) {
                    C0 c5 = c1;
                    h0 = this;
                    c3 = c0;
                    d3 = d1;
                    c4 = c5;
                } else {
                    if (!this.O00 || c0.OO0O || this.lIl != c0 || this.IlI.get() != c0.Il) {
                        return c1;
                    }
                    if (strIll == null || strIll.length() == 0) {
                        d2 = d1;
                        str6 = d2.ll;
                    } else {
                        d2 = d1;
                        str6 = d2.ll + " GOAT_TOUCH_JAR=" + AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(strIll));
                    }
                    String strLIl = AbstractC0000a.lIl(c0.IIl, d2.II, str6, str2, d2.f4O0, d2.lI, -1, false);
                    try {
                        processIIll = C0050z0.IIll();
                        try {
                            OutputStream outputStream = processIIll.getOutputStream();
                            byte[] bytes = (strLIl + "\n").getBytes(llO0.Il);
                            AbstractC0000a.O0O(bytes, "getBytes(...)");
                            outputStream.write(bytes);
                            processIIll.getOutputStream().flush();
                            break;
                        } catch (IOException unused6) {
                        }
                    } catch (Exception e3) {
                        C0 c6 = c1;
                        d2.IlI.add("spawn_err(" + str10 + ":" + e3.getClass().getSimpleName() + ")");
                        c0.OO.lI("core_stage_spawn_failed", e3);
                        d3 = d2;
                        c4 = c6;
                        c3 = c0;
                        h0 = this;
                    }
                }
            }
            d0 = d3;
            str2 = (String) c0025m1.Il;
            str3 = (String) c0025m1.lI;
            d1 = d0;
            d1.IlI.add(str3);
            if (str2 != null) {
                strIlO0 = AbstractC0000a.IlO0(str10, d1.lI);
                context = this.Il;
                str7 = context.getApplicationInfo().sourceDir;
                if (str7 == null) {
                    str7 = "";
                }
                string = X0.llO0IlI(str7).toString();
                if (string.length() == 0) {
                    file3 = null;
                    z = false;
                } else {
                    file = new File(string);
                    if (file.isFile()) {
                        file3 = null;
                    } else {
                        noBackupFilesDir = context.getNoBackupFilesDir();
                        if (noBackupFilesDir == null) {
                            noBackupFilesDir = context.getFilesDir();
                        }
                        if (!noBackupFilesDir.exists()) {
                            noBackupFilesDir.mkdirs();
                        }
                        String str17 = file.length() + ":" + file.lastModified();
                        File file8 = new File(noBackupFilesDir, ".goat_touch_daemon.stamp");
                        file2 = new File(noBackupFilesDir, ".goat_touch_daemon.jar");
                        if (file2.isFile()) {
                        }
                        file4 = new File(noBackupFilesDir, ".goat_touch_daemon.jar.tmp");
                        zipFile = new ZipFile(file);
                        zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file4), 8192));
                        enumerationEntries = zipFile.entries();
                        byte[] bArr3 = new byte[32768];
                        i = 0;
                        while (enumerationEntries.hasMoreElements()) {
                            Enumeration<? extends ZipEntry> enumeration2 = enumerationEntries;
                            zipEntryNextElement = enumerationEntries.nextElement();
                            if (zipEntryNextElement.isDirectory()) {
                                d1 = d1;
                                name = zipEntryNextElement.getName();
                                AbstractC0000a.Ill(name);
                                str2 = str2;
                                if (f1.O0IlO0(name, "classes", false)) {
                                    str3 = str3;
                                } else {
                                    str3 = str3;
                                }
                            } else {
                                str2 = str2;
                                str3 = str3;
                                d1 = d1;
                            }
                            str2 = str2;
                            enumerationEntries = enumeration2;
                            str3 = str3;
                            d1 = d1;
                        }
                        str2 = str2;
                        str3 = str3;
                        d1 = d1;
                        AbstractC0000a.IIll(zipOutputStream, null);
                        AbstractC0000a.IIll(zipFile, null);
                        if (i == 0) {
                        }
                        z = false;
                        file4.delete();
                        file3 = null;
                    }
                    z = false;
                }
                if (file3 == null) {
                    c1 = null;
                    strIll = null;
                } else {
                    length = file3.length();
                    if (length <= 0) {
                        c1 = null;
                        strIll = null;
                    } else {
                        str8 = strIlO0 + "/touch.jar";
                        AbstractC0000a.OO0(strIlO0, "subDir");
                        AbstractC0000a.OO0(str8, "targetPath");
                        strIll2 = Ill((String) OO0("__d=" + AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(strIlO0)) + "; __f=" + AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str8)) + "; __t=\"$__f.tmp.$$\"; { mkdir -p \"$__d\" && chmod 711 \"$__d\" && cat > \"$__t\" && chmod 444 \"$__t\" && mv -f \"$__t\" \"$__f\"; } || { rm -f \"$__t\" 2>/dev/null || true; exit 1; }; __sz=$(wc -c < \"$__f\" 2>/dev/null); printf 'GOAT_STAGED_OK|%s||%s\\n' \"$__sz\" \"$__f\"", file3, 5000L).lI, length, "");
                        if (strIll2 != null) {
                            strIll = strIll2;
                            c1 = null;
                        } else {
                            String absolutePath3 = file3.getAbsolutePath();
                            AbstractC0000a.O0O(absolutePath3, "getAbsolutePath(...)");
                            String strOO0OO6 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(absolutePath3));
                            String strOO0OO7 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(strIlO0));
                            String strOO0OO8 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str8));
                            StringBuilder sb4 = new StringBuilder("__s=");
                            sb4.append(strOO0OO6);
                            sb4.append("; __d=");
                            sb4.append(strOO0OO7);
                            sb4.append("; __f=");
                            c1 = null;
                            strIll = Ill((String) OO0(Ill.II(sb4, strOO0OO8, "; __t=\"$__f.tmp.$$\"; { mkdir -p \"$__d\" && chmod 711 \"$__d\" && cp \"$__s\" \"$__t\" && chmod 444 \"$__t\" && mv -f \"$__t\" \"$__f\"; } || { rm -f \"$__t\" 2>/dev/null || true; exit 1; }; __sz=$(wc -c < \"$__f\" 2>/dev/null); printf 'GOAT_STAGED_OK|%s||%s\\n' \"$__sz\" \"$__f\""), null, 5000L).lI, length, "");
                        }
                    }
                }
            } else {
                str2 = str2;
                str3 = str3;
                d1 = d1;
                c1 = null;
                z = false;
                strIll = null;
            }
            OO0OO0 oo0oo1 = c0.OO;
            JSONObject jSONObjectPut4 = new JSONObject().put("dir", str10).put("note", str3);
            if (str2 == null) {
                str4 = "";
            } else {
                str4 = str2;
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("staged_path", str4);
            if (strIll == null) {
                str5 = "";
            } else {
                str5 = strIll;
            }
            JSONObject jSONObjectPut6 = jSONObjectPut5.put("staged_touch_jar", str5);
            AbstractC0000a.O0O(jSONObjectPut6, "put(...)");
            oo0oo1.II("core_stage_fallback", jSONObjectPut6, true);
            if (str2 == null) {
                if (!this.O00) {
                }
                return c1;
            }
            C0 c7 = c1;
            h0 = this;
            c3 = c0;
            d3 = d1;
            c4 = c7;
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(processIIll.getOutputStream(), llO0.Il));
        boolean z3 = z;
        C0 c8 = new C0(c0.Il, processIIll, bufferedWriter, c0.ll, c0.OO, c0.IlI, d2, c0.IIl, System.currentTimeMillis(), SystemClock.uptimeMillis(), str2, -1052672);
        synchronized (this.OO) {
            try {
                if (this.O00 || c0.OO0O || this.lIl != c0 || this.IlI.get() != c0.Il) {
                    c2 = c8;
                    c2.OO0O = true;
                    z2 = z3;
                } else {
                    c2 = c8;
                    c2.O0O0 = c0.O0O0;
                    c2.IlO0 = c0.IlO0;
                    c2.lI0O = c0.lI0O;
                    c2.IIO0 = c0.IIO0;
                    c2.llO0 = c0.llO0;
                    c2.OOlI = c0.OOlI;
                    c2.IlIlI = c0.IlIlI;
                    this.lIl = c2;
                    z2 = true;
                }
            } catch (Throwable th25) {
                throw th25;
            }
        }
        if (z2) {
            return c2;
        }
        try {
            bufferedWriter.close();
        } catch (Exception unused7) {
        }
        AbstractC0000a.lI0O(processIIll);
        return null;
    }

    public final void O0(C0 c0) {
        if (this.O00 || !c0.IIll) {
            return;
        }
        if (c0.OO0O) {
            llII(c0);
            return;
        }
        C0024m c0024m = new C0024m();
        String str = c0.IlO0;
        if (str != null) {
            c0024m.add(str);
        }
        if (AbstractC0000a.lI(c0.lI0O, Boolean.TRUE)) {
            c0024m.add("HOLD 1\n");
        }
        if (c0.IIO0) {
            c0.IIO0 = false;
            c0024m.add("DISPLAY_CHANGED\n");
        }
        String str2 = c0.llO0;
        if (str2 != null) {
            c0024m.add(str2);
        }
        if (c0.O0O0) {
            c0024m.add("PAUSE\n");
        }
        C0024m c0024mO0 = AbstractC0000a.O0(c0024m);
        if (c0024mO0.isEmpty()) {
            return;
        }
        synchronized (this) {
            if (this.O00) {
                return;
            }
            this.IIll.execute(new A(this, c0, c0024mO0, 3));
        }
    }

    public final void O00(int i) {
        if (i <= 0) {
            return;
        }
        try {
            O0O0OO.llIIO0(new File(this.Il.getFilesDir(), "goat_core_pc.pid"), String.valueOf(i), llO0.Il);
        } catch (Exception unused) {
        }
    }

    public final synchronized void O0O0(boolean z) {
        IIO0 iio0O0;
        try {
            if (this.O00) {
                return;
            }
            C0036s0 c0036s0 = new C0036s0(false);
            C0034r0 c0034r0 = new C0034r0();
            synchronized (this.OO) {
                c0034r0.Il = this.IlI.incrementAndGet();
                this.IIl = 0L;
                c0036s0.lI = this.lIl;
                this.lIl = null;
                C0 c0 = (C0) c0036s0.lI;
                if (c0 != null) {
                    c0.OO0O = true;
                }
                iio0O0 = lI0O.O0(this.Il, true, new C0003b0(z, 1));
            }
            this.f9O0.lI(iio0O0);
            if (c0036s0.lI != null) {
                this.lIlI.execute(new A0(this, c0036s0, c0034r0, 1));
            } else {
                this.lIlI.execute(new IlO0IlI(this, c0034r0, 6));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void O0OO(C0 c0, long j) throws JSONException {
        boolean zLIllIl;
        boolean zLIllIl2;
        boolean zLIllIl3;
        OO0OO0 oo0oo0 = c0.OO;
        JSONObject jSONObjectPut = new JSONObject().put("native_pid", c0.lIlI).put("core_ready", c0.IIll);
        AbstractC0000a.O0O(jSONObjectPut, "put(...)");
        oo0oo0.II("stop_requested", jSONObjectPut, true);
        boolean z = false;
        if (!c0.IIll) {
            long jUptimeMillis = SystemClock.uptimeMillis() + 450;
            while (!c0.IIll && SystemClock.uptimeMillis() < jUptimeMillis) {
                try {
                    zLIllIl3 = AbstractC0000a.lIllIl(c0.lI, 25L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException unused) {
                    zLIllIl3 = false;
                }
                if (zLIllIl3) {
                    if (c0.f3O0) {
                        II(c0.lIlI);
                        return;
                    }
                    return;
                }
            }
        }
        if (c0.IIll) {
            llII(c0);
            try {
                zLIllIl2 = AbstractC0000a.lIllIl(c0.lI, 1600L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused2) {
                zLIllIl2 = false;
            }
            if (zLIllIl2) {
                try {
                    synchronized (c0.II) {
                        c0.II.close();
                    }
                } catch (Exception unused3) {
                }
                if (c0.f3O0) {
                    II(c0.lIlI);
                    return;
                }
                return;
            }
        }
        try {
            synchronized (c0.II) {
                c0.II.close();
            }
        } catch (Exception unused4) {
        }
        try {
            zLIllIl = AbstractC0000a.lIllIl(c0.lI, 700L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused5) {
            zLIllIl = false;
        }
        if (zLIllIl) {
            if (c0.f3O0) {
                II(c0.lIlI);
                return;
            }
            return;
        }
        int i = c0.lIlI;
        if (j > 0 && this.IlI.get() == j) {
            z = true;
        }
        if (!c0.f3O0) {
            OO0OO0 oo0oo1 = c0.OO;
            JSONObject jSONObjectPut2 = new JSONObject().put("native_pid", i).put("allow_any_fallback", z).put("signals", "TERM then KILL");
            AbstractC0000a.O0O(jSONObjectPut2, "put(...)");
            oo0oo1.II("stop_signal_fallback", jSONObjectPut2, true);
            try {
                C0050z0 c0050z0 = C0050z0.Il;
                String str = c0.IIl;
                AbstractC0000a.OO0(str, "runId");
                Process processIlIl = C0050z0.Il.IlIl(AbstractC0000a.IlI(i, str, z).concat("if [ -n \"$target_pids\" ]; then kill -TERM $target_pids 2>/dev/null || true; sleep 0.25; kill -KILL $target_pids 2>/dev/null || true; fi"), (4 & 2) != 0, true);
                AbstractC0000a.lIllIl(processIlIl, 2000L, TimeUnit.MILLISECONDS);
                AbstractC0000a.lI0O(processIlIl);
            } catch (Exception e) {
                c0.OO.lI("stop_signal_failed", e);
            }
        }
        OO0OO0 oo0oo2 = c0.OO;
        JSONObject jSONObjectPut3 = new JSONObject().put("native_pid", i);
        AbstractC0000a.O0O(jSONObjectPut3, "put(...)");
        oo0oo2.II("force_launcher_exit", jSONObjectPut3, true);
        try {
            AbstractC0000a.lI0O(c0.lI);
            AbstractC0000a.lIllIl(c0.lI, 500L, TimeUnit.MILLISECONDS);
        } catch (Exception e2) {
            c0.OO.lI("force_launcher_exit_failed", e2);
        }
        if (c0.f3O0) {
            II(i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x005b  */
    /* JADX WARN: Code duplicated, block: B:131:0x027d A[Catch: Exception -> 0x0089, TryCatch #1 {Exception -> 0x0089, blocks: (B:7:0x0024, B:9:0x002c, B:13:0x005e, B:16:0x0067, B:18:0x0081, B:23:0x008d, B:25:0x0091, B:27:0x0097, B:30:0x00a0, B:32:0x00ab, B:33:0x00af, B:36:0x00b8, B:38:0x00c1, B:40:0x00c7, B:41:0x00d4, B:43:0x00d8, B:46:0x00de, B:49:0x00e8, B:51:0x00f5, B:52:0x00f8, B:53:0x0113, B:56:0x011b, B:58:0x0121, B:59:0x0130, B:62:0x013a, B:64:0x0147, B:65:0x014a, B:68:0x0156, B:72:0x0163, B:85:0x018e, B:86:0x01a1, B:156:0x0306, B:163:0x0325, B:75:0x016d, B:78:0x0177, B:82:0x0184, B:87:0x01a6, B:91:0x01b3, B:94:0x01bd, B:97:0x01c8, B:100:0x01d2, B:101:0x01e6, B:131:0x027d, B:133:0x0285, B:104:0x01f0, B:107:0x01fa, B:108:0x020b, B:109:0x0211, B:113:0x021f, B:116:0x0229, B:117:0x023e, B:120:0x0248, B:121:0x025d, B:125:0x0269, B:128:0x0273, B:135:0x02a4, B:138:0x02ad, B:141:0x02b9, B:145:0x02c6, B:148:0x02cf, B:151:0x02db, B:154:0x02e4, B:155:0x02f9, B:165:0x033d, B:166:0x0342, B:169:0x034c, B:171:0x0359, B:172:0x035e, B:175:0x0368, B:177:0x0381, B:180:0x038b, B:181:0x03a0, B:184:0x03ae, B:186:0x03e4, B:188:0x03f3, B:190:0x03f9, B:192:0x0405, B:193:0x0419, B:196:0x0421), top: B:245:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0285 A[Catch: Exception -> 0x0089, TryCatch #1 {Exception -> 0x0089, blocks: (B:7:0x0024, B:9:0x002c, B:13:0x005e, B:16:0x0067, B:18:0x0081, B:23:0x008d, B:25:0x0091, B:27:0x0097, B:30:0x00a0, B:32:0x00ab, B:33:0x00af, B:36:0x00b8, B:38:0x00c1, B:40:0x00c7, B:41:0x00d4, B:43:0x00d8, B:46:0x00de, B:49:0x00e8, B:51:0x00f5, B:52:0x00f8, B:53:0x0113, B:56:0x011b, B:58:0x0121, B:59:0x0130, B:62:0x013a, B:64:0x0147, B:65:0x014a, B:68:0x0156, B:72:0x0163, B:85:0x018e, B:86:0x01a1, B:156:0x0306, B:163:0x0325, B:75:0x016d, B:78:0x0177, B:82:0x0184, B:87:0x01a6, B:91:0x01b3, B:94:0x01bd, B:97:0x01c8, B:100:0x01d2, B:101:0x01e6, B:131:0x027d, B:133:0x0285, B:104:0x01f0, B:107:0x01fa, B:108:0x020b, B:109:0x0211, B:113:0x021f, B:116:0x0229, B:117:0x023e, B:120:0x0248, B:121:0x025d, B:125:0x0269, B:128:0x0273, B:135:0x02a4, B:138:0x02ad, B:141:0x02b9, B:145:0x02c6, B:148:0x02cf, B:151:0x02db, B:154:0x02e4, B:155:0x02f9, B:165:0x033d, B:166:0x0342, B:169:0x034c, B:171:0x0359, B:172:0x035e, B:175:0x0368, B:177:0x0381, B:180:0x038b, B:181:0x03a0, B:184:0x03ae, B:186:0x03e4, B:188:0x03f3, B:190:0x03f9, B:192:0x0405, B:193:0x0419, B:196:0x0421), top: B:245:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x02f9 A[Catch: Exception -> 0x0089, TryCatch #1 {Exception -> 0x0089, blocks: (B:7:0x0024, B:9:0x002c, B:13:0x005e, B:16:0x0067, B:18:0x0081, B:23:0x008d, B:25:0x0091, B:27:0x0097, B:30:0x00a0, B:32:0x00ab, B:33:0x00af, B:36:0x00b8, B:38:0x00c1, B:40:0x00c7, B:41:0x00d4, B:43:0x00d8, B:46:0x00de, B:49:0x00e8, B:51:0x00f5, B:52:0x00f8, B:53:0x0113, B:56:0x011b, B:58:0x0121, B:59:0x0130, B:62:0x013a, B:64:0x0147, B:65:0x014a, B:68:0x0156, B:72:0x0163, B:85:0x018e, B:86:0x01a1, B:156:0x0306, B:163:0x0325, B:75:0x016d, B:78:0x0177, B:82:0x0184, B:87:0x01a6, B:91:0x01b3, B:94:0x01bd, B:97:0x01c8, B:100:0x01d2, B:101:0x01e6, B:131:0x027d, B:133:0x0285, B:104:0x01f0, B:107:0x01fa, B:108:0x020b, B:109:0x0211, B:113:0x021f, B:116:0x0229, B:117:0x023e, B:120:0x0248, B:121:0x025d, B:125:0x0269, B:128:0x0273, B:135:0x02a4, B:138:0x02ad, B:141:0x02b9, B:145:0x02c6, B:148:0x02cf, B:151:0x02db, B:154:0x02e4, B:155:0x02f9, B:165:0x033d, B:166:0x0342, B:169:0x034c, B:171:0x0359, B:172:0x035e, B:175:0x0368, B:177:0x0381, B:180:0x038b, B:181:0x03a0, B:184:0x03ae, B:186:0x03e4, B:188:0x03f3, B:190:0x03f9, B:192:0x0405, B:193:0x0419, B:196:0x0421), top: B:245:0x0024 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:70:0x015e. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:133:0x0285, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final IIO0 OO(C0 c0, String str, JSONObject jSONObject) {
        lI0OIl li0oil;
        String str2;
        StringBuilder sb;
        String string;
        String str3;
        StringBuilder sb2;
        if (jSONObject == null) {
            O0O(c0, str);
            return null;
        }
        try {
            c0.O0Il = true;
            try {
                String strOptString = jSONObject.optString("type");
                if (strOptString != null) {
                    int iHashCode = strOptString.hashCode();
                    li0oil = this.lI;
                    String str4 = "";
                    try {
                        switch (iHashCode) {
                            case -1981386743:
                                li0oil = null;
                                if (strOptString.equals("player_bought")) {
                                    String strOptString2 = jSONObject.optString("player", "");
                                    AbstractC0000a.O0O(strOptString2, "optString(...)");
                                    String string2 = X0.llO0IlI(strOptString2).toString();
                                    String strOptString3 = jSONObject.optString("query", "");
                                    AbstractC0000a.O0O(strOptString3, "optString(...)");
                                    String string3 = X0.llO0IlI(strOptString3).toString();
                                    int iOptInt = jSONObject.optInt("price", 0);
                                    int iOptInt2 = jSONObject.optInt("coins", 0);
                                    int iOptInt3 = jSONObject.optInt("gems", 0);
                                    StringBuilder sb3 = new StringBuilder("Đã mua cầu thủ: ");
                                    if (string2.length() == 0) {
                                        string2 = string3;
                                    }
                                    sb3.append(string2);
                                    if (iOptInt > 0) {
                                        sb3.append(" (" + iOptInt + " Xu)");
                                    }
                                    String string4 = sb3.toString();
                                    AbstractC0000a.O0O(string4, "toString(...)");
                                    return lI0O.O0(this.Il, true, new IlO0(string4, iOptInt2, iOptInt3, string3, 2));
                                }
                                break;
                            case -1587302978:
                                li0oil = null;
                                strOptString.equals("core_exit");
                                break;
                            case -1001078227:
                                li0oil = null;
                                if (strOptString.equals("progress")) {
                                    int iOptInt4 = jSONObject.optInt("match", 0);
                                    int iOptInt5 = jSONObject.optInt("total", 0);
                                    String strOptString4 = jSONObject.optString("status", "");
                                    AbstractC0000a.Ill(strOptString4);
                                    if (strOptString4.length() > 0) {
                                        c0.IlO0l = strOptString4;
                                    }
                                    return lI0O.O0(this.Il, true, new IlO0(c0, iOptInt4, iOptInt5, strOptString4, 1));
                                }
                                break;
                            case -997440927:
                                li0oil = null;
                                if (strOptString.equals("bubble_passthrough")) {
                                    int iOptInt6 = jSONObject.optInt("ms", 260);
                                    IIlO0I iIlO0I = this.II;
                                    if (iIlO0I != null) {
                                        iIlO0I.lI(Integer.valueOf(iOptInt6));
                                    }
                                }
                                break;
                            case -995321554:
                                if (strOptString.equals("paused")) {
                                    boolean zOptBoolean = jSONObject.optBoolean("paused", false);
                                    c0.IIllI = zOptBoolean;
                                    if (zOptBoolean != c0.O0O0) {
                                        return null;
                                    }
                                    c0.lIlIl = true;
                                    String strOptString5 = jSONObject.optString("status", zOptBoolean ? "Đã tạm dừng" : c0.IlO0l);
                                    if (!zOptBoolean) {
                                        AbstractC0000a.Ill(strOptString5);
                                        if (!f1.lIlIO0(strOptString5)) {
                                            c0.IlO0l = strOptString5;
                                        }
                                    }
                                    return lI0O.O0(this.Il, true, new E0(0, strOptString5, zOptBoolean));
                                }
                                li0oil = null;
                                break;
                            case -934426595:
                                if (strOptString.equals("result")) {
                                    lI0O li0o = lIll.Il;
                                    jSONObject.optString("mode", "");
                                    li0o.getClass();
                                    lI0O li0o2 = lIll.Il;
                                    C0005c0 c0005c0 = new C0005c0(jSONObject.optInt("match", 0), jSONObject.optInt("our_goals", 0), jSONObject.optInt("opp_goals", 0), "Career");
                                    int iOptInt7 = jSONObject.optInt("coins", 0);
                                    int iOptInt8 = jSONObject.optInt("gems", 0);
                                    Integer numValueOf = jSONObject.has("coins_earned") ? Integer.valueOf(jSONObject.optInt("coins_earned", 0)) : null;
                                    Integer numValueOf2 = jSONObject.has(
                                    /*  JADX ERROR: Method code generation error
                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: ?: TERNARY (r15v9 'numValueOf2' java.lang.Integer) = ((wrap boolean:0x03f3: INVOKE (r30v0 'jSONObject' org.json.JSONObject), (r21v0 java.lang.String) VIRTUAL call: org.json.JSONObject.has(java.lang.String):boolean A[Catch: Exception -> 0x0089, MD:(java.lang.String):boolean (c), WRAPPED]) != false) ? (wrap ??:0x0402: INVOKE 
                                          (wrap int:0x03fa: INVOKE (r30v0 'jSONObject' org.json.JSONObject), ("gems_earned"), (0 int) VIRTUAL call: org.json.JSONObject.optInt(java.lang.String, int):int A[Catch: Exception -> 0x0089, MD:(java.lang.String, int):int (c), WRAPPED])
                                         STATIC call: java.lang.Integer.valueOf(int):java.lang.Integer A[Catch: Exception -> 0x0089, MD:(int):java.lang.Integer (c), WRAPPED]) : (null java.lang.Integer) in method: O0.H0.OO(O0.C0, java.lang.String, org.json.JSONObject):O0.IIO0, file: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                                        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r21v0 java.lang.String
                                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                        */
                                    /*
                                        Method dump skipped, instruction units count: 1510
                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: O0.H0.OO(O0.C0, java.lang.String, org.json.JSONObject):O0.IIO0");
                                }

                                public final void OO0O(boolean z) {
                                    C0016i c0016i = C0016i.Il;
                                    C0016i.llIIl(new Il(4, this), this.Il, z);
                                }

                                @Override // java.lang.AutoCloseable
                                public final synchronized void close() {
                                    if (this.O00) {
                                        return;
                                    }
                                    try {
                                        O0O0(false);
                                        this.O00 = true;
                                        this.IlIl.close();
                                    } catch (Throwable th) {
                                        this.O00 = true;
                                        this.IlIl.close();
                                        throw th;
                                    }
                                }

                                public final String lI() {
                                    String[] strArr = Build.SUPPORTED_ABIS;
                                    AbstractC0000a.O0O(strArr, "SUPPORTED_ABIS");
                                    for (String str : strArr) {
                                        if (AbstractC0000a.lI(str, "x86_64")) {
                                            return "KVER=$(uname -r 2>/dev/null || true); KARCH=$(uname -m 2>/dev/null || true); ABI=$(getprop ro.product.cpu.abi 2>/dev/null || true); if [ \"$KARCH\" = \"x86_64\" ] && [ \"$KVER\" = \"4.4.146\" ] && { [ -e /system/bin/ldinit ] || [ -e /system/bin/ldmountsf ]; } && grep -Fq 'ro.build.id=PQ3B.190801.11251459' /system/build.prop 2>/dev/null && grep -Fq 'ro.build.date.utc=1795589936' /system/build.prop 2>/dev/null; then " + Il(ll("goat_io_ld9_x86_64.ko")) + "export DLS_MEM_BACKEND=kernel; elif { [ \"$ABI\" = \"x86_64\" ] || [ \"$KARCH\" = \"x86_64\" ]; } && [ \"$KVER\" = \"5.4.32-perf-gda349bfae95e\" ] && { [ -e /dev/mumuvmmguest ] || [ -e /system/lib64/mumuvmmguest.ko ] || [ -e /system/lib64/mumuvmmsf.ko ]; } && grep -Fq 'ro.build.id=V417IR' /system/build.prop 2>/dev/null && grep -Fq 'ro.build.version.incremental=435' /system/build.prop 2>/dev/null && grep -Fq 'ro.build.date.utc=1781098584' /system/build.prop 2>/dev/null; then " + Il(ll("goat_io_mumu5_x86_64.ko")) + "export DLS_MEM_BACKEND=kernel; fi; ";
                                        }
                                    }
                                    return "";
                                }

                                /* JADX WARN: Code duplicated, block: B:100:0x021a A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:101:0x021c A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:103:0x022a  */
                                /* JADX WARN: Code duplicated, block: B:104:0x022d A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:106:0x023c A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:107:0x0245 A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:116:0x029d A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:118:0x02ab A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:120:0x02b3 A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:121:0x02bc  */
                                /* JADX WARN: Code duplicated, block: B:124:0x0308 A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:126:0x0310 A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:129:0x0319  */
                                /* JADX WARN: Code duplicated, block: B:131:0x031c  */
                                /* JADX WARN: Code duplicated, block: B:134:0x0328 A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:137:0x0331  */
                                /* JADX WARN: Code duplicated, block: B:139:0x0334 A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:142:0x038f  */
                                /* JADX WARN: Code duplicated, block: B:144:0x0394 A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:154:0x03d5  */
                                /* JADX WARN: Code duplicated, block: B:161:0x03fb  */
                                /* JADX WARN: Code duplicated, block: B:165:0x0404 A[Catch: all -> 0x0447, TRY_LEAVE, TryCatch #11 {, blocks: (B:163:0x03fe, B:165:0x0404), top: B:362:0x03fe }] */
                                /* JADX WARN: Code duplicated, block: B:169:0x044a  */
                                /* JADX WARN: Code duplicated, block: B:172:0x044e A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:173:0x0450  */
                                /* JADX WARN: Code duplicated, block: B:270:0x0641 A[Catch: all -> 0x0710, TryCatch #15 {all -> 0x0710, blocks: (B:268:0x062a, B:270:0x0641, B:272:0x0647, B:274:0x0685), top: B:368:0x062a }] */
                                /* JADX WARN: Code duplicated, block: B:288:0x071d  */
                                /* JADX WARN: Code duplicated, block: B:290:0x0723  */
                                /* JADX WARN: Code duplicated, block: B:293:0x0731 A[ADDED_TO_REGION] */
                                /* JADX WARN: Code duplicated, block: B:297:0x0749  */
                                /* JADX WARN: Code duplicated, block: B:301:0x0752 A[Catch: all -> 0x0796, TRY_LEAVE, TryCatch #18 {, blocks: (B:299:0x074c, B:301:0x0752), top: B:372:0x074c }] */
                                /* JADX WARN: Code duplicated, block: B:305:0x0799  */
                                /* JADX WARN: Code duplicated, block: B:308:0x079e A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:309:0x07a0  */
                                /* JADX WARN: Code duplicated, block: B:315:0x07bd A[LOOP:0: B:5:0x0010->B:315:0x07bd, LOOP_END] */
                                /* JADX WARN: Code duplicated, block: B:319:0x07c5  */
                                /* JADX WARN: Code duplicated, block: B:322:0x07d2 A[ADDED_TO_REGION] */
                                /* JADX WARN: Code duplicated, block: B:326:0x07ea  */
                                /* JADX WARN: Code duplicated, block: B:330:0x07f3 A[Catch: all -> 0x0837, TRY_LEAVE, TryCatch #4 {, blocks: (B:328:0x07ed, B:330:0x07f3), top: B:354:0x07ed }] */
                                /* JADX WARN: Code duplicated, block: B:334:0x083a  */
                                /* JADX WARN: Code duplicated, block: B:337:0x0840 A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:338:0x0842  */
                                /* JADX WARN: Code duplicated, block: B:342:0x085b  */
                                /* JADX WARN: Code duplicated, block: B:34:0x00af A[Catch: all -> 0x007e, Exception -> 0x0084, TryCatch #23 {Exception -> 0x0084, all -> 0x007e, blocks: (B:25:0x007a, B:32:0x008a, B:34:0x00af, B:35:0x00b1, B:37:0x00e1, B:39:0x00eb, B:42:0x00f7, B:44:0x0103, B:46:0x010d, B:49:0x0114, B:50:0x0118, B:52:0x011e, B:54:0x0137, B:56:0x013f, B:61:0x014c, B:63:0x0156, B:65:0x0160, B:71:0x0172, B:73:0x017b), top: B:390:0x007a }] */
                                /* JADX WARN: Code duplicated, block: B:354:0x07ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:362:0x03fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:372:0x074c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:388:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:397:0x07c1 A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:410:? A[SYNTHETIC] */
                                /* JADX WARN: Code duplicated, block: B:59:0x0149  */
                                /* JADX WARN: Code duplicated, block: B:75:0x0182  */
                                /* JADX WARN: Code duplicated, block: B:77:0x0185  */
                                /* JADX WARN: Code duplicated, block: B:79:0x0189  */
                                /* JADX WARN: Code duplicated, block: B:95:0x0202 A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:97:0x020e A[Catch: all -> 0x01fa, Exception -> 0x01fe, TryCatch #24 {Exception -> 0x01fe, all -> 0x01fa, blocks: (B:86:0x01e0, B:88:0x01eb, B:108:0x025b, B:112:0x026b, B:114:0x0277, B:116:0x029d, B:122:0x02be, B:124:0x0308, B:126:0x0310, B:128:0x0314, B:132:0x031e, B:134:0x0328, B:136:0x032c, B:139:0x0334, B:140:0x0336, B:145:0x03a6, B:147:0x03b9, B:144:0x0394, B:118:0x02ab, B:120:0x02b3, B:95:0x0202, B:97:0x020e, B:101:0x021c, B:104:0x022d, B:106:0x023c, B:107:0x0245), top: B:388:0x01e0 }] */
                                /* JADX WARN: Code duplicated, block: B:98:0x0215 A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:99:0x0217  */
                                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                                /* JADX WARN: Instruction removed from duplicated block: B:107:0x0245, please report this as an issue */
                                /* JADX WARN: Instruction removed from duplicated block: B:144:0x0394, please report this as an issue */
                                public final void lII(C0 c0) throws Throwable {
                                    C0036s0 c0036s0;
                                    IIO0 iio0O0;
                                    ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
                                    Throwable th;
                                    C0 c0IlO0;
                                    Exception exc;
                                    Throwable th2;
                                    boolean z;
                                    IIO0 iio0O1;
                                    C0 c1;
                                    int i;
                                    IIO0 iio0O2;
                                    boolean z2;
                                    Object obj;
                                    boolean z3;
                                    boolean z4;
                                    String strLI;
                                    JSONObject jSONObjectO0;
                                    JSONObject jSONObject;
                                    JSONObject jSONObject2;
                                    String absolutePath;
                                    D0 d0;
                                    List listOO0O0O;
                                    JSONObject jSONObjectIl;
                                    String str;
                                    List list;
                                    D0 d1;
                                    File file;
                                    JSONObject jSONObject3;
                                    IIO0 iio0OO;
                                    String strOptString;
                                    JSONObject jSONObjectOptJSONObject;
                                    List listII;
                                    String strLI0OlIl;
                                    try {
                                        Process.setThreadPriority(10);
                                        while (true) {
                                            synchronized (this) {
                                                iio0O0 = null;
                                                scheduledFutureScheduleWithFixedDelay = this.O00 ? null : this.IIll.scheduleWithFixedDelay(new IlO0IlI(c0036s0, this, 7), 1L, 30L, TimeUnit.SECONDS);
                                            }
                                            C0036s0 c0036s1 = new C0036s0();
                                            c0036s1.lI = "Đã dừng";
                                            int i2 = -1;
                                            boolean z5 = false;
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(((C0) c0036s0.lI).lI.getInputStream(), llO0.Il));
                                                while (true) {
                                                    try {
                                                        try {
                                                            try {
                                                                String line = bufferedReader.readLine();
                                                                if (line == null) {
                                                                    AbstractC0000a.IIll(bufferedReader, null);
                                                                    int iWaitFor = ((C0) c0036s0.lI).lI.waitFor();
                                                                    Integer num = ((C0) c0036s0.lI).llII;
                                                                    int iIntValue = num != null ? num.intValue() : iWaitFor;
                                                                    if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                        try {
                                                                            scheduledFutureScheduleWithFixedDelay.cancel(z5);
                                                                            OO0OO0 oo0oo0Il = ((C0) c0036s0.lI).Il();
                                                                            JSONObject jSONObjectPut = new JSONObject().put("exit_code", iIntValue).put("proc_exit_code", iWaitFor);
                                                                            obj = ((C0) c0036s0.lI).llII;
                                                                            if (obj == null) {
                                                                                obj = JSONObject.NULL;
                                                                            }
                                                                            JSONObject jSONObjectPut2 = jSONObjectPut.put("reported_exit_code", obj).put("native_pid", ((C0) c0036s0.lI).ll()).put("staged_core_path", ((C0) c0036s0.lI).IlII);
                                                                            AbstractC0000a.O0O(jSONObjectPut2, "put(...)");
                                                                            oo0oo0Il.II("process_wait_returned", jSONObjectPut2, true);
                                                                            if (!((C0) c0036s0.lI).lIl() || ((C0) c0036s0.lI).IlI() || ((C0) c0036s0.lI).O0() || iIntValue == 0 || ((C0) c0036s0.lI).O0O0O.length() != 0) {
                                                                                z3 = z5;
                                                                            } else {
                                                                                O00 o00 = ((C0) c0036s0.lI).OO0;
                                                                                if (!(o00 instanceof Collection) || !o00.isEmpty()) {
                                                                                    Iterator it = o00.iterator();
                                                                                    while (true) {
                                                                                        if (it.hasNext()) {
                                                                                            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                                                                                            AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                                                                                            if (X0.IlIlII(lowerCase, "superuser denied", false) || X0.IlIlII(lowerCase, "su: permission denied", false) || X0.IlIlII(lowerCase, "su: request rejected", false)) {
                                                                                                z3 = true;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                z3 = z5;
                                                                            }
                                                                            if (!z3 || ((C0) c0036s0.lI).lIl() || ((C0) c0036s0.lI).IlI() || ((C0) c0036s0.lI).ll() > 0 || !(iIntValue == 126 || iIntValue == 127)) {
                                                                                c0IlO0 = null;
                                                                            } else {
                                                                                Object obj2 = c0036s0.lI;
                                                                                if (((C0) obj2).lIl != null) {
                                                                                    c0IlO0 = IlO0((C0) obj2);
                                                                                } else {
                                                                                    c0IlO0 = null;
                                                                                }
                                                                            }
                                                                            if (c0IlO0 == null) {
                                                                                if (z3) {
                                                                                    i2 = -100;
                                                                                    try {
                                                                                        c0036s1.lI = "Bị từ chối quyền Root (Superuser denied)";
                                                                                        IIO0 iio0LI = lI0O.lI(this.Il);
                                                                                        String strOOlIO0 = O0Il.OOlIO0(lIll((C0) c0036s0.lI, iio0LI.O0O, 14), "\n", null, null, null, 62);
                                                                                        C0016i c0016i = C0016i.Il;
                                                                                        Context context = this.Il;
                                                                                        String str2 = (String) c0036s1.lI;
                                                                                        iio0LI.Ill.Il.getClass();
                                                                                        C0016i.lIlIl(context, "root_uinput", "root_denied_exec", str2, "career", iio0LI.ll, strOOlIO0, null, null, null, 3712);
                                                                                        iIntValue = -100;
                                                                                    } catch (Exception e) {
                                                                                        exc = e;
                                                                                        ((C0) c0036s0.lI).Il().lI("process_output_reader_failed", exc);
                                                                                        if (((C0) c0036s0.lI).IlI()) {
                                                                                            c1 = c0IlO0;
                                                                                            i = i2;
                                                                                        } else {
                                                                                            c1 = c0IlO0;
                                                                                            i = i2;
                                                                                        }
                                                                                        if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                                            scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                                        }
                                                                                        if (((C0) c0036s0.lI).lIl()) {
                                                                                            II(((C0) c0036s0.lI).ll());
                                                                                        }
                                                                                        ((C0) c0036s0.lI).II.close();
                                                                                        if (c1 == null) {
                                                                                            synchronized (this.OO) {
                                                                                                if (this.lIl == c0036s0.lI) {
                                                                                                    this.lIl = null;
                                                                                                    this.llI = (String) c0036s1.lI;
                                                                                                    this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                                    this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                                    this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                                    this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                                    iio0O2 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                                    z2 = true;
                                                                                                } else {
                                                                                                    iio0O2 = null;
                                                                                                    z2 = false;
                                                                                                }
                                                                                                if (z2) {
                                                                                                    if (iio0O2 != null) {
                                                                                                        this.f9O0.lI(iio0O2);
                                                                                                    }
                                                                                                    OO0O(true);
                                                                                                    ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i));
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        c0IlO0 = c1;
                                                                                    } catch (Throwable th3) {
                                                                                        th2 = th3;
                                                                                        th = th2;
                                                                                        if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                                            scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                                        }
                                                                                        if (((C0) c0036s0.lI).lIl()) {
                                                                                            II(((C0) c0036s0.lI).ll());
                                                                                        }
                                                                                        try {
                                                                                            ((C0) c0036s0.lI).II.close();
                                                                                        } catch (Exception unused) {
                                                                                        }
                                                                                        if (c0IlO0 != null) {
                                                                                            throw th;
                                                                                        }
                                                                                        synchronized (this.OO) {
                                                                                            if (this.lIl == c0036s0.lI) {
                                                                                                this.lIl = null;
                                                                                                this.llI = (String) c0036s1.lI;
                                                                                                this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                                this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                                this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                                this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                                iio0O1 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                                z = true;
                                                                                            } else {
                                                                                                z = false;
                                                                                                iio0O1 = null;
                                                                                            }
                                                                                            if (!z) {
                                                                                                throw th;
                                                                                            }
                                                                                            if (iio0O1 != null) {
                                                                                                this.f9O0.lI(iio0O1);
                                                                                            }
                                                                                            OO0O(true);
                                                                                            ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i2));
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    try {
                                                                                        if (!((C0) c0036s0.lI).IlI() && ((C0) c0036s0.lI).O0O0O.length() == 0) {
                                                                                            strLI = "Đã dừng";
                                                                                        } else if (((C0) c0036s0.lI).O0O0O.length() > 0) {
                                                                                            strLI = ((C0) c0036s0.lI).O0O0O;
                                                                                        } else if (iIntValue == 0) {
                                                                                            strLI = "Hoàn tất";
                                                                                        } else if (iIntValue == 3) {
                                                                                            strLI = ((C0) c0036s0.lI).lI();
                                                                                            if (f1.lIlIO0(strLI)) {
                                                                                                strLI = "Phiên bản quyền không hợp lệ / đã hết hạn";
                                                                                            }
                                                                                        } else if (!f1.lIlIO0(((C0) c0036s0.lI).lI())) {
                                                                                            strLI = ((C0) c0036s0.lI).lI();
                                                                                        } else {
                                                                                            strLI = "Đã dừng bất thường (code=" + iIntValue + ")";
                                                                                        }
                                                                                        c0036s1.lI = strLI;
                                                                                        if (!((C0) c0036s0.lI).IlI() && iIntValue != 0 && iIntValue != 3 && ((C0) c0036s0.lI).llIIl.length() == 0) {
                                                                                            IIO0 iio0LI2 = lI0O.lI(this.Il);
                                                                                            String strOOlIO1 = O0Il.OOlIO0(lIll((C0) c0036s0.lI, iio0LI2.O0O, 14), "\n", null, null, null, 62);
                                                                                            jSONObjectO0 = ((C0) c0036s0.lI).lII;
                                                                                            try {
                                                                                                if (jSONObjectO0 != null) {
                                                                                                    Set set = AbstractC0017i0.Il;
                                                                                                    AbstractC0017i0.II(jSONObjectO0, ((C0) c0036s0.lI).O0O);
                                                                                                } else {
                                                                                                    jSONObject = ((C0) c0036s0.lI).O0O;
                                                                                                    if (jSONObject != null) {
                                                                                                        Set set2 = AbstractC0017i0.Il;
                                                                                                        jSONObjectO0 = AbstractC0017i0.O0(this.Il, -1, jSONObject);
                                                                                                    } else {
                                                                                                        jSONObject2 = null;
                                                                                                    }
                                                                                                    Set set3 = AbstractC0017i0.Il;
                                                                                                    Context context2 = this.Il;
                                                                                                    int iLl = ((C0) c0036s0.lI).ll();
                                                                                                    long jOO = ((C0) c0036s0.lI).OO();
                                                                                                    Object obj3 = c0036s0.lI;
                                                                                                    long j = ((C0) obj3).Ill;
                                                                                                    List listOO0O0O2 = O0Il.OO0O0O(((C0) obj3).OO0);
                                                                                                    boolean zLIl = ((C0) c0036s0.lI).lIl();
                                                                                                    List listOO0O0O3 = O0Il.OO0O0O(((C0) c0036s0.lI).II());
                                                                                                    ((C0) c0036s0.lI).getClass();
                                                                                                    absolutePath = ((C0) c0036s0.lI).IlII;
                                                                                                    if (absolutePath.length() == 0) {
                                                                                                        d1 = ((C0) c0036s0.lI).lIl;
                                                                                                        if (d1 != null || (file = d1.Il) == null) {
                                                                                                            absolutePath = null;
                                                                                                        } else {
                                                                                                            absolutePath = file.getAbsolutePath();
                                                                                                        }
                                                                                                        if (absolutePath == null) {
                                                                                                            absolutePath = "";
                                                                                                        }
                                                                                                    }
                                                                                                    String str3 = absolutePath;
                                                                                                    d0 = ((C0) c0036s0.lI).lIl;
                                                                                                    if (d0 != null || (list = d0.IlI) == null) {
                                                                                                        listOO0O0O = null;
                                                                                                    } else {
                                                                                                        listOO0O0O = O0Il.OO0O0O(list);
                                                                                                    }
                                                                                                    if (listOO0O0O == null) {
                                                                                                        listOO0O0O = lIllIl.Il;
                                                                                                    }
                                                                                                    jSONObjectIl = AbstractC0017i0.Il(context2, iIntValue, iLl, jOO, j, jSONObject2, listOO0O0O2, zLIl, listOO0O0O3, str3, listOO0O0O);
                                                                                                    jSONObjectIl.put("run_id", ((C0) c0036s0.lI).Il().Il);
                                                                                                    jSONObjectIl.getJSONObject("evidence").put("journal_write_error", ((C0) c0036s0.lI).Il().OO);
                                                                                                    ((C0) c0036s0.lI).Il().II("abnormal_exit_diagnosis", jSONObjectIl, true);
                                                                                                    String strOptString2 = jSONObjectIl.optString("summary", (String) c0036s1.lI);
                                                                                                    AbstractC0000a.O0O(strOptString2, "optString(...)");
                                                                                                    c0036s1.lI = strOptString2;
                                                                                                    if (AbstractC0000a.lI(jSONObjectIl.optString("cause_code"), "native_exec_inaccessible")) {
                                                                                                        str = "native_exec_inaccessible";
                                                                                                    } else {
                                                                                                        str = "native_exit_" + iIntValue;
                                                                                                    }
                                                                                                    String str4 = str;
                                                                                                    C0016i c0016i2 = C0016i.Il;
                                                                                                    Context context3 = this.Il;
                                                                                                    String str5 = (String) c0036s1.lI;
                                                                                                    iio0LI2.Ill.Il.getClass();
                                                                                                    C0016i.lIlIl(context3, "bot_stop", str4, str5, "career", iio0LI2.ll, strOOlIO1, jSONObjectIl, null, null, 3200);
                                                                                                }
                                                                                                iio0LI2.Ill.Il.getClass();
                                                                                                C0016i.lIlIl(context3, "bot_stop", str4, str5, "career", iio0LI2.ll, strOOlIO1, jSONObjectIl, null, null, 3200);
                                                                                            } catch (Exception e2) {
                                                                                                e = e2;
                                                                                                exc = e;
                                                                                                i2 = iIntValue;
                                                                                                ((C0) c0036s0.lI).Il().lI("process_output_reader_failed", exc);
                                                                                                if (((C0) c0036s0.lI).IlI()) {
                                                                                                    c1 = c0IlO0;
                                                                                                    i = i2;
                                                                                                } else {
                                                                                                    c1 = c0IlO0;
                                                                                                    i = i2;
                                                                                                }
                                                                                                if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                                                    scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                                                }
                                                                                                if (((C0) c0036s0.lI).lIl()) {
                                                                                                    II(((C0) c0036s0.lI).ll());
                                                                                                }
                                                                                                ((C0) c0036s0.lI).II.close();
                                                                                                if (c1 == null) {
                                                                                                    synchronized (this.OO) {
                                                                                                        if (this.lIl == c0036s0.lI) {
                                                                                                            this.lIl = null;
                                                                                                            this.llI = (String) c0036s1.lI;
                                                                                                            this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                                            this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                                            this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                                            this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                                            iio0O2 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                                            z2 = true;
                                                                                                        } else {
                                                                                                            iio0O2 = null;
                                                                                                            z2 = false;
                                                                                                        }
                                                                                                        if (z2) {
                                                                                                            if (iio0O2 != null) {
                                                                                                                this.f9O0.lI(iio0O2);
                                                                                                            }
                                                                                                            OO0O(true);
                                                                                                            ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i));
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                c0IlO0 = c1;
                                                                                            } catch (Throwable th4) {
                                                                                                th = th4;
                                                                                                th = th;
                                                                                                i2 = iIntValue;
                                                                                                if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                                                    scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                                                }
                                                                                                if (((C0) c0036s0.lI).lIl()) {
                                                                                                    II(((C0) c0036s0.lI).ll());
                                                                                                }
                                                                                                ((C0) c0036s0.lI).II.close();
                                                                                                if (c0IlO0 != null) {
                                                                                                    throw th;
                                                                                                }
                                                                                                synchronized (this.OO) {
                                                                                                    if (this.lIl == c0036s0.lI) {
                                                                                                        this.lIl = null;
                                                                                                        this.llI = (String) c0036s1.lI;
                                                                                                        this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                                        this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                                        this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                                        this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                                        iio0O1 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                                        z = true;
                                                                                                    } else {
                                                                                                        z = false;
                                                                                                        iio0O1 = null;
                                                                                                    }
                                                                                                    if (!z) {
                                                                                                        throw th;
                                                                                                    }
                                                                                                    if (iio0O1 != null) {
                                                                                                        this.f9O0.lI(iio0O1);
                                                                                                    }
                                                                                                    OO0O(true);
                                                                                                    ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i2));
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                            jSONObject2 = jSONObjectO0;
                                                                                            Set set4 = AbstractC0017i0.Il;
                                                                                            Context context4 = this.Il;
                                                                                            int iLl2 = ((C0) c0036s0.lI).ll();
                                                                                            long jOO2 = ((C0) c0036s0.lI).OO();
                                                                                            Object obj4 = c0036s0.lI;
                                                                                            long j2 = ((C0) obj4).Ill;
                                                                                            List listOO0O0O4 = O0Il.OO0O0O(((C0) obj4).OO0);
                                                                                            boolean zLIl2 = ((C0) c0036s0.lI).lIl();
                                                                                            List listOO0O0O5 = O0Il.OO0O0O(((C0) c0036s0.lI).II());
                                                                                            ((C0) c0036s0.lI).getClass();
                                                                                            absolutePath = ((C0) c0036s0.lI).IlII;
                                                                                            if (absolutePath.length() == 0) {
                                                                                                d1 = ((C0) c0036s0.lI).lIl;
                                                                                                if (d1 != null) {
                                                                                                    absolutePath = null;
                                                                                                } else {
                                                                                                    absolutePath = null;
                                                                                                }
                                                                                                if (absolutePath == null) {
                                                                                                    absolutePath = "";
                                                                                                }
                                                                                            }
                                                                                            String str6 = absolutePath;
                                                                                            d0 = ((C0) c0036s0.lI).lIl;
                                                                                            if (d0 != null) {
                                                                                                listOO0O0O = null;
                                                                                            } else {
                                                                                                listOO0O0O = null;
                                                                                            }
                                                                                            if (listOO0O0O == null) {
                                                                                                listOO0O0O = lIllIl.Il;
                                                                                            }
                                                                                            jSONObjectIl = AbstractC0017i0.Il(context4, iIntValue, iLl2, jOO2, j2, jSONObject2, listOO0O0O4, zLIl2, listOO0O0O5, str6, listOO0O0O);
                                                                                            jSONObjectIl.put("run_id", ((C0) c0036s0.lI).Il().Il);
                                                                                            jSONObjectIl.getJSONObject("evidence").put("journal_write_error", ((C0) c0036s0.lI).Il().OO);
                                                                                            ((C0) c0036s0.lI).Il().II("abnormal_exit_diagnosis", jSONObjectIl, true);
                                                                                            String strOptString3 = jSONObjectIl.optString("summary", (String) c0036s1.lI);
                                                                                            AbstractC0000a.O0O(strOptString3, "optString(...)");
                                                                                            c0036s1.lI = strOptString3;
                                                                                            if (AbstractC0000a.lI(jSONObjectIl.optString("cause_code"), "native_exec_inaccessible")) {
                                                                                                str = "native_exec_inaccessible";
                                                                                            } else {
                                                                                                str = "native_exit_" + iIntValue;
                                                                                            }
                                                                                            String str7 = str;
                                                                                            C0016i c0016i3 = C0016i.Il;
                                                                                            Context context5 = this.Il;
                                                                                            String str8 = (String) c0036s1.lI;
                                                                                        }
                                                                                    } catch (Exception e3) {
                                                                                        e = e3;
                                                                                    } catch (Throwable th5) {
                                                                                        th = th5;
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                                scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                            }
                                                                            if (((C0) c0036s0.lI).lIl() && c0IlO0 == null) {
                                                                                II(((C0) c0036s0.lI).ll());
                                                                            }
                                                                            try {
                                                                                ((C0) c0036s0.lI).II.close();
                                                                            } catch (Exception unused2) {
                                                                            }
                                                                            if (c0IlO0 == null) {
                                                                                synchronized (this.OO) {
                                                                                    if (this.lIl == c0036s0.lI) {
                                                                                        this.lIl = null;
                                                                                        this.llI = (String) c0036s1.lI;
                                                                                        this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                        this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                        this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                        this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                        iio0O0 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                        z4 = true;
                                                                                    } else {
                                                                                        z4 = false;
                                                                                    }
                                                                                }
                                                                                if (z4) {
                                                                                    if (iio0O0 != null) {
                                                                                        this.f9O0.lI(iio0O0);
                                                                                    }
                                                                                    OO0O(true);
                                                                                    ((C0) c0036s0.lI).ll.lI(Integer.valueOf(iIntValue));
                                                                                }
                                                                            }
                                                                        } catch (Exception e4) {
                                                                            exc = e4;
                                                                            c0IlO0 = null;
                                                                            i2 = iIntValue;
                                                                            ((C0) c0036s0.lI).Il().lI("process_output_reader_failed", exc);
                                                                            if (((C0) c0036s0.lI).IlI()) {
                                                                                c1 = c0IlO0;
                                                                                i = i2;
                                                                            } else {
                                                                                c1 = c0IlO0;
                                                                                i = i2;
                                                                            }
                                                                            if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                                scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                            }
                                                                            if (((C0) c0036s0.lI).lIl()) {
                                                                                II(((C0) c0036s0.lI).ll());
                                                                            }
                                                                            ((C0) c0036s0.lI).II.close();
                                                                            if (c1 == null) {
                                                                                synchronized (this.OO) {
                                                                                    if (this.lIl == c0036s0.lI) {
                                                                                        this.lIl = null;
                                                                                        this.llI = (String) c0036s1.lI;
                                                                                        this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                        this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                        this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                        this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                        iio0O2 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                        z2 = true;
                                                                                    } else {
                                                                                        iio0O2 = null;
                                                                                        z2 = false;
                                                                                    }
                                                                                    if (z2) {
                                                                                        if (iio0O2 != null) {
                                                                                            this.f9O0.lI(iio0O2);
                                                                                        }
                                                                                        OO0O(true);
                                                                                        ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i));
                                                                                    }
                                                                                }
                                                                            }
                                                                            c0IlO0 = c1;
                                                                            if (c0IlO0 == null) {
                                                                                return;
                                                                            } else {
                                                                                c0036s0.lI = c0IlO0;
                                                                            }
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                            c0IlO0 = null;
                                                                            i2 = iIntValue;
                                                                            if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                                scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                            }
                                                                            if (((C0) c0036s0.lI).lIl()) {
                                                                                II(((C0) c0036s0.lI).ll());
                                                                            }
                                                                            ((C0) c0036s0.lI).II.close();
                                                                            if (c0IlO0 != null) {
                                                                                throw th;
                                                                            }
                                                                            synchronized (this.OO) {
                                                                                if (this.lIl == c0036s0.lI) {
                                                                                    this.lIl = null;
                                                                                    this.llI = (String) c0036s1.lI;
                                                                                    this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                    this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                    this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                    this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                    iio0O1 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                    z = true;
                                                                                } else {
                                                                                    z = false;
                                                                                    iio0O1 = null;
                                                                                }
                                                                                if (!z) {
                                                                                    throw th;
                                                                                }
                                                                                if (iio0O1 != null) {
                                                                                    this.f9O0.lI(iio0O1);
                                                                                }
                                                                                OO0O(true);
                                                                                ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i2));
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        OO0OO0 oo0oo0Il2 = ((C0) c0036s0.lI).Il();
                                                                        JSONObject jSONObjectPut3 = new JSONObject().put("exit_code", iIntValue).put("proc_exit_code", iWaitFor);
                                                                        obj = ((C0) c0036s0.lI).llII;
                                                                        if (obj == null) {
                                                                            obj = JSONObject.NULL;
                                                                        }
                                                                        JSONObject jSONObjectPut4 = jSONObjectPut3.put("reported_exit_code", obj).put("native_pid", ((C0) c0036s0.lI).ll()).put("staged_core_path", ((C0) c0036s0.lI).IlII);
                                                                        AbstractC0000a.O0O(jSONObjectPut4, "put(...)");
                                                                        oo0oo0Il2.II("process_wait_returned", jSONObjectPut4, true);
                                                                        if (((C0) c0036s0.lI).lIl()) {
                                                                            z3 = z5;
                                                                        } else {
                                                                            z3 = z5;
                                                                        }
                                                                        if (z3) {
                                                                            c0IlO0 = null;
                                                                        } else {
                                                                            c0IlO0 = null;
                                                                        }
                                                                        if (c0IlO0 == null) {
                                                                            if (z3) {
                                                                                i2 = -100;
                                                                                c0036s1.lI = "Bị từ chối quyền Root (Superuser denied)";
                                                                                IIO0 iio0LI3 = lI0O.lI(this.Il);
                                                                                String strOOlIO2 = O0Il.OOlIO0(lIll((C0) c0036s0.lI, iio0LI3.O0O, 14), "\n", null, null, null, 62);
                                                                                C0016i c0016i4 = C0016i.Il;
                                                                                Context context6 = this.Il;
                                                                                String str9 = (String) c0036s1.lI;
                                                                                iio0LI3.Ill.Il.getClass();
                                                                                C0016i.lIlIl(context6, "root_uinput", "root_denied_exec", str9, "career", iio0LI3.ll, strOOlIO2, null, null, null, 3712);
                                                                                iIntValue = -100;
                                                                            } else {
                                                                                if (!((C0) c0036s0.lI).IlI()) {
                                                                                    if (((C0) c0036s0.lI).O0O0O.length() > 0) {
                                                                                        strLI = ((C0) c0036s0.lI).O0O0O;
                                                                                    } else if (iIntValue == 0) {
                                                                                        strLI = "Hoàn tất";
                                                                                    } else if (iIntValue == 3) {
                                                                                        strLI = ((C0) c0036s0.lI).lI();
                                                                                        if (f1.lIlIO0(strLI)) {
                                                                                            strLI = "Phiên bản quyền không hợp lệ / đã hết hạn";
                                                                                        }
                                                                                    } else if (!f1.lIlIO0(((C0) c0036s0.lI).lI())) {
                                                                                        strLI = ((C0) c0036s0.lI).lI();
                                                                                    } else {
                                                                                        strLI = "Đã dừng bất thường (code=" + iIntValue + ")";
                                                                                    }
                                                                                } else if (((C0) c0036s0.lI).O0O0O.length() > 0) {
                                                                                    strLI = ((C0) c0036s0.lI).O0O0O;
                                                                                } else if (iIntValue == 0) {
                                                                                    strLI = "Hoàn tất";
                                                                                } else if (iIntValue == 3) {
                                                                                    strLI = ((C0) c0036s0.lI).lI();
                                                                                    if (f1.lIlIO0(strLI)) {
                                                                                        strLI = "Phiên bản quyền không hợp lệ / đã hết hạn";
                                                                                    }
                                                                                } else if (!f1.lIlIO0(((C0) c0036s0.lI).lI())) {
                                                                                    strLI = ((C0) c0036s0.lI).lI();
                                                                                } else {
                                                                                    strLI = "Đã dừng bất thường (code=" + iIntValue + ")";
                                                                                }
                                                                                c0036s1.lI = strLI;
                                                                                if (!((C0) c0036s0.lI).IlI()) {
                                                                                    IIO0 iio0LI4 = lI0O.lI(this.Il);
                                                                                    String strOOlIO3 = O0Il.OOlIO0(lIll((C0) c0036s0.lI, iio0LI4.O0O, 14), "\n", null, null, null, 62);
                                                                                    jSONObjectO0 = ((C0) c0036s0.lI).lII;
                                                                                    if (jSONObjectO0 != null) {
                                                                                        Set set5 = AbstractC0017i0.Il;
                                                                                        AbstractC0017i0.II(jSONObjectO0, ((C0) c0036s0.lI).O0O);
                                                                                    } else {
                                                                                        jSONObject = ((C0) c0036s0.lI).O0O;
                                                                                        if (jSONObject != null) {
                                                                                            Set set6 = AbstractC0017i0.Il;
                                                                                            jSONObjectO0 = AbstractC0017i0.O0(this.Il, -1, jSONObject);
                                                                                        } else {
                                                                                            jSONObject2 = null;
                                                                                        }
                                                                                        Set set7 = AbstractC0017i0.Il;
                                                                                        Context context7 = this.Il;
                                                                                        int iLl3 = ((C0) c0036s0.lI).ll();
                                                                                        long jOO3 = ((C0) c0036s0.lI).OO();
                                                                                        Object obj5 = c0036s0.lI;
                                                                                        long j3 = ((C0) obj5).Ill;
                                                                                        List listOO0O0O6 = O0Il.OO0O0O(((C0) obj5).OO0);
                                                                                        boolean zLIl3 = ((C0) c0036s0.lI).lIl();
                                                                                        List listOO0O0O7 = O0Il.OO0O0O(((C0) c0036s0.lI).II());
                                                                                        ((C0) c0036s0.lI).getClass();
                                                                                        absolutePath = ((C0) c0036s0.lI).IlII;
                                                                                        if (absolutePath.length() == 0) {
                                                                                            d1 = ((C0) c0036s0.lI).lIl;
                                                                                            if (d1 != null) {
                                                                                                absolutePath = null;
                                                                                            } else {
                                                                                                absolutePath = null;
                                                                                            }
                                                                                            if (absolutePath == null) {
                                                                                                absolutePath = "";
                                                                                            }
                                                                                        }
                                                                                        String str10 = absolutePath;
                                                                                        d0 = ((C0) c0036s0.lI).lIl;
                                                                                        if (d0 != null) {
                                                                                            listOO0O0O = null;
                                                                                        } else {
                                                                                            listOO0O0O = null;
                                                                                        }
                                                                                        if (listOO0O0O == null) {
                                                                                            listOO0O0O = lIllIl.Il;
                                                                                        }
                                                                                        jSONObjectIl = AbstractC0017i0.Il(context7, iIntValue, iLl3, jOO3, j3, jSONObject2, listOO0O0O6, zLIl3, listOO0O0O7, str10, listOO0O0O);
                                                                                        jSONObjectIl.put("run_id", ((C0) c0036s0.lI).Il().Il);
                                                                                        jSONObjectIl.getJSONObject("evidence").put("journal_write_error", ((C0) c0036s0.lI).Il().OO);
                                                                                        ((C0) c0036s0.lI).Il().II("abnormal_exit_diagnosis", jSONObjectIl, true);
                                                                                        String strOptString4 = jSONObjectIl.optString("summary", (String) c0036s1.lI);
                                                                                        AbstractC0000a.O0O(strOptString4, "optString(...)");
                                                                                        c0036s1.lI = strOptString4;
                                                                                        if (AbstractC0000a.lI(jSONObjectIl.optString("cause_code"), "native_exec_inaccessible")) {
                                                                                            str = "native_exec_inaccessible";
                                                                                        } else {
                                                                                            str = "native_exit_" + iIntValue;
                                                                                        }
                                                                                        String str11 = str;
                                                                                        C0016i c0016i5 = C0016i.Il;
                                                                                        Context context8 = this.Il;
                                                                                        String str12 = (String) c0036s1.lI;
                                                                                        iio0LI4.Ill.Il.getClass();
                                                                                        C0016i.lIlIl(context8, "bot_stop", str11, str12, "career", iio0LI4.ll, strOOlIO3, jSONObjectIl, null, null, 3200);
                                                                                    }
                                                                                    jSONObject2 = jSONObjectO0;
                                                                                    Set set8 = AbstractC0017i0.Il;
                                                                                    Context context9 = this.Il;
                                                                                    int iLl4 = ((C0) c0036s0.lI).ll();
                                                                                    long jOO4 = ((C0) c0036s0.lI).OO();
                                                                                    Object obj6 = c0036s0.lI;
                                                                                    long j4 = ((C0) obj6).Ill;
                                                                                    List listOO0O0O8 = O0Il.OO0O0O(((C0) obj6).OO0);
                                                                                    boolean zLIl4 = ((C0) c0036s0.lI).lIl();
                                                                                    List listOO0O0O9 = O0Il.OO0O0O(((C0) c0036s0.lI).II());
                                                                                    ((C0) c0036s0.lI).getClass();
                                                                                    absolutePath = ((C0) c0036s0.lI).IlII;
                                                                                    if (absolutePath.length() == 0) {
                                                                                        d1 = ((C0) c0036s0.lI).lIl;
                                                                                        if (d1 != null) {
                                                                                            absolutePath = null;
                                                                                        } else {
                                                                                            absolutePath = null;
                                                                                        }
                                                                                        if (absolutePath == null) {
                                                                                            absolutePath = "";
                                                                                        }
                                                                                    }
                                                                                    String str13 = absolutePath;
                                                                                    d0 = ((C0) c0036s0.lI).lIl;
                                                                                    if (d0 != null) {
                                                                                        listOO0O0O = null;
                                                                                    } else {
                                                                                        listOO0O0O = null;
                                                                                    }
                                                                                    if (listOO0O0O == null) {
                                                                                        listOO0O0O = lIllIl.Il;
                                                                                    }
                                                                                    jSONObjectIl = AbstractC0017i0.Il(context9, iIntValue, iLl4, jOO4, j4, jSONObject2, listOO0O0O8, zLIl4, listOO0O0O9, str13, listOO0O0O);
                                                                                    jSONObjectIl.put("run_id", ((C0) c0036s0.lI).Il().Il);
                                                                                    jSONObjectIl.getJSONObject("evidence").put("journal_write_error", ((C0) c0036s0.lI).Il().OO);
                                                                                    ((C0) c0036s0.lI).Il().II("abnormal_exit_diagnosis", jSONObjectIl, true);
                                                                                    String strOptString5 = jSONObjectIl.optString("summary", (String) c0036s1.lI);
                                                                                    AbstractC0000a.O0O(strOptString5, "optString(...)");
                                                                                    c0036s1.lI = strOptString5;
                                                                                    if (AbstractC0000a.lI(jSONObjectIl.optString("cause_code"), "native_exec_inaccessible")) {
                                                                                        str = "native_exec_inaccessible";
                                                                                    } else {
                                                                                        str = "native_exit_" + iIntValue;
                                                                                    }
                                                                                    String str14 = str;
                                                                                    C0016i c0016i6 = C0016i.Il;
                                                                                    Context context10 = this.Il;
                                                                                    String str15 = (String) c0036s1.lI;
                                                                                    iio0LI4.Ill.Il.getClass();
                                                                                    C0016i.lIlIl(context10, "bot_stop", str14, str15, "career", iio0LI4.ll, strOOlIO3, jSONObjectIl, null, null, 3200);
                                                                                }
                                                                            }
                                                                        }
                                                                        if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                            scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                        }
                                                                        if (((C0) c0036s0.lI).lIl()) {
                                                                            II(((C0) c0036s0.lI).ll());
                                                                        }
                                                                        ((C0) c0036s0.lI).II.close();
                                                                        if (c0IlO0 == null) {
                                                                            synchronized (this.OO) {
                                                                                if (this.lIl == c0036s0.lI) {
                                                                                    this.lIl = null;
                                                                                    this.llI = (String) c0036s1.lI;
                                                                                    this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                    this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                    this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                    this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                    iio0O0 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                    z4 = true;
                                                                                } else {
                                                                                    z4 = false;
                                                                                }
                                                                                if (z4) {
                                                                                    if (iio0O0 != null) {
                                                                                        this.f9O0.lI(iio0O0);
                                                                                    }
                                                                                    OO0O(true);
                                                                                    ((C0) c0036s0.lI).ll.lI(Integer.valueOf(iIntValue));
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (c0IlO0 == null) {
                                                                        return;
                                                                    } else {
                                                                        c0036s0.lI = c0IlO0;
                                                                    }
                                                                } else {
                                                                    String string = X0.llO0IlI(line).toString();
                                                                    if (string.length() != 0) {
                                                                        if (f1.O0IlO0(string, "{", false)) {
                                                                            try {
                                                                                jSONObject3 = new JSONObject(string);
                                                                            } catch (Exception unused3) {
                                                                                jSONObject3 = null;
                                                                            }
                                                                        } else {
                                                                            jSONObject3 = null;
                                                                        }
                                                                        ((C0) c0036s0.lI).Il().Il(string, jSONObject3);
                                                                        if (jSONObject3 == null) {
                                                                            ((C0) c0036s0.lI).OO0.II(X0.lI0OlIl(string, 300));
                                                                            while (((C0) c0036s0.lI).OO0.size() > 24) {
                                                                                ((C0) c0036s0.lI).OO0.lIl();
                                                                            }
                                                                            if ((f1.O0IlO0(string, "panic:", false) || f1.O0IlO0(string, "fatal error:", false)) && ((C0) c0036s0.lI).II().isEmpty()) {
                                                                                listII = ((C0) c0036s0.lI).II();
                                                                                strLI0OlIl = X0.lI0OlIl(string, 500);
                                                                            } else if ((!((C0) c0036s0.lI).II().isEmpty()) && ((C0) c0036s0.lI).II().size() < 40) {
                                                                                listII = ((C0) c0036s0.lI).II();
                                                                                strLI0OlIl = X0.lI0OlIl(string, 500);
                                                                            }
                                                                            listII.add(strLI0OlIl);
                                                                        }
                                                                        if (jSONObject3 != null && (strOptString = jSONObject3.optString("type")) != null) {
                                                                            switch (strOptString.hashCode()) {
                                                                                case -1587302978:
                                                                                    if (strOptString.equals("core_exit") && jSONObject3.has("code")) {
                                                                                        ((C0) c0036s0.lI).lII(Integer.valueOf(jSONObject3.optInt("code")));
                                                                                    }
                                                                                    break;
                                                                                case -287905338:
                                                                                    if (strOptString.equals("core_staged")) {
                                                                                        String strOptString6 = jSONObject3.optString("path", "");
                                                                                        AbstractC0000a.O0O(strOptString6, "optString(...)");
                                                                                        String string2 = X0.llO0IlI(strOptString6).toString();
                                                                                        if (string2.length() > 0) {
                                                                                            ((C0) c0036s0.lI).O0O(string2);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 107989:
                                                                                    if (strOptString.equals("mem") && (jSONObjectOptJSONObject = jSONObject3.optJSONObject("mem")) != null) {
                                                                                        ((C0) c0036s0.lI).llI(jSONObjectOptJSONObject);
                                                                                    }
                                                                                    break;
                                                                                case 108386723:
                                                                                    if (strOptString.equals("ready")) {
                                                                                        int iOptInt = jSONObject3.optInt("pid", -1);
                                                                                        if (iOptInt > 0) {
                                                                                            ((C0) c0036s0.lI).lIlI = iOptInt;
                                                                                            ((C0) c0036s0.lI).getClass();
                                                                                            ((C0) c0036s0.lI).getClass();
                                                                                        }
                                                                                        boolean z6 = !((C0) c0036s0.lI).IIll;
                                                                                        ((C0) c0036s0.lI).IIl();
                                                                                        if (((C0) c0036s0.lI).IlI()) {
                                                                                            llII((C0) c0036s0.lI);
                                                                                        } else if (z6) {
                                                                                            O0((C0) c0036s0.lI);
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                        C0 c2 = this.lIl;
                                                                        Object obj7 = c0036s0.lI;
                                                                        if (c2 == obj7 && !((C0) obj7).IlI()) {
                                                                            synchronized (this.OO) {
                                                                                try {
                                                                                    C0 c3 = this.lIl;
                                                                                    Object obj8 = c0036s0.lI;
                                                                                    iio0OO = (c3 != obj8 || ((C0) obj8).IlI()) ? null : OO((C0) c0036s0.lI, string, jSONObject3);
                                                                                } catch (Throwable th7) {
                                                                                    throw th7;
                                                                                }
                                                                            }
                                                                            if (iio0OO != null) {
                                                                                this.f9O0.lI(iio0OO);
                                                                            }
                                                                        }
                                                                    }
                                                                    z5 = false;
                                                                }
                                                                if (c0IlO0 == null) {
                                                                    return;
                                                                } else {
                                                                    c0036s0.lI = c0IlO0;
                                                                }
                                                            } catch (Throwable th8) {
                                                                try {
                                                                    throw th8;
                                                                } catch (Throwable th9) {
                                                                    AbstractC0000a.IIll(bufferedReader, th8);
                                                                    throw th9;
                                                                }
                                                            }
                                                            ((C0) c0036s0.lI).II.close();
                                                        } catch (Exception unused4) {
                                                        }
                                                        ((C0) c0036s0.lI).Il().lI("process_output_reader_failed", exc);
                                                        if (((C0) c0036s0.lI).IlI() || this.lIl != c0036s0.lI) {
                                                            c1 = c0IlO0;
                                                            i = i2;
                                                        } else {
                                                            C0016i c0016i7 = C0016i.Il;
                                                            try {
                                                                i = i2;
                                                                try {
                                                                    c1 = c0IlO0;
                                                                    try {
                                                                        C0016i.lIlIl(this.Il, "bot_stop", "native_monitor_exception", "Không đọc/giám sát được lõi bot: " + exc.getClass().getSimpleName() + ": " + exc.getMessage(), null, 0, null, new JSONObject().put("run_id", ((C0) c0036s0.lI).Il().Il).put("certainty", "confirmed").put("cause_code", "native_monitor_exception").put("summary", "Lỗi trong bộ giám sát tiến trình").put("evidence", new JSONObject().put("stack_trace", X0.lI0OlIl(AbstractC0000a.IlO0Il(exc), 3000))), null, null, 3552);
                                                                        lI0O.Il(this.Il, "[ERR] " + exc.getMessage());
                                                                        c0036s1.lI = "Lỗi: " + exc.getMessage();
                                                                    } catch (Throwable th10) {
                                                                        th = th10;
                                                                        th = th;
                                                                        i2 = i;
                                                                        c0IlO0 = c1;
                                                                        if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                            scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                        }
                                                                        if (((C0) c0036s0.lI).lIl() && c0IlO0 == null) {
                                                                            II(((C0) c0036s0.lI).ll());
                                                                        }
                                                                        ((C0) c0036s0.lI).II.close();
                                                                        if (c0IlO0 != null) {
                                                                            throw th;
                                                                        }
                                                                        synchronized (this.OO) {
                                                                            if (this.lIl == c0036s0.lI) {
                                                                                this.lIl = null;
                                                                                this.llI = (String) c0036s1.lI;
                                                                                this.Ill = ((C0) c0036s0.lI).IlI();
                                                                                this.lII = ((C0) c0036s0.lI).llIIl;
                                                                                this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                                this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                                iio0O1 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                                z = true;
                                                                            } else {
                                                                                z = false;
                                                                                iio0O1 = null;
                                                                            }
                                                                        }
                                                                        if (!z) {
                                                                            throw th;
                                                                        }
                                                                        if (iio0O1 != null) {
                                                                            this.f9O0.lI(iio0O1);
                                                                        }
                                                                        OO0O(true);
                                                                        ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i2));
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    i2 = i;
                                                                    if (scheduledFutureScheduleWithFixedDelay != null) {
                                                                        scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                                    }
                                                                    if (((C0) c0036s0.lI).lIl()) {
                                                                        II(((C0) c0036s0.lI).ll());
                                                                    }
                                                                    ((C0) c0036s0.lI).II.close();
                                                                    if (c0IlO0 != null) {
                                                                        throw th;
                                                                    }
                                                                    synchronized (this.OO) {
                                                                        if (this.lIl == c0036s0.lI) {
                                                                            this.lIl = null;
                                                                            this.llI = (String) c0036s1.lI;
                                                                            this.Ill = ((C0) c0036s0.lI).IlI();
                                                                            this.lII = ((C0) c0036s0.lI).llIIl;
                                                                            this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                            this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                            iio0O1 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                            z = true;
                                                                        } else {
                                                                            z = false;
                                                                            iio0O1 = null;
                                                                        }
                                                                        if (!z) {
                                                                            throw th;
                                                                        }
                                                                        if (iio0O1 != null) {
                                                                            this.f9O0.lI(iio0O1);
                                                                        }
                                                                        OO0O(true);
                                                                        ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i2));
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                c1 = c0IlO0;
                                                                i = i2;
                                                            }
                                                        }
                                                        if (scheduledFutureScheduleWithFixedDelay != null) {
                                                            scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                        }
                                                        if (((C0) c0036s0.lI).lIl() && c1 == null) {
                                                            II(((C0) c0036s0.lI).ll());
                                                        }
                                                        if (c1 == null) {
                                                            synchronized (this.OO) {
                                                                if (this.lIl == c0036s0.lI) {
                                                                    this.lIl = null;
                                                                    this.llI = (String) c0036s1.lI;
                                                                    this.Ill = ((C0) c0036s0.lI).IlI();
                                                                    this.lII = ((C0) c0036s0.lI).llIIl;
                                                                    this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                    this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                    iio0O2 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                    z2 = true;
                                                                } else {
                                                                    iio0O2 = null;
                                                                    z2 = false;
                                                                }
                                                            }
                                                            if (z2) {
                                                                if (iio0O2 != null) {
                                                                    this.f9O0.lI(iio0O2);
                                                                }
                                                                OO0O(true);
                                                                ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i));
                                                            }
                                                        }
                                                        c0IlO0 = c1;
                                                    } catch (Throwable th13) {
                                                        th2 = th13;
                                                        th = th2;
                                                        if (scheduledFutureScheduleWithFixedDelay != null) {
                                                            scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                        }
                                                        if (((C0) c0036s0.lI).lIl()) {
                                                            II(((C0) c0036s0.lI).ll());
                                                        }
                                                        ((C0) c0036s0.lI).II.close();
                                                        if (c0IlO0 != null) {
                                                            throw th;
                                                        }
                                                        synchronized (this.OO) {
                                                            if (this.lIl == c0036s0.lI) {
                                                                this.lIl = null;
                                                                this.llI = (String) c0036s1.lI;
                                                                this.Ill = ((C0) c0036s0.lI).IlI();
                                                                this.lII = ((C0) c0036s0.lI).llIIl;
                                                                this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                                this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                                iio0O1 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                                iio0O1 = null;
                                                            }
                                                            if (!z) {
                                                                throw th;
                                                            }
                                                            if (iio0O1 != null) {
                                                                this.f9O0.lI(iio0O1);
                                                            }
                                                            OO0O(true);
                                                            ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i2));
                                                            throw th;
                                                        }
                                                    }
                                                    exc = e;
                                                    c0IlO0 = null;
                                                }
                                            } catch (Exception e5) {
                                                exc = e5;
                                                c0IlO0 = null;
                                            } catch (Throwable th14) {
                                                th = th14;
                                                c0IlO0 = null;
                                                if (scheduledFutureScheduleWithFixedDelay != null) {
                                                    scheduledFutureScheduleWithFixedDelay.cancel(false);
                                                }
                                                if (((C0) c0036s0.lI).lIl()) {
                                                    II(((C0) c0036s0.lI).ll());
                                                }
                                                ((C0) c0036s0.lI).II.close();
                                                if (c0IlO0 != null) {
                                                    throw th;
                                                }
                                                synchronized (this.OO) {
                                                    if (this.lIl == c0036s0.lI) {
                                                        this.lIl = null;
                                                        this.llI = (String) c0036s1.lI;
                                                        this.Ill = ((C0) c0036s0.lI).IlI();
                                                        this.lII = ((C0) c0036s0.lI).llIIl;
                                                        this.O0O = AbstractC0000a.llII(SystemClock.uptimeMillis() - ((C0) c0036s0.lI).Ill, 0L);
                                                        this.OO0 = ((C0) c0036s0.lI).lI0OI;
                                                        iio0O1 = lI0O.O0(this.Il, true, new C0014h(this, c0036s0, c0036s1, 4));
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                        iio0O1 = null;
                                                    }
                                                    if (!z) {
                                                        throw th;
                                                    }
                                                    if (iio0O1 != null) {
                                                        this.f9O0.lI(iio0O1);
                                                    }
                                                    OO0O(true);
                                                    ((C0) c0036s0.lI).ll.lI(Integer.valueOf(i2));
                                                    throw th;
                                                }
                                            }
                                        }
                                    } catch (Exception unused5) {
                                    }
                                    c0036s0 = new C0036s0();
                                    c0036s0.lI = c0;
                                }

                                public final boolean lIl() {
                                    C0 c0 = this.lIl;
                                    return (c0 == null || c0.OO0O || !c0.O0O0) ? false : true;
                                }

                                public final void lIlI(int i, int i2, int i3, int i4) {
                                    String str = "BUBBLE " + i + " " + i2 + " " + i3 + " " + i4 + "\n";
                                    C0 c0 = this.lIl;
                                    if (c0 == null || c0.OO0O) {
                                        return;
                                    }
                                    c0.IlO0 = str;
                                    if (c0.IIll) {
                                        IIll(c0, str);
                                    }
                                }

                                public final File ll(String str) {
                                    Context context = this.Il;
                                    try {
                                        InputStream inputStreamOpen = context.getAssets().open(str);
                                        try {
                                            AbstractC0000a.Ill(inputStreamOpen);
                                            byte[] bArrLI0OI = AbstractC0000a.lI0OI(inputStreamOpen);
                                            AbstractC0000a.IIll(inputStreamOpen, null);
                                            if (bArrLI0OI.length == 0) {
                                                return null;
                                            }
                                            File noBackupFilesDir = context.getNoBackupFilesDir();
                                            if (noBackupFilesDir == null) {
                                                noBackupFilesDir = context.getFilesDir();
                                            }
                                            if (!noBackupFilesDir.exists()) {
                                                noBackupFilesDir.mkdirs();
                                            }
                                            File file = new File(noBackupFilesDir, str);
                                            if (!file.isFile() || file.length() != bArrLI0OI.length || !Arrays.equals(O0O0OO.IlIlO0(file), bArrLI0OI)) {
                                                File file2 = new File(noBackupFilesDir, str.concat(".tmp"));
                                                O0O0OO.IIllO0(file2, bArrLI0OI);
                                                file2.setReadable(true, true);
                                                if (!file2.renameTo(file)) {
                                                    O0O0OO.IIllO0(file, bArrLI0OI);
                                                    file2.delete();
                                                }
                                                file.setReadable(true, true);
                                            }
                                            return file;
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                AbstractC0000a.IIll(inputStreamOpen, th);
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        return null;
                                    }
                                }

                                public final boolean llI() {
                                    return this.IIl != 0;
                                }
                            }
