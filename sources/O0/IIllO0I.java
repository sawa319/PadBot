package O0;

import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public class IIllO0I implements Iterable {
    public final int II;
    public final int Il;
    public final int lI;

    public IIllO0I(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.Il = i;
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                int i5 = i % i3;
                int i6 = ((i4 < 0 ? i4 + i3 : i4) - (i5 < 0 ? i5 + i3 : i5)) % i3;
                i2 -= i6 < 0 ? i6 + i3 : i6;
            }
        } else {
            if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                int i9 = i2 % i7;
                int i10 = ((i8 < 0 ? i8 + i7 : i8) - (i9 < 0 ? i9 + i7 : i9)) % i7;
                i2 += i10 < 0 ? i10 + i7 : i10;
            }
        }
        this.lI = i2;
        this.II = i3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof IIllO0I) {
            if (!isEmpty() || !((IIllO0I) obj).isEmpty()) {
                IIllO0I iIllO0I = (IIllO0I) obj;
                if (this.Il != iIllO0I.Il || this.lI != iIllO0I.lI || this.II != iIllO0I.II) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.Il * 31) + this.lI) * 31) + this.II;
    }

    public boolean isEmpty() {
        int i = this.II;
        int i2 = this.lI;
        int i3 = this.Il;
        if (i > 0) {
            if (i3 <= i2) {
                return false;
            }
        } else if (i3 >= i2) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new llIIO0l(this.Il, this.lI, this.II);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.lI;
        int i2 = this.Il;
        int i3 = this.II;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
