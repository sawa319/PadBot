package O0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class P0 extends Q0 {
    public static List IIlIlI(N0 n0) {
        Iterator it = n0.iterator();
        if (!it.hasNext()) {
            return lIllIl.Il;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC0000a.O0O0O(next);
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(next);
            if (!it.hasNext()) {
                return arrayList;
            }
            next = it.next();
        }
    }
}
