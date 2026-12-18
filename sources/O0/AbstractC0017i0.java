package O0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.SystemClock;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: O0.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class AbstractC0017i0 {
    public static final Set Il = AbstractC0000a.O0O0O0("MemTotal", "MemFree", "MemAvailable", "Buffers", "Cached", "Shmem", "SwapTotal", "SwapFree");
    public static final C0036s0 lI = new C0036s0("^\\s*(\\d{10,}(?:\\.\\d+)?)\\s+");

    public static void II(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 == null) {
            return;
        }
        boolean z = false;
        for (String str : OOlI.llIlIl("VmRSS", "VmHWM", "VmSize", "Threads", "oom_score_adj")) {
            String strOptString = jSONObject2.optString(str, "");
            AbstractC0000a.O0O(strOptString, "optString(...)");
            String string = X0.llO0IlI(strOptString).toString();
            if (string.length() > 0) {
                String strOptString2 = jSONObject.optString(str, "");
                AbstractC0000a.O0O(strOptString2, "optString(...)");
                if (strOptString2.length() == 0) {
                    jSONObject.put(str, string);
                    z = true;
                }
            }
        }
        for (String str2 : OOlI.llIlIl("core_heap_kb", "core_sys_kb", "core_goroutines")) {
            if (jSONObject2.has(str2)) {
                jSONObject.put(str2, jSONObject2.opt(str2));
            }
        }
        if (z) {
            jSONObject.put("core_mem_source", "self_telemetry");
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:109:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:114:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:142:0x0332  */
    /* JADX WARN: Code duplicated, block: B:144:0x0335  */
    /* JADX WARN: Code duplicated, block: B:147:0x0371  */
    /* JADX WARN: Code duplicated, block: B:148:0x0374  */
    /* JADX WARN: Code duplicated, block: B:151:0x0405  */
    /* JADX WARN: Code duplicated, block: B:152:0x040a  */
    /* JADX WARN: Code duplicated, block: B:155:0x044a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0459  */
    /* JADX WARN: Code duplicated, block: B:159:0x046e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0473  */
    /* JADX WARN: Code duplicated, block: B:163:0x047a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0488  */
    /* JADX WARN: Code duplicated, block: B:166:0x048c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0490  */
    /* JADX WARN: Code duplicated, block: B:181:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:187:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:188:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:191:0x051a  */
    /* JADX WARN: Code duplicated, block: B:202:0x054d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0551  */
    /* JADX WARN: Code duplicated, block: B:206:0x0580  */
    /* JADX WARN: Code duplicated, block: B:208:0x058d  */
    /* JADX WARN: Code duplicated, block: B:222:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:227:0x0602 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:233:0x028a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0281 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:252:0x05af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x05b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x05af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x059c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:262:0x0527 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0541 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x0514 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x04d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:39:0x0122  */
    /* JADX WARN: Code duplicated, block: B:40:0x0124  */
    /* JADX WARN: Code duplicated, block: B:44:0x0132  */
    /* JADX WARN: Code duplicated, block: B:47:0x0154  */
    /* JADX WARN: Code duplicated, block: B:49:0x0178  */
    /* JADX WARN: Code duplicated, block: B:50:0x017a  */
    /* JADX WARN: Code duplicated, block: B:53:0x018b  */
    /* JADX WARN: Code duplicated, block: B:54:0x018d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0195  */
    /* JADX WARN: Code duplicated, block: B:57:0x0198  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01de  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x0207  */
    /* JADX WARN: Code duplicated, block: B:73:0x020a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0221  */
    /* JADX WARN: Code duplicated, block: B:82:0x022c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0234  */
    /* JADX WARN: Code duplicated, block: B:86:0x0248  */
    /* JADX WARN: Instruction removed from duplicated block: B:144:0x0335, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:152:0x040a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:188:0x04e2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:203:0x0551, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0076, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x01e1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0234, please report this as an issue */
    public static JSONObject Il(Context context, int i, int i2, long j, long j2, JSONObject jSONObject, List list, boolean z, List list2, String str, List list3) throws JSONException {
        StringBuilder sb;
        String str2;
        String string;
        String str3;
        JSONObject jSONObjectPut;
        String str4;
        JSONObject jSONObjectPut2;
        boolean z2;
        String str5;
        String str6;
        double d;
        double dMax;
        List list4;
        double dMax2;
        C0036s0 c0036s0;
        ListIterator listIterator;
        Object obj;
        String str7;
        Object objPrevious;
        C0011f0 c0011f0Il;
        C0036s0 c0036s1;
        Object obj2;
        Double dLlIlIl;
        String str8;
        double d2;
        List list5;
        Pattern patternCompile;
        ListIterator listIterator2;
        Object objPrevious2;
        String str9;
        String str10;
        List list6;
        Pattern patternCompile2;
        ListIterator listIterator3;
        Object obj3;
        String str11;
        int i3;
        String str12;
        JSONObject jSONObject2;
        C0050z0 c0050z0;
        h1 h1VarLI;
        String str13;
        String strOO0OO0;
        String str14;
        String strConcat;
        boolean z3;
        Process processIlIl;
        ArrayList arrayList;
        boolean zLIllIl;
        String strOOlIO0;
        boolean z4;
        String str15;
        String str16;
        String strOOlIO1;
        boolean z5;
        AbstractC0000a.OO0(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i4 = i - 128;
        Integer numValueOf = Integer.valueOf(i4);
        if (1 > i4 || i4 >= 65) {
            numValueOf = null;
        }
        if (i != 126 && i != 127) {
            if (i == 134) {
                string = "Lõi bot dừng với SIGABRT (6); cần thông báo runtime hoặc tombstone";
            } else if (i == 137) {
                string = "Tiến trình dừng với mã 137 (thường do SIGKILL 9); chưa xác định ai gửi lệnh kill";
            } else if (i != 139) {
                sb = new StringBuilder("Lõi bot thoát bất thường (code=");
                sb.append(i);
                str2 = "); chưa xác định nguyên nhân";
            } else {
                string = "Lõi bot dừng với SIGSEGV (11); cần stack trace để xác định vị trí lỗi";
            }
            JSONObject jSONObjectPut3 = new JSONObject().put("source", "android_process_monitor");
            if (i == 137) {
                str3 = "native_sigkill_unknown";
            } else {
                str3 = "native_exit_" + i;
            }
            jSONObjectPut = jSONObjectPut3.put("cause_code", str3).put("certainty", "unknown").put("summary", string).put("next_step", "Đối chiếu bằng chứng kill/crash và bộ nhớ trước khi dừng; mã thoát không đủ để kết luận thiếu RAM.");
            JSONObject jSONObjectPut4 = new JSONObject().put("exit_code", i).put("native_pid", i2).put("started_at_ms", j).put("exited_at_ms", jCurrentTimeMillis).put("run_duration_s", (SystemClock.uptimeMillis() - j2) / ((long) 1000));
            if (z) {
                str4 = "pc_bridge";
            } else {
                str4 = "root";
            }
            jSONObjectPut2 = jSONObjectPut4.put("edition", str4).put("after_exit", O0(context, -1, null));
            if (numValueOf != null) {
                jSONObjectPut2.put("signal_number", numValueOf.intValue());
            }
            if (jSONObject != null) {
                jSONObjectPut2.put("last_sample_before_exit", jSONObject);
            }
            if (!list.isEmpty()) {
                strOOlIO1 = O0Il.OOlIO0(list, "\n", null, null, null, 62);
                JSONObject jSONObjectPut5 = jSONObjectPut2.put("native_stderr", X0.IIlO0lI(strOOlIO1, 1800));
                if (strOOlIO1.length() > 1800) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                jSONObjectPut5.put("native_stderr_truncated", z5);
            }
            if (!list3.isEmpty()) {
                jSONObjectPut2.put("core_stage_attempts", X0.lI0OlIl(O0Il.OOlIO0(list3, " ; ", null, null, null, 62), 900));
            }
            if (!list2.isEmpty()) {
                strOOlIO0 = O0Il.OOlIO0(list2, "\n", null, null, null, 62);
                JSONObject jSONObjectPut6 = jSONObjectPut2.put("native_crash_head", X0.lI0OlIl(strOOlIO0, 4000));
                if (strOOlIO0.length() > 4000) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jSONObjectPut6.put("native_crash_head_truncated", z4);
                str15 = (String) O0Il.IIllO0(list2);
                AbstractC0000a.OO0(str15, "header");
                if (i == 2) {
                    str16 = null;
                } else if (f1.O0IlO0(str15, "panic:", false)) {
                    str16 = "native_go_panic";
                } else if (f1.O0IlO0(str15, "fatal error:", false)) {
                    str16 = "native_go_fatal";
                } else {
                    str16 = null;
                }
                if (str16 != null) {
                    jSONObjectPut.put("cause_code", str16).put("certainty", "confirmed").put("summary", "Go runtime: ".concat(X0.lI0OlIl((String) O0Il.IIllO0(list2), 600))).put("next_step", "Dùng stack trace và mã SHA-256 của lõi trong báo cáo thiết bị để xác định hàm và dòng gây lỗi.");
                }
            }
            z2 = !z;
            if (z2) {
                c0050z0 = C0050z0.Il;
                h1VarLI = C0050z0.lI();
                if (h1VarLI == null) {
                    str13 = "";
                } else {
                    str13 = h1VarLI.Il + " (" + h1VarLI.lI.Il + ")";
                }
                if (str13.length() <= 0) {
                    str13 = null;
                }
                if (str13 != null) {
                    jSONObjectPut2.put("su_profile", str13);
                }
                if (i2 <= 0 && (i == 126 || i == 127)) {
                    if (!f1.lIlIO0(str)) {
                        List list7 = H0.llII;
                        strOO0OO0 = AbstractC0000a.OO0OO0(AbstractC0000a.lIlIlI(str));
                    } else {
                        strOO0OO0 = "";
                    }
                    if (strOO0OO0.length() > 0) {
                        str14 = "ls -ld " + strOO0OO0 + " 2>&1; ";
                    } else {
                        str14 = "";
                    }
                    try {
                        processIlIl = c0050z0.IlIl("id 2>&1; echo \"SE=$(getenforce 2>&1)\"; " + str14 + "ls -ld /data/local/tmp 2>&1; ls -l /system/bin/linker64 2>&1", true, false);
                        arrayList = new ArrayList();
                        k1 k1VarIIlO0l = AbstractC0000a.IIlO0l(false, "goat-exec-probe", new llIlIlI(processIlIl, arrayList, 6), 21);
                        try {
                            zLIllIl = AbstractC0000a.lIllIl(processIlIl, 1200L, TimeUnit.MILLISECONDS);
                        } catch (Exception unused) {
                            zLIllIl = false;
                        }
                        if (!zLIllIl) {
                            try {
                                AbstractC0000a.lI0O(processIlIl);
                            } catch (Exception unused2) {
                            }
                        }
                        try {
                            k1VarIIlO0l.join(150L);
                        } catch (Exception unused3) {
                        }
                        synchronized (arrayList) {
                            strConcat = X0.lI0OlIl(O0Il.OOlIO0(arrayList, "\n", null, null, null, 62), 900);
                        }
                    } catch (Exception e) {
                        strConcat = "unavailable:".concat(e.getClass().getSimpleName());
                    }
                    if (strConcat.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        strConcat = null;
                    }
                    if (strConcat != null) {
                        jSONObjectPut2.put("core_exec_probe", strConcat);
                    }
                }
            }
            if (i2 <= 0 || (!(i == 126 || i == 127) || list.isEmpty())) {
                str5 = null;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                        if (X0.IlIlII(lowerCase, "inaccessible or not found", false) || X0.IlIlII(lowerCase, "not found", false) || X0.IlIlII(lowerCase, "no such file", false) || X0.IlIlII(lowerCase, "can't execute", false) || X0.IlIlII(lowerCase, "cannot execute", false) || X0.IlIlII(lowerCase, "permission denied", false) || X0.IlIlII(lowerCase, "cannot link executable", false)) {
                            str5 = "native_exec_inaccessible";
                        }
                    } else {
                        str5 = null;
                    }
                }
            }
            if (str5 != null) {
                jSONObjectPut.put("cause_code", str5).put("certainty", "confirmed").put("summary", "Shell Root không thể truy cập/thực thi lõi bot (mã " + i + "; thường do SELinux, thiếu quyền +x hoặc lệch Mount Namespace)").put("next_step", "Kiểm tra Mount Namespace trong Magisk/KernelSU (tắt DenyList/Umount cho GOAT), không cài GOAT trong app nhân bản/không gian ảo, hoặc khởi động lại Cloud Phone sau khi bật Root.");
            }
            C0013g0 c0013g0OO = OO(i2, true, z2);
            C0013g0 c0013g0OO2 = OO(i2, false, z2);
            if (z2) {
                str6 = "root; latest 300 records, PID filtered";
            } else {
                str6 = "app UID only; system kill records may be inaccessible";
            }
            jSONObjectPut2.put("system_log_scope", str6);
            jSONObjectPut2.put("kernel_log_access", c0013g0OO.lI).put("system_log_access", c0013g0OO2.lI);
            jSONObjectPut2.put("matching_kernel_records", X0.lI0OlIl(O0Il.OOlIO0(c0013g0OO.Il, "\n", null, null, null, 62), 900));
            jSONObjectPut2.put("matching_system_records", X0.lI0OlIl(O0Il.OOlIO0(c0013g0OO2.Il, "\n", null, null, null, 62), 900));
            double dUptimeMillis = SystemClock.uptimeMillis() / 1000.0d;
            d = jCurrentTimeMillis / 1000.0d;
            dMax = Math.max(j / 1000.0d, d - 60.0d);
            list4 = c0013g0OO.Il;
            dMax2 = Math.max(j2 / 1000.0d, dUptimeMillis - ((double) 60));
            AbstractC0000a.OO0(list4, "lines");
            if (i2 <= 0) {
                str7 = null;
            } else {
                c0036s0 = new C0036s0("^\\[\\s*(\\d+(?:\\.\\d+)?)\\]\\s*(.*)$");
                String str17 = "(?i)(?:\\bkill(?:ed)? process\\s+" + i2 + "\\b|\\bkilling\\s+['\"][^'\"]+['\"]\\s*\\(" + i2 + "\\))";
                AbstractC0000a.OO0(str17, "pattern");
                Pattern patternCompile3 = Pattern.compile(str17);
                AbstractC0000a.O0O(patternCompile3, "compile(...)");
                listIterator = list4.listIterator(list4.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    ListIterator listIterator4 = listIterator;
                    c0011f0Il = C0036s0.Il(c0036s0, (String) objPrevious);
                    if (c0011f0Il != null) {
                        c0036s1 = c0036s0;
                        obj2 = objPrevious;
                        String str18 = (String) ((C0009e0) c0011f0Il.Il()).get(1);
                        dLlIlIl = str18 != null ? d1.llIlIl(str18) : null;
                        if (c0011f0Il != null) {
                            str8 = (String) ((C0009e0) c0011f0Il.Il()).get(2);
                        } else {
                            str8 = null;
                        }
                        if (str8 == null) {
                            str8 = "";
                        }
                        if (dLlIlIl == null && dLlIlIl.doubleValue() >= dMax2) {
                            d2 = dMax2;
                            if (dLlIlIl.doubleValue() <= ((double) 1) + dUptimeMillis && patternCompile3.matcher(str8).find() && (X0.IlIlII(str8, "lowmemorykiller", true) || X0.IlIlII(str8, "out of memory", true) || X0.IlIlII(str8, "total-vm", true))) {
                                obj = obj2;
                                break;
                            }
                        } else {
                            d2 = dMax2;
                        }
                        listIterator = listIterator4;
                        c0036s0 = c0036s1;
                        dMax2 = d2;
                    } else {
                        c0036s1 = c0036s0;
                        obj2 = objPrevious;
                    }
                    if (c0011f0Il != null) {
                        str8 = (String) ((C0009e0) c0011f0Il.Il()).get(2);
                    } else {
                        str8 = null;
                    }
                    if (str8 == null) {
                        str8 = "";
                    }
                    if (dLlIlIl == null) {
                        d2 = dMax2;
                    } else {
                        d2 = dMax2;
                    }
                    listIterator = listIterator4;
                    c0036s0 = c0036s1;
                    dMax2 = d2;
                }
                str7 = (String) obj;
            }
            list5 = c0013g0OO2.Il;
            AbstractC0000a.OO0(list5, "lines");
            if (i2 <= 0) {
                str9 = null;
            } else {
                String str19 = "(?<![0-9])" + i2 + "(?![0-9])";
                AbstractC0000a.OO0(str19, "pattern");
                patternCompile = Pattern.compile(str19);
                AbstractC0000a.O0O(patternCompile, "compile(...)");
                Pattern patternCompile4 = Pattern.compile("(?i)(?:lowmemorykiller|lmkd).*\\bkill(?:ing|ed)?\\b");
                AbstractC0000a.O0O(patternCompile4, "compile(...)");
                listIterator2 = list5.listIterator(list5.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        objPrevious2 = null;
                        break;
                    }
                    objPrevious2 = listIterator2.previous();
                    str10 = (String) objPrevious2;
                    if (lI(str10, dMax, d)) {
                        AbstractC0000a.OO0(str10, "input");
                        if (patternCompile.matcher(str10).find() && patternCompile4.matcher(str10).find()) {
                            break;
                        }
                    }
                }
                str9 = (String) objPrevious2;
            }
            list6 = c0013g0OO2.Il;
            AbstractC0000a.OO0(list6, "lines");
            if (i2 <= 0) {
                i3 = 137;
                str11 = null;
            } else {
                String str20 = "(?<![0-9])" + i2 + "(?![0-9])";
                AbstractC0000a.OO0(str20, "pattern");
                patternCompile2 = Pattern.compile(str20);
                AbstractC0000a.O0O(patternCompile2, "compile(...)");
                listIterator3 = list6.listIterator(list6.size());
                while (true) {
                    if (listIterator3.hasPrevious()) {
                        obj3 = null;
                        break;
                    }
                    Object objPrevious3 = listIterator3.previous();
                    str12 = (String) objPrevious3;
                    if (lI(str12, dMax, d)) {
                        AbstractC0000a.OO0(str12, "input");
                        if (patternCompile2.matcher(str12).find()) {
                            if (X0.IlIlII(str12, "phantom", true) && X0.IlIlII(str12, "kill", true)) {
                                obj3 = objPrevious3;
                                break;
                            }
                        }
                    }
                }
                str11 = (String) obj3;
                i3 = 137;
            }
            if (i == i3 || (str7 == null && str9 == null)) {
                jSONObject2 = 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x05bd: MOVE (r3v6 'jSONObject2' org.json.JSONObject) = (r15v4 org.json.JSONObject) in method: O0.i0.Il(android.content.Context, int, int, long, long, org.json.JSONObject, java.util.List, boolean, java.util.List, java.lang.String, java.util.List):org.json.JSONObject, file: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex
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
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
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
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v4 org.json.JSONObject
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1605
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: O0.AbstractC0017i0.Il(android.content.Context, int, int, long, long, org.json.JSONObject, java.util.List, boolean, java.util.List, java.lang.String, java.util.List):org.json.JSONObject");
            }

            public static JSONObject O0(Context context, int i, JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2;
                AbstractC0000a.OO0(context, "context");
                JSONObject jSONObjectPut = new JSONObject().put("captured_at_ms", System.currentTimeMillis());
                try {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    Object systemService = context.getSystemService("activity");
                    AbstractC0000a.lII(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    jSONObjectPut.put("android_total_ram_bytes", memoryInfo.totalMem).put("android_available_ram_bytes", memoryInfo.availMem).put("android_low_memory", memoryInfo.lowMemory).put("android_low_memory_threshold_bytes", memoryInfo.threshold);
                } catch (Exception e) {
                    jSONObjectPut.put("memory_read_error", e.getClass().getSimpleName());
                }
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/meminfo")), llO0.Il), 8192);
                    try {
                        LinkedHashMap linkedHashMapLl = ll(AbstractC0000a.llIIl(bufferedReader));
                        AbstractC0000a.IIll(bufferedReader, null);
                        if (!linkedHashMapLl.isEmpty()) {
                            jSONObject2 = new JSONObject();
                            for (Map.Entry entry : linkedHashMapLl.entrySet()) {
                                jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
                            }
                        } else {
                            jSONObject2 = null;
                        }
                        if (jSONObject2 != null) {
                            jSONObjectPut.put("proc_meminfo", jSONObject2);
                        }
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/self/status")), llO0.Il), 8192);
                            try {
                                for (String str : AbstractC0000a.llIIl(bufferedReader2)) {
                                    if (f1.O0IlO0(str, "VmRSS:", false)) {
                                        jSONObjectPut.put("svc_vm_rss", X0.llO0IlI(X0.O0O0O0O(str, ':')).toString());
                                    }
                                }
                                AbstractC0000a.IIll(bufferedReader2, null);
                                jSONObjectPut.put("svc_oom_score_adj", X0.llO0IlI(O0O0OO.lIlIO0(new File("/proc/self/oom_score_adj"), llO0.Il)).toString());
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC0000a.IIll(bufferedReader2, th);
                                    throw th2;
                                }
                            }
                        } catch (Exception unused) {
                        }
                        if (i > 0) {
                            try {
                                Set setO0O0O0 = AbstractC0000a.O0O0O0("VmRSS", "VmHWM", "VmSize", "Threads");
                                BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/" + i + "/status")), llO0.Il), 8192);
                                try {
                                    for (String str2 : AbstractC0000a.llIIl(bufferedReader3)) {
                                        String strIlO0IlI = X0.IlO0IlI(str2, ':');
                                        if (setO0O0O0.contains(strIlO0IlI)) {
                                            jSONObjectPut.put(strIlO0IlI, X0.llO0IlI(X0.O0O0O0O(str2, ':')).toString());
                                        }
                                    }
                                    AbstractC0000a.IIll(bufferedReader3, null);
                                    jSONObjectPut.put("oom_score_adj", X0.llO0IlI(O0O0OO.lIlIO0(new File("/proc/" + i + "/oom_score_adj"), llO0.Il)).toString());
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        AbstractC0000a.IIll(bufferedReader3, th3);
                                        throw th4;
                                    }
                                }
                            } catch (Exception e2) {
                                jSONObjectPut.put("native_proc_read_error", e2.getClass().getSimpleName());
                            }
                        }
                        AbstractC0000a.Ill(jSONObjectPut);
                        II(jSONObjectPut, jSONObject);
                        return jSONObjectPut;
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            AbstractC0000a.IIll(bufferedReader, th5);
                            throw th6;
                        }
                    }
                } catch (Exception unused2) {
                }
            }

            public static C0013g0 OO(int i, boolean z, boolean z2) {
                Process processStart;
                String str;
                C0013g0 c0013g0;
                boolean zLIllIl = false;
                ArrayList arrayList = new ArrayList();
                C0036s0 c0036s0 = new C0036s0(false);
                c0036s0.lI = "";
                try {
                    if (z2) {
                        C0050z0 c0050z0 = C0050z0.Il;
                        processStart = C0050z0.Il.IlIl(z ? "dmesg | tail -n 300" : "logcat -b events -b system -d -v epoch -t 300", (4 & 2) != 0, true);
                    } else {
                        if (z) {
                            return new C0013g0(lIllIl.Il, "unavailable_without_root");
                        }
                        processStart = new ProcessBuilder("logcat", "-b", "events", "-b", "system", "-d", "-v", "epoch", "-t", "300").redirectErrorStream(true).start();
                    }
                    Process process = processStart;
                    k1 k1VarIIlO0l = AbstractC0000a.IIlO0l(false, "goat-exit-evidence", new C0015h0(process, arrayList, c0036s0, i, new C0036s0("(?<![0-9])" + i + "(?![0-9])"), new C0036s0("(?i)kill|lowmemory|lmkd|out of memory|fatal|crash|am_proc_died|am_kill|phantom")), 21);
                    try {
                        AbstractC0000a.Ill(process);
                        zLIllIl = AbstractC0000a.lIllIl(process, 1200L, TimeUnit.MILLISECONDS);
                    } catch (Exception unused) {
                    }
                    if (!zLIllIl) {
                        try {
                            AbstractC0000a.Ill(process);
                            AbstractC0000a.lI0O(process);
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        k1VarIIlO0l.join(150L);
                    } catch (Exception unused3) {
                    }
                    if (zLIllIl) {
                        try {
                            str = "exit=" + process.exitValue();
                        } catch (Exception unused4) {
                            str = "unavailable";
                        }
                    } else {
                        str = "timeout";
                    }
                    synchronized (arrayList) {
                        try {
                            List listOO0O0O = O0Il.OO0O0O(arrayList);
                            if (((CharSequence) c0036s0.lI).length() > 0) {
                                str = (String) c0036s0.lI;
                            }
                            c0013g0 = new C0013g0(listOO0O0O, str);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return c0013g0;
                } catch (Exception e) {
                    return new C0013g0(lIllIl.Il, "unavailable: ".concat(e.getClass().getSimpleName()));
                }
            }

            public static boolean lI(String str, double d, double d2) {
                C0011f0 c0011f0Il;
                Double dLlIlIl;
                if (d <= 0.0d || d2 <= 0.0d || (c0011f0Il = C0036s0.Il(lI, str)) == null || (dLlIlIl = d1.llIlIl((String) ((C0009e0) c0011f0Il.Il()).get(1))) == null) {
                    return true;
                }
                double dDoubleValue = dLlIlIl.doubleValue();
                return dDoubleValue >= d && dDoubleValue <= d2 + 5.0d;
            }

            public static LinkedHashMap ll(N0 n0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = n0.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    String string = X0.llO0IlI(X0.IlO0IlI(str, ':')).toString();
                    if (Il.contains(string)) {
                        linkedHashMap.put(string, X0.llO0IlI(X0.O0O0O0O(str, ':')).toString());
                    }
                }
                return linkedHashMap;
            }
        }
