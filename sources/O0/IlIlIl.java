package O0;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.goat.app.DailyScheduleReceiver;
import com.goat.app.MainActivity;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IlIlIl {
    public static final IlIlIl Il = new IlIlIl();
    public static final Set lI = AbstractC0000a.O0O0O0("android.intent.action.BOOT_COMPLETED", "android.intent.action.MY_PACKAGE_REPLACED", "android.intent.action.TIME_SET", "android.intent.action.TIMEZONE_CHANGED", "android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED", "android.intent.action.QUICKBOOT_POWERON", "com.htc.intent.action.QUICKBOOT_POWERON");

    public static boolean II(Context context) {
        AbstractC0000a.OO0(context, "context");
        if (Build.VERSION.SDK_INT < 31) {
            return true;
        }
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return false;
        }
        try {
            return alarmManager.canScheduleExactAlarms();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void Il(Context context, long j) {
        AbstractC0000a.OO0(context, "context");
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        PendingIntent pendingIntentLI = lI(context, j);
        try {
            alarmManager.cancel(pendingIntentLI);
        } catch (Exception unused) {
        }
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.addFlags(805306368);
        PendingIntent activity = PendingIntent.getActivity(context, 27071, intent, 201326592);
        if (II(context)) {
            try {
                try {
                    alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j, activity), pendingIntentLI);
                    return;
                } catch (SecurityException | Exception unused2) {
                    alarmManager.setExactAndAllowWhileIdle(0, j, pendingIntentLI);
                    return;
                }
            } catch (SecurityException | Exception unused3) {
            }
        }
        try {
            alarmManager.setAndAllowWhileIdle(0, j, pendingIntentLI);
        } catch (Exception unused4) {
        }
    }

    public static boolean IlI(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static long O0(IlIlIl ilIlIl, int i, int i2, long j, String str, int i3) {
        long jCurrentTimeMillis = (i3 & 4) != 0 ? System.currentTimeMillis() : j;
        TimeZone timeZone = TimeZone.getDefault();
        AbstractC0000a.O0O(timeZone, "getDefault(...)");
        ilIlIl.getClass();
        AbstractC0000a.OO0(str, "skipSlotKey");
        int iLIll = AbstractC0000a.lIll(i, 0, 23);
        int iLIll2 = AbstractC0000a.lIll(i2, 0, 59);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(jCurrentTimeMillis);
        calendar.set(11, iLIll);
        calendar.set(12, iLIll2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        for (int i4 = 0; i4 < 4 && (calendar.getTimeInMillis() <= jCurrentTimeMillis + 1000 || (str.length() > 0 && lIl(calendar.getTimeInMillis(), timeZone).equals(str))); i4++) {
            calendar.add(6, 1);
            calendar.set(11, iLIll);
            calendar.set(12, iLIll2);
            calendar.set(13, 0);
            calendar.set(14, 0);
        }
        return calendar.getTimeInMillis();
    }

    public static String OO(long j) {
        StringBuilder sb;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeZone timeZone = TimeZone.getDefault();
        AbstractC0000a.O0O(timeZone, "getDefault(...)");
        if (j <= 0) {
            return "Chưa đặt";
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTimeInMillis(jCurrentTimeMillis);
        Calendar calendar3 = Calendar.getInstance(timeZone);
        calendar3.setTimeInMillis(jCurrentTimeMillis);
        calendar3.add(6, 1);
        Calendar calendar4 = Calendar.getInstance(timeZone);
        calendar4.setTimeInMillis(jCurrentTimeMillis);
        calendar4.add(6, -1);
        Locale locale = Locale.US;
        String str = String.format(locale, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12))}, 2));
        String str2 = String.format(locale, "%02d/%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(2) + 1)}, 2));
        if (IlI(calendar, calendar2)) {
            sb = new StringBuilder("Hôm nay, ");
        } else {
            if (!IlI(calendar, calendar3)) {
                if (IlI(calendar, calendar4)) {
                    sb = new StringBuilder("Hôm qua, ");
                } else {
                    sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(", ");
                    sb.append(str);
                }
                return sb.toString();
            }
            sb = new StringBuilder("Ngày mai, ");
        }
        sb.append(str);
        sb.append(" (");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public static PendingIntent lI(Context context, long j) {
        Intent intentPutExtra = new Intent(context, (Class<?>) DailyScheduleReceiver.class).setAction("com.goat.app.ACTION_DAILY_ALARM").putExtra("trigger_at_ms", j);
        AbstractC0000a.O0O(intentPutExtra, "putExtra(...)");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 27070, intentPutExtra, 201326592);
        AbstractC0000a.O0O(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public static String lIl(long j, TimeZone timeZone) {
        AbstractC0000a.OO0(timeZone, "tz");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        return String.format(Locale.US, "%04d-%02d-%02d@%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12))}, 5));
    }

    public static void ll(Context context) {
        AbstractC0000a.OO0(context, "context");
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        try {
            alarmManager.cancel(lI(context, 0L));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    public final IlO0l IIl(Context context, long j, boolean z) {
        boolean z2;
        long j2;
        String str;
        boolean z3;
        int i;
        int i2;
        long jO0;
        AbstractC0000a.OO0(context, "context");
        IIO0 iio0LI = lI0O.lI(context);
        IlO0l ilO0lII = iio0LI.Ill.OO.II();
        if (f1.lIlIO0(iio0LI.IIl)) {
            C0016i c0016i = C0016i.Il;
            if (C0016i.O0O(context).Il) {
                z2 = f1.lIlIO0(C0016i.lII(context)) ^ true;
            }
        }
        boolean z4 = ilO0lII.Il;
        long j3 = ilO0lII.ll;
        if (z4 && z2) {
            jO0 = O0(this, ilO0lII.lI, ilO0lII.II, j, ilO0lII.OO, 8);
            Il(context, jO0);
            if (j3 != jO0) {
                lI0O.O0(context, z, new OOlIl(jO0));
            }
            j2 = 0;
            str = null;
            z3 = false;
            i = 0;
            i2 = 0;
        } else {
            ll(context);
            if (j3 != 0) {
                lI0O.O0(context, z, O0O.II);
            }
            j2 = 0;
            str = null;
            z3 = false;
            i = 0;
            i2 = 0;
            jO0 = 0;
        }
        return IlO0l.Il(ilO0lII, z3, i, i2, jO0, j2, str, 55);
    }
}
