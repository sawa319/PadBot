package O0;

import com.goat.app.RootStatus;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class J0 {
    public final String II;
    public final RootStatus Il;
    public final String lI;
    public final g1 ll;

    public /* synthetic */ J0(RootStatus rootStatus, String str) {
        this(rootStatus, str, "", g1.INTERACTIVE);
    }

    public final String Il() {
        int i = I0.Il[this.Il.ordinal()];
        if (i == 1) {
            return "Đã có quyền Root";
        }
        if (i == 2) {
            return "Bị từ chối quyền Root (Superuser denied)";
        }
        if (i == 3) {
            return "Hết thời gian chờ cấp quyền Root";
        }
        if (i == 4) {
            return "Thiết bị / giả lập chưa bật Root";
        }
        throw new C0019j0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J0)) {
            return false;
        }
        J0 j0 = (J0) obj;
        return this.Il == j0.Il && AbstractC0000a.lI(this.lI, j0.lI) && AbstractC0000a.lI(this.II, j0.II) && this.ll == j0.ll;
    }

    public final int hashCode() {
        return this.ll.hashCode() + Ill.lI(Ill.lI(this.Il.hashCode() * 31, 31, this.lI), 31, this.II);
    }

    public final String toString() {
        return "RootCheckResult(status=" + this.Il + ", detail=" + this.lI + ", suPath=" + this.II + ", suMode=" + this.ll + ")";
    }

    public J0(RootStatus rootStatus, String str, String str2, g1 g1Var) {
        AbstractC0000a.OO0(rootStatus, "status");
        AbstractC0000a.OO0(str, "detail");
        AbstractC0000a.OO0(str2, "suPath");
        AbstractC0000a.OO0(g1Var, "suMode");
        this.Il = rootStatus;
        this.lI = str;
        this.II = str2;
        this.ll = g1Var;
    }
}
