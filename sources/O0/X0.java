package O0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class X0 extends f1 {
    public static IlO0lI IIlO0I(CharSequence charSequence) {
        AbstractC0000a.OO0(charSequence, "<this>");
        return new IlO0lI(llO0lI(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0), new Il(5, charSequence));
    }

    public static String IIlO0lI(String str, int i) {
        AbstractC0000a.OO0(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String strSubstring = str.substring(length - i);
        AbstractC0000a.O0O(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static List IIllIIl(String str, char[] cArr, int i, int i2) {
        boolean z = false;
        if ((i2 & 4) != 0) {
            i = 0;
        }
        AbstractC0000a.OO0(str, "<this>");
        if (cArr.length == 1) {
            return IlIlIlI(i, str, String.valueOf(cArr[0]), false);
        }
        OOlIll(i);
        llIIll lliill = new llIIll(str, 0, i, new C0001a0(cArr, z, 1));
        ArrayList arrayList = new ArrayList(IlIlI.OO0OlI(new R0(lliill)));
        Iterator it = lliill.iterator();
        while (it.hasNext()) {
            arrayList.add(llIIllI(str, (O0IlO0I) it.next()));
        }
        return arrayList;
    }

    public static final int IIllIl(CharSequence charSequence) {
        AbstractC0000a.OO0(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static boolean IlIlII(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        AbstractC0000a.OO0(charSequence, "<this>");
        AbstractC0000a.OO0(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (IlO0lI(charSequence, (String) charSequence2, 0, z, 2) < 0) {
                return false;
            }
        } else if (O0O0OO(charSequence, charSequence2, 0, charSequence.length(), z, false) < 0) {
            return false;
        }
        return true;
    }

    public static final List IlIlIlI(int i, CharSequence charSequence, String str, boolean z) {
        OOlIll(i);
        int length = 0;
        int iLlIIlI = llIIlI(0, charSequence, str, z);
        if (iLlIIlI == -1 || i == 1) {
            return AbstractC0000a.O0O0O(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i2 = 10;
        if (z2 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        do {
            arrayList.add(charSequence.subSequence(length, iLlIIlI).toString());
            length = str.length() + iLlIIlI;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iLlIIlI = llIIlI(length, charSequence, str, z);
        } while (iLlIIlI != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static String IlO0IlI(String str, char c) {
        AbstractC0000a.OO0(str, "<this>");
        AbstractC0000a.OO0(str, "missingDelimiterValue");
        int iOO0O0O = OO0O0O(str, c, false, 6);
        if (iOO0O0O == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iOO0O0O);
        AbstractC0000a.O0O(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ int IlO0lI(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return llIIlI(i, charSequence, str, z);
    }

    public static final boolean O0IlII(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z) {
        char upperCase;
        char upperCase2;
        AbstractC0000a.OO0(charSequence, "<this>");
        AbstractC0000a.OO0(charSequence2, "other");
        if (i < 0 || charSequence.length() - i2 < 0 || i > charSequence2.length() - i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            char cCharAt2 = charSequence2.charAt(i + i3);
            if (cCharAt != cCharAt2 && (!z || ((upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)))) {
                return false;
            }
        }
        return true;
    }

    public static String O0IlIlI(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        AbstractC0000a.OO0(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (!(i2 >= 0)) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static String O0O0O0O(String str, char c) {
        int iOO0O0O = OO0O0O(str, c, false, 6);
        if (iOO0O0O == -1) {
            return str;
        }
        String strSubstring = str.substring(iOO0O0O + 1, str.length());
        AbstractC0000a.O0O(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final int O0O0OO(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        IIllO0I iIllO0I;
        if (z2) {
            int iIIllIl = IIllIl(charSequence);
            if (i > iIIllIl) {
                i = iIIllIl;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            iIllO0I = new IIllO0I(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            iIllO0I = new O0IlO0I(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = iIllO0I.II;
        int i4 = iIllO0I.lI;
        int i5 = iIllO0I.Il;
        if (z3 && (charSequence2 instanceof String)) {
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (!f1.IIllO0((String) charSequence2, 0, (String) charSequence, i5, ((String) charSequence2).length(), z)) {
                    if (i5 != i4) {
                        i5 += i3;
                    }
                }
                return i5;
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            while (!O0IlII(charSequence2, charSequence, i5, charSequence2.length(), z)) {
                if (i5 != i4) {
                    i5 += i3;
                }
            }
            return i5;
        }
        return -1;
    }

    public static int OO0O0O(CharSequence charSequence, char c, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        AbstractC0000a.OO0(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? lI0OIl(charSequence, new char[]{c}, 0, z) : ((String) charSequence).indexOf(c, 0);
    }

    public static String OO0OO0O(String str, String str2) {
        AbstractC0000a.OO0(str2, "missingDelimiterValue");
        int iLastIndexOf = str.lastIndexOf(46, IIllIl(str));
        if (iLastIndexOf == -1) {
            return str2;
        }
        String strSubstring = str.substring(iLastIndexOf + 1, str.length());
        AbstractC0000a.O0O(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String OOlIlIl(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (!(i2 >= 0)) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    public static final void OOlIll(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final int lI0OIl(CharSequence charSequence, char[] cArr, int i, boolean z) {
        int i2;
        char upperCase;
        char upperCase2;
        AbstractC0000a.OO0(charSequence, "<this>");
        AbstractC0000a.OO0(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length == 1) {
                return ((String) charSequence).indexOf(cArr[0], i);
            }
            throw new IllegalArgumentException("Array has more than one element.");
        }
        if (i < 0) {
            i = 0;
        }
        int i3 = new O0IlO0I(i, IIllIl(charSequence), 1).lI;
        boolean z2 = i <= i3;
        if (!z2) {
            i = i3;
        }
        while (z2) {
            if (i != i3) {
                i2 = i + 1;
            } else {
                if (!z2) {
                    throw new NoSuchElementException();
                }
                i2 = i;
                z2 = false;
            }
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (c == cCharAt || (z && ((upperCase = Character.toUpperCase(c)) == (upperCase2 = Character.toUpperCase(cCharAt)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)))) {
                    return i;
                }
            }
            i = i2;
        }
        return -1;
    }

    public static String lI0OlIl(String str, int i) {
        AbstractC0000a.OO0(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String strSubstring = str.substring(0, i);
        AbstractC0000a.O0O(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static List lIlIlIl(CharSequence charSequence, String[] strArr) {
        AbstractC0000a.OO0(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return IlIlIlI(0, charSequence, str, false);
            }
        }
        llIIll lliillLlO0lI = llO0lI(charSequence, strArr, false, 0);
        ArrayList arrayList = new ArrayList(IlIlI.OO0OlI(new R0(lliillLlO0lI)));
        Iterator it = lliillLlO0lI.iterator();
        while (it.hasNext()) {
            arrayList.add(llIIllI(charSequence, (O0IlO0I) it.next()));
        }
        return arrayList;
    }

    public static final int llIIlI(int i, CharSequence charSequence, String str, boolean z) {
        AbstractC0000a.OO0(charSequence, "<this>");
        AbstractC0000a.OO0(str, "string");
        return (z || !(charSequence instanceof String)) ? O0O0OO(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final String llIIllI(CharSequence charSequence, O0IlO0I o0IlO0I) {
        AbstractC0000a.OO0(charSequence, "<this>");
        AbstractC0000a.OO0(o0IlO0I, "range");
        return charSequence.subSequence(o0IlO0I.Il, o0IlO0I.lI + 1).toString();
    }

    public static CharSequence llO0IlI(CharSequence charSequence) {
        AbstractC0000a.OO0(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char cCharAt = charSequence.charAt(!z ? i : length);
            boolean z2 = Character.isWhitespace(cCharAt) || Character.isSpaceChar(cCharAt);
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static llIIll llO0lI(CharSequence charSequence, String[] strArr, boolean z, int i) {
        OOlIll(i);
        List listAsList = Arrays.asList(strArr);
        AbstractC0000a.O0O(listAsList, "asList(...)");
        return new llIIll(charSequence, 0, i, new C0001a0(listAsList, z, 2));
    }
}
