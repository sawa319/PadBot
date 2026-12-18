package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IlII {
    public final String II;
    public final lIlI Il;
    public final int IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final String f13O0;
    public final boolean OO;
    public final String lI;
    public final String ll;

    public IlII(lIlI lili, String str, String str2, String str3, String str4, boolean z, int i) {
        this.Il = lili;
        this.lI = str;
        this.II = str2;
        this.ll = str3;
        this.f13O0 = str4;
        this.OO = z;
        this.IlI = i;
    }

    public static IlII Il(IlII ilII, lIlI lili, int i, int i2) {
        if ((i2 & 1) != 0) {
            lili = ilII.Il;
        }
        lIlI lili2 = lili;
        if ((i2 & 64) != 0) {
            i = ilII.IlI;
        }
        AbstractC0000a.OO0(lili2, "config");
        String str = ilII.lI;
        AbstractC0000a.OO0(str, "serverUrl");
        String str2 = ilII.II;
        AbstractC0000a.OO0(str2, "licenseKey");
        String str3 = ilII.ll;
        AbstractC0000a.OO0(str3, "deviceId");
        String str4 = ilII.f13O0;
        AbstractC0000a.OO0(str4, "hwFp");
        return new IlII(lili2, str, str2, str3, str4, ilII.OO, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IlII)) {
            return false;
        }
        IlII ilII = (IlII) obj;
        return AbstractC0000a.lI(this.Il, ilII.Il) && AbstractC0000a.lI(this.lI, ilII.lI) && AbstractC0000a.lI(this.II, ilII.II) && AbstractC0000a.lI(this.ll, ilII.ll) && AbstractC0000a.lI(this.f13O0, ilII.f13O0) && this.OO == ilII.OO && this.IlI == ilII.IlI && AbstractC0000a.lI(null, null);
    }

    public final int hashCode() {
        return Ill.Il(this.IlI, (Boolean.hashCode(this.OO) + Ill.lI(Ill.lI(Ill.lI(Ill.lI(this.Il.hashCode() * 31, 31, this.lI), 31, this.II), 31, this.ll), 31, this.f13O0)) * 31, 31);
    }

    public final String toString() {
        return "BotLaunchParams(config=" + this.Il + ", serverUrl=" + this.lI + ", licenseKey=" + this.II + ", deviceId=" + this.ll + ", hwFp=" + this.f13O0 + ", isEmulator=" + this.OO + ", startCompleted=" + this.IlI + ", hostBridge=null)";
    }
}
