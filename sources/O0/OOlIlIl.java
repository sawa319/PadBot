package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class OOlIlIl extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ int Il;
    public final /* synthetic */ OOlIO0l lI;

    public /* synthetic */ OOlIlIl(OOlIO0l oOlIO0l, int i) {
        this.Il = i;
        this.lI = oOlIO0l;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        IIO0 iio0 = (IIO0) obj;
        switch (this.Il) {
            case 0:
                AbstractC0000a.OO0(iio0, "cur");
                String str = this.lI.lI;
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, str, null, null, null, null, O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, "[SEC] " + str), 40), 3960);
            default:
                AbstractC0000a.OO0(iio0, "cur");
                OOlIO0l oOlIO0l = this.lI;
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, oOlIO0l.lI, null, null, null, null, O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, "[SEC] " + oOlIO0l.lI), 40), 3960);
        }
    }
}
