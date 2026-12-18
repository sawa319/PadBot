package O0;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lIllIlI extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ int Il;
    public final /* synthetic */ J0 lI;

    public /* synthetic */ lIllIlI(J0 j0, int i) {
        this.Il = i;
        this.lI = j0;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        switch (this.Il) {
            case 0:
                IIO0 iio0 = (IIO0) obj;
                AbstractC0000a.OO0(iio0, "cur");
                J0 j0 = this.lI;
                String strIl = j0.Il();
                String strIl2 = j0.Il();
                StringBuilder sb = new StringBuilder("[ROOT] ");
                sb.append(strIl2);
                sb.append(" (");
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, strIl, null, null, null, null, O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, Ill.II(sb, j0.lI, ")")), 40), 3960);
            case 1:
                IIO0 iio1 = (IIO0) obj;
                AbstractC0000a.OO0(iio1, "cur");
                J0 j1 = this.lI;
                String strIl3 = j1.Il();
                String strIl4 = j1.Il();
                StringBuilder sb2 = new StringBuilder("[ROOT] ");
                sb2.append(strIl4);
                sb2.append(" (");
                return IIO0.Il(iio1, false, false, false, 0, 0, 0, 0, strIl3, null, null, null, null, O0Il.O0O0OO(O0Il.IlIlII(iio1.O0O, Ill.II(sb2, j1.lI, ")")), 40), 3960);
            default:
                IIO0 iio2 = (IIO0) obj;
                AbstractC0000a.OO0(iio2, "cur");
                if (iio2.Il) {
                    return iio2;
                }
                J0 j2 = this.lI;
                String strIl5 = j2.Il();
                String strIl6 = j2.Il();
                StringBuilder sb3 = new StringBuilder("[ROOT] ");
                sb3.append(strIl6);
                sb3.append(" (");
                return IIO0.Il(iio2, false, false, false, 0, 0, 0, 0, strIl5, null, null, null, null, O0Il.O0O0OO(O0Il.IlIlII(iio2.O0O, Ill.II(sb3, j2.lI, ")")), 40), 3960);
        }
    }
}
