package O0;

import com.goat.app.RootStatus;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public abstract /* synthetic */ class I0 {
    public static final /* synthetic */ int[] Il;

    static {
        int[] iArr = new int[RootStatus.values().length];
        try {
            iArr[RootStatus.GRANTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RootStatus.DENIED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RootStatus.TIMED_OUT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RootStatus.NO_ROOT_BINARY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        Il = iArr;
    }
}
