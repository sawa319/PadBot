package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lIlI {
    public final int II;
    public final lIll Il;
    public final String IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final boolean f49O0;
    public final IlO0l OO;
    public final int lI;
    public final boolean ll;

    public lIlI(lIll lill, int i, int i2, boolean z, boolean z2, IlO0l ilO0l, String str) {
        AbstractC0000a.OO0(lill, "mode");
        AbstractC0000a.OO0(ilO0l, "dailySchedule");
        AbstractC0000a.OO0(str, "transferSearch");
        this.Il = lill;
        this.lI = i;
        this.II = i2;
        this.ll = z;
        this.f49O0 = z2;
        this.OO = ilO0l;
        this.IlI = str;
    }

    public static lIlI Il(lIlI lili, int i, boolean z, IlO0l ilO0l, String str, int i2) {
        lIll lill = lili.Il;
        if ((i2 & 2) != 0) {
            i = lili.lI;
        }
        int i3 = i;
        int i4 = lili.II;
        boolean z2 = lili.ll;
        if ((i2 & 16) != 0) {
            z = lili.f49O0;
        }
        boolean z3 = z;
        if ((i2 & 32) != 0) {
            ilO0l = lili.OO;
        }
        IlO0l ilO0l2 = ilO0l;
        if ((i2 & 64) != 0) {
            str = lili.IlI;
        }
        String str2 = str;
        lili.getClass();
        AbstractC0000a.OO0(lill, "mode");
        AbstractC0000a.OO0(ilO0l2, "dailySchedule");
        AbstractC0000a.OO0(str2, "transferSearch");
        return new lIlI(lill, i3, i4, z2, z3, ilO0l2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lIlI)) {
            return false;
        }
        lIlI lili = (lIlI) obj;
        return this.Il == lili.Il && this.lI == lili.lI && this.II == lili.II && this.ll == lili.ll && this.f49O0 == lili.f49O0 && AbstractC0000a.lI(this.OO, lili.OO) && AbstractC0000a.lI(this.IlI, lili.IlI);
    }

    public final int hashCode() {
        return this.IlI.hashCode() + ((this.OO.hashCode() + ((Boolean.hashCode(this.f49O0) + ((Boolean.hashCode(this.ll) + Ill.Il(this.II, Ill.Il(this.lI, this.Il.hashCode() * 31, 31), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BotConfig(mode=");
        sb.append(this.Il);
        sb.append(", matches=");
        sb.append(this.lI);
        sb.append(", rotationDeg=");
        sb.append(this.II);
        sb.append(", dryRun=");
        sb.append(this.ll);
        sb.append(", bubbleEnabled=");
        sb.append(this.f49O0);
        sb.append(", dailySchedule=");
        sb.append(this.OO);
        sb.append(", transferSearch=");
        return Ill.II(sb, this.IlI, ")");
    }
}
