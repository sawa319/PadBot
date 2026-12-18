package O0;

import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: O0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0018j implements Iterator {
    public final /* synthetic */ C0020k II;
    public String Il;
    public boolean lI;

    public C0018j(C0020k c0020k) {
        this.II = c0020k;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.Il == null && !this.lI) {
            String line = this.II.Il.readLine();
            this.Il = line;
            if (line == null) {
                this.lI = true;
            }
        }
        return this.Il != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.Il;
        this.Il = null;
        AbstractC0000a.Ill(str);
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
