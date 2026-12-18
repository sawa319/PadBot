package O0;

import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract class IlIlI extends OOlI {
    public static int OO0OlI(Iterable iterable) {
        AbstractC0000a.OO0(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
