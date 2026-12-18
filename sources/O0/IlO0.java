package O0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IlO0 extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ int II;
    public final /* synthetic */ int Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ Object f16O0;
    public final /* synthetic */ int lI;
    public final /* synthetic */ Object ll;

    public IlO0(int i, int i2, Integer num, Integer num2) {
        this.Il = 0;
        this.lI = i;
        this.II = i2;
        this.ll = num;
        this.f16O0 = num2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0125  */
    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        String str;
        IIO0 iio0 = (IIO0) obj;
        switch (this.Il) {
            case 0:
                AbstractC0000a.OO0(iio0, "cur");
                C0007d0 c0007d0 = iio0.lII;
                int i = this.lI;
                if (i <= 0) {
                    i = c0007d0.f39O0;
                }
                int i2 = i;
                int i3 = this.II;
                if (i3 <= 0) {
                    i3 = c0007d0.OO;
                }
                int i4 = i3;
                Integer num = (Integer) this.ll;
                int iIntValue = num != null ? num.intValue() : c0007d0.IlI;
                Integer num2 = (Integer) this.f16O0;
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, null, null, null, null, C0007d0.Il(c0007d0, 0, 0, 0, 0, i2, i4, iIntValue, num2 != null ? num2.intValue() : c0007d0.lIl, null, null, 0, 0, 0L, 7951), null, 6143);
            case 1:
                AbstractC0000a.OO0(iio0, "cur");
                boolean z = ((C0) this.ll).O0O0;
                int i5 = this.lI;
                if (i5 <= 0) {
                    i5 = iio0.ll;
                }
                int i6 = i5;
                int i7 = this.II;
                if (i7 <= 0) {
                    i7 = iio0.f11O0;
                }
                int i8 = i7;
                if (((C0) this.ll).O0O0) {
                    str = iio0.lIl;
                } else {
                    String str2 = (String) this.f16O0;
                    AbstractC0000a.O0O(str2, "$status");
                    if (str2.length() > 0) {
                        str = (String) this.f16O0;
                    } else {
                        str = iio0.lIl;
                    }
                }
                String str3 = str;
                AbstractC0000a.Ill(str3);
                return IIO0.Il(iio0, true, z, false, i6, i8, 0, 0, str3, null, null, null, null, null, 8032);
            default:
                AbstractC0000a.OO0(iio0, "cur");
                List listLIlIlIl = X0.lIlIlIl(iio0.Ill.IlI, new String[]{",", ";", "\n"});
                ArrayList arrayList = new ArrayList(IlIlI.OO0OlI(listLIlIlIl));
                Iterator it = listLIlIlIl.iterator();
                while (it.hasNext()) {
                    arrayList.add(X0.llO0IlI((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    String str4 = (String) obj2;
                    if (str4.length() > 0 && !str4.equalsIgnoreCase((String) this.f16O0)) {
                        arrayList2.add(obj2);
                    }
                }
                lIlI liliIl = lIlI.Il(iio0.Ill, 0, false, null, O0Il.OOlIO0(arrayList2, ", ", null, null, null, 62), 63);
                C0007d0 c0007d1 = iio0.lII;
                int i9 = this.lI;
                if (i9 <= 0) {
                    i9 = c0007d1.f39O0;
                }
                int i10 = i9;
                int i11 = this.II;
                if (i11 <= 0) {
                    i11 = c0007d1.OO;
                }
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, (String) this.ll, null, null, liliIl, C0007d0.Il(c0007d1, 0, 0, 0, 0, i10, i11, 0, 0, null, null, 0, 0, 0L, 8143), O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, "[MUA CẦU THỦ] " + ((String) this.ll)), 40), 895);
        }
    }

    public /* synthetic */ IlO0(Object obj, int i, int i2, String str, int i3) {
        this.Il = i3;
        this.ll = obj;
        this.lI = i;
        this.II = i2;
        this.f16O0 = str;
    }
}
