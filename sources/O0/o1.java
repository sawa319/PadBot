package O0;

import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class o1 implements Iterator {
    public final Iterator Il;
    public final /* synthetic */ IlO0lI lI;

    public o1(IlO0lI ilO0lI) {
        this.lI = ilO0lI;
        this.Il = ((N0) ilO0lI.lI).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Il.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((IIlO0I) this.lI.II).lI(this.Il.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
