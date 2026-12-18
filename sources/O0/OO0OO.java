package O0;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class OO0OO implements N0 {
    public final AtomicReference Il;

    public OO0OO(C0020k c0020k) {
        this.Il = new AtomicReference(c0020k);
    }

    @Override // O0.N0
    public final Iterator iterator() {
        N0 n0 = (N0) this.Il.getAndSet(null);
        if (n0 != null) {
            return n0.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
