package O0;

/* JADX INFO: renamed from: O0.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0021k0 {
    public final String II;
    public final String IIl;
    public final boolean Il;
    public final String IlI;
    public final double Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final String f45O0;
    public final String O0O;
    public final String OO;
    public final String lI;
    public final String lII;
    public final String lIl;
    public final String ll;
    public final String llI;

    public C0021k0(boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, double d, String str10, String str11, int i) {
        String str12 = (i & 2) != 0 ? "" : str;
        String str13 = (i & 4) != 0 ? "" : str2;
        String str14 = (i & 8) != 0 ? "sepay" : str3;
        String str15 = (i & 16) != 0 ? "" : str4;
        String str16 = (i & 32) != 0 ? "" : str5;
        String str17 = (i & 64) != 0 ? "" : str6;
        String str18 = (i & 128) != 0 ? "" : str7;
        String str19 = (i & 256) != 0 ? "" : str8;
        String str20 = (i & 512) != 0 ? "" : str9;
        double d2 = (i & 1024) != 0 ? 0.0d : d;
        String str21 = (i & 2048) != 0 ? "" : str10;
        String str22 = (i & 4096) == 0 ? str11 : "";
        AbstractC0000a.OO0(str12, "orderId");
        AbstractC0000a.OO0(str13, "token");
        AbstractC0000a.OO0(str14, "paymentMethod");
        AbstractC0000a.OO0(str15, "bank");
        AbstractC0000a.OO0(str16, "account");
        AbstractC0000a.OO0(str17, "holder");
        AbstractC0000a.OO0(str18, "transferContent");
        AbstractC0000a.OO0(str19, "qrUrl");
        AbstractC0000a.OO0(str20, "binancePayId");
        AbstractC0000a.OO0(str21, "usdtExactStr");
        AbstractC0000a.OO0(str22, "error");
        this.Il = z;
        this.lI = str12;
        this.II = str13;
        this.ll = str14;
        this.f45O0 = str15;
        this.OO = str16;
        this.IlI = str17;
        this.lIl = str18;
        this.IIl = str19;
        this.llI = str20;
        this.Ill = d2;
        this.lII = str21;
        this.O0O = str22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0021k0)) {
            return false;
        }
        C0021k0 c0021k0 = (C0021k0) obj;
        return this.Il == c0021k0.Il && AbstractC0000a.lI(this.lI, c0021k0.lI) && AbstractC0000a.lI(this.II, c0021k0.II) && AbstractC0000a.lI(this.ll, c0021k0.ll) && AbstractC0000a.lI(this.f45O0, c0021k0.f45O0) && AbstractC0000a.lI(this.OO, c0021k0.OO) && AbstractC0000a.lI(this.IlI, c0021k0.IlI) && AbstractC0000a.lI(this.lIl, c0021k0.lIl) && AbstractC0000a.lI(this.IIl, c0021k0.IIl) && AbstractC0000a.lI(this.llI, c0021k0.llI) && Double.compare(this.Ill, c0021k0.Ill) == 0 && AbstractC0000a.lI(this.lII, c0021k0.lII) && AbstractC0000a.lI(this.O0O, c0021k0.O0O);
    }

    public final int hashCode() {
        return this.O0O.hashCode() + Ill.lI((Double.hashCode(this.Ill) + Ill.lI(Ill.lI(Ill.lI(Ill.lI(Ill.lI(Ill.lI(Ill.lI(Ill.lI(Ill.lI(Boolean.hashCode(this.Il) * 31, 31, this.lI), 31, this.II), 31, this.ll), 31, this.f45O0), 31, this.OO), 31, this.IlI), 31, this.lIl), 31, this.IIl), 31, this.llI)) * 31, 31, this.lII);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderCreateResult(ok=");
        sb.append(this.Il);
        sb.append(", orderId=");
        sb.append(this.lI);
        sb.append(", token=");
        sb.append(this.II);
        sb.append(", paymentMethod=");
        sb.append(this.ll);
        sb.append(", bank=");
        sb.append(this.f45O0);
        sb.append(", account=");
        sb.append(this.OO);
        sb.append(", holder=");
        sb.append(this.IlI);
        sb.append(", transferContent=");
        sb.append(this.lIl);
        sb.append(", qrUrl=");
        sb.append(this.IIl);
        sb.append(", binancePayId=");
        sb.append(this.llI);
        sb.append(", usdtAmount=");
        sb.append(this.Ill);
        sb.append(", usdtExactStr=");
        sb.append(this.lII);
        sb.append(", error=");
        return Ill.II(sb, this.O0O, ")");
    }
}
