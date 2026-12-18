package O0;

import android.content.Intent;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.Toast;
import com.goat.app.GoatForegroundService;
import com.goat.app.MainActivity;
import com.goat.app.RootStatus;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class IIlO0 extends AbstractC0004c implements IIlO0I {
    public final /* synthetic */ Object II;
    public final /* synthetic */ int Il = 0;
    public final /* synthetic */ long lI;

    public IIlO0(long j, String str) {
        this.lI = j;
        this.II = str;
    }

    @Override // O0.IIlO0I
    public final Object lI(Object obj) {
        switch (this.Il) {
            case 0:
                IIO0 iio0 = (IIO0) obj;
                AbstractC0000a.OO0(iio0, "cur");
                IlO0l ilO0lII = iio0.Ill.OO.II();
                return IIO0.Il(iio0, false, false, false, 0, 0, 0, 0, null, null, null, lIlI.Il(iio0.Ill, 0, false, IlO0l.Il(ilO0lII, false, 0, 0, this.lI, 0L, (String) this.II, 23), null, 95), null, O0Il.O0O0OO(O0Il.IlIlII(iio0.O0O, "[HẸN GIỜ] Bỏ qua lượt " + ilO0lII.lI() + " vì bot đang chạy"), 40), 3071);
            default:
                final int iIntValue = ((Number) obj).intValue();
                final GoatForegroundService goatForegroundService = (GoatForegroundService) this.II;
                Handler handler = goatForegroundService.Il;
                final long j = this.lI;
                handler.post(new Runnable() { // from class: O0.IIlIlIl
                    /* JADX WARN: Code duplicated, block: B:66:0x01b7  */
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        U0 u0;
                        GoatForegroundService goatForegroundService2 = goatForegroundService;
                        long j2 = j;
                        int i2 = iIntValue;
                        AbstractC0000a.OO0(goatForegroundService2, "this$0");
                        if (goatForegroundService2.OO0 || goatForegroundService2.O00 != j2) {
                            return;
                        }
                        goatForegroundService2.O00 = 0L;
                        goatForegroundService2.lII = false;
                        goatForegroundService2.OO();
                        if (i2 != 137) {
                            i = i2;
                        } else {
                            H0 h0 = goatForegroundService2.ll;
                            if (h0 == null) {
                                AbstractC0000a.llO0Il("runner");
                                throw null;
                            }
                            if (h0.Ill) {
                                i = i2;
                            } else {
                                H0 h1 = goatForegroundService2.ll;
                                if (h1 == null) {
                                    AbstractC0000a.llO0Il("runner");
                                    throw null;
                                }
                                if (h1.lII.length() == 0) {
                                    C0016i c0016i = C0016i.Il;
                                    if (!f1.lIlIO0(C0016i.lII(goatForegroundService2))) {
                                        IIO0 iio0LI = lI0O.lI(goatForegroundService2);
                                        IlII ilIILIl = goatForegroundService2.llI;
                                        if (ilIILIl == null) {
                                            ilIILIl = goatForegroundService2.lIl(null);
                                        }
                                        int iLIll = AbstractC0000a.lIll(Math.max(iio0LI.IlI, Math.max(iio0LI.f11O0, ilIILIl.Il.lI)), 1, 100);
                                        int i3 = iio0LI.OO;
                                        if (i3 < 0 || i3 >= iLIll) {
                                            i = i2;
                                        } else {
                                            V0 v0 = goatForegroundService2.IIll;
                                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                                            H0 h2 = goatForegroundService2.ll;
                                            if (h2 == null) {
                                                AbstractC0000a.llO0Il("runner");
                                                throw null;
                                            }
                                            long j3 = h2.O0O;
                                            synchronized (v0) {
                                                while (true) {
                                                    try {
                                                        if (!(!v0.OO.isEmpty())) {
                                                            i = i2;
                                                            break;
                                                        }
                                                        O00 o00 = v0.OO;
                                                        if (!o00.isEmpty()) {
                                                            i = i2;
                                                            if (jElapsedRealtime - ((Number) o00.lI[o00.Il]).longValue() <= v0.Il) {
                                                                break;
                                                            }
                                                            v0.OO.lIl();
                                                            i2 = i;
                                                        } else {
                                                            throw new NoSuchElementException("ArrayDeque is empty.");
                                                        }
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                if (j3 < v0.II) {
                                                    int i4 = v0.IlI + 1;
                                                    v0.IlI = i4;
                                                    if (i4 >= v0.ll) {
                                                        u0 = new U0(v0.OO.II, v0.lI, "fast_death_loop");
                                                    }
                                                } else {
                                                    v0.IlI = 0;
                                                }
                                                O00 o01 = v0.OO;
                                                int i5 = o01.II;
                                                int i6 = v0.lI;
                                                if (i5 >= i6) {
                                                    u0 = new U0(i5, i6, "rate_limited");
                                                } else {
                                                    o01.II(Long.valueOf(jElapsedRealtime));
                                                    int i7 = v0.OO.II;
                                                    long[] jArr = v0.f33O0;
                                                    AbstractC0000a.OO0(jArr, "<this>");
                                                    u0 = new U0(true, jArr[AbstractC0000a.lIll(i7 - 1, 0, jArr.length - 1)], i7, v0.lI, "scheduled");
                                                }
                                            }
                                            if (u0.Il) {
                                                int i8 = iio0LI.OO;
                                                int i9 = iLIll - 1;
                                                if (i9 < 0) {
                                                    i9 = 0;
                                                }
                                                int iLIll2 = AbstractC0000a.lIll(i8, 0, i9);
                                                int i10 = iLIll2 + 1;
                                                long jLlII = AbstractC0000a.llII((u0.lI + 500) / 1000, 1L);
                                                goatForegroundService2.Il(lI0O.O0(goatForegroundService2, true, new O0IlIlI(i10, iLIll, iLIll2, "Tự khôi phục trận " + i10 + "/" + iLIll + " sau " + jLlII + "s (" + u0.II + "/" + u0.ll + ")...", jLlII, u0)));
                                                IlII ilIIIl = IlII.Il(ilIILIl, lIlI.Il(iio0LI.Ill, iLIll, false, null, null, 125), iLIll2, 62);
                                                goatForegroundService2.llI = ilIIIl;
                                                goatForegroundService2.ll();
                                                IlO0IlI ilO0IlI = new IlO0IlI(goatForegroundService2, ilIIIl, 0);
                                                goatForegroundService2.llII = ilO0IlI;
                                                goatForegroundService2.Il.postDelayed(ilO0IlI, u0.lI);
                                                return;
                                            }
                                        }
                                    } else {
                                        i = i2;
                                    }
                                } else {
                                    i = i2;
                                }
                            }
                        }
                        goatForegroundService2.lII();
                        int i11 = i;
                        if (i11 == -100) {
                            goatForegroundService2.Ill(new J0(RootStatus.DENIED, "Tiến trình su bị từ chối quyền Root"));
                        } else if (i11 == 3) {
                            H0 h3 = goatForegroundService2.ll;
                            if (h3 == null) {
                                AbstractC0000a.llO0Il("runner");
                                throw null;
                            }
                            String str = h3.llI;
                            if (f1.lIlIO0(str)) {
                                str = lI0O.lI(goatForegroundService2).lIl;
                            }
                            H0 h4 = goatForegroundService2.ll;
                            if (h4 == null) {
                                AbstractC0000a.llO0Il("runner");
                                throw null;
                            }
                            if (!h4.OO0) {
                                C0016i c0016i2 = C0016i.Il;
                                if (!C0016i.IlII(str)) {
                                    boolean zLIll = C0016i.lIll(str);
                                    String string = X0.llO0IlI(str).toString();
                                    if (string.length() == 0) {
                                        string = zLIll ? "Key đang chạy trên thiết bị/tab khác — tại một thời điểm chỉ 1 thiết bị được chạy, phiên này đã tự dừng" : "Phiên bản quyền đã dừng";
                                    }
                                    String strConcat = zLIll ? "Trùng key! ".concat(string) : string;
                                    goatForegroundService2.Il(lI0O.O0(goatForegroundService2, false, new O0O0(string, 2)));
                                    try {
                                        Intent intentPutExtra = new Intent("com.goat.app.ACTION_SESSION_NOTICE").setPackage(goatForegroundService2.getPackageName()).putExtra("license_reason", string);
                                        AbstractC0000a.O0O(intentPutExtra, "putExtra(...)");
                                        goatForegroundService2.sendBroadcast(intentPutExtra);
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        Toast.makeText(goatForegroundService2, strConcat, 1).show();
                                    } catch (Exception unused2) {
                                    }
                                    try {
                                        Intent intent = new Intent(goatForegroundService2, (Class<?>) MainActivity.class);
                                        intent.addFlags(872415232);
                                        intent.putExtra("session_notice", true);
                                        intent.putExtra("license_reason", string);
                                        goatForegroundService2.startActivity(intent);
                                    } catch (Exception unused3) {
                                    }
                                }
                            }
                            goatForegroundService2.IIl(str);
                            return;
                        }
                        if (goatForegroundService2.lIl) {
                            return;
                        }
                        goatForegroundService2.stopForeground(1);
                        goatForegroundService2.stopSelf();
                    }
                });
                return lI0O.II;
        }
    }

    public IIlO0(GoatForegroundService goatForegroundService, long j) {
        this.II = goatForegroundService;
        this.lI = j;
    }
}
