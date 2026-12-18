package O0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class W0 {
    public static final W0 II;
    public static final W0 Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final /* synthetic */ W0[] f35O0;
    public static final W0 lI;
    public static final W0 ll;

    static {
        W0 w0 = new W0("Ready", 0);
        Il = w0;
        W0 w1 = new W0("NotReady", 1);
        lI = w1;
        W0 w2 = new W0("Done", 2);
        II = w2;
        W0 w3 = new W0("Failed", 3);
        ll = w3;
        W0[] w0Arr = {w0, w1, w2, w3};
        f35O0 = w0Arr;
        AbstractC0000a.O0Il(w0Arr);
    }

    public static W0 valueOf(String str) {
        return (W0) Enum.valueOf(W0.class, str);
    }

    public static W0[] values() {
        return (W0[]) f35O0.clone();
    }
}
