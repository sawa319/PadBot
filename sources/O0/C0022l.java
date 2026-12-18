package O0;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: O0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0022l implements ListIterator {
    public int II;
    public final C0024m Il;
    public int lI;
    public int ll;

    public C0022l(C0024m c0024m, int i) {
        AbstractC0000a.OO0(c0024m, "list");
        this.Il = c0024m;
        this.lI = i;
        this.II = -1;
        this.ll = ((AbstractList) c0024m).modCount;
    }

    public final void Il() {
        if (((AbstractList) this.Il).modCount != this.ll) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        Il();
        int i = this.lI;
        this.lI = i + 1;
        C0024m c0024m = this.Il;
        c0024m.add(i, obj);
        this.II = -1;
        this.ll = ((AbstractList) c0024m).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.lI < this.Il.II;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.lI > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        Il();
        int i = this.lI;
        C0024m c0024m = this.Il;
        if (i >= c0024m.II) {
            throw new NoSuchElementException();
        }
        this.lI = i + 1;
        this.II = i;
        return c0024m.Il[c0024m.lI + i];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.lI;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        Il();
        int i = this.lI;
        if (i <= 0) {
            throw new NoSuchElementException();
        }
        int i2 = i - 1;
        this.lI = i2;
        this.II = i2;
        C0024m c0024m = this.Il;
        return c0024m.Il[c0024m.lI + i2];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.lI - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        Il();
        int i = this.II;
        if (i == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        }
        C0024m c0024m = this.Il;
        c0024m.lI(i);
        this.lI = this.II;
        this.II = -1;
        this.ll = ((AbstractList) c0024m).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        Il();
        int i = this.II;
        if (i == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
        }
        this.Il.set(i, obj);
    }
}
