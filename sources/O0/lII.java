package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lII {
    public final String II;
    public final String IIl;
    public final boolean Il;
    public final String IlI;
    public final String Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final String f48O0;
    public final long OO;
    public final boolean lI;
    public final String lII;
    public final String lIl;
    public final int ll;
    public final String llI;

    public lII(boolean z, boolean z2, String str, int i, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, int i2) {
        boolean z3 = (i2 & 1) != 0 ? false : z;
        boolean z4 = (i2 & 2) != 0 ? false : z2;
        String str9 = (i2 & 4) != 0 ? "" : str;
        int i3 = (i2 & 8) == 0 ? i : 0;
        String str10 = (i2 & 16) != 0 ? "" : str2;
        long j2 = (i2 & 32) != 0 ? 0L : j;
        String str11 = (i2 & 64) != 0 ? "" : str3;
        String str12 = (i2 & 128) != 0 ? "" : str4;
        String str13 = (i2 & 256) != 0 ? "/download" : str5;
        String str14 = (i2 & 512) != 0 ? "" : str6;
        String str15 = (i2 & 1024) != 0 ? "" : str7;
        String str16 = (i2 & 2048) == 0 ? str8 : "";
        AbstractC0000a.OO0(str9, "packageName");
        AbstractC0000a.OO0(str10, "versionName");
        AbstractC0000a.OO0(str11, "sha256");
        AbstractC0000a.OO0(str12, "updatedAt");
        AbstractC0000a.OO0(str13, "downloadUrl");
        AbstractC0000a.OO0(str14, "notes");
        AbstractC0000a.OO0(str15, "serverBaseUrl");
        AbstractC0000a.OO0(str16, "error");
        this.Il = z3;
        this.lI = z4;
        this.II = str9;
        this.ll = i3;
        this.f48O0 = str10;
        this.OO = j2;
        this.IlI = str11;
        this.lIl = str12;
        this.IIl = str13;
        this.llI = str14;
        this.Ill = str15;
        this.lII = str16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lII)) {
            return false;
        }
        lII lii = (lII) obj;
        return this.Il == lii.Il && this.lI == lii.lI && AbstractC0000a.lI(this.II, lii.II) && this.ll == lii.ll && AbstractC0000a.lI(this.f48O0, lii.f48O0) && this.OO == lii.OO && AbstractC0000a.lI(this.IlI, lii.IlI) && AbstractC0000a.lI(this.lIl, lii.lIl) && AbstractC0000a.lI(this.IIl, lii.IIl) && AbstractC0000a.lI(this.llI, lii.llI) && AbstractC0000a.lI(this.Ill, lii.Ill) && AbstractC0000a.lI(this.lII, lii.lII);
    }

    public final int hashCode() {
        return this.lII.hashCode() + Ill.lI(Ill.lI(Ill.lI(Ill.lI(Ill.lI((Long.hashCode(this.OO) + Ill.lI(Ill.Il(this.ll, Ill.lI((Boolean.hashCode(this.lI) + (Boolean.hashCode(this.Il) * 31)) * 31, 31, this.II), 31), 31, this.f48O0)) * 31, 31, this.IlI), 31, this.lIl), 31, this.IIl), 31, this.llI), 31, this.Ill);
    }

    public final String toString() {
        return "AppUpdateInfo(available=" + this.Il + ", hasUpdate=" + this.lI + ", packageName=" + this.II + ", versionCode=" + this.ll + ", versionName=" + this.f48O0 + ", sizeBytes=" + this.OO + ", sha256=" + this.IlI + ", updatedAt=" + this.lIl + ", downloadUrl=" + this.IIl + ", notes=" + this.llI + ", serverBaseUrl=" + this.Ill + ", error=" + this.lII + ")";
    }
}
