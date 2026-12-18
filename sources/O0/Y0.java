package O0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class Y0 extends AbstractC0000a {
    public static String IIlIlI(String str) {
        int i;
        Comparable comparable;
        String strSubstring;
        AbstractC0000a.OO0(str, "<this>");
        List listIIlIlI = P0.IIlIlI(X0.IIlO0I(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listIIlIlI) {
            if (true ^ f1.lIlIO0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(IlIlI.OO0OlI(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                char cCharAt = str2.charAt(length2);
                if (!(Character.isWhitespace(cCharAt) || Character.isSpaceChar(cCharAt))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listIIlIlI.size();
        int iIIlIlI = OOlI.IIlIlI(listIIlIlI);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listIIlIlI) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            String str3 = (String) obj2;
            if ((i == 0 || i == iIIlIlI) && f1.lIlIO0(str3)) {
                strSubstring = null;
            } else {
                AbstractC0000a.OO0(str3, "<this>");
                if (iIntValue < 0) {
                    throw new IllegalArgumentException(("Requested character count " + iIntValue + " is less than zero.").toString());
                }
                int length4 = str3.length();
                if (iIntValue <= length4) {
                    length4 = iIntValue;
                }
                strSubstring = str3.substring(length4);
                AbstractC0000a.O0O(strSubstring, "substring(...)");
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length3);
        O0Il.O0IlO0(arrayList3, sb, "\n", "", "", -1, "...", null);
        String string = sb.toString();
        AbstractC0000a.O0O(string, "toString(...)");
        return string;
    }
}
