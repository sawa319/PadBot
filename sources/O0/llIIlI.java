package O0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class llIIlI {
    public static final llIIlI Il;
    public static final /* synthetic */ llIIlI[] lI;

    /* JADX INFO: Fake field, exist only in values array */
    llIIlI EF0;

    static {
        llIIlI lliili = new llIIlI("TOP_DOWN", 0);
        llIIlI lliili2 = new llIIlI("BOTTOM_UP", 1);
        Il = lliili2;
        llIIlI[] lliiliArr = {lliili, lliili2};
        lI = lliiliArr;
        AbstractC0000a.O0Il(lliiliArr);
    }

    public static llIIlI valueOf(String str) {
        return (llIIlI) Enum.valueOf(llIIlI.class, str);
    }

    public static llIIlI[] values() {
        return (llIIlI[]) lI.clone();
    }
}
