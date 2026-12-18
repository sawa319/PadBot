package O0;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.goat.app.RootStatus;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: O0.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0050z0 {
    public static final List IIl;
    public static final List IlI;
    public static final AtomicBoolean Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final Set f59O0;
    public static final List O00;
    public static volatile File O0O;
    public static final Set OO;
    public static volatile h1 OO0;
    public static final AtomicBoolean lII;
    public static final List lIl;
    public static final Object llI;
    public static final C0050z0 Il = new C0050z0();
    public static final Set lI = AbstractC0000a.O0O0O0("su", "/system/xbin/su", "/system/bin/su", "/sbin/su", "/su/bin/su", "/debug_ramdisk/su");
    public static final List II = OOlI.llIlIl("su", "/system/xbin/su", "/system/bin/su", "/sbin/su", "/su/bin/su", "/debug_ramdisk/su", "/vendor/bin/su", "/system_ext/bin/su", "/product/bin/su", "/odm/bin/su", "/system/sbin/su", "/data/adb/ksu/bin/su", "/data/adb/ap/bin/su", "/data/local/xbin/su", "/data/local/bin/su", "/data/local/su", "/mnt/.xu/su", "/system/bin/vu", "/system/bin/xu", "/system/xbin/vu", "/system/xbin/xu", "/vendor/bin/vu", "/vendor/bin/xu", "/sbin/vu", "/sbin/xu");
    public static final List ll = OOlI.llIlIl("/system/bin", "/system/xbin", "/vendor/bin", "/sbin", "/system_ext/bin", "/product/bin");

    static {
        Set setSingleton = Collections.singleton("/debug_ramdisk");
        AbstractC0000a.O0O(setSingleton, "singleton(...)");
        f59O0 = setSingleton;
        OO = AbstractC0000a.O0O0O0("toybox", "toolbox", "busybox", "sh", "mksh", "ash", "bash", "init", "linker", "linker64", "app_process", "app_process32", "app_process64", "adbd", "logcat", "dmesg", "reboot", "shutdown", "svc", "am", "pm", "wm", "cmd", "dumpsys", "service", "settings", "input", "screencap", "screenrecord", "su_daemon", "xu_daemon", "magiskd", "ksud", "apd");
        IlI = OOlI.llIlIl(new C0025m0("xu_service", "xu_service"), new C0025m0("createStreamingShellSession", "xu_streaming"), new C0025m0("com.topjohnwu.magisk", "magisk"), new C0025m0("MAGISKTMP", "magisk_tmp"), new C0025m0("me.weishu.kernelsu", "kernelsu"), new C0025m0("eu.chainfire.supersu", "supersu"), new C0025m0("com.koushikdutta.superuser", "koush_su"), new C0025m0("com.noshufou.android.su", "noshufou_su"), new C0025m0("com.kingroot.kinguser", "kingroot"));
        lIl = OOlI.llIlIl(new p1("executeBatchCommand", "/dev/binder", "xu_batch"), new p1("apatch", "superkey", "apatch"), new p1("kernelsu", "allowlist", "kernelsu_allow"));
        IIl = OOlI.llIlIl(new C0025m0("com.topjohnwu.magisk", "Magisk"), new C0025m0("io.github.huskydg.magisk", "Kitsune Mask"), new C0025m0("me.weishu.kernelsu", "KernelSU"), new C0025m0("com.rifsxd.ksunext", "KernelSU Next"), new C0025m0("me.bmax.apatch", "APatch"), new C0025m0("eu.chainfire.supersu", "SuperSU"), new C0025m0("com.koushikdutta.superuser", "Superuser"), new C0025m0("com.noshufou.android.su", "Superuser"), new C0025m0("com.kingroot.kinguser", "KingRoot"));
        llI = new Object();
        Ill = new AtomicBoolean(false);
        lII = new AtomicBoolean(false);
        O00 = OOlI.llIlIl("BnXu", "XuService daemon starting", "XuService added to ServiceManager");
    }

    public static C0025m0 II(C0050z0 c0050z0, HashSet hashSet, int i) {
        int i2 = 2;
        boolean zAwait = false;
        c0050z0.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : ll) {
            if (!IlI(str)) {
                linkedHashSet.add(str);
            }
        }
        String str2 = System.getenv("PATH");
        if (str2 == null) {
            str2 = "";
        }
        Iterator it = X0.IIllIIl(str2, new char[]{':'}, 0, 6).iterator();
        while (it.hasNext()) {
            String string = X0.llO0IlI((String) it.next()).toString();
            if (f1.O0IlO0(string, "/", false) && !IlI(string)) {
                linkedHashSet.add(string);
            }
        }
        List listOO0O0O = O0Il.OO0O0O(linkedHashSet);
        Set set = hashSet;
        if ((i & 2) != 0) {
            set = llIlIl.Il;
        }
        long jLlII = AbstractC0000a.llII(250L, 20L) + 350;
        O0IlI o0IlI = new O0IlI(listOO0O0O, set, 250L);
        c0050z0.getClass();
        AbstractC0000a.OO0(set, "alreadyKnown");
        boolean zCompareAndSet = lII.compareAndSet(false, true);
        List list = lIllIl.Il;
        if (!zCompareAndSet) {
            return new C0025m0(list, Boolean.TRUE);
        }
        AtomicReference atomicReference = new AtomicReference(list);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        k1 k1VarIIlO0l = AbstractC0000a.IIlO0l(false, "goat-elf-scan", new C0014h(atomicReference, o0IlI, countDownLatch, i2), 21);
        try {
            zAwait = countDownLatch.await(AbstractC0000a.llII(jLlII, 50L), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        if (!zAwait) {
            try {
                k1VarIIlO0l.interrupt();
            } catch (Throwable unused2) {
            }
            return new C0025m0(list, Boolean.TRUE);
        }
        List list2 = (List) atomicReference.get();
        if (list2 != null) {
            list = list2;
        }
        return new C0025m0(list, Boolean.FALSE);
    }

    public static h1 IIl(File file, String str) {
        try {
            File file2 = new File(file, "goat_su_profile.txt");
            if (file2.isFile()) {
                return llI(O0O0OO.lIlIO0(file2, llO0.Il), str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Process IIll() {
        List listO0O0O;
        C0050z0 c0050z0 = Il;
        IOException e = null;
        for (h1 h1Var : lIl()) {
            boolean zContains = lI.contains(h1Var.Il);
            String str = h1Var.Il;
            if (zContains || new File(str).exists()) {
                try {
                    int iOrdinal = h1Var.lI.ordinal();
                    if (iOrdinal == 0) {
                        listO0O0O = AbstractC0000a.O0O0O(str);
                    } else if (iOrdinal == 1) {
                        listO0O0O = OOlI.llIlIl(str, "0", "sh");
                    } else {
                        if (iOrdinal != 2) {
                            throw new C0019j0();
                        }
                        listO0O0O = OOlI.llIlIl(str, "-c", "sh");
                    }
                    Process processStart = new ProcessBuilder((List<String>) listO0O0O).redirectErrorStream(true).start();
                    AbstractC0000a.O0O(processStart, "start(...)");
                    return processStart;
                } catch (IOException e2) {
                    e = e2;
                }
            }
        }
        Iterator it = ((List) II(c0050z0, null, 31).Il).iterator();
        while (it.hasNext()) {
            String str2 = (String) ((C0025m0) it.next()).Il;
            try {
                lI0O li0o = g1.lI;
                AbstractC0000a.OO0(str2, "path");
                Process processStart2 = new ProcessBuilder((List<String>) AbstractC0000a.O0O0O(str2)).redirectErrorStream(true).start();
                AbstractC0000a.O0O(processStart2, "start(...)");
                return processStart2;
            } catch (IOException e3) {
                e = e3;
            }
        }
        if (e != null) {
            throw e;
        }
        throw new IOException("Không tìm thấy su (thiết bị/giả lập chưa bật Root)");
    }

    public static String Il(String str, ArrayList arrayList, List list, boolean z, boolean z2) {
        int iMyUid;
        ArrayList arrayList2 = new ArrayList();
        if (!f1.lIlIO0(str)) {
            arrayList2.add(X0.lI0OlIl(str, 120));
        }
        if (z2) {
            arrayList2.add("stale_mount_ns=1");
        }
        if (z) {
            arrayList2.add("elf_scan=timeout");
        }
        if (!arrayList.isEmpty()) {
            arrayList2.add("tried=".concat(O0Il.OOlIO0(O0Il.llIIlI(arrayList, 6), ",", null, null, null, 62)));
        }
        if (!list.isEmpty()) {
            arrayList2.add("elf=".concat(O0Il.OOlIO0(O0Il.llIIlI(list, 4), ",", null, null, null, 62)));
        }
        ArrayList<String> arrayList3 = new ArrayList(new OO0(new String[]{"persist.sys.device.root.global", "persist.sys.cloud.root.global", "init.svc.xu_daemon", "ro.boot.armcloud_server_addr", "ro.product.model"}));
        try {
            iMyUid = Process.myUid();
        } catch (Throwable unused) {
            iMyUid = -1;
        }
        if (iMyUid >= 0) {
            arrayList3.add(1, "persist.sys.device.root." + iMyUid);
        }
        ArrayList arrayList4 = new ArrayList();
        for (String str2 : arrayList3) {
            String strLII = lII(str2);
            if (strLII.length() > 0) {
                arrayList4.add(X0.OO0OO0O(str2, str2) + "=" + strLII);
            }
        }
        String strOOlIO0 = O0Il.OOlIO0(arrayList4, ",", null, null, null, 62);
        if (strOOlIO0.length() > 0) {
            arrayList2.add("env=".concat(strOOlIO0));
        }
        return X0.lI0OlIl(O0Il.OOlIO0(arrayList2, " | ", null, null, null, 62), 360);
    }

    public static boolean IlI(String str) {
        AbstractC0000a.OO0(str, "rawPath");
        String strO0IlIlI = X0.O0IlIlI(X0.llO0IlI(str).toString(), '/');
        if (strO0IlIlI.length() == 0) {
            strO0IlIlI = "/";
        }
        return f59O0.contains(strO0IlIlI);
    }

    public static void Ill(int... iArr) {
        Integer numOO0OlI;
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        List listIlIlO0 = O0Il.IlIlO0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listIlIlO0) {
            try {
                numOO0OlI = e1.OO0OlI(X0.llO0IlI(O0O0OO.lIlIO0(new File("/proc/" + ((Number) obj).intValue() + "/oom_score_adj"), llO0.Il)).toString());
            } catch (Exception unused) {
                numOO0OlI = null;
            }
            if (numOO0OlI == null || numOO0OlI.intValue() > -900) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty() || !Ill.compareAndSet(false, true)) {
            return;
        }
        AbstractC0000a.IIlO0l(false, "goat-lmk", new Il(2, arrayList2), 21);
    }

    public static void O0(Context context) {
        File filesDir;
        AbstractC0000a.OO0(context, "context");
        try {
            filesDir = context.getApplicationContext().getFilesDir();
        } catch (Exception unused) {
            filesDir = null;
        }
        if (filesDir == null) {
            return;
        }
        O0O = filesDir;
        if (OO0 == null) {
            OO0 = IIl(filesDir, O00());
        }
    }

    public static String O00() {
        try {
            String str = Build.FINGERPRINT;
            return str == null ? "" : str;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static J0 O0O(Context context) {
        String message;
        synchronized (llI) {
            if (context != null) {
                O0(context);
            }
            h1 h1VarLI = lI();
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            C0036s0 c0036s0 = new C0036s0(false);
            C0036s0 c0036s1 = new C0036s0(false);
            if (h1VarLI != null) {
                String str = h1VarLI.Il;
                J0 j0OO0 = OO0(hashSet, c0036s1, arrayList, c0036s0, str, h1VarLI.lI, lI.contains(str));
                if (j0OO0 != null) {
                    return j0OO0;
                }
            }
            for (String str2 : II) {
                J0 j0OO1 = OO0(hashSet, c0036s1, arrayList, c0036s0, str2, null, lI.contains(str2));
                if (j0OO1 != null) {
                    return j0OO1;
                }
            }
            C0025m0 c0025m0II = II(Il, hashSet, 29);
            List<C0025m0> list = (List) c0025m0II.Il;
            boolean zBooleanValue = ((Boolean) c0025m0II.lI).booleanValue();
            ArrayList arrayList2 = new ArrayList(IlIlI.OO0OlI(list));
            for (C0025m0 c0025m0 : list) {
                arrayList2.add(c0025m0.Il + "(" + c0025m0.lI + ")");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                J0 j0OO2 = OO0(hashSet, c0036s1, arrayList, c0036s0, (String) ((C0025m0) it.next()).Il, null, false);
                if (j0OO2 != null) {
                    return j0OO2;
                }
            }
            C0025m0 c0025m1 = (C0025m0) c0036s0.lI;
            if (c0025m1 == null) {
                boolean zOO = OO();
                IOException iOException = (IOException) c0036s1.lI;
                if (iOException == null || (message = iOException.getMessage()) == null) {
                    message = "Không tìm thấy binary su";
                }
                return new J0(RootStatus.NO_ROOT_BINARY, Il(message, arrayList, arrayList2, zBooleanValue, zOO));
            }
            h1 h1Var = (h1) c0025m1.Il;
            C0044w0 c0044w0 = (C0044w0) c0025m1.lI;
            String str3 = c0044w0.lI;
            if (str3.length() == 0) {
                str3 = "su exit=" + c0044w0.II;
            }
            return new J0(RootStatus.DENIED, Il(str3, arrayList, arrayList2, zBooleanValue, false), h1Var.Il, h1Var.lI);
        }
    }

    public static boolean OO() {
        int iMyUid;
        try {
            iMyUid = Process.myUid();
        } catch (Throwable unused) {
            iMyUid = -1;
        }
        if (AbstractC0000a.lI(lII("persist.sys.device.root.global"), "1") || AbstractC0000a.lI(lII("persist.sys.cloud.root.global"), "1")) {
            return true;
        }
        if (iMyUid >= 0) {
            if (AbstractC0000a.lI(lII("persist.sys.device.root." + iMyUid), "1")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01ee  */
    public static final J0 OO0(HashSet hashSet, C0036s0 c0036s0, ArrayList arrayList, C0036s0 c0036s1, String str, g1 g1Var, boolean z) {
        List listLIlIll;
        C0025m0 c0025m0;
        String str2;
        C0044w0 c0044w0;
        int iExitValue;
        C0044w0 c0044w1;
        String str3 = str;
        String canonicalPath = "su";
        if (!z && !AbstractC0000a.lI(str3, "su") && !new File(str3).exists()) {
            return null;
        }
        String str4 = "";
        if (AbstractC0000a.lI(str3, "su")) {
            String str5 = System.getenv("PATH");
            if (str5 == null) {
                str5 = "";
            }
            for (String str6 : X0.IIllIIl(str5, new char[]{':'}, 0, 6)) {
                if (!f1.lIlIO0(str6)) {
                    File file = new File(X0.llO0IlI(str6).toString(), "su");
                    if (file.exists()) {
                        try {
                            canonicalPath = file.getCanonicalPath();
                            AbstractC0000a.Ill(canonicalPath);
                            break;
                        } catch (Exception unused) {
                            canonicalPath = file.getAbsolutePath();
                            AbstractC0000a.Ill(canonicalPath);
                        }
                    }
                }
            }
        } else {
            try {
                canonicalPath = new File(str3).getCanonicalPath();
                AbstractC0000a.Ill(canonicalPath);
            } catch (Exception unused2) {
                canonicalPath = str3;
            }
        }
        if (hashSet.contains(canonicalPath)) {
            return null;
        }
        hashSet.add(canonicalPath);
        if (g1Var != null) {
            List listO0O0O = AbstractC0000a.O0O0O(g1Var);
            g1.lI.getClass();
            List list = g1.II;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((g1) obj) != g1Var) {
                    arrayList2.add(obj);
                }
            }
            listLIlIll = O0Il.lIlIll(listO0O0O, arrayList2);
        } else {
            g1.lI.getClass();
            listLIlIll = g1.II;
        }
        h1 h1Var = new h1(str3, (g1) O0Il.IIllO0(listLIlIll));
        Iterator it = listLIlIll.iterator();
        int i = 0;
        C0044w0 c0044w2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (c0044w2 == null) {
                    c0044w2 = new C0044w0(RootStatus.NO_ROOT_BINARY, "", -1, 0L, null);
                }
                c0025m0 = new C0025m0(h1Var, c0044w2);
                break;
            }
            int i2 = i + 1;
            g1 g1Var2 = (g1) it.next();
            h1 h1Var2 = new h1(str3, g1Var2);
            Iterator it2 = it;
            long jMin = i != 0 ? Math.min(20000L, 4000L) : 20000L;
            long jNanoTime = System.nanoTime();
            try {
                Process processStart = new ProcessBuilder((List<String>) h1Var2.Il()).redirectErrorStream(true).start();
                StringBuilder sb = new StringBuilder();
                str2 = str4;
                k1 k1VarIIlO0l = AbstractC0000a.IIlO0l(false, "dls-root-check-io", new C0048y0(processStart, sb, 1), 21);
                if (g1Var2 != g1.BATCH_SH) {
                    try {
                        OutputStream outputStream = processStart.getOutputStream();
                        byte[] bytes = "id\nexit\n".getBytes(llO0.Il);
                        AbstractC0000a.O0O(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        processStart.getOutputStream().flush();
                    } catch (IOException unused3) {
                    } catch (Throwable th) {
                        try {
                            processStart.getOutputStream().close();
                        } catch (IOException unused4) {
                        }
                        throw th;
                    }
                }
                try {
                    processStart.getOutputStream().close();
                } catch (IOException unused5) {
                }
                try {
                    AbstractC0000a.Ill(processStart);
                    boolean zLIllIl = AbstractC0000a.lIllIl(processStart, AbstractC0000a.llII(jMin, 2000L), TimeUnit.MILLISECONDS);
                    long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                    if (zLIllIl) {
                        try {
                            k1VarIIlO0l.join(300L);
                        } catch (InterruptedException unused6) {
                        }
                        String string = sb.toString();
                        AbstractC0000a.O0O(string, "toString(...)");
                        String string2 = X0.llO0IlI(string).toString();
                        try {
                            iExitValue = processStart.exitValue();
                        } catch (Exception unused7) {
                            iExitValue = -1;
                        }
                        int i3 = iExitValue;
                        AbstractC0000a.OO0(string2, "output");
                        if (X0.IlIlII(string2, "uid=0(", false) || X0.IlIlII(string2, "uid=0 ", false) || AbstractC0000a.lI(X0.llO0IlI(string2).toString(), "uid=0")) {
                            c0044w1 = new C0044w0(RootStatus.GRANTED, string2, i3, millis, null);
                        } else {
                            Pattern patternCompile = Pattern.compile("(^|\\s)uid=0(\\b|\\()");
                            AbstractC0000a.O0O(patternCompile, "compile(...)");
                            if (patternCompile.matcher(string2).find()) {
                                c0044w1 = new C0044w0(RootStatus.GRANTED, string2, i3, millis, null);
                            } else {
                                c0044w1 = new C0044w0(RootStatus.DENIED, string2, i3, millis, null);
                            }
                        }
                        c0044w0 = c0044w1;
                    } else {
                        AbstractC0000a.lI0O(processStart);
                        c0044w0 = new C0044w0(RootStatus.TIMED_OUT, "Quá thời gian chờ xác nhận hộp thoại Root", -1, millis, null);
                    }
                } catch (InterruptedException unused8) {
                    AbstractC0000a.Ill(processStart);
                    AbstractC0000a.lI0O(processStart);
                    c0044w0 = new C0044w0(RootStatus.TIMED_OUT, "Bị hủy khi chờ cấp quyền Root", -1, TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime), null);
                }
            } catch (IOException e) {
                str2 = str4;
                RootStatus rootStatus = RootStatus.NO_ROOT_BINARY;
                String message = e.getMessage();
                c0044w0 = new C0044w0(rootStatus, message == null ? str2 : message, -1, TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime), e);
            }
            if (i == 0) {
                c0044w2 = c0044w0;
                h1Var = h1Var2;
            }
            int i4 = AbstractC0046x0.Il[c0044w0.Il.ordinal()];
            if (i4 == 1) {
                c0025m0 = new C0025m0(h1Var2, c0044w0);
                break;
            }
            if (i4 == 2) {
                c0025m0 = new C0025m0(h1Var2, c0044w0);
                break;
            }
            if (i4 == 3) {
                c0025m0 = new C0025m0(h1Var2, c0044w0);
                break;
            }
            if (i4 == 4) {
                if (c0044w0.ll >= 1500) {
                    c0025m0 = new C0025m0(h1Var2, c0044w0);
                    break;
                }
                String str7 = c0044w0.lI;
                AbstractC0000a.OO0(str7, "output");
                String lowerCase = str7.toLowerCase(Locale.ROOT);
                AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                if (!X0.IlIlII(lowerCase, "command is required", false) && !X0.IlIlII(lowerCase, "usage:", false) && !X0.IlIlII(lowerCase, "invalid option", false) && !X0.IlIlII(lowerCase, "unknown option", false) && !X0.IlIlII(lowerCase, "not a tty", false) && !X0.IlIlII(lowerCase, "must be run from a terminal", false) && !X0.IlIlII(lowerCase, "must specify", false) && (X0.IlIlII(lowerCase, "permission denied", false) || X0.IlIlII(lowerCase, "not allowed", false) || X0.IlIlII(lowerCase, "superuser denied", false) || X0.IlIlII(lowerCase, "access denied", false) || (c0044w0.II == 0 && !f1.lIlIO0(str7)))) {
                    c0025m0 = new C0025m0(h1Var2, c0044w0);
                    break;
                }
            }
            str3 = str;
            it = it2;
            i = i2;
            str4 = str2;
        }
        h1 h1Var3 = (h1) c0025m0.Il;
        C0044w0 c0044w3 = (C0044w0) c0025m0.lI;
        int i5 = AbstractC0046x0.Il[c0044w3.Il.ordinal()];
        if (i5 == 1) {
            OO0 = h1Var3;
            File file2 = O0O;
            if (file2 != null) {
                try {
                    File file3 = new File(file2, "goat_su_profile.txt.tmp");
                    File file4 = new File(file2, "goat_su_profile.txt");
                    String strLl = ll(h1Var3, O00());
                    Charset charset = llO0.Il;
                    O0O0OO.llIIO0(file3, strLl, charset);
                    if (!file3.renameTo(file4)) {
                        O0O0OO.llIIO0(file4, ll(h1Var3, O00()), charset);
                        file3.delete();
                    }
                } catch (Exception unused9) {
                }
            }
            return new J0(RootStatus.GRANTED, c0044w3.lI, h1Var3.Il, h1Var3.lI);
        }
        if (i5 == 2) {
            return new J0(RootStatus.TIMED_OUT, c0044w3.lI, h1Var3.Il, h1Var3.lI);
        }
        if (i5 == 3) {
            IOException iOException = c0044w3.f55O0;
            if (iOException != null) {
                c0036s0.lI = iOException;
            }
            arrayList.add(str.concat(":ENOENT"));
            return null;
        }
        if (i5 != 4) {
            throw new C0019j0();
        }
        String string3 = X0.llO0IlI(f1.llIIO0(c0044w3.lI, "\n", " ", false)).toString();
        if (string3.length() == 0) {
            string3 = "exit=" + c0044w3.II;
        }
        arrayList.add(str + ":" + X0.lI0OlIl(string3, 40));
        if (c0036s1.lI == null) {
            c0036s1.lI = new C0025m0(h1Var3, c0044w3);
        }
        if (c0044w3.ll >= 1500) {
            return new J0(RootStatus.DENIED, Il(string3, arrayList, lIllIl.Il, false, false), h1Var3.Il, h1Var3.lI);
        }
        return null;
    }

    public static h1 lI() {
        h1 h1Var = OO0;
        if (h1Var != null) {
            return h1Var;
        }
        File file = O0O;
        if (file == null) {
            return null;
        }
        h1 h1VarIIl = IIl(file, O00());
        if (h1VarIIl != null) {
            OO0 = h1VarIIl;
        }
        return h1VarIIl;
    }

    public static String lII(String str) {
        boolean zLIllIl = false;
        String string = "";
        AbstractC0000a.OO0(str, "key");
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            String str2 = objInvoke instanceof String ? (String) objInvoke : null;
            String string2 = str2 != null ? X0.llO0IlI(str2).toString() : null;
            return string2 == null ? "" : string2;
        } catch (Throwable unused) {
            if (O00().length() == 0) {
                return "";
            }
            try {
                Process processStart = new ProcessBuilder("getprop", str).redirectErrorStream(true).start();
                StringBuilder sb = new StringBuilder();
                k1 k1VarIIlO0l = AbstractC0000a.IIlO0l(false, "goat-getprop", new C0048y0(processStart, sb, 0), 21);
                try {
                    processStart.getOutputStream().close();
                } catch (Throwable unused2) {
                }
                try {
                    try {
                        AbstractC0000a.Ill(processStart);
                        zLIllIl = AbstractC0000a.lIllIl(processStart, 250L, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        AbstractC0000a.Ill(processStart);
                        AbstractC0000a.lI0O(processStart);
                        throw th;
                    }
                } catch (InterruptedException unused3) {
                }
                if (zLIllIl) {
                    try {
                        k1VarIIlO0l.join(100L);
                    } catch (InterruptedException unused4) {
                    }
                    String string3 = sb.toString();
                    AbstractC0000a.O0O(string3, "toString(...)");
                    string = X0.llO0IlI(string3).toString();
                    AbstractC0000a.Ill(processStart);
                } else {
                    AbstractC0000a.Ill(processStart);
                    AbstractC0000a.lI0O(processStart);
                }
                AbstractC0000a.lI0O(processStart);
            } catch (Throwable unused5) {
            }
            return string;
        }
    }

    public static ArrayList lIl() {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        h1 h1VarLI = lI();
        if (h1VarLI != null) {
            arrayList.add(h1VarLI);
            hashSet.add(h1VarLI.Il);
        }
        for (String str : II) {
            if (!hashSet.contains(str)) {
                arrayList.add(new h1(str, g1.INTERACTIVE));
                hashSet.add(str);
            }
        }
        return arrayList;
    }

    public static String ll(h1 h1Var, String str) {
        AbstractC0000a.OO0(h1Var, "profile");
        String string = X0.llO0IlI(f1.llIIO0(f1.llIIO0(str, "\r", "", false), "\n", "", false)).toString();
        String string2 = X0.llO0IlI(f1.llIIO0(f1.llIIO0(h1Var.Il, "\r", "", false), "\n", "", false)).toString();
        String str2 = h1Var.lI.Il;
        StringBuilder sb = new StringBuilder("v1\n");
        sb.append(string);
        sb.append("\n");
        sb.append(string2);
        sb.append("\n");
        return Ill.II(sb, str2, "\n");
    }

    public static h1 llI(String str, String str2) {
        List listIIlIlI = P0.IIlIlI(X0.IIlO0I(str));
        ArrayList arrayList = new ArrayList(IlIlI.OO0OlI(listIIlIlI));
        Iterator it = listIIlIlI.iterator();
        while (it.hasNext()) {
            arrayList.add(X0.llO0IlI((String) it.next()).toString());
        }
        if (arrayList.size() < 4 || !AbstractC0000a.lI(arrayList.get(0), "v1")) {
            return null;
        }
        String str3 = (String) arrayList.get(1);
        String string = X0.llO0IlI(f1.llIIO0(f1.llIIO0(str2, "\r", "", false), "\n", "", false)).toString();
        if (str3.length() > 0 && string.length() > 0 && !str3.equals(string)) {
            return null;
        }
        String str4 = (String) arrayList.get(2);
        if (str4.length() == 0) {
            return null;
        }
        lI0O li0o = g1.lI;
        String str5 = (String) arrayList.get(3);
        li0o.getClass();
        AbstractC0000a.OO0(str5, "raw");
        String string2 = X0.llO0IlI(str5).toString();
        g1 g1Var = g1.INTERACTIVE;
        if (!AbstractC0000a.lI(string2, "interactive")) {
            g1Var = g1.UID_ZERO_SH;
            if (!AbstractC0000a.lI(string2, "uid0_sh")) {
                g1Var = g1.BATCH_SH;
                if (!AbstractC0000a.lI(string2, "batch_sh")) {
                    g1Var = null;
                }
            }
        }
        if (g1Var == null) {
            return null;
        }
        return new h1(str4, g1Var);
    }

    public final Process IlIl(String str, boolean z, boolean z2) throws IOException {
        List listLlIlIl;
        AbstractC0000a.OO0(str, "command");
        IOException e = null;
        for (h1 h1Var : lIl()) {
            boolean zContains = lI.contains(h1Var.Il);
            String str2 = h1Var.Il;
            if (zContains || new File(str2).exists()) {
                try {
                    int iOrdinal = h1Var.lI.ordinal();
                    if (iOrdinal == 0) {
                        listLlIlIl = OOlI.llIlIl(str2, "-c", str);
                    } else if (iOrdinal == 1) {
                        listLlIlIl = OOlI.llIlIl(str2, "0", "sh", "-c", str);
                    } else {
                        if (iOrdinal != 2) {
                            throw new C0019j0();
                        }
                        listLlIlIl = OOlI.llIlIl(str2, "-c", str);
                    }
                    Process processStart = new ProcessBuilder((List<String>) listLlIlIl).redirectErrorStream(z).start();
                    AbstractC0000a.O0O(processStart, "start(...)");
                    return processStart;
                } catch (IOException e2) {
                    e = e2;
                }
            }
        }
        if (z2) {
            Iterator it = ((List) II(this, null, 31).Il).iterator();
            while (it.hasNext()) {
                String str3 = (String) ((C0025m0) it.next()).Il;
                try {
                    lI0O li0o = g1.lI;
                    AbstractC0000a.OO0(str3, "path");
                    Process processStart2 = new ProcessBuilder((List<String>) OOlI.llIlIl(str3, "-c", str)).redirectErrorStream(z).start();
                    AbstractC0000a.O0O(processStart2, "start(...)");
                    return processStart2;
                } catch (IOException e3) {
                    e = e3;
                }
            }
        }
        if (e != null) {
            throw e;
        }
        throw new IOException("Không tìm thấy su (thiết bị/giả lập chưa bật Root)");
    }
}
