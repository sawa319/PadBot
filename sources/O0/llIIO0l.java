package O0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class llIIO0l implements Iterator {
    public boolean II;
    public final int Il;
    public final int lI;
    public int ll;

    public llIIO0l(int i, int i2, int i3) {
        this.Il = i3;
        this.lI = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.II = z;
        this.ll = z ? i : i2;
    }

    public final int Il() {
        int i = this.ll;
        if (i != this.lI) {
            this.ll = this.Il + i;
        } else {
            if (!this.II) {
                throw new NoSuchElementException();
            }
            this.II = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.II;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(Il());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
