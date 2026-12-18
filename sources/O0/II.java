package O0;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class II extends lI implements ListIterator {
    public final /* synthetic */ O0 ll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public II(O0 o0, int i) {
        super(0, o0);
        this.ll = o0;
        int iIl = o0.Il();
        if (i >= 0 && i <= iIl) {
            this.lI = i;
            return;
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + iIl);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.lI > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.lI;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.lI - 1;
        this.lI = i;
        return this.ll.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.lI - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
