package O0;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class T0 {
    public final int II;
    public final String Il;
    public final int IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final int f31O0;
    public final int OO;
    public final int lI;
    public final List lIl;
    public final int ll;

    public T0(String str, int i, int i2, int i3, int i4, int i5, int i6, List list) {
        this.Il = str;
        this.lI = i;
        this.II = i2;
        this.ll = i3;
        this.f31O0 = i4;
        this.OO = i5;
        this.IlI = i6;
        this.lIl = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T0)) {
            return false;
        }
        T0 t0 = (T0) obj;
        return AbstractC0000a.lI(this.Il, t0.Il) && this.lI == t0.lI && this.II == t0.II && this.ll == t0.ll && this.f31O0 == t0.f31O0 && this.OO == t0.OO && this.IlI == t0.IlI && AbstractC0000a.lI(this.lIl, t0.lIl);
    }

    public final int hashCode() {
        return this.lIl.hashCode() + Ill.Il(this.IlI, Ill.Il(this.OO, Ill.Il(this.f31O0, Ill.Il(this.ll, Ill.Il(this.II, Ill.Il(this.lI, this.Il.hashCode() * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ServerDailyStatsSnapshot(statsDayKey=" + this.Il + ", played=" + this.lI + ", limit=" + this.II + ", yesterdayPlayed=" + this.ll + ", wins=" + this.f31O0 + ", draws=" + this.OO + ", losses=" + this.IlI + ", history=" + this.lIl + ")";
    }
}
