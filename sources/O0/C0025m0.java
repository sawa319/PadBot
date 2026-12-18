package O0;

import java.io.Serializable;

/* JADX INFO: renamed from: O0.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0025m0 implements Serializable {
    public final Object Il;
    public final Object lI;

    public C0025m0(Object obj, Object obj2) {
        this.Il = obj;
        this.lI = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0025m0)) {
            return false;
        }
        C0025m0 c0025m0 = (C0025m0) obj;
        return AbstractC0000a.lI(this.Il, c0025m0.Il) && AbstractC0000a.lI(this.lI, c0025m0.lI);
    }

    public final int hashCode() {
        Object obj = this.Il;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.lI;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.Il + ", " + this.lI + ')';
    }
}
