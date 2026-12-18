package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class O0IlIlI extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ int II;
    public final /* synthetic */ int Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ long f24O0;
    public final /* synthetic */ U0 OO;
    public final /* synthetic */ int lI;
    public final /* synthetic */ String ll;

    public O0IlIlI(int i, int i2, int i3, String str, long j, U0 u0) {
        this.Il = i;
        this.lI = i2;
        this.II = i3;
        this.ll = str;
        this.f24O0 = j;
        this.OO = u0;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        IIO0 iio0 = (IIO0) obj;
        AbstractC0000a.OO0(iio0, "cur");
        U0 u0 = this.OO;
        int i = u0.II;
        StringBuilder sb = new StringBuilder("[GOAT] Lõi bot bị hệ thống đóng đột ngột (SIGKILL 137) ở trận ");
        int i2 = this.Il;
        sb.append(i2);
        sb.append("/");
        int i3 = this.lI;
        sb.append(i3);
        sb.append(" — tự động chạy lại sau ");
        sb.append(this.f24O0);
        sb.append("s (");
        sb.append(i);
        sb.append("/");
        sb.append(u0.ll);
        sb.append(")");
        return IIO0.Il(iio0, false, false, true, i2, i3, this.II, i3, this.ll, null, null, null, null, O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, sb.toString()), 40), 3840);
    }
}
