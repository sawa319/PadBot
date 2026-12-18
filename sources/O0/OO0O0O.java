package O0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class OO0O0O implements Iterator {
    public Object II;
    public final Iterator Il;
    public int lI = -1;
    public final /* synthetic */ IlO0lI ll;

    public OO0O0O(IlO0lI ilO0lI) {
        this.ll = ilO0lI;
        this.Il = ((N0) ilO0lI.lI).iterator();
    }

    public final void Il() {
        int i;
        Object next;
        boolean zBooleanValue;
        do {
            Iterator it = this.Il;
            if (it.hasNext()) {
                next = it.next();
                IlO0lI ilO0lI = this.ll;
                zBooleanValue = ((Boolean) ((IIlO0I) ilO0lI.II).lI(next)).booleanValue();
                ilO0lI.getClass();
            } else {
                i = 0;
            }
            this.lI = i;
        } while (zBooleanValue);
        this.II = next;
        i = 1;
        this.lI = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.lI == -1) {
            Il();
        }
        return this.lI == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.lI == -1) {
            Il();
        }
        if (this.lI == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.II;
        this.II = null;
        this.lI = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
