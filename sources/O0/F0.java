package O0;

import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class F0 extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ int II;
    public final /* synthetic */ boolean Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ H0 f6O0;
    public final /* synthetic */ C0 OO;
    public final /* synthetic */ int lI;
    public final /* synthetic */ String ll;

    public F0(boolean z, int i, int i2, String str, H0 h0, C0 c0) {
        this.Il = z;
        this.lI = i;
        this.II = i2;
        this.ll = str;
        this.f6O0 = h0;
        this.OO = c0;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        IIO0 iio0 = (IIO0) obj;
        AbstractC0000a.OO0(iio0, "cur");
        int i = 0;
        boolean z = this.Il;
        int i2 = z ? 0 : iio0.ll;
        int i3 = z ? 0 : iio0.f11O0;
        int iMax = z ? 0 : Math.max(iio0.OO, this.lI);
        if (!z && (i = this.II) <= 0) {
            i = iio0.IlI;
        }
        int i4 = i;
        StringBuilder sb = new StringBuilder("[GOAT] ");
        String str = this.ll;
        sb.append(str);
        ArrayList arrayListIlIlII = O0Il.IlIlII(iio0.O0O, sb.toString());
        this.f6O0.getClass();
        return IIO0.Il(iio0, false, false, false, i2, i3, iMax, i4, str, null, null, null, null, H0.lIll(this.OO, arrayListIlIlII, 40), 3847);
    }
}
