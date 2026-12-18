package O0;

import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class OO0O extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ boolean II;
    public final /* synthetic */ T0 Il;
    public final /* synthetic */ long lI;

    public OO0O(T0 t0, long j, boolean z) {
        this.Il = t0;
        this.lI = j;
        this.II = z;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        String str;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        String str3;
        lIlI lili;
        List list;
        int i2;
        int i3;
        int i4;
        int i5;
        C0007d0 c0007d0Il;
        IIO0 iio0 = (IIO0) obj;
        AbstractC0000a.OO0(iio0, "cur");
        TimeZone timeZone = lIlIlI.Il;
        long jCurrentTimeMillis = System.currentTimeMillis();
        T0 t0 = this.Il;
        AbstractC0000a.OO0(t0, "server");
        String string = X0.llO0IlI(t0.Il).toString();
        if (string.length() == 0) {
            string = lIlIlI.lI(2, jCurrentTimeMillis);
        }
        C0007d0 c0007d0 = iio0.lII;
        boolean z4 = c0007d0.llI.length() == 0 || AbstractC0000a.lI(c0007d0.llI, string);
        int i6 = t0.II;
        if (i6 <= 0 && (i6 = c0007d0.lII) < 1) {
            i6 = 1;
        }
        int i7 = i6;
        int i8 = t0.lI;
        if (i8 < 0) {
            i8 = 0;
        }
        int i9 = t0.ll;
        int i10 = i9 < 0 ? 0 : i9;
        int i11 = t0.f31O0;
        if (i11 < 0) {
            i11 = 0;
        }
        int i12 = t0.OO;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = t0.IlI;
        if (i13 < 0) {
            i13 = 0;
        }
        long j = c0007d0.O0O;
        if ((!z4 || j <= this.lI) && (this.II || !z4 || c0007d0.Il <= i8)) {
            boolean z5 = (z4 || iio0.Il || iio0.II) ? false : true;
            int i14 = z5 ? 0 : iio0.ll;
            int i15 = z5 ? 0 : iio0.f11O0;
            int i16 = z5 ? 0 : iio0.OO;
            int i17 = z5 ? 0 : iio0.IlI;
            C0007d0 c0007d1 = new C0007d0(i8, i11, i12, i13, z4 ? c0007d0.f39O0 : 0, z4 ? c0007d0.OO : 0, z4 ? c0007d0.IlI : 0, z4 ? c0007d0.lIl : 0, O0Il.llIIlI(t0.lIl, 50), string, i10, i7, z4 ? j : 0L);
            str = null;
            i = 6023;
            z = false;
            z2 = false;
            z3 = false;
            str2 = null;
            str3 = null;
            lili = null;
            list = null;
            i2 = i14;
            i3 = i15;
            i4 = i16;
            i5 = i17;
            c0007d0Il = c0007d1;
        } else {
            i4 = 0;
            i5 = 0;
            c0007d0Il = C0007d0.Il(c0007d0, 0, 0, 0, 0, 0, 0, 0, 0, null, string, i10, i7, 0L, 4607);
            str = null;
            i = 6143;
            z = false;
            z2 = false;
            z3 = false;
            i2 = 0;
            i3 = 0;
            str2 = null;
            str3 = null;
            lili = null;
            list = null;
        }
        return IIO0.Il(iio0, z, z2, z3, i2, i3, i4, i5, str2, str3, str, lili, c0007d0Il, list, i);
    }
}
