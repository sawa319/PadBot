package O0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class lIll {
    public static final /* synthetic */ lIll[] II;
    public static final lI0O Il;
    public static final lIll lI;

    static {
        lIll lill = new lIll("CAREER", 0);
        lI = lill;
        lIll[] lillArr = {lill};
        II = lillArr;
        AbstractC0000a.O0Il(lillArr);
        Il = new lI0O(2);
    }

    public static lIll valueOf(String str) {
        return (lIll) Enum.valueOf(lIll.class, str);
    }

    public static lIll[] values() {
        return (lIll[]) II.clone();
    }
}
