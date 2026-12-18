package com.goat.app;

import O0.AbstractC0000a;
import O0.C0;
import O0.C0016i;
import O0.C0029o0;
import O0.C0031p0;
import O0.C0033q0;
import O0.C0034r0;
import O0.C0036s0;
import O0.C0050z0;
import O0.H0;
import O0.IIO0;
import O0.IIll;
import O0.IlII;
import O0.IlIIlIl;
import O0.IlIlIl;
import O0.IlO0IlI;
import O0.IlO0l;
import O0.IlO0lI;
import O0.Ill;
import O0.J0;
import O0.O0Il;
import O0.O0IlII;
import O0.O0O;
import O0.O0O0;
import O0.O0O0OO;
import O0.OO0OO0;
import O0.OOlIO0l;
import O0.OOlIlIl;
import O0.OOlIll;
import O0.P0;
import O0.V0;
import O0.X0;
import O0.Y0;
import O0.f1;
import O0.lI0O;
import O0.lI0OlIl;
import O0.lIlI;
import O0.lIll;
import O0.llI;
import O0.llIlIlI;
import O0.llO0;
import O0.llO0IlI;
import android.R;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.Toast;
import com.goat.app.GoatForegroundService;
import com.goat.app.RootStatus;
import java.io.File;
import java.io.RandomAccessFile;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class GoatForegroundService extends Service {
    public static final /* synthetic */ int lI0O = 0;
    public WindowManager.LayoutParams IlI;
    public boolean IlII;
    public long IlIl;
    public PowerManager.WakeLock Ill;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public WindowManager f60O0;
    public long O00;
    public volatile boolean O0O;
    public volatile long O0O0;
    public int[] O0OO;
    public lI0OlIl OO;
    public boolean OO0;
    public volatile boolean OO0O;
    public boolean lII;
    public boolean lIl;
    public H0 ll;
    public IlII llI;
    public IlO0IlI llII;
    public final Handler Il = new Handler(Looper.getMainLooper());
    public final AtomicLong lI = new AtomicLong(0);
    public final ExecutorService II = Executors.newSingleThreadExecutor(new IIll(2));
    public String IIl = "";
    public final Binder lIlI = new Binder();
    public final V0 IIll = new V0();
    public final llO0IlI lIll = new llO0IlI(this, 0);
    public final OOlIll IlO0 = new OOlIll(this, 7);

    public static final void lIlI(C0029o0 c0029o0, C0029o0 c0029o1, GoatForegroundService goatForegroundService, C0033q0 c0033q0, View view, boolean z) {
        boolean z2 = c0029o0.Il;
        c0029o1.Il = false;
        goatForegroundService.OO0O = false;
        c0033q0.Il = -1;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        if (z2) {
            goatForegroundService.OO0(true);
            H0 h0 = goatForegroundService.ll;
            if (h0 == null) {
                AbstractC0000a.llO0Il("runner");
                throw null;
            }
            h0.IlIl(false);
            view.post(new OOlIll(goatForegroundService, 5));
            return;
        }
        if (!z) {
            H0 h1 = goatForegroundService.ll;
            if (h1 != null) {
                h1.IlIl(false);
                return;
            } else {
                AbstractC0000a.llO0Il("runner");
                throw null;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - goatForegroundService.IlIl < 350) {
            H0 h2 = goatForegroundService.ll;
            if (h2 != null) {
                h2.IlIl(false);
                return;
            } else {
                AbstractC0000a.llO0Il("runner");
                throw null;
            }
        }
        goatForegroundService.IlIl = jElapsedRealtime;
        if (!goatForegroundService.lII && goatForegroundService.llII == null) {
            H0 h3 = goatForegroundService.ll;
            if (h3 == null) {
                AbstractC0000a.llO0Il("runner");
                throw null;
            }
            if (!h3.llI()) {
                H0 h4 = goatForegroundService.ll;
                if (h4 == null) {
                    AbstractC0000a.llO0Il("runner");
                    throw null;
                }
                if (!h4.IIl()) {
                    H0 h5 = goatForegroundService.ll;
                    if (h5 == null) {
                        AbstractC0000a.llO0Il("runner");
                        throw null;
                    }
                    h5.IlIl(false);
                    lIlI lili = lI0O.lI(goatForegroundService).Ill;
                    IlII ilIILIl = goatForegroundService.llI;
                    if (ilIILIl == null) {
                        ilIILIl = goatForegroundService.lIl(null);
                    }
                    IlII ilIIIl = IlII.Il(ilIILIl, lili, goatForegroundService.IlI(lili), 190);
                    goatForegroundService.llI = ilIIIl;
                    goatForegroundService.IIll(ilIIIl, true, false, false);
                    return;
                }
                H0 h6 = goatForegroundService.ll;
                if (h6 == null) {
                    AbstractC0000a.llO0Il("runner");
                    throw null;
                }
                if (h6.lIl()) {
                    H0 h7 = goatForegroundService.ll;
                    if (h7 == null) {
                        AbstractC0000a.llO0Il("runner");
                        throw null;
                    }
                    h7.IlIl(false);
                    H0 h8 = goatForegroundService.ll;
                    if (h8 != null) {
                        h8.IlII(false);
                        return;
                    } else {
                        AbstractC0000a.llO0Il("runner");
                        throw null;
                    }
                }
                goatForegroundService.OO();
                H0 h9 = goatForegroundService.ll;
                if (h9 == null) {
                    AbstractC0000a.llO0Il("runner");
                    throw null;
                }
                h9.IlII(true);
                H0 h10 = goatForegroundService.ll;
                if (h10 != null) {
                    h10.IlIl(false);
                    return;
                } else {
                    AbstractC0000a.llO0Il("runner");
                    throw null;
                }
            }
        }
        H0 h11 = goatForegroundService.ll;
        if (h11 == null) {
            AbstractC0000a.llO0Il("runner");
            throw null;
        }
        h11.IlIl(false);
        goatForegroundService.II(false);
    }

    public final void II(boolean z) {
        ll();
        this.lI.incrementAndGet();
        this.lII = false;
        this.O00 = 0L;
        OO();
        H0 h0 = this.ll;
        if (h0 == null) {
            AbstractC0000a.llO0Il("runner");
            throw null;
        }
        h0.O0O0(z);
        lII();
    }

    public final void IIl(String str) {
        O0O();
        IlIlIl ilIlIl = IlIlIl.Il;
        IlIlIl.ll(this);
        C0016i c0016i = C0016i.Il;
        C0016i.lI0O(this, false);
        lI0O.O0(this, false, new O0O0(str, 1));
        try {
            Intent intentPutExtra = new Intent("com.goat.app.ACTION_LICENSE_EXPIRED").setPackage(getPackageName()).putExtra("license_reason", str);
            AbstractC0000a.O0O(intentPutExtra, "putExtra(...)");
            sendBroadcast(intentPutExtra);
        } catch (Exception unused) {
        }
        try {
            Toast.makeText(this, str + " — vui lòng chọn gói để tiếp tục", 1).show();
        } catch (Exception unused2) {
        }
        try {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.addFlags(872415232);
            intent.putExtra("license_expired", true);
            intent.putExtra("license_reason", str);
            startActivity(intent);
        } catch (Exception unused3) {
        }
        stopForeground(1);
        stopSelf();
    }

    public final void IIll(final IlII ilII, final boolean z, final boolean z2, final boolean z3) {
        String str;
        final long jIncrementAndGet = this.lI.incrementAndGet();
        this.O00 = jIncrementAndGet;
        this.lII = true;
        try {
            PowerManager.WakeLock wakeLock = this.Ill;
            if (wakeLock == null || !wakeLock.isHeld()) {
                Object systemService = getSystemService("power");
                PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                if (powerManager != null) {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "GOAT:SvcWakeLock");
                    wakeLockNewWakeLock.setReferenceCounted(false);
                    wakeLockNewWakeLock.acquire(43200000L);
                    this.Ill = wakeLockNewWakeLock;
                }
            }
        } catch (Exception unused) {
        }
        if (z3) {
            str = "Đang tự động khởi động theo lịch...";
        } else {
            str = z2 ? "Đang khởi động..." : "Đang kiểm tra quyền Root...";
        }
        Il(lI0O.O0(this, true, new llIlIlI(str, ilII, 1)));
        this.II.execute(new Runnable() { // from class: O0.IlIlIlI
            /* JADX WARN: Code duplicated, block: B:21:0x0050 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #0 {all -> 0x004d, blocks: (B:3:0x0018, B:9:0x0026, B:12:0x0036, B:17:0x0041, B:18:0x0049, B:21:0x0050, B:27:0x005d, B:30:0x0069, B:33:0x0075), top: B:37:0x0018 }] */
            /* JADX WARN: Code duplicated, block: B:25:0x0059  */
            /* JADX WARN: Code duplicated, block: B:27:0x005d A[Catch: all -> 0x004d, TRY_ENTER, TryCatch #0 {all -> 0x004d, blocks: (B:3:0x0018, B:9:0x0026, B:12:0x0036, B:17:0x0041, B:18:0x0049, B:21:0x0050, B:27:0x005d, B:30:0x0069, B:33:0x0075), top: B:37:0x0018 }] */
            /* JADX WARN: Code duplicated, block: B:29:0x0068  */
            /* JADX WARN: Code duplicated, block: B:32:0x0074  */
            /* JADX WARN: Code duplicated, block: B:33:0x0075 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #0 {all -> 0x004d, blocks: (B:3:0x0018, B:9:0x0026, B:12:0x0036, B:17:0x0041, B:18:0x0049, B:21:0x0050, B:27:0x005d, B:30:0x0069, B:33:0x0075), top: B:37:0x0018 }] */
            /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            public final void run() {
                Runnable oo0oo0o;
                final long j = jIncrementAndGet;
                boolean z4 = z;
                int i = GoatForegroundService.lI0O;
                final GoatForegroundService goatForegroundService = this.Il;
                AbstractC0000a.OO0(goatForegroundService, "this$0");
                Handler handler = goatForegroundService.Il;
                final IlII ilII2 = ilII;
                AbstractC0000a.OO0(ilII2, "$params");
                AtomicLong atomicLong = goatForegroundService.lI;
                try {
                    if (atomicLong.get() != j) {
                        return;
                    }
                    if (!z2) {
                        C0050z0 c0050z0 = C0050z0.Il;
                        final J0 j0O0O = C0050z0.O0O(goatForegroundService);
                        if (atomicLong.get() != j) {
                            return;
                        }
                        if (!(j0O0O.Il == RootStatus.GRANTED)) {
                            oo0oo0o = new Runnable() { // from class: O0.O0O0O0O
                                @Override // java.lang.Runnable
                                public final void run() {
                                    String strConcat;
                                    int i2 = GoatForegroundService.lI0O;
                                    GoatForegroundService goatForegroundService2 = goatForegroundService;
                                    AbstractC0000a.OO0(goatForegroundService2, "this$0");
                                    J0 j0 = j0O0O;
                                    AbstractC0000a.OO0(j0, "$rootRes");
                                    IlII ilII3 = ilII2;
                                    AbstractC0000a.OO0(ilII3, "$params");
                                    if (goatForegroundService2.lI.get() != j) {
                                        return;
                                    }
                                    goatForegroundService2.lII = false;
                                    goatForegroundService2.O00 = 0L;
                                    goatForegroundService2.lII();
                                    goatForegroundService2.Il(lI0O.O0(goatForegroundService2, true, new lIllIlI(j0, 0)));
                                    C0016i c0016i = C0016i.Il;
                                    int[] iArr = IIlO0lI.Il;
                                    RootStatus rootStatus = j0.Il;
                                    int i3 = iArr[rootStatus.ordinal()];
                                    if (i3 == 1) {
                                        strConcat = "root_denied";
                                    } else if (i3 == 2) {
                                        strConcat = "root_timeout";
                                    } else if (i3 != 3) {
                                        String lowerCase = rootStatus.name().toLowerCase(Locale.ROOT);
                                        AbstractC0000a.O0O(lowerCase, "toLowerCase(...)");
                                        strConcat = "root_".concat(lowerCase);
                                    } else {
                                        strConcat = "root_missing";
                                    }
                                    String str2 = strConcat;
                                    String strIl = j0.Il();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(strIl);
                                    sb.append(" (");
                                    String strII = Ill.II(sb, j0.lI, ")");
                                    ilII3.Il.Il.getClass();
                                    C0016i.lIlIl(goatForegroundService2, "root_uinput", str2, strII, "career", 0, null, null, null, null, 4032);
                                    goatForegroundService2.Ill(j0);
                                    if (goatForegroundService2.lIl) {
                                        return;
                                    }
                                    goatForegroundService2.stopForeground(1);
                                    goatForegroundService2.stopSelf();
                                }
                            };
                        } else {
                            if (atomicLong.get() != j) {
                                return;
                            }
                            if (z3) {
                                goatForegroundService.IlII();
                                if (atomicLong.get() != j) {
                                    return;
                                }
                            }
                            goatForegroundService.llI(z4);
                            if (atomicLong.get() != j) {
                                return;
                            } else {
                                oo0oo0o = new OO0OO0O(goatForegroundService, j, ilII2, 0);
                            }
                        }
                    } else {
                        if (atomicLong.get() != j) {
                            return;
                        }
                        if (z3) {
                            goatForegroundService.IlII();
                            if (atomicLong.get() != j) {
                                return;
                            }
                        }
                        goatForegroundService.llI(z4);
                        if (atomicLong.get() != j) {
                            return;
                        } else {
                            oo0oo0o = new OO0OO0O(goatForegroundService, j, ilII2, 0);
                        }
                    }
                    handler.post(oo0oo0o);
                } catch (Throwable th) {
                    handler.post(new OO0OO0O(goatForegroundService, j, th, 1));
                }
            }
        });
    }

    public final void Il(IIO0 iio0) {
        if (this.OO0) {
            return;
        }
        lIlI lili = iio0.Ill;
        IlO0l ilO0l = lili.OO;
        String str = iio0.Il + "|" + iio0.lI + "|" + iio0.II + "|" + iio0.ll + "|" + iio0.f11O0 + "|" + iio0.OO + "|" + iio0.IlI + "|" + lili.lI + "|" + ilO0l.Il + "|" + ilO0l.lI + ":" + ilO0l.II + "|" + iio0.lIl;
        if (AbstractC0000a.lI(str, this.IIl)) {
            return;
        }
        this.IIl = str;
        ((NotificationManager) getSystemService(NotificationManager.class)).notify(2701, lI(iio0));
        llII(iio0);
    }

    public final int IlI(lIlI lili) {
        IIO0 iio0LI = lI0O.lI(this);
        int iLIll = AbstractC0000a.lIll(lili.lI, 1, 100);
        int i = iio0LI.OO;
        if (1 > i || i >= iLIll || iio0LI.IlI != iLIll || iio0LI.Ill.Il != lili.Il) {
            return 0;
        }
        return i;
    }

    public final void IlII() {
        try {
            Object systemService = getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            Object systemService2 = getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService2 instanceof KeyguardManager ? (KeyguardManager) systemService2 : null;
            boolean z = false;
            boolean z2 = (powerManager == null || powerManager.isInteractive()) ? false : true;
            if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                z = true;
            }
            if (z2 || z) {
                StringBuilder sb = new StringBuilder();
                if (z2) {
                    sb.append("input keyevent KEYCODE_WAKEUP >/dev/null 2>&1; sleep 0.35; ");
                }
                sb.append("wm dismiss-keyguard >/dev/null 2>&1 || input keyevent 82 >/dev/null 2>&1");
                String string = sb.toString();
                AbstractC0000a.O0O(string, "toString(...)");
                Process processIlIl = C0050z0.Il.IlIl(string, (4 & 2) != 0, true);
                AbstractC0000a.lIllIl(processIlIl, 2500L, TimeUnit.MILLISECONDS);
                AbstractC0000a.lI0O(processIlIl);
                Thread.sleep(500L);
            }
        } catch (Exception unused) {
        }
    }

    public final void IlIl() {
        final WindowManager windowManager;
        if (this.OO != null) {
            Il(lI0O.lI(this));
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (Settings.canDrawOverlays(this) && (windowManager = this.f60O0) != null) {
            float f = getResources().getDisplayMetrics().density;
            final float fMax = Math.max(18.0f, 14.0f * f);
            final lI0OlIl li0olil = new lI0OlIl(this);
            int i2 = i >= 26 ? 2038 : 2002;
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int i3 = displayMetrics.widthPixels - li0olil.ll;
            int i4 = i3 < 0 ? 0 : i3;
            int iIl = displayMetrics.heightPixels - li0olil.Il();
            if (iIl < 0) {
                iIl = 0;
            }
            final WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(li0olil.ll, li0olil.Il(), i2, 8388648, -3);
            layoutParams.gravity = 8388659;
            layoutParams.x = AbstractC0000a.lIll((int) (280 * f), 0, i4);
            layoutParams.y = AbstractC0000a.lIll((int) (4 * f), 0, iIl);
            final C0031p0 c0031p0 = new C0031p0();
            final C0031p0 c0031p1 = new C0031p0();
            final C0033q0 c0033q0 = new C0033q0();
            final C0033q0 c0033q1 = new C0033q0();
            final C0029o0 c0029o0 = new C0029o0();
            final C0029o0 c0029o1 = new C0029o0();
            final C0033q0 c0033q2 = new C0033q0();
            c0033q2.Il = -1;
            final C0034r0 c0034r0 = new C0034r0();
            li0olil.setOnTouchListener(new View.OnTouchListener() { // from class: O0.lIlIlIl
                /* JADX WARN: Code duplicated, block: B:101:0x01a8  */
                /* JADX WARN: Code duplicated, block: B:103:0x01ac  */
                /* JADX WARN: Code duplicated, block: B:109:0x01c2  */
                /* JADX WARN: Code duplicated, block: B:110:0x01c7  */
                /* JADX WARN: Code duplicated, block: B:112:0x01cb  */
                /* JADX WARN: Code duplicated, block: B:115:0x01d2  */
                /* JADX WARN: Code duplicated, block: B:117:0x01d6  */
                /* JADX WARN: Code duplicated, block: B:120:0x01dc  */
                /* JADX WARN: Code duplicated, block: B:121:0x01e4  */
                /* JADX WARN: Code duplicated, block: B:124:0x01f2  */
                /* JADX WARN: Code duplicated, block: B:126:0x021e  */
                /* JADX WARN: Code duplicated, block: B:128:0x0224  */
                /* JADX WARN: Code duplicated, block: B:130:0x0228  */
                /* JADX WARN: Code duplicated, block: B:132:0x022e  */
                /* JADX WARN: Code duplicated, block: B:134:0x0232  */
                /* JADX WARN: Code duplicated, block: B:135:0x0237  */
                /* JADX WARN: Code duplicated, block: B:137:0x023b  */
                /* JADX WARN: Code duplicated, block: B:138:0x023d  */
                /* JADX WARN: Code duplicated, block: B:142:0x024e  */
                /* JADX WARN: Code duplicated, block: B:21:0x009f  */
                /* JADX WARN: Code duplicated, block: B:23:0x00a6 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
                /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
                /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
                /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
                /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
                /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:40:0x00cc  */
                /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
                /* JADX WARN: Code duplicated, block: B:44:0x00d6  */
                /* JADX WARN: Code duplicated, block: B:46:0x00da  */
                /* JADX WARN: Code duplicated, block: B:48:0x00de  */
                /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
                /* JADX WARN: Code duplicated, block: B:52:0x00e8  */
                /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
                /* JADX WARN: Code duplicated, block: B:56:0x00f2  */
                /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
                /* JADX WARN: Code duplicated, block: B:61:0x00fd  */
                /* JADX WARN: Code duplicated, block: B:63:0x0101  */
                /* JADX WARN: Code duplicated, block: B:65:0x0105  */
                /* JADX WARN: Code duplicated, block: B:68:0x010b  */
                /* JADX WARN: Code duplicated, block: B:6:0x0074  */
                /* JADX WARN: Code duplicated, block: B:71:0x0113  */
                /* JADX WARN: Code duplicated, block: B:74:0x0119  */
                /* JADX WARN: Code duplicated, block: B:76:0x011e  */
                /* JADX WARN: Code duplicated, block: B:77:0x0123  */
                /* JADX WARN: Code duplicated, block: B:80:0x0129  */
                /* JADX WARN: Code duplicated, block: B:89:0x0168  */
                /* JADX WARN: Code duplicated, block: B:91:0x0177  */
                /* JADX WARN: Code duplicated, block: B:94:0x017f  */
                /* JADX WARN: Code duplicated, block: B:99:0x01a2  */
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    String str;
                    int actionMasked;
                    H0 h0;
                    boolean z;
                    H0 h1;
                    H0 h2;
                    boolean z2;
                    int i5;
                    int iFindPointerIndex;
                    float f2;
                    float f3;
                    long jElapsedRealtime;
                    H0 h3;
                    H0 h4;
                    H0 h5;
                    int i6;
                    int i7;
                    boolean z3;
                    H0 h6;
                    H0 h7;
                    H0 h8;
                    GoatForegroundService goatForegroundService = this.Il;
                    C0029o0 c0029o2 = c0029o1;
                    C0033q0 c0033q3 = c0033q2;
                    C0031p0 c0031p2 = c0031p0;
                    C0031p0 c0031p3 = c0031p1;
                    C0033q0 c0033q4 = c0033q0;
                    WindowManager.LayoutParams layoutParams2 = layoutParams;
                    C0033q0 c0033q5 = c0033q1;
                    C0029o0 c0029o3 = c0029o0;
                    C0034r0 c0034r1 = c0034r0;
                    float f4 = fMax;
                    WindowManager windowManager2 = windowManager;
                    lI0OlIl li0olil2 = li0olil;
                    int i8 = GoatForegroundService.lI0O;
                    AbstractC0000a.OO0(goatForegroundService, "this$0");
                    AbstractC0000a.OO0(c0029o2, "$touchActive");
                    AbstractC0000a.OO0(c0033q3, "$activePointerId");
                    AbstractC0000a.OO0(c0031p2, "$downX");
                    AbstractC0000a.OO0(c0031p3, "$downY");
                    AbstractC0000a.OO0(c0033q4, "$startX");
                    AbstractC0000a.OO0(layoutParams2, "$params");
                    AbstractC0000a.OO0(c0033q5, "$startY");
                    AbstractC0000a.OO0(c0029o3, "$moved");
                    AbstractC0000a.OO0(c0034r1, "$lastHoldRefreshMs");
                    AbstractC0000a.OO0(windowManager2, "$wm");
                    AbstractC0000a.OO0(li0olil2, "$view");
                    AbstractC0000a.OO0(view, "v");
                    AbstractC0000a.OO0(motionEvent, "event");
                    H0 h9 = goatForegroundService.ll;
                    if (h9 == null) {
                        AbstractC0000a.llO0Il("runner");
                        throw null;
                    }
                    C0 c0 = h9.lIl;
                    if (c0 == null || c0.OO0O) {
                        str = null;
                    } else {
                        str = c0.lIll;
                        if (str.length() == 0) {
                            str = null;
                        }
                    }
                    if (str == null) {
                        actionMasked = motionEvent.getActionMasked();
                        if (actionMasked != 0) {
                            if (actionMasked != 1) {
                                if (actionMasked != 2) {
                                    if (actionMasked != 3) {
                                        z2 = true;
                                        if (c0029o2.Il) {
                                            if (c0029o3.Il) {
                                                z3 = false;
                                            } else {
                                                if (!goatForegroundService.lII) {
                                                    h6 = goatForegroundService.ll;
                                                    if (h6 != null) {
                                                        AbstractC0000a.llO0Il("runner");
                                                        throw null;
                                                    }
                                                    if (!h6.llI()) {
                                                        h7 = goatForegroundService.ll;
                                                        if (h7 != null) {
                                                            AbstractC0000a.llO0Il("runner");
                                                            throw null;
                                                        }
                                                        if (h7.IIl()) {
                                                            h8 = goatForegroundService.ll;
                                                            if (h8 != null) {
                                                                AbstractC0000a.llO0Il("runner");
                                                                throw null;
                                                            }
                                                            if (!h8.lIl()) {
                                                            }
                                                        }
                                                        z3 = false;
                                                    }
                                                }
                                                z3 = true;
                                            }
                                            GoatForegroundService.lIlI(c0029o3, c0029o2, goatForegroundService, c0033q3, view, z3);
                                        }
                                    } else {
                                        if (actionMasked != 5) {
                                            return c0029o2.Il;
                                        }
                                        if (actionMasked == 6 && c0029o2.Il) {
                                            if (motionEvent.getPointerId(motionEvent.getActionIndex()) == c0033q3.Il) {
                                                z3 = true;
                                                z2 = true;
                                                GoatForegroundService.lIlI(c0029o3, c0029o2, goatForegroundService, c0033q3, view, z3);
                                            } else {
                                                z2 = true;
                                            }
                                        }
                                    }
                                    return z2;
                                }
                                z2 = true;
                                if (c0029o2.Il) {
                                    i5 = c0033q3.Il;
                                    if (i5 != -1) {
                                        iFindPointerIndex = motionEvent.findPointerIndex(i5);
                                    } else {
                                        iFindPointerIndex = 0;
                                    }
                                    if (iFindPointerIndex >= 0) {
                                        float x = (motionEvent.getX(iFindPointerIndex) - motionEvent.getX(0)) + motionEvent.getRawX();
                                        float y = (motionEvent.getY(iFindPointerIndex) - motionEvent.getY(0)) + motionEvent.getRawY();
                                        f2 = x - c0031p2.Il;
                                        f3 = y - c0031p3.Il;
                                        if (!c0029o3.Il && (Math.abs(f2) > f4 || Math.abs(f3) > f4)) {
                                            c0029o3.Il = true;
                                        }
                                        if (c0029o3.Il) {
                                            DisplayMetrics displayMetrics2 = goatForegroundService.getResources().getDisplayMetrics();
                                            i6 = displayMetrics2.widthPixels - layoutParams2.width;
                                            if (i6 < 0) {
                                                i6 = 0;
                                            }
                                            i7 = displayMetrics2.heightPixels - layoutParams2.height;
                                            if (i7 < 0) {
                                                i7 = 0;
                                            }
                                            layoutParams2.x = AbstractC0000a.lIll((int) (c0033q4.Il + f2), 0, i6);
                                            layoutParams2.y = AbstractC0000a.lIll((int) (c0033q5.Il + f3), 0, i7);
                                            try {
                                                windowManager2.updateViewLayout(li0olil2, layoutParams2);
                                            } catch (Exception unused) {
                                            }
                                        }
                                        jElapsedRealtime = SystemClock.elapsedRealtime();
                                        h3 = goatForegroundService.ll;
                                        if (h3 != null) {
                                            AbstractC0000a.llO0Il("runner");
                                            throw null;
                                        }
                                        if (h3.IIl()) {
                                            h4 = goatForegroundService.ll;
                                            if (h4 != null) {
                                                AbstractC0000a.llO0Il("runner");
                                                throw null;
                                            }
                                            if (!h4.lIl() && jElapsedRealtime - c0034r1.Il >= 1500) {
                                                c0034r1.Il = jElapsedRealtime;
                                                h5 = goatForegroundService.ll;
                                                if (h5 != null) {
                                                    AbstractC0000a.llO0Il("runner");
                                                    throw null;
                                                }
                                                h5.IlIl(true);
                                            }
                                        }
                                        return true;
                                    }
                                    return z2;
                                }
                            } else if (c0029o2.Il) {
                                GoatForegroundService.lIlI(c0029o3, c0029o2, goatForegroundService, c0033q3, view, true);
                                return true;
                            }
                        } else if (SystemClock.elapsedRealtime() >= goatForegroundService.O0O0) {
                            c0029o2.Il = true;
                            goatForegroundService.OO0O = true;
                            c0033q3.Il = motionEvent.getPointerId(0);
                            c0031p2.Il = motionEvent.getRawX();
                            c0031p3.Il = motionEvent.getRawY();
                            c0033q4.Il = layoutParams2.x;
                            c0033q5.Il = layoutParams2.y;
                            c0029o3.Il = false;
                            c0034r1.Il = SystemClock.elapsedRealtime();
                            h0 = goatForegroundService.ll;
                            if (h0 != null) {
                                AbstractC0000a.llO0Il("runner");
                                throw null;
                            }
                            if (h0.IIl()) {
                                h1 = goatForegroundService.ll;
                                if (h1 != null) {
                                    AbstractC0000a.llO0Il("runner");
                                    throw null;
                                }
                                if (h1.lIl()) {
                                    z = true;
                                } else {
                                    h2 = goatForegroundService.ll;
                                    if (h2 != null) {
                                        AbstractC0000a.llO0Il("runner");
                                        throw null;
                                    }
                                    z = true;
                                    h2.IlIl(true);
                                }
                            } else {
                                z = true;
                            }
                            view.setScaleX(0.93f);
                            view.setScaleY(0.93f);
                            return z;
                        }
                    } else {
                        InputDevice device = motionEvent.getDevice();
                        if (!AbstractC0000a.lI(device != null ? device.getName() : null, str)) {
                            actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                if (actionMasked != 1) {
                                    if (actionMasked != 2) {
                                        if (actionMasked != 3) {
                                            z2 = true;
                                            if (c0029o2.Il) {
                                                if (c0029o3.Il) {
                                                    z3 = false;
                                                } else {
                                                    if (!goatForegroundService.lII) {
                                                        h6 = goatForegroundService.ll;
                                                        if (h6 != null) {
                                                            AbstractC0000a.llO0Il("runner");
                                                            throw null;
                                                        }
                                                        if (!h6.llI()) {
                                                            h7 = goatForegroundService.ll;
                                                            if (h7 != null) {
                                                                AbstractC0000a.llO0Il("runner");
                                                                throw null;
                                                            }
                                                            if (h7.IIl()) {
                                                                h8 = goatForegroundService.ll;
                                                                if (h8 != null) {
                                                                    AbstractC0000a.llO0Il("runner");
                                                                    throw null;
                                                                }
                                                                if (!h8.lIl()) {
                                                                }
                                                            }
                                                            z3 = false;
                                                        }
                                                    }
                                                    z3 = true;
                                                }
                                                GoatForegroundService.lIlI(c0029o3, c0029o2, goatForegroundService, c0033q3, view, z3);
                                            }
                                        } else {
                                            if (actionMasked != 5) {
                                                return c0029o2.Il;
                                            }
                                            if (actionMasked == 6) {
                                                if (motionEvent.getPointerId(motionEvent.getActionIndex()) == c0033q3.Il) {
                                                    z3 = true;
                                                    z2 = true;
                                                    GoatForegroundService.lIlI(c0029o3, c0029o2, goatForegroundService, c0033q3, view, z3);
                                                } else {
                                                    z2 = true;
                                                }
                                            }
                                        }
                                        return z2;
                                    }
                                    z2 = true;
                                    if (c0029o2.Il) {
                                        i5 = c0033q3.Il;
                                        if (i5 != -1) {
                                            iFindPointerIndex = motionEvent.findPointerIndex(i5);
                                        } else {
                                            iFindPointerIndex = 0;
                                        }
                                        if (iFindPointerIndex >= 0) {
                                            float x2 = (motionEvent.getX(iFindPointerIndex) - motionEvent.getX(0)) + motionEvent.getRawX();
                                            float y2 = (motionEvent.getY(iFindPointerIndex) - motionEvent.getY(0)) + motionEvent.getRawY();
                                            f2 = x2 - c0031p2.Il;
                                            f3 = y2 - c0031p3.Il;
                                            if (!c0029o3.Il) {
                                                c0029o3.Il = true;
                                            }
                                            if (c0029o3.Il) {
                                                DisplayMetrics displayMetrics3 = goatForegroundService.getResources().getDisplayMetrics();
                                                i6 = displayMetrics3.widthPixels - layoutParams2.width;
                                                if (i6 < 0) {
                                                    i6 = 0;
                                                }
                                                i7 = displayMetrics3.heightPixels - layoutParams2.height;
                                                if (i7 < 0) {
                                                    i7 = 0;
                                                }
                                                layoutParams2.x = AbstractC0000a.lIll((int) (c0033q4.Il + f2), 0, i6);
                                                layoutParams2.y = AbstractC0000a.lIll((int) (c0033q5.Il + f3), 0, i7);
                                                windowManager2.updateViewLayout(li0olil2, layoutParams2);
                                            }
                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                            h3 = goatForegroundService.ll;
                                            if (h3 != null) {
                                                AbstractC0000a.llO0Il("runner");
                                                throw null;
                                            }
                                            if (h3.IIl()) {
                                                h4 = goatForegroundService.ll;
                                                if (h4 != null) {
                                                    AbstractC0000a.llO0Il("runner");
                                                    throw null;
                                                }
                                                if (!h4.lIl()) {
                                                    c0034r1.Il = jElapsedRealtime;
                                                    h5 = goatForegroundService.ll;
                                                    if (h5 != null) {
                                                        AbstractC0000a.llO0Il("runner");
                                                        throw null;
                                                    }
                                                    h5.IlIl(true);
                                                }
                                            }
                                            return true;
                                        }
                                        return z2;
                                    }
                                } else if (c0029o2.Il) {
                                    GoatForegroundService.lIlI(c0029o3, c0029o2, goatForegroundService, c0033q3, view, true);
                                    return true;
                                }
                            } else if (SystemClock.elapsedRealtime() >= goatForegroundService.O0O0) {
                                c0029o2.Il = true;
                                goatForegroundService.OO0O = true;
                                c0033q3.Il = motionEvent.getPointerId(0);
                                c0031p2.Il = motionEvent.getRawX();
                                c0031p3.Il = motionEvent.getRawY();
                                c0033q4.Il = layoutParams2.x;
                                c0033q5.Il = layoutParams2.y;
                                c0029o3.Il = false;
                                c0034r1.Il = SystemClock.elapsedRealtime();
                                h0 = goatForegroundService.ll;
                                if (h0 != null) {
                                    AbstractC0000a.llO0Il("runner");
                                    throw null;
                                }
                                if (h0.IIl()) {
                                    z = true;
                                } else {
                                    h1 = goatForegroundService.ll;
                                    if (h1 != null) {
                                        AbstractC0000a.llO0Il("runner");
                                        throw null;
                                    }
                                    if (h1.lIl()) {
                                        h2 = goatForegroundService.ll;
                                        if (h2 != null) {
                                            AbstractC0000a.llO0Il("runner");
                                            throw null;
                                        }
                                        z = true;
                                        h2.IlIl(true);
                                    } else {
                                        z = true;
                                    }
                                }
                                view.setScaleX(0.93f);
                                view.setScaleY(0.93f);
                                return z;
                            }
                        }
                    }
                    return false;
                }
            });
            li0olil.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: O0.IIllIIl
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                    GoatForegroundService goatForegroundService = this.Il;
                    int i13 = GoatForegroundService.lI0O;
                    AbstractC0000a.OO0(goatForegroundService, "this$0");
                    if (goatForegroundService.OO0O) {
                        return;
                    }
                    goatForegroundService.OO0(false);
                }
            });
            li0olil.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: O0.llIIllI
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    GoatForegroundService goatForegroundService = this.Il;
                    int i5 = GoatForegroundService.lI0O;
                    AbstractC0000a.OO0(goatForegroundService, "this$0");
                    AbstractC0000a.OO0(view, "v");
                    AbstractC0000a.OO0(windowInsets, "insets");
                    if (!goatForegroundService.OO0O) {
                        view.post(new OOlIll(goatForegroundService, 4));
                    }
                    return windowInsets;
                }
            });
            try {
                windowManager.addView(li0olil, layoutParams);
                this.OO = li0olil;
                this.IlI = layoutParams;
                this.lIl = true;
                llII(lI0O.lI(this));
                li0olil.post(new OOlIll(this, 2));
            } catch (Exception unused) {
                this.OO = null;
                this.IlI = null;
                this.lIl = false;
            }
        }
    }

    public final void Ill(J0 j0) {
        try {
            Toast.makeText(this, j0.Il().concat(" — mở GOAT để cấp quyền Root"), 1).show();
        } catch (Exception unused) {
        }
        try {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.addFlags(805306368);
            intent.putExtra("show_root_dialog", true);
            intent.putExtra("root_status", j0.Il.name());
            intent.putExtra("root_detail", j0.lI);
            startActivity(intent);
        } catch (Exception unused2) {
        }
    }

    public final void O0() {
        WindowManager.LayoutParams layoutParams;
        lI0OlIl li0olil = this.OO;
        if (li0olil == null || (layoutParams = this.IlI) == null || !this.lIl) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels - layoutParams.width;
        if (i < 0) {
            i = 0;
        }
        int i2 = displayMetrics.heightPixels - layoutParams.height;
        if (i2 < 0) {
            i2 = 0;
        }
        int iLIll = AbstractC0000a.lIll(layoutParams.x, 0, i);
        int iLIll2 = AbstractC0000a.lIll(layoutParams.y, 0, i2);
        if (iLIll == layoutParams.x && iLIll2 == layoutParams.y) {
            return;
        }
        layoutParams.x = iLIll;
        layoutParams.y = iLIll2;
        try {
            WindowManager windowManager = this.f60O0;
            if (windowManager != null) {
                windowManager.updateViewLayout(li0olil, layoutParams);
            }
        } catch (Exception unused) {
        }
    }

    public final void O00(boolean z) {
        WindowManager.LayoutParams layoutParams;
        lI0OlIl li0olil = this.OO;
        if (li0olil == null || (layoutParams = this.IlI) == null || !this.lIl) {
            return;
        }
        int i = z ? layoutParams.flags & (-17) : layoutParams.flags | 16;
        if (layoutParams.flags == i) {
            return;
        }
        layoutParams.flags = i;
        try {
            WindowManager windowManager = this.f60O0;
            if (windowManager != null) {
                windowManager.updateViewLayout(li0olil, layoutParams);
            }
        } catch (Exception unused) {
        }
    }

    public final void O0O() {
        lI0OlIl li0olil = this.OO;
        if (li0olil == null) {
            return;
        }
        this.OO0O = false;
        OO();
        try {
            WindowManager windowManager = this.f60O0;
            if (windowManager != null) {
                windowManager.removeView(li0olil);
            }
        } catch (Exception unused) {
        }
        li0olil.lII.setShader(null);
        Bitmap bitmap = li0olil.Ill;
        if (bitmap != null) {
            bitmap.recycle();
        }
        li0olil.Ill = null;
        this.OO = null;
        this.IlI = null;
        this.lIl = false;
        this.O0OO = null;
        H0 h0 = this.ll;
        if (h0 != null) {
            h0.lIlI(0, 0, 0, 0);
        } else {
            AbstractC0000a.llO0Il("runner");
            throw null;
        }
    }

    public final void OO() {
        this.O0O0 = 0L;
        this.Il.removeCallbacks(this.IlO0);
        O00(true);
    }

    public final void OO0(boolean z) {
        H0 h0;
        int width;
        int i;
        int i2;
        int height;
        if (this.OO0 || (h0 = this.ll) == null) {
            return;
        }
        lI0OlIl li0olil = this.OO;
        WindowManager.LayoutParams layoutParams = this.IlI;
        if (li0olil == null || layoutParams == null || !this.lIl) {
            if (z || this.O0OO != null) {
                this.O0OO = null;
                if (h0 != null) {
                    h0.lIlI(0, 0, 0, 0);
                    return;
                } else {
                    AbstractC0000a.llO0Il("runner");
                    throw null;
                }
            }
            return;
        }
        if (!li0olil.isAttachedToWindow() || li0olil.getWidth() <= 0 || li0olil.getHeight() <= 0) {
            int i3 = layoutParams.x;
            int i4 = layoutParams.y;
            width = layoutParams.width;
            int i5 = layoutParams.height;
            i = i3;
            i2 = i4;
            height = i5;
        } else {
            int[] iArr = new int[2];
            li0olil.getLocationOnScreen(iArr);
            i = iArr[0];
            i2 = iArr[1];
            width = li0olil.getWidth();
            height = li0olil.getHeight();
        }
        int i6 = width + i;
        int i7 = height + i2;
        int[] iArr2 = this.O0OO;
        if (!z && iArr2 != null && iArr2[0] == i && iArr2[1] == i2 && iArr2[2] == i6 && iArr2[3] == i7) {
            return;
        }
        this.O0OO = new int[]{i, i2, i6, i7};
        H0 h1 = this.ll;
        if (h1 != null) {
            h1.lIlI(i, i2, i6, i7);
        } else {
            AbstractC0000a.llO0Il("runner");
            throw null;
        }
    }

    public final Notification lI(IIO0 iio0) {
        String strII;
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 201326592);
        PendingIntent service = PendingIntent.getService(this, 1, new Intent(this, (Class<?>) GoatForegroundService.class).setAction("com.goat.app.ACTION_STOP"), 201326592);
        Notification.Builder builderIl = Build.VERSION.SDK_INT >= 26 ? O0IlII.Il(this) : new Notification.Builder(this);
        IlO0l ilO0lII = iio0.Ill.OO.II();
        int i = iio0.f11O0;
        int i2 = iio0.ll;
        boolean z = iio0.Il;
        lIlI lili = iio0.Ill;
        boolean z2 = iio0.lI;
        if (z && z2) {
            lili.Il.getClass();
            strII = "Career (" + i2 + "/" + i + "): Đã tạm dừng";
        } else {
            String str = iio0.lIl;
            if (z) {
                lili.Il.getClass();
                StringBuilder sb = new StringBuilder("Career (");
                sb.append(i2);
                sb.append("/");
                sb.append(i);
                strII = Ill.II(sb, "): ", str);
            } else if (ilO0lII.Il) {
                strII = str + " • Hẹn " + ilO0lII.lI() + " (" + lili.lI + " trận/ngày)";
            } else {
                strII = str;
            }
        }
        builderIl.setSmallIcon(2130771971).setColor(Color.parseColor("#286344")).setContentTitle(z2 ? "GOAT đang tạm dừng" : "GOAT đang chạy nền").setContentText(strII).setOngoing(true).setContentIntent(activity);
        if (z) {
            Notification.Action actionBuild = z2 ? new Notification.Action.Builder(R.drawable.ic_media_play, "Tiếp tục", PendingIntent.getService(this, 2, new Intent(this, (Class<?>) GoatForegroundService.class).setAction("com.goat.app.ACTION_RESUME"), 201326592)).build() : new Notification.Action.Builder(R.drawable.ic_media_pause, "Tạm dừng", PendingIntent.getService(this, 3, new Intent(this, (Class<?>) GoatForegroundService.class).setAction("com.goat.app.ACTION_PAUSE"), 201326592)).build();
            AbstractC0000a.Ill(actionBuild);
            Notification.Action actionBuild2 = new Notification.Action.Builder(R.drawable.ic_menu_close_clear_cancel, "Dừng hẳn", service).build();
            AbstractC0000a.O0O(actionBuild2, "build(...)");
            builderIl.addAction(actionBuild).addAction(actionBuild2);
        } else {
            Notification.Action actionBuild3 = iio0.II ? new Notification.Action.Builder(R.drawable.ic_menu_close_clear_cancel, "Hủy", service).build() : new Notification.Action.Builder(R.drawable.ic_media_play, "Chạy", PendingIntent.getService(this, 4, new Intent(this, (Class<?>) GoatForegroundService.class).setAction("com.goat.app.ACTION_TOGGLE_PAUSE"), 201326592)).build();
            AbstractC0000a.O0O(actionBuild3, "build(...)");
            builderIl.addAction(actionBuild3);
        }
        Notification notificationBuild = builderIl.build();
        AbstractC0000a.O0O(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final void lII() {
        try {
            PowerManager.WakeLock wakeLock = this.Ill;
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Exception unused) {
        } finally {
            this.Ill = null;
        }
    }

    public final IlII lIl(Intent intent) {
        String stringExtra;
        String stringExtra2;
        String strLII;
        String strLIl;
        String strLlI;
        boolean zLlII;
        IIO0 iio0LI = lI0O.lI(this);
        lI0O li0o = lIll.Il;
        lIlI lili = iio0LI.Ill;
        if (intent == null || intent.getStringExtra("mode") == null) {
            lili.Il.getClass();
        }
        li0o.getClass();
        lIll lill = lIll.lI;
        int iLIll = AbstractC0000a.lIll(intent != null ? intent.getIntExtra("matches", lili.lI) : lili.lI, 1, 100);
        int intExtra = intent != null ? intent.getIntExtra("rotation", lili.II) : lili.II;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("dry_run", lili.ll) : lili.ll;
        boolean booleanExtra2 = intent != null ? intent.getBooleanExtra("bubble_enabled", lili.f49O0) : lili.f49O0;
        IlO0l ilO0l = lili.OO;
        if (intent == null || (stringExtra = intent.getStringExtra("transfer_search")) == null) {
            stringExtra = lili.IlI;
        }
        AbstractC0000a.Ill(stringExtra);
        lIlI lili2 = new lIlI(lill, iLIll, intExtra, booleanExtra, booleanExtra2, ilO0l, X0.llO0IlI(stringExtra).toString());
        if (intent == null || (stringExtra2 = intent.getStringExtra("server_url")) == null) {
            stringExtra2 = C0016i.OO;
        }
        String str = stringExtra2;
        AbstractC0000a.Ill(str);
        if (intent == null || (strLII = intent.getStringExtra("license_key")) == null) {
            C0016i c0016i = C0016i.Il;
            strLII = C0016i.lII(this);
        }
        String str2 = strLII;
        if (intent == null || (strLIl = intent.getStringExtra("device_id")) == null) {
            C0016i c0016i2 = C0016i.Il;
            strLIl = C0016i.lIl(this);
        }
        String str3 = strLIl;
        if (intent == null || (strLlI = intent.getStringExtra("hw_fp")) == null) {
            C0016i c0016i3 = C0016i.Il;
            strLlI = C0016i.llI(this);
        }
        String str4 = strLlI;
        if (intent != null) {
            C0016i c0016i4 = C0016i.Il;
            zLlII = intent.getBooleanExtra("is_emulator", C0016i.llII());
        } else {
            C0016i c0016i5 = C0016i.Il;
            zLlII = C0016i.llII();
        }
        return new IlII(lili2, str, str2, str3, str4, zLlII, IlI(lili2));
    }

    public final void ll() {
        IlO0IlI ilO0IlI = this.llII;
        if (ilO0IlI != null) {
            this.Il.removeCallbacks(ilO0IlI);
        }
        this.llII = null;
    }

    public final void llI(boolean z) {
        String strIIlIlI;
        if (z) {
            try {
                strIIlIlI = Y0.IIlIlI("\n                focus=$(dumpsys window windows 2>/dev/null | grep -m1 'mCurrentFocus=')\n                if [ -z \"$focus\" ]; then\n                  focus=$(dumpsys activity activities 2>/dev/null | grep -m1 'topResumedActivity=')\n                fi\n                case \"$focus\" in\n                  *" + getPackageName() + "*|*com.goat.app*|*launcher*|*Launcher*|*HomeActivity*|*miui.home*|*systemui*|\"\") ;;\n                  */*) exit 0 ;;\n                esac\n                ");
            } catch (Exception unused) {
            }
        } else {
            strIIlIlI = "";
        }
        Process processIlIl = C0050z0.Il.IlIl(Y0.IIlIlI("\n                " + strIIlIlI + "\n                best_oom=99999\n                best_uid=0\n                best_pkg=\"\"\n                for d in /proc/[0-9]*; do\n                  [ -r \"$d/maps\" ] || continue\n                  set -- $(grep '^Uid:' \"$d/status\" 2>/dev/null)\n                  uid=\"$2\"\n                  [ -n \"$uid\" ] && [ \"$uid\" -ge 10000 ] 2>/dev/null || continue\n                  grep -q 'libDLS27\\.so' \"$d/maps\" 2>/dev/null || continue\n                  oom=$(cat \"$d/oom_score_adj\" 2>/dev/null)\n                  [ -n \"$oom\" ] || oom=9999\n                  if [ \"$oom\" -le 0 ] 2>/dev/null; then\n                    exit 0\n                  fi\n                  if [ \"$oom\" -lt \"$best_oom\" ] 2>/dev/null; then\n                    best_oom=\"$oom\"\n                    best_uid=$((uid / 100000))\n                    best_pkg=$(tr '\\0' '\\n' < \"$d/cmdline\" 2>/dev/null | head -n 1 | cut -d: -f1)\n                  fi\n                done\n                if [ -n \"$best_pkg\" ]; then\n                  comp=$(cmd package resolve-activity --brief --user \"$best_uid\" \"$best_pkg\" 2>/dev/null | grep '/' | tail -n 1)\n                  if [ -n \"$comp\" ]; then\n                    am start --user \"$best_uid\" -n \"$comp\" >/dev/null 2>&1 && exit 0\n                  fi\n                  am start --user \"$best_uid\" -n \"$best_pkg/com.firsttouchgames.dls7.MainActivity\" >/dev/null 2>&1 && exit 0\n                fi\n                def_pkg=\"com.firsttouchgames.dls7\"\n                def_comp=$(cmd package resolve-activity --brief \"$def_pkg\" 2>/dev/null | grep '/' | tail -n 1)\n                if [ -n \"$def_comp\" ]; then\n                  am start -n \"$def_comp\" >/dev/null 2>&1 && exit 0\n                fi\n                am start -n \"$def_pkg/com.firsttouchgames.dls7.MainActivity\" >/dev/null 2>&1 && exit 0\n                monkey -p \"$def_pkg\" -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1 && exit 0\n                exit 1\n            "), (4 & 2) != 0, true);
        boolean zLIllIl = AbstractC0000a.lIllIl(processIlIl, 4000L, TimeUnit.MILLISECONDS);
        if (zLIllIl && processIlIl.exitValue() == 0) {
            return;
        }
        if (!zLIllIl) {
            AbstractC0000a.lI0O(processIlIl);
        }
        try {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage("com.firsttouchgames.dls7");
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268435456);
                startActivity(launchIntentForPackage);
                return;
            }
        } catch (Exception unused2) {
        }
        try {
            Process processIlIl2 = C0050z0.Il.IlIl("monkey -p com.firsttouchgames.dls7 -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1", (4 & 2) != 0, true);
            AbstractC0000a.lIllIl(processIlIl2, 1500L, TimeUnit.MILLISECONDS);
            AbstractC0000a.lI0O(processIlIl2);
        } catch (Exception unused3) {
        }
    }

    public final void llII(IIO0 iio0) {
        String string;
        StringBuilder sb;
        String string2;
        StringBuilder sb2;
        lI0OlIl li0olil = this.OO;
        if (li0olil == null) {
            return;
        }
        int i = iio0.Ill.lI;
        int i2 = iio0.OO;
        if (1 > i2 || i2 >= i || iio0.IlI != i) {
            i2 = 0;
        }
        int iIl = li0olil.Il();
        boolean z = iio0.Il;
        li0olil.IlI = z;
        boolean z2 = iio0.lI;
        li0olil.lIl = z2;
        boolean z3 = iio0.II;
        li0olil.IIl = z3;
        int i3 = iio0.ll;
        int i4 = iio0.f11O0;
        if (!z || i4 <= 0) {
            if (z3 && i4 > 0 && i3 > 0) {
                sb = new StringBuilder();
                sb.append(i3);
                sb.append("/");
                sb.append(i4);
            } else if (z || z3 || i2 <= 0 || i <= 0) {
                string = "";
            } else {
                sb = new StringBuilder();
                sb.append(i2);
                sb.append("/");
                sb.append(i);
            }
            string = sb.toString();
        } else {
            string = (i3 < 1 ? 1 : i3) + "/" + i4;
        }
        li0olil.llI = string;
        if (z3) {
            string2 = "Đang xử lý...";
        } else {
            if (z && z2) {
                sb2 = new StringBuilder("Tiếp tục bot (");
            } else if (z) {
                sb2 = new StringBuilder("Tạm dừng bot (");
            } else if (i2 <= 0 || i <= 0) {
                string2 = "Chạy bot";
            } else {
                string2 = "Tiếp tục bot (" + i2 + "/" + i + ")";
            }
            sb2.append(i3);
            sb2.append("/");
            sb2.append(i4);
            sb2.append(")");
            string2 = sb2.toString();
        }
        li0olil.setContentDescription(string2);
        boolean z4 = li0olil.Il() != iIl;
        if (z4) {
            li0olil.requestLayout();
        }
        li0olil.invalidate();
        WindowManager.LayoutParams layoutParams = this.IlI;
        if (layoutParams == null) {
            return;
        }
        int i5 = li0olil.ll;
        if (!z4 && layoutParams.width == i5 && layoutParams.height == li0olil.Il()) {
            return;
        }
        layoutParams.width = i5;
        layoutParams.height = li0olil.Il();
        try {
            WindowManager windowManager = this.f60O0;
            if (windowManager != null) {
                windowManager.updateViewLayout(li0olil, layoutParams);
            }
        } catch (Exception unused) {
        }
        li0olil.post(new OOlIll(this, 3));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.lIlI;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC0000a.OO0(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        H0 h0 = this.ll;
        if (h0 != null) {
            if (h0 == null) {
                AbstractC0000a.llO0Il("runner");
                throw null;
            }
            C0 c0 = h0.lIl;
            if (c0 != null && !c0.OO0O) {
                if (c0.IIll) {
                    h0.IIll(c0, "DISPLAY_CHANGED\n");
                } else {
                    c0.IIO0 = true;
                }
            }
        }
        O0();
        this.Il.post(new OOlIll(this, 8));
        this.Il.postDelayed(new OOlIll(this, 9), 200L);
        this.Il.postDelayed(new OOlIll(this, 10), 750L);
        this.Il.postDelayed(new OOlIll(this, 0), 1500L);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x024c  */
    /* JADX WARN: Code duplicated, block: B:77:0x02bf  */
    @Override // android.app.Service
    public final void onCreate() throws JSONException, NoSuchAlgorithmException {
        JSONObject jSONObjectPut;
        int i;
        boolean z;
        Object obj;
        Object next;
        Object objPrevious;
        int i2 = 0;
        int i3 = 1;
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            O0IlII.II();
            ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(O0IlII.lI());
        }
        try {
            startForeground(2701, lI(new IIO0(8059, "Đang khởi tạo...", true)));
            OOlIO0l oOlIO0lLII = llI.lII(this);
            if (oOlIO0lLII != null) {
                C0016i c0016i = C0016i.Il;
                C0016i.lIlIl(this, "security", oOlIO0lLII.Il, oOlIO0lLII.lI, null, 0, null, null, null, null, 4064);
                try {
                    startForeground(2701, lI(lI0O.O0(this, true, new OOlIlIl(oOlIO0lLII, 0))));
                    stopForeground(1);
                } catch (Exception unused) {
                }
                stopSelf();
                return;
            }
            C0016i c0016i2 = C0016i.Il;
            C0016i.IIll(this, "svc");
            C0016i.O0(this, "svc");
            C0050z0 c0050z0 = C0050z0.Il;
            C0050z0.O0(this);
            C0050z0.Ill(Process.myPid());
            this.ll = new H0(this, new IlIIlIl(this, i2), new IlIIlIl(this, i3), new IlIIlIl(this, 2), new IlIIlIl(this, 3));
            Object systemService = getSystemService("window");
            AbstractC0000a.lII(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.f60O0 = (WindowManager) systemService;
            IIO0 iio0LI = lI0O.lI(this);
            if (iio0LI.Il) {
                JSONObject jSONObjectPut2 = new JSONObject().put("source", "service_restart_monitor").put("certainty", "unknown").put("summary", "Dịch vụ khởi động lại trong khi phiên trước chưa có trạng thái kết thúc");
                C0036s0 c0036s0 = OO0OO0.IlI;
                File[] fileArrListFiles = new File(getFilesDir(), "diagnostics/sessions").listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = fileArrListFiles.length;
                    int i4 = 0;
                    while (true) {
                        obj = null;
                        if (i4 >= length) {
                            break;
                        }
                        File file = fileArrListFiles[i4];
                        AbstractC0000a.Ill(file);
                        if (O0O0OO.O0O0Il(file).equals("jsonl")) {
                            String strOO0OlI = O0O0OO.OO0OlI(file);
                            C0036s0 c0036s1 = OO0OO0.IlI;
                            OO0OO0 oo0oo0 = OO0OO0.lIl;
                            if (!strOO0OlI.equals(oo0oo0 != null ? oo0oo0.Il : null)) {
                                arrayList.add(file);
                            }
                        }
                        i4++;
                    }
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            long jLastModified = ((File) next).lastModified();
                            do {
                                Object next2 = it.next();
                                long jLastModified2 = ((File) next2).lastModified();
                                if (jLastModified < jLastModified2) {
                                    next = next2;
                                    jLastModified = jLastModified2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    File file2 = (File) next;
                    if (file2 != null) {
                        try {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "r");
                            try {
                                long jLlII = AbstractC0000a.llII(randomAccessFile.length() - ((long) 24576), 0L);
                                randomAccessFile.seek(jLlII);
                                byte[] bArr = new byte[(int) (randomAccessFile.length() - jLlII)];
                                randomAccessFile.readFully(bArr);
                                String str = new String(bArr, llO0.Il);
                                AbstractC0000a.IIll(randomAccessFile, null);
                                List listIIlIlI = P0.IIlIlI(new IlO0lI(new IlO0lI(X0.IIlO0I(str), O0O.f26O0)));
                                JSONObject jSONObjectPut3 = new JSONObject().put("run_id", O0O0OO.OO0OlI(file2)).put("last_record", listIIlIlI.isEmpty() ? null : listIIlIlI.get(listIIlIlI.size() - 1));
                                ListIterator listIterator = listIIlIlI.listIterator(listIIlIlI.size());
                                do {
                                    if (!listIterator.hasPrevious()) {
                                        objPrevious = null;
                                        break;
                                    }
                                    objPrevious = listIterator.previous();
                                } while (!AbstractC0000a.lI(((JSONObject) objPrevious).optString("stage"), "resource_sample"));
                                JSONObject jSONObjectPut4 = jSONObjectPut3.put("last_resource_sample", objPrevious);
                                ListIterator listIterator2 = listIIlIlI.listIterator(listIIlIlI.size());
                                while (listIterator2.hasPrevious()) {
                                    Object objPrevious2 = listIterator2.previous();
                                    String strOptString = ((JSONObject) objPrevious2).optString("stage");
                                    AbstractC0000a.O0O(strOptString, "optString(...)");
                                    if (f1.O0IlO0(strOptString, "stop_", false)) {
                                        obj = objPrevious2;
                                        break;
                                    }
                                }
                                jSONObjectPut = jSONObjectPut4.put("last_stop_request", obj);
                                AbstractC0000a.Ill(jSONObjectPut);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC0000a.IIll(randomAccessFile, th);
                                    throw th2;
                                }
                            }
                        } catch (Exception e) {
                            jSONObjectPut = new JSONObject().put("read_error", e.getClass().getSimpleName() + ": " + e.getMessage());
                            AbstractC0000a.Ill(jSONObjectPut);
                        }
                    } else {
                        jSONObjectPut = new JSONObject().put("status", "no_previous_journal");
                        AbstractC0000a.O0O(jSONObjectPut, "put(...)");
                    }
                } else {
                    jSONObjectPut = new JSONObject().put("status", "no_previous_journal");
                    AbstractC0000a.O0O(jSONObjectPut, "put(...)");
                }
                JSONObject jSONObjectPut5 = jSONObjectPut2.put("evidence", jSONObjectPut);
                String str2 = "Dịch vụ :svc khởi động lại khi phiên trước vẫn được đánh dấu đang chạy (trận " + iio0LI.ll + "/" + iio0LI.f11O0 + "); chưa có bằng chứng xác định OOM hay nguyên nhân dừng";
                iio0LI.Ill.Il.getClass();
                C0016i.lIlIl(this, "oom_restart", "service_killed_by_os", str2, "career", iio0LI.ll, O0Il.OOlIO0(O0Il.O0O0OO(iio0LI.O0O, 14), "\n", null, null, null, 62), jSONObjectPut5, null, null, 3200);
                C0016i c0016i3 = C0016i.Il;
                if (f1.lIlIO0(C0016i.lII(this))) {
                    z = false;
                } else {
                    int iMax = Math.max(iio0LI.IlI, Math.max(iio0LI.f11O0, iio0LI.Ill.lI));
                    if (iMax < 1 || (i = iio0LI.OO) < 0 || i >= iMax) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                this.O0O = z;
            }
            try {
                startForeground(2701, lI(lI0O.O0(this, true, O0O.IlI)));
                try {
                    IntentFilter intentFilter = new IntentFilter("com.goat.app.ACTION_STATE_UPDATED");
                    if (Build.VERSION.SDK_INT >= 33) {
                        registerReceiver(this.lIll, intentFilter, 4);
                    } else {
                        registerReceiver(this.lIll, intentFilter);
                    }
                    this.IlII = true;
                } catch (Exception unused2) {
                }
                if (this.O0O) {
                    this.Il.post(new OOlIll(this, 1));
                }
            } catch (Exception unused3) {
                stopSelf();
            }
        } catch (Exception e2) {
            Log.e("GoatService", "Cannot promote service to foreground", e2);
            stopSelf();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ExecutorService executorService = this.II;
        this.OO0 = true;
        this.O00 = 0L;
        this.lI.incrementAndGet();
        this.lII = false;
        ll();
        this.IIll.Il();
        this.Il.removeCallbacksAndMessages(null);
        if (this.IlII) {
            try {
                unregisterReceiver(this.lIll);
            } catch (Exception unused) {
            }
            this.IlII = false;
        }
        OO();
        O0O();
        try {
            H0 h0 = this.ll;
            if (h0 != null) {
                if (h0 == null) {
                    AbstractC0000a.llO0Il("runner");
                    throw null;
                }
                h0.close();
            }
            lII();
            executorService.shutdownNow();
            super.onDestroy();
        } catch (Throwable th) {
            lII();
            executorService.shutdownNow();
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:199:0x026a  */
    /* JADX WARN: Code duplicated, block: B:220:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x0109  */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x02c6, code lost:
    
        if (r8.equals("com.goat.app.ACTION_SVC_LOGOUT_KEY") == false) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x02c9, code lost:
    
        r7 = O0.AbstractC0000a.lI(r7.getAction(), "com.goat.app.ACTION_SVC_LOGOUT_KEY");
        r6.O0O = false;
        r6.IIll.Il();
        II(true);
        O0O();
        r8 = O0.IlIlIl.Il;
        O0.IlIlIl.ll(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x02e3, code lost:
    
        if (r7 == false) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x02e5, code lost:
    
        r7 = O0.C0016i.Il;
        O0.C0016i.lI(r6, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x02ec, code lost:
    
        r7 = O0.C0016i.Il;
        O0.C0016i.lI0O(r6, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
    
        if (r8.equals("com.goat.app.ACTION_SVC_LICENSE_EXPIRED") == false) goto L243;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int onStartCommand(android.content.Intent r7, int r8, int r9) {
        /*
            Method dump skipped, instruction units count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.goat.app.GoatForegroundService.onStartCommand(android.content.Intent, int, int):int");
    }
}
