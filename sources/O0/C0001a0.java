package O0;

import com.goat.app.MainActivity;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: O0.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class C0001a0 extends AbstractC0004c implements llO0lI {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il;
    public final /* synthetic */ boolean lI;

    public /* synthetic */ C0001a0(Object obj, boolean z, int i) {
        this.Il = i;
        this.II = obj;
        this.lI = z;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[LOOP:0: B:26:0x006b->B:37:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d1 A[LOOP:2: B:40:0x00a4->B:51:0x00d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:63:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4 A[SYNTHETIC] */
    @Override // O0.llO0lI
    public final Object II(Object obj, Object obj2) {
        Object next;
        String str;
        C0025m0 c0025m0;
        String str2;
        Object next2;
        String str3;
        String str4;
        switch (this.Il) {
            case 0:
                S0 s0 = (S0) obj;
                AbstractC0000a.OO0(s0, "res");
                MainActivity mainActivity = (MainActivity) this.II;
                mainActivity.IlII.post(new Z(mainActivity, s0, (IIO0) obj2, this.lI, 0));
                return lI0O.II;
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                AbstractC0000a.OO0(charSequence, "$this$$receiver");
                int iLI0OIl = X0.lI0OIl(charSequence, (char[]) this.II, iIntValue, this.lI);
                if (iLI0OIl < 0) {
                    return null;
                }
                return new C0025m0(Integer.valueOf(iLI0OIl), 1);
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                AbstractC0000a.OO0(charSequence2, "$this$$receiver");
                List list = (List) this.II;
                boolean z = this.lI;
                if (z || list.size() != 1) {
                    if (iIntValue2 < 0) {
                        iIntValue2 = 0;
                    }
                    boolean z2 = charSequence2 instanceof String;
                    int i = new O0IlO0I(iIntValue2, charSequence2.length(), 1).lI;
                    if (z2) {
                        if (iIntValue2 > i) {
                            c0025m0 = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        c0025m0 = new C0025m0(Integer.valueOf(iIntValue2), str3);
                                    } else if (iIntValue2 != i) {
                                        iIntValue2++;
                                    } else {
                                        c0025m0 = null;
                                    }
                                } while (!f1.IIllO0(str4, 0, (String) charSequence2, iIntValue2, str4.length(), z));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    c0025m0 = new C0025m0(Integer.valueOf(iIntValue2), str3);
                                } else if (iIntValue2 != i) {
                                    iIntValue2++;
                                } else {
                                    c0025m0 = null;
                                }
                            }
                        }
                    } else if (iIntValue2 > i) {
                        c0025m0 = null;
                    } else {
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    c0025m0 = new C0025m0(Integer.valueOf(iIntValue2), str);
                                } else if (iIntValue2 != i) {
                                    iIntValue2++;
                                } else {
                                    c0025m0 = null;
                                }
                            } while (!X0.O0IlII(str2, charSequence2, iIntValue2, str2.length(), z));
                            str = (String) next;
                            if (str != null) {
                                c0025m0 = new C0025m0(Integer.valueOf(iIntValue2), str);
                            } else if (iIntValue2 != i) {
                                iIntValue2++;
                            } else {
                                c0025m0 = null;
                            }
                        }
                    }
                } else {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int iIlO0lI = X0.IlO0lI(charSequence2, str5, iIntValue2, false, 4);
                    if (iIlO0lI < 0) {
                        c0025m0 = null;
                    } else {
                        c0025m0 = new C0025m0(Integer.valueOf(iIlO0lI), str5);
                    }
                }
                if (c0025m0 == null) {
                    return null;
                }
                return new C0025m0(c0025m0.Il, Integer.valueOf(((String) c0025m0.lI).length()));
        }
    }
}
