package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O0OO extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ int II;
    public final /* synthetic */ C0005c0 Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ Integer f27O0;
    public final /* synthetic */ int lI;
    public final /* synthetic */ Integer ll;

    public O0OO(C0005c0 c0005c0, int i, int i2, Integer num, Integer num2) {
        this.Il = c0005c0;
        this.lI = i;
        this.II = i2;
        this.ll = num;
        this.f27O0 = num2;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        IIO0 iio0 = (IIO0) obj;
        AbstractC0000a.OO0(iio0, "cur");
        C0005c0 c0005c0 = this.Il;
        int i = c0005c0.II;
        int i2 = c0005c0.ll;
        int i3 = i > i2 ? 1 : 0;
        int i4 = i == i2 ? 1 : 0;
        int i5 = i < i2 ? 1 : 0;
        C0007d0 c0007d0 = iio0.lII;
        int i6 = c0007d0.Il + 1;
        int i7 = c0005c0.Il;
        int iMax = Math.max(i6, i7);
        String str = c0005c0.lI;
        AbstractC0000a.OO0(str, "modeLabel");
        C0005c0 c0005c1 = new C0005c0(iMax, c0005c0.II, i2, str);
        int iMax2 = Math.max(iio0.OO, i7);
        int i8 = c0007d0.lI + i3;
        int i9 = c0007d0.II + i4;
        int i10 = c0007d0.ll + i5;
        int i11 = this.lI;
        if (i11 <= 0) {
            i11 = c0007d0.f39O0;
        }
        int i12 = i11;
        int i13 = this.II;
        if (i13 <= 0) {
            i13 = c0007d0.OO;
        }
        int i14 = i13;
        Integer num = this.ll;
        int iIntValue = num != null ? num.intValue() : c0007d0.IlI;
        Integer num2 = this.f27O0;
        return IIO0.Il(iio0, false, false, false, 0, 0, iMax2, 0, null, null, null, null, C0007d0.Il(c0007d0, i6, i8, i9, i10, i12, i14, iIntValue, num2 != null ? num2.intValue() : c0007d0.lIl, O0Il.llIIlI(O0Il.lIlIll(AbstractC0000a.O0O0O(c0005c1), c0007d0.IIl), 50), null, 0, 0, System.currentTimeMillis(), 3584), null, 6111);
    }
}
