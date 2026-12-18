package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class E0 extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ String II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ boolean lI;

    public /* synthetic */ E0(int i, String str, boolean z) {
        this.Il = i;
        this.lI = z;
        this.II = str;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        IIO0 iio0 = (IIO0) obj;
        switch (this.Il) {
            case 0:
                AbstractC0000a.OO0(iio0, "cur");
                String str = this.II;
                if (f1.lIlIO0(str)) {
                    str = iio0.lIl;
                }
                String str2 = str;
                AbstractC0000a.O0O(str2, "ifBlank(...)");
                return IIO0.Il(iio0, true, this.lI, false, 0, 0, 0, 0, str2, null, null, null, null, null, 8056);
            default:
                AbstractC0000a.OO0(iio0, "state");
                return IIO0.Il(iio0, true, this.lI, false, 0, 0, 0, 0, this.II, null, null, null, null, null, 8056);
        }
    }
}
