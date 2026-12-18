package O0;

import java.io.File;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IlO0lI implements N0 {
    public final Object II;
    public final /* synthetic */ int Il = 0;
    public final Object lI;

    public IlO0lI(IlO0lI ilO0lI) {
        O0O o0o = O0O.lI0O;
        this.lI = ilO0lI;
        this.II = o0o;
    }

    @Override // O0.N0
    public final Iterator iterator() {
        switch (this.Il) {
            case 0:
                return new OO0O0O(this);
            case 1:
                return new o1(this);
            default:
                return new lIlIll(this);
        }
    }

    public IlO0lI(N0 n0, IIlO0I iIlO0I) {
        this.lI = n0;
        this.II = iIlO0I;
    }

    public IlO0lI(File file) {
        llIIlI lliili = llIIlI.Il;
        this.lI = file;
        this.II = lliili;
    }
}
