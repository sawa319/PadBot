package O0;

import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lIlIlI {
    public static final TimeZone Il;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("Asia/Ho_Chi_Minh");
        AbstractC0000a.O0O(timeZone, "getTimeZone(...)");
        Il = timeZone;
    }

    public static String II(Calendar calendar) {
        return String.format(Locale.US, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))}, 3));
    }

    public static IIO0 Il(IIO0 iio0) {
        C0007d0 c0007d0;
        String str;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        int i4;
        int i5;
        String str2;
        String str3;
        lIlI lili;
        List list;
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC0000a.OO0(iio0, "st");
        String strLI = lI(2, jCurrentTimeMillis);
        C0007d0 c0007d1 = iio0.lII;
        String str4 = c0007d1.llI;
        if (str4.length() == 0) {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            list = null;
            c0007d0 = C0007d0.Il(c0007d1, 0, 0, 0, 0, 0, 0, 0, 0, null, strLI, 0, 0, 0L, 7679);
            str = null;
            i = 6143;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            str2 = null;
            str3 = null;
            lili = null;
        } else {
            if (str4.equals(strLI)) {
                return iio0;
            }
            Calendar calendar = Calendar.getInstance(Il);
            calendar.setTimeInMillis(jCurrentTimeMillis);
            if (calendar.get(11) < 7) {
                calendar.add(6, -1);
            }
            calendar.add(6, -1);
            int i6 = str4.equals(II(calendar)) ? c0007d1.Il : 0;
            boolean z4 = (iio0.Il || iio0.II) ? false : true;
            int i7 = z4 ? 0 : iio0.ll;
            int i8 = z4 ? 0 : iio0.f11O0;
            int i9 = z4 ? 0 : iio0.OO;
            int i10 = z4 ? 0 : iio0.IlI;
            int i11 = c0007d1.lII;
            c0007d0 = new C0007d0(i6, i11 >= 1 ? i11 : 1, 4607, strLI);
            str = null;
            i = 6023;
            z = false;
            z2 = false;
            z3 = false;
            i2 = i7;
            i3 = i8;
            i4 = i9;
            i5 = i10;
            str2 = null;
            str3 = null;
            lili = null;
            list = null;
        }
        return IIO0.Il(iio0, z, z2, z3, i2, i3, i4, i5, str2, str3, str, lili, c0007d0, list, i);
    }

    public static String lI(int i, long j) {
        if ((i & 1) != 0) {
            j = System.currentTimeMillis();
        }
        TimeZone timeZone = Il;
        AbstractC0000a.OO0(timeZone, "tz");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        if (calendar.get(11) < 7) {
            calendar.add(6, -1);
        }
        return II(calendar);
    }
}
