package O0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IIllII implements Iterator {
    public int II;
    public int Il = -1;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f12O0;
    public final /* synthetic */ llIIll OO;
    public int lI;
    public O0IlO0I ll;

    public IIllII(llIIll lliill) {
        this.OO = lliill;
        int iLIll = AbstractC0000a.lIll(lliill.lI, 0, lliill.Il.length());
        this.lI = iLIll;
        this.II = iLIll;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    public final void Il() {
        C0025m0 c0025m0;
        int iIntValue;
        int i;
        O0IlO0I o0IlO0I;
        O0IlO0I o0IlO0I2;
        int i2 = this.II;
        if (i2 < 0) {
            this.Il = 0;
            this.ll = null;
            return;
        }
        llIIll lliill = this.OO;
        int i3 = lliill.II;
        CharSequence charSequence = lliill.Il;
        if (i3 > 0) {
            int i4 = this.f12O0 + 1;
            this.f12O0 = i4;
            if (i4 < i3) {
                if (i2 > charSequence.length()) {
                    o0IlO0I2 = new O0IlO0I(this.lI, X0.IIllIl(charSequence), 1);
                } else {
                    c0025m0 = (C0025m0) lliill.ll.II(charSequence, Integer.valueOf(this.II));
                    if (c0025m0 == null) {
                        o0IlO0I2 = new O0IlO0I(this.lI, X0.IIllIl(charSequence), 1);
                    } else {
                        iIntValue = ((Number) c0025m0.Il).intValue();
                        int iIntValue2 = ((Number) c0025m0.lI).intValue();
                        i = this.lI;
                        if (iIntValue <= Integer.MIN_VALUE) {
                            o0IlO0I = O0IlO0I.ll;
                        } else {
                            o0IlO0I = new O0IlO0I(i, iIntValue - 1, 1);
                        }
                        this.ll = o0IlO0I;
                        int i5 = iIntValue + iIntValue2;
                        this.lI = i5;
                        this.II = i5 + (iIntValue2 == 0 ? 1 : 0);
                    }
                }
                this.ll = o0IlO0I2;
                this.II = -1;
            } else {
                o0IlO0I2 = new O0IlO0I(this.lI, X0.IIllIl(charSequence), 1);
                this.ll = o0IlO0I2;
                this.II = -1;
            }
        } else {
            if (i2 > charSequence.length()) {
                o0IlO0I2 = new O0IlO0I(this.lI, X0.IIllIl(charSequence), 1);
            } else {
                c0025m0 = (C0025m0) lliill.ll.II(charSequence, Integer.valueOf(this.II));
                if (c0025m0 == null) {
                    o0IlO0I2 = new O0IlO0I(this.lI, X0.IIllIl(charSequence), 1);
                } else {
                    iIntValue = ((Number) c0025m0.Il).intValue();
                    int iIntValue3 = ((Number) c0025m0.lI).intValue();
                    i = this.lI;
                    if (iIntValue <= Integer.MIN_VALUE) {
                        o0IlO0I = O0IlO0I.ll;
                    } else {
                        o0IlO0I = new O0IlO0I(i, iIntValue - 1, 1);
                    }
                    this.ll = o0IlO0I;
                    int i6 = iIntValue + iIntValue3;
                    this.lI = i6;
                    this.II = i6 + (iIntValue3 == 0 ? 1 : 0);
                }
            }
            this.ll = o0IlO0I2;
            this.II = -1;
        }
        this.Il = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.Il == -1) {
            Il();
        }
        return this.Il == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.Il == -1) {
            Il();
        }
        if (this.Il == 0) {
            throw new NoSuchElementException();
        }
        O0IlO0I o0IlO0I = this.ll;
        AbstractC0000a.lII(o0IlO0I, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.ll = null;
        this.Il = -1;
        return o0IlO0I;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
