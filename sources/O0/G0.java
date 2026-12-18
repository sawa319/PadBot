package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class G0 extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ IlII II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ int lI;

    public G0(int i, int i2, IlII ilII) {
        this.Il = i;
        this.lI = i2;
        this.II = ilII;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        String str;
        IIO0 iio0 = (IIO0) obj;
        AbstractC0000a.OO0(iio0, "cur");
        int i = this.Il;
        int i2 = i + 1;
        int i3 = this.lI;
        if (i > 0) {
            str = "Đang tiếp tục từ trận " + i2 + "/" + i3 + "...";
        } else {
            str = "Đang khởi động...";
        }
        return IIO0.Il(iio0, false, false, true, i2, i3, i, i3, str, null, null, lIlI.Il(this.II.Il, 0, false, iio0.Ill.OO, null, 95), null, null, 6912);
    }
}
