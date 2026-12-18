package O0;

import java.util.RandomAccess;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class ll extends O0 implements RandomAccess {
    public final int II;
    public final O0 Il;
    public final int lI;

    public ll(O0 o0, int i, int i2) {
        AbstractC0000a.OO0(o0, "list");
        this.Il = o0;
        this.lI = i;
        AbstractC0000a.IlIl(i, i2, o0.Il());
        this.II = i2 - i;
    }

    @Override // O0.O0
    public final int Il() {
        return this.II;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.II;
        if (i >= 0 && i < i2) {
            return this.Il.get(this.lI + i);
        }
        throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
    }
}
