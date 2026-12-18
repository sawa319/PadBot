package O0;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O0O0O0 implements Comparator {
    public final /* synthetic */ int Il;

    public /* synthetic */ O0O0O0(int i) {
        this.Il = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.Il) {
            case 0:
                break;
            case 1:
                break;
        }
        return AbstractC0000a.O0O0(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
    }
}
