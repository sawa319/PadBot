package O0;

import java.util.List;

/* JADX INFO: renamed from: O0.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0007d0 {
    public final int II;
    public final List IIl;
    public final int Il;
    public final int IlI;
    public final int Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final int f39O0;
    public final long O0O;
    public final int OO;
    public final int lI;
    public final int lII;
    public final int lIl;
    public final int ll;
    public final String llI;

    public C0007d0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, List list, String str, int i9, int i10, long j) {
        AbstractC0000a.OO0(list, "history");
        AbstractC0000a.OO0(str, "statsDayKey");
        this.Il = i;
        this.lI = i2;
        this.II = i3;
        this.ll = i4;
        this.f39O0 = i5;
        this.OO = i6;
        this.IlI = i7;
        this.lIl = i8;
        this.IIl = list;
        this.llI = str;
        this.Ill = i9;
        this.lII = i10;
        this.O0O = j;
    }

    public static C0007d0 Il(C0007d0 c0007d0, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, List list, String str, int i9, int i10, long j, int i11) {
        int i12 = (i11 & 1) != 0 ? c0007d0.Il : i;
        int i13 = (i11 & 2) != 0 ? c0007d0.lI : i2;
        int i14 = (i11 & 4) != 0 ? c0007d0.II : i3;
        int i15 = (i11 & 8) != 0 ? c0007d0.ll : i4;
        int i16 = (i11 & 16) != 0 ? c0007d0.f39O0 : i5;
        int i17 = (i11 & 32) != 0 ? c0007d0.OO : i6;
        int i18 = (i11 & 64) != 0 ? c0007d0.IlI : i7;
        int i19 = (i11 & 128) != 0 ? c0007d0.lIl : i8;
        List list2 = (i11 & 256) != 0 ? c0007d0.IIl : list;
        String str2 = (i11 & 512) != 0 ? c0007d0.llI : str;
        int i20 = (i11 & 1024) != 0 ? c0007d0.Ill : i9;
        int i21 = (i11 & 2048) != 0 ? c0007d0.lII : i10;
        long j2 = (i11 & 4096) != 0 ? c0007d0.O0O : j;
        c0007d0.getClass();
        AbstractC0000a.OO0(list2, "history");
        AbstractC0000a.OO0(str2, "statsDayKey");
        return new C0007d0(i12, i13, i14, i15, i16, i17, i18, i19, list2, str2, i20, i21, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0007d0)) {
            return false;
        }
        C0007d0 c0007d0 = (C0007d0) obj;
        return this.Il == c0007d0.Il && this.lI == c0007d0.lI && this.II == c0007d0.II && this.ll == c0007d0.ll && this.f39O0 == c0007d0.f39O0 && this.OO == c0007d0.OO && this.IlI == c0007d0.IlI && this.lIl == c0007d0.lIl && AbstractC0000a.lI(this.IIl, c0007d0.IIl) && AbstractC0000a.lI(this.llI, c0007d0.llI) && this.Ill == c0007d0.Ill && this.lII == c0007d0.lII && this.O0O == c0007d0.O0O;
    }

    public final int hashCode() {
        return Long.hashCode(this.O0O) + Ill.Il(this.lII, Ill.Il(this.Ill, Ill.lI((this.IIl.hashCode() + Ill.Il(this.lIl, Ill.Il(this.IlI, Ill.Il(this.OO, Ill.Il(this.f39O0, Ill.Il(this.ll, Ill.Il(this.II, Ill.Il(this.lI, Integer.hashCode(this.Il) * 31, 31), 31), 31), 31), 31), 31), 31)) * 31, 31, this.llI), 31), 31);
    }

    public final String toString() {
        return "MatchStats(played=" + this.Il + ", wins=" + this.lI + ", draws=" + this.II + ", losses=" + this.ll + ", coins=" + this.f39O0 + ", gems=" + this.OO + ", coinsEarned=" + this.IlI + ", gemsEarned=" + this.lIl + ", history=" + this.IIl + ", statsDayKey=" + this.llI + ", yesterdayPlayed=" + this.Ill + ", dailyLimit=" + this.lII + ", lastLocalResultAtMs=" + this.O0O + ")";
    }

    public /* synthetic */ C0007d0(int i, int i2, int i3, String str) {
        this(0, 0, 0, 0, 0, 0, 0, 0, lIllIl.Il, (i3 & 512) != 0 ? "" : str, (i3 & 1024) != 0 ? 0 : i, (i3 & 2048) != 0 ? 240 : i2, 0L);
    }
}
