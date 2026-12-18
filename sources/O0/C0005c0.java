package O0;

/* JADX INFO: renamed from: O0.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0005c0 {
    public final int II;
    public final int Il;
    public final String lI;
    public final int ll;

    public C0005c0(int i, int i2, int i3, String str) {
        AbstractC0000a.OO0(str, "modeLabel");
        this.Il = i;
        this.lI = str;
        this.II = i2;
        this.ll = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0005c0)) {
            return false;
        }
        C0005c0 c0005c0 = (C0005c0) obj;
        return this.Il == c0005c0.Il && AbstractC0000a.lI(this.lI, c0005c0.lI) && this.II == c0005c0.II && this.ll == c0005c0.ll;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ll) + Ill.Il(this.II, Ill.lI(Integer.hashCode(this.Il) * 31, 31, this.lI), 31);
    }

    public final String toString() {
        return "MatchResultEntry(matchNumber=" + this.Il + ", modeLabel=" + this.lI + ", ourGoals=" + this.II + ", oppGoals=" + this.ll + ")";
    }
}
