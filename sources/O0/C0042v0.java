package O0;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: O0.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0042v0 implements ListIterator {
    public final ListIterator Il;
    public final /* synthetic */ C0009e0 lI;

    public C0042v0(C0009e0 c0009e0, int i) {
        this.lI = c0009e0;
        List list = (List) c0009e0.lI;
        if (new O0IlO0I(0, c0009e0.size(), 1).Il(i)) {
            this.Il = list.listIterator(c0009e0.size() - i);
            return;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new O0IlO0I(0, c0009e0.size(), 1) + "].");
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.Il.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.Il.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return this.Il.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return OOlI.IIlIlI(this.lI) - this.Il.previousIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return this.Il.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return OOlI.IIlIlI(this.lI) - this.Il.nextIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
