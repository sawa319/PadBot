package O0;

/* JADX INFO: renamed from: O0.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0023l0 {
    public final boolean II;
    public final boolean Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final String f46O0;
    public final boolean lI;
    public final String ll;

    public C0023l0(boolean z, boolean z2, boolean z3, String str, String str2, int i) {
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        str = (i & 8) != 0 ? "" : str;
        str2 = (i & 16) != 0 ? "" : str2;
        AbstractC0000a.OO0(str, "firstKey");
        AbstractC0000a.OO0(str2, "error");
        this.Il = z;
        this.lI = z2;
        this.II = z3;
        this.ll = str;
        this.f46O0 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0023l0)) {
            return false;
        }
        C0023l0 c0023l0 = (C0023l0) obj;
        return this.Il == c0023l0.Il && this.lI == c0023l0.lI && this.II == c0023l0.II && AbstractC0000a.lI(this.ll, c0023l0.ll) && AbstractC0000a.lI(this.f46O0, c0023l0.f46O0);
    }

    public final int hashCode() {
        return this.f46O0.hashCode() + Ill.lI((Boolean.hashCode(this.II) + ((Boolean.hashCode(this.lI) + (Boolean.hashCode(this.Il) * 31)) * 31)) * 31, 31, this.ll);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderLookupResult(ok=");
        sb.append(this.Il);
        sb.append(", paid=");
        sb.append(this.lI);
        sb.append(", failed=");
        sb.append(this.II);
        sb.append(", firstKey=");
        sb.append(this.ll);
        sb.append(", error=");
        return Ill.II(sb, this.f46O0, ")");
    }
}
