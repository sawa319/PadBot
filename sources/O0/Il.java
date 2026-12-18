package O0;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class Il extends AbstractC0004c implements IIlO0I, lI0OIl, llO0lI {
    public final /* synthetic */ int Il;
    public final /* synthetic */ Object lI;

    public /* synthetic */ Il(int i, Object obj) {
        this.Il = i;
        this.lI = obj;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    @Override // O0.llO0lI
    public Object II(Object obj, Object obj2) {
        IIlO0I iIlO0I;
        String str;
        S0 s0 = (S0) obj;
        IIO0 iio0 = (IIO0) obj2;
        AbstractC0000a.OO0(s0, "res");
        if (!((H0) this.lI).O00) {
            if (s0.Il) {
                if (iio0 != null) {
                    ((H0) this.lI).f9O0.lI(iio0);
                }
            } else if (s0.lII || s0.Ill) {
                iIlO0I = ((H0) this.lI).ll;
                if (iIlO0I != null) {
                    str = s0.O0O;
                    if (f1.lIlIO0(str)) {
                        str = "Gói bản quyền đã hết hạn hoặc bị thu hồi";
                    }
                    iIlO0I.lI(str);
                }
            } else {
                C0016i c0016i = C0016i.Il;
                if (C0016i.IlII(s0.O0O)) {
                    iIlO0I = ((H0) this.lI).ll;
                    if (iIlO0I != null) {
                        str = s0.O0O;
                        if (f1.lIlIO0(str)) {
                            str = "Gói bản quyền đã hết hạn hoặc bị thu hồi";
                        }
                        iIlO0I.lI(str);
                    }
                }
            }
        }
        return lI0O.II;
    }

    @Override // O0.lI0OIl
    public Object Il() {
        Process processIlIl = null;
        try {
            try {
                processIlIl = C0050z0.Il.IlIl(O0Il.OOlIO0((List) this.lI, "; ", null, null, O0O.O0O0, 30).concat(" 2>/dev/null || true"), true, false);
                if (!AbstractC0000a.lIllIl(processIlIl, 2L, TimeUnit.SECONDS)) {
                    AbstractC0000a.lI0O(processIlIl);
                }
                try {
                    processIlIl.getInputStream().close();
                } catch (Exception unused) {
                }
                try {
                    processIlIl.getOutputStream().close();
                } catch (Exception unused2) {
                }
                processIlIl.getErrorStream().close();
            } catch (Exception unused3) {
                if (processIlIl != null) {
                    try {
                        processIlIl.getInputStream().close();
                    } catch (Exception unused4) {
                    }
                    try {
                        processIlIl.getOutputStream().close();
                    } catch (Exception unused5) {
                    }
                    processIlIl.getErrorStream().close();
                }
            } finally {
                if (processIlIl != null) {
                    try {
                        processIlIl.getInputStream().close();
                    } catch (Exception unused6) {
                    }
                    try {
                        processIlIl.getOutputStream().close();
                    } catch (Exception unused7) {
                    }
                    try {
                        processIlIl.getErrorStream().close();
                    } catch (Exception unused8) {
                    }
                }
                C0050z0.Ill.set(false);
            }
        } catch (Exception unused9) {
        }
        return lI0O.II;
    }

    @Override // O0.IIlO0I
    public Object lI(Object obj) {
        switch (this.Il) {
            case 0:
                return obj == ((O0) this.lI) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                IIO0 iio0 = (IIO0) obj;
                AbstractC0000a.OO0(iio0, "cur");
                lIlI lili = iio0.Ill;
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, null, null, null, lIlI.Il(lili, 0, false, IlO0l.Il(lili.OO.II(), false, 0, 0, 0L, 0L, null, 55), null, 95), null, O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, "[HẸN GIỜ] Bỏ qua lượt " + ((IlO0l) this.lI).lI() + " vì chưa kích hoạt bản quyền"), 40), 3071);
            case 2:
            default:
                O0IlO0I o0IlO0I = (O0IlO0I) obj;
                AbstractC0000a.OO0(o0IlO0I, "it");
                return X0.llIIllI((CharSequence) this.lI, o0IlO0I);
            case 3:
                IIO0 iio1 = (IIO0) obj;
                AbstractC0000a.OO0(iio1, "cur");
                IOException iOException = (IOException) this.lI;
                List listO0O0OO = O0Il.O0O0OO(O0Il.IlIlII(iio1.O0O, "[ERR] " + iOException.getMessage()), 40);
                String message = iOException.getMessage();
                if (message == null) {
                    message = "Không tìm thấy quyền Root (su)";
                }
                return IIO0.Il(iio1, false, false, false, 0, 0, 0, 0, message, null, null, null, null, listO0O0OO, 3960);
        }
    }
}
