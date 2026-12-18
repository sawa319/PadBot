package O0;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lI0OlI implements Comparator {
    public final /* synthetic */ Comparator Il;

    public lI0OlI(O0O0O0 o0o0o0) {
        this.Il = o0o0o0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.Il.compare(obj, obj2);
        return iCompare != 0 ? iCompare : AbstractC0000a.O0O0(((File) obj2).getName(), ((File) obj).getName());
    }
}
