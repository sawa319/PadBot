package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O0IlO0I extends IIllO0I {
    public static final O0IlO0I ll = new O0IlO0I(1, 0, 1);

    public final boolean Il(int i) {
        return this.Il <= i && i <= this.lI;
    }

    @Override // O0.IIllO0I
    public final boolean equals(Object obj) {
        if (obj instanceof O0IlO0I) {
            if (!isEmpty() || !((O0IlO0I) obj).isEmpty()) {
                O0IlO0I o0IlO0I = (O0IlO0I) obj;
                if (this.Il == o0IlO0I.Il) {
                    if (this.lI == o0IlO0I.lI) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // O0.IIllO0I
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.Il * 31) + this.lI;
    }

    @Override // O0.IIllO0I
    public final boolean isEmpty() {
        return this.Il > this.lI;
    }

    @Override // O0.IIllO0I
    public final String toString() {
        return this.Il + ".." + this.lI;
    }
}
