package O0;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class OOlI extends AbstractC0000a {
    public static int IIlIlI(List list) {
        AbstractC0000a.OO0(list, "<this>");
        return list.size() - 1;
    }

    public static final List O0O0Il(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : AbstractC0000a.O0O0O(list.get(0));
        }
        return lIllIl.Il;
    }

    public static List llIlIl(Object... objArr) {
        if (objArr.length <= 0) {
            return lIllIl.Il;
        }
        List listAsList = Arrays.asList(objArr);
        AbstractC0000a.O0O(listAsList, "asList(...)");
        return listAsList;
    }
}
