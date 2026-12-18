package com.goat.app;

import O0.AbstractC0000a;
import O0.C0016i;
import O0.IIO0;
import O0.IIlO0;
import O0.IIlO0I;
import O0.Il;
import O0.IlIlIl;
import O0.IlO0l;
import O0.O0IlI;
import O0.f1;
import O0.j1;
import O0.lI0O;
import O0.lIlI;
import O0.llO0I;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class DailyScheduleReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z;
        IIlO0I il;
        PowerManager.WakeLock wakeLockNewWakeLock;
        AbstractC0000a.OO0(context, "context");
        IlIlIl ilIlIl = IlIlIl.Il;
        Context applicationContext = context.getApplicationContext();
        AbstractC0000a.O0O(applicationContext, "getApplicationContext(...)");
        if (AbstractC0000a.lI(intent != null ? intent.getAction() : null, "com.goat.app.ACTION_DAILY_ALARM")) {
            IIO0 iio0LI = lI0O.lI(applicationContext);
            lIlI lili = iio0LI.Ill;
            IlO0l ilO0lII = lili.OO.II();
            if (!ilO0lII.Il) {
                IlIlIl.ll(applicationContext);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long longExtra = intent.getLongExtra("trigger_at_ms", 0L);
            if (longExtra > 0 && jCurrentTimeMillis - longExtra > 7200000) {
                lI0O.Il(applicationContext, "[HẸN GIỜ] Bỏ qua lượt quá hạn (" + ilO0lII.lI() + ") sau khi máy ngủ đông — hẹn lại lượt kế tiếp");
                ilIlIl.IIl(applicationContext, jCurrentTimeMillis + 60000, true);
                return;
            }
            long j = (longExtra <= 0 || Math.abs(jCurrentTimeMillis - longExtra) > 43200000) ? jCurrentTimeMillis : longExtra;
            TimeZone timeZone = TimeZone.getDefault();
            AbstractC0000a.O0O(timeZone, "getDefault(...)");
            String strLIl = IlIlIl.lIl(j, timeZone);
            long jMax = Math.max(jCurrentTimeMillis, longExtra) + 60000;
            if (AbstractC0000a.lI(ilO0lII.OO, strLIl)) {
                ilIlIl.IIl(applicationContext, jMax, false);
                return;
            }
            C0016i c0016i = C0016i.Il;
            j1 j1VarO0O = C0016i.O0O(applicationContext);
            if ((!f1.lIlIO0(iio0LI.IIl)) || !j1VarO0O.Il || f1.lIlIO0(j1VarO0O.ll)) {
                z = true;
                boolean z2 = true;
                IlIlIl.ll(applicationContext);
                il = new Il(z2 ? 1 : 0, ilO0lII);
            } else {
                try {
                    Object systemService = applicationContext.getSystemService("power");
                    PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                    if (powerManager != null && (wakeLockNewWakeLock = powerManager.newWakeLock(1, "GOAT:DailyAlarmWakeLock")) != null) {
                        wakeLockNewWakeLock.setReferenceCounted(false);
                        wakeLockNewWakeLock.acquire(15000L);
                    }
                } catch (Exception unused) {
                }
                long jO0 = IlIlIl.O0(ilIlIl, ilO0lII.lI, ilO0lII.II, jMax, strLIl, 8);
                IlIlIl.Il(applicationContext, jO0);
                if (!iio0LI.Il && !iio0LI.II) {
                    try {
                        int i = GoatForegroundService.lI0O;
                        Intent intentPutExtra = AbstractC0000a.OO(applicationContext, "com.goat.app.ACTION_START_SCHEDULED_BOT", lili).putExtra("root_preverified", false);
                        AbstractC0000a.O0O(intentPutExtra, "putExtra(...)");
                        if (Build.VERSION.SDK_INT >= 26) {
                            applicationContext.startForegroundService(intentPutExtra);
                        } else {
                            applicationContext.startService(intentPutExtra);
                        }
                        lI0O.O0(applicationContext, true, new llO0I(jO0, jCurrentTimeMillis, strLIl));
                        return;
                    } catch (Exception e) {
                        lI0O.O0(applicationContext, true, new O0IlI(jO0, strLIl, e));
                        return;
                    }
                }
                z = true;
                il = new IIlO0(jO0, strLIl);
            }
            lI0O.O0(applicationContext, z, il);
        }
    }
}
