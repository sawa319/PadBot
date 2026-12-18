package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class j1 {
    public final int II;
    public final boolean Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final String f44O0;
    public final String lI;
    public final String ll;

    public /* synthetic */ j1() {
        this(false, "Chưa kích hoạt", 0, "", "");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.Il == j1Var.Il && AbstractC0000a.lI(this.lI, j1Var.lI) && this.II == j1Var.II && AbstractC0000a.lI(this.ll, j1Var.ll) && AbstractC0000a.lI(this.f44O0, j1Var.f44O0);
    }

    public final int hashCode() {
        return this.f44O0.hashCode() + Ill.lI(Ill.Il(this.II, Ill.lI(Boolean.hashCode(this.Il) * 31, 31, this.lI), 31), 31, this.ll);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscriptionState(active=");
        sb.append(this.Il);
        sb.append(", planName=");
        sb.append(this.lI);
        sb.append(", remainingDays=");
        sb.append(this.II);
        sb.append(", licenseKey=");
        sb.append(this.ll);
        sb.append(", supportId=");
        return Ill.II(sb, this.f44O0, ")");
    }

    public j1(boolean z, String str, int i, String str2, String str3) {
        AbstractC0000a.OO0(str, "planName");
        AbstractC0000a.OO0(str2, "licenseKey");
        AbstractC0000a.OO0(str3, "supportId");
        this.Il = z;
        this.lI = str;
        this.II = i;
        this.ll = str2;
        this.f44O0 = str3;
    }
}
