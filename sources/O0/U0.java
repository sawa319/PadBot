package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class U0 {
    public final int II;
    public final boolean Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final String f32O0;
    public final long lI;
    public final int ll;

    public /* synthetic */ U0(int i, int i2, String str) {
        this(false, 0L, i, i2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U0)) {
            return false;
        }
        U0 u0 = (U0) obj;
        return this.Il == u0.Il && this.lI == u0.lI && this.II == u0.II && this.ll == u0.ll && AbstractC0000a.lI(this.f32O0, u0.f32O0);
    }

    public final int hashCode() {
        return this.f32O0.hashCode() + Ill.Il(this.ll, Ill.Il(this.II, (Long.hashCode(this.lI) + (Boolean.hashCode(this.Il) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Decision(allow=");
        sb.append(this.Il);
        sb.append(", delayMs=");
        sb.append(this.lI);
        sb.append(", attemptInWindow=");
        sb.append(this.II);
        sb.append(", maxAttempts=");
        sb.append(this.ll);
        sb.append(", reason=");
        return Ill.II(sb, this.f32O0, ")");
    }

    public U0(boolean z, long j, int i, int i2, String str) {
        AbstractC0000a.OO0(str, "reason");
        this.Il = z;
        this.lI = j;
        this.II = i;
        this.ll = i2;
        this.f32O0 = str;
    }
}
