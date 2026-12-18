package O0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class S0 {
    public final int II;
    public final List IIl;
    public final boolean Il;
    public final int IlI;
    public final boolean Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final int f30O0;
    public final String O0O;
    public final int OO;
    public final String lI;
    public final boolean lII;
    public final int lIl;
    public final int ll;
    public final int llI;

    public S0(boolean z, String str, int i, int i2, int i3, int i4, int i5, int i6, ArrayList arrayList, int i7, boolean z2, boolean z3, String str2, int i8) {
        String str3 = (i8 & 2) != 0 ? "" : str;
        int i9 = (i8 & 4) != 0 ? 0 : i;
        int i10 = (i8 & 8) != 0 ? 240 : i2;
        int i11 = (i8 & 16) != 0 ? 0 : i3;
        int i12 = (i8 & 32) != 0 ? 0 : i4;
        int i13 = (i8 & 64) != 0 ? 0 : i5;
        int i14 = (i8 & 128) != 0 ? 0 : i6;
        List list = (i8 & 256) != 0 ? lIllIl.Il : arrayList;
        int i15 = (i8 & 512) != 0 ? 0 : i7;
        boolean z4 = (i8 & 1024) != 0 ? false : z2;
        boolean z5 = (i8 & 2048) == 0 ? z3 : false;
        String str4 = (i8 & 4096) == 0 ? str2 : "";
        AbstractC0000a.OO0(str3, "statsDayKey");
        AbstractC0000a.OO0(list, "history");
        AbstractC0000a.OO0(str4, "error");
        this.Il = z;
        this.lI = str3;
        this.II = i9;
        this.ll = i10;
        this.f30O0 = i11;
        this.OO = i12;
        this.IlI = i13;
        this.lIl = i14;
        this.IIl = list;
        this.llI = i15;
        this.Ill = z4;
        this.lII = z5;
        this.O0O = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S0)) {
            return false;
        }
        S0 s0 = (S0) obj;
        return this.Il == s0.Il && AbstractC0000a.lI(this.lI, s0.lI) && this.II == s0.II && this.ll == s0.ll && this.f30O0 == s0.f30O0 && this.OO == s0.OO && this.IlI == s0.IlI && this.lIl == s0.lIl && AbstractC0000a.lI(this.IIl, s0.IIl) && this.llI == s0.llI && this.Ill == s0.Ill && this.lII == s0.lII && AbstractC0000a.lI(this.O0O, s0.O0O);
    }

    public final int hashCode() {
        return this.O0O.hashCode() + ((Boolean.hashCode(this.lII) + ((Boolean.hashCode(this.Ill) + Ill.Il(this.llI, (this.IIl.hashCode() + Ill.Il(this.lIl, Ill.Il(this.IlI, Ill.Il(this.OO, Ill.Il(this.f30O0, Ill.Il(this.ll, Ill.Il(this.II, Ill.lI(Boolean.hashCode(this.Il) * 31, 31, this.lI), 31), 31), 31), 31), 31), 31)) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ServerDailyStatsResult(ok=");
        sb.append(this.Il);
        sb.append(", statsDayKey=");
        sb.append(this.lI);
        sb.append(", played=");
        sb.append(this.II);
        sb.append(", limit=");
        sb.append(this.ll);
        sb.append(", yesterdayPlayed=");
        sb.append(this.f30O0);
        sb.append(", wins=");
        sb.append(this.OO);
        sb.append(", draws=");
        sb.append(this.IlI);
        sb.append(", losses=");
        sb.append(this.lIl);
        sb.append(", history=");
        sb.append(this.IIl);
        sb.append(", httpCode=");
        sb.append(this.llI);
        sb.append(", licenseInvalid=");
        sb.append(this.Ill);
        sb.append(", tampered=");
        sb.append(this.lII);
        sb.append(", error=");
        return Ill.II(sb, this.O0O, ")");
    }
}
