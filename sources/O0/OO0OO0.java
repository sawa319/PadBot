package O0;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class OO0OO0 {
    public static final C0036s0 IlI = new C0036s0("DLS-(?:[A-Fa-f0-9]{6}-){3}[A-Fa-f0-9]{6}");
    public static volatile OO0OO0 lIl;
    public final IlO0Il II;
    public final String Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final JSONObject f28O0;
    public volatile String OO;
    public final File lI;
    public long ll;

    public OO0OO0(Context context) {
        AbstractC0000a.OO0(context, "context");
        String string = UUID.randomUUID().toString();
        AbstractC0000a.O0O(string, "toString(...)");
        this.Il = string;
        File file = new File(context.getFilesDir(), "diagnostics/sessions");
        this.lI = file;
        this.II = new IlO0Il(new File(file, string.concat(".jsonl")));
        this.f28O0 = new JSONObject().put("run_id", string);
        this.OO = "";
        file.mkdirs();
        lIl = this;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                AbstractC0000a.Ill(file2);
                if (O0O0OO.O0O0Il(file2).equals("jsonl")) {
                    if (!AbstractC0000a.lI(file2.getName(), this.Il + ".jsonl")) {
                        arrayList.add(file2);
                    }
                }
            }
            for (File file3 : O0Il.lIlIO0(O0Il.IIllIl(arrayList, new O0O0O0(0)), 3)) {
                file3.delete();
                new File(this.lI, file3.getName() + ".previous").delete();
                new File(this.lI, O0O0OO.OO0OlI(file3).concat(".meta.json")).delete();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009b A[Catch: all -> 0x0081, Exception -> 0x0084, TRY_LEAVE, TryCatch #3 {Exception -> 0x0084, blocks: (B:5:0x000d, B:12:0x0078, B:25:0x009b, B:28:0x00e4, B:31:0x0108, B:32:0x0113, B:36:0x0117, B:37:0x011a, B:19:0x0087, B:22:0x0091), top: B:48:0x000d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0107  */
    /* JADX WARN: Code duplicated, block: B:31:0x0108 A[Catch: all -> 0x0081, Exception -> 0x0084, TryCatch #3 {Exception -> 0x0084, blocks: (B:5:0x000d, B:12:0x0078, B:25:0x009b, B:28:0x00e4, B:31:0x0108, B:32:0x0113, B:36:0x0117, B:37:0x011a, B:19:0x0087, B:22:0x0091), top: B:48:0x000d, outer: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x009b, please report this as an issue */
    public final synchronized void II(String str, JSONObject jSONObject, boolean z) {
        File file;
        FileOutputStream fileOutputStream;
        try {
            AbstractC0000a.OO0(str, "stage");
            AbstractC0000a.OO0(jSONObject, "data");
            try {
                JSONObject jSONObjectPut = new JSONObject().put("run_id", this.Il);
                long j = this.ll + 1;
                this.ll = j;
                JSONObject jSONObjectPut2 = jSONObjectPut.put("seq", j).put("recorded_at_ms", System.currentTimeMillis()).put("elapsed_realtime_ms", SystemClock.elapsedRealtime()).put("app_pid", Process.myPid()).put("stage", str).put("data", AbstractC0000a.llO0I(jSONObject));
                IlO0Il ilO0Il = this.II;
                String string = jSONObjectPut2.toString();
                AbstractC0000a.O0O(string, "toString(...)");
                ilO0Il.Il(string, z);
                int iHashCode = str.hashCode();
                if (iHashCode != -1964612146) {
                    if (iHashCode != 189114493) {
                        if (iHashCode == 865071586 && str.equals("launch_requested")) {
                            this.f28O0.put(str, AbstractC0000a.llO0I(jSONObject));
                            file = new File(this.lI, this.Il + ".meta.tmp");
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                String string2 = this.f28O0.toString();
                                AbstractC0000a.O0O(string2, "toString(...)");
                                byte[] bytes = string2.getBytes(llO0.Il);
                                AbstractC0000a.O0O(bytes, "getBytes(...)");
                                fileOutputStream.write(bytes);
                                fileOutputStream.getFD().sync();
                                AbstractC0000a.IIll(fileOutputStream, null);
                                if (!file.renameTo(new File(this.lI, this.Il + ".meta.json"))) {
                                    throw new IllegalStateException("Cannot save session build metadata".toString());
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC0000a.IIll(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        }
                    } else if (str.equals("native_panic_header")) {
                        this.f28O0.put(str, AbstractC0000a.llO0I(jSONObject));
                        file = new File(this.lI, this.Il + ".meta.tmp");
                        fileOutputStream = new FileOutputStream(file);
                        String string3 = this.f28O0.toString();
                        AbstractC0000a.O0O(string3, "toString(...)");
                        byte[] bytes2 = string3.getBytes(llO0.Il);
                        AbstractC0000a.O0O(bytes2, "getBytes(...)");
                        fileOutputStream.write(bytes2);
                        fileOutputStream.getFD().sync();
                        AbstractC0000a.IIll(fileOutputStream, null);
                        if (!file.renameTo(new File(this.lI, this.Il + ".meta.json"))) {
                            throw new IllegalStateException("Cannot save session build metadata".toString());
                        }
                    }
                } else if (str.equals("core_build")) {
                    this.f28O0.put(str, AbstractC0000a.llO0I(jSONObject));
                    file = new File(this.lI, this.Il + ".meta.tmp");
                    fileOutputStream = new FileOutputStream(file);
                    String string4 = this.f28O0.toString();
                    AbstractC0000a.O0O(string4, "toString(...)");
                    byte[] bytes3 = string4.getBytes(llO0.Il);
                    AbstractC0000a.O0O(bytes3, "getBytes(...)");
                    fileOutputStream.write(bytes3);
                    fileOutputStream.getFD().sync();
                    AbstractC0000a.IIll(fileOutputStream, null);
                    if (!file.renameTo(new File(this.lI, this.Il + ".meta.json"))) {
                        throw new IllegalStateException("Cannot save session build metadata".toString());
                    }
                }
            } catch (Exception e) {
                this.OO = e.getClass().getSimpleName() + ": " + e.getMessage();
                Log.e("GoatDiagnostics", "Cannot persist " + str + " for run " + this.Il, e);
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void Il(String str, JSONObject jSONObject) throws JSONException {
        boolean z;
        String str2;
        if (f1.O0IlO0(str, "panic:", false) || f1.O0IlO0(str, "fatal error:", false)) {
            JSONObject jSONObjectPut = new JSONObject().put("header", X0.lI0OlIl(str, 24000));
            AbstractC0000a.O0O(jSONObjectPut, "put(...)");
            II("native_panic_header", jSONObjectPut, true);
        }
        if (jSONObject == null) {
            if (f1.O0IlO0(str, "{", false)) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            } else {
                jSONObject = null;
            }
        }
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("type");
            if (AbstractC0000a.lI(strOptString, "bubble_passthrough") || AbstractC0000a.lI(strOptString, "mem")) {
                return;
            }
            z = AbstractC0000a.lI(strOptString, "error") || AbstractC0000a.lI(strOptString, "incident") || AbstractC0000a.lI(strOptString, "done");
            str2 = "core_output";
        } else {
            jSONObject = new JSONObject().put("line", X0.lI0OlIl(str, 24000)).put("line_truncated", str.length() > 24000);
            AbstractC0000a.O0O(jSONObject, "put(...)");
            z = f1.O0IlO0(str, "panic:", false) || f1.O0IlO0(str, "fatal error:", false);
            str2 = "core_stderr";
        }
        II(str2, jSONObject, z);
    }

    public final void lI(String str, Throwable th) {
        String str2;
        AbstractC0000a.OO0(str, "stage");
        AbstractC0000a.OO0(th, "error");
        String strIlO0Il = AbstractC0000a.IlO0Il(th);
        if (strIlO0Il.length() > 24000) {
            str2 = X0.lI0OlIl(strIlO0Il, 12000) + "\n[stack middle omitted]\n" + X0.IIlO0lI(strIlO0Il, 12000);
        } else {
            str2 = strIlO0Il;
        }
        JSONObject jSONObjectPut = new JSONObject().put("exception_type", th.getClass().getName()).put("exception_message", th.getMessage()).put("stack_trace", str2).put("stack_truncated", strIlO0Il.length() > 24000);
        AbstractC0000a.O0O(jSONObjectPut, "put(...)");
        II(str, jSONObjectPut, true);
    }
}
