package O0;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lI0O {
    public final /* synthetic */ int Il;
    public static final Object lI = new Object();
    public static final lI0O II = new lI0O(1);

    public /* synthetic */ lI0O(int i) {
        this.Il = i;
    }

    public static IIO0 II(Context context) {
        long j;
        long jOptLong;
        File file = new File(context.getFilesDir(), "goat_state_v2.json");
        int i = 8191;
        String str = null;
        boolean z = false;
        if (!file.isFile()) {
            return new IIO0(i, str, z);
        }
        try {
            JSONObject jSONObject = new JSONObject(O0O0OO.lIlIO0(file, llO0.Il));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("daily_schedule") : null;
            boolean zOptBoolean = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("enabled", false) : false;
            int iLIll = AbstractC0000a.lIll(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("hour", 8) : 8, 0, 23);
            int iLIll2 = AbstractC0000a.lIll(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("minute", 0) : 0, 0, 59);
            long jLlII = AbstractC0000a.llII(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optLong("next_trigger_at_ms", 0L) : 0L, 0L);
            long jLlII2 = AbstractC0000a.llII(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optLong("last_triggered_at_ms", 0L) : 0L, 0L);
            String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("last_triggered_slot_key", "") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            IlO0l ilO0l = new IlO0l(zOptBoolean, iLIll, iLIll2, jLlII, jLlII2, strOptString);
            lI0O li0o = lIll.Il;
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.optString("mode", "career");
            }
            li0o.getClass();
            lIll lill = lIll.lI;
            int iLIll3 = AbstractC0000a.lIll(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("matches", 10) : 10, 1, 100);
            int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("rotation", -1) : -1;
            boolean zOptBoolean2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("dry_run", false) : false;
            boolean zOptBoolean3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("bubble_enabled", true) : true;
            String strOptString2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("transfer_search", "") : null;
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            lIlI lili = new lIlI(lill, iLIll3, iOptInt, zOptBoolean2, zOptBoolean3, ilO0l, X0.llO0IlI(strOptString2).toString());
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("stats");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONArray("history") : null;
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject4 != null) {
                        int iOptInt2 = jSONObjectOptJSONObject4.optInt("match", i2 + 1);
                        String strOptString3 = jSONObjectOptJSONObject4.optString("mode", "Career");
                        AbstractC0000a.O0O(strOptString3, "optString(...)");
                        arrayList.add(new C0005c0(iOptInt2, jSONObjectOptJSONObject4.optInt("our", 0), jSONObjectOptJSONObject4.optInt("opp", 0), strOptString3));
                    }
                }
            }
            int iOptInt3 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("played", 0) : 0;
            int iOptInt4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("wins", 0) : 0;
            int iOptInt5 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("draws", 0) : 0;
            int iOptInt6 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("losses", 0) : 0;
            int iOptInt7 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("coins", 0) : 0;
            int iOptInt8 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("gems", 0) : 0;
            int iOptInt9 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("coins_earned", 0) : 0;
            int iOptInt10 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("gems_earned", 0) : 0;
            String strOptString4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("stats_day_key", "") : null;
            String str2 = strOptString4 == null ? "" : strOptString4;
            int iOptInt11 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("yesterday_played", 0) : 0;
            int i3 = iOptInt11 < 0 ? 0 : iOptInt11;
            int iOptInt12 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optInt("daily_limit", 240) : 240;
            int i4 = iOptInt12 < 1 ? 1 : iOptInt12;
            if (jSONObjectOptJSONObject3 != null) {
                j = 0;
                jOptLong = jSONObjectOptJSONObject3.optLong("last_local_result_at_ms", 0L);
            } else {
                j = 0;
                jOptLong = 0;
            }
            C0007d0 c0007d0 = new C0007d0(iOptInt3, iOptInt4, iOptInt5, iOptInt6, iOptInt7, iOptInt8, iOptInt9, iOptInt10, arrayList, str2, i3, i4, AbstractC0000a.llII(jOptLong, j));
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("logs");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i5 = 0; i5 < length2; i5++) {
                    String strOptString5 = jSONArrayOptJSONArray2.optString(i5, "");
                    AbstractC0000a.Ill(strOptString5);
                    if (strOptString5.length() > 0) {
                        arrayList2.add(strOptString5);
                    }
                }
            }
            boolean zOptBoolean4 = jSONObject.optBoolean("running", false);
            boolean zOptBoolean5 = jSONObject.optBoolean("paused", false);
            boolean zOptBoolean6 = jSONObject.optBoolean("busy", false);
            int iOptInt13 = jSONObject.optInt("current_match", 0);
            int iOptInt14 = jSONObject.optInt("total_matches", 0);
            int iOptInt15 = jSONObject.optInt("completed_matches", 0);
            int iOptInt16 = jSONObject.optInt("session_target", 0);
            String strOptString6 = jSONObject.optString("status", "Sẵn sàng");
            AbstractC0000a.O0O(strOptString6, "optString(...)");
            String strOptString7 = jSONObject.optString("license_invalidated_reason", "");
            AbstractC0000a.O0O(strOptString7, "optString(...)");
            String strOptString8 = jSONObject.optString("license_notice_reason", "");
            AbstractC0000a.O0O(strOptString8, "optString(...)");
            IIO0 iio0 = new IIO0(zOptBoolean4, zOptBoolean5, zOptBoolean6, iOptInt13, iOptInt14, iOptInt15, iOptInt16, strOptString6, strOptString7, strOptString8, lili, c0007d0, arrayList2);
            IIO0 iio0Il = lIlIlI.Il(iio0);
            if (iio0Il.equals(iio0)) {
                return iio0Il;
            }
            ll(context, iio0Il);
            return iio0Il;
        } catch (Exception unused) {
            return new IIO0(8191, null, z);
        }
    }

    public static void Il(Context context, String str) {
        AbstractC0000a.OO0(context, "context");
        AbstractC0000a.OO0(str, "line");
        O0(context, false, new O0O0(str, 0));
    }

    public static IIO0 IlI(Context context, int i, int i2) {
        AbstractC0000a.OO0(context, "context");
        return O0(context, true, new IlO0(i, i2, null, null));
    }

    public static IIO0 O0(Context context, boolean z, IIlO0I iIlO0I) {
        RandomAccessFile randomAccessFile;
        IIO0 iio0Il;
        boolean z2;
        AbstractC0000a.OO0(context, "context");
        AbstractC0000a.OO0(iIlO0I, "transform");
        synchronized (lI) {
            FileLock fileLockLock = null;
            try {
                randomAccessFile = new RandomAccessFile(new File(context.getFilesDir(), "goat_state_v2.lock"), "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                randomAccessFile = null;
            }
            try {
                TimeZone timeZone = lIlIlI.Il;
                IIO0 iio0Il2 = lIlIlI.Il(II(context));
                iio0Il = lIlIlI.Il((IIO0) iIlO0I.lI(iio0Il2));
                if (iio0Il.equals(iio0Il2)) {
                    z2 = false;
                } else {
                    ll(context, iio0Il);
                    z2 = true;
                }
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
        if (z && z2) {
            Intent intentPutExtra = new Intent("com.goat.app.ACTION_STATE_UPDATED").setPackage(context.getPackageName()).putExtra("sender_pid", Process.myPid());
            AbstractC0000a.O0O(intentPutExtra, "putExtra(...)");
            context.sendBroadcast(intentPutExtra);
        }
        return iio0Il;
    }

    public static IIO0 lI(Context context) {
        RandomAccessFile randomAccessFile;
        IIO0 iio0II;
        AbstractC0000a.OO0(context, "context");
        synchronized (lI) {
            FileLock fileLockLock = null;
            try {
                randomAccessFile = new RandomAccessFile(new File(context.getFilesDir(), "goat_state_v2.lock"), "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                randomAccessFile = null;
            }
            try {
                iio0II = II(context);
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
        return iio0II;
    }

    public static void ll(Context context, IIO0 iio0) {
        try {
            lIlI lili = iio0.Ill;
            C0007d0 c0007d0Il = iio0.lII;
            IlO0l ilO0lII = lili.OO.II();
            JSONObject jSONObjectPut = new JSONObject().put("enabled", ilO0lII.Il).put("hour", ilO0lII.lI).put("minute", ilO0lII.II).put("next_trigger_at_ms", AbstractC0000a.llII(ilO0lII.ll, 0L)).put("last_triggered_at_ms", AbstractC0000a.llII(ilO0lII.f17O0, 0L)).put("last_triggered_slot_key", ilO0lII.OO);
            JSONObject jSONObject = new JSONObject();
            lili.Il.getClass();
            JSONObject jSONObjectPut2 = jSONObject.put("mode", "career").put("matches", AbstractC0000a.lIll(lili.lI, 1, 100)).put("rotation", lili.II).put("dry_run", lili.ll).put("bubble_enabled", lili.f49O0).put("daily_schedule", jSONObjectPut).put("transfer_search", X0.llO0IlI(lili.IlI).toString());
            JSONArray jSONArray = new JSONArray();
            for (C0005c0 c0005c0 : O0Il.llIIlI(c0007d0Il.IIl, 50)) {
                jSONArray.put(new JSONObject().put("match", c0005c0.Il).put("mode", c0005c0.lI).put("our", c0005c0.II).put("opp", c0005c0.ll));
            }
            if (c0007d0Il.llI.length() <= 0) {
                c0007d0Il = C0007d0.Il(c0007d0Il, 0, 0, 0, 0, 0, 0, 0, 0, null, lIlIlI.lI(3, 0L), 0, 0, 0L, 7679);
            }
            JSONObject jSONObjectPut3 = new JSONObject().put("played", c0007d0Il.Il).put("wins", c0007d0Il.lI).put("draws", c0007d0Il.II).put("losses", c0007d0Il.ll).put("coins", c0007d0Il.f39O0).put("gems", c0007d0Il.OO).put("coins_earned", c0007d0Il.IlI).put("gems_earned", c0007d0Il.lIl).put("stats_day_key", c0007d0Il.llI);
            int i = c0007d0Il.Ill;
            if (i < 0) {
                i = 0;
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("yesterday_played", i);
            int i2 = c0007d0Il.lII;
            if (i2 < 1) {
                i2 = 1;
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("daily_limit", i2).put("last_local_result_at_ms", AbstractC0000a.llII(c0007d0Il.O0O, 0L)).put("history", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = O0Il.O0O0OO(iio0.O0O, 40).iterator();
            while (it.hasNext()) {
                jSONArray2.put((String) it.next());
            }
            JSONObject jSONObjectPut6 = new JSONObject().put("running", iio0.Il).put("paused", iio0.lI).put("busy", iio0.II).put("current_match", iio0.ll).put("total_matches", iio0.f11O0).put("completed_matches", iio0.OO).put("session_target", iio0.IlI).put("status", iio0.lIl).put("license_invalidated_reason", iio0.IIl).put("license_notice_reason", iio0.llI).put("config", jSONObjectPut2).put("stats", jSONObjectPut5).put("logs", jSONArray2);
            File file = new File(context.getFilesDir(), "goat_state_v2.json");
            File file2 = new File(context.getFilesDir(), "goat_state_v2.json." + Process.myPid() + ".tmp");
            String string = jSONObjectPut6.toString();
            AbstractC0000a.O0O(string, "toString(...)");
            Charset charset = llO0.Il;
            O0O0OO.llIIO0(file2, string, charset);
            if (file2.renameTo(file)) {
                return;
            }
            String string2 = jSONObjectPut6.toString();
            AbstractC0000a.O0O(string2, "toString(...)");
            O0O0OO.llIIO0(file, string2, charset);
            file2.delete();
        } catch (Exception unused) {
        }
    }

    public String toString() {
        switch (this.Il) {
            case 1:
                return "kotlin.Unit";
            default:
                return super.toString();
        }
    }
}
