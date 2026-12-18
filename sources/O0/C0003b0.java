package O0;

/* JADX INFO: renamed from: O0.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0003b0 extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ int Il;
    public final /* synthetic */ boolean lI;

    public /* synthetic */ C0003b0(boolean z, int i) {
        this.Il = i;
        this.lI = z;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        IIO0 iio0 = (IIO0) obj;
        switch (this.Il) {
            case 0:
                AbstractC0000a.OO0(iio0, "cur");
                IlO0l ilO0lII = iio0.Ill.OO.II();
                boolean z = this.lI;
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, null, null, null, lIlI.Il(iio0.Ill, 0, false, IlO0l.Il(ilO0lII, z, 0, 0, 0L, 0L, z ? "" : ilO0lII.OO, 22), null, 95), null, null, 7167);
            default:
                AbstractC0000a.OO0(iio0, "cur");
                boolean z2 = this.lI;
                return IIO0.Il(iio0, false, false, false, z2 ? 0 : iio0.ll, z2 ? 0 : iio0.f11O0, z2 ? 0 : iio0.OO, z2 ? 0 : iio0.IlI, "Đã dừng", null, null, null, null, null, 7936);
        }
    }
}
