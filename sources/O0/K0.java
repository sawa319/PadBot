package O0;

import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class K0 {
    public final Intent II;
    public final String Il;
    public final String lI;

    public K0(String str, String str2, Intent intent) {
        AbstractC0000a.OO0(str, "packageName");
        AbstractC0000a.OO0(str2, "label");
        this.Il = str;
        this.lI = str2;
        this.II = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K0)) {
            return false;
        }
        K0 k0 = (K0) obj;
        return AbstractC0000a.lI(this.Il, k0.Il) && AbstractC0000a.lI(this.lI, k0.lI) && AbstractC0000a.lI(this.II, k0.II);
    }

    public final int hashCode() {
        return this.II.hashCode() + Ill.lI(this.Il.hashCode() * 31, 31, this.lI);
    }

    public final String toString() {
        return "RootManagerApp(packageName=" + this.Il + ", label=" + this.lI + ", launchIntent=" + this.II + ")";
    }
}
