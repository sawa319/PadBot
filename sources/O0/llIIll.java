package O0;

import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class llIIll implements N0 {
    public final int II;
    public final CharSequence Il;
    public final int lI;
    public final llO0lI ll;

    public llIIll(CharSequence charSequence, int i, int i2, llO0lI llo0li) {
        AbstractC0000a.OO0(charSequence, "input");
        this.Il = charSequence;
        this.lI = i;
        this.II = i2;
        this.ll = llo0li;
    }

    @Override // O0.N0
    public final Iterator iterator() {
        return new IIllII(this);
    }
}
