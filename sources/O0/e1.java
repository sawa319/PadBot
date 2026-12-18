package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class e1 extends d1 {
    public static Long IlIlO0(String str) {
        byte b;
        AbstractC0000a.OO0(str, "<this>");
        AbstractC0000a.O00();
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char cCharAt = str.charAt(0);
        boolean z = true;
        if (cCharAt < '0') {
            b = -1;
        } else {
            b = cCharAt == '0' ? (byte) 0 : (byte) 1;
        }
        long j = -9223372036854775807L;
        if (b >= 0) {
            z = false;
        } else {
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                j = Long.MIN_VALUE;
                i = 1;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z = false;
                i = 1;
            }
        }
        long j2 = -256204778801521550L;
        long j3 = 0;
        long j4 = -256204778801521550L;
        while (i < length) {
            int iDigit = Character.digit((int) str.charAt(i), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j3 < j4) {
                if (j4 != j2) {
                    return null;
                }
                j4 = j / ((long) 10);
                if (j3 < j4) {
                    return null;
                }
            }
            long j5 = j3 * ((long) 10);
            long j6 = iDigit;
            if (j5 < j + j6) {
                return null;
            }
            j3 = j5 - j6;
            i++;
            j2 = -256204778801521550L;
        }
        return z ? Long.valueOf(j3) : Long.valueOf(-j3);
    }

    public static Integer OO0OlI(String str) {
        byte b;
        boolean z;
        int i;
        AbstractC0000a.OO0(str, "<this>");
        AbstractC0000a.O00();
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        int i3 = 1;
        if (cCharAt < '0') {
            b = -1;
        } else {
            b = cCharAt == '0' ? (byte) 0 : (byte) 1;
        }
        int i4 = -2147483647;
        if (b >= 0) {
            z = false;
            i3 = 0;
        } else {
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i4 = Integer.MIN_VALUE;
                z = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z = false;
            }
        }
        int i5 = -59652323;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i2 < i5 && (i5 != -59652323 || i2 < (i5 = i4 / 10))) || (i = i2 * 10) < i4 + iDigit) {
                return null;
            }
            i2 = i - iDigit;
            i3++;
        }
        return z ? Integer.valueOf(i2) : Integer.valueOf(-i2);
    }
}
