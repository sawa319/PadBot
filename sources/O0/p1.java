package O0;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class p1 implements Serializable {
    public final Object II;
    public final Object Il;
    public final Object lI;

    public p1(String str, String str2, String str3) {
        this.Il = str;
        this.lI = str2;
        this.II = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return AbstractC0000a.lI(this.Il, p1Var.Il) && AbstractC0000a.lI(this.lI, p1Var.lI) && AbstractC0000a.lI(this.II, p1Var.II);
    }

    public final int hashCode() {
        Object obj = this.Il;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.lI;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.II;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.Il + ", " + this.lI + ", " + this.II + ')';
    }
}
