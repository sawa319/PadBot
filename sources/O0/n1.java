package O0;

import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class n1 {
    public long IlI;
    public final int Il = 8;
    public final boolean[] lI = new boolean[8];
    public final float[] II = new float[8];
    public final float[] ll = new float[8];

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final float[] f54O0 = new float[8];
    public final float[] OO = new float[8];

    public final m1 II(int i, float f, float f2, float f3, float f4, long j) {
        int i2;
        if (i < 0 || i >= (i2 = this.Il)) {
            return null;
        }
        boolean[] zArr = this.lI;
        boolean z = zArr[i];
        int iIl = Il();
        this.II[i] = f;
        this.ll[i] = f2;
        this.f54O0[i] = AbstractC0000a.IlII(f3, 0.05f, 1.0f);
        this.OO[i] = AbstractC0000a.IlII(f4, 1.0f, 64.0f);
        if (z) {
            return lI(2, j);
        }
        if (iIl == 0) {
            this.IlI = j;
        }
        zArr[i] = true;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                i4 = -1;
                break;
            }
            if (zArr[i3]) {
                if (i3 == i) {
                    break;
                }
                i4++;
            }
            i3++;
        }
        return lI(iIl != 0 ? (i4 << 8) | 5 : 0, j);
    }

    public final int Il() {
        int i = 0;
        for (int i2 = 0; i2 < this.Il; i2++) {
            if (this.lI[i2]) {
                i++;
            }
        }
        return i;
    }

    public final ArrayList O0(long j) {
        m1 m1VarOO;
        ArrayList arrayList = new ArrayList();
        int i = this.Il;
        while (true) {
            i--;
            if (-1 >= i) {
                return arrayList;
            }
            if (this.lI[i] && (m1VarOO = OO(i, j)) != null) {
                arrayList.add(m1VarOO);
            }
        }
    }

    public final m1 OO(int i, long j) {
        int i2;
        if (i < 0 || i >= (i2 = this.Il)) {
            return null;
        }
        boolean[] zArr = this.lI;
        if (!zArr[i]) {
            return null;
        }
        int iIl = Il();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                i4 = -1;
                break;
            }
            if (zArr[i3]) {
                if (i3 == i) {
                    break;
                }
                i4++;
            }
            i3++;
        }
        m1 m1VarLI = lI(iIl > 1 ? (i4 << 8) | 6 : 1, j);
        zArr[i] = false;
        return m1VarLI;
    }

    public final m1 lI(int i, long j) {
        int iIl = Il();
        int[] iArr = new int[iIl];
        float[] fArr = new float[iIl];
        float[] fArr2 = new float[iIl];
        float[] fArr3 = new float[iIl];
        float[] fArr4 = new float[iIl];
        int i2 = 0;
        for (int i3 = 0; i3 < this.Il; i3++) {
            if (this.lI[i3]) {
                iArr[i2] = i3;
                fArr[i2] = this.II[i3];
                fArr2[i2] = this.ll[i3];
                fArr3[i2] = this.f54O0[i3];
                fArr4[i2] = this.OO[i3];
                i2++;
            }
        }
        return new m1(i, this.IlI, j, iArr, fArr, fArr2, fArr3, fArr4);
    }

    public final m1 ll(int i, float f, float f2, float f3, float f4, long j) {
        if (i < 0 || i >= this.Il) {
            return null;
        }
        if (!this.lI[i]) {
            return II(i, f, f2, f3, f4, j);
        }
        this.II[i] = f;
        this.ll[i] = f2;
        this.f54O0[i] = AbstractC0000a.IlII(f3, 0.05f, 1.0f);
        this.OO[i] = AbstractC0000a.IlII(f4, 1.0f, 64.0f);
        return lI(2, j);
    }
}
