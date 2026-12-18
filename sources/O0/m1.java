package O0;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class m1 {
    public final long II;
    public final int Il;
    public final float[] IlI;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final float[] f53O0;
    public final float[] OO;
    public final long lI;
    public final float[] lIl;
    public final int[] ll;

    public m1(int i, long j, long j2, int[] iArr, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        this.Il = i;
        this.lI = j;
        this.II = j2;
        this.ll = iArr;
        this.f53O0 = fArr;
        this.OO = fArr2;
        this.IlI = fArr3;
        this.lIl = fArr4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return this.Il == m1Var.Il && this.lI == m1Var.lI && this.II == m1Var.II && AbstractC0000a.lI(this.ll, m1Var.ll) && AbstractC0000a.lI(this.f53O0, m1Var.f53O0) && AbstractC0000a.lI(this.OO, m1Var.OO) && AbstractC0000a.lI(this.IlI, m1Var.IlI) && AbstractC0000a.lI(this.lIl, m1Var.lIl);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.lIl) + ((Arrays.hashCode(this.IlI) + ((Arrays.hashCode(this.OO) + ((Arrays.hashCode(this.f53O0) + ((Arrays.hashCode(this.ll) + ((Long.hashCode(this.II) + ((Long.hashCode(this.lI) + (Integer.hashCode(this.Il) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Frame(action=" + this.Il + ", downTimeMs=" + this.lI + ", eventTimeMs=" + this.II + ", pointerIds=" + Arrays.toString(this.ll) + ", xs=" + Arrays.toString(this.f53O0) + ", ys=" + Arrays.toString(this.OO) + ", pressures=" + Arrays.toString(this.IlI) + ", majors=" + Arrays.toString(this.lIl) + ")";
    }
}
