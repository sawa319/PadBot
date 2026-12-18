package O0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public class lI implements Iterator {
    public final Object II;
    public final /* synthetic */ int Il;
    public int lI;

    public /* synthetic */ lI(int i, Object obj) {
        this.Il = i;
        this.II = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.Il) {
            case 0:
                return this.lI < ((O0) this.II).Il();
            default:
                return this.lI < ((Object[]) this.II).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.Il) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.lI;
                this.lI = i + 1;
                return ((O0) this.II).get(i);
            default:
                try {
                    Object[] objArr = (Object[]) this.II;
                    int i2 = this.lI;
                    this.lI = i2 + 1;
                    return objArr[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.lI--;
                    throw new NoSuchElementException(e.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.Il) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
