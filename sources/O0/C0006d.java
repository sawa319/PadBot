package O0;

/* JADX INFO: renamed from: O0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0006d {
    public final String II;
    public final boolean Il;
    public final boolean IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final int f38O0;
    public final String OO;
    public final String lI;
    public final int ll;

    public C0006d(boolean z, String str, String str2, int i, int i2, String str3, boolean z2, int i3) {
        str2 = (i3 & 4) != 0 ? "" : str2;
        i = (i3 & 8) != 0 ? 0 : i;
        i2 = (i3 & 16) != 0 ? 0 : i2;
        str3 = (i3 & 32) != 0 ? "" : str3;
        z2 = (i3 & 64) != 0 ? false : z2;
        AbstractC0000a.OO0(str, "message");
        AbstractC0000a.OO0(str2, "expiresAt");
        AbstractC0000a.OO0(str3, "key");
        this.Il = z;
        this.lI = str;
        this.II = str2;
        this.ll = i;
        this.f38O0 = i2;
        this.OO = str3;
        this.IlI = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0006d)) {
            return false;
        }
        C0006d c0006d = (C0006d) obj;
        return this.Il == c0006d.Il && AbstractC0000a.lI(this.lI, c0006d.lI) && AbstractC0000a.lI(this.II, c0006d.II) && this.ll == c0006d.ll && this.f38O0 == c0006d.f38O0 && AbstractC0000a.lI(this.OO, c0006d.OO) && this.IlI == c0006d.IlI;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.IlI) + Ill.lI(Ill.Il(this.f38O0, Ill.Il(this.ll, Ill.lI(Ill.lI(Boolean.hashCode(this.Il) * 31, 31, this.lI), 31, this.II), 31), 31), 31, this.OO);
    }

    public final String toString() {
        return "LicenseCheckResult(valid=" + this.Il + ", message=" + this.lI + ", expiresAt=" + this.II + ", months=" + this.ll + ", remainingDays=" + this.f38O0 + ", key=" + this.OO + ", tampered=" + this.IlI + ")";
    }
}
