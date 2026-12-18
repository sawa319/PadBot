package O0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v2 O0.i1[], still in use, count: 1, list:
  (r0v2 O0.i1[]) from 0x0043: INVOKE (r0v2 O0.i1[]) STATIC call: O0.a.O0Il(java.lang.Enum[]):O0.OO0OlI A[MD:(java.lang.Enum[]):O0.OO0OlI (m)] (LINE:68)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class i1 {
    /* JADX INFO: Fake field, exist only in values array */
    MONTH_1("Gói 1 Tháng", 1, "69.000đ", 3, null, "Trải nghiệm đầy đủ mọi chế độ"),
    /* JADX INFO: Fake field, exist only in values array */
    MONTH_3("Gói 3 Tháng", 3, "199.000đ", 8, "Tiết kiệm", "~66.000đ / tháng • Tối ưu chi phí"),
    /* JADX INFO: Fake field, exist only in values array */
    MONTH_6("Gói 6 Tháng", 6, "399.000đ", 16, "Dài hạn", "~66.500đ / tháng • Hỗ trợ ưu tiên");

    public final String II;
    public final String Il;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final String f43O0;
    public final String OO;
    public final int lI;
    public final int ll;

    static {
        AbstractC0000a.O0Il(i1VarArr);
    }

    public i1(String str, int i, String str2, int i2, String str3, String str4) {
        super(str, i);
        this.Il = str;
        this.lI = i;
        this.II = str2;
        this.ll = i2;
        this.f43O0 = str3;
        this.OO = str4;
    }

    public static i1 valueOf(String str) {
        return (i1) Enum.valueOf(i1.class, str);
    }

    public static i1[] values() {
        return (i1[]) IlI.clone();
    }

    public final String Il() {
        return this.ll + " USDT";
    }
}
