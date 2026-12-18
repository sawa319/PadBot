package O0;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IIO0 {
    public final boolean II;
    public final String IIl;
    public final boolean Il;
    public final int IlI;
    public final lIlI Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final int f11O0;
    public final List O0O;
    public final int OO;
    public final boolean lI;
    public final C0007d0 lII;
    public final String lIl;
    public final int ll;
    public final String llI;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ IIO0(int i, String str, boolean z) {
        int i2 = 0;
        this(false, false, (i & 4) != 0 ? false : z, 0, 0, 0, 0, (i & 128) != 0 ? "Sẵn sàng" : str, "", "", new lIlI(lIll.lI, 10, -1, false, true, new IlO0l(false, 8, 0, 0L, 0L, ""), ""), new C0007d0(i2, i2, 8191, null), lIllIl.Il);
    }

    public static IIO0 Il(IIO0 iio0, boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, String str, String str2, String str3, lIlI lili, C0007d0 c0007d0, List list, int i5) {
        boolean z4 = (i5 & 1) != 0 ? iio0.Il : z;
        boolean z5 = (i5 & 2) != 0 ? iio0.lI : z2;
        boolean z6 = (i5 & 4) != 0 ? iio0.II : z3;
        int i6 = (i5 & 8) != 0 ? iio0.ll : i;
        int i7 = (i5 & 16) != 0 ? iio0.f11O0 : i2;
        int i8 = (i5 & 32) != 0 ? iio0.OO : i3;
        int i9 = (i5 & 64) != 0 ? iio0.IlI : i4;
        String str4 = (i5 & 128) != 0 ? iio0.lIl : str;
        String str5 = (i5 & 256) != 0 ? iio0.IIl : str2;
        String str6 = (i5 & 512) != 0 ? iio0.llI : str3;
        lIlI lili2 = (i5 & 1024) != 0 ? iio0.Ill : lili;
        C0007d0 c0007d1 = (i5 & 2048) != 0 ? iio0.lII : c0007d0;
        List list2 = (i5 & 4096) != 0 ? iio0.O0O : list;
        iio0.getClass();
        AbstractC0000a.OO0(str4, "statusText");
        AbstractC0000a.OO0(str5, "licenseInvalidatedReason");
        AbstractC0000a.OO0(str6, "licenseNoticeReason");
        AbstractC0000a.OO0(lili2, "config");
        AbstractC0000a.OO0(c0007d1, "stats");
        AbstractC0000a.OO0(list2, "logs");
        return new IIO0(z4, z5, z6, i6, i7, i8, i9, str4, str5, str6, lili2, c0007d1, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IIO0)) {
            return false;
        }
        IIO0 iio0 = (IIO0) obj;
        return this.Il == iio0.Il && this.lI == iio0.lI && this.II == iio0.II && this.ll == iio0.ll && this.f11O0 == iio0.f11O0 && this.OO == iio0.OO && this.IlI == iio0.IlI && AbstractC0000a.lI(this.lIl, iio0.lIl) && AbstractC0000a.lI(this.IIl, iio0.IIl) && AbstractC0000a.lI(this.llI, iio0.llI) && AbstractC0000a.lI(this.Ill, iio0.Ill) && AbstractC0000a.lI(this.lII, iio0.lII) && AbstractC0000a.lI(this.O0O, iio0.O0O);
    }

    public final int hashCode() {
        return this.O0O.hashCode() + ((this.lII.hashCode() + ((this.Ill.hashCode() + Ill.lI(Ill.lI(Ill.lI(Ill.Il(this.IlI, Ill.Il(this.OO, Ill.Il(this.f11O0, Ill.Il(this.ll, (Boolean.hashCode(this.II) + ((Boolean.hashCode(this.lI) + (Boolean.hashCode(this.Il) * 31)) * 31)) * 31, 31), 31), 31), 31), 31, this.lIl), 31, this.IIl), 31, this.llI)) * 31)) * 31);
    }

    public final String toString() {
        return "BotUiState(running=" + this.Il + ", paused=" + this.lI + ", busy=" + this.II + ", currentMatch=" + this.ll + ", totalMatches=" + this.f11O0 + ", completedMatches=" + this.OO + ", sessionTarget=" + this.IlI + ", statusText=" + this.lIl + ", licenseInvalidatedReason=" + this.IIl + ", licenseNoticeReason=" + this.llI + ", config=" + this.Ill + ", stats=" + this.lII + ", logs=" + this.O0O + ")";
    }

    public IIO0(boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, String str, String str2, String str3, lIlI lili, C0007d0 c0007d0, List list) {
        AbstractC0000a.OO0(str, "statusText");
        AbstractC0000a.OO0(str2, "licenseInvalidatedReason");
        AbstractC0000a.OO0(str3, "licenseNoticeReason");
        AbstractC0000a.OO0(lili, "config");
        AbstractC0000a.OO0(c0007d0, "stats");
        AbstractC0000a.OO0(list, "logs");
        this.Il = z;
        this.lI = z2;
        this.II = z3;
        this.ll = i;
        this.f11O0 = i2;
        this.OO = i3;
        this.IlI = i4;
        this.lIl = str;
        this.IIl = str2;
        this.llI = str3;
        this.Ill = lili;
        this.lII = c0007d0;
        this.O0O = list;
    }
}
