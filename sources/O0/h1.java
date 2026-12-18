package O0;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class h1 {
    public final String Il;
    public final g1 lI;

    public h1(String str, g1 g1Var) {
        AbstractC0000a.OO0(str, "path");
        AbstractC0000a.OO0(g1Var, "mode");
        this.Il = str;
        this.lI = g1Var;
    }

    public final List Il() {
        int iOrdinal = this.lI.ordinal();
        String str = this.Il;
        if (iOrdinal == 0) {
            return AbstractC0000a.O0O0O(str);
        }
        if (iOrdinal == 1) {
            return OOlI.llIlIl(str, "0", "sh");
        }
        if (iOrdinal == 2) {
            return OOlI.llIlIl(str, "-c", "id");
        }
        throw new C0019j0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return AbstractC0000a.lI(this.Il, h1Var.Il) && this.lI == h1Var.lI;
    }

    public final int hashCode() {
        return this.lI.hashCode() + (this.Il.hashCode() * 31);
    }

    public final String toString() {
        return "SuProfile(path=" + this.Il + ", mode=" + this.lI + ")";
    }
}
