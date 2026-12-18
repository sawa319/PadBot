package O0;

import java.util.List;

/* JADX INFO: renamed from: O0.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0013g0 {
    public final List Il;
    public final String lI;

    public C0013g0(List list, String str) {
        AbstractC0000a.OO0(str, "status");
        this.Il = list;
        this.lI = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0013g0)) {
            return false;
        }
        C0013g0 c0013g0 = (C0013g0) obj;
        return AbstractC0000a.lI(this.Il, c0013g0.Il) && AbstractC0000a.lI(this.lI, c0013g0.lI);
    }

    public final int hashCode() {
        return this.lI.hashCode() + (this.Il.hashCode() * 31);
    }

    public final String toString() {
        return "CommandResult(lines=" + this.Il + ", status=" + this.lI + ")";
    }
}
