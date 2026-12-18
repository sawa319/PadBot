package O0;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class f1 extends e1 {
    public static final boolean IIllO0(String str, int i, String str2, int i2, int i3, boolean z) {
        AbstractC0000a.OO0(str, "<this>");
        AbstractC0000a.OO0(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static boolean O0IlO0(String str, String str2, boolean z) {
        AbstractC0000a.OO0(str, "<this>");
        AbstractC0000a.OO0(str2, "prefix");
        return !z ? str.startsWith(str2) : IIllO0(str, 0, str2, 0, str2.length(), z);
    }

    public static boolean lIlIO0(CharSequence charSequence) {
        AbstractC0000a.OO0(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable o0IlO0I = new O0IlO0I(0, charSequence.length() - 1, 1);
        if ((o0IlO0I instanceof Collection) && ((Collection) o0IlO0I).isEmpty()) {
            return true;
        }
        Iterator it = o0IlO0I.iterator();
        while (((llIIO0l) it).II) {
            char cCharAt = charSequence.charAt(((llIIO0l) it).Il());
            if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                return false;
            }
        }
        return true;
    }

    public static String llIIO0(String str, String str2, String str3, boolean z) {
        AbstractC0000a.OO0(str, "<this>");
        int i = 0;
        int iLlIIlI = X0.llIIlI(0, str, str2, z);
        if (iLlIIlI < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iLlIIlI);
            sb.append(str3);
            i = iLlIIlI + length;
            if (iLlIIlI >= str.length()) {
                break;
            }
            iLlIIlI = X0.llIIlI(iLlIIlI + i2, str, str2, z);
        } while (iLlIIlI > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        AbstractC0000a.O0O(string, "toString(...)");
        return string;
    }
}
